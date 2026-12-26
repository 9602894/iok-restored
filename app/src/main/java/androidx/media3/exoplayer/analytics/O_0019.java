package androidx.media3.exoplayer.analytics;

import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0019 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2506O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f2507O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ MediaMetadata f2508O_0003;

    public /* synthetic */ O_0019(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata, int i) {
        this.f2506O_0001 = i;
        this.f2507O_0002 = eventTime;
        this.f2508O_0003 = mediaMetadata;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2506O_0001) {
            case 0:
                ((AnalyticsListener) obj).onPlaylistMetadataChanged(this.f2507O_0002, this.f2508O_0003);
                break;
            default:
                ((AnalyticsListener) obj).onMediaMetadataChanged(this.f2507O_0002, this.f2508O_0003);
                break;
        }
    }
}
