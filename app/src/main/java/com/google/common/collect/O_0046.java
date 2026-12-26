package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0046 implements Comparable, Serializable {
    private static final long serialVersionUID = 0;
    final Comparable endpoint;

    public O_0046(Comparable comparable) {
        this.endpoint = comparable;
    }

    public static <C extends Comparable> O_0046 aboveAll() {
        return O_0101.f3496O_0001;
    }

    public static <C extends Comparable> O_0046 aboveValue(C c) {
        return new O_0117(c);
    }

    public static <C extends Comparable> O_0046 belowAll() {
        return O_0126.f3497O_0001;
    }

    public static <C extends Comparable> O_0046 belowValue(C c) {
        return new O_0113(c);
    }

    public O_0046 canonical(O_0067 o_0067) {
        return this;
    }

    public abstract void describeAsLowerBound(StringBuilder sb);

    public abstract void describeAsUpperBound(StringBuilder sb);

    public Comparable endpoint() {
        return this.endpoint;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof O_0046)) {
            return false;
        }
        try {
            return compareTo((O_0046) obj) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @CheckForNull
    public abstract Comparable greatestValueBelow(O_0067 o_0067);

    public abstract int hashCode();

    public abstract boolean isLessThan(Comparable comparable);

    @CheckForNull
    public abstract Comparable leastValueAbove(O_0067 o_0067);

    public abstract O_0045 typeAsLowerBound();

    public abstract O_0045 typeAsUpperBound();

    public abstract O_0046 withLowerBoundType(O_0045 o_0045, O_0067 o_0067);

    public abstract O_0046 withUpperBoundType(O_0045 o_0045, O_0067 o_0067);

    @Override // java.lang.Comparable
    public int compareTo(O_0046 o_0046) {
        if (o_0046 == belowAll()) {
            return 1;
        }
        if (o_0046 == aboveAll()) {
            return -1;
        }
        int iCompareOrThrow = O_0036.compareOrThrow(this.endpoint, o_0046.endpoint);
        return iCompareOrThrow != 0 ? iCompareOrThrow : Boolean.compare(this instanceof O_0117, o_0046 instanceof O_0117);
    }
}
