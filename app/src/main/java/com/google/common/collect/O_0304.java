package com.google.common.collect;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0304 extends O_0190 {
    private final O_0049 map;

    public O_0304(O_0049 o_0049) {
        this.map = o_0049;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.O_0190
    public Object get(int i) {
        return ((Map.Entry) this.map.entrySet().asList().get(i)).getKey();
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.O_0190, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0307(this.map);
    }

    @Override // com.google.common.collect.O_0190, com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.map.keyIterator();
    }
}
