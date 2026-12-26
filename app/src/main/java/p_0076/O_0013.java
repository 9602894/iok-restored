package p_0076;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1004O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f1005O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f1006O_0003;

    public /* synthetic */ O_0013(O_0015 o_0015, String str, int i) {
        this.f1004O_0001 = i;
        this.f1005O_0002 = o_0015;
        this.f1006O_0003 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1004O_0001) {
            case 0:
                this.f1005O_0002.f1015O_0002.evaluateJavascript(this.f1006O_0003, null);
                break;
            default:
                this.f1005O_0002.f1015O_0002.evaluateJavascript(this.f1006O_0003, null);
                break;
        }
    }
}
