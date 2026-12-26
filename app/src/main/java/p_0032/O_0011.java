package p_0032;

/* JADX INFO: loaded from: classes.dex */
public final class O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Class f827O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Class f828O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Class f829O_0003;

    public O_0011(Class cls, Class cls2, Class cls3) {
        this.f827O_0001 = cls;
        this.f828O_0002 = cls2;
        this.f829O_0003 = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O_0011.class != obj.getClass()) {
            return false;
        }
        O_0011 o_0011 = (O_0011) obj;
        return this.f827O_0001.equals(o_0011.f827O_0001) && this.f828O_0002.equals(o_0011.f828O_0002) && O_0016.O_0002(this.f829O_0003, o_0011.f829O_0003);
    }

    public final int hashCode() {
        int iHashCode = (this.f828O_0002.hashCode() + (this.f827O_0001.hashCode() * 31)) * 31;
        Class cls = this.f829O_0003;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f827O_0001 + ", second=" + this.f828O_0002 + '}';
    }
}
