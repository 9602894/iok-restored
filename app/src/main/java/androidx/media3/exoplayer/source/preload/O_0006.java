package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2671O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2672O_0002;

    public /* synthetic */ O_0006(Object obj, int i) {
        this.f2671O_0001 = i;
        this.f2672O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2671O_0001) {
            case 0:
                ((DefaultPreloadManager) this.f2672O_0002).lambda$releaseInternal$1();
                break;
            default:
                ((PreCacheHelper) this.f2672O_0002).lambda$stop$1();
                break;
        }
    }
}
