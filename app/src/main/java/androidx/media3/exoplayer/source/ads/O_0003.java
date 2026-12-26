package androidx.media3.exoplayer.source.ads;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2656O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource f2657O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f2658O_0003;

    public /* synthetic */ O_0003(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener, int i) {
        this.f2656O_0001 = i;
        this.f2657O_0002 = adsMediaSource;
        this.f2658O_0003 = componentListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2656O_0001) {
            case 0:
                this.f2657O_0002.lambda$prepareSourceInternal$0(this.f2658O_0003);
                break;
            default:
                this.f2657O_0002.lambda$releaseSourceInternal$1(this.f2658O_0003);
                break;
        }
    }
}
