package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2691O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f2692O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ PreCacheHelper.Task f2693O_0003;

    public /* synthetic */ O_0004(PreCacheHelper.DownloadCallback downloadCallback, PreCacheHelper.Task task, int i) {
        this.f2691O_0001 = i;
        this.f2692O_0002 = downloadCallback;
        this.f2693O_0003 = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2691O_0001) {
            case 0:
                this.f2692O_0002.lambda$onDownloadProgress$5(this.f2693O_0003);
                break;
            default:
                this.f2692O_0002.lambda$onDownloadStopped$3(this.f2693O_0003);
                break;
        }
    }
}
