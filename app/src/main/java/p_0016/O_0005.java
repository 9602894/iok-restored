package p_0016;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f412O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f413O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Class f414O_0003;

    public O_0005(O_0009 o_0009) {
        this.f412O_0001 = o_0009;
    }

    @Override // p_0016.O_0007
    public final void O_0001() {
        this.f412O_0001.O_0002(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0005)) {
            return false;
        }
        O_0005 o_0005 = (O_0005) obj;
        return this.f413O_0002 == o_0005.f413O_0002 && this.f414O_0003 == o_0005.f414O_0003;
    }

    public final int hashCode() {
        int i = this.f413O_0002 * 31;
        Class cls = this.f414O_0003;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f413O_0002 + "array=" + this.f414O_0003 + '}';
    }
}
