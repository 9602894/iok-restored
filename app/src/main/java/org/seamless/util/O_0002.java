package org.seamless.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.fourthline.cling.model.ServiceReference;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f4530O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f4531O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Map f4532O_0003;

    public O_0002(String str, String str2, Map map) {
        this.f4530O_0001 = str == null ? "*" : str;
        this.f4531O_0002 = str2 == null ? "*" : str2;
        if (map == null) {
            this.f4532O_0003 = Collections.EMPTY_MAP;
            return;
        }
        TreeMap treeMap = new TreeMap(new p_0042.O_0006(4));
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
            treeMap.put(entry.getKey(), entry.getValue());
        }
        this.f4532O_0003 = Collections.unmodifiableMap(treeMap);
    }

    public static O_0002 O_0001(String str) {
        String strTrim;
        String strTrim2;
        int iIndexOf;
        if (str == null) {
            throw new IllegalArgumentException("String value is null");
        }
        int iIndexOf2 = str.indexOf(";");
        String strTrim3 = null;
        if (iIndexOf2 > -1) {
            strTrim = str.substring(iIndexOf2 + 1).trim();
            str = str.substring(0, iIndexOf2);
        } else {
            strTrim = null;
        }
        String[] strArrSplit = str.split(ServiceReference.DELIMITER);
        if (strArrSplit.length < 2 && str.equals("*")) {
            strTrim2 = "*";
            strTrim3 = strTrim2;
        } else if (strArrSplit.length == 2) {
            strTrim3 = strArrSplit[0].trim();
            strTrim2 = strArrSplit[1].trim();
        } else {
            if (strArrSplit.length != 2) {
                throw new IllegalArgumentException("Error parsing string: ".concat(str));
            }
            strTrim2 = null;
        }
        if (strTrim == null || strTrim.length() <= 0) {
            return new O_0002(strTrim3, strTrim2, Collections.EMPTY_MAP);
        }
        HashMap map = new HashMap();
        for (int i = 0; i < strTrim.length(); i = iIndexOf) {
            iIndexOf = strTrim.indexOf(61, i);
            int iIndexOf3 = strTrim.indexOf(59, i);
            if (iIndexOf == -1 && iIndexOf3 == -1) {
                iIndexOf = strTrim.length();
            } else if (iIndexOf == -1 || (iIndexOf3 != -1 && iIndexOf >= iIndexOf3)) {
                iIndexOf = iIndexOf3;
            }
            String strTrim4 = strTrim.substring(i, iIndexOf).trim();
            if (iIndexOf < strTrim.length() && strTrim.charAt(iIndexOf) == '=') {
                iIndexOf++;
            }
            StringBuilder sb = new StringBuilder(strTrim.length() - iIndexOf);
            boolean z = false;
            boolean z2 = false;
            while (true) {
                if (iIndexOf >= strTrim.length()) {
                    map.put(strTrim4, sb.toString().trim());
                    break;
                }
                char cCharAt = strTrim.charAt(iIndexOf);
                if (cCharAt != '\"') {
                    if (cCharAt == ';') {
                        if (!z2) {
                            map.put(strTrim4, sb.toString().trim());
                            iIndexOf++;
                            break;
                        }
                        sb.append(cCharAt);
                    } else if (cCharAt != '\\') {
                        sb.append(cCharAt);
                    } else if (z) {
                        sb.append(cCharAt);
                        z = false;
                    } else {
                        z = true;
                    }
                } else if (z) {
                    sb.append(cCharAt);
                    z = false;
                } else {
                    z2 = !z2;
                }
                iIndexOf++;
            }
        }
        return new O_0002(strTrim3, strTrim2, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O_0002.class != obj.getClass()) {
            return false;
        }
        O_0002 o_0002 = (O_0002) obj;
        Map map = o_0002.f4532O_0003;
        Map map2 = this.f4532O_0003;
        if (map2 == null ? map == null : map2.equals(map)) {
            return this.f4531O_0002.equalsIgnoreCase(o_0002.f4531O_0002) && this.f4530O_0001.equalsIgnoreCase(o_0002.f4530O_0001);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f4531O_0002.toLowerCase().hashCode() + (this.f4530O_0001.toLowerCase().hashCode() * 31)) * 31;
        Map map = this.f4532O_0003;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4530O_0001 + ServiceReference.DELIMITER + this.f4531O_0002);
        Map map = this.f4532O_0003;
        if (map != null || map.size() > 0) {
            for (String str : (Iterable<String>) (Iterable) (map.keySet())) {
                sb.append(";");
                sb.append(str);
                sb.append("=\"");
                sb.append((String) map.get(str));
                sb.append("\"");
            }
        }
        return sb.toString();
    }
}
