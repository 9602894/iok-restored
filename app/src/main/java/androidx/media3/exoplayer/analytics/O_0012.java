package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2464O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2465O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Exception f2466O_0003;

    public /* synthetic */ O_0012(AnalyticsListener.EventTime eventTime, Exception exc, int i) {
        this.f2464O_0001 = i;
        this.f2465O_0002 = eventTime;
        this.f2466O_0003 = exc;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2464O_0001) {
            case 0:
                ((AnalyticsListener) obj).onVideoCodecError(this.f2465O_0002, this.f2466O_0003);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmSessionManagerError(this.f2465O_0002, this.f2466O_0003);
                break;
            case 2:
                ((AnalyticsListener) obj).onAudioCodecError(this.f2465O_0002, this.f2466O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onAudioSinkError(this.f2465O_0002, this.f2466O_0003);
                break;
        }
    }
}
