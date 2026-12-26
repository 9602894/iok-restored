package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0025 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2362O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ boolean f2363O_0002;

    public /* synthetic */ O_0025(boolean z, int i) {
        this.f2362O_0001 = i;
        this.f2363O_0002 = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2362O_0001) {
            case 0:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f2363O_0002);
                break;
            case 1:
                ((Player.Listener) obj).onShuffleModeEnabledChanged(this.f2363O_0002);
                break;
            default:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f2363O_0002);
                break;
        }
    }
}
