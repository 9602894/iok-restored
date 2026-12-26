package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0037 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2436O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ boolean f2437O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ boolean f2438O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2439O_0006;

    public /* synthetic */ O_0037(Object obj, boolean z, boolean z2, int i) {
        this.f2436O_0001 = i;
        this.f2439O_0006 = obj;
        this.f2437O_0002 = z;
        this.f2438O_0003 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2436O_0001) {
            case 0:
                ((WakeLockManager) this.f2439O_0006).lambda$setEnabled$0(this.f2437O_0002, this.f2438O_0003);
                break;
            default:
                ((WifiLockManager) this.f2439O_0006).lambda$setEnabled$0(this.f2437O_0002, this.f2438O_0003);
                break;
        }
    }
}
