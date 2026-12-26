package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0041 extends O_0110 implements NavigableMap {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient O_0059 f3441O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0009 f3442O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient O_0211 f3443O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0055 f3444O_0006;

    public O_0041(O_0055 o_0055) {
        this.f3444O_0006 = o_0055;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return this.f3444O_0006.floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return this.f3444O_0006.floorKey(obj);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        O_0059 o_0059 = this.f3441O_0001;
        if (o_0059 != null) {
            return o_0059;
        }
        Comparator comparator = this.f3444O_0006.comparator();
        if (comparator == null) {
            comparator = O_0059.natural();
        }
        O_0059 o_0059Reverse = O_0059.from(comparator).reverse();
        this.f3441O_0001 = o_0059Reverse;
        return o_0059Reverse;
    }

    @Override // com.google.common.collect.O_0160
    public final Object delegate() {
        return this.f3444O_0006;
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        O_0055 o_0055 = this.f3444O_0006;
        o_0055.getClass();
        return new O_0211(o_0055);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return this.f3444O_0006;
    }

    @Override // com.google.common.collect.O_0110, java.util.Map
    public final Set entrySet() {
        O_0009 o_0009 = this.f3442O_0002;
        if (o_0009 != null) {
            return o_0009;
        }
        O_0009 o_00092 = new O_0009(this, 1);
        this.f3442O_0002 = o_00092;
        return o_00092;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        return this.f3444O_0006.lastEntry();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f3444O_0006.lastKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return this.f3444O_0006.ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return this.f3444O_0006.ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return this.f3444O_0006.tailMap(obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return this.f3444O_0006.lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return this.f3444O_0006.lowerKey(obj);
    }

    @Override // com.google.common.collect.O_0110, java.util.Map
    public final Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        return this.f3444O_0006.firstEntry();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f3444O_0006.firstKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return this.f3444O_0006.higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return this.f3444O_0006.higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        O_0211 o_0211 = this.f3443O_0003;
        if (o_0211 != null) {
            return o_0211;
        }
        O_0211 o_02112 = new O_0211(this);
        this.f3443O_0003 = o_02112;
        return o_02112;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return this.f3444O_0006.pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return this.f3444O_0006.pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return this.f3444O_0006.subMap(obj2, z2, obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return this.f3444O_0006.headMap(obj, z).descendingMap();
    }

    @Override // com.google.common.collect.O_0160
    public final String toString() {
        return standardToString();
    }

    @Override // com.google.common.collect.O_0110, java.util.Map, java.util.SortedMap
    public final Collection values() {
        return new O_0037(this);
    }

    @Override // com.google.common.collect.O_0110, com.google.common.collect.O_0160
    public final Map delegate() {
        return this.f3444O_0006;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
