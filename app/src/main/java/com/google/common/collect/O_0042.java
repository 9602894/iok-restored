package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0042 extends O_0025 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ int f3461O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0044 f3462O_0008;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0042(O_0044 o_0044, int i) {
        super(o_0044);
        this.f3461O_0009 = i;
        this.f3462O_0008 = o_0044;
    }

    @Override // com.google.common.collect.O_0025
    public final Object O_0001(int i) {
        switch (this.f3461O_0009) {
            case 0:
                return O_0044.access$100(this.f3462O_0008, i);
            case 1:
                return new O_0060(this.f3462O_0008, i);
            default:
                return O_0044.access$600(this.f3462O_0008, i);
        }
    }

    @Override // com.google.common.collect.O_0025
    public final Object O_0002(int i) {
        return O_0001(i);
    }
}
