package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2347O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f2348O_0002;

    public /* synthetic */ O_0015(RenderersFactory renderersFactory, int i) {
        this.f2347O_0001 = i;
        this.f2348O_0002 = renderersFactory;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2347O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$setRenderersFactory$16(this.f2348O_0002);
            case 1:
                return ExoPlayer.Builder.lambda$new$6(this.f2348O_0002);
            case 2:
                return ExoPlayer.Builder.lambda$new$2(this.f2348O_0002);
            default:
                return ExoPlayer.Builder.lambda$new$8(this.f2348O_0002);
        }
    }
}
