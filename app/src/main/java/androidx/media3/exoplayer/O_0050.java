package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.collect.O_0066;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0050 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2387O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2388O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2389O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f2390O_0006;

    public /* synthetic */ O_0050(Object obj, int i, Object obj2, Object obj3) {
        this.f2387O_0001 = i;
        this.f2388O_0002 = obj;
        this.f2389O_0003 = obj2;
        this.f2390O_0006 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2387O_0001) {
            case 0:
                ((MediaPeriodQueue) this.f2388O_0002).lambda$notifyQueueUpdate$0((O_0066) this.f2389O_0003, (MediaSource.MediaPeriodId) this.f2390O_0006);
                break;
            default:
                ((MediaSourceList.ForwardingEventListener) this.f2388O_0002).lambda$onDrmSessionManagerError$8((Pair) this.f2389O_0003, (Exception) this.f2390O_0006);
                break;
        }
    }
}
