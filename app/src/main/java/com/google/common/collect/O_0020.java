package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0020 extends O_0025 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ int f3423O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0031 f3424O_0008;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0020(O_0031 o_0031, int i) {
        super(o_0031);
        this.f3423O_0009 = i;
        this.f3424O_0008 = o_0031;
    }

    @Override // com.google.common.collect.O_0025
    public final Object O_0002(int i) {
        switch (this.f3423O_0009) {
            case 0:
                O_0079 o_0079 = this.f3424O_0008.backingMap;
                org.eclipse.jetty.util.O_0007.O_0008(i, o_0079.f3650O_0003);
                return o_0079.f3648O_0001[i];
            default:
                O_0079 o_00792 = this.f3424O_0008.backingMap;
                org.eclipse.jetty.util.O_0007.O_0008(i, o_00792.f3650O_0003);
                return new O_0270(o_00792, i);
        }
    }

    @Override // com.google.common.collect.O_0025
    public final Object O_0001(int i) {
        return O_0002(i);
    }
}
