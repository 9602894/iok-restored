package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0060 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2433O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ boolean f2434O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2435O_0003;

    public /* synthetic */ O_0060(int i, Object obj, boolean z) {
        this.f2433O_0001 = i;
        this.f2435O_0003 = obj;
        this.f2434O_0002 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2433O_0001) {
            case 0:
                ((WakeLockManager) this.f2435O_0003).lambda$setStayAwake$1(this.f2434O_0002);
                break;
            default:
                ((WifiLockManager) this.f2435O_0003).lambda$setStayAwake$1(this.f2434O_0002);
                break;
        }
    }
}
