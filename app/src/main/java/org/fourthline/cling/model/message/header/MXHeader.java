package org.fourthline.cling.model.message.header;

import p_0008.O_0001;

/* JADX INFO: loaded from: classes2.dex */
public class MXHeader extends UpnpHeader<Integer> {
    public static final Integer DEFAULT_VALUE = 3;

    public MXHeader() {
        setValue(DEFAULT_VALUE);
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        return getValue().toString();
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        try {
            int i = Integer.parseInt(str);
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0 || i > 120) {
                setValue(DEFAULT_VALUE);
            } else {
                setValue(numValueOf);
            }
        } catch (Exception unused) {
            throw new InvalidHeaderException(O_0001.O_0029("Can't parse MX seconds integer from: ", str));
        }
    }

    public MXHeader(Integer num) {
        setValue(num);
    }
}
