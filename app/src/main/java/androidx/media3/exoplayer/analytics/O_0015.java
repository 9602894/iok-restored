package androidx.media3.exoplayer.analytics;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2485O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2486O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ PlaybackException f2487O_0003;

    public /* synthetic */ O_0015(AnalyticsListener.EventTime eventTime, PlaybackException playbackException, int i) {
        this.f2485O_0001 = i;
        this.f2486O_0002 = eventTime;
        this.f2487O_0003 = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2485O_0001) {
            case 0:
                ((AnalyticsListener) obj).onPlayerErrorChanged(this.f2486O_0002, this.f2487O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onPlayerError(this.f2486O_0002, this.f2487O_0003);
                break;
        }
    }
}
