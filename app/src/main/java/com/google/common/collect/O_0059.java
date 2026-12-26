package com.google.common.collect;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0059 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static O_0059 allEqual() {
        return O_0053.INSTANCE;
    }

    public static O_0059 arbitrary() {
        return O_0351.f3661O_0001;
    }

    public static <T> O_0059 explicit(List<T> list) {
        return new O_0137(list);
    }

    public static <T> O_0059 from(Comparator<T> comparator) {
        return comparator instanceof O_0059 ? (O_0059) comparator : new O_0094(comparator);
    }

    public static <C extends Comparable> O_0059 natural() {
        return O_0205.INSTANCE;
    }

    public static O_0059 usingToString() {
        return O_0291.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    public <U> O_0059 compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new O_0092(this, comparator);
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i) {
        return reverse().leastOf(iterable, i);
    }

    public <E> O_0027 immutableSortedCopy(Iterable<E> iterable) {
        return O_0027.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i) {
                    array = Arrays.copyOf(array, i);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i);
    }

    public <S> O_0059 lexicographical() {
        return new O_0259(this);
    }

    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <S> O_0059 nullsFirst() {
        return new O_0260(this);
    }

    public <S> O_0059 nullsLast() {
        return new O_0261(this);
    }

    public <T2> O_0059 onKeys() {
        return onResultOf(O_0167.KEY);
    }

    public <F> O_0059 onResultOf(com.google.common.base.O_0004 o_0004) {
        return new O_0086(o_0004, this);
    }

    public <S> O_0059 reverse() {
        return new O_0262(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Collection collection;
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<E> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        Arrays.sort(array, this);
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return new ArrayList(listAsList);
    }

    public static <T> O_0059 explicit(T t, T... tArr) {
        return explicit(new O_0328(t, tArr));
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i) {
        return reverse().leastOf(it, i);
    }

    public static <T> O_0059 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new O_0092(iterable);
    }

    @Deprecated
    public static <T> O_0059 from(O_0059 o_0059) {
        o_0059.getClass();
        return o_0059;
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    public <E> E min(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e, E e2, E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e, E e2, E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:1: B:49:0x00dc->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e A[SYNTHETIC] */
    public <E> List<E> leastOf(Iterator<E> it, int i) {
        int iNumberOfLeadingZeros;
        int i2;
        int i3;
        int i4;
        int i5;
        Object obj;
        int i6;
        int i7;
        it.getClass();
        O_0039.O_0009(i, "k");
        if (i == 0 || !it.hasNext()) {
            return Collections.emptyList();
        }
        if (i >= 1073741823) {
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            Collections.sort(arrayList, this);
            if (arrayList.size() > i) {
                arrayList.subList(i, arrayList.size()).clear();
            }
            arrayList.trimToSize();
            return Collections.unmodifiableList(arrayList);
        }
        O_0115 o_0115 = new O_0115(this, i);
        while (true) {
            boolean zHasNext = it.hasNext();
            int iMax = 0;
            O_0059 o_0059 = o_0115.f3694O_0002;
            Object[] objArr = o_0115.f3695O_0003;
            int i8 = o_0115.f3693O_0001;
            if (zHasNext) {
                E next = it.next();
                if (i8 != 0) {
                    int i9 = o_0115.f3696O_0006;
                    if (i9 == 0) {
                        objArr[0] = next;
                        o_0115.f3697O_0005 = next;
                        o_0115.f3696O_0006 = 1;
                    } else if (i9 < i8) {
                        o_0115.f3696O_0006 = i9 + 1;
                        objArr[i9] = next;
                        if (o_0059.compare(next, o_0115.f3697O_0005) > 0) {
                            o_0115.f3697O_0005 = next;
                        }
                    } else if (o_0059.compare(next, o_0115.f3697O_0005) < 0) {
                        int i10 = o_0115.f3696O_0006;
                        int i11 = i10 + 1;
                        o_0115.f3696O_0006 = i11;
                        objArr[i10] = next;
                        int i12 = i8 * 2;
                        if (i11 == i12) {
                            int i13 = i12 - 1;
                            RoundingMode roundingMode = RoundingMode.CEILING;
                            if (i13 > 0) {
                                switch (p_0094.O_0006.f1613O_0001[roundingMode.ordinal()]) {
                                    case 1:
                                        p_0050.O_0003.O_0008((((i12 + (-2)) & i13) == 0) & (i13 > 0));
                                    case 2:
                                    case 3:
                                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i13);
                                        i2 = iNumberOfLeadingZeros * 3;
                                        i3 = i13;
                                        i4 = 0;
                                        i5 = 0;
                                        while (iMax < i3) {
                                            int i14 = ((iMax + i3) + 1) >>> 1;
                                            obj = objArr[i14];
                                            objArr[i14] = objArr[i3];
                                            i6 = iMax;
                                            i7 = i6;
                                            while (i6 < i3) {
                                                if (o_0059.compare(objArr[i6], obj) < 0) {
                                                    Object obj2 = objArr[i7];
                                                    objArr[i7] = objArr[i6];
                                                    objArr[i6] = obj2;
                                                    i7++;
                                                }
                                                i6++;
                                            }
                                            objArr[i3] = objArr[i7];
                                            objArr[i7] = obj;
                                            if (i7 > i8) {
                                                i3 = i7 - 1;
                                            } else {
                                                if (i7 < i8) {
                                                    iMax = Math.max(i7, iMax + 1);
                                                    i5 = i7;
                                                }
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                            i4++;
                                            if (i4 >= i2) {
                                                Arrays.sort(objArr, iMax, i3 + 1, o_0059);
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        o_0115.f3696O_0006 = i8;
                                        o_0115.f3697O_0005 = objArr[i5];
                                        while (true) {
                                            i5++;
                                            if (i5 < i8) {
                                                if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                    o_0115.f3697O_0005 = objArr[i5];
                                                }
                                            }
                                        }
                                        break;
                                    case 4:
                                    case 5:
                                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(i12 - 2);
                                        i2 = iNumberOfLeadingZeros * 3;
                                        i3 = i13;
                                        i4 = 0;
                                        i5 = 0;
                                        while (iMax < i3) {
                                            int i15 = ((iMax + i3) + 1) >>> 1;
                                            obj = objArr[i15];
                                            objArr[i15] = objArr[i3];
                                            i6 = iMax;
                                            i7 = i6;
                                            while (i6 < i3) {
                                                if (o_0059.compare(objArr[i6], obj) < 0) {
                                                    Object obj3 = objArr[i7];
                                                    objArr[i7] = objArr[i6];
                                                    objArr[i6] = obj3;
                                                    i7++;
                                                }
                                                i6++;
                                            }
                                            objArr[i3] = objArr[i7];
                                            objArr[i7] = obj;
                                            if (i7 > i8) {
                                                i3 = i7 - 1;
                                            } else {
                                                if (i7 < i8) {
                                                    iMax = Math.max(i7, iMax + 1);
                                                    i5 = i7;
                                                }
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                            i4++;
                                            if (i4 >= i2) {
                                                Arrays.sort(objArr, iMax, i3 + 1, o_0059);
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        o_0115.f3696O_0006 = i8;
                                        o_0115.f3697O_0005 = objArr[i5];
                                        while (true) {
                                            i5++;
                                            if (i5 < i8) {
                                                if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                    o_0115.f3697O_0005 = objArr[i5];
                                                }
                                            }
                                        }
                                        break;
                                    case 6:
                                    case 7:
                                    case 8:
                                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i13);
                                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros2) - i13))) >>> 31);
                                        i2 = iNumberOfLeadingZeros * 3;
                                        i3 = i13;
                                        i4 = 0;
                                        i5 = 0;
                                        while (iMax < i3) {
                                            int i16 = ((iMax + i3) + 1) >>> 1;
                                            obj = objArr[i16];
                                            objArr[i16] = objArr[i3];
                                            i6 = iMax;
                                            i7 = i6;
                                            while (i6 < i3) {
                                                if (o_0059.compare(objArr[i6], obj) < 0) {
                                                    Object obj4 = objArr[i7];
                                                    objArr[i7] = objArr[i6];
                                                    objArr[i6] = obj4;
                                                    i7++;
                                                }
                                                i6++;
                                            }
                                            objArr[i3] = objArr[i7];
                                            objArr[i7] = obj;
                                            if (i7 > i8) {
                                                i3 = i7 - 1;
                                            } else {
                                                if (i7 < i8) {
                                                    iMax = Math.max(i7, iMax + 1);
                                                    i5 = i7;
                                                }
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                            i4++;
                                            if (i4 >= i2) {
                                                Arrays.sort(objArr, iMax, i3 + 1, o_0059);
                                                o_0115.f3696O_0006 = i8;
                                                o_0115.f3697O_0005 = objArr[i5];
                                                while (true) {
                                                    i5++;
                                                    if (i5 < i8) {
                                                        if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                            o_0115.f3697O_0005 = objArr[i5];
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        o_0115.f3696O_0006 = i8;
                                        o_0115.f3697O_0005 = objArr[i5];
                                        while (true) {
                                            i5++;
                                            if (i5 < i8) {
                                                if (o_0059.compare(objArr[i5], o_0115.f3697O_0005) > 0) {
                                                    o_0115.f3697O_0005 = objArr[i5];
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            } else {
                                throw new IllegalArgumentException(p_0008.O_0001.O_0009(i13, "x (", ") must be > 0"));
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                Arrays.sort(objArr, 0, o_0115.f3696O_0006, o_0059);
                if (o_0115.f3696O_0006 > i8) {
                    Arrays.fill(objArr, i8, objArr.length, (Object) null);
                    o_0115.f3696O_0006 = i8;
                    o_0115.f3697O_0005 = objArr[i8 - 1];
                }
                return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, o_0115.f3696O_0006)));
            }
        }
    }
}
