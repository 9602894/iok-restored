package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0002 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3793O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3794O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f3795O_0003;

    public /* synthetic */ O_0002(O_0015 o_0015, long j, int i) {
        this.f3793O_0001 = i;
        this.f3794O_0002 = o_0015;
        this.f3795O_0003 = j;
    }

    @Override // com.quickjs.O_0011
    public final Object run() {
        switch (this.f3793O_0001) {
            case 0:
                return this.f3794O_0002.f3849O_0002._initNewJSObject(this.f3795O_0003);
            case 1:
                return this.f3794O_0002.f3849O_0002._getException(this.f3795O_0003);
            case 2:
                return this.f3794O_0002.f3849O_0002._initNewJSArray(this.f3795O_0003);
            case 3:
                return this.f3794O_0002.f3849O_0002._getGlobalObject(this.f3795O_0003);
            default:
                return this.f3794O_0002.f3849O_0002._Undefined(this.f3795O_0003);
        }
    }
}
