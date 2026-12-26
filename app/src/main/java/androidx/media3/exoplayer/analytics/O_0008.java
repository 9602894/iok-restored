package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2454O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2455O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2456O_0003;

    public /* synthetic */ O_0008(AnalyticsListener.EventTime eventTime, int i, int i2) {
        this.f2454O_0001 = i2;
        this.f2455O_0002 = eventTime;
        this.f2456O_0003 = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2454O_0001) {
            case 0:
                ((AnalyticsListener) obj).onTimelineChanged(this.f2455O_0002, this.f2456O_0003);
                break;
            case 1:
                ((AnalyticsListener) obj).onPlaybackSuppressionReasonChanged(this.f2455O_0002, this.f2456O_0003);
                break;
            case 2:
                ((AnalyticsListener) obj).onPlaybackStateChanged(this.f2455O_0002, this.f2456O_0003);
                break;
            case 3:
                DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$64(this.f2455O_0002, this.f2456O_0003, (AnalyticsListener) obj);
                break;
            case 4:
                ((AnalyticsListener) obj).onAudioSessionIdChanged(this.f2455O_0002, this.f2456O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onRepeatModeChanged(this.f2455O_0002, this.f2456O_0003);
                break;
        }
    }
}
