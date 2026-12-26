package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.google.common.base.O_0026;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2673O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2674O_0002;

    public /* synthetic */ O_0005(Object obj, int i) {
        this.f2673O_0001 = i;
        this.f2674O_0002 = obj;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2673O_0001) {
            case 0:
                return DefaultPreloadManager.Builder.lambda$setLoadControl$5((LoadControl) this.f2674O_0002);
            case 1:
                return DefaultPreloadManager.Builder.lambda$setRenderersFactory$4((RenderersFactory) this.f2674O_0002);
            case 2:
                return DefaultPreloadManager.Builder.lambda$setBandwidthMeter$6((BandwidthMeter) this.f2674O_0002);
            default:
                return DefaultPreloadManager.Builder.lambda$setMediaSourceFactory$3((MediaSource.Factory) this.f2674O_0002);
        }
    }
}
