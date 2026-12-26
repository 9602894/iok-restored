package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2476O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2477O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f2478O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ long f2479O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ long f2480O_0005;

    public /* synthetic */ O_0004(AnalyticsListener.EventTime eventTime, String str, long j, long j2, int i) {
        this.f2476O_0001 = i;
        this.f2477O_0002 = eventTime;
        this.f2478O_0003 = str;
        this.f2479O_0006 = j;
        this.f2480O_0005 = j2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2476O_0001) {
            case 0:
                DefaultAnalyticsCollector.lambda$onAudioDecoderInitialized$5(this.f2477O_0002, this.f2478O_0003, this.f2479O_0006, this.f2480O_0005, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onVideoDecoderInitialized$17(this.f2477O_0002, this.f2478O_0003, this.f2479O_0006, this.f2480O_0005, (AnalyticsListener) obj);
                break;
        }
    }
}
