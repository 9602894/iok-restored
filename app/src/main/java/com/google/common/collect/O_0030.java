package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0030 extends O_0245 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3437O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0038 f3438O_0002;

    public /* synthetic */ O_0030(O_0038 o_0038, int i) {
        this.f3437O_0001 = i;
        this.f3438O_0002 = o_0038;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3437O_0001) {
            case 0:
                this.f3438O_0002.clear();
                break;
            default:
                this.f3438O_0002.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.contains(obj);
            default:
                if (!(obj instanceof O_0097)) {
                    return false;
                }
                O_0097 o_0097 = (O_0097) obj;
                if (o_0097.getCount() <= 0) {
                    return false;
                }
                return this.f3438O_0002.count(o_0097.getElement()) == o_0097.getCount();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.elementIterator();
            default:
                return this.f3438O_0002.entryIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.remove(obj, Integer.MAX_VALUE) > 0;
            default:
                if (!(obj instanceof O_0097)) {
                    return false;
                }
                O_0097 o_0097 = (O_0097) obj;
                Object element = o_0097.getElement();
                int count = o_0097.getCount();
                if (count != 0) {
                    return this.f3438O_0002.setCount(element, count, 0);
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3437O_0001) {
            case 0:
                return this.f3438O_0002.entrySet().size();
            default:
                return this.f3438O_0002.distinctElements();
        }
    }
}
