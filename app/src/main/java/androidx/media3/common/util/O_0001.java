package androidx.media3.common.util;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2312O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ BackgroundThreadStateHandler f2313O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2314O_0003;

    public /* synthetic */ O_0001(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj, int i) {
        this.f2312O_0001 = i;
        this.f2313O_0002 = backgroundThreadStateHandler;
        this.f2314O_0003 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2312O_0001) {
            case 0:
                this.f2313O_0002.lambda$setStateInBackground$2(this.f2314O_0003);
                break;
            default:
                this.f2313O_0002.lambda$updateStateAsync$0(this.f2314O_0003);
                break;
        }
    }
}
