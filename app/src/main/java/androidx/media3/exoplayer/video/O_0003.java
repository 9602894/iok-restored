package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2722O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2723O_0002;

    public /* synthetic */ O_0003(Object obj, int i) {
        this.f2722O_0001 = i;
        this.f2723O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2722O_0001) {
            case 0:
                ((DefaultVideoSink) this.f2723O_0002).lambda$handleInputFrame$2();
                break;
            default:
                ((PlaybackVideoGraphWrapper) this.f2723O_0002).lambda$flush$1();
                break;
        }
    }
}
