package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 extends O_0004 implements NavigableMap {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3406O_0008;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0012(O_0019 o_0019, NavigableMap navigableMap) {
        super(o_0019, navigableMap);
        this.f3406O_0008 = o_0019;
    }

    @Override // com.google.common.collect.O_0004
    public final SortedSet O_0002() {
        return new O_0014(this.f3406O_0008, O_0006());
    }

    @Override // com.google.common.collect.O_0004
    /* JADX INFO: renamed from: O_0003 */
    public final SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    public final O_0024 O_0005(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        O_0019 o_0019 = this.f3406O_0008;
        Collection<Object> collectionCreateCollection = o_0019.createCollection();
        collectionCreateCollection.addAll((Collection) entry.getValue());
        it.remove();
        return new O_0024(entry.getKey(), o_0019.unmodifiableCollectionSubclass(collectionCreateCollection));
    }

    @Override // com.google.common.collect.O_0004
    /* JADX INFO: renamed from: O_0009, reason: merged with bridge method [inline-methods] */
    public final NavigableMap O_0006() {
        return (NavigableMap) ((SortedMap) this.f3403O_0003);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry entryCeilingEntry = O_0006().ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return O_0001(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return O_0006().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new O_0012(this.f3406O_0008, O_0006().descendingMap());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry entryFirstEntry = O_0006().firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return O_0001(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry entryFloorEntry = O_0006().floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return O_0001(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return O_0006().floorKey(obj);
    }

    @Override // com.google.common.collect.O_0004, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry entryHigherEntry = O_0006().higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return O_0001(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return O_0006().higherKey(obj);
    }

    @Override // com.google.common.collect.O_0004, com.google.common.collect.O_0010, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry entryLastEntry = O_0006().lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return O_0001(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry entryLowerEntry = O_0006().lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return O_0001(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return O_0006().lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return O_0005(((O_0009) entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return O_0005(((O_0009) ((O_0010) descendingMap()).entrySet()).iterator());
    }

    @Override // com.google.common.collect.O_0004, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // com.google.common.collect.O_0004, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return new O_0012(this.f3406O_0008, O_0006().headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new O_0012(this.f3406O_0008, O_0006().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return new O_0012(this.f3406O_0008, O_0006().tailMap(obj, z));
    }
}
