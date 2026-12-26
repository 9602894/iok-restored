package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0248 extends O_0027 {
    static final O_0027 EMPTY = new O_0248(new Object[0], 0);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient int f3668O_0003;
    final transient Object[] array;

    public O_0248(Object[] objArr, int i) {
        this.array = objArr;
        this.f3668O_0003 = i;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        Object[] objArr2 = this.array;
        int i2 = this.f3668O_0003;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public Object get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.f3668O_0003);
        Object obj = this.array[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.O_0062
    public Object[] internalArray() {
        return this.array;
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayEnd() {
        return this.f3668O_0003;
    }

    @Override // com.google.common.collect.O_0062
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3668O_0003;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }
}
