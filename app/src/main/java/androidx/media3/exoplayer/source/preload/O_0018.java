package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaPeriod;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0018 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2698O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ PreloadMediaSource.PreloadMediaPeriodCallback f2699O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ MediaPeriod f2700O_0003;

    public /* synthetic */ O_0018(PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod, int i) {
        this.f2698O_0001 = i;
        this.f2699O_0002 = preloadMediaPeriodCallback;
        this.f2700O_0003 = mediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2698O_0001) {
            case 0:
                this.f2699O_0002.lambda$onPrepared$0(this.f2700O_0003);
                break;
            default:
                this.f2699O_0002.lambda$onContinueLoadingRequested$1(this.f2700O_0003);
                break;
        }
    }
}
