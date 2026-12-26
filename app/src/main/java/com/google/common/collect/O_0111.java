package com.google.common.collect;

import com.google.errorprone.annotations.DoNotCall;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0111 extends O_0043 implements Serializable {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0111 f3552O_0003 = new O_0111(O_0027.of());

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0111 f3553O_0006 = new O_0111(O_0027.of(O_0036.all()));

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final transient O_0027 f3554O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0111 f3555O_0002;

    public O_0111(O_0027 o_0027) {
        this.f3554O_0001 = o_0027;
    }

    public static <C extends Comparable> O_0111 all() {
        return f3553O_0006;
    }

    public static <C extends Comparable<?>> O_0165 builder() {
        return new O_0165();
    }

    public static <C extends Comparable<?>> O_0111 copyOf(Iterable<O_0036> iterable) {
        O_0165 o_0165 = new O_0165();
        for (O_0036 o_0036 : iterable) {
            if (o_0036.isEmpty()) {
                throw new IllegalArgumentException(p_0050.O_0003.O_0015("range must not be empty, but was %s", o_0036));
            }
            o_0165.f3551O_0001.add(o_0036);
        }
        return o_0165.O_0001();
    }

    public static <C extends Comparable> O_0111 of() {
        return f3552O_0003;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<O_0036, ?, O_0111> toImmutableRangeSet() {
        return O_0063.f3460O_0003;
    }

    public static <C extends Comparable<?>> O_0111 unionOf(Iterable<O_0036> iterable) {
        return copyOf(O_0132.create(iterable));
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void add(O_0036 o_0036) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void addAll(O_0116 o_0116) {
        throw new UnsupportedOperationException();
    }

    public O_0072 asSet(O_0067 o_0067) {
        o_0067.getClass();
        if (isEmpty()) {
            return O_0072.of();
        }
        O_0036 o_0036Canonical = span().canonical(o_0067);
        if (!o_0036Canonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!o_0036Canonical.hasUpperBound()) {
            try {
                o_0067.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new O_0213(this, o_0067);
    }

    public void clear() {
        remove(O_0036.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    public O_0111 difference(O_0116 o_0116) {
        O_0132 o_0132Create = O_0132.create(this);
        o_0132Create.removeAll(o_0116);
        return copyOf(o_0132Create);
    }

    @Override // com.google.common.collect.O_0116
    public boolean encloses(O_0036 o_0036) {
        int iO_0002 = O_0039.O_0002(this.f3554O_0001, new androidx.media3.common.O_0005(19), o_0036.lowerBound, O_0059.natural(), O_0127.ANY_PRESENT, O_0136.NEXT_LOWER);
        return iO_0002 != -1 && ((O_0036) this.f3554O_0001.get(iO_0002)).encloses(o_0036);
    }

    public boolean enclosesAll(O_0116 o_0116) {
        return enclosesAll(o_0116.asRanges());
    }


    public O_0111 intersection(O_0116 o_0116) {
        O_0132 o_0132Create = O_0132.create(this);
        o_0132Create.removeAll(o_0116.complement());
        return copyOf(o_0132Create);
    }

    public boolean intersects(O_0036 o_0036) {
        int iO_0002 = O_0039.O_0002(this.f3554O_0001, new androidx.media3.common.O_0005(19), o_0036.lowerBound, O_0059.natural(), O_0127.ANY_PRESENT, O_0136.NEXT_HIGHER);
        O_0027 o_0027 = this.f3554O_0001;
        if (iO_0002 < o_0027.size() && ((O_0036) o_0027.get(iO_0002)).isConnected(o_0036) && !((O_0036) o_0027.get(iO_0002)).intersection(o_0036).isEmpty()) {
            return true;
        }
        if (iO_0002 > 0) {
            int i = iO_0002 - 1;
            if (((O_0036) o_0027.get(i)).isConnected(o_0036) && !((O_0036) o_0027.get(i)).intersection(o_0036).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.O_0116
    public boolean isEmpty() {
        return this.f3554O_0001.isEmpty();
    }

    public boolean isPartialView() {
        return this.f3554O_0001.isPartialView();
    }

    @CheckForNull
    public O_0036 rangeContaining(Comparable comparable) {
        int iO_0002 = O_0039.O_0002(this.f3554O_0001, new androidx.media3.common.O_0005(19), O_0046.belowValue(comparable), O_0059.natural(), O_0127.ANY_PRESENT, O_0136.NEXT_LOWER);
        if (iO_0002 == -1) {
            return null;
        }
        O_0036 o_0036 = (O_0036) this.f3554O_0001.get(iO_0002);
        if (o_0036.contains(comparable)) {
            return o_0036;
        }
        return null;
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void remove(O_0036 o_0036) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void removeAll(O_0116 o_0116) {
        throw new UnsupportedOperationException();
    }

    public O_0036 span() {
        O_0027 o_0027 = this.f3554O_0001;
        if (o_0027.isEmpty()) {
            throw new NoSuchElementException();
        }
        return O_0036.create(((O_0036) o_0027.get(0)).lowerBound, ((O_0036) o_0027.get(o_0027.size() - 1)).upperBound);
    }

    public O_0111 union(O_0116 o_0116) {
        Iterable[] iterableArr = {asRanges(), o_0116.asRanges()};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return unionOf(new O_0185(iterableArr));
    }

    public Object writeReplace() {
        return new O_0320(this.f3554O_0001);
    }

    public static <C extends Comparable> O_0111 of(O_0036 o_0036) {
        o_0036.getClass();
        if (o_0036.isEmpty()) {
            return of();
        }
        return o_0036.equals(O_0036.all()) ? all() : new O_0111(O_0027.of(o_0036));
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void addAll(Iterable<O_0036> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: merged with bridge method [inline-methods] */
    public O_0058 m740asDescendingSetOfRanges() {
        O_0027 o_0027 = this.f3554O_0001;
        return o_0027.isEmpty() ? O_0058.of() : new O_0148(o_0027.reverse(), O_0036.rangeLexOrdering().reverse());
    }

    @Override // com.google.common.collect.O_0116
    public O_0058 asRanges() {
        O_0027 o_0027 = this.f3554O_0001;
        return o_0027.isEmpty() ? O_0058.of() : new O_0148(o_0027, O_0036.rangeLexOrdering());
    }

    @Override // com.google.common.collect.O_0116
    public O_0111 complement() {
        O_0111 o_0111 = this.f3555O_0002;
        if (o_0111 != null) {
            return o_0111;
        }
        O_0027 o_0027 = this.f3554O_0001;
        if (o_0027.isEmpty()) {
            O_0111 o_0111All = all();
            this.f3555O_0002 = o_0111All;
            return o_0111All;
        }
        if (o_0027.size() == 1 && ((O_0036) o_0027.get(0)).equals(O_0036.all())) {
            O_0111 o_0111Of = of();
            this.f3555O_0002 = o_0111Of;
            return o_0111Of;
        }
        O_0111 o_01112 = new O_0111(new O_0250(this), this);
        this.f3555O_0002 = o_01112;
        return o_01112;
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses((O_0036) it.next())) {
                return false;
            }
        }
        return true;
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public void removeAll(Iterable<O_0036> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: subRangeSet, reason: merged with bridge method [inline-methods] */
    public O_0111 m741subRangeSet(O_0036 o_0036) {
        int iO_0002;
        int size;
        if (!isEmpty()) {
            O_0036 o_0036Span = span();
            if (o_0036.encloses(o_0036Span)) {
                return this;
            }
            if (o_0036.isConnected(o_0036Span)) {
                O_0027 o_0027Of = this.f3554O_0001;
                if (o_0027Of.isEmpty() || o_0036.isEmpty()) {
                    o_0027Of = O_0027.of();
                } else if (!o_0036.encloses(span())) {
                    if (o_0036.hasLowerBound()) {
                        androidx.media3.common.O_0005 o_0005 = new androidx.media3.common.O_0005(20);
                        O_0046 o_0046 = o_0036.lowerBound;
                        O_0127 o_0127 = O_0127.FIRST_AFTER;
                        O_0136 o_0136 = O_0136.NEXT_HIGHER;
                        o_0046.getClass();
                        iO_0002 = O_0039.O_0002(o_0027Of, o_0005, o_0046, O_0059.natural(), o_0127, o_0136);
                    } else {
                        iO_0002 = 0;
                    }
                    if (o_0036.hasUpperBound()) {
                        androidx.media3.common.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new androidx.media3.common.O_0005(21);
                        O_0046 o_00462 = o_0036.upperBound;
                        O_0127 o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO1 = O_0127.FIRST_PRESENT;
                        O_0136 o_01362 = O_0136.NEXT_HIGHER;
                        o_00462.getClass();
                        size = O_0039.O_0002(o_0027Of, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, o_00462, O_0059.natural(), o00O0000o00O0OOoo0o0ooO00oo000oo00oOOoO1, o_01362);
                    } else {
                        size = o_0027Of.size();
                    }
                    int i = size - iO_0002;
                    o_0027Of = i == 0 ? O_0027.of() : new O_0318(this, i, iO_0002, o_0036);
                }
                return new O_0111(o_0027Of);
            }
        }
        return of();
    }

    public O_0111(O_0250 o_0250, O_0111 o_0111) {
        this.f3554O_0001 = o_0250;
        this.f3555O_0002 = o_0111;
    }

    public static <C extends Comparable> O_0111 copyOf(O_0116 o_0116) {
        o_0116.getClass();
        if (o_0116.isEmpty()) {
            return of();
        }
        if (o_0116.encloses(O_0036.all())) {
            return all();
        }
        if (o_0116 instanceof O_0111) {
            O_0111 o_0111 = (O_0111) o_0116;
            if (!o_0111.isPartialView()) {
                return o_0111;
            }
        }
        return new O_0111(O_0027.copyOf((Collection) o_0116.asRanges()));
    }
}
