package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2668O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ BasePreloadManager f2669O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ MediaSource f2670O_0003;

    public /* synthetic */ O_0002(BasePreloadManager basePreloadManager, MediaSource mediaSource, int i) {
        this.f2668O_0001 = i;
        this.f2669O_0002 = basePreloadManager;
        this.f2670O_0003 = mediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2668O_0001) {
            case 0:
                this.f2669O_0002.lambda$onPreloadCompleted$2(this.f2670O_0003);
                break;
            default:
                this.f2669O_0002.lambda$onPreloadSkipped$5(this.f2670O_0003);
                break;
        }
    }
}
