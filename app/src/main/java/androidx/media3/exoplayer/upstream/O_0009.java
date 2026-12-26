package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements NetworkTypeObserver.Listener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2718O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2719O_0002;

    public /* synthetic */ O_0009(Object obj, int i) {
        this.f2718O_0001 = i;
        this.f2719O_0002 = obj;
    }

    @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
    public final void onNetworkTypeChanged(int i) {
        switch (this.f2718O_0001) {
            case 0:
                ((DefaultBandwidthMeter) this.f2719O_0002).onNetworkTypeChanged(i);
                break;
            default:
                ((ExperimentalBandwidthMeter) this.f2719O_0002).onNetworkTypeChanged(i);
                break;
        }
    }
}
