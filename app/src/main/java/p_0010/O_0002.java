package p_0010;

import p_0007.O_0010;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.android.AndroidUpnpService;
import org.fourthline.cling.model.message.header.STAllHeader;
import org.fourthline.cling.model.message.header.UDADeviceTypeHeader;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.types.DeviceType;
import org.fourthline.cling.model.types.UDADeviceType;
import org.fourthline.cling.model.types.UDAServiceType;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0002 f52O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final UDAServiceType f53O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final UDAServiceType f54O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final UDAServiceType f55O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final UDAServiceType f56O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0008.O_0002 f57O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final O_0005 f58O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static DeviceType f59O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static AndroidUpnpService f60O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final O_0001 f61O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final ArrayList f62O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static final LinkedHashMap f63O_0013;

    static {
        O_0002 o_0002 = new O_0002();
        f52O_0001 = o_0002;
        new UDADeviceType("MediaRenderer");
        new UDADeviceType("MediaServer");
        f53O_0002 = new UDAServiceType("AVTransport");
        f54O_0003 = new UDAServiceType("RenderingControl");
        f55O_0006 = new UDAServiceType("ContentDirectory");
        f56O_0005 = new UDAServiceType("ConnectionManager");
        f57O_0009 = new p_0008.O_0002("CastManager", 0);
        f58O_0008 = new O_0005(o_0002);
        f61O_0012 = new O_0001();
        f62O_0014 = new ArrayList();
        f63O_0013 = new LinkedHashMap();
    }

    public static void O_0001(Device device) {
        O_0007.O_0005(device, "device");
        LinkedHashMap linkedHashMap = f63O_0013;
        Object obj = linkedHashMap.get(device);
        O_0010 o_0010 = obj instanceof O_0010 ? (O_0010) obj : null;
        if (o_0010 != null) {
            o_0010.f86O_0002 = true;
        }
        linkedHashMap.put(device, null);
    }

    public static void O_0002(DeviceType deviceType) {
        UpnpService upnpService;
        AndroidUpnpService androidUpnpService = f60O_0007;
        if (androidUpnpService == null || (upnpService = androidUpnpService.get()) == null) {
            return;
        }
        f59O_0010 = deviceType;
        Collection<Device> devices = upnpService.getRegistry().getDevices();
        if (devices != null) {
            ArrayList<Device> arrayList = new ArrayList();
            for (Object obj : devices) {
                Device device = (Device) obj;
                DeviceType deviceType2 = f59O_0010;
                if (deviceType2 == null || !deviceType2.equals(device.getType())) {
                    arrayList.add((Device) obj);
                }
            }
            for (Device device2 : arrayList) {
                for (O_0009 o_0009 : (Iterable<O_0009>) (Iterable) (f62O_0014)) {
                    O_0007.O_0002(device2);
                    o_0009.O_0003(device2);
                }
                upnpService.getRegistry().removeDevice(device2.getIdentity().getUdn());
            }
        }
        upnpService.getControlPoint().search(deviceType != null ? new UDADeviceTypeHeader(deviceType) : new STAllHeader());
    }

    @Override // p_0010.O_0009
    public final void O_0003(Device device) {
        O_0007.O_0005(device, "device");
        DeviceType deviceType = f59O_0010;
        if (deviceType == null || deviceType.equals(device.getType())) {
            Iterator it = f62O_0014.iterator();
            while (it.hasNext()) {
                ((O_0009) it.next()).O_0003(device);
            }
        }
    }

    @Override // p_0010.O_0009
    public final void O_0005(Device device) {
        O_0007.O_0005(device, "device");
        DeviceType deviceType = f59O_0010;
        if (deviceType == null || deviceType.equals(device.getType())) {
            Iterator it = f62O_0014.iterator();
            while (it.hasNext()) {
                ((O_0009) it.next()).O_0005(device);
            }
        }
    }

    public final void registerDeviceListener(O_0009 o_0009) {
        Collection<Device> devices;
        if (o_0009 == null) {
            return;
        }
        AndroidUpnpService androidUpnpService = f60O_0007;
        if (androidUpnpService != null && (devices = androidUpnpService.getRegistry().getDevices()) != null) {
            for (Device device : devices) {
                O_0007.O_0002(device);
                o_0009.O_0005(device);
            }
        }
        ArrayList arrayList = f62O_0014;
        if (arrayList.contains(o_0009)) {
            return;
        }
        arrayList.add(o_0009);
    }

    public final void unregisterListener(O_0009 listener) {
        O_0007.O_0005(listener, "listener");
        f62O_0014.remove(listener);
    }
}
