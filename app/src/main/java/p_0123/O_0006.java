package p_0123;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends O_0002 implements O_0001 {
    public O_0006(int arg0, int arg1, int arg2) { super(arg0, arg1, arg2); }


    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0006 f1699O_0006 = new O_0006(1, 0, 1);

    @Override // p_0123.O_0002
    public final boolean equals(Object obj) {
        if (obj instanceof O_0006) {
            if (!isEmpty() || !((O_0006) obj).isEmpty()) {
                O_0006 o_0006 = (O_0006) obj;
                if (this.f1692O_0001 == o_0006.f1692O_0001) {
                    if (this.f1693O_0002 == o_0006.f1693O_0002) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p_0123.O_0001
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this.f1693O_0002);
    }

    @Override // p_0123.O_0001
    public final Comparable getStart() {
        return Integer.valueOf(this.f1692O_0001);
    }

    @Override // p_0123.O_0002
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f1692O_0001 * 31) + this.f1693O_0002;
    }

    @Override // p_0123.O_0002
    public final boolean isEmpty() {
        return this.f1692O_0001 > this.f1693O_0002;
    }

    @Override // p_0123.O_0002
    public final String toString() {
        return this.f1692O_0001 + ".." + this.f1693O_0002;
    }
}
