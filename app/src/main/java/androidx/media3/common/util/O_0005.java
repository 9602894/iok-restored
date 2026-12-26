package androidx.media3.common.util;

import android.content.Context;
import com.google.common.base.O_0004;
import com.google.common.util.concurrent.O_0032;
import com.google.common.util.concurrent.O_0045;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2317O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2318O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2319O_0003;

    public /* synthetic */ O_0005(Object obj, Object obj2, int i) {
        this.f2317O_0001 = i;
        this.f2318O_0002 = obj;
        this.f2319O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2317O_0001) {
            case 0:
                ((NetworkTypeObserver.Receiver) this.f2318O_0002).lambda$onReceive$0((Context) this.f2319O_0003);
                break;
            case 1:
                ((BackgroundThreadStateHandler) this.f2318O_0002).lambda$updateStateAsync$1((O_0004) this.f2319O_0003);
                break;
            case 2:
                ((NetworkTypeObserver) this.f2318O_0002).lambda$new$0((Context) this.f2319O_0003);
                break;
            default:
                Util.lambda$transformFutureAsync$1((O_0045) this.f2318O_0002, (O_0032) this.f2319O_0003);
                break;
        }
    }
}
