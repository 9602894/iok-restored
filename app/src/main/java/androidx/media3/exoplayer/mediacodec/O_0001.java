package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2601O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter.OnFrameRenderedListener f2602O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter f2603O_0003;

    public /* synthetic */ O_0001(MediaCodecAdapter mediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, int i) {
        this.f2601O_0001 = i;
        this.f2603O_0003 = mediaCodecAdapter;
        this.f2602O_0002 = onFrameRenderedListener;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        switch (this.f2601O_0001) {
            case 0:
                ((AsynchronousMediaCodecAdapter) this.f2603O_0003).lambda$setOnFrameRenderedListener$0(this.f2602O_0002, mediaCodec, j, j2);
                break;
            default:
                ((SynchronousMediaCodecAdapter) this.f2603O_0003).lambda$setOnFrameRenderedListener$0(this.f2602O_0002, mediaCodec, j, j2);
                break;
        }
    }
}
