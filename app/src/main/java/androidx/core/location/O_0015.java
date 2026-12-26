package androidx.core.location;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2200O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.PreRGnssStatusTransport f2201O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Executor f2202O_0003;

    public /* synthetic */ O_0015(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor, int i) {
        this.f2200O_0001 = i;
        this.f2201O_0002 = preRGnssStatusTransport;
        this.f2202O_0003 = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2200O_0001) {
            case 0:
                this.f2201O_0002.lambda$onStopped$1(this.f2202O_0003);
                break;
            default:
                this.f2201O_0002.lambda$onStarted$0(this.f2202O_0003);
                break;
        }
    }
}
