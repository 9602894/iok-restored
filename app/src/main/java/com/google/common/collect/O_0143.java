package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0143 extends O_0077 {
    private static final long serialVersionUID = 0;
    private final O_0036 range;

    public O_0143(O_0036 o_0036, O_0067 o_0067) {
        super(o_0067);
        this.range = o_0036;
    }

    public static boolean access$000(Comparable comparable, Comparable comparable2) {
        return comparable2 != null && O_0036.compareOrThrow(comparable, comparable2) == 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public final O_0077 O_0002(O_0036 o_0036) {
        return this.range.isConnected(o_0036) ? O_0077.create(this.range.intersection(o_0036), this.domain) : new O_0104(this.domain);
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.range.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        return O_0039.O_0014(this, collection);
    }

    @Override // com.google.common.collect.O_0058
    public O_0027 createAsList() {
        return this.domain.supportsFastOffset ? new O_0335(this) : super.createAsList();
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0143) {
            O_0143 o_0143 = (O_0143) obj;
            if (this.domain.equals(o_0143.domain)) {
                return first().equals(o_0143.first()) && last().equals(o_0143.last());
            }
        }
        return super.equals(obj);
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public int hashCode() {
        return O_0039.O_0020(this);
    }

    @Override // com.google.common.collect.O_0072
    public int indexOf(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        return (int) this.domain.distance(first(), (Comparable) obj);
    }

    @Override // com.google.common.collect.O_0077
    public O_0077 intersection(O_0077 o_0077) {
        o_0077.getClass();
        org.eclipse.jetty.util.O_0007.O_0005(this.domain.equals(o_0077.domain));
        if (o_0077.isEmpty()) {
            return o_0077;
        }
        Comparable comparable = (Comparable) O_0059.natural().max(first(), (Comparable) o_0077.first());
        Comparable comparable2 = (Comparable) O_0059.natural().min(last(), (Comparable) o_0077.last());
        return comparable.compareTo(comparable2) <= 0 ? O_0077.create(O_0036.closed(comparable, comparable2), this.domain) : new O_0104(this.domain);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.O_0077
    public O_0036 range() {
        O_0045 o_0045 = O_0045.CLOSED;
        return range(o_0045, o_0045);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jDistance = this.domain.distance(first(), last());
        if (jDistance >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jDistance) + 1;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0336(this.range, this.domain, null);
    }

    @Override // com.google.common.collect.O_0072, java.util.NavigableSet
    public O_0078 descendingIterator() {
        return new O_0334(this, last());
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Comparable first() {
        Comparable comparableLeastValueAbove = this.range.lowerBound.leastValueAbove(this.domain);
        Objects.requireNonNull(comparableLeastValueAbove);
        return comparableLeastValueAbove;
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 headSetImpl(Comparable comparable, boolean z) {
        return O_0002(O_0036.upTo(comparable, O_0045.forBoolean(z)));
    }

    @Override // com.google.common.collect.O_0072, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return new O_0263(this, first());
    }

    @Override // com.google.common.collect.O_0072, java.util.SortedSet
    public Comparable last() {
        Comparable comparableGreatestValueBelow = this.range.upperBound.greatestValueBelow(this.domain);
        Objects.requireNonNull(comparableGreatestValueBelow);
        return comparableGreatestValueBelow;
    }

    @Override // com.google.common.collect.O_0077
    public O_0036 range(O_0045 o_0045, O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1) {
        return O_0036.create(this.range.lowerBound.withLowerBoundType(o_0045, this.domain), this.range.upperBound.withUpperBoundType(o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1, this.domain));
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return (comparable.compareTo(comparable2) != 0 || z || z2) ? O_0002(O_0036.range(comparable, O_0045.forBoolean(z), comparable2, O_0045.forBoolean(z2))) : new O_0104(this.domain);
    }

    @Override // com.google.common.collect.O_0077, com.google.common.collect.O_0072
    public O_0077 tailSetImpl(Comparable comparable, boolean z) {
        return O_0002(O_0036.downTo(comparable, O_0045.forBoolean(z)));
    }
    @Override // com.google.common.collect.O_0072
    public O_0072 headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.O_0072
    public O_0072 tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }
    @Override // com.google.common.collect.O_0072
    public O_0072 subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }
}
