package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0066 extends O_0230 {
    public O_0066(int arg0) { super(arg0); }

    public O_0066() {
        super(4);
    }

    @Override // com.google.common.collect.O_0128
    public final O_0128 O_0001(Object obj) {
        O_0006(obj);
        return this;
    }

    @Override // com.google.common.collect.O_0128
    /* JADX INFO: renamed from: O_0007, reason: merged with bridge method [inline-methods] */
    public final O_0027 O_0002() {
        this.f3510O_0003 = true;
        return O_0027.asImmutableList(this.f3508O_0001, this.f3509O_0002);
    }
}
