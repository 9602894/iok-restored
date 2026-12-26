package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0315 extends O_0062 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final transient O_0112 f3537O_0002;

    public O_0315(O_0112 o_0112) {
        this.f3537O_0002 = o_0112;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.f3537O_0002.containsValue(obj);
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        O_0078 it = this.f3537O_0002.map.values().iterator();
        while (it.hasNext()) {
            i = ((O_0062) it.next()).copyIntoArray(objArr, i);
        }
        return i;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f3537O_0002.size();
    }

    @Override // com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.f3537O_0002.m739valueIterator();
    }
}
