package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2663O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2664O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2665O_0003;

    public /* synthetic */ O_0005(Object obj, Object obj2, int i) {
        this.f2663O_0001 = i;
        this.f2664O_0002 = obj;
        this.f2665O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2663O_0001) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.f2664O_0002).lambda$onPrepareComplete$0((MediaSource.MediaPeriodId) this.f2665O_0003);
                break;
            case 1:
                ((AdsMediaSource.ComponentListener) this.f2664O_0002).lambda$onAdPlaybackState$0((AdPlaybackState) this.f2665O_0003);
                break;
            default:
                ((AdsMediaSource) this.f2664O_0002).lambda$onChildSourceInfoRefreshed$2((Timeline) this.f2665O_0003);
                break;
        }
    }
}
