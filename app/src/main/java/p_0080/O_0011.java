package p_0080;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final ConcurrentHashMap f2123O_0001 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0004[] f2124O_0002 = new O_0004[4];

    public static ArrayList O_0001(O_0004 o_0004) {
        ArrayList arrayList = new ArrayList(o_0004.f2117O_0001);
        o_0004.f2117O_0001.clear();
        o_0004.f2118O_0002.clear();
        o_0004.f2119O_0003.clear();
        o_0004.f2120O_0006.setLength(0);
        o_0004.f2121O_0005 = null;
        o_0004.f2122O_0009 = false;
        synchronized (f2124O_0002) {
            for (int i = 0; i < 4; i++) {
                try {
                    O_0004[] o_0004Arr = f2124O_0002;
                    if (o_0004Arr[i] == null) {
                        o_0004Arr[i] = o_0004;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public static O_0004 O_0002() {
        synchronized (f2124O_0002) {
            for (int i = 0; i < 4; i++) {
                try {
                    O_0004[] o_0004Arr = f2124O_0002;
                    O_0004 o_0004 = o_0004Arr[i];
                    if (o_0004 != null) {
                        o_0004Arr[i] = null;
                        return o_0004;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new O_0004();
        }
    }
}
