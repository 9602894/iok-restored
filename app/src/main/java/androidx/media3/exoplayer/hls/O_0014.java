package androidx.media3.exoplayer.hls;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2597O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2598O_0002;

    public /* synthetic */ O_0014(Object obj, int i) {
        this.f2597O_0001 = i;
        this.f2598O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2597O_0001) {
            case 0:
                ((HlsSampleStreamWrapper) this.f2598O_0002).maybeFinishPrepare();
                break;
            case 1:
                ((HlsSampleStreamWrapper) this.f2598O_0002).onTracksEnded();
                break;
            default:
                ((HlsSampleStreamWrapper.Callback) this.f2598O_0002).onPrepared();
                break;
        }
    }
}
