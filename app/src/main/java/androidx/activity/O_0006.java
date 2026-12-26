package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2143O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2144O_0002;

    public /* synthetic */ O_0006(Object obj, int i) {
        this.f2143O_0001 = i;
        this.f2144O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2143O_0001) {
            case 0:
                ((ComponentActivity.ReportFullyDrawnExecutorApi16Impl) this.f2144O_0002).lambda$execute$0();
                break;
            case 1:
                ((ComponentActivity) this.f2144O_0002).invalidateMenu();
                break;
            case 2:
                ComponentDialog.onBackPressedDispatcher$lambda$1((ComponentDialog) this.f2144O_0002);
                break;
            default:
                FullyDrawnReporter.reportRunnable$lambda$2((FullyDrawnReporter) this.f2144O_0002);
                break;
        }
    }
}
