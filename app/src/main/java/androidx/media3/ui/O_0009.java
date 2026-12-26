package androidx.media3.ui;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2774O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PlayerControlViewLayoutManager f2775O_0002;

    public /* synthetic */ O_0009(PlayerControlViewLayoutManager playerControlViewLayoutManager, int i) {
        this.f2774O_0001 = i;
        this.f2775O_0002 = playerControlViewLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2774O_0001) {
            case 0:
                this.f2775O_0002.updateLayoutForSizeChange();
                break;
            case 1:
                this.f2775O_0002.onLayoutWidthChanged();
                break;
            case 2:
                this.f2775O_0002.showAllBars();
                break;
            case 3:
                this.f2775O_0002.hideAllBars();
                break;
            case 4:
                this.f2775O_0002.hideProgressBar();
                break;
            case 5:
                this.f2775O_0002.hideMainBar();
                break;
            default:
                this.f2775O_0002.hideController();
                break;
        }
    }
}
