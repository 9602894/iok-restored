package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2451O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2452O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f2453O_0003;

    public /* synthetic */ O_0009(AnalyticsListener.EventTime eventTime, String str, int i) {
        this.f2451O_0001 = i;
        this.f2452O_0002 = eventTime;
        this.f2453O_0003 = str;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2451O_0001) {
            case 0:
                ((AnalyticsListener) obj).onAudioDecoderReleased(this.f2452O_0002, this.f2453O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onVideoDecoderReleased(this.f2452O_0002, this.f2453O_0003);
                break;
        }
    }
}
