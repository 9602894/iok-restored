package org.fourthline.cling.model.message.header;

import p_0168.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public class InterfaceMacHeader extends UpnpHeader<byte[]> {
    public InterfaceMacHeader() {
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        byte[] value = getValue();
        if (value == null) {
            byte[] bArr = O_0002.f2137O_0001;
            return null;
        }
        String str = new String(O_0002.O_0002(value));
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (char c : str.toCharArray()) {
            sb.append(c);
            if (i == 2) {
                sb.append(":");
                i = 1;
            } else {
                i++;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        byte[] bArr = O_0002.f2137O_0001;
        byte[] bArrO_0001 = O_0002.O_0001(str.replaceAll(":", "").getBytes());
        setValue(bArrO_0001);
        if (bArrO_0001.length != 6) {
            throw new InvalidHeaderException("Invalid MAC address: ".concat(str));
        }
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String toString() {
        return "(" + getClass().getSimpleName() + ") '" + getString() + "'";
    }

    public InterfaceMacHeader(byte[] bArr) {
        setValue(bArr);
    }

    public InterfaceMacHeader(String str) {
        setString(str);
    }
}
