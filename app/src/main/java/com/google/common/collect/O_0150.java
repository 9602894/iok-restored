package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public class O_0150 extends O_0235 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile Object f3624O_0002;

    public O_0150(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.f3624O_0002 = null;
    }

    @Override // com.google.common.collect.O_0052
    public final Object getValue() {
        return this.f3624O_0002;
    }
}
