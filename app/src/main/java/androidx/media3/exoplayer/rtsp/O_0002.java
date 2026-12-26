package androidx.media3.exoplayer.rtsp;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2620O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2621O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Serializable f2622O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2623O_0006;

    public /* synthetic */ O_0002(Object obj, Serializable serializable, Object obj2, int i) {
        this.f2620O_0001 = i;
        this.f2621O_0002 = obj;
        this.f2622O_0003 = serializable;
        this.f2623O_0006 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2620O_0001) {
            case 0:
                ((RtpDataLoadable) this.f2621O_0002).lambda$load$0((String) this.f2622O_0003, (RtpDataChannel) this.f2623O_0006);
                break;
            default:
                ((RtspMessageChannel.Sender) this.f2621O_0002).lambda$send$0((byte[]) this.f2622O_0003, (List) this.f2623O_0006);
                break;
        }
    }
}
