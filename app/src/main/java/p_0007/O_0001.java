package p_0007;

import java.util.Map;
import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Action;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends ActionCallback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0006 f71O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f72O_0002;

    public O_0001(O_0006 o_0006, boolean z) {
        super(o_0006.getActionInvocation());
        this.f71O_0001 = o_0006;
        this.f72O_0002 = z;
    }

    @Override // org.fourthline.cling.controlpoint.ActionCallback
    public final void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        Action action;
        if (this.f72O_0002) {
            p_0008.O_0002.O_0003(O_0016.f98O_0001, ((actionInvocation == null || (action = actionInvocation.getAction()) == null) ? null : action.getName()) + " [failure] " + str);
        }
        this.f71O_0001.failure(actionInvocation, upnpResponse, str);
    }

    @Override // org.fourthline.cling.controlpoint.ActionCallback
    public final void success(ActionInvocation actionInvocation) {
        Map outputMap;
        Action action;
        if (this.f72O_0002) {
            String string = null;
            String name = (actionInvocation == null || (action = actionInvocation.getAction()) == null) ? null : action.getName();
            if (actionInvocation != null && (outputMap = actionInvocation.getOutputMap()) != null) {
                string = outputMap.toString();
            }
            p_0008.O_0002.O_0002(O_0016.f98O_0001, name + " [success] " + string);
        }
        this.f71O_0001.success(actionInvocation);
    }
}
