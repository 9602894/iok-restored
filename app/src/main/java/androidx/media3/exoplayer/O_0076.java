package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0076 implements com.google.common.base.O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2420O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2421O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2422O_0003;

    public /* synthetic */ O_0076(Object obj, int i, int i2) {
        this.f2420O_0001 = i2;
        this.f2421O_0002 = obj;
        this.f2422O_0003 = i;
    }

    @Override // com.google.common.base.O_0004
    public final Object apply(Object obj) {
        switch (this.f2420O_0001) {
            case 0:
                return ((StreamVolumeManager) this.f2421O_0002).lambda$increaseVolume$6(this.f2422O_0003, (StreamVolumeManager.StreamVolumeState) obj);
            case 1:
                return ((StreamVolumeManager) this.f2421O_0002).lambda$decreaseVolume$8(this.f2422O_0003, (StreamVolumeManager.StreamVolumeState) obj);
            case 2:
                return ((StreamVolumeManager) this.f2421O_0002).lambda$setStreamType$2(this.f2422O_0003, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return ((ExoPlayerImpl) this.f2421O_0002).lambda$setAudioSessionId$11(this.f2422O_0003, (Integer) obj);
        }
    }
}
