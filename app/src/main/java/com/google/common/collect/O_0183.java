package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0183 extends O_0208 implements Set {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Collection f3704O_0001;

    public O_0183(Collection collection) {
        this.f3704O_0001 = collection;
    }

    @Override // com.google.common.collect.O_0160
    public final Object delegate() {
        return this.f3704O_0001;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return O_0039.O_0011(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return O_0039.O_0020(this);
    }

    @Override // com.google.common.collect.O_0208, com.google.common.collect.O_0160
    public final Collection delegate() {
        return this.f3704O_0001;
    }
}
