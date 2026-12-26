package org.fourthline.cling.model.types;

import p_0168.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public class BinHexDatatype extends AbstractDatatype<byte[]> {
    @Override // org.fourthline.cling.model.types.AbstractDatatype
    public Class<byte[]> getValueType() {
        return byte[].class;
    }

    @Override // org.fourthline.cling.model.types.AbstractDatatype, org.fourthline.cling.model.types.Datatype
    public String getString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(O_0002.O_0002(bArr));
        } catch (Exception e) {
            throw new InvalidValueException(e.getMessage(), e);
        }
    }

    @Override // org.fourthline.cling.model.types.AbstractDatatype, org.fourthline.cling.model.types.Datatype
    public byte[] valueOf(String str) {
        if (str.equals("")) {
            return null;
        }
        try {
            byte[] bArr = O_0002.f2137O_0001;
            return O_0002.O_0001(str.getBytes());
        } catch (Exception e) {
            throw new InvalidValueException(e.getMessage(), e);
        }
    }
}
