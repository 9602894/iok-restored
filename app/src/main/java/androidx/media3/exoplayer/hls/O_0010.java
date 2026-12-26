package androidx.media3.exoplayer.hls;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2589O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2590O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2591O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f2592O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Object f2593O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ Object f2594O_0009;

    public /* synthetic */ O_0010(int i, Object obj, int i2, Object obj2, int i3, Object obj3) {
        this.f2589O_0001 = i3;
        this.f2593O_0005 = obj;
        this.f2590O_0002 = obj2;
        this.f2591O_0003 = i;
        this.f2592O_0006 = i2;
        this.f2594O_0009 = obj3;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2589O_0001) {
            case 0:
                ((HlsInterstitialsAdsLoader.Listener) obj).onMetadata((MediaItem) this.f2593O_0005, this.f2590O_0002, this.f2591O_0003, this.f2592O_0006, (Metadata) this.f2594O_0009);
                break;
            default:
                HlsInterstitialsAdsLoader.lambda$handlePrepareError$3((AdsMediaSource) this.f2593O_0005, this.f2590O_0002, this.f2591O_0003, this.f2592O_0006, (IOException) this.f2594O_0009, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
        }
    }
}
