package androidx.media3.common;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2267O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f2268O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2269O_0003;

    public /* synthetic */ O_0015(SimpleBasePlayer.State state, Object obj, int i) {
        this.f2267O_0001 = i;
        this.f2268O_0002 = state;
        this.f2269O_0003 = obj;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2267O_0001) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoTextureView$20(this.f2268O_0002, (Size) this.f2269O_0003);
            case 1:
                return SimpleBasePlayer.lambda$setPlaylistMetadata$15(this.f2268O_0002, (MediaMetadata) this.f2269O_0003);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurfaceHolder$18(this.f2268O_0002, (SurfaceHolder) this.f2269O_0003);
            case 3:
                return SimpleBasePlayer.lambda$setVideoSurfaceView$19(this.f2268O_0002, (SurfaceView) this.f2269O_0003);
            case 4:
                return SimpleBasePlayer.lambda$setAudioAttributes$30(this.f2268O_0002, (AudioAttributes) this.f2269O_0003);
            case 5:
                return ((SimpleBasePlayer) this.f2269O_0003).lambda$stop$12(this.f2268O_0002);
            case 6:
                return SimpleBasePlayer.lambda$setPlaybackParameters$11(this.f2268O_0002, (PlaybackParameters) this.f2269O_0003);
            default:
                return SimpleBasePlayer.lambda$setTrackSelectionParameters$14(this.f2268O_0002, (TrackSelectionParameters) this.f2269O_0003);
        }
    }

    public /* synthetic */ O_0015(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state) {
        this.f2267O_0001 = 5;
        this.f2269O_0003 = simpleBasePlayer;
        this.f2268O_0002 = state;
    }
}
