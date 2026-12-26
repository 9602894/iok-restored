package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0334 extends O_0032 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Comparable f3666O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0143 f3667O_0003;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0334(O_0143 o_0143, Comparable comparable) {
        super(comparable);
        this.f3667O_0003 = o_0143;
        this.f3666O_0002 = o_0143.first();
    }

    @Override // com.google.common.collect.O_0032
    public final Comparable O_0001(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (O_0143.access$000(comparable, this.f3666O_0002)) {
            return null;
        }
        return this.f3667O_0003.domain.previous(comparable);
    }
}
