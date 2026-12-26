package kotlinx.coroutines.internal;

import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0029;
import kotlinx.coroutines.O_0030;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends kotlinx.coroutines.O_0018 implements Runnable, O_0030 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final kotlinx.coroutines.O_0018 f4136O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4137O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0008 f4138O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Object f4139O_0006;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public O_0006(kotlinx.coroutines.O_0018 o_0018, int i) {
        this.f4136O_0001 = o_0018;
        this.f4137O_0002 = i;
        if ((o_0018 instanceof O_0030 ? (O_0030) o_0018 : null) == null) {
            int i2 = O_0029.f4093O_0001;
        }
        this.f4138O_0003 = new O_0008();
        this.f4139O_0006 = new Object();
    }

    public final boolean O_0001() {
        synchronized (this.f4139O_0006) {
            if (this.runningWorkers >= this.f4137O_0002) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        this.f4138O_0003.O_0001(runnable);
        if (this.runningWorkers < this.f4137O_0002 && O_0001()) {
            this.f4136O_0001.dispatch(this, this);
        }
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatchYield(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        this.f4138O_0003.O_0001(runnable);
        if (this.runningWorkers < this.f4137O_0002 && O_0001()) {
            this.f4136O_0001.dispatchYield(this, this);
        }
    }

    @Override // kotlinx.coroutines.O_0018
    public final kotlinx.coroutines.O_0018 limitedParallelism(int i) {
        O_0001.O_0001(i);
        return i >= this.f4137O_0002 ? this : super.limitedParallelism(i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            int i = 0;
            while (true) {
                Runnable runnable = (Runnable) this.f4138O_0003.O_0006();
                if (runnable != null) {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        O_0026.O_0006(kotlin.coroutines.O_0011.INSTANCE, th);
                    }
                    i++;
                    if (i >= 16 && this.f4136O_0001.isDispatchNeeded(this)) {
                        this.f4136O_0001.dispatch(this, this);
                        return;
                    }
                } else {
                    break;
                }
            }
            synchronized (this.f4139O_0006) {
                this.runningWorkers--;
                if (this.f4138O_0003.O_0003() == 0) {
                    return;
                } else {
                    this.runningWorkers++;
                }
            }
        }
    }
}
