package org.fourthline.cling.support.messagebox;

import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.messagebox.model.Message;
import org.seamless.util.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AddMessage extends ActionCallback {
    protected final O_0002 mimeType;

    public AddMessage(Service service, Message message) {
        super(new ActionInvocation(service.getAction("AddMessage")));
        O_0002 o_0002O_0001 = O_0002.O_0001("text/xml;charset=\"utf-8\"");
        this.mimeType = o_0002O_0001;
        getActionInvocation().setInput("MessageID", Integer.toString(message.getId()));
        getActionInvocation().setInput("MessageType", o_0002O_0001.toString());
        getActionInvocation().setInput("Message", message.toString());
    }
}
