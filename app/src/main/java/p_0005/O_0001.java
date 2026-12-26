package p_0005;

import p_0007.O_0015;
import p_0015.O_0008;
import p_0076.O_0002;
import p_0042.O_0005;
import p_0037.O_0069;
import p_0023.O_0011;
import p_0023.O_0017;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import androidx.lifecycle.DispatchQueue;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.ui.PlayerView;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.forcetech.service.PxpUtil;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0075;
import com.github.tvbox.osc.ui.dialog.O_0051;
import com.google.common.collect.O_0062;
import com.google.common.util.concurrent.O_0031;
import com.google.common.util.concurrent.O_0032;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f34O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f35O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f36O_0003;

    public /* synthetic */ O_0001(Object obj, Object obj2, int i) {
        this.f34O_0001 = i;
        this.f36O_0003 = obj;
        this.f35O_0002 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String strO_0003;
        String string;
        int iLastIndexOf;
        switch (this.f34O_0001) {
            case 0:
                FragmentStrictMode.m42handlePolicyViolation$lambda0((FragmentStrictMode.Policy) this.f36O_0003, (Violation) this.f35O_0002);
                return;
            case 1:
                FragmentStrictMode.m43handlePolicyViolation$lambda1((String) this.f36O_0003, (Violation) this.f35O_0002);
                return;
            case 2:
                O_0015 this_run = (O_0015) this.f36O_0003;
                O_0007.O_0005(this_run, "$this_run");
                String exception = (String) this.f35O_0002;
                O_0007.O_0005(exception, "$exception");
                O_0011.O_0016(1, exception);
                return;
            case 3:
                O_0008 o_0008 = (O_0008) this.f36O_0003;
                String str2 = (String) this.f35O_0002;
                String strScheme = PxpUtil.scheme(str2);
                HashSet hashSet = (HashSet) o_0008.f233O_0003;
                boolean zContains = hashSet.contains(strScheme);
                LivePlayActivity livePlayActivity = (LivePlayActivity) o_0008.f232O_0002;
                if (!zContains) {
                    livePlayActivity.bindService(PxpUtil.intent(livePlayActivity, strScheme), (O_0002) o_0008.f234O_0006, 1);
                }
                while (!hashSet.contains(strScheme)) {
                    SystemClock.sleep(10L);
                }
                Uri uri = Uri.parse(str2);
                int iPort = PxpUtil.port(strScheme);
                String lastPathSegment = uri.getLastPathSegment();
                StringBuilder sbO_0017 = p_0008.O_0001.O_0017(iPort, "http://127.0.0.1:", "/cmd.xml?cmd=switch_chan&server=");
                sbO_0017.append(uri.getHost());
                sbO_0017.append(":");
                sbO_0017.append(uri.getPort());
                sbO_0017.append("&id=");
                sbO_0017.append(lastPathSegment);
                String string2 = sbO_0017.toString();
                String str3 = "http://127.0.0.1:" + iPort + ServiceReference.DELIMITER + lastPathSegment;
                new Thread(new p_0015.O_0001(string2, 5)).start();
                livePlayActivity.O_0028(str3);
                return;
            case 4:
                ((p_0076.O_0008) this.f36O_0003).mPlayerEventListener.onTrackList((ArrayList) this.f35O_0002);
                return;
            case 5:
                ((p_0076.O_0008) this.f36O_0003).mPlayerEventListener.onAudioTrack((String) this.f35O_0002);
                return;
            case 6:
                p_0023.O_0015 o_0015 = (p_0023.O_0015) this.f36O_0003;
                String str4 = (String) this.f35O_0002;
                o_0015.getClass();
                try {
                    int i = o_0015.f1425O_0001.f2973O_0009;
                    String strSubstring = "";
                    String str5 = o_0015.f1426O_0002;
                    String strO_0001 = null;
                    if (str5 != null && !str5.isEmpty()) {
                        int iLastIndexOf2 = o_0015.f1426O_0002.lastIndexOf(ServiceReference.DELIMITER);
                        if (iLastIndexOf2 != -1 && (iLastIndexOf = (strSubstring = o_0015.f1426O_0002.substring(iLastIndexOf2 + 1)).lastIndexOf(".")) != -1) {
                            strSubstring = strSubstring.substring(0, iLastIndexOf);
                        }
                    } else if (str4.contains("/ku9/js/") || str4.contains("ku9/py/")) {
                        String str6 = str4.split("/ku9/js/|ku9/py/")[1];
                        int iIndexOf = str6.indexOf(".");
                        strSubstring = iIndexOf != -1 ? str6.substring(0, iIndexOf) : null;
                        if (str4.contains("ku9/py/")) {
                            String str7 = p_0023.O_0001.f1326O_0002;
                            str = ".py";
                        } else {
                            String str8 = p_0023.O_0001.f1326O_0002;
                            str = ".js";
                        }
                        String str9 = str4.contains("ku9/py/") ? p_0023.O_0001.f1330O_0009 : p_0023.O_0001.f1329O_0005;
                        if (!str4.contains("/k-web/")) {
                            File file = new File(str9, strSubstring + str);
                            if (file.exists() && file.isFile()) {
                                o_0015.f1426O_0002 = "file:///" + str9 + ServiceReference.DELIMITER + strSubstring + str;
                            }
                            O_0011.O_0016(1, "未找到" + strSubstring + str + "脚本文件");
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        int iIndexOf2 = str4.indexOf("/k-web/");
                        sb.append(iIndexOf2 != -1 ? str4.substring(0, iIndexOf2) : null);
                        sb.append(ServiceReference.DELIMITER);
                        sb.append(strSubstring);
                        sb.append(str);
                        o_0015.f1426O_0002 = sb.toString();
                    }
                    O_0075.f3217O_0003.put("JsName", strSubstring);
                    String string3 = "";
                    if (!str4.startsWith("ku9-json://")) {
                        if (str4.contains("/ku9-json/") && o_0015.f1426O_0002 == null) {
                            try {
                                strO_0001 = p_0047.O_0001.O_0016(str4, null);
                            } catch (Exception e) {
                                O_0011.O_0016(1, "获取网络结果失败: " + e.getMessage());
                            }
                        } else {
                            if (!str4.contains("ku9/py/") && !o_0015.f1427O_0003) {
                                strO_0003 = o_0015.O_0003(str4);
                            }
                            try {
                                strO_0001 = O_0017.f1431O_0003.O_0001(o_0015.f1426O_0002, str4);
                            } catch (Exception e2) {
                                O_0011.O_0016(1, "PY脚本文件运行出错: " + e2.getMessage());
                            }
                        }
                        strO_0003 = strO_0001;
                        break;
                    } else {
                        strO_0003 = str4.replace("ku9-json://", "");
                    }
                    O_0075.f3217O_0003.put("JsReturn", strO_0003);
                    if (strO_0003 != null && !strO_0003.isEmpty() && i >= o_0015.f1425O_0001.f2973O_0009) {
                        JSONObject jSONObject = new JSONObject(strO_0003);
                        if (jSONObject.has("url")) {
                            string = jSONObject.getString("url");
                        } else if (jSONObject.has("m3u8") && !str4.startsWith("ku9-json://") && !str4.contains("/ku9-json/") && !str4.contains("ku9/py/")) {
                            string3 = jSONObject.getString("m3u8");
                            String strO_0007 = O_0005.O_0007(o_0015.f1425O_0001);
                            if (strO_0007 == null) {
                                strO_0007 = "127.0.0.1";
                            }
                            int iIndexOf3 = str4.indexOf("/ku9/js/");
                            string = ("http://" + strO_0007 + ":" + O_0005.f1062O_0017 + (iIndexOf3 != -1 ? str4.substring(iIndexOf3) : "/ku9/js/" + strSubstring + ".m3u8?" + Uri.parse(str4).getQuery())).replace("/ku9/js/", "/ku9/ts-js/");
                        } else if (!jSONObject.has("webview")) {
                            O_0011.O_0016(1, "返回内容未找到url或m3u8");
                            return;
                        } else {
                            string = jSONObject.getString("webview");
                            jSONObject.put("player", 101);
                        }
                        if (string.contains("/ku9/js/")) {
                            O_0011.O_0016(1, "js脚本返回的内容无效");
                            return;
                        }
                        o_0015.f1425O_0001.getClass();
                        LivePlayActivity.O_0055(jSONObject);
                        if (!TextUtils.isEmpty(string3) && string.contains("/ku9/ts-js/")) {
                            O_0005 o_0005 = (O_0005) p_0042.O_0001.O_0003().f1055O_0002;
                            synchronized (o_0005) {
                                o_0005.f1069O_0015 = true;
                                o_0005.f1068O_0011 = string3;
                                o_0005.f1070O_0016 = o_0015;
                            }
                        }
                        LivePlayActivity.f2969O_0105 = true;
                        o_0015.f1425O_0001.O_0028(string);
                        return;
                    }
                    return;
                } catch (JSONException e3) {
                    O_0011.O_0016(1, "js脚本获取内容失败 " + e3.getMessage());
                    return;
                }
            case 7:
                ((ViewTransition) this.f36O_0003).lambda$applyTransition$0((View[]) this.f35O_0002);
                return;
            case 8:
                ((ResourcesCompat.FontCallback) this.f36O_0003).lambda$callbackSuccessAsync$0((Typeface) this.f35O_0002);
                return;
            case 9:
                DispatchQueue.dispatchAndEnqueue$lambda$2$lambda$1((DispatchQueue) this.f36O_0003, (Runnable) this.f35O_0002);
                return;
            case 10:
                ((SimpleBasePlayer) this.f36O_0003).lambda$updateStateForPendingOperation$62((O_0032) this.f35O_0002);
                return;
            case 11:
                AudioManagerCompat.lambda$getAudioManager$0((Context) this.f36O_0003, (ConditionVariable) this.f35O_0002);
                return;
            case 12:
                ((MediaMetricsListener) this.f36O_0003).lambda$reportTrackChangeEvent$3((TrackChangeEvent) this.f35O_0002);
                return;
            case 13:
                ((MediaMetricsListener) this.f36O_0003).lambda$maybeReportNetworkChange$1((NetworkEvent) this.f35O_0002);
                return;
            case 14:
                ((MediaMetricsListener) this.f36O_0003).lambda$maybeReportPlaybackError$0((PlaybackErrorEvent) this.f35O_0002);
                return;
            case 15:
                ((MediaMetricsListener) this.f36O_0003).lambda$finishCurrentSession$4((PlaybackMetrics) this.f35O_0002);
                return;
            case 16:
                ((MediaMetricsListener) this.f36O_0003).lambda$maybeReportPlaybackStateChange$2((PlaybackStateEvent) this.f35O_0002);
                return;
            case 17:
                ((AudioRendererEventListener.EventDispatcher) this.f36O_0003).lambda$decoderReleased$5((String) this.f35O_0002);
                return;
            case 18:
                ((AudioSink.Listener) this.f36O_0003).onAudioTrackReleased((AudioSink.AudioTrackConfig) this.f35O_0002);
                return;
            case 19:
                ((SphericalGLSurfaceView) this.f36O_0003).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) this.f35O_0002);
                return;
            case 20:
                ((PlayerView) this.f36O_0003).lambda$onImageAvailable$1((Bitmap) this.f35O_0002);
                return;
            case 21:
                ((ProfileInstallerInitializer) this.f36O_0003).lambda$delayAfterFirstFrame$0((Context) this.f35O_0002);
                return;
            case 22:
                O_0051 o_0051 = (O_0051) this.f36O_0003;
                LinearLayout linearLayout = o_0051.f3225O_0005;
                ArrayList arrayList = (ArrayList) this.f35O_0002;
                linearLayout.setVisibility(arrayList.isEmpty() ? 0 : 8);
                o_0051.f3223O_0003.setVisibility(arrayList.isEmpty() ? 8 : 0);
                O_0069 o_0069 = o_0051.f3227O_0008;
                ArrayList arrayList2 = o_0069.f1274O_0003;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                o_0069.notifyDataSetChanged();
                if (arrayList.isEmpty() || o_0051.f3223O_0003.getScrollState() != 0 || o_0051.f3223O_0003.isComputingLayout()) {
                    return;
                }
                o_0051.f3223O_0003.O_0006(0);
                o_0051.f3223O_0003.setmCurrentFocusPosition(0);
                return;
            default:
                ((O_0031) this.f36O_0003).O_0015((O_0062) this.f35O_0002);
                return;
        }
    }
}
