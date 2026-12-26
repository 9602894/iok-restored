package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2685O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f2686O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2687O_0003;

    public /* synthetic */ O_0014(PreCacheHelper.DownloadCallback downloadCallback, Object obj, int i) {
        this.f2685O_0001 = i;
        this.f2686O_0002 = downloadCallback;
        this.f2687O_0003 = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2685O_0001) {
            case 0:
                this.f2686O_0002.lambda$onPrepared$0((MediaItem) this.f2687O_0003, (PreCacheHelper.Listener) obj);
                break;
            default:
                this.f2686O_0002.lambda$onDownloadProgress$4((PreCacheHelper.Task) this.f2687O_0003, (PreCacheHelper.Listener) obj);
                break;
        }
    }
}
