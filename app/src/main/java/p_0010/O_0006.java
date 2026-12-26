package p_0010;

import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.meta.Device;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f65O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0005 f66O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Device f67O_0003;

    public /* synthetic */ O_0006(O_0005 o_0005, Device device, int i) {
        this.f65O_0001 = i;
        this.f66O_0002 = o_0005;
        this.f67O_0003 = device;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f65O_0001) {
            case 0:
                O_0005 this$0 = this.f66O_0002;
                O_0007.O_0005(this$0, "this$0");
                Device device = this.f67O_0003;
                O_0007.O_0005(device, "$device");
                this$0.f68O_0001.O_0005(device);
                break;
            default:
                O_0005 this$1 = this.f66O_0002;
                O_0007.O_0005(this$1, "this$0");
                Device device2 = this.f67O_0003;
                O_0007.O_0005(device2, "$device");
                this$1.f68O_0001.O_0003(device2);
                break;
        }
    }
}
