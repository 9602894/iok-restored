package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0211 extends O_0232 implements NavigableSet, SortedSet {
    public O_0211(O_0041 arg0) { super(arg0); }

    public O_0211(O_0055 arg0) { super(arg0); }

    @Override // com.google.common.collect.O_0232
    public final Map O_0001() {
        return (NavigableMap) this.f3633O_0001;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) this.f3633O_0001).ceilingKey(obj);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((NavigableMap) this.f3633O_0001).comparator();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return ((NavigableMap) this.f3633O_0001).descendingKeySet();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return ((NavigableMap) this.f3633O_0001).firstKey();
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) this.f3633O_0001).floorKey(obj);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return ((NavigableMap) this.f3633O_0001).headMap(obj, z).navigableKeySet();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) this.f3633O_0001).higherKey(obj);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return ((NavigableMap) this.f3633O_0001).lastKey();
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) this.f3633O_0001).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return O_0039.O_0031(((NavigableMap) this.f3633O_0001).pollFirstEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return O_0039.O_0031(((NavigableMap) this.f3633O_0001).pollLastEntry());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return ((NavigableMap) this.f3633O_0001).subMap(obj, z, obj2, z2).navigableKeySet();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return ((NavigableMap) this.f3633O_0001).tailMap(obj, z).navigableKeySet();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }
}
