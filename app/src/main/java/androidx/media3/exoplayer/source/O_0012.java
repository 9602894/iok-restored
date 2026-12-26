package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2641O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f2642O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f2643O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2644O_0006;

    public /* synthetic */ O_0012(MediaSourceEventListener.EventDispatcher eventDispatcher, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f2641O_0001 = i;
        this.f2642O_0002 = eventDispatcher;
        this.f2643O_0003 = loadEventInfo;
        this.f2644O_0006 = mediaLoadData;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f2641O_0001) {
            case 0:
                this.f2642O_0002.lambda$loadCompleted$1(this.f2643O_0003, this.f2644O_0006, (MediaSourceEventListener) obj);
                break;
            default:
                this.f2642O_0002.lambda$loadCanceled$2(this.f2643O_0003, this.f2644O_0006, (MediaSourceEventListener) obj);
                break;
        }
    }
}
