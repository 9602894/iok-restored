package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0292 extends O_0027 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient Object[] f3675O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final transient int f3676O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final transient int f3677O_0005;

    public O_0292(Object[] objArr, int i, int i2) {
        this.f3675O_0003 = objArr;
        this.f3676O_0006 = i;
        this.f3677O_0005 = i2;
    }

    @Override // java.util.List
    public Object get(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.f3677O_0005);
        Object obj = this.f3675O_0003[(i * 2) + this.f3676O_0006];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f3677O_0005;
    }

    @Override // com.google.common.collect.O_0027, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }
}
