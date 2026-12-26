package androidx.media3.exoplayer.hls;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2584O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2585O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2586O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f2587O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Object f2588O_0005;

    public /* synthetic */ O_0008(int i, Object obj, Object obj2, int i2, int i3) {
        this.f2584O_0001 = i3;
        this.f2588O_0005 = obj;
        this.f2585O_0002 = obj2;
        this.f2586O_0003 = i;
        this.f2587O_0006 = i2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2584O_0001) {
            case 0:
                ((HlsInterstitialsAdsLoader.Listener) obj).onAdCompleted((MediaItem) this.f2588O_0005, this.f2585O_0002, this.f2586O_0003, this.f2587O_0006);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$handlePrepareComplete$2((AdsMediaSource) this.f2588O_0005, this.f2585O_0002, this.f2586O_0003, this.f2587O_0006, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
