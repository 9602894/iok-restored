package com.android.cast.dlna.dmr.service;

import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.support.avtransport.AVTransportException;
import org.fourthline.cling.support.avtransport.AbstractAVTransportService;
import org.fourthline.cling.support.model.DeviceCapabilities;
import org.fourthline.cling.support.model.MediaInfo;
import org.fourthline.cling.support.model.PositionInfo;
import org.fourthline.cling.support.model.TransportAction;
import org.fourthline.cling.support.model.TransportInfo;
import org.fourthline.cling.support.model.TransportSettings;
import org.fourthline.cling.support.model.TransportState;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends AbstractAVTransportService {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f2826O_0001;

    public O_0003(O_0002 avTransportControl) {
        O_0007.O_0005(avTransportControl, "avTransportControl");
        this.f2826O_0001 = avTransportControl;
    }

    @Override // org.fourthline.cling.support.lastchange.LastChangeDelegator
    public final UnsignedIntegerFourBytes[] getCurrentInstanceIds() {
        return new UnsignedIntegerFourBytes[]{new UnsignedIntegerFourBytes(0L)};
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final TransportAction[] getCurrentTransportActions(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        TransportState currentTransportState = this.f2826O_0001.O_0001().getCurrentTransportState();
        int i = currentTransportState == null ? -1 : O_0001.f2810O_0001[currentTransportState.ordinal()];
        if (i != 1) {
            return i != 2 ? O_0002.f2811O_0004 : O_0002.f2813O_0015;
        }
        return O_0002.f2812O_0011;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final DeviceCapabilities getDeviceCapabilities(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        return this.f2826O_0001.f2819O_0009;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final MediaInfo getMediaInfo(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        return this.f2826O_0001.f2816O_0003;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final PositionInfo getPositionInfo(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        p_0012.O_0006 o_0006 = o_0002.f2815O_0002;
        if (o_0006 == null) {
            return new PositionInfo();
        }
        LivePlayActivity livePlayActivity = (LivePlayActivity) o_0006;
        long j = 1000;
        String timeString = ModelUtil.toTimeString(livePlayActivity.f2970O_0003.getDuration() / j);
        String timeString2 = ModelUtil.toTimeString(livePlayActivity.f2970O_0003.getCurrentPosition() / j);
        return new PositionInfo(0L, timeString, o_0002.f2820O_0008, timeString2, timeString2);
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final TransportInfo getTransportInfo(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        return this.f2826O_0001.O_0001();
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final TransportSettings getTransportSettings(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        return this.f2826O_0001.f2818O_0005;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void next(UnsignedIntegerFourBytes instanceId) throws AVTransportException {
        String str;
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "next");
        String str2 = o_0002.f2822O_0007;
        if (str2 != null && (str = o_0002.f2823O_0012) != null) {
            o_0002.f2824O_0014 = o_0002.f2820O_0008;
            o_0002.f2825O_0013 = o_0002.f2821O_0010;
            o_0002.O_0002(str2, str);
        }
        o_0002.f2822O_0007 = null;
        o_0002.f2823O_0012 = null;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void pause(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "pause");
        p_0012.O_0006 o_0006 = o_0002.f2815O_0002;
        if (o_0006 != null) {
            ((LivePlayActivity) o_0006).f2970O_0003.pause();
        }
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void play(UnsignedIntegerFourBytes instanceId, String str) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        o_0002.getClass();
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "play: speed=" + str);
        p_0012.O_0006 o_0006 = o_0002.f2815O_0002;
        if (o_0006 != null) {
            ((LivePlayActivity) o_0006).f2970O_0003.start();
        }
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void previous(UnsignedIntegerFourBytes instanceId) throws AVTransportException {
        String str;
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "previous");
        String str2 = o_0002.f2824O_0014;
        if (str2 != null && (str = o_0002.f2825O_0013) != null) {
            o_0002.f2822O_0007 = o_0002.f2820O_0008;
            o_0002.f2823O_0012 = o_0002.f2821O_0010;
            o_0002.O_0002(str2, str);
        }
        o_0002.f2824O_0014 = null;
        o_0002.f2825O_0013 = null;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void record(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void seek(UnsignedIntegerFourBytes instanceId, String str, String str2) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        o_0002.getClass();
        p_0008.O_0002 o_00022 = o_0002.f2817O_0006;
        p_0008.O_0002.O_0002(o_00022, "seek: unit=" + str + ", target=" + str2);
        try {
            p_0012.O_0006 o_0006 = o_0002.f2815O_0002;
            if (o_0006 != null) {
                ((LivePlayActivity) o_0006).f2970O_0003.seekTo(ModelUtil.fromTimeString(str2) * ((long) 1000));
            }
        } catch (Exception e) {
            p_0008.O_0002.O_0003(o_00022, "seek failed: " + e);
        }
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void setAVTransportURI(UnsignedIntegerFourBytes instanceId, String currentURI, String str) throws AVTransportException {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(currentURI, "currentURI");
        this.f2826O_0001.O_0002(currentURI, str);
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void setNextAVTransportURI(UnsignedIntegerFourBytes instanceId, String nextURI, String str) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(nextURI, "nextURI");
        O_0002 o_0002 = this.f2826O_0001;
        o_0002.getClass();
        String strConcat = "setNextAVTransportURI: nextURI=".concat(nextURI);
        p_0008.O_0002 o_00022 = o_0002.f2817O_0006;
        p_0008.O_0002.O_0002(o_00022, strConcat);
        if (str != null) {
            p_0008.O_0002.O_0002(o_00022, "setNextAVTransportURI: nextURIMetaData=".concat(str));
        }
        org.eclipse.jetty.util.O_0007.O_0041(o_0002, new O_0008(nextURI, str));
        o_0002.f2822O_0007 = nextURI;
        o_0002.f2823O_0012 = str;
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void setPlayMode(UnsignedIntegerFourBytes instanceId, String newPlayMode) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(newPlayMode, "newPlayMode");
        O_0002 o_0002 = this.f2826O_0001;
        o_0002.getClass();
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "setPlayMode: newPlayMode=".concat(newPlayMode));
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void setRecordQualityMode(UnsignedIntegerFourBytes instanceId, String newRecordQualityMode) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(newRecordQualityMode, "newRecordQualityMode");
    }

    @Override // org.fourthline.cling.support.avtransport.AbstractAVTransportService
    public final void stop(UnsignedIntegerFourBytes instanceId) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0002 o_0002 = this.f2826O_0001;
        p_0008.O_0002.O_0002(o_0002.f2817O_0006, "stop");
        p_0012.O_0006 o_0006 = o_0002.f2815O_0002;
        if (o_0006 != null) {
            ((LivePlayActivity) o_0006).f2970O_0003.release();
        }
        o_0002.f2816O_0003 = new MediaInfo();
        new PositionInfo();
    }
}
