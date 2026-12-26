package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0017 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2492O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2493O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2494O_0003;

    public /* synthetic */ O_0017(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, int i) {
        this.f2492O_0001 = i;
        this.f2493O_0002 = eventTime;
        this.f2494O_0003 = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2492O_0001) {
            case 0:
                ((AnalyticsListener) obj).onDownstreamFormatChanged(this.f2493O_0002, this.f2494O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onUpstreamDiscarded(this.f2493O_0002, this.f2494O_0003);
                break;
        }
    }
}
