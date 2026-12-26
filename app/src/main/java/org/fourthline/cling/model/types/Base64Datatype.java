package org.fourthline.cling.model.types;

import p_0168.O_0001;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class Base64Datatype extends AbstractDatatype<byte[]> {
    @Override // org.fourthline.cling.model.types.AbstractDatatype
    public Class<byte[]> getValueType() {
        return byte[].class;
    }

    @Override // org.fourthline.cling.model.types.AbstractDatatype, org.fourthline.cling.model.types.Datatype
    public String getString(byte[] bArr) {
        String strO_0003;
        if (bArr == null) {
            return "";
        }
        try {
            try {
                strO_0003 = O_0001.O_0003(bArr, bArr.length);
            } catch (IOException unused) {
                strO_0003 = null;
            }
            return new String(strO_0003.getBytes(), "UTF-8");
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
            return O_0001.O_0001(str);
        } catch (Exception e) {
            throw new InvalidValueException(e.getMessage(), e);
        }
    }
}
