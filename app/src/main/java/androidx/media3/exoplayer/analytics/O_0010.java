package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2457O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2458O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2459O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ long f2460O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ long f2461O_0005;

    public /* synthetic */ O_0010(AnalyticsListener.EventTime eventTime, int i, long j, long j2, int i2) {
        this.f2457O_0001 = i2;
        this.f2458O_0002 = eventTime;
        this.f2459O_0003 = i;
        this.f2460O_0006 = j;
        this.f2461O_0005 = j2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2457O_0001) {
            case 0:
                ((AnalyticsListener) obj).onBandwidthEstimate(this.f2458O_0002, this.f2459O_0003, this.f2460O_0006, this.f2461O_0005);
                break;
            default:
                ((AnalyticsListener) obj).onAudioUnderrun(this.f2458O_0002, this.f2459O_0003, this.f2460O_0006, this.f2461O_0005);
                break;
        }
    }
}
