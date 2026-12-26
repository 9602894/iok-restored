package androidx.media3.exoplayer.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2616O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2617O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2618O_0003;

    public /* synthetic */ O_0010(Object obj, Object obj2, int i) {
        this.f2616O_0001 = i;
        this.f2617O_0002 = obj;
        this.f2618O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2616O_0001) {
            case 0:
                ((DownloadService.DownloadManagerHelper) this.f2617O_0002).lambda$attachService$0((DownloadService) this.f2618O_0003);
                break;
            case 1:
                ((DownloadHelper) this.f2617O_0002).lambda$onMediaPreparationFailed$3((IOException) this.f2618O_0003);
                break;
            default:
                ((DownloadHelper) this.f2617O_0002).lambda$prepare$1((DownloadHelper.Callback) this.f2618O_0003);
                break;
        }
    }
}
