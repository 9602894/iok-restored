package androidx.core.util;

import p_0048.O_0010;
import p_0048.O_0013;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final O_0008 continuation;

    public ContinuationRunnable(O_0008 o_0008) {
        super(false);
        this.continuation = o_0008;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            try { this.continuation.resumeWith(O_0010.m1constructorimpl(O_0013.f1681O_0001)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
