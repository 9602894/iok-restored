package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0021 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2503O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2504O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ AudioSink.AudioTrackConfig f2505O_0003;

    public /* synthetic */ O_0021(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig, int i) {
        this.f2503O_0001 = i;
        this.f2504O_0002 = eventTime;
        this.f2505O_0003 = audioTrackConfig;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2503O_0001) {
            case 0:
                ((AnalyticsListener) obj).onAudioTrackInitialized(this.f2504O_0002, this.f2505O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onAudioTrackReleased(this.f2504O_0002, this.f2505O_0003);
                break;
        }
    }
}
