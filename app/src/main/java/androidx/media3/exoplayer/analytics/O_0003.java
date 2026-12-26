package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2442O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2443O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f2444O_0003;

    public /* synthetic */ O_0003(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, int i) {
        this.f2442O_0001 = i;
        this.f2443O_0002 = eventTime;
        this.f2444O_0003 = decoderCounters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2442O_0001) {
            case 0:
                ((AnalyticsListener) obj).onAudioEnabled(this.f2443O_0002, this.f2444O_0003);
                break;
            case 1:
                ((AnalyticsListener) obj).onAudioDisabled(this.f2443O_0002, this.f2444O_0003);
                break;
            case 2:
                ((AnalyticsListener) obj).onVideoDisabled(this.f2443O_0002, this.f2444O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onVideoEnabled(this.f2443O_0002, this.f2444O_0003);
                break;
        }
    }
}
