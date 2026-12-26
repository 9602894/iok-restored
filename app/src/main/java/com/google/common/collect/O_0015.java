package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class O_0015 extends AbstractCollection {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3411O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Collection f3412O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0015 f3413O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Collection f3414O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3415O_0005;

    public O_0015(O_0019 o_0019, Object obj, Collection collection, O_0015 o_0015) {
        this.f3415O_0005 = o_0019;
        this.f3411O_0001 = obj;
        this.f3412O_0002 = collection;
        this.f3413O_0003 = o_0015;
        this.f3414O_0006 = o_0015 == null ? null : o_0015.f3412O_0002;
    }

    public final void O_0001() {
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 != null) {
            o_0015.O_0001();
        } else {
            this.f3415O_0005.f3421O_0009.put(this.f3411O_0001, this.f3412O_0002);
        }
    }

    public final void O_0002() {
        Collection collection;
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 != null) {
            o_0015.O_0002();
            if (o_0015.f3412O_0002 != this.f3414O_0006) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f3412O_0002.isEmpty() || (collection = (Collection) this.f3415O_0005.f3421O_0009.get(this.f3411O_0001)) == null) {
                return;
            }
            this.f3412O_0002 = collection;
        }
    }

    public final void O_0003() {
        O_0015 o_0015 = this.f3413O_0003;
        if (o_0015 != null) {
            o_0015.O_0003();
        } else if (this.f3412O_0002.isEmpty()) {
            this.f3415O_0005.f3421O_0009.remove(this.f3411O_0001);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        O_0002();
        boolean zIsEmpty = this.f3412O_0002.isEmpty();
        boolean zAdd = this.f3412O_0002.add(obj);
        if (zAdd) {
            O_0019.access$208(this.f3415O_0005);
            if (zIsEmpty) {
                O_0001();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f3412O_0002.addAll(collection);
        if (zAddAll) {
            O_0019.access$212(this.f3415O_0005, this.f3412O_0002.size() - size);
            if (size == 0) {
                O_0001();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f3412O_0002.clear();
        O_0019.access$220(this.f3415O_0005, size);
        O_0003();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        O_0002();
        return this.f3412O_0002.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        O_0002();
        return this.f3412O_0002.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        O_0002();
        return this.f3412O_0002.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        O_0002();
        return this.f3412O_0002.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        O_0002();
        return new O_0008(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        O_0002();
        boolean zRemove = this.f3412O_0002.remove(obj);
        if (zRemove) {
            O_0019.access$210(this.f3415O_0005);
            O_0003();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f3412O_0002.removeAll(collection);
        if (zRemoveAll) {
            O_0019.access$212(this.f3415O_0005, this.f3412O_0002.size() - size);
            O_0003();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f3412O_0002.retainAll(collection);
        if (zRetainAll) {
            O_0019.access$212(this.f3415O_0005, this.f3412O_0002.size() - size);
            O_0003();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        O_0002();
        return this.f3412O_0002.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        O_0002();
        return this.f3412O_0002.toString();
    }
}
