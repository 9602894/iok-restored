package androidx.media3.exoplayer.audio;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2528O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f2529O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Exception f2530O_0003;

    public /* synthetic */ O_0005(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc, int i) {
        this.f2528O_0001 = i;
        this.f2529O_0002 = eventDispatcher;
        this.f2530O_0003 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2528O_0001) {
            case 0:
                this.f2529O_0002.lambda$audioCodecError$9(this.f2530O_0003);
                break;
            default:
                this.f2529O_0002.lambda$audioSinkError$8(this.f2530O_0003);
                break;
        }
    }
}
