package com.google.common.collect;

import com.google.errorprone.annotations.DoNotCall;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0077 extends O_0072 {
    final O_0067 domain;

    public O_0077(O_0067 o_0067) {
        super(O_0059.natural());
        this.domain = o_0067;
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public static <E> O_0140 builder() {
        throw new UnsupportedOperationException();
    }

    public static O_0077 closed(int i, int i2) {
        return create(O_0036.closed(Integer.valueOf(i), Integer.valueOf(i2)), O_0067.integers());
    }

    public static O_0077 closedOpen(int i, int i2) {
        return create(O_0036.closedOpen(Integer.valueOf(i), Integer.valueOf(i2)), O_0067.integers());
    }

    public static <C extends Comparable> O_0077 create(O_0036 o_0036, O_0067 o_0067) {
        o_0036.getClass();
        o_0067.getClass();
        try {
            O_0036 o_0036Intersection = !o_0036.hasLowerBound() ? o_0036.intersection(O_0036.atLeast(o_0067.minValue())) : o_0036;
            if (!o_0036.hasUpperBound()) {
                o_0036Intersection = o_0036Intersection.intersection(O_0036.atMost(o_0067.maxValue()));
            }
            if (!o_0036Intersection.isEmpty()) {
                Comparable comparableLeastValueAbove = o_0036.lowerBound.leastValueAbove(o_0067);
                Objects.requireNonNull(comparableLeastValueAbove);
                Comparable comparableGreatestValueBelow = o_0036.upperBound.greatestValueBelow(o_0067);
                Objects.requireNonNull(comparableGreatestValueBelow);
                if (O_0036.compareOrThrow(comparableLeastValueAbove, comparableGreatestValueBelow) <= 0) {
                    return new O_0143(o_0036Intersection, o_0067);
                }
            }
            return new O_0104(o_0067);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 createDescendingSet() {
        return new O_0074(this);
    }

    @Override // com.google.common.collect.O_0072
    public abstract O_0077 headSetImpl(Comparable comparable, boolean z);

    public abstract O_0077 intersection(O_0077 o_0077);

    public abstract O_0036 range();

    public abstract O_0036 range(O_0045 o_0045, O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1);

    @Override // com.google.common.collect.O_0072
    public abstract O_0077 subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2);

    @Override // com.google.common.collect.O_0072
    public abstract O_0077 tailSetImpl(Comparable comparable, boolean z);

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static O_0077 closed(long j, long j2) {
        return create(O_0036.closed(Long.valueOf(j), Long.valueOf(j2)), O_0067.longs());
    }

    public static O_0077 closedOpen(long j, long j2) {
        return create(O_0036.closedOpen(Long.valueOf(j), Long.valueOf(j2)), O_0067.longs());
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet, java.util.SortedSet
    public O_0077 headSet(Comparable comparable) {
        comparable.getClass();
        return headSetImpl(comparable, false);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet, java.util.SortedSet
    public O_0077 subSet(Comparable comparable, Comparable comparable2) {
        comparable.getClass();
        comparable2.getClass();
        org.eclipse.jetty.util.O_0007.O_0005(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, true, comparable2, false);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet, java.util.SortedSet
    public O_0077 tailSet(Comparable comparable) {
        comparable.getClass();
        return tailSetImpl(comparable, true);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0077 headSet(Comparable comparable, boolean z) {
        comparable.getClass();
        return headSetImpl(comparable, z);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0077 tailSet(Comparable comparable, boolean z) {
        comparable.getClass();
        return tailSetImpl(comparable, z);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0077 subSet(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        comparable.getClass();
        comparable2.getClass();
        org.eclipse.jetty.util.O_0007.O_0005(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, z, comparable2, z2);
    }
}
