package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0006 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3802O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3803O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f3804O_0003;

    public /* synthetic */ O_0006(O_0015 o_0015, long j, int i) {
        this.f3802O_0001 = i;
        this.f3803O_0002 = o_0015;
        this.f3804O_0003 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3802O_0001) {
            case 0:
                this.f3803O_0002.f3849O_0002._releaseRuntime(this.f3804O_0003);
                break;
            default:
                this.f3803O_0002.f3849O_0002._releaseContext(this.f3804O_0003);
                break;
        }
    }
}
