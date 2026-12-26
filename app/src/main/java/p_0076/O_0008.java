package p_0076;

import p_0037.O_0048;
import p_0023.O_0018;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.C;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import is.xyz.mpv.MPVLib;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.util.PlayerUtils;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 extends AbstractPlayer implements MPVLib.EventObserver, MPVLib.LogObserver {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f993O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Handler f994O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f995O_0003;

    public O_0008(Context context) {
        super(context);
        this.f994O_0002 = new Handler(Looper.getMainLooper());
        this.f995O_0003 = false;
        this.f993O_0001 = context;
    }

    public static /* synthetic */ void O_0006(O_0008 o_0008) {
        if (!o_0008.f995O_0003) {
            o_0008.mPlayerEventListener.onCompletion();
        } else {
            o_0008.mPlayerEventListener.onError();
            o_0008.f995O_0003 = false;
        }
    }

    public static String O_0007(long j) {
        if (j >= 1000000) {
            return String.format(Locale.getDefault(), "%.2f Mbps", Double.valueOf(j / 1000000.0d));
        }
        if (j >= 1000) {
            return String.format(Locale.getDefault(), "%.2f Kbps", Double.valueOf(j / 1000.0d));
        }
        return j + " bps";
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f3  */
    private void getTrackInfo() {
        byte b;
        String str;
        int i;
        Object obj;
        String strO_0007;
        byte b2;
        O_0008 o_0008 = this;
        String str2 = "type";
        String propertyString = MPVLib.getPropertyString("track-list");
        if (propertyString == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(propertyString);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                p_0033.O_0011 o_0011 = new p_0033.O_0011();
                String string = jSONObject.getString(str2);
                int iHashCode = string.hashCode();
                if (iHashCode != 114240) {
                    if (iHashCode != 93166550) {
                        if (iHashCode == 112202875 && string.equals("video")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (string.equals("audio")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else if (string.equals("sub")) {
                    b = 2;
                } else {
                    b = -1;
                }
                JSONArray jSONArray2 = jSONArray;
                if (b != 0) {
                    i = i2;
                    obj = "video";
                    str = str2;
                    if (b == 1) {
                        o_0011.f975O_0006 = p_0033.O_0004.AUDIO;
                        long jOptLong = jSONObject.optLong("demux-bitrate", 0L);
                        strO_0007 = jOptLong > 0 ? O_0007(jOptLong) : "N/A";
                        o_0011.f976O_0005 = "Audio, " + jSONObject.optString("codec", "Unknown") + ", " + strO_0007 + ", " + jSONObject.optString("demux-samplerate", SessionDescription.SUPPORTED_SDP_VERSION) + " Hz";
                        String strOptString = jSONObject.optString("lang", "");
                        if (!TextUtils.isEmpty(strOptString) && !C.LANGUAGE_UNDETERMINED.equals(strOptString)) {
                            o_0011.f976O_0005 += " [" + strOptString + "]";
                        }
                    } else if (b == 2) {
                        try {
                            o_0011.f975O_0006 = p_0033.O_0004.SUBTITLE;
                            o_0011.f976O_0005 = "Subtitle, " + jSONObject.optString("codec", "Unknown") + ", " + jSONObject.optString("decoder-desc", "N/A");
                            String strOptString2 = jSONObject.optString("lang", "");
                            if (!TextUtils.isEmpty(strOptString2) && !C.LANGUAGE_UNDETERMINED.equals(strOptString2)) {
                                o_0011.f976O_0005 += " [" + strOptString2 + "]";
                            }
                        } catch (Exception e) {
                            Log.e("MPVPlayer", "解析 track-list 失败: " + e.getMessage());
                            return;
                        }
                    }
                } else {
                    str = str2;
                    i = i2;
                    obj = "video";
                    o_0011.f975O_0006 = p_0033.O_0004.VIDEO;
                    long jOptLong2 = jSONObject.optLong("demux-bitrate", 0L);
                    strO_0007 = jOptLong2 > 0 ? O_0007(jOptLong2) : "N/A";
                    o_0011.f976O_0005 = "Video, " + jSONObject.optString("codec", "Unknown") + ", " + strO_0007 + ", " + jSONObject.optString("demux-w", SessionDescription.SUPPORTED_SDP_VERSION) + " x " + jSONObject.optString("demux-h", SessionDescription.SUPPORTED_SDP_VERSION);
                }
                o_0011.f974O_0003 = jSONObject.getInt(TtmlNode.ATTR_ID);
                jSONObject.optString("lang", "");
                o_0011.f977O_0009 = jSONObject.getBoolean("selected");
                arrayList.add(o_0011);
                if (o_0011.f977O_0009) {
                    str2 = str;
                    String string2 = jSONObject.getString(str2);
                    int iHashCode2 = string2.hashCode();
                    if (iHashCode2 != 114240) {
                        if (iHashCode2 != 93166550) {
                            if (iHashCode2 == 112202875 && string2.equals(obj)) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                        } else if (string2.equals("audio")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                    } else if (string2.equals("sub")) {
                        b2 = 2;
                    } else {
                        b2 = -1;
                    }
                    if (b2 != 0) {
                        if (b2 == 1) {
                            O_0048.f1306O_0005.put("audioSelected", Integer.valueOf(i));
                        } else if (b2 == 2) {
                            O_0048.f1306O_0005.put("subSelected", Integer.valueOf(i));
                        }
                        o_0008 = this;
                    } else {
                        o_0008 = this;
                        o_0008.mPlayerEventListener.onFps(jSONObject.optInt("demux-fps", 0));
                        O_0048.f1306O_0005.put("videoSelected", Integer.valueOf(i));
                    }
                } else {
                    o_0008 = this;
                    str2 = str;
                }
                i2 = i + 1;
                jSONArray = jSONArray2;
            }
            o_0008.f994O_0002.post(new p_0005.O_0001(o_0008, arrayList, 4));
        } catch (Exception e2) {
        }
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void event(int i) {
        Log.e("MPVPlayer", "event: " + i);
        if (this.mPlayerEventListener == null) {
            return;
        }
        Handler handler = this.f994O_0002;
        if (i != 7) {
            if (i == 8) {
                handler.post(new O_0006(this, 0));
                return;
            } else if (i != 11) {
                return;
            }
        }
        handler.post(new O_0006(this, 1));
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void eventProperty(String str) {
        Log.e("MPVPlayer", "eventProperty: " + str);
        if (this.mPlayerEventListener != null && "track-list".equals(str)) {
            Log.e("MPVPlayer", "eventProperty: " + MPVLib.getPropertyString("track-list"));
            getTrackInfo();
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public int getBufferedPercentage() {
        Integer propertyInt = MPVLib.getPropertyInt("cache-percent");
        if (propertyInt != null) {
            return propertyInt.intValue();
        }
        return 0;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getCurrentPosition() {
        Double propertyDouble = MPVLib.getPropertyDouble("time-pos");
        if (propertyDouble != null) {
            return (long) (propertyDouble.doubleValue() * 1000.0d);
        }
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getDuration() {
        Double propertyDouble = MPVLib.getPropertyDouble(TypedValues.TransitionType.S_DURATION);
        if (propertyDouble != null) {
            return (long) (propertyDouble.doubleValue() * 1000.0d);
        }
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public float getSpeed() {
        Double propertyDouble = MPVLib.getPropertyDouble("speed");
        if (propertyDouble != null) {
            return propertyDouble.floatValue();
        }
        return 0.0f;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getTcpSpeed() {
        return PlayerUtils.getNetSpeed(this.f993O_0001);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public String getVideoBitrate() {
        Double propertyDouble = MPVLib.getPropertyDouble("video-bitrate");
        if (propertyDouble != null) {
            return String.format(Locale.getDefault(), "%.2f Mbps", Double.valueOf(propertyDouble.doubleValue() / 1000000.0d));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void initPlayer() {
        String str;
        p_0033.O_0009 o_0009;
        p_0033.O_0005 o_0005;
        MPVLib.create(this.f993O_0001);
        MPVLib.init();
        MPVLib.setOptionString("profile", "fast");
        MPVLib.setOptionString("vo", "gpu");
        MPVLib.setOptionString("gpu-api", "vulkan");
        MPVLib.setOptionString("gpu-context", "android");
        MPVLib.setOptionString("ao", "audiotrack,opensles");
        MPVLib.setOptionString("audio-set-media-role", "yes");
        MPVLib.setPropertyString("sub-auto", TtmlNode.COMBINE_ALL);
        int i = p_0004.O_0007.f190O_0002;
        if (i == 5) {
            MPVLib.setOptionString("hwdec", "auto-safe");
            MPVLib.setOptionString("hwdec-codecs", TtmlNode.COMBINE_ALL);
        } else if (i == 6) {
            MPVLib.setOptionString("hwdec", "no");
        }
        if (O_0018.O_0004().O_0013() == 0) {
            MPVLib.setOptionString("rtsp-transport", "tcp");
        } else {
            MPVLib.setOptionString("rtsp-transport", "udp");
        }
        if (O_0018.O_0004().O_0018()) {
            MPVLib.setOptionString("deinterlace", "yes");
        }
        int i2 = p_0004.O_0007.f193O_0005;
        MPVLib.setPropertyString("demuxer-lavf-analyzeduration", String.valueOf(i2 == -1 ? O_0018.O_0004().f1498O_0089 : i2));
        com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = LivePlayActivity.f2958O_0069;
        if (o_0015 == null || (o_0009 = o_0015.f3097O_0043) == null || (o_0005 = o_0009.f954O_0016) == null) {
            str = "";
        } else {
            String str2 = o_0005.f936O_0028;
            if (str2 == null) {
                str2 = o_0005.f924O_0011;
            }
            if (!TextUtils.isEmpty(str2) || O_0018.O_0004().O_0002() > 0) {
                str = "http://127.0.0.1:" + p_0042.O_0005.f1062O_0017;
            } else {
                str = "";
            }
        }
        MPVLib.setOptionString("http-proxy", str);
        MPVLib.observeProperty("track-list", 0);
        MPVLib.observeProperty("cache-buffering-state", 4);
        MPVLib.observeProperty("width", 4);
        MPVLib.observeProperty("height", 4);
        MPVLib.observeProperty("audio-params/channel-count", 4);
        MPVLib.observeProperty("core-idle", 3);
        MPVLib.observeProperty("video", 3);
        MPVLib.observeProperty("eof-reached", 3);
        MPVLib.addObserver(this);
        MPVLib.addLogObserver(this);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean isAudio() {
        Boolean propertyBoolean = MPVLib.getPropertyBoolean("video");
        return (propertyBoolean == null || propertyBoolean.booleanValue()) ? false : true;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean isPlaying() {
        return !MPVLib.getPropertyBoolean("pause").booleanValue();
    }

    @Override // is.xyz.mpv.MPVLib.LogObserver
    public final void logMessage(String str, int i, String str2) {
        if (i == 20) {
            this.f995O_0003 = true;
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void pause() {
        MPVLib.setPropertyBoolean("pause", true);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void prepareAsync() {
        start();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void release() {
        MPVLib.detachSurface();
        MPVLib.destroy();
        MPVLib.removeObserver(this);
        MPVLib.removeLogObserver(this);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void reset() {
        stop();
        this.f995O_0003 = false;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void seekTo(long j) {
        Log.e("MPVPlayer", "seekTo: " + j);
        MPVLib.command(new String[]{"seek", String.valueOf(((double) j) / 1000.0d), "absolute"});
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setDataSource(String str, Map map) {
        Log.e("MPVPlayer", "setDataSource: " + map);
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
                sb.append((String) entry.getKey());
                sb.append(": ");
                sb.append((String) entry.getValue());
                sb.append("\r\n");
            }
            MPVLib.setPropertyString("http-header-fields", sb.toString());
        }
        MPVLib.command(new String[]{"loadfile", str, "replace"});
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null) {
            setSurface(surfaceHolder.getSurface());
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setLooping(boolean z) {
        MPVLib.setPropertyString("loop-file", z ? "inf" : "no");
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean setScaleType(int i) {
        switch (i) {
            case 1:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "0.0");
                MPVLib.setPropertyString("video-aspect-override", "16:9");
                break;
            case 2:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "0.0");
                MPVLib.setPropertyString("video-aspect-override", "4:3");
                break;
            case 3:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "no");
                MPVLib.setPropertyString("panscan", SessionDescription.SUPPORTED_SDP_VERSION);
                MPVLib.setPropertyString("video-aspect-override", "-1");
                break;
            case 4:
                MPVLib.setPropertyString("video-unscaled", "yes");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "0.0");
                MPVLib.setPropertyString("video-aspect-override", "-1");
                break;
            case 5:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "1.0");
                MPVLib.setPropertyString("video-aspect-override", "-1");
                break;
            case 6:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "0.0");
                MPVLib.setPropertyString("video-aspect-override", "2.35:1");
                break;
            default:
                MPVLib.setPropertyString("video-unscaled", "no");
                MPVLib.setPropertyString("keepaspect", "yes");
                MPVLib.setPropertyString("panscan", "0.0");
                MPVLib.setPropertyString("video-aspect-override", "-1");
                break;
        }
        return true;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSpeed(float f) {
        MPVLib.setPropertyDouble("speed", f);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSurface(Surface surface) {
        if (surface != null) {
            MPVLib.attachSurface(surface);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setVolume(float f, float f2) {
        MPVLib.setPropertyInt("volume", (int) (((f + f2) / 2.0f) * 100.0f));
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void start() {
        MPVLib.setPropertyBoolean("pause", false);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void stop() {
        MPVLib.command(new String[]{"stop"});
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void eventProperty(String str, long j) {
        String str2;
        int i = 1;
        int i2 = 0;
        Log.e("MPVPlayer", "eventProperty: " + str + "LL" + j);
        if (this.mPlayerEventListener == null) {
        }
        str.getClass();
        Handler handler = this.f994O_0002;
        switch (str) {
            case "height":
            case "width":
                Integer propertyInt = MPVLib.getPropertyInt("height");
                Integer propertyInt2 = MPVLib.getPropertyInt("width");
                if (propertyInt != null && propertyInt2 != null && propertyInt.intValue() > 0 && propertyInt2.intValue() > 0) {
                    handler.post(new p_0007.O_0012(this, i, propertyInt2, propertyInt));
                    break;
                }
                break;
            case "cache-buffering-state":
                handler.post(new O_0009(this, j, i2));
                break;
            case "audio-params/channel-count":
                if (j == 1) {
                    str2 = "单声道";
                } else if (j == 2) {
                    str2 = "立体声";
                } else if (j == 3) {
                    str2 = "2.1 声道";
                } else if (j == 4) {
                    str2 = "4.0 四声道";
                } else if (j == 5) {
                    str2 = "5.0 环绕声";
                } else if (j == 6) {
                    str2 = "5.1环绕声";
                } else if (j == 7) {
                    str2 = "6.1环绕声";
                } else if (j == 8) {
                    str2 = "7.1环绕声";
                } else {
                    str2 = j >= 10 ? "三维菁彩声" : null;
                }
                handler.post(new p_0005.O_0001(this, str2, 5));
                break;
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setOptions() {
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void eventProperty(String str, boolean z) {
        Log.e("MPVPlayer", "eventProperty: " + str + "BB" + z);
        if (this.mPlayerEventListener == null) {
            return;
        }
        str.getClass();
        Handler handler = this.f994O_0002;
        if (str.equals("core-idle")) {
            if (z) {
                return;
            }
            handler.post(new O_0006(this, 2));
        } else if (str.equals("eof-reached") && z) {
            handler.post(new O_0006(this, 3));
        }
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void eventProperty(String str, String str2) {
        Log.e("MPVPlayer", "eventProperty: " + str + "SS" + str2);
        if (this.mPlayerEventListener != null && "sub-text".equals(str)) {
            Handler handler = this.f994O_0002;
            if (str2 != null && !str2.isEmpty()) {
                handler.post(new O_0005(str2.replaceAll("\\{\\\\.*?\\}", "").replaceAll("\\\\N", "\n"), 0));
            } else {
                handler.post(new p_0033.O_0014(16));
            }
        }
    }

    @Override // is.xyz.mpv.MPVLib.EventObserver
    public final void eventProperty(String str, double d) {
        Log.e("MPVPlayer", "eventProperty: " + str + "DD" + d);
    }
}
