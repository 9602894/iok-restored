package p_0018;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Map f499O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Map f500O_0001;

    static {
        String property = System.getProperty("http.agent");
        if (!TextUtils.isEmpty(property)) {
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            property = sb.toString();
        }
        HashMap map = new HashMap(2);
        if (!TextUtils.isEmpty(property)) {
            map.put("User-Agent", Collections.singletonList(new O_0004(property)));
        }
        f499O_0002 = Collections.unmodifiableMap(map);
    }
}
