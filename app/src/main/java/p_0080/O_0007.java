package p_0080;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final ArrayList f2104O_0006 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object f2105O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0015 f2106O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0007 f2107O_0003;

    public static O_0007 O_0001(O_0015 o_0015, Object obj) {
        ArrayList arrayList = f2104O_0006;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    O_0007 o_0007 = new O_0007();
                    o_0007.f2105O_0001 = obj;
                    o_0007.f2106O_0002 = o_0015;
                    return o_0007;
                }
                O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = (O_0007) arrayList.remove(size - 1);
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f2105O_0001 = obj;
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f2106O_0002 = o_0015;
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f2107O_0003 = null;
                return o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
