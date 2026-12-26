# Compile-time stubs

Sources for `app/libs/compile-stubs.jar`, declared `compileOnly` in
`app/build.gradle`. These classes exist on the desktop JDK / in the Android
runtime but not in the Android SDK bootclasspath (`android.jar`), so the
decompiled sources that reference them need stubs to compile. The jar is
never packaged into the APK.

- `sun/misc/Unsafe.java` — referenced by Guava's decompiled
  `AbstractFuture` intrinsics; the Android system class is used at runtime.
- `com/sun/net/httpserver/*.java` — referenced by Cling's desktop
  `StreamServerImpl`; Android uses `AndroidUpnpServiceConfiguration`,
  which overrides `createStreamServer`, so this is never used at runtime.

The jar also contains older stubs without sources here
(`sun/net/www/protocol/http/*`, `java/awt/{Component,Window,
GraphicsEnvironment,HeadlessException}`); preserve them when rebuilding:

```bash
cd app
mkdir -p /tmp/stubs && cd /tmp/stubs
jar xf "$OLDPWD/libs/compile-stubs.jar"   # keep existing stub classes
javac -source 8 -target 8 -d . $(find "$OLDPWD/stubs-src" -name '*.java')
jar cf "$OLDPWD/libs/compile-stubs.jar" -C . .
```
