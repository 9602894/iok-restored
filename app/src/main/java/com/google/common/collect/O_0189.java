package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class O_0189 extends AbstractCollection implements Set {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Set f3688O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final com.google.common.base.O_0021 f3689O_0002;

    public O_0189(Set set, com.google.common.base.O_0021 o_0021) {
        this.f3688O_0001 = set;
        this.f3689O_0002 = o_0021;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        org.eclipse.jetty.util.O_0007.O_0005(this.f3689O_0002.apply(obj));
        return this.f3688O_0001.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            org.eclipse.jetty.util.O_0007.O_0005(this.f3689O_0002.apply(it.next()));
        }
        return this.f3688O_0001.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f3688O_0001;
        boolean z = set instanceof RandomAccess;
        com.google.common.base.O_0021 o_0021 = this.f3689O_0002;
        if (!z || !(set instanceof List)) {
            Iterator it = set.iterator();
            o_0021.getClass();
            while (it.hasNext()) {
                if (o_0021.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) set;
        o_0021.getClass();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            if (!o_0021.apply(obj)) {
                if (i2 > i) {
                    try {
                        list.set(i, obj);
                    } catch (IllegalArgumentException unused) {
                        O_0039.O_0043(list, o_0021, i, i2);
                        return;
                    } catch (UnsupportedOperationException unused2) {
                        O_0039.O_0043(list, o_0021, i, i2);
                        return;
                    }
                }
                i++;
            }
        }
        list.subList(i, list.size()).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        Set set = this.f3688O_0001;
        set.getClass();
        try {
            zContains = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            zContains = false;
        }
        if (zContains) {
            return this.f3689O_0002.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return O_0039.O_0014(this, collection);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return O_0039.O_0011(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return O_0039.O_0020(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f3688O_0001.iterator();
        com.google.common.base.O_0021 o_0021 = this.f3689O_0002;
        org.eclipse.jetty.util.O_0007.O_0010(o_0021, "predicate");
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (o_0021.apply(it.next())) {
                break;
            }
            i++;
        }
        return true ^ (i != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f3688O_0001.iterator();
        it.getClass();
        com.google.common.base.O_0021 o_0021 = this.f3689O_0002;
        o_0021.getClass();
        return new O_0187(it, o_0021);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return contains(obj) && this.f3688O_0001.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f3688O_0001.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f3689O_0002.apply(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f3688O_0001.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f3689O_0002.apply(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f3688O_0001.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f3689O_0002.apply(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        O_0039.O_0001(arrayList, it);
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        O_0039.O_0001(arrayList, it);
        return arrayList.toArray(objArr);
    }
}
