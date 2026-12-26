package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0241 extends WeakReference implements O_0122 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0052 f3627O_0001;

    public O_0241(ReferenceQueue referenceQueue, Object obj, O_0052 o_0052) {
        super(obj, referenceQueue);
        this.f3627O_0001 = o_0052;
    }

    @Override // com.google.common.collect.O_0122
    public final O_0122 O_0001(ReferenceQueue referenceQueue, O_0195 o_0195) {
        return new O_0241(referenceQueue, get(), o_0195);
    }

    @Override // com.google.common.collect.O_0122
    public final O_0052 O_0002() {
        return this.f3627O_0001;
    }
}
