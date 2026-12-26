package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2440O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2441O_0002;

    public /* synthetic */ O_0002(AnalyticsListener.EventTime eventTime, int i) {
        this.f2440O_0001 = i;
        this.f2441O_0002 = eventTime;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2440O_0001) {
            case 0:
                ((AnalyticsListener) obj).onPlayerReleased(this.f2441O_0002);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmKeysRemoved(this.f2441O_0002);
                break;
            case 2:
                ((AnalyticsListener) obj).onDrmKeysRestored(this.f2441O_0002);
                break;
            case 3:
                ((AnalyticsListener) obj).onSeekStarted(this.f2441O_0002);
                break;
            case 4:
                ((AnalyticsListener) obj).onDrmKeysLoaded(this.f2441O_0002);
                break;
            default:
                ((AnalyticsListener) obj).onDrmSessionReleased(this.f2441O_0002);
                break;
        }
    }
}
