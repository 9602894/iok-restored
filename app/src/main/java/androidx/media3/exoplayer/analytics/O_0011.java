package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0011 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2481O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2482O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f2483O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f2484O_0006;

    public /* synthetic */ O_0011(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.f2482O_0002 = eventTime;
        this.f2484O_0006 = i;
        this.f2483O_0003 = j;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2481O_0001) {
            case 0:
                ((AnalyticsListener) obj).onDroppedVideoFrames(this.f2482O_0002, this.f2484O_0006, this.f2483O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onVideoFrameProcessingOffset(this.f2482O_0002, this.f2483O_0003, this.f2484O_0006);
                break;
        }
    }

    public /* synthetic */ O_0011(AnalyticsListener.EventTime eventTime, long j, int i) {
        this.f2482O_0002 = eventTime;
        this.f2483O_0003 = j;
        this.f2484O_0006 = i;
    }
}
