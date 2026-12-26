package p_0018;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0011 implements O_0014 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Map f502O_0002 = Collections.unmodifiableMap(O_0013.f499O_0002);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile Map f503O_0003;

    public final HashMap O_0001() {
        HashMap map = new HashMap();
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (this.f502O_0002.entrySet())) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = ((O_0004) list.get(i)).f501O_0001;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final Map O_0002() {
        if (this.f503O_0003 == null) {
            synchronized (this) {
                try {
                    if (this.f503O_0003 == null) {
                        this.f503O_0003 = Collections.unmodifiableMap(O_0001());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f503O_0003;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O_0011) {
            return this.f502O_0002.equals(((O_0011) obj).f502O_0002);
        }
        return false;
    }

    public final int hashCode() {
        return this.f502O_0002.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f502O_0002 + '}';
    }
}
