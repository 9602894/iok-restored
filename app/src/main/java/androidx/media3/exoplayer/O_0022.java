package androidx.media3.exoplayer;

import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0022 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2353O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ TrackSelector f2354O_0002;

    public /* synthetic */ O_0022(TrackSelector trackSelector, int i) {
        this.f2353O_0001 = i;
        this.f2354O_0002 = trackSelector;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2353O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$new$10(this.f2354O_0002);
            default:
                return ExoPlayer.Builder.lambda$setTrackSelector$18(this.f2354O_0002);
        }
    }
}
