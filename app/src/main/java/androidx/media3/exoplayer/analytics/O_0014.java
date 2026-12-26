package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f2467O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f2468O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ IOException f2469O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ boolean f2470O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ Object f2471O_0005;

    public /* synthetic */ O_0014(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.f2471O_0005 = obj;
        this.f2467O_0001 = loadEventInfo;
        this.f2468O_0002 = mediaLoadData;
        this.f2469O_0003 = iOException;
        this.f2470O_0006 = z;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f2471O_0005).lambda$loadError$3(this.f2467O_0001, this.f2468O_0002, this.f2469O_0003, this.f2470O_0006, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadError((AnalyticsListener.EventTime) this.f2471O_0005, this.f2467O_0001, this.f2468O_0002, this.f2469O_0003, this.f2470O_0006);
    }
}
