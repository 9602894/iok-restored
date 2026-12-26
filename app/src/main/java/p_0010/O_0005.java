package p_0010;

import android.os.Handler;
import android.os.Looper;
import kotlin.collections.O_0013;
import kotlin.jvm.internal.O_0007;
import kotlin.text.O_0014;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.registry.DefaultRegistryListener;
import org.fourthline.cling.registry.Registry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends DefaultRegistryListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f68O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0008.O_0002 f69O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Handler f70O_0003;

    public O_0005(O_0009 deviceRegistryListener) {
        O_0007.O_0005(deviceRegistryListener, "deviceRegistryListener");
        this.f68O_0001 = deviceRegistryListener;
        this.f69O_0002 = new p_0008.O_0002("DeviceRegistry", 0);
        this.f70O_0003 = new Handler(Looper.getMainLooper());
    }

    public static String O_0001(Device device) {
        String type = device.getType().getType();
        String friendlyName = device.getDetails().getFriendlyName();
        String identifierString = device.getIdentity().getUdn().getIdentifierString();
        O_0007.O_0006(identifierString, "getIdentifierString(...)");
        return "[" + type + "][" + friendlyName + "][" + O_0013.O_0061(O_0014.O_0026(identifierString, new String[]{"-"})) + "]";
    }

    @Override // org.fourthline.cling.registry.DefaultRegistryListener
    public final void deviceAdded(Registry registry, Device device) {
        O_0007.O_0005(registry, "registry");
        O_0007.O_0005(device, "device");
        p_0008.O_0002.O_0002(this.f69O_0002, p_0008.O_0001.O_0029("deviceAdded: ", O_0001(device)));
        this.f70O_0003.post(new O_0006(this, device, 0));
    }

    @Override // org.fourthline.cling.registry.DefaultRegistryListener
    public final void deviceRemoved(Registry registry, Device device) {
        O_0007.O_0005(registry, "registry");
        O_0007.O_0005(device, "device");
        p_0008.O_0002.O_0003(this.f69O_0002, p_0008.O_0001.O_0029("deviceRemoved: ", O_0001(device)));
        this.f70O_0003.post(new O_0006(this, device, 1));
    }
}
