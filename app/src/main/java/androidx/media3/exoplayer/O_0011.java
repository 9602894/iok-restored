package androidx.media3.exoplayer;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0011 implements com.google.common.base.O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2345O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2346O_0002;

    public /* synthetic */ O_0011(Object obj, int i) {
        this.f2345O_0001 = i;
        this.f2346O_0002 = obj;
    }

    @Override // com.google.common.base.O_0004
    public final Object apply(Object obj) {
        switch (this.f2345O_0001) {
            case 0:
                return ExoPlayer.Builder.lambda$setAnalyticsCollector$21((AnalyticsCollector) this.f2346O_0002, (Clock) obj);
            case 1:
                return ExoPlayer.Builder.lambda$new$13((AnalyticsCollector) this.f2346O_0002, (Clock) obj);
            default:
                return ((StreamVolumeManager) this.f2346O_0002).lambda$release$12((StreamVolumeManager.StreamVolumeState) obj);
        }
    }
}
