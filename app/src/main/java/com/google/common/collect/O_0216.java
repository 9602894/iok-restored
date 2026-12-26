package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0216 extends O_0062 {
    private final O_0049 map;

    public O_0216(O_0049 o_0049) {
        this.map = o_0049;
    }

    @Override // com.google.common.collect.O_0062
    public O_0027 asList() {
        return new O_0308(this, this.map.entrySet().asList());
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return obj != null && O_0039.O_0012(iterator(), obj);
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0309(this.map);
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return new O_0200(this);
    }
}
