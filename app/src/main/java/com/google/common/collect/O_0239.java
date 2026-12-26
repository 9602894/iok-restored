package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0239 extends O_0058 {
    static final O_0239 EMPTY;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final Object[] f3682O_0009;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient int f3683O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final transient int f3684O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final transient int f3685O_0005;
    final transient Object[] elements;
    final transient Object[] table;

    static {
        Object[] objArr = new Object[0];
        f3682O_0009 = objArr;
        EMPTY = new O_0239(objArr, 0, objArr, 0, 0);
    }

    public O_0239(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.elements = objArr;
        this.f3683O_0003 = i;
        this.table = objArr2;
        this.f3684O_0006 = i2;
        this.f3685O_0005 = i3;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        Object[] objArr = this.table;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iO_0035 = O_0039.O_0035(obj);
        while (true) {
            int i = iO_0035 & this.f3684O_0006;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iO_0035 = i + 1;
        }
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        Object[] objArr2 = this.elements;
        int i2 = this.f3685O_0005;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // com.google.common.collect.O_0058
    public O_0027 createAsList() {
        return O_0027.asImmutableList(this.elements, this.f3685O_0005);
    }

    @Override // com.google.common.collect.O_0058, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f3683O_0003;
    }

    @Override // com.google.common.collect.O_0062
    public Object[] internalArray() {
        return this.elements;
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayEnd() {
        return this.f3685O_0005;
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.O_0058
    public boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f3685O_0005;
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
