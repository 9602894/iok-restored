package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2332O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2333O_0002;

    public /* synthetic */ O_0002(Object obj, int i) {
        this.f2332O_0001 = i;
        this.f2333O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2332O_0001) {
            case 0:
                ((AudioBecomingNoisyManager.AudioBecomingNoisyReceiver) this.f2333O_0002).callListenerIfEnabled();
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi23) this.f2333O_0002).lambda$disable$2();
                break;
            case 2:
                ((DefaultSuitableOutputChecker.ImplApi35) this.f2333O_0002).lambda$disable$2();
                break;
            case 3:
                ((ExoPlayerImpl) this.f2333O_0002).lambda$new$3();
                break;
            case 4:
                ((StreamVolumeManager.VolumeChangeReceiver) this.f2333O_0002).lambda$onReceive$0();
                break;
            default:
                ((MetadataRetriever) this.f2333O_0002).lambda$close$2();
                break;
        }
    }
}
