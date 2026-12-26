package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0029 implements O_0088 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Collection f3432O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient Set f3433O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient O_0098 f3434O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient Collection f3435O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public transient Map f3436O_0005;

    @Override // com.google.common.collect.O_0088
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.f3436O_0005;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.f3436O_0005 = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.O_0088
    public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(@CheckForNull Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Set createKeySet();

    public abstract O_0098 createKeys();

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0088) {
            return asMap().equals(((O_0088) obj).asMap());
        }
        return false;
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.O_0088
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.O_0088
    public Set<Object> keySet() {
        Set<Object> set = this.f3433O_0002;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.f3433O_0002 = setCreateKeySet;
        return setCreateKeySet;
    }

    public O_0098 keys() {
        O_0098 o_0098 = this.f3434O_0003;
        if (o_0098 != null) {
            return o_0098;
        }
        O_0098 o_0098CreateKeys = createKeys();
        this.f3434O_0003 = o_0098CreateKeys;
        return o_0098CreateKeys;
    }

    @Override // com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    public boolean putAll(O_0088 o_0088) {
        boolean zPut = false;
        for (Map.Entry entry : (Iterable<Map.Entry>) o_0088.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    @Override // com.google.common.collect.O_0088
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    @CanIgnoreReturnValue
    public boolean putAll(Object obj, Iterable<Object> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && O_0039.O_0001(get(obj), it);
    }
}
