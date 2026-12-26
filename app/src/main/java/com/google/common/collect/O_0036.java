package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0036 extends O_0352 implements com.google.common.base.O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0036 f3663O_0001 = new O_0036(O_0046.belowAll(), O_0046.aboveAll());
    private static final long serialVersionUID = 0;
    final O_0046 lowerBound;
    final O_0046 upperBound;

    public O_0036(O_0046 o_0046, O_0046 o_00462) {
        o_0046.getClass();
        this.lowerBound = o_0046;
        o_00462.getClass();
        this.upperBound = o_00462;
        if (o_0046.compareTo(o_00462) > 0 || o_0046 == O_0046.aboveAll() || o_00462 == O_0046.belowAll()) {
            StringBuilder sb = new StringBuilder("Invalid range: ");
            StringBuilder sb2 = new StringBuilder(16);
            o_0046.describeAsLowerBound(sb2);
            sb2.append("..");
            o_00462.describeAsUpperBound(sb2);
            sb.append(sb2.toString());
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static <C extends Comparable<?>> O_0036 all() {
        return f3663O_0001;
    }

    public static <C extends Comparable<?>> O_0036 atLeast(C c) {
        return create(O_0046.belowValue(c), O_0046.aboveAll());
    }

    public static <C extends Comparable<?>> O_0036 atMost(C c) {
        return create(O_0046.belowAll(), O_0046.aboveValue(c));
    }

    public static <C extends Comparable<?>> O_0036 closed(C c, C c2) {
        return create(O_0046.belowValue(c), O_0046.aboveValue(c2));
    }

    public static <C extends Comparable<?>> O_0036 closedOpen(C c, C c2) {
        return create(O_0046.belowValue(c), O_0046.belowValue(c2));
    }

    public static int compareOrThrow(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static <C extends Comparable<?>> O_0036 create(O_0046 o_0046, O_0046 o_00462) {
        return new O_0036(o_0046, o_00462);
    }

    public static <C extends Comparable<?>> O_0036 downTo(C c, O_0045 o_0045) {
        int i = O_0332.f3662O_0001[o_0045.ordinal()];
        if (i == 1) {
            return greaterThan(c);
        }
        if (i == 2) {
            return atLeast(c);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> O_0036 encloseAll(Iterable<C> iterable) {
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (O_0059.natural().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it = iterable.iterator();
        C next = it.next();
        next.getClass();
        Comparable comparable = next;
        while (it.hasNext()) {
            C next2 = it.next();
            next2.getClass();
            next = (Comparable) O_0059.natural().min(next, next2);
            comparable = (Comparable) O_0059.natural().max(comparable, next2);
        }
        return closed(next, comparable);
    }

    public static <C extends Comparable<?>> O_0036 greaterThan(C c) {
        return create(O_0046.aboveValue(c), O_0046.aboveAll());
    }

    public static <C extends Comparable<?>> O_0036 lessThan(C c) {
        return create(O_0046.belowAll(), O_0046.belowValue(c));
    }

    public static <C extends Comparable<?>> O_0036 open(C c, C c2) {
        return create(O_0046.aboveValue(c), O_0046.belowValue(c2));
    }

    public static <C extends Comparable<?>> O_0036 openClosed(C c, C c2) {
        return create(O_0046.aboveValue(c), O_0046.aboveValue(c2));
    }

    public static <C extends Comparable<?>> O_0036 range(C c, O_0045 o_0045, C c2, O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1) {
        o_0045.getClass();
        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.getClass();
        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O2 = O_0045.OPEN;
        return create(o_0045 == o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O2 ? O_0046.aboveValue(c) : O_0046.belowValue(c), o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 == o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O2 ? O_0046.belowValue(c2) : O_0046.aboveValue(c2));
    }

    public static <C extends Comparable<?>> O_0059 rangeLexOrdering() {
        return O_0333.INSTANCE;
    }

    public static <C extends Comparable<?>> O_0036 singleton(C c) {
        return closed(c, c);
    }

    public static <C extends Comparable<?>> O_0036 upTo(C c, O_0045 o_0045) {
        int i = O_0332.f3662O_0001[o_0045.ordinal()];
        if (i == 1) {
            return lessThan(c);
        }
        if (i == 2) {
            return atMost(c);
        }
        throw new AssertionError();
    }

    public O_0036 canonical(O_0067 o_0067) {
        o_0067.getClass();
        O_0046 o_0046Canonical = this.lowerBound.canonical(o_0067);
        O_0046 o_0046Canonical2 = this.upperBound.canonical(o_0067);
        return (o_0046Canonical == this.lowerBound && o_0046Canonical2 == this.upperBound) ? this : create(o_0046Canonical, o_0046Canonical2);
    }

    public boolean contains(Comparable comparable) {
        comparable.getClass();
        return this.lowerBound.isLessThan(comparable) && !this.upperBound.isLessThan(comparable);
    }

    public boolean containsAll(Iterable<Comparable> iterable) {
        if (iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext()) {
            return true;
        }
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (O_0059.natural().equals(comparator) || comparator == null) {
                return contains((Comparable) sortedSet.first()) && contains((Comparable) sortedSet.last());
            }
        }
        Iterator<Comparable> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean encloses(O_0036 o_0036) {
        return this.lowerBound.compareTo(o_0036.lowerBound) <= 0 && this.upperBound.compareTo(o_0036.upperBound) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof O_0036)) {
            return false;
        }
        O_0036 o_0036 = (O_0036) obj;
        return this.lowerBound.equals(o_0036.lowerBound) && this.upperBound.equals(o_0036.upperBound);
    }

    public O_0036 gap(O_0036 o_0036) {
        if (this.lowerBound.compareTo(o_0036.upperBound) >= 0 || o_0036.lowerBound.compareTo(this.upperBound) >= 0) {
            boolean z = this.lowerBound.compareTo(o_0036.lowerBound) < 0;
            O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = z ? this : o_0036;
            if (!z) {
                o_0036 = this;
            }
            return create(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound, o_0036.lowerBound);
        }
        throw new IllegalArgumentException("Ranges have a nonempty intersection: " + this + ", " + o_0036);
    }

    public boolean hasLowerBound() {
        return this.lowerBound != O_0046.belowAll();
    }

    public boolean hasUpperBound() {
        return this.upperBound != O_0046.aboveAll();
    }

    public int hashCode() {
        return this.upperBound.hashCode() + (this.lowerBound.hashCode() * 31);
    }

    public O_0036 intersection(O_0036 o_0036) {
        int iCompareTo = this.lowerBound.compareTo(o_0036.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(o_0036.upperBound);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return o_0036;
        }
        O_0046 o_0046 = iCompareTo >= 0 ? this.lowerBound : o_0036.lowerBound;
        O_0046 o_00462 = iCompareTo2 <= 0 ? this.upperBound : o_0036.upperBound;
        org.eclipse.jetty.util.O_0007.O_0009(o_0046.compareTo(o_00462) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, o_0036);
        return create(o_0046, o_00462);
    }

    public boolean isConnected(O_0036 o_0036) {
        return this.lowerBound.compareTo(o_0036.upperBound) <= 0 && o_0036.lowerBound.compareTo(this.upperBound) <= 0;
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public O_0046 lowerBound() {
        return this.lowerBound;
    }

    public O_0045 lowerBoundType() {
        return this.lowerBound.typeAsLowerBound();
    }

    public Comparable lowerEndpoint() {
        return this.lowerBound.endpoint();
    }

    public Object readResolve() {
        return equals(f3663O_0001) ? all() : this;
    }

    public O_0036 span(O_0036 o_0036) {
        int iCompareTo = this.lowerBound.compareTo(o_0036.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(o_0036.upperBound);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return create(iCompareTo <= 0 ? this.lowerBound : o_0036.lowerBound, iCompareTo2 >= 0 ? this.upperBound : o_0036.upperBound);
        }
        return o_0036;
    }

    public String toString() {
        O_0046 o_0046 = this.lowerBound;
        O_0046 o_00462 = this.upperBound;
        StringBuilder sb = new StringBuilder(16);
        o_0046.describeAsLowerBound(sb);
        sb.append("..");
        o_00462.describeAsUpperBound(sb);
        return sb.toString();
    }

    public O_0046 upperBound() {
        return this.upperBound;
    }

    public O_0045 upperBoundType() {
        return this.upperBound.typeAsUpperBound();
    }

    public Comparable upperEndpoint() {
        return this.upperBound.endpoint();
    }

    @Override // com.google.common.base.O_0021
    @Deprecated
    public boolean apply(Comparable comparable) {
        return contains(comparable);
    }
}
