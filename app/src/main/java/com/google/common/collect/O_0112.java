package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0112 extends O_0083 implements Serializable {
    private static final long serialVersionUID = 0;
    final transient O_0049 map;
    final transient int size;

    public O_0112(O_0049 o_0049, int i) {
        this.map = o_0049;
        this.size = i;
    }

    public static <K, V> O_0173 builder() {
        return new O_0173();
    }

    public static <K, V> O_0173 builderWithExpectedKeys(int i) {
        O_0039.O_0009(i, "expectedKeys");
        return new O_0173(i);
    }

    public static <K, V> O_0112 copyOf(O_0088 o_0088) {
        if (o_0088 instanceof O_0112) {
            O_0112 o_0112 = (O_0112) o_0088;
            if (!o_0112.isPartialView()) {
                return o_0112;
            }
        }
        return O_0034.copyOf(o_0088);
    }

    public static <K, V> O_0112 of() {
        return O_0034.of();
    }

    @Override // com.google.common.collect.O_0088
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }


    @Override // com.google.common.collect.O_0088
    public boolean containsKey(@CheckForNull Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0029
    public boolean containsValue(@CheckForNull Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.O_0029
    public Map<Object, Collection<Object>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.O_0029
    public Set<Object> createKeySet() {
        throw new AssertionError("unreachable");
    }


    @Override // com.google.common.collect.O_0088
    public abstract O_0062 get(Object obj);


    public abstract O_0112 inverse();


    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0029
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean putAll(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0029, com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class */

    @Override // com.google.common.collect.O_0088
    public int size() {
        return this.size;
    }


    public static <K, V> O_0112 of(K k, V v) {
        return O_0034.of((Object) k, (Object) v);
    }

    @Override // com.google.common.collect.O_0029, com.google.common.collect.O_0088
    public O_0049 asMap() {
        return this.map;
    }

    /* JADX INFO: renamed from: createEntries, reason: merged with bridge method [inline-methods] */
    public O_0062 m734createEntries() {
        return new O_0312(this);
    }

    @Override // com.google.common.collect.O_0029
    public O_0125 createKeys() {
        return new O_0313(this);
    }

    /* JADX INFO: renamed from: createValues, reason: merged with bridge method [inline-methods] */
    public O_0062 m735createValues() {
        return new O_0315(this);
    }

    @Override // com.google.common.collect.O_0088
    public O_0062 entries() {
        Collection collectionM734createEntries = this.f3432O_0001;
        if (collectionM734createEntries == null) {
            collectionM734createEntries = m734createEntries();
            this.f3432O_0001 = collectionM734createEntries;
        }
        return (O_0062) collectionM734createEntries;
    }

    /* JADX INFO: renamed from: entryIterator, reason: merged with bridge method [inline-methods] */
    public O_0078 m736entryIterator() {
        return new O_0310(this);
    }

    @Override // com.google.common.collect.O_0029, com.google.common.collect.O_0088
    public O_0058 keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.O_0029
    public O_0125 keys() {
        return (O_0125) super.keys();
    }

    @Override // com.google.common.collect.O_0029, com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean putAll(O_0088 o_0088) {
        throw new UnsupportedOperationException();
    }

    @Override // 
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public O_0062 mo737removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public O_0062 replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: valueIterator, reason: merged with bridge method [inline-methods] */
    public O_0078 m739valueIterator() {
        return new O_0311(this);
    }

    @Override // com.google.common.collect.O_0088
    public O_0062 values() {
        Collection collectionM735createValues = this.f3435O_0006;
        if (collectionM735createValues == null) {
            collectionM735createValues = m735createValues();
            this.f3435O_0006 = collectionM735createValues;
        }
        return (O_0062) collectionM735createValues;
    }

    public static <K, V> O_0112 of(K k, V v, K k2, V v2) {
        return O_0034.of((Object) k, (Object) v, (Object) k2, (Object) v2);
    }

    public static <K, V> O_0112 of(K k, V v, K k2, V v2, K k3, V v3) {
        return O_0034.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3);
    }

    public static <K, V> O_0112 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return O_0034.copyOf((Iterable) iterable);
    }

    public static <K, V> O_0112 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return O_0034.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4);
    }

    public static <K, V> O_0112 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return O_0034.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5);
    }
}
