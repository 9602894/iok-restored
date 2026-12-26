package androidx.media3.exoplayer.drm;

import com.google.common.util.concurrent.O_0045;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2564O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f2565O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ DrmSession f2566O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0045 f2567O_0006;

    public /* synthetic */ O_0015(DrmSession drmSession, OfflineLicenseHelper offlineLicenseHelper, O_0045 o_0045) {
        this.f2564O_0001 = 1;
        this.f2565O_0002 = offlineLicenseHelper;
        this.f2566O_0003 = drmSession;
        this.f2567O_0006 = o_0045;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2564O_0001) {
            case 0:
                this.f2565O_0002.lambda$getLicenseDurationRemainingSec$0(this.f2567O_0006, this.f2566O_0003);
                break;
            case 1:
                this.f2565O_0002.lambda$acquireFirstSessionOnHandlerThread$3(this.f2566O_0003, this.f2567O_0006);
                break;
            default:
                this.f2565O_0002.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(this.f2567O_0006, this.f2566O_0003);
                break;
        }
    }

    public /* synthetic */ O_0015(OfflineLicenseHelper offlineLicenseHelper, O_0045 o_0045, DrmSession drmSession, int i) {
        this.f2564O_0001 = i;
        this.f2565O_0002 = offlineLicenseHelper;
        this.f2567O_0006 = o_0045;
        this.f2566O_0003 = drmSession;
    }
}
