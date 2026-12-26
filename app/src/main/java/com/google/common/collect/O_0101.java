package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0101 extends O_0046 {
    public O_0101(String arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0101 f3496O_0001 = new O_0101("");
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f3496O_0001;
    }

    @Override // com.google.common.collect.O_0046, java.lang.Comparable
    public int compareTo(O_0046 o_0046) {
        return o_0046 == this ? 0 : 1;
    }

    @Override // com.google.common.collect.O_0046
    public void describeAsLowerBound(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // com.google.common.collect.O_0046
    public void describeAsUpperBound(StringBuilder sb) {
        sb.append("+∞)");
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> endpoint() {
        throw new IllegalStateException("range unbounded on this side");
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> greatestValueBelow(O_0067 o_0067) {
        return o_0067.maxValue();
    }

    @Override // com.google.common.collect.O_0046
    public int hashCode() {
        return System.identityHashCode(this);
    }

    // com.google.common.collect.O_0046
    public boolean isLessThan(Comparable comparable) {
        return false;
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> leastValueAbove(O_0067 o_0067) {
        throw new AssertionError();
    }

    public String toString() {
        return "+∞";
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsLowerBound() {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsUpperBound() {
        throw new IllegalStateException();
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withLowerBoundType(O_0045 o_0045, O_0067 o_0067) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withUpperBoundType(O_0045 o_0045, O_0067 o_0067) {
        throw new IllegalStateException();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return compareTo((O_0046) obj);
    }
}
