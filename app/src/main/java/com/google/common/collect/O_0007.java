package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class O_0007 extends O_0232 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0019 f3405O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0007(O_0019 o_0019, Map map) {
        super(map);
        this.f3405O_0002 = o_0019;
    }

    @Override // com.google.common.collect.O_0232, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        O_0039.O_0007(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f3633O_0001.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f3633O_0001.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f3633O_0001.keySet().hashCode();
    }

    @Override // com.google.common.collect.O_0232, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new O_0008(this, this.f3633O_0001.entrySet().iterator());
    }

    @Override // com.google.common.collect.O_0232, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        Collection collection = (Collection) this.f3633O_0001.remove(obj);
        if (collection != null) {
            size = collection.size();
            collection.clear();
            O_0019.access$220(this.f3405O_0002, size);
        } else {
            size = 0;
        }
        return size > 0;
    }
}
