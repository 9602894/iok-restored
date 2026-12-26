package androidx.media3.exoplayer;

import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0017 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2351O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ BandwidthMeter f2352O_0002;

    public /* synthetic */ O_0017(BandwidthMeter bandwidthMeter, int i) {
        this.f2351O_0001 = i;
        this.f2352O_0002 = bandwidthMeter;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2351O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.f2352O_0002);
            default:
                return ExoPlayer.Builder.lambda$new$12(this.f2352O_0002);
        }
    }
}
