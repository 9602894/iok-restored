package androidx.media3.exoplayer.source.preload;

import com.google.common.base.O_0021;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2677O_0001;

    public /* synthetic */ O_0008(int i) {
        this.f2677O_0001 = i;
    }

    @Override // com.google.common.base.O_0021
    public final boolean apply(Object obj) {
        DefaultPreloadManager.PreloadStatus preloadStatus = (DefaultPreloadManager.PreloadStatus) obj;
        switch (this.f2677O_0001) {
            case 0:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onTracksSelected$1(preloadStatus);
            default:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onSourcePrepared$0(preloadStatus);
        }
    }
}
