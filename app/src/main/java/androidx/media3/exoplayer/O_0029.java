package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0029 implements ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2369O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f2370O_0002;

    public /* synthetic */ O_0029(int i, int i2) {
        this.f2369O_0001 = i2;
        this.f2370O_0002 = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2369O_0001) {
            case 0:
                ((Player.Listener) obj).onRepeatModeChanged(this.f2370O_0002);
                break;
            default:
                ((Player.Listener) obj).onAudioSessionIdChanged(this.f2370O_0002);
                break;
        }
    }
}
