package p_0076;

import p_0023.O_0043;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.webkit.JavascriptInterface;
import com.tencent.smtt.sdk.ValueCallback;
import java.util.Locale;
import java.util.Map;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 extends AbstractPlayer {

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final String f1011O_0007 = p_0008.O_0001.O_0015(new StringBuilder(), p_0023.O_0001.f1345O_0019, "/webview_jscode.js");

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static String f1012O_0012 = null;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static String f1013O_0014 = null;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f1014O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0043 f1015O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f1016O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Map f1017O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f1018O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public float f1019O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public float f1020O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public float f1021O_0010;

    public O_0015(Context context) {
        super(context);
        this.f1018O_0005 = true;
        this.f1021O_0010 = 1.0f;
        this.f1014O_0001 = context;
    }

    public static String getJsCode() {
        if (!TextUtils.isEmpty(f1013O_0014)) {
            return f1013O_0014;
        }
        if (TextUtils.isEmpty(f1012O_0012)) {
            f1012O_0012 = p_0075.O_0001.O_0002(f1011O_0007);
        }
        if (TextUtils.isEmpty(f1012O_0012)) {
            f1012O_0012 = p_0023.O_0001.f1344O_0021;
        }
        return f1012O_0012;
    }

    public static void setJsCode(String str) {
        f1013O_0014 = str;
    }

    public final void O_0001() {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onCompletion();
        }
    }

    public final void O_0002() {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onVideoSizeChanged(0, 0);
            this.mPlayerEventListener.onFps(0);
            this.mPlayerEventListener.onAudioTrack(null);
            this.mPlayerEventListener.onInfo(3, 0);
        }
    }

    public final void O_0003() {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onInfo(701, 0);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public int getBufferedPercentage() {
        return 0;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getCurrentPosition() {
        float f = this.f1020O_0008;
        if (f > 0.0f) {
            return (long) (f * 1000.0f);
        }
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getDuration() {
        float f = this.f1019O_0009;
        if (f > 0.0f) {
            return (long) (f * 1000.0f);
        }
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public float getSpeed() {
        return this.f1021O_0010;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getTcpSpeed() {
        return PlayerUtils.getNetSpeed(this.f1014O_0001);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public String getVideoBitrate() {
        return null;
    }

    @JavascriptInterface
    public int getscale() {
        return p_0004.O_0007.f191O_0003;
    }

    @JavascriptInterface
    public void hideLoading() {
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new O_0012(this, 1));
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void initPlayer() {
        p_0056.O_0012 o_0012 = p_0056.O_0012.f1605O_0003;
        if (o_0012.f1607O_0002 == null) {
            o_0012.f1607O_0002 = new O_0043(o_0012.f1606O_0001);
        }
        this.f1015O_0002 = o_0012.f1607O_0002;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean isAudio() {
        return false;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean isPlaying() {
        return this.f1018O_0005;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void pause() {
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new O_0012(this, 2));
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void prepareAsync() {
        try {
            this.f1015O_0002.setPlayer(this);
            this.f1015O_0002.addJavascriptInterface(this, "ku9");
            this.f1015O_0002.setJscode(getJsCode());
            this.f1015O_0002.getSettings().setMediaPlaybackRequiresUserGesture(false);
            this.f1015O_0002.O_0002(this.f1016O_0003, this.f1017O_0006);
        } catch (Exception unused) {
            AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
            if (playerEventListener != null) {
                playerEventListener.onError();
            }
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void release() {
        reset();
        setJsCode(null);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void reset() {
        this.f1015O_0002.O_0001();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void seekTo(long j) {
        Locale locale = Locale.ROOT;
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new O_0013(this, "javascript: setposition(" + (j / 1000) + ")", 0));
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setDataSource(String str, Map map) {
        this.f1016O_0003 = str;
        this.f1017O_0006 = map;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final boolean setScaleType(int i) {
        Locale locale = Locale.ROOT;
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new O_0013(this, p_0008.O_0001.O_0009(i, "javascript: setscale(", ")"), 1));
        return true;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSpeed(final float f) {
        final String str = String.format(Locale.ROOT, "javascript: setspeed(%f)", Float.valueOf(f));
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new Runnable() { // from class: O_0076.O_0014
            @Override // java.lang.Runnable
            public final void run() {
                final O_0015 o_0015 = this.f1001O_0001;
                O_0043 o_0043 = o_0015.f1015O_0002;
                final float f2 = f;
                o_0043.evaluateJavascript(str, new ValueCallback() { // from class: O_0076.O_0011
                    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        o_0015.f1021O_0010 = f2;
                    }
                });
            }
        });
    }

    @JavascriptInterface
    public void setaudio(String str) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onAudioTrack(str);
        }
    }

    @JavascriptInterface
    public void setduration(float f) {
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.f1019O_0009 = f;
    }

    @JavascriptInterface
    public void setposition(float f) {
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.f1020O_0008 = f;
    }

    @JavascriptInterface
    public void setvideo(int i, int i2) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onVideoSizeChanged(i, i2);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void start() {
        ((Activity) this.f1015O_0002.getContext()).runOnUiThread(new O_0012(this, 0));
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setOptions() {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void stop() {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setLooping(boolean z) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSurface(Surface surface) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setVolume(float f, float f2) {
    }
}
