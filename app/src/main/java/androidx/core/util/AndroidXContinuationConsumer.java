package androidx.core.util;

import p_0048.O_0010;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
final class AndroidXContinuationConsumer<T> extends AtomicBoolean implements Consumer<T> {
    private final O_0008 continuation;

    public AndroidXContinuationConsumer(O_0008 o_0008) {
        super(false);
        this.continuation = o_0008;
    }

    @Override // androidx.core.util.Consumer
    public void accept(T t) {
        if (compareAndSet(false, true)) {
            try { this.continuation.resumeWith(O_0010.m1constructorimpl(t)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
