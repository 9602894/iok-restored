package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0026 implements com.google.common.base.O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2367O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f2368O_0002;

    public /* synthetic */ O_0026(int i, int i2) {
        this.f2367O_0001 = i2;
        this.f2368O_0002 = i;
    }

    @Override // com.google.common.base.O_0004
    public final Object apply(Object obj) {
        switch (this.f2367O_0001) {
            case 0:
                return ExoPlayerImpl.lambda$setAudioSessionId$10(this.f2368O_0002, (Integer) obj);
            case 1:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$2(this.f2368O_0002, (Integer) obj);
            case 2:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$3(this.f2368O_0002, (Integer) obj);
            case 3:
                return StreamVolumeManager.lambda$setVolume$3(this.f2368O_0002, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return StreamVolumeManager.lambda$setStreamType$1(this.f2368O_0002, (StreamVolumeManager.StreamVolumeState) obj);
        }
    }
}
