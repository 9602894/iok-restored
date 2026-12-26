package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0022 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2495O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2496O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f2497O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2498O_0006;

    public /* synthetic */ O_0022(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f2495O_0001 = i;
        this.f2496O_0002 = eventTime;
        this.f2497O_0003 = loadEventInfo;
        this.f2498O_0006 = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2495O_0001) {
            case 0:
                ((AnalyticsListener) obj).onLoadCanceled(this.f2496O_0002, this.f2497O_0003, this.f2498O_0006);
                break;
            default:
                ((AnalyticsListener) obj).onLoadCompleted(this.f2496O_0002, this.f2497O_0003, this.f2498O_0006);
                break;
        }
    }
}
