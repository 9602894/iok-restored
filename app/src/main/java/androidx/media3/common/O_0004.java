package androidx.media3.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2261O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f2262O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2263O_0003;

    public /* synthetic */ O_0004(SimpleBasePlayer.State state, int i, int i2) {
        this.f2261O_0001 = i2;
        this.f2262O_0002 = state;
        this.f2263O_0003 = i;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2261O_0001) {
            case 0:
                return SimpleBasePlayer.lambda$setDeviceVolume$22(this.f2262O_0002, this.f2263O_0003);
            case 1:
                return SimpleBasePlayer.lambda$setDeviceVolume$23(this.f2262O_0002, this.f2263O_0003);
            default:
                return SimpleBasePlayer.lambda$setRepeatMode$8(this.f2262O_0002, this.f2263O_0003);
        }
    }
}
