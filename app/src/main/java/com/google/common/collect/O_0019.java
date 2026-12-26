package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0019 extends O_0029 implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient Map f3421O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public transient int f3422O_0008;

    public O_0019(Map<Object, Collection<Object>> map) {
        org.eclipse.jetty.util.O_0007.O_0005(map.isEmpty());
        this.f3421O_0009 = map;
    }

    public static Iterator access$100(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public static /* synthetic */ int access$208(O_0019 o_0019) {
        int i = o_0019.f3422O_0008;
        o_0019.f3422O_0008 = i + 1;
        return i;
    }

    public static /* synthetic */ int access$210(O_0019 o_0019) {
        int i = o_0019.f3422O_0008;
        o_0019.f3422O_0008 = i - 1;
        return i;
    }

    public static /* synthetic */ int access$212(O_0019 o_0019, int i) {
        int i2 = o_0019.f3422O_0008 + i;
        o_0019.f3422O_0008 = i2;
        return i2;
    }

    public static /* synthetic */ int access$220(O_0019 o_0019, int i) {
        int i2 = o_0019.f3422O_0008 - i;
        o_0019.f3422O_0008 = i2;
        return i2;
    }

    public static void access$300(O_0019 o_0019, Object obj) {
        Object objRemove;
        Map map = o_0019.f3421O_0009;
        map.getClass();
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            o_0019.f3422O_0008 -= size;
        }
    }

    public Map<Object, Collection<Object>> backingMap() {
        return this.f3421O_0009;
    }

    @Override // com.google.common.collect.O_0088
    public void clear() {
        Iterator it = this.f3421O_0009.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f3421O_0009.clear();
        this.f3422O_0008 = 0;
    }

    @Override // com.google.common.collect.O_0088
    public boolean containsKey(@CheckForNull Object obj) {
        return this.f3421O_0009.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0029
    public Map<Object, Collection<Object>> createAsMap() {
        return new O_0010(this, this.f3421O_0009);
    }

    public abstract Collection<Object> createCollection();

    public Collection<Object> createCollection(Object obj) {
        return createCollection();
    }

    public Collection<Map.Entry<Object, Object>> createEntries() {
        return this instanceof O_0269 ? new O_0028(this, 0) : new O_0026(this, 0);
    }

    @Override // com.google.common.collect.O_0029
    public Set<Object> createKeySet() {
        return new O_0007(this, this.f3421O_0009);
    }

    @Override // com.google.common.collect.O_0029
    public O_0098 createKeys() {
        return new O_0300(this);
    }

    public final Map<Object, Collection<Object>> createMaybeNavigableAsMap() {
        Map map = this.f3421O_0009;
        if (map instanceof NavigableMap) {
            return new O_0012(this, (NavigableMap) this.f3421O_0009);
        }
        return map instanceof SortedMap ? new O_0004(this, (SortedMap) this.f3421O_0009) : new O_0010(this, this.f3421O_0009);
    }

    public final Set<Object> createMaybeNavigableKeySet() {
        Map map = this.f3421O_0009;
        if (map instanceof NavigableMap) {
            return new O_0014(this, (NavigableMap) this.f3421O_0009);
        }
        return map instanceof SortedMap ? new O_0011(this, (SortedMap) this.f3421O_0009) : new O_0007(this, this.f3421O_0009);
    }

    public Collection<Object> createUnmodifiableEmptyCollection() {
        return unmodifiableCollectionSubclass(createCollection());
    }

    public Collection<Object> createValues() {
        return new O_0026(this, 1);
    }

    @Override // com.google.common.collect.O_0088
    public Collection<Map.Entry<Object, Object>> entries() {
        Collection<Map.Entry<Object, Object>> collection = this.f3432O_0001;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.f3432O_0001 = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public Iterator<Map.Entry<Object, Object>> entryIterator() {
        return new O_0005(this, 1);
    }

    @Override // com.google.common.collect.O_0088
    public Collection<Object> get(Object obj) {
        Collection<Object> collectionCreateCollection = (Collection) this.f3421O_0009.get(obj);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(obj);
        }
        return wrapCollection(obj, collectionCreateCollection);
    }

    @Override // com.google.common.collect.O_0088
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f3421O_0009.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f3422O_0008++;
            return true;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        if (!collectionCreateCollection.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f3422O_0008++;
        this.f3421O_0009.put(obj, collectionCreateCollection);
        return true;
    }

    public Collection<Object> removeAll(@CheckForNull Object obj) {
        Collection<? extends Object> collection = (Collection) this.f3421O_0009.remove(obj);
        if (collection == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection<Object> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collection);
        this.f3422O_0008 -= collection.size();
        collection.clear();
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(obj);
        }
        Collection<? extends Object> collectionCreateCollection = (Collection) this.f3421O_0009.get(obj);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(obj);
            this.f3421O_0009.put(obj, collectionCreateCollection);
        }
        Collection<Object> collectionCreateCollection2 = createCollection();
        collectionCreateCollection2.addAll(collectionCreateCollection);
        this.f3422O_0008 -= collectionCreateCollection.size();
        collectionCreateCollection.clear();
        while (it.hasNext()) {
            if (collectionCreateCollection.add(it.next())) {
                this.f3422O_0008++;
            }
        }
        return unmodifiableCollectionSubclass(collectionCreateCollection2);
    }

    public final void setMap(Map<Object, Collection<Object>> map) {
        this.f3421O_0009 = map;
        this.f3422O_0008 = 0;
        for (Collection<Object> collection : map.values()) {
            org.eclipse.jetty.util.O_0007.O_0005(!collection.isEmpty());
            this.f3422O_0008 = collection.size() + this.f3422O_0008;
        }
    }

    @Override // com.google.common.collect.O_0088
    public int size() {
        return this.f3422O_0008;
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    public Iterator<Object> valueIterator() {
        return new O_0005(this, 0);
    }

    @Override // com.google.common.collect.O_0088
    public Collection<Object> values() {
        Collection<Object> collection = this.f3435O_0006;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.f3435O_0006 = collectionCreateValues;
        return collectionCreateValues;
    }

    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new O_0015(this, obj, collection, null);
    }

    public final List<Object> wrapList(Object obj, List<Object> list, @CheckForNull O_0015 o_0015) {
        return list instanceof RandomAccess ? new O_0013(this, obj, list, o_0015) : new O_0017(this, obj, list, o_0015);
    }
}
