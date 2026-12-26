package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2666O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2667O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f2666O_0001 = i;
        this.f2667O_0002 = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2666O_0001) {
            case 0:
                BasePreloadManager.lambda$onPreloadCompleted$1((MediaSource) this.f2667O_0002, (PreloadManagerListener) obj);
                break;
            default:
                ((PreloadManagerListener) obj).onError((PreloadException) this.f2667O_0002);
                break;
        }
    }
}
