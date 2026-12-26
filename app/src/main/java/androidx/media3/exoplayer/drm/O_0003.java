package androidx.media3.exoplayer.drm;

import androidx.media3.common.Format;
import com.google.common.util.concurrent.O_0045;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2550O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2551O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2552O_0003;

    public /* synthetic */ O_0003(Object obj, Object obj2, int i) {
        this.f2550O_0001 = i;
        this.f2551O_0002 = obj;
        this.f2552O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2550O_0001) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.f2551O_0002).lambda$acquire$0((Format) this.f2552O_0003);
                break;
            default:
                ((OfflineLicenseHelper) this.f2551O_0002).lambda$releaseManagerOnHandlerThread$4((O_0045) this.f2552O_0003);
                break;
        }
    }
}
