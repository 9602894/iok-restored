package androidx.core.location;

import android.location.Location;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2191O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f2192O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2193O_0003;

    public /* synthetic */ O_0013(LocationManagerCompat.LocationListenerTransport locationListenerTransport, Object obj, int i) {
        this.f2191O_0001 = i;
        this.f2192O_0002 = locationListenerTransport;
        this.f2193O_0003 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2191O_0001) {
            case 0:
                this.f2192O_0002.lambda$onLocationChanged$1((List) this.f2193O_0003);
                break;
            default:
                this.f2192O_0002.lambda$onLocationChanged$0((Location) this.f2193O_0003);
                break;
        }
    }
}
