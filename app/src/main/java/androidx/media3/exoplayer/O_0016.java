package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0016 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2349O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f2350O_0002;

    public /* synthetic */ O_0016(MediaSource.Factory factory, int i) {
        this.f2349O_0001 = i;
        this.f2350O_0002 = factory;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2349O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$new$7(this.f2350O_0002);
            case 1:
                return ExoPlayer.Builder.lambda$new$9(this.f2350O_0002);
            case 2:
                return ExoPlayer.Builder.lambda$new$5(this.f2350O_0002);
            default:
                return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.f2350O_0002);
        }
    }
}
