package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0300 extends O_0038 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0019 f3636O_0003;

    public O_0300(O_0019 o_0019) {
        this.f3636O_0003 = o_0019;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f3636O_0003.clear();
    }

    @Override // com.google.common.collect.O_0038, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3636O_0003.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0098
    public final int count(Object obj) {
        Object obj2;
        Map mapAsMap = this.f3636O_0003.asMap();
        mapAsMap.getClass();
        try {
            obj2 = mapAsMap.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.O_0038
    public final int distinctElements() {
        return this.f3636O_0003.asMap().size();
    }

    @Override // com.google.common.collect.O_0038
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.O_0038, com.google.common.collect.O_0098
    public final Set elementSet() {
        return this.f3636O_0003.keySet();
    }

    @Override // com.google.common.collect.O_0038
    public final Iterator entryIterator() {
        return new O_0255(this.f3636O_0003.asMap().entrySet().iterator(), 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new O_0247(this.f3636O_0003.entries().iterator());
    }

    @Override // com.google.common.collect.O_0098
    public final int remove(Object obj, int i) {
        Object obj2;
        O_0039.O_0009(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        Map mapAsMap = this.f3636O_0003.asMap();
        mapAsMap.getClass();
        try {
            obj2 = mapAsMap.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i >= size) {
            collection.clear();
        } else {
            Iterator it = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it.next();
                it.remove();
            }
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f3636O_0003.size();
    }
}
