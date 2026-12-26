package androidx.media3.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0022 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2280O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f2281O_0002;

    public /* synthetic */ O_0022(SimpleBasePlayer.State state, int i) {
        this.f2280O_0001 = i;
        this.f2281O_0002 = state;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2280O_0001) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoSurface$17(this.f2281O_0002);
            case 1:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$25(this.f2281O_0002);
            case 2:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$26(this.f2281O_0002);
            case 3:
                return SimpleBasePlayer.lambda$release$13(this.f2281O_0002);
            case 4:
                return SimpleBasePlayer.lambda$clearVideoOutput$21(this.f2281O_0002);
            case 5:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$24(this.f2281O_0002);
            case 6:
                return SimpleBasePlayer.lambda$prepare$7(this.f2281O_0002);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$27(this.f2281O_0002);
        }
    }
}
