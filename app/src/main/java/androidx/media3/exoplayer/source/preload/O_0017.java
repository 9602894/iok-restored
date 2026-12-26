package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0017 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2696O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreloadMediaSource f2697O_0002;

    public /* synthetic */ O_0017(PreloadMediaSource preloadMediaSource, int i) {
        this.f2696O_0001 = i;
        this.f2697O_0002 = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2696O_0001) {
            case 0:
                this.f2697O_0002.lambda$releasePreloadMediaSource$3();
                break;
            case 1:
                this.f2697O_0002.lambda$clear$1();
                break;
            default:
                this.f2697O_0002.checkForPreloadError();
                break;
        }
    }
}
