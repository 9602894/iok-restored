package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0038 extends AbstractCollection implements O_0098 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Set f3439O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient Set f3440O_0002;

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean addAll(Collection<Object> collection) {
        collection.getClass();
        if (!(collection instanceof O_0098)) {
            if (collection.isEmpty()) {
                return false;
            }
            return O_0039.O_0001(this, collection.iterator());
        }
        O_0098 o_0098 = (O_0098) collection;
        if (o_0098 instanceof O_0031) {
            O_0031 o_0031 = (O_0031) o_0098;
            if (o_0031.isEmpty()) {
                return false;
            }
            o_0031.addTo(this);
        } else {
            if (o_0098.isEmpty()) {
                return false;
            }
            for (O_0097 o_0097 : o_0098.entrySet()) {
                add(o_0097.getElement(), o_0097.getCount());
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new O_0030(this, 0);
    }

    public Set<O_0097> createEntrySet() {
        return new O_0030(this, 1);
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

    @Override // com.google.common.collect.O_0098
    public Set<Object> elementSet() {
        Set<Object> set = this.f3439O_0001;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateElementSet = createElementSet();
        this.f3439O_0001 = setCreateElementSet;
        return setCreateElementSet;
    }

    public abstract Iterator entryIterator();

    @Override // com.google.common.collect.O_0098
    public Set<O_0097> entrySet() {
        Set<O_0097> set = this.f3440O_0002;
        if (set != null) {
            return set;
        }
        Set<O_0097> setCreateEntrySet = createEntrySet();
        this.f3440O_0002 = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection
    public final boolean equals(@CheckForNull Object obj) {
        return O_0039.O_0004(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean remove(@CheckForNull Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof O_0098) {
            collection = ((O_0098) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof O_0098) {
            collection = ((O_0098) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public int setCount(Object obj, int i) {
        O_0039.O_0009(0, "count");
        int iCount = count(obj);
        int i2 = 0 - iCount;
        if (i2 > 0) {
            add(obj, i2);
        } else if (i2 < 0) {
            remove(obj, -i2);
        }
        return iCount;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean setCount(Object obj, int i, int i2) {
        O_0039.O_0009(i, "oldCount");
        O_0039.O_0009(0, "newCount");
        if (count(obj) != i) {
            return false;
        }
        setCount(obj, 0);
        return true;
    }
}
