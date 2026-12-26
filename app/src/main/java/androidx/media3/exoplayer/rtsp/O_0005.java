package androidx.media3.exoplayer.rtsp;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2626O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2627O_0002;

    public /* synthetic */ O_0005(Object obj, int i) {
        this.f2626O_0001 = i;
        this.f2627O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2626O_0001) {
            case 0:
                RtspMediaPeriod.access$500((RtspMediaPeriod) this.f2627O_0002);
                break;
            case 1:
                RtspMediaPeriod.access$500((RtspMediaPeriod) this.f2627O_0002);
                break;
            default:
                ((HandlerThread) this.f2627O_0002).quit();
                break;
        }
    }
}
