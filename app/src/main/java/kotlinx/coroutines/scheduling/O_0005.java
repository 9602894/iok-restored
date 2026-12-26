package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlinx.coroutines.O_0018;
import kotlinx.coroutines.O_0045;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0045 implements Executor {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0005 f4182O_0001 = new O_0005();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0018 f4183O_0002;

    static {
        O_0011 o_0011 = O_0011.f4198O_0001;
        int i = kotlinx.coroutines.internal.O_0015.f4155O_0001;
        if (64 >= i) {
            i = 64;
        }
        f4183O_0002 = o_0011.limitedParallelism(kotlinx.coroutines.internal.O_0001.O_0005("kotlinx.coroutines.io.parallelism", i, 0, 0, 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        f4183O_0002.dispatch(o_0004, runnable);
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatchYield(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        f4183O_0002.dispatchYield(o_0004, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(kotlin.coroutines.O_0011.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.O_0018
    public final O_0018 limitedParallelism(int i) {
        return O_0011.f4198O_0001.limitedParallelism(i);
    }

    @Override // kotlinx.coroutines.O_0018
    public final String toString() {
        return "Dispatchers.IO";
    }
}
