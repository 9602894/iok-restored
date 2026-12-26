package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0083 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2392O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f2393O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Pair f2394O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2395O_0006;

    public /* synthetic */ O_0083(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData, int i) {
        this.f2392O_0001 = i;
        this.f2393O_0002 = forwardingEventListener;
        this.f2394O_0003 = pair;
        this.f2395O_0006 = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2392O_0001) {
            case 0:
                this.f2393O_0002.lambda$onUpstreamDiscarded$4(this.f2394O_0003, this.f2395O_0006);
                break;
            default:
                this.f2393O_0002.lambda$onDownstreamFormatChanged$5(this.f2394O_0003, this.f2395O_0006);
                break;
        }
    }
}
