package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2736O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f2737O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f2738O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f2739O_0006;

    public /* synthetic */ O_0013(VideoRendererEventListener.EventDispatcher eventDispatcher, int i, long j) {
        this.f2737O_0002 = eventDispatcher;
        this.f2739O_0006 = i;
        this.f2738O_0003 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2736O_0001) {
            case 0:
                this.f2737O_0002.lambda$droppedFrames$3(this.f2739O_0006, this.f2738O_0003);
                break;
            default:
                this.f2737O_0002.lambda$reportVideoFrameProcessingOffset$4(this.f2738O_0003, this.f2739O_0006);
                break;
        }
    }

    public /* synthetic */ O_0013(VideoRendererEventListener.EventDispatcher eventDispatcher, long j, int i) {
        this.f2737O_0002 = eventDispatcher;
        this.f2738O_0003 = j;
        this.f2739O_0006 = i;
    }
}
