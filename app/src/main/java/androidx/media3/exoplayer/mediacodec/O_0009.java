package androidx.media3.exoplayer.mediacodec;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0009 {
    static {
        MediaCodecAdapter.Factory factory = MediaCodecAdapter.Factory.DEFAULT;
    }

    public static MediaCodecAdapter.Factory O_0001(Context context) {
        return new DefaultMediaCodecAdapterFactory(context);
    }
}
