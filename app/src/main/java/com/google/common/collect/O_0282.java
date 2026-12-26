package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0282 extends O_0157 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0157 f3617O_0003;

    public O_0282(Object obj, int i, O_0157 o_0157) {
        super(obj, i);
        this.f3617O_0003 = o_0157;
    }

    @Override // com.google.common.collect.O_0234, com.google.common.collect.O_0052
    public final O_0052 O_0001() {
        return this.f3617O_0003;
    }

    @Override // com.google.common.collect.O_0157, com.google.common.collect.O_0052
    public final Object getValue() {
        return O_0174.VALUE;
    }
}
