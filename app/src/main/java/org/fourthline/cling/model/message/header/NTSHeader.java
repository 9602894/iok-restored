package org.fourthline.cling.model.message.header;

import p_0008.O_0001;
import org.fourthline.cling.model.types.NotificationSubtype;

/* JADX INFO: loaded from: classes2.dex */
public class NTSHeader extends UpnpHeader<NotificationSubtype> {
    public NTSHeader() {
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        return getValue().getHeaderString();
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        for (NotificationSubtype notificationSubtype : NotificationSubtype.values()) {
            if (str.equals(notificationSubtype.getHeaderString())) {
                setValue(notificationSubtype);
                break;
            }
        }
        if (getValue() == null) {
            throw new InvalidHeaderException(O_0001.O_0029("Invalid NTS header value: ", str));
        }
    }

    public NTSHeader(NotificationSubtype notificationSubtype) {
        setValue(notificationSubtype);
    }
}
