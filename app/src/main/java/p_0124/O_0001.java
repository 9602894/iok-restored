package p_0124;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {
    public static void O_0001(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static String O_0002(String str, LinkedHashMap linkedHashMap) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (str.indexOf(38) > 0 || str.indexOf(63) > 0) {
                sb.append("&");
            } else {
                sb.append("?");
            }
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (linkedHashMap.entrySet())) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    String strEncode = URLEncoder.encode((String) it.next(), "UTF-8");
                    sb.append((String) entry.getKey());
                    sb.append("=");
                    sb.append(strEncode);
                    sb.append("&");
                }
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str;
        }
    }
}
