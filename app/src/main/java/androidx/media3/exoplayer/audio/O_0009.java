package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2531O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ boolean f2532O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2533O_0003;

    public /* synthetic */ O_0009(int i, Object obj, boolean z) {
        this.f2531O_0001 = i;
        this.f2533O_0003 = obj;
        this.f2532O_0002 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2531O_0001) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.f2533O_0003).lambda$skipSilenceEnabledChanged$7(this.f2532O_0002);
                break;
            case 1:
                ((DownloadHelper) this.f2533O_0003).lambda$onMediaPrepared$2(this.f2532O_0002);
                break;
            default:
                ((PreCacheHelper) this.f2533O_0003).lambda$release$2(this.f2532O_0002);
                break;
        }
    }
}
