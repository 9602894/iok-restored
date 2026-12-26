package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0011 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2743O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f2744O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f2745O_0003;

    public /* synthetic */ O_0011(VideoRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i) {
        this.f2743O_0001 = i;
        this.f2744O_0002 = eventDispatcher;
        this.f2745O_0003 = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2743O_0001) {
            case 0:
                this.f2744O_0002.lambda$enabled$0(this.f2745O_0003);
                break;
            default:
                this.f2744O_0002.lambda$disabled$8(this.f2745O_0003);
                break;
        }
    }
}
