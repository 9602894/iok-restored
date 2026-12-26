package p_0018;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final ArrayDeque f510O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object f511O_0001;

    static {
        char[] cArr = p_0032.O_0016.f831O_0001;
        f510O_0002 = new ArrayDeque(0);
    }

    public static O_0022 O_0001(Object obj) {
        O_0022 o_0022;
        ArrayDeque arrayDeque = f510O_0002;
        synchronized (arrayDeque) {
            o_0022 = (O_0022) arrayDeque.poll();
        }
        if (o_0022 == null) {
            o_0022 = new O_0022();
        }
        o_0022.f511O_0001 = obj;
        return o_0022;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0022)) {
            return false;
        }
        O_0022 o_0022 = (O_0022) obj;
        o_0022.getClass();
        return this.f511O_0001.equals(o_0022.f511O_0001);
    }

    public final int hashCode() {
        return this.f511O_0001.hashCode();
    }
}
