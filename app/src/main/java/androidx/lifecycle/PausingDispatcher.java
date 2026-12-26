package androidx.lifecycle;

import kotlin.coroutines.O_0004;
import kotlin.jvm.internal.O_0007;
import kotlinx.coroutines.O_0018;
import kotlinx.coroutines.O_0043;
import kotlinx.coroutines.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class PausingDispatcher extends O_0018 {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // kotlinx.coroutines.O_0018
    public void dispatch(O_0004 context, Runnable block) {
        O_0007.O_0005(context, "context");
        O_0007.O_0005(block, "block");
        this.dispatchQueue.dispatchAndEnqueue(context, block);
    }

    @Override // kotlinx.coroutines.O_0018
    public boolean isDispatchNeeded(O_0004 context) {
        O_0007.O_0005(context, "context");
        kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
        if (O_0012.f4152O_0001.f1704O_0006.isDispatchNeeded(context)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}
