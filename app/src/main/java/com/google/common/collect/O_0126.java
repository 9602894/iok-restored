package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0126 extends O_0046 {
    public O_0126(String arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0126 f3497O_0001 = new O_0126("");
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f3497O_0001;
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 canonical(O_0067 o_0067) {
        try {
            return O_0046.belowValue(o_0067.minValue());
        } catch (NoSuchElementException unused) {
            return this;
        }
    }

    @Override // com.google.common.collect.O_0046, java.lang.Comparable
    public int compareTo(O_0046 o_0046) {
        return o_0046 == this ? 0 : -1;
    }

    @Override // com.google.common.collect.O_0046
    public void describeAsLowerBound(StringBuilder sb) {
        sb.append("(-∞");
    }

    @Override // com.google.common.collect.O_0046
    public void describeAsUpperBound(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> endpoint() {
        throw new IllegalStateException("range unbounded on this side");
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> greatestValueBelow(O_0067 o_0067) {
        throw new AssertionError();
    }

    @Override // com.google.common.collect.O_0046
    public int hashCode() {
        return System.identityHashCode(this);
    }

    // com.google.common.collect.O_0046
    public boolean isLessThan(Comparable comparable) {
        return true;
    }

    @Override // com.google.common.collect.O_0046
    public Comparable<?> leastValueAbove(O_0067 o_0067) {
        return o_0067.minValue();
    }

    public String toString() {
        return "-∞";
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsLowerBound() {
        throw new IllegalStateException();
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsUpperBound() {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withLowerBoundType(O_0045 o_0045, O_0067 o_0067) {
        throw new IllegalStateException();
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withUpperBoundType(O_0045 o_0045, O_0067 o_0067) {
        throw new AssertionError("this statement should be unreachable");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return compareTo((O_0046) obj);
    }
}
