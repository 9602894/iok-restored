package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0003 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3796O_0001 = 1;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3797O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f3798O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f3799O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ String f3800O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ Object f3801O_0009;

    public /* synthetic */ O_0003(O_0015 o_0015, long j, int i, JSObject jSObject, String str) {
        this.f3797O_0002 = o_0015;
        this.f3798O_0003 = j;
        this.f3799O_0006 = i;
        this.f3801O_0009 = jSObject;
        this.f3800O_0005 = str;
    }

    @Override // com.quickjs.O_0011
    public final Object run() {
        switch (this.f3796O_0001) {
            case 0:
                return this.f3797O_0002.f3849O_0002._executeScript(this.f3798O_0003, this.f3799O_0006, this.f3800O_0005, (String) this.f3801O_0009, 0);
            default:
                return this.f3797O_0002.f3849O_0002._get(this.f3798O_0003, this.f3799O_0006, (JSObject) this.f3801O_0009, this.f3800O_0005);
        }
    }

    public /* synthetic */ O_0003(O_0015 o_0015, long j, int i, String str, String str2) {
        this.f3797O_0002 = o_0015;
        this.f3798O_0003 = j;
        this.f3799O_0006 = i;
        this.f3800O_0005 = str;
        this.f3801O_0009 = str2;
    }
}
