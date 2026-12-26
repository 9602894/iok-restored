package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2534O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ String f2535O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f2536O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ long f2537O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Object f2538O_0005;

    public /* synthetic */ O_0008(Object obj, String str, long j, long j2, int i) {
        this.f2534O_0001 = i;
        this.f2538O_0005 = obj;
        this.f2535O_0002 = str;
        this.f2536O_0003 = j;
        this.f2537O_0006 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2534O_0001) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.f2538O_0005).lambda$decoderInitialized$1(this.f2535O_0002, this.f2536O_0003, this.f2537O_0006);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f2538O_0005).lambda$decoderInitialized$1(this.f2535O_0002, this.f2536O_0003, this.f2537O_0006);
                break;
        }
    }
}
