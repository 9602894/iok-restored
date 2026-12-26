package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0235 extends WeakReference implements O_0052 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3597O_0001;

    public O_0235(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.f3597O_0001 = i;
    }

    @Override // com.google.common.collect.O_0052
    public O_0052 O_0001() {
        return null;
    }

    @Override // com.google.common.collect.O_0052
    public final int O_0003() {
        return this.f3597O_0001;
    }

    @Override // com.google.common.collect.O_0052
    public final Object getKey() {
        return get();
    }
}
