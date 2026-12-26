package androidx.profileinstaller;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2792O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ ProfileInstaller.DiagnosticsCallback f2793O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2794O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2795O_0006;

    public /* synthetic */ O_0001(ProfileInstaller.DiagnosticsCallback diagnosticsCallback, int i, Object obj, int i2) {
        this.f2792O_0001 = i2;
        this.f2793O_0002 = diagnosticsCallback;
        this.f2794O_0003 = i;
        this.f2795O_0006 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2792O_0001) {
            case 0:
                this.f2793O_0002.onResultReceived(this.f2794O_0003, this.f2795O_0006);
                break;
            default:
                this.f2793O_0002.onDiagnosticReceived(this.f2794O_0003, this.f2795O_0006);
                break;
        }
    }
}
