package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0186 extends O_0001 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f3503O_0003 = 1;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Iterable f3504O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0186(O_0185 o_0185, int i) {
        super(i, 0);
        this.f3504O_0006 = o_0185;
    }

    @Override // com.google.common.collect.O_0001
    public final Object O_0001(int i) {
        switch (this.f3503O_0003) {
            case 0:
                return ((Iterable[]) ((O_0185) this.f3504O_0006).f3507O_0003)[i].iterator();
            default:
                return ((O_0027) this.f3504O_0006).get(i);
        }
    }

    public O_0186(int i, O_0027 o_0027) {
        super(o_0027.size(), i);
        this.f3504O_0006 = o_0027;
    }
}
