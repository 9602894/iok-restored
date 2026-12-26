package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0179 extends O_0001 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0179 f3574O_0006 = new O_0179(new Object[0]);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object[] f3575O_0003;

    public O_0179(Object[] objArr) {
        super(objArr.length, 0);
        this.f3575O_0003 = objArr;
    }

    @Override // com.google.common.collect.O_0001
    public final Object O_0001(int i) {
        return this.f3575O_0003[i];
    }
}
