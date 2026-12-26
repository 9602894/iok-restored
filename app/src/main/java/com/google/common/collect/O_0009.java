package com.google.common.collect;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0245 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3395O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Map f3396O_0002;

    public /* synthetic */ O_0009(Map map, int i) {
        this.f3395O_0001 = i;
        this.f3396O_0002 = map;
    }

    public final boolean O_0001(Object obj) {
        Object obj2;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Map mapO_0002 = O_0002();
        mapO_0002.getClass();
        try {
            obj2 = mapO_0002.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        if (com.bumptech.glide.O_0006.O_0010(obj2, entry.getValue())) {
            return obj2 != null || O_0002().containsKey(key);
        }
        return false;
    }

    public final Map O_0002() {
        switch (this.f3395O_0001) {
            case 0:
                return (O_0010) this.f3396O_0002;
            case 1:
                return (O_0041) this.f3396O_0002;
            default:
                return (O_0209) this.f3396O_0002;
        }
    }

    public final boolean O_0003(Object obj) {
        if (contains(obj) && (obj instanceof Map.Entry)) {
            return O_0002().keySet().remove(((Map.Entry) obj).getKey());
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        O_0002().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f3395O_0001) {
            case 0:
                Set setEntrySet = ((O_0010) this.f3396O_0002).f3403O_0003.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return O_0001(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return O_0002().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3395O_0001) {
            case 0:
                return new O_0008((O_0010) this.f3396O_0002);
            case 1:
                return ((O_0041) this.f3396O_0002).f3444O_0006.O_0002();
            default:
                return ((O_0209) this.f3396O_0002).O_0001();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f3395O_0001) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                O_0019.access$300(((O_0010) this.f3396O_0002).f3404O_0006, entry.getKey());
                return true;
            default:
                return O_0003(obj);
        }
    }

    @Override // com.google.common.collect.O_0245, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        try {
            collection.getClass();
            return O_0039.O_0041(this, collection);
        } catch (UnsupportedOperationException unused) {
            Iterator it = collection.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= remove(it.next());
            }
            return zRemove;
        }
    }

    @Override // com.google.common.collect.O_0245, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        try {
            collection.getClass();
            return super.retainAll(collection);
        } catch (UnsupportedOperationException unused) {
            HashSet hashSet = new HashSet(O_0039.O_0003(collection.size()));
            for (Object obj : collection) {
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            return O_0002().keySet().retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return O_0002().size();
    }
}
