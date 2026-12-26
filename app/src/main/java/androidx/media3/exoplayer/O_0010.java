package androidx.media3.exoplayer;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2339O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2340O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2341O_0003;

    public /* synthetic */ O_0010(Object obj, Object obj2, int i) {
        this.f2339O_0001 = i;
        this.f2341O_0003 = obj;
        this.f2340O_0002 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2339O_0001) {
            case 0:
                ((DefaultSuitableOutputChecker.ImplApi23) this.f2341O_0003).lambda$enable$1((Context) this.f2340O_0002);
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi35) this.f2341O_0003).lambda$enable$1((Context) this.f2340O_0002);
                break;
            case 2:
                ((ExoPlayerImpl) this.f2341O_0003).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) this.f2340O_0002);
                break;
            default:
                ((ExoPlayerImplInternal) this.f2341O_0003).lambda$sendMessageToTargetThread$2((PlayerMessage) this.f2340O_0002);
                break;
        }
    }
}
