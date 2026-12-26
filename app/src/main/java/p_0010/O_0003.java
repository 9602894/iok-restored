package p_0010;

import org.fourthline.cling.android.AndroidUpnpServiceConfiguration;
import org.fourthline.cling.model.types.ServiceType;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends AndroidUpnpServiceConfiguration {
    public O_0003(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f64O_0001;

    @Override // org.fourthline.cling.DefaultUpnpServiceConfiguration, org.fourthline.cling.UpnpServiceConfiguration
    public int getAliveIntervalMillis() {
        switch (this.f64O_0001) {
            case 1:
                return 5000;
            default:
                return super.getAliveIntervalMillis();
        }
    }

    @Override // org.fourthline.cling.DefaultUpnpServiceConfiguration, org.fourthline.cling.UpnpServiceConfiguration
    public ServiceType[] getExclusiveServiceTypes() {
        switch (this.f64O_0001) {
            case 0:
                return new ServiceType[]{O_0002.f53O_0002, O_0002.f54O_0003, O_0002.f55O_0006, O_0002.f56O_0005};
            default:
                return super.getExclusiveServiceTypes();
        }
    }
}
