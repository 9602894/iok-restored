package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2343O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LoadControl f2344O_0002;

    public /* synthetic */ O_0004(LoadControl loadControl, int i) {
        this.f2343O_0001 = i;
        this.f2344O_0002 = loadControl;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2343O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$setLoadControl$19(this.f2344O_0002);
            default:
                return ExoPlayer.Builder.lambda$new$11(this.f2344O_0002);
        }
    }
}
