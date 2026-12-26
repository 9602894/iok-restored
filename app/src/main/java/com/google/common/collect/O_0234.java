package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0234 implements O_0052 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3595O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f3596O_0002;

    public O_0234(Object obj, int i) {
        this.f3595O_0001 = obj;
        this.f3596O_0002 = i;
    }

    @Override // com.google.common.collect.O_0052
    public O_0052 O_0001() {
        return null;
    }

    @Override // com.google.common.collect.O_0052
    public final int O_0003() {
        return this.f3596O_0002;
    }

    @Override // com.google.common.collect.O_0052
    public final Object getKey() {
        return this.f3595O_0001;
    }
}
