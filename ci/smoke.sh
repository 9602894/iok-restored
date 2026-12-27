#!/usr/bin/env bash
# Emulator smoke test: install the debug APK, launch LoginActivity,
# wait, then verify the process is still alive and no fatal crash for
# our package appeared in logcat. Always dumps logcat.txt (uploaded as
# a workflow artifact) so crashes can be diagnosed from CI.
set -u

PKG="com.player.ku9pz"
ACTIVITY="com.github.tvbox.osc.ui.activity.LoginActivity"
APK="$(ls app/build/outputs/apk/debug/*.apk | head -n 1)"
echo "APK: $APK"
ls -lh "$APK"

adb wait-for-device
for i in $(seq 1 60); do
  BOOT="$(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')"
  [ "$BOOT" = "1" ] && break
  sleep 2
done
echo "boot_completed=$BOOT"
adb shell getprop ro.product.cpu.abi
adb shell getprop ro.build.version.sdk

echo "=== Installing ==="
adb install -r -g "$APK" 2>&1 | tee install.txt
INSTALL_RC=${PIPESTATUS[0]}
if [ "$INSTALL_RC" -ne 0 ]; then
  echo "INSTALL FAILED rc=$INSTALL_RC (e.g. INSTALL_FAILED_NO_MATCHING_ABIS"
  echo "means the x86_64 emulator could not take the arm64-only APK;"
  echo "that is an environment limit, not a Java-layer crash)."
  adb logcat -d > logcat.txt 2>/dev/null || true
  exit 1
fi

adb logcat -c || true
echo "=== Launching $PKG/$ACTIVITY ==="
adb shell am start -W -n "$PKG/$ACTIVITY" 2>&1 | tee start.txt

sleep "${SMOKE_WAIT:-20}"

PID="$(adb shell pidof "$PKG" 2>/dev/null | tr -d '\r')"
echo "pidof $PKG -> '${PID:-<none>}'"

# UI evidence: which window/activity is focused/resumed, and a thread
# dump (SIGQUIT) so a main-thread busy loop is diagnosable from CI.
adb shell dumpsys window windows > focus.txt 2>/dev/null || true
grep -E 'mCurrentFocus|mFocusedApp' focus.txt || true
adb shell dumpsys activity activities >> focus.txt 2>/dev/null || true
grep -E 'ResumedActivity|topResumedActivity' focus.txt | head -5 || true
if [ -n "${PID:-}" ]; then adb shell kill -3 "$PID" 2>/dev/null || true; sleep 3; fi
adb root > root.txt 2>&1 || true
adb wait-for-device 2>/dev/null || true
adb shell id >> root.txt 2>&1 || true
adb shell ls -la /data/anr/ >> root.txt 2>&1 || true
adb pull /data/anr/traces.txt traces.txt >/dev/null 2>&1 || true
if [ ! -s traces.txt ] && [ -n "${PID:-}" ]; then
  adb shell debuggerd -b "$PID" > traces.txt 2>&1 || true
fi
cat root.txt
if [ -s traces.txt ]; then echo "=== traces.txt head ==="; head -60 traces.txt; fi

# Wake the TV UI (channel list / menu) so the screenshot shows real
# UI instead of the black video surface, then dump the view hierarchy.
# DPAD_CENTER=23, MENU=82 (settings menu), also tap center for touch.
adb shell input keyevent 23 >/dev/null 2>&1 || true
sleep 2
adb shell input keyevent 82 >/dev/null 2>&1 || true
sleep 3
adb shell uiautomator dump /sdcard/hierarchy.xml >/dev/null 2>&1 || true
adb pull /sdcard/hierarchy.xml hierarchy.xml >/dev/null 2>&1 || true
echo "=== hierarchy texts after MENU key ==="
grep -o 'text="[^"]*"' hierarchy.xml 2>/dev/null | sort -u | head -40 || true
if grep -qE '线路选择|播放设置|分类管理|订阅管理|显示设置|偏好设置|设置' hierarchy.xml 2>/dev/null; then
  echo "MENU OK: settings menu texts present in hierarchy after MENU key"
  MENU_OK=1
else
  echo "MENU WARN: no settings menu texts in hierarchy after MENU key (may need channel source / different key path)"
  MENU_OK=0
