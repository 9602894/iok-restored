package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0072 extends O_0058 implements NavigableSet, O_0272 {
    private static final long serialVersionUID = 912559;
    final transient Comparator<Object> comparator;

    @CheckForNull
    @LazyInit
    transient O_0072 descendingSet;

    public O_0072(Comparator<Object> comparator) {
        this.comparator = comparator;
    }

    @DoNotCall("Use naturalOrder")
    @Deprecated
    public static <E> O_0140 builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Use naturalOrder (which does not accept an expected size)")
    @Deprecated
    public static <E> O_0140 builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> O_0072 construct(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator);
        }
        O_0039.O_0006(i, eArr);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            E o_0001 = eArr[i3];
            if (comparator.compare(o_0001, eArr[i2 - 1]) != 0) {
                eArr[i2] = o_0001;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new O_0148(O_0027.asImmutableList(eArr, i2), (Comparator<Object>) (Comparator) comparator);
    }

    public static <E extends Comparable<? super E>> O_0072 copyOf(E[] eArr) {
        return construct(O_0059.natural(), eArr.length, (Comparable[]) eArr.clone());
    }

    public static <E> O_0072 copyOfSorted(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        if (comparator == null) {
            comparator = O_0059.natural();
        }
        O_0027 o_0027CopyOf = O_0027.copyOf((Collection) sortedSet);
        return o_0027CopyOf.isEmpty() ? emptySet(comparator) : new O_0148(o_0027CopyOf, (Comparator<Object>) (Comparator) comparator);
    }

    public static <E> O_0148 emptySet(Comparator<? super E> comparator) {
        return O_0059.natural().equals(comparator) ? O_0148.NATURAL_EMPTY_SET : new O_0148(O_0027.of(), (Comparator<Object>) (Comparator) comparator);
    }

    public static <E extends Comparable<?>> O_0140 naturalOrder() {
        return new O_0140(O_0059.natural());
    }

    public static <E> O_0072 of() {
        return O_0148.NATURAL_EMPTY_SET;
    }

    public static <E> O_0140 orderedBy(Comparator<E> comparator) {
        return new O_0140(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> O_0140 reverseOrder() {
        return new O_0140(Collections.reverseOrder());
    }

    @DoNotCall("Use toImmutableSortedSet")
    @Deprecated
    public static <E> Collector<E, ?, O_0058> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, O_0072> toImmutableSortedSet(Comparator<? super E> comparator) {
        Collector collector = O_0063.f3458O_0001;
        comparator.getClass();
        return Collector.of(new O_0033(comparator, 0), new O_0070(3), new O_0084(5), new O_0075(7), new Collector.Characteristics[0]);
    }

    @CheckForNull
    public Object ceiling(Object obj) {
        return O_0039.O_0018(tailSet(obj, true).iterator(), null);
    }

    @Override // java.util.SortedSet
    public Comparator<Object> comparator() {
        return this.comparator;
    }

    public abstract O_0072 createDescendingSet();

    @Override // java.util.NavigableSet
    public abstract O_0078 descendingIterator();

    public Object first() {
        return iterator().next();
    }

    @CheckForNull
    public Object floor(Object obj) {
        return O_0039.O_0018(headSet(obj, true).descendingIterator(), null);
    }

    public abstract O_0072 headSetImpl(Object obj, boolean z);

    @CheckForNull
    public Object higher(Object obj) {
        return O_0039.O_0018(tailSet(obj, false).iterator(), null);
    }

    public abstract int indexOf(@CheckForNull Object obj);

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract O_0078 iterator();

    public Object last() {
        return descendingIterator().next();
    }

    @CheckForNull
    public Object lower(Object obj) {
        return O_0039.O_0018(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public abstract O_0072 subSetImpl(Object obj, boolean z, Object obj2, boolean z2);

    public abstract O_0072 tailSetImpl(Object obj, boolean z);

    public int unsafeCompare(Object obj, @CheckForNull Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0325(this.comparator, toArray());
    }

    public static <E> O_0072 copyOf(Iterable<? extends E> iterable) {
        return copyOf(O_0059.natural(), iterable);
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e) {
        return new O_0148(O_0027.of(e), O_0059.natural());
    }

    public static int unsafeCompare(Comparator<?> comparator, Object obj, @CheckForNull Object obj2) {
        return ((Comparator) comparator).compare(obj, obj2);
    }

    @Override // java.util.NavigableSet
    public O_0072 descendingSet() {
        O_0072 o_0072 = this.descendingSet;
        if (o_0072 != null) {
            return o_0072;
        }
        O_0072 o_0072CreateDescendingSet = createDescendingSet();
        this.descendingSet = o_0072CreateDescendingSet;
        o_0072CreateDescendingSet.descendingSet = this;
        return o_0072CreateDescendingSet;
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e, E e2) {
        return construct(O_0059.natural(), 2, e, e2);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public O_0072 headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public O_0072 subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public O_0072 tailSet(Object obj) {
        return tailSet(obj, true);
    }

    public static <E> O_0072 copyOf(Collection<? extends E> collection) {
        return copyOf((Comparator) O_0059.natural(), (Collection) collection);
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e, E e2, E e3) {
        return construct(O_0059.natural(), 3, e, e2, e3);
    }

    @Override // java.util.NavigableSet
    public O_0072 headSet(Object obj, boolean z) {
        obj.getClass();
        return headSetImpl(obj, z);
    }

    @Override // java.util.NavigableSet
    public O_0072 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        org.eclipse.jetty.util.O_0007.O_0005(this.comparator.compare(obj, obj2) <= 0);
        return subSetImpl(obj, z, obj2, z2);
    }

    @Override // java.util.NavigableSet
    public O_0072 tailSet(Object obj, boolean z) {
        obj.getClass();
        return tailSetImpl(obj, z);
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e, E e2, E e3, E e4) {
        return construct(O_0059.natural(), 4, e, e2, e3, e4);
    }

    public static <E> O_0072 copyOf(Iterator<? extends E> it) {
        return copyOf(O_0059.natural(), it);
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e, E e2, E e3, E e4, E e5) {
        return construct(O_0059.natural(), 5, e, e2, e3, e4, e5);
    }

    public static <E extends Comparable<? super E>> O_0072 of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e;
        comparableArr[1] = e2;
        comparableArr[2] = e3;
        comparableArr[3] = e4;
        comparableArr[4] = e5;
        comparableArr[5] = e6;
        System.arraycopy(eArr, 0, comparableArr, 6, eArr.length);
        return construct(O_0059.natural(), length, comparableArr);
    }

    public static <E> O_0072 copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        O_0140 o_0140 = new O_0140(comparator);
        it.getClass();
        while (it.hasNext()) {
            o_0140.O_0001(it.next());
        }
        return o_0140.O_0002();
    }

    public static <E> O_0072 copyOf(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return copyOf((Comparator) comparator, (Iterable) collection);
    }

    public static <E> O_0072 copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Collection collection;
        comparator.getClass();
        if (O_0039.O_0019(comparator, iterable) && (iterable instanceof O_0072)) {
            O_0072 o_0072 = (O_0072) iterable;
            if (!o_0072.isPartialView()) {
                return o_0072;
            }
        }
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<? extends E> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        return construct((Comparator) comparator, array.length, array);
    }

    @DoNotCall("Pass a parameter of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <E> O_0072 of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass parameters of type Comparable")
    @Deprecated
    public static <Z> O_0072 copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }
}
