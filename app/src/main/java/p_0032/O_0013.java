package p_0032;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class O_0013 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LinkedHashMap f823O_0001 = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final long f824O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public long f825O_0003;

    public O_0013(long j) {
        this.f824O_0002 = j;
    }

    public final synchronized Object O_0001(Object obj) {
        O_0014 o_0014;
        o_0014 = (O_0014) this.f823O_0001.get(obj);
        return o_0014 != null ? o_0014.f821O_0001 : null;
    }

    public int O_0002(Object obj) {
        return 1;
    }

    public final synchronized Object O_0006(Object obj, Object obj2) {
        int iO_0002 = O_0002(obj2);
        long j = iO_0002;
        if (j >= this.f824O_0002) {
            O_0003(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f825O_0003 += j;
        }
        O_0014 o_0014 = (O_0014) this.f823O_0001.put(obj, obj2 == null ? null : new O_0014(obj2, iO_0002));
        if (o_0014 != null) {
            this.f825O_0003 -= (long) o_0014.f822O_0002;
            if (!o_0014.f821O_0001.equals(obj2)) {
                O_0003(obj, o_0014.f821O_0001);
            }
        }
        O_0005(this.f824O_0002);
        return o_0014 != null ? o_0014.f821O_0001 : null;
    }

    public final synchronized void O_0005(long j) {
        while (this.f825O_0003 > j) {
            Iterator it = this.f823O_0001.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            O_0014 o_0014 = (O_0014) entry.getValue();
            this.f825O_0003 -= (long) o_0014.f822O_0002;
            Object key = entry.getKey();
            it.remove();
            O_0003(key, o_0014.f821O_0001);
        }
    }

    public void O_0003(Object obj, Object obj2) {
    }
}
