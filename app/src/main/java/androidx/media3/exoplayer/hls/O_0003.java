package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.PlayerMessage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Consumer, PlayerMessage.Target {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Object f2577O_0001;

    public /* synthetic */ O_0003(Object obj) {
        this.f2577O_0001 = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        HlsInterstitialsAdsLoader.lambda$startLoadingAssetList$5((HlsInterstitialsAdsLoader.AssetListData) this.f2577O_0001, (HlsInterstitialsAdsLoader.Listener) obj);
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i, Object obj) {
        ((HlsInterstitialsAdsLoader.RunnableAtPosition) this.f2577O_0001).run();
    }
}
