package com.android.cast.dlna.dmr.service;

import org.fourthline.cling.support.model.TransportState;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int[] f2810O_0001;

    static {
        int[] iArr = new int[TransportState.values().length];
        try {
            iArr[TransportState.PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TransportState.PAUSED_PLAYBACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f2810O_0001 = iArr;
    }
}
