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
    @Override // p_0047.O_0001
    public final void O_0026(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o_00082) {
        throw new UnsupportedOperationException();
    }
    // Remaining abstract methods come from a merged unrelated parent class;
    // these atomic helpers never implement them in the original code.
    @Override // p_0047.O_0001
    public final void O_0002(p_0024.O_0001 o_0001) throws Throwable {
        throw new UnsupportedOperationException();
    }

    @Override // p_0047.O_0001
    public final void O_0008() {
        throw new UnsupportedOperationException();
    }

    @Override // p_0047.O_0001
    public final void O_0015() {
        throw new UnsupportedOperationException();
    }

    @Override // p_0047.O_0001
    public final void O_0021() {
        throw new UnsupportedOperationException();
    }

    @Override // p_0047.O_0001
    public final void O_0020(p_0024.O_0008 o_0008, p_0024.O_0008 o_00082) {
        throw new UnsupportedOperationException();
    }

    @Override // p_0047.O_0001
    public final void O_0040(p_0024.O_0008 o_0008, p_0024.O_0008 o_00082, p_0024.O_0008 o_00083) {
        throw new UnsupportedOperationException();
    }
}
