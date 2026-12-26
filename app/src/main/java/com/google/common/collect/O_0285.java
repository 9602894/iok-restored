package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0285 extends O_0158 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0158 f3622O_0002;

    public O_0285(ReferenceQueue referenceQueue, Object obj, int i, O_0158 o_0158) {
        super(referenceQueue, obj, i);
        this.f3622O_0002 = o_0158;
    }

    @Override // com.google.common.collect.O_0235, com.google.common.collect.O_0052
    public final O_0052 O_0001() {
        return this.f3622O_0002;
    }

    @Override // com.google.common.collect.O_0158, com.google.common.collect.O_0052
    public final Object getValue() {
        return O_0174.VALUE;
    }
}
