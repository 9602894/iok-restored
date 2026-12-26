package p_0007;

import android.os.Handler;
import android.os.Looper;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.callback.SetAVTransportURI;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends SetAVTransportURI {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0005 f75O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f76O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0006(String str, String str2, O_0005 o_0005, O_0015 o_0015, Service service) {
        super(service, str, str2);
        this.f75O_0001 = o_0005;
        this.f76O_0002 = o_0015;
    }

    @Override // org.fourthline.cling.controlpoint.ActionCallback
    public final void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        if (str == null) {
            str = "Error";
        }
        O_0005 o_0005 = this.f75O_0001;
        O_0015 o_0015 = this.f76O_0002;
        if (o_0015 != null) {
            p_0005.O_0001 o_0001 = new p_0005.O_0001(o_0015, str, 2);
            if (kotlin.jvm.internal.O_0007.O_0001(Looper.myLooper(), Looper.getMainLooper())) {
                o_0001.run();
            } else {
                ((Handler) o_0005.f79O_0003).post(o_0001);
            }
        }
    }

    @Override // org.fourthline.cling.support.avtransport.callback.SetAVTransportURI, org.fourthline.cling.controlpoint.ActionCallback
    public final void success(ActionInvocation actionInvocation) {
        O_0005 o_0005 = this.f75O_0001;
        O_0015 o_0015 = this.f76O_0002;
        if (o_0015 != null) {
            O_0003 o_0003 = new O_0003(o_0015, 0);
            if (kotlin.jvm.internal.O_0007.O_0001(Looper.myLooper(), Looper.getMainLooper())) {
                o_0003.run();
            } else {
                ((Handler) o_0005.f79O_0003).post(o_0003);
            }
        }
    }
}
