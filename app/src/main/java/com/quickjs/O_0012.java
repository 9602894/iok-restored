package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0012 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3830O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3831O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f3832O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ JSValue f3833O_0006;

    public /* synthetic */ O_0012(O_0015 o_0015, long j, JSValue jSValue, int i) {
        this.f3830O_0001 = i;
        this.f3831O_0002 = o_0015;
        this.f3832O_0003 = j;
        this.f3833O_0006 = jSValue;
    }

    @Override // com.quickjs.O_0011
    public final Object run() {
        switch (this.f3830O_0001) {
            case 0:
                return Integer.valueOf(this.f3831O_0002.f3849O_0002._getObjectType(this.f3832O_0003, this.f3833O_0006));
            default:
                return Boolean.valueOf(this.f3831O_0002.f3849O_0002._isUndefined(this.f3832O_0003, this.f3833O_0006));
        }
    }
}
