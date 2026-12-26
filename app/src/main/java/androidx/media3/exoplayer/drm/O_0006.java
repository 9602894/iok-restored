package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2553O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2554O_0002;

    public /* synthetic */ O_0006(Object obj, int i) {
        this.f2553O_0001 = i;
        this.f2554O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2553O_0001) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.f2554O_0002).lambda$release$1();
                break;
            default:
                ((DefaultDrmSession) this.f2554O_0002).release(null);
                break;
        }
    }
}
