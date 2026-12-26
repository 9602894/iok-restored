package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0099 extends O_0049 implements NavigableMap {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final O_0059 f3568O_0010 = O_0059.natural();

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final O_0099 f3569O_0007 = new O_0099(O_0072.emptySet(O_0059.natural()), O_0027.of());
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final transient O_0148 f3570O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final transient O_0027 f3571O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final transient O_0099 f3572O_0008;

    public O_0099(O_0148 o_0148, O_0027 o_0027) {
        this(o_0148, o_0027, null);
    }

    public static O_0099 O_0001(Map map, Comparator comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == f3568O_0010) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof O_0099)) {
            O_0099 o_0099 = (O_0099) map;
            if (!o_0099.isPartialView()) {
                return o_0099;
            }
        }
        Collection collectionEntrySet = map.entrySet();
        Map.Entry<?, ?>[] entryArr = O_0049.EMPTY_ENTRY_ARRAY;
        if (!(collectionEntrySet instanceof Collection)) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collectionEntrySet.toArray(entryArr);
        return O_0002(comparator, zEquals, entryArr2, entryArr2.length);
    }

    public static O_0099 O_0002(final Comparator comparator, boolean z, Map.Entry[] entryArr, int i) {
        if (i == null) {
            return emptyMap(comparator);
        }
        if (i == 1) {
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            return O_0005(comparator, entry.getKey(), entry.getValue());
        }
        Object[] objArr = new Object[i];
        Object[] objArr2 = new Object[i];
        if (z) {
            for (int i2 = 0; i2 < i; i2++) {
                Map.Entry entry2 = entryArr[i2];
                Objects.requireNonNull(entry2);
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                O_0039.O_0005(key, value);
                objArr[i2] = key;
                objArr2[i2] = value;
            }
        } else {
            Arrays.sort(entryArr, 0, i, new Comparator() { // from class: com.google.common.collect.O_0357
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Map.Entry entry3 = (Map.Entry) obj;
                    Map.Entry entry4 = (Map.Entry) obj2;
                    Objects.requireNonNull(entry3);
                    Objects.requireNonNull(entry4);
                    return comparator.compare(entry3.getKey(), entry4.getKey());
                }
            });
            Map.Entry entry3 = entryArr[0];
            Objects.requireNonNull(entry3);
            Object key2 = entry3.getKey();
            objArr[0] = key2;
            Object value2 = entry3.getValue();
            objArr2[0] = value2;
            O_0039.O_0005(objArr[0], value2);
            int i3 = 1;
            while (i3 < i) {
                Map.Entry entry4 = entryArr[i3 - 1];
                Objects.requireNonNull(entry4);
                Map.Entry entry5 = entryArr[i3];
                Objects.requireNonNull(entry5);
                Object key3 = entry5.getKey();
                Object value3 = entry5.getValue();
                O_0039.O_0005(key3, value3);
                objArr[i3] = key3;
                objArr2[i3] = value3;
                O_0049.checkNoConflict(comparator.compare(key2, key3) != 0, "key", entry4, entry5);
                i3++;
                key2 = key3;
            }
        }
        return new O_0099(new O_0148(O_0027.asImmutableList(objArr), comparator), O_0027.asImmutableList(objArr2));
    }

    public static O_0099 O_0003(Map.Entry... entryArr) {
        return O_0002(O_0059.natural(), false, entryArr, entryArr.length);
    }

    public static O_0099 O_0005(Comparator comparator, Object obj, Object obj2) {
        O_0027 o_0027Of = O_0027.of(obj);
        comparator.getClass();
        return new O_0099(new O_0148(o_0027Of, comparator), O_0027.of(obj2));
    }

    @DoNotCall("Use naturalOrder")
    @Deprecated
    public static <K, V> O_0130 builder() {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Use naturalOrder (which does not accept an expected size)")
    @Deprecated
    public static <K, V> O_0130 builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> O_0099 copyOf(Map<? extends K, ? extends V> map) {
        return O_0001(map, f3568O_0010);
    }

    public static <K, V> O_0099 copyOfSorted(SortedMap<K, ? extends V> sortedMap) {
        Comparator<? super K> comparator = sortedMap.comparator();
        if (comparator == null) {
            comparator = f3568O_0010;
        }
        if (sortedMap instanceof O_0099) {
            O_0099 o_0099 = (O_0099) sortedMap;
            if (!o_0099.isPartialView()) {
                return o_0099;
            }
        }
        Collection collectionEntrySet = sortedMap.entrySet();
        Map.Entry<?, ?>[] entryArr = O_0049.EMPTY_ENTRY_ARRAY;
        if (!(collectionEntrySet instanceof Collection)) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collectionEntrySet.toArray(entryArr);
        return O_0002(comparator, true, entryArr2, entryArr2.length);
    }

    public static <K, V> O_0099 emptyMap(Comparator<? super K> comparator) {
        return O_0059.natural().equals(comparator) ? of() : new O_0099(O_0072.emptySet(comparator), O_0027.of());
    }

    public static <K extends Comparable<?>, V> O_0130 naturalOrder() {
        return new O_0130(O_0059.natural());
    }

    public static <K, V> O_0099 of() {
        return f3569O_0007;
    }

    @SafeVarargs
    @DoNotCall("ImmutableSortedMap.ofEntries not currently available; use ImmutableSortedMap.copyOf")
    @Deprecated
    public static <K, V> O_0099 ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> O_0130 orderedBy(Comparator<K> comparator) {
        return new O_0130(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K extends Comparable<?>, V> O_0130 reverseOrder() {
        return new O_0130(O_0059.natural().reverse());
    }

    @DoNotCall("Use toImmutableSortedMap")
    @Deprecated
    public static <T, K, V> Collector<T, ?, O_0049> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    public static <T, K, V> Collector<T, ?, O_0099> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = O_0063.f3458O_0001;
        comparator.getClass();
        function.getClass();
        function2.getClass();
        return Collector.of(new O_0033(comparator, 1), new O_0071(function, function2, 3), new O_0084(8), new O_0075(11), Collector.Characteristics.UNORDERED);
    }

    public final O_0099 O_0006(int i, int i2) {
        if (i == null && i2 == size()) {
            return this;
        }
        return i == i2 ? emptyMap(comparator()) : new O_0099(this.f3570O_0005.getSubSet(i, i2), this.f3571O_0009.subList(i, i2));
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object ceilingKey(Object obj) {
        return O_0039.O_0031(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public Comparator<Object> comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.O_0049
    public O_0058 createEntrySet() {
        return isEmpty() ? O_0058.of() : new O_0240(this);
    }

    @Override // com.google.common.collect.O_0049
    public O_0058 createKeySet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.O_0049
    public O_0062 createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(0);
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object floorKey(Object obj) {
        return O_0039.O_0031(floorEntry(obj));
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        int iIndexOf = this.f3570O_0005.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.f3571O_0009.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object higherKey(Object obj) {
        return O_0039.O_0031(higherEntry(obj));
    }

    @Override // com.google.common.collect.O_0049
    public boolean isPartialView() {
        return this.f3570O_0005.isPartialView() || this.f3571O_0009.isPartialView();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map.Entry<Object, Object> lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object lowerKey(Object obj) {
        return O_0039.O_0031(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final Map.Entry<Object, Object> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final Map.Entry<Object, Object> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.f3571O_0009.size();
    }

    @Override // com.google.common.collect.O_0049
    public Object writeReplace() {
        return new O_0324(this);
    }

    public O_0099(O_0148 o_0148, O_0027 o_0027, @CheckForNull O_0099 o_0099) {
        this.f3570O_0005 = o_0148;
        this.f3571O_0009 = o_0027;
        this.f3572O_0008 = o_0099;
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v) {
        return O_0005(O_0059.natural(), k, v);
    }

    @DoNotCall("Use toImmutableSortedMap")
    @Deprecated
    public static <T, K, V> Collector<T, ?, O_0049> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public O_0072 descendingKeySet() {
        return this.f3570O_0005.descendingSet();
    }

    @Override // java.util.NavigableMap
    public O_0099 descendingMap() {
        O_0099 o_0099 = this.f3572O_0008;
        if (o_0099 == null) {
            return isEmpty() ? emptyMap(O_0059.from(comparator()).reverse()) : new O_0099((O_0148) this.f3570O_0005.descendingSet(), this.f3571O_0009.reverse(), this);
        }
        return o_0099;
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    public O_0058 entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public O_0072 navigableKeySet() {
        return this.f3570O_0005;
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    public O_0062 values() {
        return this.f3571O_0009;
    }

    public static <K, V> O_0099 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return copyOf(iterable, f3568O_0010);
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2));
    }

    @Override // java.util.NavigableMap
    public O_0099 headMap(Object obj, boolean z) {
        obj.getClass();
        return O_0006(0, this.f3570O_0005.headIndex(obj, z));
    }

    @Override // com.google.common.collect.O_0049, java.util.Map
    public O_0072 keySet() {
        return this.f3570O_0005;
    }

    @Override // java.util.NavigableMap
    public O_0099 subMap(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        org.eclipse.jetty.util.O_0007.O_0009(comparator().compare(obj, obj2) <= 0, "expected fromKey <= toKey but %s > %s", obj, obj2);
        return headMap(obj2, z2).tailMap(obj, z);
    }

    @Override // java.util.NavigableMap
    public O_0099 tailMap(Object obj, boolean z) {
        obj.getClass();
        return O_0006(this.f3570O_0005.tailIndex(obj, z), size());
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3));
    }

    public static <K, V> O_0099 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable, Comparator<? super K> comparator) {
        Collection collection;
        comparator.getClass();
        Map.Entry<?, ?>[] entryArr = O_0049.EMPTY_ENTRY_ARRAY;
        if (iterable instanceof Collection) {
            collection = (Collection) iterable;
        } else {
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            ArrayList arrayList = new ArrayList();
            O_0039.O_0001(arrayList, it);
            collection = arrayList;
        }
        Map.Entry[] entryArr2 = (Map.Entry[]) collection.toArray(entryArr);
        return O_0002(comparator, false, entryArr2, entryArr2.length);
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public O_0099 headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public O_0099 tailMap(Object obj) {
        return tailMap(obj, true);
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5));
    }

    public static <T, K, V> Collector<T, ?, O_0099> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Collector collector = O_0063.f3458O_0001;
        comparator.getClass();
        function.getClass();
        function2.getClass();
        binaryOperator.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new O_0033(comparator, 2)), new O_0075(12));
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5), O_0049.entryOf(k6, v6));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public O_0099 subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public static <K, V> O_0099 copyOf(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        comparator.getClass();
        return O_0001(map, comparator);
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5), O_0049.entryOf(k6, v6), O_0049.entryOf(k7, v7));
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5), O_0049.entryOf(k6, v6), O_0049.entryOf(k7, v7), O_0049.entryOf(k8, v8));
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5), O_0049.entryOf(k6, v6), O_0049.entryOf(k7, v7), O_0049.entryOf(k8, v8), O_0049.entryOf(k9, v9));
    }

    public static <K extends Comparable<? super K>, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        return O_0003(O_0049.entryOf(k, v), O_0049.entryOf(k2, v2), O_0049.entryOf(k3, v3), O_0049.entryOf(k4, v4), O_0049.entryOf(k5, v5), O_0049.entryOf(k6, v6), O_0049.entryOf(k7, v7), O_0049.entryOf(k8, v8), O_0049.entryOf(k9, v9), O_0049.entryOf(k10, v10));
    }

    @DoNotCall("Pass a key of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        throw new UnsupportedOperationException();
    }

    @DoNotCall("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> O_0099 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        throw new UnsupportedOperationException();
    }
}
