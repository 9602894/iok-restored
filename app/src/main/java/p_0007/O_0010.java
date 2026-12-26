package p_0007;

import android.os.Handler;
import android.os.Looper;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportLastChangeParser;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlLastChangeParser;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements O_0013 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0005 f85O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f86O_0002;

    public O_0010(ControlPoint controlPoint, Device device, O_0011 listener) {
        kotlin.jvm.internal.O_0007.O_0005(device, "device");
        kotlin.jvm.internal.O_0007.O_0005(listener, "listener");
        O_0005 o_0005 = new O_0005(controlPoint, device.findService(p_0010.O_0002.f53O_0002));
        this.f85O_0001 = o_0005;
        O_0009 o_0009 = new O_0009(this, listener, device);
        ((ControlPoint) o_0005.f77O_0001).execute(new O_0014((Service) o_0005.f78O_0002, new AVTransportLastChangeParser(), o_0009));
        Service serviceFindService = device.findService(p_0010.O_0002.f54O_0003);
        new Handler(Looper.getMainLooper());
        controlPoint.execute(new O_0014(serviceFindService, new RenderingControlLastChangeParser(), new O_0008(0)));
        Service serviceFindService2 = device.findService(p_0010.O_0002.f55O_0006);
        new Handler(Looper.getMainLooper());
        controlPoint.execute(new O_0014(serviceFindService2, new AVTransportLastChangeParser(), new O_0008(1)));
    }

    @Override // p_0007.O_0002
    public final void O_0001(String uri, String title, O_0015 o_0015) {
        kotlin.jvm.internal.O_0007.O_0005(uri, "uri");
        kotlin.jvm.internal.O_0007.O_0005(title, "title");
        this.f85O_0001.O_0001(uri, title, o_0015);
    }
}
