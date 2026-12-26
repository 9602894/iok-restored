package org.eclipse.jetty.http;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0015.O_0008 f4338O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0024.O_0010 f4339O_0002;

    static {
        p_0015.O_0008 o_0008 = new p_0015.O_0008(10);
        f4338O_0001 = o_0008;
        f4339O_0002 = o_0008.O_0013(1, "GET");
        o_0008.O_0013(2, HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
        o_0008.O_0013(3, "HEAD");
        o_0008.O_0013(4, "PUT");
        o_0008.O_0013(5, "OPTIONS");
        o_0008.O_0013(6, "DELETE");
        o_0008.O_0013(7, "TRACE");
        o_0008.O_0013(8, "CONNECT");
        o_0008.O_0013(9, "MOVE");
    }
}
