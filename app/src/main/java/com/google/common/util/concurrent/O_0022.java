package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 extends p_0047.O_0001 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f3763O_0005;

    public O_0022(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f3763O_0005 = atomicIntegerFieldUpdater;
    }

    @Override // p_0047.O_0001
    public final int O_0005(O_0031 o_0031) {
        return this.f3763O_0005.decrementAndGet(o_0031);
    }
}
