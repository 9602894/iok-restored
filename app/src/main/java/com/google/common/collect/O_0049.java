package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0049 implements Map, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0058 f3525O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0058 f3526O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient O_0062 f3527O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient O_0121 f3528O_0006;

    public static <K, V> O_0093 builder() {
        return new O_0093(4);
    }

    public static <K, V> O_0093 builderWithExpectedSize(int i) {
        O_0039.O_0009(i, "expectedSize");
        return new O_0093(i);
    }

    public static void checkNoConflict(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> O_0049 copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof O_0049) && !(map instanceof SortedMap)) {
            O_0049 o_0049 = (O_0049) map;
            if (!o_0049.isPartialView()) {
                return o_0049;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k, V v) {
        O_0039.O_0005(k, v);
        return new AbstractMap.SimpleImmutableEntry(k, v);
    }

    public static <K, V> O_0049 of() {
        return O_0166.EMPTY;
    }

    @SafeVarargs
    public static <K, V> O_0049 ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, O_0049> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i = 6;
        Collector collector = O_0063.f3458O_0001;
        function.getClass();
        function2.getClass();
        return Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(i), new O_0071(function, function2, 0), new O_0084(4), new O_0075(i), new Collector.Characteristics[0]);
    }

    public O_0121 asMultimap() {
        if (isEmpty()) {
            return O_0121.of();
        }
        O_0121 o_0121 = this.f3528O_0006;
        if (o_0121 != null) {
            return o_0121;
        }
        O_0121 o_01212 = new O_0121(new O_0168(this, null), size(), null);
        this.f3528O_0006 = o_01212;
        return o_01212;
    }

    @Override // java.util.Map
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    public abstract O_0058 createEntrySet();

    public abstract O_0058 createKeySet();

    public abstract O_0062 createValues();

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return O_0039.O_0020(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public O_0078 keyIterator() {
        return new O_0120(entrySet().iterator());
    }

    @Override // java.util.Map
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putAll(Map<Object, Object> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return O_0039.O_0045(this);
    }

    public Object writeReplace() {
        return new O_0257(this);
    }

    public static <K, V> O_0049 of(K k, V v) {
        O_0039.O_0005(k, v);
        return O_0166.create(1, new Object[]{k, v});
    }

    @Override // java.util.Map
    public O_0058 entrySet() {
        O_0058 o_0058 = this.f3525O_0001;
        if (o_0058 != null) {
            return o_0058;
        }
        O_0058 o_0058CreateEntrySet = createEntrySet();
        this.f3525O_0001 = o_0058CreateEntrySet;
        return o_0058CreateEntrySet;
    }

    @Override // java.util.Map
    public O_0058 keySet() {
        O_0058 o_0058 = this.f3526O_0002;
        if (o_0058 != null) {
            return o_0058;
        }
        O_0058 o_0058CreateKeySet = createKeySet();
        this.f3526O_0002 = o_0058CreateKeySet;
        return o_0058CreateKeySet;
    }

    @Override // java.util.Map
    public O_0062 values() {
        O_0062 o_0062 = this.f3527O_0003;
        if (o_0062 != null) {
            return o_0062;
        }
        O_0062 o_0062CreateValues = createValues();
        this.f3527O_0003 = o_0062CreateValues;
        return o_0062CreateValues;
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        return O_0166.create(2, new Object[]{k, v, k2, v2});
    }

    public static <K, V> O_0049 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        boolean z = iterable instanceof Collection;
        O_0093 o_0093 = new O_0093(z ? ((Collection) iterable).size() : 4);
        if (z) {
            o_0093.O_0002(((Collection) iterable).size());
        }
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            o_0093.O_0006(it.next());
        }
        return o_0093.O_0001();
    }

    public static <T, K, V> Collector<T, ?, O_0049> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Collector collector = O_0063.f3458O_0001;
        function.getClass();
        function2.getClass();
        binaryOperator.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new androidx.emoji2.text.flatbuffer.O_0002(9)), new O_0075(10));
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        return O_0166.create(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        return O_0166.create(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        return O_0166.create(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        O_0039.O_0005(k6, v6);
        return O_0166.create(6, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        O_0039.O_0005(k6, v6);
        O_0039.O_0005(k7, v7);
        return O_0166.create(7, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        O_0039.O_0005(k6, v6);
        O_0039.O_0005(k7, v7);
        O_0039.O_0005(k8, v8);
        return O_0166.create(8, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        O_0039.O_0005(k6, v6);
        O_0039.O_0005(k7, v7);
        O_0039.O_0005(k8, v8);
        O_0039.O_0005(k9, v9);
        return O_0166.create(9, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9});
    }

    public static <K, V> O_0049 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        O_0039.O_0005(k, v);
        O_0039.O_0005(k2, v2);
        O_0039.O_0005(k3, v3);
        O_0039.O_0005(k4, v4);
        O_0039.O_0005(k5, v5);
        O_0039.O_0005(k6, v6);
        O_0039.O_0005(k7, v7);
        O_0039.O_0005(k8, v8);
        O_0039.O_0005(k9, v9);
        O_0039.O_0005(k10, v10);
        return O_0166.create(10, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10});
    }
}
