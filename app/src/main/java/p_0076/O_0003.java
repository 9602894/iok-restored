package p_0076;

import p_0037.O_0048;
import p_0023.O_0018;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import androidx.media3.common.text.Cue;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.IjkTimedText;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;
import xyz.doikki.videoplayer.ijk.IjkPlayer;
import xyz.doikki.videoplayer.ijk.RawDataSourceProvider;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends IjkPlayer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f984O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f985O_0002;

    public O_0003(Context context, int i, String str) {
        super(context);
        this.f984O_0001 = i;
        this.f985O_0002 = str;
    }

    private void setDataSourceHeader(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        String str = map.get("User-Agent");
        if (!TextUtils.isEmpty(str)) {
            this.mMediaPlayer.setOption(1, "user_agent", str);
            map.remove("User-Agent");
        }
        if (map.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":");
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb.append(entry.getValue());
                }
                sb.append("\r\n");
                this.mMediaPlayer.setOption(1, "headers", sb.toString());
            }
        }
    }

    public final void O_0001(int i) {
        this.mMediaPlayer.deselectTrack(i);
    }

    public List<p_0033.O_0011> getTrackInfo() {
        IjkTrackInfo[] trackInfo = this.mMediaPlayer.getTrackInfo();
        if (trackInfo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int selectedTrack = this.mMediaPlayer.getSelectedTrack(3);
        int selectedTrack2 = this.mMediaPlayer.getSelectedTrack(2);
        int selectedTrack3 = this.mMediaPlayer.getSelectedTrack(1);
        int i = 0;
        while (i < trackInfo.length) {
            IjkTrackInfo ijkTrackInfo = trackInfo[i];
            if (ijkTrackInfo.getTrackType() == 1) {
                String infoInline = ijkTrackInfo.getInfoInline();
                boolean z = i == selectedTrack3;
                p_0033.O_0011 o_0011 = new p_0033.O_0011();
                o_0011.f975O_0006 = p_0033.O_0004.VIDEO;
                o_0011.f976O_0005 = infoInline;
                ijkTrackInfo.getLanguage();
                o_0011.f974O_0003 = i;
                o_0011.f977O_0009 = z;
                arrayList.add(o_0011);
                if (z) {
                    O_0048.f1306O_0005.put("videoSelected", Integer.valueOf(i));
                }
            } else if (ijkTrackInfo.getTrackType() == 2) {
                String infoInline2 = ijkTrackInfo.getInfoInline();
                boolean z2 = i == selectedTrack2;
                p_0033.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = new p_0033.O_0011();
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f975O_0006 = p_0033.O_0004.AUDIO;
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f976O_0005 = infoInline2;
                ijkTrackInfo.getLanguage();
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f974O_0003 = i;
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f977O_0009 = z2;
                arrayList.add(o00000O00oOOo000000OOOo00OOOo0OooOO00OO1);
                if (z2) {
                    O_0048.f1306O_0005.put("audioSelected", Integer.valueOf(i));
                }
            } else if (ijkTrackInfo.getTrackType() == 3) {
                String infoInline3 = ijkTrackInfo.getInfoInline();
                boolean z3 = i == selectedTrack;
                p_0033.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO2 = new p_0033.O_0011();
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f975O_0006 = p_0033.O_0004.SUBTITLE;
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f976O_0005 = infoInline3;
                ijkTrackInfo.getLanguage();
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f974O_0003 = i;
                o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f977O_0009 = z3;
                arrayList.add(o00000O00oOOo000000OOOo00OOOo0OooOO00OO2);
                if (z3) {
                    O_0048.f1306O_0005.put("subSelected", Integer.valueOf(i));
                }
            }
            i++;
        }
        return arrayList;
    }

    @Override // xyz.doikki.videoplayer.ijk.IjkPlayer, tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public final void onPrepared(IMediaPlayer iMediaPlayer) {
        super.onPrepared(iMediaPlayer);
        this.mPlayerEventListener.onTrackList(getTrackInfo());
    }

    @Override // xyz.doikki.videoplayer.ijk.IjkPlayer, tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
    public final void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
        super.onTimedText(iMediaPlayer, ijkTimedText);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Cue.Builder().setText(ijkTimedText.getText().replaceAll("\\{\\\\.*?\\}", "")).build());
        if (TextUtils.isEmpty(ijkTimedText.getText())) {
            LivePlayActivity.f2960O_0092.setVisibility(8);
        } else {
            LivePlayActivity.f2960O_0092.setCues(arrayList);
            LivePlayActivity.f2960O_0092.setVisibility(0);
        }
    }

    @Override // xyz.doikki.videoplayer.ijk.IjkPlayer, xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setDataSource(String str, Map map) {
        setDataSourceHeader(map);
        super.setDataSource(str, map);
    }

    public void setOnTimedTextListener(IMediaPlayer.OnTimedTextListener onTimedTextListener) {
        this.mMediaPlayer.setOnTimedTextListener(onTimedTextListener);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
    @Override // xyz.doikki.videoplayer.ijk.IjkPlayer, xyz.doikki.videoplayer.player.AbstractPlayer
    public final void setOptions() {
        String str;
        p_0033.O_0009 o_0009;
        p_0033.O_0005 o_0005;
        this.mMediaPlayer.setOption(4, "subtitle", 1L);
        this.mMediaPlayer.setOption(4, "framedrop", 5L);
        this.mMediaPlayer.setOption(4, "overlay-format", 842225234L);
        this.mMediaPlayer.setOption(4, "packet-buffering", 0L);
        this.mMediaPlayer.setOption(4, "soundtouch", 1L);
        this.mMediaPlayer.setOption(4, "start-on-prepared", 1L);
        this.mMediaPlayer.setOption(4, "opensles", 0L);
        this.mMediaPlayer.setOption(4, "enable-accurate-seek", 0L);
        if (O_0018.O_0004().O_0018()) {
            this.mMediaPlayer.setOption(4, "vf0", "yadif=2");
        }
        this.mMediaPlayer.setOption(2, "skip_loop_filter", 0L);
        this.mMediaPlayer.setOption(1, "reconnect", 1L);
        this.mMediaPlayer.setOption(1, "dns_cache_clear", 1L);
        this.mMediaPlayer.setOption(1, "dns_cache_timeout", -1L);
        this.mMediaPlayer.setOption(1, "safe", 0L);
        this.mMediaPlayer.setOption(1, "http-detect-range-support", 0L);
        this.mMediaPlayer.setOption(1, "delay-optimization", 1L);
        this.mMediaPlayer.setOption(1, "cache-buffer-duration", 20000L);
        this.mMediaPlayer.setOption(1, "fflags", "fastseek");
        long j = O_0018.O_0004().f1495O_0044;
        long j2 = O_0018.O_0004().f1496O_0023;
        int i = p_0004.O_0007.f192O_0006;
        if (i != -1) {
            j = i;
        }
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
        this.mMediaPlayer.setOption(1, "http_proxy", str);
        this.mMediaPlayer.setOption(1, "analyzeduration", j);
        IjkMediaPlayer ijkMediaPlayer = this.mMediaPlayer;
        long j3 = this.f984O_0001;
        ijkMediaPlayer.setOption(4, "mediacodec", j3);
        this.mMediaPlayer.setOption(4, "mediacodec-hevc", j3);
        this.mMediaPlayer.setOption(4, "mediacodec-all-videos", j3);
        this.mMediaPlayer.setOption(4, "mediacodec-auto-rotate", j3);
        this.mMediaPlayer.setOption(4, "mediacodec-handle-resolution-change", j3);
        this.mMediaPlayer.setOption(4, "enable-accurate-seek", 1L);
        this.mMediaPlayer.setOption(1, "infbuf", 1L);
        this.mMediaPlayer.setOption(4, "hdr", 1L);
        if (j2 >= 0) {
            this.mMediaPlayer.setOption(1, "probesize", j2);
        }
        String str3 = this.f985O_0002;
        if (str3.contains("rtsp") || str3.contains("udp") || str3.contains(CmcdConfiguration.KEY_MAXIMUM_REQUESTED_BITRATE)) {
            this.mMediaPlayer.setOption(1, "rtsp_flags", "prefer_tcp");
            this.mMediaPlayer.setOption(1, "rtsp_transport", O_0018.O_0004().O_0013() == 0 ? "tcp" : "udp");
        }
        super.setOptions();
    }

    public void setTrack(int i) {
        O_0001(i);
        this.mMediaPlayer.selectTrack(i);
    }

    @Override // xyz.doikki.videoplayer.ijk.IjkPlayer, xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.mMediaPlayer.setDataSource(new RawDataSourceProvider(assetFileDescriptor));
        } catch (Exception unused) {
            this.mPlayerEventListener.onError();
        }
    }
}
