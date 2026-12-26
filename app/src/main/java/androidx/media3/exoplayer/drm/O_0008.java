package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2555O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f2556O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f2557O_0003;

    public /* synthetic */ O_0008(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
        this.f2555O_0001 = i;
        this.f2556O_0002 = eventDispatcher;
        this.f2557O_0003 = drmSessionEventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2555O_0001) {
            case 0:
                this.f2556O_0002.lambda$drmKeysRemoved$4(this.f2557O_0003);
                break;
            case 1:
                this.f2556O_0002.lambda$drmKeysRestored$3(this.f2557O_0003);
                break;
            case 2:
                this.f2556O_0002.lambda$drmKeysLoaded$1(this.f2557O_0003);
                break;
            default:
                this.f2556O_0002.lambda$drmSessionReleased$5(this.f2557O_0003);
                break;
        }
    }
}
