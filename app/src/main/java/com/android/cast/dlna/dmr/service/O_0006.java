package com.android.cast.dlna.dmr.service;

import android.media.AudioManager;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;
import org.fourthline.cling.model.types.UnsignedIntegerTwoBytes;
import org.fourthline.cling.support.model.Channel;
import org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends AbstractAudioRenderingControl {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0007.O_0005 f2827O_0001;

    public O_0006(p_0007.O_0005 audioControl) {
        O_0007.O_0005(audioControl, "audioControl");
        this.f2827O_0001 = audioControl;
    }

    @Override // org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl
    public final Channel[] getCurrentChannels() {
        return new Channel[]{Channel.Master};
    }

    @Override // org.fourthline.cling.support.lastchange.LastChangeDelegator
    public final UnsignedIntegerFourBytes[] getCurrentInstanceIds() {
        return new UnsignedIntegerFourBytes[]{new UnsignedIntegerFourBytes(0L)};
    }

    @Override // org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl
    public final boolean getMute(UnsignedIntegerFourBytes instanceId, String channelName) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(channelName, "channelName");
        p_0007.O_0005 o_0005 = this.f2827O_0001;
        o_0005.getClass();
        AudioManager audioManager = (AudioManager) o_0005.f78O_0002;
        Long value = new UnsignedIntegerTwoBytes((((long) audioManager.getStreamVolume(3)) * 100) / ((long) audioManager.getStreamMaxVolume(3))).getValue();
        return value != null && value.longValue() == 0;
    }

    @Override // org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl
    public final UnsignedIntegerTwoBytes getVolume(UnsignedIntegerFourBytes instanceId, String channelName) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(channelName, "channelName");
        p_0007.O_0005 o_0005 = this.f2827O_0001;
        o_0005.getClass();
        AudioManager audioManager = (AudioManager) o_0005.f78O_0002;
        return new UnsignedIntegerTwoBytes((((long) audioManager.getStreamVolume(3)) * 100) / ((long) audioManager.getStreamMaxVolume(3)));
    }

    @Override // org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl
    public final void setMute(UnsignedIntegerFourBytes instanceId, String channelName, boolean z) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(channelName, "channelName");
        p_0007.O_0005 o_0005 = this.f2827O_0001;
        o_0005.getClass();
        p_0008.O_0002.O_0002((p_0008.O_0002) o_0005.f80O_0006, "setMute: " + z);
        o_0005.O_0005(channelName, (UnsignedIntegerTwoBytes) (z ? o_0005.f77O_0001 : o_0005.f79O_0003));
    }

    @Override // org.fourthline.cling.support.renderingcontrol.AbstractAudioRenderingControl
    public final void setVolume(UnsignedIntegerFourBytes instanceId, String channelName, UnsignedIntegerTwoBytes desiredVolume) {
        O_0007.O_0005(instanceId, "instanceId");
        O_0007.O_0005(channelName, "channelName");
        O_0007.O_0005(desiredVolume, "desiredVolume");
        this.f2827O_0001.O_0005(channelName, desiredVolume);
    }
}
