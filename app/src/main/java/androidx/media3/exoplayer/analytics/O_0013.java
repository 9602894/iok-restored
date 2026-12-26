package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2472O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2473O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2474O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ boolean f2475O_0006;

    public /* synthetic */ O_0013(AnalyticsListener.EventTime eventTime, int i, int i2, boolean z) {
        this.f2472O_0001 = i2;
        this.f2473O_0002 = eventTime;
        this.f2475O_0006 = z;
        this.f2474O_0003 = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2472O_0001) {
            case 0:
                ((AnalyticsListener) obj).onPlayerStateChanged(this.f2473O_0002, this.f2475O_0006, this.f2474O_0003);
                break;
            case 1:
                ((AnalyticsListener) obj).onDeviceVolumeChanged(this.f2473O_0002, this.f2474O_0003, this.f2475O_0006);
                break;
            default:
                ((AnalyticsListener) obj).onPlayWhenReadyChanged(this.f2473O_0002, this.f2475O_0006, this.f2474O_0003);
                break;
        }
    }

    public /* synthetic */ O_0013(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        this.f2472O_0001 = 1;
        this.f2473O_0002 = eventTime;
        this.f2474O_0003 = i;
        this.f2475O_0006 = z;
    }
}
