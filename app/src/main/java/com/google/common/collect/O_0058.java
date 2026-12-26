package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0058 extends O_0062 implements Set {
    static final int MAX_TABLE_SIZE = 1073741824;
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0027 f3558O_0002;

    public static O_0058 O_0001(int i, Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iChooseTableSize = chooseTableSize(i);
        Object[] objArr2 = new Object[iChooseTableSize];
        int i2 = iChooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                throw new NullPointerException(p_0008.O_0001.O_0005(i5, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iO_0032 = O_0039.O_0032(iHashCode);
            while (true) {
                int i6 = iO_0032 & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iO_0032++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new O_0277(obj4);
        }
        if (chooseTableSize(i4) < iChooseTableSize / 2) {
            return O_0001(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new O_0239(objArr, i3, objArr2, i2, i4);
    }

    public static boolean access$000(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static <E> O_0108 builder() {
        return new O_0108(4);
    }

    public static <E> O_0108 builderWithExpectedSize(int i) {
        O_0039.O_0009(i, "expectedSize");
        O_0108 o_0108 = new O_0108(i);
        o_0108.f3556O_0006 = new Object[chooseTableSize(i)];
        return o_0108;
    }

    public static int chooseTableSize(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            org.eclipse.jetty.util.O_0007.O_0006("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> O_0058 copyOf(Collection<? extends E> collection) {
        if ((collection instanceof O_0058) && !(collection instanceof SortedSet)) {
            O_0058 o_0058 = (O_0058) collection;
            if (!o_0058.isPartialView()) {
                return o_0058;
            }
        }
        Object[] array = collection.toArray();
        return O_0001(array.length, array);
    }

    public static <E> O_0058 of() {
        return O_0239.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, O_0058> toImmutableSet() {
        return O_0063.f3459O_0002;
    }

    @Override // com.google.common.collect.O_0062
    public O_0027 asList() {
        O_0027 o_0027 = this.f3558O_0002;
        if (o_0027 != null) {
            return o_0027;
        }
        O_0027 o_0027CreateAsList = createAsList();
        this.f3558O_0002 = o_0027CreateAsList;
        return o_0027CreateAsList;
    }

    public O_0027 createAsList() {
        return O_0027.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof O_0058) && isHashCodeFast() && ((O_0058) obj).isHashCodeFast() && hashCode() != obj.hashCode()) {
            return false;
        }
        return O_0039.O_0011(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return O_0039.O_0020(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract O_0078 iterator();

    @Override // com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0321(toArray());
    }

    public static <E> O_0058 of(E e) {
        return new O_0277(e);
    }

    public static <E> O_0058 of(E e, E e2) {
        return O_0001(2, e, e2);
    }

    public static <E> O_0058 of(E e, E e2, E e3) {
        return O_0001(3, e, e2, e3);
    }

    public static <E> O_0058 of(E e, E e2, E e3, E e4) {
        return O_0001(4, e, e2, e3, e4);
    }

    public static <E> O_0058 copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> O_0058 of(E e, E e2, E e3, E e4, E e5) {
        return O_0001(5, e, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> O_0058 of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        org.eclipse.jetty.util.O_0007.O_0006("the total number of elements must fit in an int", eArr.length <= 2147483641);
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return O_0001(length, objArr);
    }

    public static <E> O_0058 copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        if (!it.hasNext()) {
            return of((Object) next);
        }
        O_0108 o_0108 = new O_0108(4);
        o_0108.O_0001(next);
        while (it.hasNext()) {
            o_0108.O_0001(it.next());
        }
        return o_0108.O_0002();
    }

    public static <E> O_0058 copyOf(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return O_0001(eArr.length, (Object[]) eArr.clone());
        }
        return of((Object) eArr[0]);
    }
}