fi
# Popup auto-dismiss timers fire ~10s after a menu/info popup shows;
# a real-device crash (ClassCastException in the dismiss Runnable)
# only appeared then. Wait past that window and re-check liveness.
sleep 15
PID2="$(adb shell pidof "$PKG" 2>/dev/null | tr -d '\r')"
echo "pidof $PKG after keys+15s -> '${PID2:-<none>}'"
adb shell uiautomator dump /sdcard/hierarchy2.xml >/dev/null 2>&1 || true
adb pull /sdcard/hierarchy2.xml hierarchy2.xml >/dev/null 2>&1 || true
echo "=== hierarchy texts after dismiss window ==="
grep -o 'text="[^"]*"' hierarchy2.xml 2>/dev/null | sort -u | head -40 || true
adb logcat -d > logcat.txt 2>/dev/null || true
adb shell screencap -p /sdcard/smoke.png >/dev/null 2>&1 || true
adb pull /sdcard/smoke.png smoke.png >/dev/null 2>&1 || true
# Crash logs written by the app itself, if any.
adb shell cat "/sdcard/Android/data/$PKG/files/crash.log" > crash.log 2>/dev/null || true
adb shell run-as "$PKG" cat files/errorLog.txt > errorLog.txt 2>/dev/null || true
# errorLog.txt lives in a subdir of files/; try to locate it.
if [ ! -s errorLog.txt ]; then
  ERRPATH="$(adb shell run-as "$PKG" find files -name errorLog.txt 2>/dev/null | tr -d '\r' | head -n 1)"
  if [ -n "${ERRPATH:-}" ]; then
    adb shell run-as "$PKG" cat "$ERRPATH" > errorLog.txt 2>/dev/null || true
  fi
fi
for f in crash.log errorLog.txt; do
  if [ -s "$f" ]; then echo "=== $f ==="; cat "$f"; fi
done

echo "=== Fatal/crash lines in logcat ==="
grep -n -E "FATAL EXCEPTION|AndroidRuntime|Process: $PKG|UnsatisfiedLinkError|NoClassDefFoundError|INSTALL_FAILED" logcat.txt | head -n 50 || true

CRASHED=0
if [ -z "${PID2:-}" ]; then
  echo "SMOKE FAIL: process $PKG died after MENU key / popup dismiss window"
  CRASHED=1
fi
if [ -z "${PID:-}" ]; then
  echo "SMOKE FAIL: process $PKG is not running ${SMOKE_WAIT:-20}s after launch (flash crash?)"
  CRASHED=1
fi
if grep -q "FATAL EXCEPTION" logcat.txt && grep -A2 "FATAL EXCEPTION" logcat.txt | grep -q "$PKG"; then
  echo "SMOKE FAIL: FATAL EXCEPTION for $PKG in logcat"
  grep -n -A 40 "FATAL EXCEPTION" logcat.txt | head -n 80
  CRASHED=1
fi

if ! grep -q "mCurrentFocus=Window{.*$PKG" focus.txt 2>/dev/null; then
  echo "SMOKE FAIL: $PKG window is not the current focus (UI not displayed / stuck on splash?)"
  grep -E 'mCurrentFocus|topResumedActivity' focus.txt || true
  CRASHED=1
fi
if grep -q "ANR in $PKG" logcat.txt 2>/dev/null; then
  echo "SMOKE FAIL: ANR for $PKG in logcat (main thread stuck / input timeout)"
  grep -n -E "ANR in $PKG|Input dispatching timed out" logcat.txt | head
  CRASHED=1
fi
if grep -q "Application Not Responding: $PKG" focus.txt 2>/dev/null; then
  echo "SMOKE FAIL: ANR dialog for $PKG (main thread stuck)"
  CRASHED=1
fi
if [ -s focus.txt ] && ! grep -q "$PKG" focus.txt; then
  echo "SMOKE FAIL: $PKG not in window/activity focus dump (UI never came up?)"
  CRASHED=1
fi
if [ "$CRASHED" -ne 0 ]; then
  echo "=== Last 200 logcat lines ==="
  tail -n 200 logcat.txt
  exit 1
fi
echo "SMOKE OK: $PKG alive (pid $PID) ${SMOKE_WAIT:-20}s after launch, no fatal exception."
