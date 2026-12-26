package org.fourthline.cling.model.types;

import p_0008.O_0001;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public class BytesRange {
    public static final String PREFIX = "bytes=";
    private Long byteLength;
    private Long firstByte;
    private Long lastByte;

    public BytesRange(Long l, Long l2) {
        this.firstByte = l;
        this.lastByte = l2;
        this.byteLength = null;
    }

    public static BytesRange valueOf(String str) {
        return valueOf(str, null);
    }

    public Long getByteLength() {
        return this.byteLength;
    }

    public Long getFirstByte() {
        return this.firstByte;
    }

    public Long getLastByte() {
        return this.lastByte;
    }

    public String getString() {
        return getString(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    public static BytesRange valueOf(String str, String str2) {
        Long lValueOf = null;
        Long lValueOf2 = null;
        if (str.startsWith(str2 != null ? str2 : PREFIX)) {
            if (str2 == null) {
                str2 = PREFIX;
            }
            String[] strArrSplit = str.substring(str2.length()).split("[-/]");
            int length = strArrSplit.length;
            if (length == 1) {
                lValueOf = null;
                lValueOf2 = null;
            } else if (length == 2) {
                lValueOf = null;
                if (strArrSplit[1].length() != 0) {
                    lValueOf2 = Long.valueOf(Long.parseLong(strArrSplit[1]));
                } else {
                    lValueOf2 = null;
                }
            } else if (length == 3) {
                if (strArrSplit[2].length() == 0 || strArrSplit[2].equals("*")) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(Long.parseLong(strArrSplit[2]));
                }
                if (strArrSplit[1].length() != 0) {
                    lValueOf2 = Long.valueOf(Long.parseLong(strArrSplit[1]));
                } else {
                    lValueOf2 = null;
                }
            }
            Long lValueOf3 = strArrSplit[0].length() != 0 ? Long.valueOf(Long.parseLong(strArrSplit[0])) : null;
            if (lValueOf3 != null || lValueOf2 != null) {
                return new BytesRange(lValueOf3, lValueOf2, lValueOf);
            }
        }
        throw new InvalidValueException("Can't parse Bytes Range: ".concat(str));
    }

    public String getString(boolean z) {
        return getString(z, null);
    }

    public String getString(boolean z, String str) {
        if (str == null) {
            str = PREFIX;
        }
        if (this.firstByte != null) {
            StringBuilder sbO_0020 = O_0001.O_0020(str);
            sbO_0020.append(this.firstByte.toString());
            str = sbO_0020.toString();
        }
        String strO_0012 = O_0001.O_0012(str, "-");
        if (this.lastByte != null) {
            StringBuilder sbO_00202 = O_0001.O_0020(strO_0012);
            sbO_00202.append(this.lastByte.toString());
            strO_0012 = sbO_00202.toString();
        }
        if (!z) {
            return strO_0012;
        }
        StringBuilder sbO_0025 = O_0001.O_0025(strO_0012, ServiceReference.DELIMITER);
        Long l = this.byteLength;
        sbO_0025.append(l != null ? l.toString() : "*");
        return sbO_0025.toString();
    }

    public BytesRange(Long l, Long l2, Long l3) {
        this.firstByte = l;
        this.lastByte = l2;
        this.byteLength = l3;
    }
}
