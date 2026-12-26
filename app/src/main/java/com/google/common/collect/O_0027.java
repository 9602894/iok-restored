package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.InlineMe;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0027 extends O_0062 implements List, RandomAccess {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0186 f3513O_0002 = new O_0186(0, O_0248.EMPTY);
    private static final long serialVersionUID = -889275714;

    public static <E> O_0027 asImmutableList(Object[] objArr) {
        return asImmutableList(objArr, objArr.length);
    }

    public static <E> O_0066 builder() {
        return new O_0066(4);
    }

    public static <E> O_0066 builderWithExpectedSize(int i) {
        O_0039.O_0009(i, "expectedSize");
        return new O_0066(i);
    }

    public static <E> O_0027 copyOf(Collection<? extends E> collection) {
        if (collection instanceof O_0062) {
            O_0027 o_0027AsList = ((O_0062) collection).asList();
            return o_0027AsList.isPartialView() ? asImmutableList(o_0027AsList.toArray()) : o_0027AsList;
        }
        Object[] array = collection.toArray();
        O_0039.O_0006(array.length, array);
        return asImmutableList(array);
    }

    public static <E> O_0027 of() {
        return O_0248.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> O_0027 sortedCopyOf(Iterable<? extends E> iterable) {
        Collection collection;
        Comparable[] comparableArr = new Comparable[0];
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<? extends E> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collection = arrayList;
        }
        Comparable[] comparableArr2 = (Comparable[]) collection.toArray(comparableArr);
        O_0039.O_0006(comparableArr2.length, comparableArr2);
        Arrays.sort(comparableArr2);
        return asImmutableList(comparableArr2);
    }

    public static <E> Collector<E, ?, O_0027> toImmutableList() {
        return O_0063.f3458O_0001;
    }

    @Override // java.util.List
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean addAll(int i, Collection<Object> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0062
    @InlineMe(replacement = "this")
    @Deprecated
    public final O_0027 asList() {
        return this;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (com.bumptech.glide.O_0006.O_0010(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && com.bumptech.glide.O_0006.O_0010(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    public O_0027 reverse() {
        return size() <= 1 ? this : new O_0106(this);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    public O_0027 subListUnchecked(int i, int i2) {
        return new O_0087(this, i, i2 - i);
    }

    @Override // com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0231(toArray());
    }

    public static <E> O_0027 asImmutableList(Object[] objArr, int i) {
        return i == null ? of() : new O_0248(objArr, i);
    }

    public static <E> O_0027 of(E e) {
        Object[] objArr = {e};
        O_0039.O_0006(1, objArr);
        return asImmutableList(objArr);
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public O_0027 subList(int i, int i2) {
        org.eclipse.jetty.util.O_0007.O_0012(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == null ? of() : subListUnchecked(i, i2);
    }

    @Override // java.util.List
    public O_0268 listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public O_0268 listIterator(int i) {
        org.eclipse.jetty.util.O_0007.O_0007(i, size());
        if (isEmpty()) {
            return f3513O_0002;
        }
        return new O_0186(i, this);
    }

    public static <E> O_0027 of(E e, E e2) {
        Object[] objArr = {e, e2};
        O_0039.O_0006(2, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        O_0066 o_0066 = new O_0066(4);
        o_0066.O_0006(next);
        while (it.hasNext()) {
            o_0066.O_0001(it.next());
        }
        return o_0066.O_0002();
    }

    public static <E> O_0027 of(E e, E e2, E e3) {
        Object[] objArr = {e, e2, e3};
        O_0039.O_0006(3, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4) {
        Object[] objArr = {e, e2, e3, e4};
        O_0039.O_0006(4, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Collection collection;
        comparator.getClass();
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<? extends E> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        O_0039.O_0006(array.length, array);
        Arrays.sort(array, comparator);
        return asImmutableList(array);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5) {
        Object[] objArr = {e, e2, e3, e4, e5};
        O_0039.O_0006(5, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6) {
        Object[] objArr = {e, e2, e3, e4, e5, e6};
        O_0039.O_0006(6, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 copyOf(E[] eArr) {
        if (eArr.length == 0) {
            return of();
        }
        Object[] objArr = (Object[]) eArr.clone();
        O_0039.O_0006(objArr.length, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7) {
        Object[] objArr = {e, e2, e3, e4, e5, e6, e7};
        O_0039.O_0006(7, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 copyOf(Iterable<? extends E> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8) {
        Object[] objArr = {e, e2, e3, e4, e5, e6, e7, e8};
        O_0039.O_0006(8, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) {
        Object[] objArr = {e, e2, e3, e4, e5, e6, e7, e8, e9};
        O_0039.O_0006(9, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10) {
        Object[] objArr = {e, e2, e3, e4, e5, e6, e7, e8, e9, e10};
        O_0039.O_0006(10, objArr);
        return asImmutableList(objArr);
    }

    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11) {
        Object[] objArr = {e, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11};
        O_0039.O_0006(11, objArr);
        return asImmutableList(objArr);
    }

    @SafeVarargs
    public static <E> O_0027 of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E... eArr) {
        org.eclipse.jetty.util.O_0007.O_0006("the total number of elements must fit in an int", eArr.length <= 2147483635);
        int length = eArr.length + 12;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        O_0039.O_0006(length, objArr);
        return asImmutableList(objArr);
    }
}
