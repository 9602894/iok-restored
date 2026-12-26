package androidx.media3.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2252O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f2253O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ boolean f2254O_0003;

    public /* synthetic */ O_0012(SimpleBasePlayer.State state, boolean z, int i) {
        this.f2252O_0001 = i;
        this.f2253O_0002 = state;
        this.f2254O_0003 = z;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2252O_0001) {
            case 0:
                return SimpleBasePlayer.lambda$setPlayWhenReady$1(this.f2253O_0002, this.f2254O_0003);
            case 1:
                return SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.f2253O_0002, this.f2254O_0003);
            case 2:
                return SimpleBasePlayer.lambda$setDeviceMuted$28(this.f2253O_0002, this.f2254O_0003);
            default:
                return SimpleBasePlayer.lambda$setDeviceMuted$29(this.f2253O_0002, this.f2254O_0003);
        }
    }
}
