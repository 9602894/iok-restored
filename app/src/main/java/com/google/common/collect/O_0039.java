package com.google.common.collect;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0039 {
    public static boolean O_0001(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int O_0002(List list, com.google.common.base.O_0004 o_0004, Object obj, O_0059 o_0059, O_0127 o_0127, O_0136 o_0136) {
        AbstractList abstractListO_0086 = O_0086(list, o_0004);
        o_0059.getClass();
        o_0127.getClass();
        o_0136.getClass();
        if (!(abstractListO_0086 instanceof RandomAccess)) {
            abstractListO_0086 = new ArrayList(abstractListO_0086);
        }
        int size = abstractListO_0086.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iCompare = o_0059.compare(obj, abstractListO_0086.get(i2));
            if (iCompare < 0) {
                size = i2 - 1;
            } else {
                if (iCompare <= 0) {
                    return o_0127.resultIndex(o_0059, obj, abstractListO_0086.subList(i, size + 1), i2 - i) + i;
                }
                i = i2 + 1;
            }
        }
        return o_0136.resultIndex(i);
    }

    public static int O_0003(int i) {
        if (i < 3) {
            O_0009(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static void O_0006(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(p_0008.O_0001.O_0005(i2, "at index "));
            }
        }
    }

    public static void O_0005(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void O_0009(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static void O_0008(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0010("distance cannot be negative but was: ", j));
        }
    }

    public static void O_0010(boolean z) {
        org.eclipse.jetty.util.O_0007.O_0013(z, "no calls to next() since the last call to remove()");
    }

    public static void O_0007(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean O_0012(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean O_0014(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static Object O_0013(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0005(i, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i <= 256) {
            return new byte[i];
        }
        return i <= 65536 ? new short[i] : new int[i];
    }

    public static boolean O_0004(O_0098 o_0098, Object obj) {
        if (obj == o_0098) {
            return true;
        }
        if (obj instanceof O_0098) {
            O_0098 o_00982 = (O_0098) obj;
            if (o_0098.size() == o_00982.size() && o_0098.entrySet().size() == o_00982.entrySet().size()) {
                for (O_0097 o_0097 : (Iterable<O_0097>) o_00982.entrySet()) {
                    if (o_0098.count(o_0097.getElement()) != o_0097.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean O_0011(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static O_0189 O_0015(Set set, com.google.common.base.O_0021 o_0021) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof O_0189)) {
                set.getClass();
                return new O_0189(set, o_0021);
            }
            O_0189 o_0189 = (O_0189) set;
            com.google.common.base.O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = o_0189.f3689O_0002;
            o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.getClass();
            return new O_0189(o_0189.f3688O_0001, new com.google.common.base.O_0020(Arrays.asList(o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1, o_0021), null));
        }
        SortedSet set2 = (SortedSet) set;
        if (!(set2 instanceof O_0189)) {
            set2.getClass();
            return new O_0246(set2, o_0021);
        }
        O_0189 o_01892 = (O_0189) set2;
        com.google.common.base.O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2 = o_01892.f3689O_0002;
        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2.getClass();
        return new O_0246((SortedSet) o_01892.f3688O_0001, new com.google.common.base.O_0020(Arrays.asList(o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2, o_0021), null));
    }

    public static p_0050.O_0001 O_0016(Class cls, String str) {
        try {
            return new p_0050.O_0001(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    public static Object O_0017(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return p_0008.O_0001.O_0003(list, 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object O_0022(Iterable iterable) {
        Object next = null;
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return null;
            }
            if (iterable instanceof List) {
                return p_0008.O_0001.O_0003((List) iterable, 1);
            }
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            do {
                next = it.next();
            } while (it.hasNext());
        }
        return next;
    }

    public static Object O_0018(Iterator it, String str) {
        return it.hasNext() ? it.next() : str;
    }

    public static Object O_0021(List list) {
        Iterator it = list.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean O_0019(Comparator comparator, Iterable iterable) {
        Comparator<Object> comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = O_0059.natural();
            }
        } else {
            if (!(iterable instanceof O_0272)) {
                return false;
            }
            comparator2 = ((O_0072) ((O_0272) iterable)).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static int O_0020(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static O_0201 O_0025(O_0058 o_0058, O_0058 o000OOOOo000ooO0ooOoo0O0oOo0OOOo0OOOooO1) {
        org.eclipse.jetty.util.O_0007.O_0010(o_0058, "set1");
        org.eclipse.jetty.util.O_0007.O_0010(o000OOOOo000ooO0ooOoo0O0oOo0OOOo0OOOooO1, "set2");
        return new O_0201(o_0058, o000OOOOo000ooO0ooOoo0O0oOo0OOOo0OOOooO1);
    }

    public static Object O_0031(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static int O_0040(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static ArrayList O_0026(Object... objArr) {
        int length = objArr.length;
        O_0009(length, "arraySize");
        ArrayList arrayList = new ArrayList(com.bumptech.glide.O_0003.O_0016(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static int O_0028(int i) {
        return (i + 1) * (i < 32 ? 4 : 2);
    }

    public static O_0153 O_0029(Iterator it) {
        return it instanceof O_0153 ? (O_0153) it : new O_0153(it);
    }

    public static Object O_0030(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static int O_0038(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iO_0035 = O_0035(obj);
        int i2 = iO_0035 & i;
        int iO_0053 = O_0053(i2, obj3);
        if (iO_0053 == 0) {
            return -1;
        }
        int i3 = ~i;
        int i4 = iO_0035 & i3;
        int i5 = -1;
        while (true) {
            int i6 = iO_0053 - 1;
            int i7 = iArr[i6];
            if ((i7 & i3) == i4 && com.bumptech.glide.O_0006.O_0010(obj, objArr[i6]) && (objArr2 == null || com.bumptech.glide.O_0006.O_0010(obj2, objArr2[i6]))) {
                int i8 = i7 & i;
                if (i5 == -1) {
                    O_0050(obj3, i2, i8);
                } else {
                    iArr[i5] = O_0040(iArr[i5], i8, i);
                }
                return i6;
            }
            int i9 = i7 & i;
            if (i9 == 0) {
                return -1;
            }
            i5 = i6;
            iO_0053 = i9;
        }
    }

    public static boolean O_0041(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof O_0098) {
            collection = ((O_0098) collection).elementSet();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }

    public static int O_0055(O_0078 o_0078) {
        long j = 0;
        while (o_0078.hasNext()) {
            o_0078.next();
            j++;
        }
        return com.bumptech.glide.O_0003.O_0016(j);
    }

    public static void O_0043(List list, com.google.common.base.O_0021 o_0021, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (o_0021.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static int O_0032(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int O_0035(Object obj) {
        return O_0032(obj == null ? 0 : obj.hashCode());
    }

    public static int O_0053(int i, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & ISelectionInterface.HELD_NOTHING : ((int[]) obj)[i];
    }

    public static void O_0050(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static int O_0061(int i) {
        int iMax = Math.max(i + 1, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit)))) {
            int i2 = iHighestOneBit << 1;
            iHighestOneBit = i2 > 0 ? i2 : 1073741824;
        }
        return Math.max(4, iHighestOneBit);
    }

    public static String O_0083(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static String O_0045(Map map) {
        int size = map.size();
        O_0009(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, IjkMediaMeta.AV_CH_STEREO_RIGHT));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : (Iterable<Map.Entry>) map.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static AbstractList O_0086(List list, com.google.common.base.O_0004 o_0004) {
        return list instanceof RandomAccess ? new O_0273(list, o_0004) : new O_0274(list, o_0004);
    }

    public static NavigableSet O_0057(NavigableSet navigableSet) {
        return ((navigableSet instanceof O_0062) || (navigableSet instanceof O_0212)) ? navigableSet : new O_0212(navigableSet);
    }

    public static void O_0070(O_0029 o_0029, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(o_0029.asMap().size());
        for (Map.Entry entry : o_0029.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
