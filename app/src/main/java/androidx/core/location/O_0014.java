package androidx.core.location;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2188O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport f2189O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f2190O_0003;

    public /* synthetic */ O_0014(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str, int i) {
        this.f2188O_0001 = i;
        this.f2189O_0002 = locationListenerTransport;
        this.f2190O_0003 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2188O_0001) {
            case 0:
                this.f2189O_0002.lambda$onProviderEnabled$4(this.f2190O_0003);
                break;
            default:
                this.f2189O_0002.lambda$onProviderDisabled$5(this.f2190O_0003);
                break;
        }
    }
}
