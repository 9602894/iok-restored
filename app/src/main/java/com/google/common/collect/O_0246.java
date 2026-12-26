package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0246 extends O_0189 implements SortedSet {
    public O_0246(SortedSet arg0, O_0021 arg1) {}

    public O_0246(SortedSet arg0, O_0020 arg1) {}

    public O_0246(Set arg0, O_0021 arg1) {}

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f3688O_0001).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f3688O_0001.iterator();
        it.getClass();
        com.google.common.base.O_0021 o_0021 = this.f3689O_0002;
        o_0021.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (o_0021.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new O_0246(((SortedSet) this.f3688O_0001).headSet(obj), this.f3689O_0002);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f3688O_0001;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f3689O_0002.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new O_0246(((SortedSet) this.f3688O_0001).subSet(obj, obj2), this.f3689O_0002);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new O_0246(((SortedSet) this.f3688O_0001).tailSet(obj), this.f3689O_0002);
    }
}
