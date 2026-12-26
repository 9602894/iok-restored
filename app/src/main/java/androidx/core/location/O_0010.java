package androidx.core.location;

import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2177O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Executor f2178O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2179O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2180O_0006;

    public /* synthetic */ O_0010(Object obj, Executor executor, Object obj2, int i) {
        this.f2177O_0001 = i;
        this.f2179O_0003 = obj;
        this.f2178O_0002 = executor;
        this.f2180O_0006 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2177O_0001) {
            case 0:
                ((LocationManagerCompat.GnssMeasurementsTransport) this.f2179O_0003).lambda$onGnssMeasurementsReceived$0(this.f2178O_0002, (GnssMeasurementsEvent) this.f2180O_0006);
                break;
            case 1:
                ((LocationManagerCompat.GpsStatusTransport) this.f2179O_0003).lambda$onGpsStatusChanged$3(this.f2178O_0002, (GnssStatusCompat) this.f2180O_0006);
                break;
            default:
                ((LocationManagerCompat.PreRGnssStatusTransport) this.f2179O_0003).lambda$onSatelliteStatusChanged$3(this.f2178O_0002, (GnssStatus) this.f2180O_0006);
                break;
        }
    }
}
