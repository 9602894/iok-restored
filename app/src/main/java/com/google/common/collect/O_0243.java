package com.google.common.collect;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0243 extends O_0058 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient O_0049 f3669O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final transient Object[] f3670O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final transient int f3671O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final transient int f3672O_0009;

    public O_0243(O_0049 o_0049, Object[] objArr, int i, int i2) {
        this.f3669O_0003 = o_0049;
        this.f3670O_0006 = objArr;
        this.f3671O_0005 = i;
        this.f3672O_0009 = i2;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f3669O_0003.get(key));
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        return asList().copyIntoArray(objArr, i);
    }

    @Override // com.google.common.collect.O_0058
    public O_0027 createAsList() {
        return new O_0337(this);
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f3672O_0009;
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
