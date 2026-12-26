package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0020 implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2509O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2510O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2511O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2512O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Object f2513O_0005;

    public /* synthetic */ O_0020(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.f2509O_0001 = 0;
        this.f2510O_0002 = eventTime;
        this.f2511O_0003 = i;
        this.f2512O_0006 = positionInfo;
        this.f2513O_0005 = positionInfo2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f2510O_0002).lambda$loadStarted$0((LoadEventInfo) this.f2512O_0006, (MediaLoadData) this.f2513O_0005, this.f2511O_0003, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f2509O_0001) {
            case 0:
                DefaultAnalyticsCollector.lambda$onPositionDiscontinuity$46((AnalyticsListener.EventTime) this.f2510O_0002, this.f2511O_0003, (Player.PositionInfo) this.f2512O_0006, (Player.PositionInfo) this.f2513O_0005, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onLoadStarted$26((AnalyticsListener.EventTime) this.f2510O_0002, (LoadEventInfo) this.f2512O_0006, (MediaLoadData) this.f2513O_0005, this.f2511O_0003, (AnalyticsListener) obj);
                break;
        }
    }

    public /* synthetic */ O_0020(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i, int i2) {
        this.f2509O_0001 = i2;
        this.f2510O_0002 = obj;
        this.f2512O_0006 = loadEventInfo;
        this.f2513O_0005 = mediaLoadData;
        this.f2511O_0003 = i;
    }
}
