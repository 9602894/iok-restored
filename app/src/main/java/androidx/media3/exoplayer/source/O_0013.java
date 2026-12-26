package androidx.media3.exoplayer.source;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2646O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ ProgressiveMediaPeriod f2647O_0002;

    public /* synthetic */ O_0013(ProgressiveMediaPeriod progressiveMediaPeriod, int i) {
        this.f2646O_0001 = i;
        this.f2647O_0002 = progressiveMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2646O_0001) {
            case 0:
                this.f2647O_0002.lambda$onLengthKnown$2();
                break;
            case 1:
                this.f2647O_0002.maybeFinishPrepare();
                break;
            default:
                this.f2647O_0002.lambda$new$0();
                break;
        }
    }
}
