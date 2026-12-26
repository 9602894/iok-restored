package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 extends O_0021 implements NavigableSet {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0192 f3418O_0008;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0022(O_0192 o_0192, Object obj, NavigableSet navigableSet, O_0015 o_0015) {
        super(o_0192, obj, navigableSet, o_0015);
        this.f3418O_0008 = o_0192;
    }

    @Override // com.google.common.collect.O_0021
    /* JADX INFO: renamed from: O_0005, reason: merged with bridge method [inline-methods] */
    public final NavigableSet O_0006() {
        return (NavigableSet) ((SortedSet) this.f3412O_0002);
    }

    public final O_0022 O_0009(NavigableSet navigableSet) {
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 == null) {
            o_0015 = this;
        }
        return new O_0022(this.f3418O_0008, this.f3411O_0001, navigableSet, o_0015);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return O_0006().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return new O_0008(this, O_0006().descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return O_0009(O_0006().descendingSet());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return O_0006().floor(obj);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return O_0009(O_0006().headSet(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return O_0006().higher(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return O_0006().lower(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return O_0039.O_0030(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return O_0039.O_0030(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return O_0009(O_0006().subSet(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return O_0009(O_0006().tailSet(obj, z));
    }
}
