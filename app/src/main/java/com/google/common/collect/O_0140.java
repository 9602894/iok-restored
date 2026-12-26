package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0140 extends O_0108 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final Comparator f3573O_0009;

    public O_0140(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f3573O_0009 = comparator;
    }

    @Override // com.google.common.collect.O_0108, com.google.common.collect.O_0128
    public final O_0128 O_0001(Object obj) {
        super.O_0001(obj);
        return this;
    }

    @Override // com.google.common.collect.O_0108
    /* JADX INFO: renamed from: O_0007 */
    public final O_0108 O_0001(Object obj) {
        super.O_0001(obj);
        return this;
    }

    @Override // com.google.common.collect.O_0108
    public final O_0108 O_0012(Object[] objArr) {
        throw null;
    }

    @Override // com.google.common.collect.O_0108
    public final O_0108 O_0014(Iterable iterable) {
        throw null;
    }

    @Override // com.google.common.collect.O_0108
    public final O_0108 O_0004(O_0108 o_0108) {
        super.O_0004(o_0108);
        return this;
    }

    public final void O_0011(Object... objArr) {
        super.O_0012(objArr);
    }

    public final void O_0015(Object obj) {
        super.O_0001(obj);
    }

    @Override // com.google.common.collect.O_0108
    /* JADX INFO: renamed from: O_0016, reason: merged with bridge method [inline-methods] */
    public final O_0072 O_0002() {
        O_0072 o_0072Construct = O_0072.construct(this.f3573O_0009, this.f3509O_0002, this.f3508O_0001);
        this.f3509O_0002 = o_0072Construct.size();
        this.f3510O_0003 = true;
        return o_0072Construct;
    }

    public final void O_0017(O_0140 o_0140) {
        super.O_0004(o_0140);
    }
}
