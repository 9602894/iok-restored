package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Consumer;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2682O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f2683O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ IOException f2684O_0003;

    public /* synthetic */ O_0012(PreCacheHelper.DownloadCallback downloadCallback, IOException iOException, int i) {
        this.f2682O_0001 = i;
        this.f2683O_0002 = downloadCallback;
        this.f2684O_0003 = iOException;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2682O_0001) {
            case 0:
                this.f2683O_0002.lambda$onDownloadStopped$2(this.f2684O_0003, (PreCacheHelper.Listener) obj);
                break;
            default:
                this.f2683O_0002.lambda$onPrepareError$1(this.f2684O_0003, (PreCacheHelper.Listener) obj);
                break;
        }
    }
}
