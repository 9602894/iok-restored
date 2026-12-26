package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0287 extends O_0142 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0142 f3625O_0003;

    public O_0287(ReferenceQueue referenceQueue, Object obj, int i, O_0142 o_0142) {
        super(referenceQueue, obj, i);
        this.f3625O_0003 = o_0142;
    }

    @Override // com.google.common.collect.O_0235, com.google.common.collect.O_0052
    public final O_0052 O_0001() {
        return this.f3625O_0003;
    }
}
