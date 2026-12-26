package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.collect.O_0049;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2659O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2660O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2661O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2662O_0006;

    public /* synthetic */ O_0006(Object obj, int i, Object obj2, Object obj3) {
        this.f2659O_0001 = i;
        this.f2660O_0002 = obj;
        this.f2661O_0003 = obj2;
        this.f2662O_0006 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2659O_0001) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.f2660O_0002).lambda$onPrepareError$1((MediaSource.MediaPeriodId) this.f2661O_0003, (IOException) this.f2662O_0006);
                break;
            default:
                ((ServerSideAdInsertionMediaSource) this.f2660O_0002).lambda$setAdPlaybackStates$0((O_0049) this.f2661O_0003, (Timeline) this.f2662O_0006);
                break;
        }
    }
}
