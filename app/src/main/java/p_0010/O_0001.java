package p_0010;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.android.AndroidUpnpService;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.registry.RegistryListener;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        Registry registry;
        O_0007.O_0005(componentName, "componentName");
        p_0008.O_0002.O_0003(O_0002.f57O_0009, String.format("[%s] onBindingDied", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1)));
        AndroidUpnpService androidUpnpService = O_0002.f60O_0007;
        if (androidUpnpService != null && (registry = androidUpnpService.getRegistry()) != null) {
            registry.removeListener(O_0002.f58O_0008);
        }
        O_0002.f60O_0007 = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        O_0007.O_0005(componentName, "componentName");
        O_0007.O_0005(iBinder, "iBinder");
        AndroidUpnpService androidUpnpService = (AndroidUpnpService) iBinder;
        if (O_0002.f60O_0007 != androidUpnpService) {
            O_0002.f60O_0007 = androidUpnpService;
            p_0008.O_0002.O_0002(O_0002.f57O_0009, String.format("onServiceConnected: [%s]", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1)));
            Registry registry = androidUpnpService.getRegistry();
            Collection<RegistryListener> listeners = registry.getListeners();
            if (listeners == null || !listeners.contains(O_0002.f58O_0008)) {
                registry.addListener(O_0002.f58O_0008);
            }
            O_0002 o_0002 = O_0002.f52O_0001;
            O_0002.O_0002(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Registry registry;
        O_0007.O_0005(componentName, "componentName");
        p_0008.O_0002.O_0003(O_0002.f57O_0009, String.format("[%s] onServiceDisconnected", Arrays.copyOf(new Object[]{componentName.getShortClassName()}, 1)));
        AndroidUpnpService androidUpnpService = O_0002.f60O_0007;
        if (androidUpnpService != null && (registry = androidUpnpService.getRegistry()) != null) {
            registry.removeListener(O_0002.f58O_0008);
        }
        O_0002.f60O_0007 = null;
    }
}
