package androidx.media3.exoplayer.scheduler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2629O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f2630O_0002;

    public /* synthetic */ O_0001(RequirementsWatcher.NetworkCallback networkCallback, int i) {
        this.f2629O_0001 = i;
        this.f2630O_0002 = networkCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2629O_0001) {
            case 0:
                this.f2630O_0002.lambda$postCheckRequirements$0();
                break;
            default:
                this.f2630O_0002.lambda$postRecheckNotMetNetworkRequirements$1();
                break;
        }
    }
}
