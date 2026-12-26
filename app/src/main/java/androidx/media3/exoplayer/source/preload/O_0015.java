package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2694O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreCacheHelper.ReleasableExecutorSupplier f2695O_0002;

    public /* synthetic */ O_0015(PreCacheHelper.ReleasableExecutorSupplier releasableExecutorSupplier, int i) {
        this.f2694O_0001 = i;
        this.f2695O_0002 = releasableExecutorSupplier;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2694O_0001) {
            case 0:
                this.f2695O_0002.lambda$onExecutorReleased$0();
                break;
            default:
                this.f2695O_0002.onExecutorReleased();
                break;
        }
    }
}
