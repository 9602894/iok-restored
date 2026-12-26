package androidx.media3.exoplayer.audio;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2525O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f2526O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ AudioSink.AudioTrackConfig f2527O_0003;

    public /* synthetic */ O_0006(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig, int i) {
        this.f2525O_0001 = i;
        this.f2526O_0002 = eventDispatcher;
        this.f2527O_0003 = audioTrackConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2525O_0001) {
            case 0:
                this.f2526O_0002.lambda$audioTrackInitialized$10(this.f2527O_0003);
                break;
            default:
                this.f2526O_0002.lambda$audioTrackReleased$11(this.f2527O_0003);
                break;
        }
    }
}
