package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2448O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2449O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ boolean f2450O_0003;

    public /* synthetic */ O_0005(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        this.f2448O_0001 = i;
        this.f2449O_0002 = eventTime;
        this.f2450O_0003 = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2448O_0001) {
            case 0:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$35(this.f2449O_0002, this.f2450O_0003, (AnalyticsListener) obj);
                break;
            case 1:
                ((AnalyticsListener) obj).onSkipSilenceEnabledChanged(this.f2449O_0002, this.f2450O_0003);
                break;
            case 2:
                ((AnalyticsListener) obj).onIsPlayingChanged(this.f2449O_0002, this.f2450O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onShuffleModeChanged(this.f2449O_0002, this.f2450O_0003);
                break;
        }
    }
}
