package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0190 extends O_0058 {
    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        return asList().copyIntoArray(objArr, i);
    }

    @Override // com.google.common.collect.O_0058
    public O_0027 createAsList() {
        return new O_0326(this);
    }

    public abstract Object get(int i);

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return asList().iterator();
    }
}
