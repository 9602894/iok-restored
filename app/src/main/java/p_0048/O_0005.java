package p_0048;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 implements Serializable {
    private final Object first;
    private final Object second;

    public O_0005(Object obj, Object obj2) {
        this.first = obj;
        this.second = obj2;
    }

    public static /* synthetic */ O_0005 copy$default(O_0005 o_0005, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = o_0005.first;
        }
        if ((i & 2) != 0) {
            obj2 = o_0005.second;
        }
        return o_0005.copy(obj, obj2);
    }

    public final Object component1() {
        return this.first;
    }

    public final Object component2() {
        return this.second;
    }

    public final O_0005 copy(Object obj, Object obj2) {
        return new O_0005(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O_0005)) {
            return false;
        }
        O_0005 o_0005 = (O_0005) obj;
        return kotlin.jvm.internal.O_0007.O_0001(this.first, o_0005.first) && kotlin.jvm.internal.O_0007.O_0001(this.second, o_0005.second);
    }

    public final Object getFirst() {
        return this.first;
    }

    public final Object getSecond() {
        return this.second;
    }

    public int hashCode() {
        Object obj = this.first;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.second;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.first + ", " + this.second + ')';
    }
}
