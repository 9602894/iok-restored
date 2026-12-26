package org.fourthline.cling.model.types;

import p_0008.O_0001;

/* JADX INFO: loaded from: classes2.dex */
public class PragmaType {
    private boolean quote;
    private String token;
    private String value;

    public PragmaType(String str, String str2, boolean z) {
        this.token = str;
        this.value = str2;
        this.quote = z;
    }

    public static PragmaType valueOf(String str) {
        String strO_0006;
        String str2;
        if (str.length() == 0) {
            throw new InvalidValueException("Can't parse Bytes Range: ".concat(str));
        }
        String[] strArrSplit = str.split("=");
        boolean z = false;
        if (strArrSplit.length > 1) {
            str2 = strArrSplit[0];
            strO_0006 = strArrSplit[1];
            if (strO_0006.startsWith("\"") && strO_0006.endsWith("\"")) {
                strO_0006 = O_0001.O_0006(1, 1, strO_0006);
                z = true;
            }
        } else {
            strO_0006 = str;
            str2 = null;
        }
        return new PragmaType(str2, strO_0006, z);
    }

    public String getString() {
        StringBuilder sbO_0020 = O_0001.O_0020(this.token != null ? O_0001.O_0015(new StringBuilder(""), this.token, "=") : "");
        sbO_0020.append(this.quote ? O_0001.O_0015(new StringBuilder("\""), this.value, "\"") : this.value);
        return sbO_0020.toString();
    }

    public String getToken() {
        return this.token;
    }

    public String getValue() {
        return this.value;
    }

    public PragmaType(String str, String str2) {
        this.token = str;
        this.value = str2;
    }

    public PragmaType(String str) {
        this.token = null;
        this.value = str;
    }
}
