package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0057 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2407O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f2408O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Pair f2409O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f2410O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2411O_0005;

    public /* synthetic */ O_0057(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f2407O_0001 = i;
        this.f2408O_0002 = forwardingEventListener;
        this.f2409O_0003 = pair;
        this.f2410O_0006 = loadEventInfo;
        this.f2411O_0005 = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2407O_0001) {
            case 0:
                this.f2408O_0002.lambda$onLoadCanceled$2(this.f2409O_0003, this.f2410O_0006, this.f2411O_0005);
                break;
            default:
                this.f2408O_0002.lambda$onLoadCompleted$1(this.f2409O_0003, this.f2410O_0006, this.f2411O_0005);
                break;
        }
    }
}
