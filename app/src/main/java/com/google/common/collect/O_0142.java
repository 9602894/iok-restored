package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public class O_0142 extends O_0235 implements O_0195 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile O_0122 f3626O_0002;

    public O_0142(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.f3626O_0002 = O_0109.unsetWeakValueReference();
    }

    @Override // com.google.common.collect.O_0195
    public final O_0122 O_0002() {
        return this.f3626O_0002;
    }

    @Override // com.google.common.collect.O_0052
    public final Object getValue() {
        return this.f3626O_0002.get();
    }
}
