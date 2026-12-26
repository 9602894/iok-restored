package androidx.media3.exoplayer.hls;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2581O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2582O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2583O_0003;

    public /* synthetic */ O_0009(Object obj, Object obj2, int i) {
        this.f2581O_0001 = i;
        this.f2582O_0002 = obj;
        this.f2583O_0003 = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2581O_0001) {
            case 0:
                ((HlsInterstitialsAdsLoader.LoaderCallback) this.f2582O_0002).lambda$onLoadCompleted$0((HlsInterstitialsAdsLoader.AssetList) this.f2583O_0003, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$stop$4((AdsMediaSource) this.f2582O_0002, (AdPlaybackState) this.f2583O_0003, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
