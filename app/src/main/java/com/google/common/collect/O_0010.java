package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class O_0010 extends AbstractMap {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0009 f3401O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0037 f3402O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient Map f3403O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3404O_0006;

    public O_0010(O_0019 o_0019, Map map) {
        this.f3404O_0006 = o_0019;
        this.f3403O_0003 = map;
    }

    public final O_0024 O_0001(Map.Entry entry) {
        Object key = entry.getKey();
        return new O_0024(key, this.f3404O_0006.wrapCollection(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        O_0019 o_0019 = this.f3404O_0006;
        if (this.f3403O_0003 == o_0019.f3421O_0009) {
            o_0019.clear();
        } else {
            O_0039.O_0007(new O_0008(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f3403O_0003;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        O_0009 o_0009 = this.f3401O_0001;
        if (o_0009 != null) {
            return o_0009;
        }
        O_0009 o_00092 = new O_0009(this, 0);
        this.f3401O_0001 = o_00092;
        return o_00092;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f3403O_0003.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f3403O_0003;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection<Object> collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.f3404O_0006.wrapCollection(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f3403O_0003.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f3404O_0006.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection<? extends Object> collection = (Collection) this.f3403O_0003.remove(obj);
        if (collection == null) {
            return null;
        }
        O_0019 o_0019 = this.f3404O_0006;
        Collection<Object> collectionCreateCollection = o_0019.createCollection();
        collectionCreateCollection.addAll(collection);
        O_0019.access$220(o_0019, collection.size());
        collection.clear();
        return collectionCreateCollection;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3403O_0003.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f3403O_0003.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        O_0037 o_0037 = this.f3402O_0002;
        if (o_0037 != null) {
            return o_0037;
        }
        O_0037 o_00372 = new O_0037(this);
        this.f3402O_0002 = o_00372;
        return o_00372;
    }
}
