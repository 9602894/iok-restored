package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends p_0050.O_0003 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3739O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3740O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3741O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3742O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3743O_0009;

    public O_0005(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f3739O_0002 = atomicReferenceFieldUpdater;
        this.f3740O_0003 = atomicReferenceFieldUpdater2;
        this.f3741O_0006 = atomicReferenceFieldUpdater3;
        this.f3742O_0005 = atomicReferenceFieldUpdater4;
        this.f3743O_0009 = atomicReferenceFieldUpdater5;
    }

    @Override // p_0050.O_0003
    public final boolean O_0002(O_0016 o_0016, O_0006 o_0006, O_0006 o_00062) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3742O_0005;
            if (atomicReferenceFieldUpdater.compareAndSet(o_0016, o_0006, o_00062)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(o_0016) == o_0006);
        return false;
    }

    @Override // p_0050.O_0003
    public final boolean O_0003(O_0016 o_0016, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3743O_0009;
            if (atomicReferenceFieldUpdater.compareAndSet(o_0016, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(o_0016) == obj);
        return false;
    }

    @Override // p_0050.O_0003
    public final boolean O_0006(O_0016 o_0016, O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3741O_0006;
            if (atomicReferenceFieldUpdater.compareAndSet(o_0016, o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(o_0016) == o_0015);
        return false;
    }

    @Override // p_0050.O_0003
    public final O_0006 O_0012(O_0016 o_0016) {
        return (O_0006) this.f3742O_0005.getAndSet(o_0016, O_0006.f3735O_0006);
    }

    @Override // p_0050.O_0003
    public final O_0015 O_0014(O_0016 o_0016) {
        return (O_0015) this.f3741O_0006.getAndSet(o_0016, O_0015.f3752O_0003);
    }

    @Override // p_0050.O_0003
    public final void O_0017(O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        this.f3740O_0003.lazySet(o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
    }

    @Override // p_0050.O_0003
    public final void O_0022(O_0015 o_0015, Thread thread) {
        this.f3739O_0002.lazySet(o_0015, thread);
    }
}
