package androidx.media3.exoplayer;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0070 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2412O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f2413O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Pair f2414O_0003;

    public /* synthetic */ O_0070(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i) {
        this.f2412O_0001 = i;
        this.f2413O_0002 = forwardingEventListener;
        this.f2414O_0003 = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2412O_0001) {
            case 0:
                this.f2413O_0002.lambda$onDrmKeysRemoved$10(this.f2414O_0003);
                break;
            case 1:
                this.f2413O_0002.lambda$onDrmKeysRestored$9(this.f2414O_0003);
                break;
            case 2:
                this.f2413O_0002.lambda$onDrmSessionReleased$11(this.f2414O_0003);
                break;
            default:
                this.f2413O_0002.lambda$onDrmKeysLoaded$7(this.f2414O_0003);
                break;
        }
    }
}
