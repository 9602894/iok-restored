package com.android.cast.dlna.dmr.service;

import android.content.Context;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.net.URI;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.types.ErrorCode;
import org.fourthline.cling.support.avtransport.AVTransportException;
import org.fourthline.cling.support.model.DeviceCapabilities;
import org.fourthline.cling.support.model.MediaInfo;
import org.fourthline.cling.support.model.PositionInfo;
import org.fourthline.cling.support.model.StorageMedium;
import org.fourthline.cling.support.model.TransportAction;
import org.fourthline.cling.support.model.TransportInfo;
import org.fourthline.cling.support.model.TransportSettings;
import org.fourthline.cling.support.model.TransportStatus;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public static final TransportAction[] f2811O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final TransportAction[] f2812O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public static final TransportAction[] f2813O_0015;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f2814O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public p_0012.O_0006 f2815O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public MediaInfo f2816O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0008.O_0002 f2817O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final TransportSettings f2818O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final DeviceCapabilities f2819O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f2820O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public String f2821O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public String f2822O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public String f2823O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public String f2824O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public String f2825O_0013;

    static {
        TransportAction transportAction = TransportAction.Play;
        f2811O_0004 = new TransportAction[]{transportAction};
        TransportAction transportAction2 = TransportAction.Stop;
        TransportAction transportAction3 = TransportAction.Seek;
        f2812O_0011 = new TransportAction[]{transportAction2, TransportAction.Pause, transportAction3};
        f2813O_0015 = new TransportAction[]{transportAction, transportAction3, transportAction2};
    }

    public O_0002(Context context) {
        this.f2814O_0001 = context;
        new PositionInfo();
        this.f2816O_0003 = new MediaInfo();
        this.f2817O_0006 = new p_0008.O_0002("AVTransportController", 0);
        this.f2818O_0005 = new TransportSettings();
        this.f2819O_0009 = new DeviceCapabilities(new StorageMedium[]{StorageMedium.UNKNOWN});
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    public final TransportInfo O_0001() {
        int currentPlayState;
        p_0012.O_0009 o_0009;
        p_0012.O_0006 o_0006 = this.f2815O_0002;
        if (o_0006 == null) {
            return new TransportInfo();
        }
        VideoView videoView = ((LivePlayActivity) o_0006).f2970O_0003;
        if (videoView == null || (currentPlayState = videoView.getCurrentPlayState()) == -1 || currentPlayState == 0) {
            o_0009 = p_0012.O_0009.IDLE;
        } else if (currentPlayState == 1) {
            o_0009 = p_0012.O_0009.PREPARING;
        } else if (currentPlayState == 3) {
            o_0009 = p_0012.O_0009.PLAYING;
        } else if (currentPlayState == 4) {
            o_0009 = p_0012.O_0009.PAUSED;
        } else if (currentPlayState != 6) {
            o_0009 = p_0012.O_0009.STOPPED;
        } else {
            o_0009 = p_0012.O_0009.PREPARING;
        }
        return new TransportInfo(o_0009.toTransportState(), TransportStatus.OK, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    public final void O_0002(String currentURI, String str) throws AVTransportException {
        O_0007.O_0005(currentURI, "currentURI");
        String strConcat = "setAVTransportURI: currentURI=".concat(currentURI);
        p_0008.O_0002 o_0002 = this.f2817O_0006;
        p_0008.O_0002.O_0002(o_0002, strConcat);
        if (str != null) {
            p_0008.O_0002.O_0002(o_0002, "setAVTransportURI: currentURIMetaData=".concat(str));
        }
        try {
            new URI(currentURI);
            p_0060.O_0006 o_0006 = O_0005.f2828O_0001;
            if (o_0006 != null) {
                o_0006.invoke(currentURI, str);
            } else {
                org.eclipse.jetty.util.O_0007.O_0041(this, new O_0009(currentURI, str));
            }
            this.f2820O_0008 = currentURI;
            this.f2821O_0010 = str;
        } catch (Exception unused) {
            throw new AVTransportException(ErrorCode.INVALID_ARGS, "CurrentURI can not be null or malformed");
        }
    }

    public final void O_0003(p_0012.O_0006 o_0006) {
        if (o_0006 != null) {
            this.f2816O_0003 = new MediaInfo(this.f2820O_0008, this.f2821O_0010);
            new PositionInfo(0L, this.f2821O_0010, this.f2820O_0008);
        } else {
            p_0012.O_0006 o_00062 = this.f2815O_0002;
            if (o_00062 != null) {
                ((LivePlayActivity) o_00062).f2970O_0003.release();
            }
            this.f2816O_0003 = new MediaInfo();
            new PositionInfo();
        }
        this.f2815O_0002 = o_0006;
    }
}
