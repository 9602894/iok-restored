package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2734O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ VideoSink.Listener f2735O_0002;

    public /* synthetic */ O_0010(VideoSink.Listener listener, int i) {
        this.f2734O_0001 = i;
        this.f2735O_0002 = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2734O_0001) {
            case 0:
                this.f2735O_0002.onFrameDropped();
                break;
            case 1:
                this.f2735O_0002.onFirstFrameRendered();
                break;
            default:
                this.f2735O_0002.onFrameAvailableForRendering();
                break;
        }
    }
}
