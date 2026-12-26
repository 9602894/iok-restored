package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0286 extends O_0150 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0150 f3623O_0003;

    public O_0286(ReferenceQueue referenceQueue, Object obj, int i, O_0150 o_0150) {
        super(referenceQueue, obj, i);
        this.f3623O_0003 = o_0150;
    }

    @Override // com.google.common.collect.O_0235, com.google.common.collect.O_0052
    public final O_0052 O_0001() {
        return this.f3623O_0003;
    }
}
