package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0338 extends O_0058 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient O_0049 f3673O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final transient O_0027 f3674O_0006;

    public O_0338(O_0049 o_0049, O_0027 o_0027) {
        this.f3673O_0003 = o_0049;
        this.f3674O_0006 = o_0027;
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public O_0027 asList() {
        return this.f3674O_0006;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.f3673O_0003.get(obj) != null;
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        return asList().copyIntoArray(objArr, i);
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f3673O_0003.size();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return asList().iterator();
    }
}
