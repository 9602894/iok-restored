package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2518O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f2519O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f2520O_0003;

    public /* synthetic */ O_0002(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i) {
        this.f2518O_0001 = i;
        this.f2519O_0002 = eventDispatcher;
        this.f2520O_0003 = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2518O_0001) {
            case 0:
                this.f2519O_0002.lambda$enabled$0(this.f2520O_0003);
                break;
            default:
                this.f2519O_0002.lambda$disabled$6(this.f2520O_0003);
                break;
        }
    }
}
