package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0008 {
    public static boolean O_0001(MediaSource mediaSource, MediaItem mediaItem) {
        return false;
    }

    public static Timeline O_0002(MediaSource mediaSource) {
        return null;
    }

    public static boolean O_0003(MediaSource mediaSource) {
        return true;
    }

    public static void O_0006(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener) {
        mediaSource.prepareSource(mediaSourceCaller, transferListener, PlayerId.UNSET);
    }

    public static void O_0005(MediaSource mediaSource, MediaItem mediaItem) {
    }
}
