package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2688O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2689O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2690O_0003;

    public /* synthetic */ O_0013(Object obj, Object obj2, int i) {
        this.f2688O_0001 = i;
        this.f2689O_0002 = obj;
        this.f2690O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2688O_0001) {
            case 0:
                ((PreCacheHelper.DownloadCallback) this.f2689O_0002).lambda$notifyListeners$6((Consumer) this.f2690O_0003);
                break;
            default:
                ((PreloadMediaSource) this.f2689O_0002).lambda$onChildSourceInfoRefreshed$2((Timeline) this.f2690O_0003);
                break;
        }
    }
}
