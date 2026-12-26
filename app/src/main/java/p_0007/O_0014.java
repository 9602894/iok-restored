package p_0007;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.O_0025;
import org.fourthline.cling.controlpoint.SubscriptionCallback;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.state.StateVariableValue;
import org.fourthline.cling.support.lastchange.Event;
import org.fourthline.cling.support.lastchange.EventedValue;
import org.fourthline.cling.support.lastchange.InstanceID;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 extends SubscriptionCallback {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LastChangeParser f94O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0017 f95O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0008.O_0002 f96O_0003;

    public O_0014(Service service, LastChangeParser lastChangeParser, O_0017 o_0017) {
        super(service, 1800);
        this.f94O_0001 = lastChangeParser;
        this.f95O_0002 = o_0017;
        this.f96O_0003 = new p_0008.O_0002("SubscriptionCallback", 0);
    }

    public static String O_0001(GENASubscription gENASubscription) {
        String type = gENASubscription.getService().getServiceType().getType();
        String subscriptionId = gENASubscription.getSubscriptionId();
        return "[" + type + "](" + (subscriptionId != null ? (String) kotlin.collections.O_0013.O_0061(kotlin.text.O_0014.O_0026(subscriptionId, new String[]{"-"})) : null) + ")";
    }

    @Override // org.fourthline.cling.controlpoint.SubscriptionCallback
    public final void ended(GENASubscription subscription, CancelReason cancelReason, UpnpResponse upnpResponse) {
        kotlin.jvm.internal.O_0007.O_0005(subscription, "subscription");
        p_0008.O_0002.O_0003(this.f96O_0003, O_0001(subscription) + " ended: " + cancelReason + ", " + upnpResponse);
        O_0022.O_0001(new O_0007(this, subscription, 2));
    }

    @Override // org.fourthline.cling.controlpoint.SubscriptionCallback
    public final void established(GENASubscription subscription) {
        kotlin.jvm.internal.O_0007.O_0005(subscription, "subscription");
        p_0008.O_0002.O_0002(this.f96O_0003, p_0008.O_0001.O_0012(O_0001(subscription), " established"));
        O_0022.O_0001(new O_0007(this, subscription, 0));
    }

    @Override // org.fourthline.cling.controlpoint.SubscriptionCallback
    public final void eventReceived(GENASubscription subscription) {
        List<InstanceID> instanceIDs;
        Object value;
        kotlin.jvm.internal.O_0007.O_0005(subscription, "subscription");
        StateVariableValue stateVariableValue = (StateVariableValue) subscription.getCurrentValues().get("LastChange");
        List<EventedValue> values = null;
        String string = (stateVariableValue == null || (value = stateVariableValue.getValue()) == null) ? null : value.toString();
        if (string == null || string.length() == 0) {
            return;
        }
        Iterable o_0006 = new p_0123.O_0006(0, string.length() - 1, 1);
        if ((o_0006 instanceof Collection) && ((Collection) o_0006).isEmpty()) {
            return;
        }
        Iterator it = o_0006.iterator();
        while (((p_0123.O_0003) it).f1697O_0003) {
            char cCharAt = string.charAt(((O_0025) it).nextInt());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                String str = O_0001(subscription) + " eventReceived: " + subscription.getCurrentValues().keySet();
                p_0008.O_0002 o_0002 = this.f96O_0003;
                p_0008.O_0002.O_0002(o_0002, str);
                try {
                    Event event = this.f94O_0001.parse(string);
                    if (event != null && (instanceIDs = event.getInstanceIDs()) != null) {
                        InstanceID instanceID = instanceIDs.isEmpty() ? null : instanceIDs.get(0);
                        if (instanceID != null) {
                            values = instanceID.getValues();
                        }
                    }
                    if (values != null) {
                        for (EventedValue eventedValue : values) {
                            p_0008.O_0002.O_0002(o_0002, "    value: [" + eventedValue.getClass().getSimpleName() + "] " + eventedValue);
                            O_0022.O_0001(new O_0012(this, 0, subscription, eventedValue));
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    p_0008.O_0002.O_0003(o_0002, O_0001(subscription) + " currentValues: " + subscription.getCurrentValues());
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    @Override // org.fourthline.cling.controlpoint.SubscriptionCallback
    public final void eventsMissed(GENASubscription subscription, int i) {
        kotlin.jvm.internal.O_0007.O_0005(subscription, "subscription");
        p_0008.O_0002.O_0003(this.f96O_0003, O_0001(subscription) + " eventsMissed: " + i);
    }

    @Override // org.fourthline.cling.controlpoint.SubscriptionCallback
    public final void failed(GENASubscription subscription, UpnpResponse upnpResponse, Exception exc, String str) {
        kotlin.jvm.internal.O_0007.O_0005(subscription, "subscription");
        String strO_0001 = O_0001(subscription);
        StringBuilder sb = new StringBuilder();
        sb.append(strO_0001);
        sb.append(" failed:");
        sb.append(upnpResponse);
        sb.append(", ");
        sb.append(exc);
        String message = p_0008.O_0001.O_0015(sb, ", ", str);
        p_0008.O_0002 o_0002 = this.f96O_0003;
        o_0002.getClass();
        kotlin.jvm.internal.O_0007.O_0005(message, "message");
        p_0008.O_0001.O_0038(50, o_0002.O_0001(), message, null);
        O_0022.O_0001(new O_0007(this, subscription, 1));
    }
}
