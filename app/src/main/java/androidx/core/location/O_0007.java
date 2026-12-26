package androidx.core.location;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0007 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2181O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Executor f2182O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f2183O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2184O_0006;

    public /* synthetic */ O_0007(Object obj, Executor executor, int i, int i2) {
        this.f2181O_0001 = i2;
        this.f2184O_0006 = obj;
        this.f2182O_0002 = executor;
        this.f2183O_0003 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2181O_0001) {
            case 0:
                ((LocationManagerCompat.GnssMeasurementsTransport) this.f2184O_0006).lambda$onStatusChanged$1(this.f2182O_0002, this.f2183O_0003);
                break;
            case 1:
                ((LocationManagerCompat.GpsStatusTransport) this.f2184O_0006).lambda$onGpsStatusChanged$2(this.f2182O_0002, this.f2183O_0003);
                break;
            default:
                ((LocationManagerCompat.PreRGnssStatusTransport) this.f2184O_0006).lambda$onFirstFix$2(this.f2182O_0002, this.f2183O_0003);
                break;
        }
    }
}
