package androidx.media3.common;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2257O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f2258O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2259O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2260O_0006;

    public /* synthetic */ O_0013(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.f2258O_0002 = i;
        this.f2259O_0003 = positionInfo;
        this.f2260O_0006 = positionInfo2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2257O_0001) {
            case 0:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$33(this.f2258O_0002, (Player.PositionInfo) this.f2259O_0003, (Player.PositionInfo) this.f2260O_0006, (Player.Listener) obj);
                break;
            default:
                ((AnalyticsListener) obj).onMediaItemTransition((AnalyticsListener.EventTime) this.f2259O_0003, (MediaItem) this.f2260O_0006, this.f2258O_0002);
                break;
        }
    }

    public /* synthetic */ O_0013(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        this.f2259O_0003 = eventTime;
        this.f2260O_0006 = mediaItem;
        this.f2258O_0002 = i;
    }
}
