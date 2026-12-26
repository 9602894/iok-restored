package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2724O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ DefaultVideoSink.FrameRendererImpl f2725O_0002;

    public /* synthetic */ O_0006(DefaultVideoSink.FrameRendererImpl frameRendererImpl, int i) {
        this.f2724O_0001 = i;
        this.f2725O_0002 = frameRendererImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2724O_0001) {
            case 0:
                this.f2725O_0002.lambda$renderFrame$1();
                break;
            default:
                this.f2725O_0002.lambda$dropFrame$2();
                break;
        }
    }
}
