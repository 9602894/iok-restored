package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends O_0011 implements NavigableSet {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3407O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0014(O_0019 o_0019, NavigableMap navigableMap) {
        super(o_0019, navigableMap);
        this.f3407O_0006 = o_0019;
    }

    @Override // com.google.common.collect.O_0011
    /* JADX INFO: renamed from: O_0003, reason: merged with bridge method [inline-methods] */
    public final NavigableMap O_0002() {
        return (NavigableMap) ((SortedMap) this.f3633O_0001);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return O_0002().ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((O_0007) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new O_0014(this.f3407O_0006, O_0002().descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return O_0002().floorKey(obj);
    }

    @Override // com.google.common.collect.O_0011, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return O_0002().higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return O_0002().lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return O_0039.O_0030(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return O_0039.O_0030(descendingIterator());
    }

    @Override // com.google.common.collect.O_0011, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.google.common.collect.O_0011, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new O_0014(this.f3407O_0006, O_0002().headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new O_0014(this.f3407O_0006, O_0002().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new O_0014(this.f3407O_0006, O_0002().tailMap(obj, z));
    }
}
