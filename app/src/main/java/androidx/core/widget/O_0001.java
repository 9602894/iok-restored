package androidx.core.widget;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2226O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ ContentLoadingProgressBar f2227O_0002;

    public /* synthetic */ O_0001(ContentLoadingProgressBar contentLoadingProgressBar, int i) {
        this.f2226O_0001 = i;
        this.f2227O_0002 = contentLoadingProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2226O_0001) {
            case 0:
                this.f2227O_0002.lambda$new$0();
                break;
            case 1:
                this.f2227O_0002.lambda$new$1();
                break;
            case 2:
                this.f2227O_0002.showOnUiThread();
                break;
            default:
                this.f2227O_0002.hideOnUiThread();
                break;
        }
    }
}
