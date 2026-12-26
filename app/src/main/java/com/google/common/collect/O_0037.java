package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0037 extends AbstractCollection {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3468O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Map f3469O_0002;

    public /* synthetic */ O_0037(AbstractMap abstractMap, int i) {
        this.f3468O_0001 = i;
        this.f3469O_0002 = abstractMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f3468O_0001) {
            case 0:
                ((O_0044) this.f3469O_0002).clear();
                break;
            case 1:
                ((O_0109) this.f3469O_0002).clear();
                break;
            default:
                this.f3469O_0002.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f3468O_0001) {
            case 1:
                return ((O_0109) this.f3469O_0002).containsValue(obj);
            case 2:
                return this.f3469O_0002.containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f3468O_0001) {
            case 1:
                return ((O_0109) this.f3469O_0002).isEmpty();
            case 2:
                return this.f3469O_0002.isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3468O_0001) {
            case 0:
                return ((O_0044) this.f3469O_0002).valuesIterator();
            case 1:
                return new O_0254((O_0109) this.f3469O_0002, 2);
            default:
                return new O_0255(this.f3469O_0002.entrySet().iterator(), 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f3468O_0001) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Map map = this.f3469O_0002;
                    for (Map.Entry entry : (Iterable<Map.Entry>) map.entrySet()) {
                        if (com.bumptech.glide.O_0006.O_0010(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f3468O_0001) {
            case 2:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = this.f3469O_0002;
                    for (Map.Entry entry : (Iterable<Map.Entry>) map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f3468O_0001) {
            case 2:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = this.f3469O_0002;
                    for (Map.Entry entry : (Iterable<Map.Entry>) map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f3468O_0001) {
            case 0:
                return ((O_0044) this.f3469O_0002).size();
            case 1:
                return ((O_0109) this.f3469O_0002).size();
            default:
                return this.f3469O_0002.size();
        }
    }

    public O_0037(Map map) {
        this.f3468O_0001 = 2;
        this.f3469O_0002 = map;
    }
}
