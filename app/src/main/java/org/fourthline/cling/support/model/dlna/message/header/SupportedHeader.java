package org.fourthline.cling.support.model.dlna.message.header;

import p_0008.O_0001;
import org.fourthline.cling.model.message.header.InvalidHeaderException;

/* JADX INFO: loaded from: classes2.dex */
public class SupportedHeader extends DLNAHeader<String[]> {
    public SupportedHeader() {
        setValue(new String[0]);
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        String[] value = getValue();
        String string = value.length > 0 ? value[0] : "";
        for (int i = 1; i < value.length; i++) {
            StringBuilder sbO_0025 = O_0001.O_0025(string, ",");
            sbO_0025.append(value[i]);
            string = sbO_0025.toString();
        }
        return string;
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        if (str.length() == 0) {
            throw new InvalidHeaderException("Invalid Supported header value: ".concat(str));
        }
        if (str.endsWith(";")) {
            str = O_0001.O_0006(1, 0, str);
        }
        setValue(str.split("\\s*,\\s*"));
    }
}
