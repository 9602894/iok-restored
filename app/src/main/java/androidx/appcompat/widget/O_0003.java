package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2152O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2153O_0002;

    public /* synthetic */ O_0003(Toolbar toolbar, int i) {
        this.f2152O_0001 = i;
        this.f2153O_0002 = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2152O_0001) {
            case 0:
                this.f2153O_0002.collapseActionView();
                break;
            default:
                this.f2153O_0002.invalidateMenu();
                break;
        }
    }
}
