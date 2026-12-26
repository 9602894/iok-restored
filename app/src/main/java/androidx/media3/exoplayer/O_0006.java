package androidx.media3.exoplayer;

import android.content.Context;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2335O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Context f2336O_0002;

    public /* synthetic */ O_0006(Context context, int i) {
        this.f2335O_0001 = i;
        this.f2336O_0002 = context;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2335O_0001) {
            case 0:
                return AudioManagerCompat.getAudioManager(this.f2336O_0002);
            case 1:
                return ExoPlayer.Builder.lambda$new$0(this.f2336O_0002);
            case 2:
                return ExoPlayer.Builder.lambda$new$1(this.f2336O_0002);
            case 3:
                return ExoPlayer.Builder.lambda$new$3(this.f2336O_0002);
            case 4:
                return ExoPlayer.Builder.lambda$new$14(this.f2336O_0002);
            case 5:
                return DefaultBandwidthMeter.getSingletonInstance(this.f2336O_0002);
            default:
                return ExoPlayer.Builder.lambda$new$4(this.f2336O_0002);
        }
    }
}
