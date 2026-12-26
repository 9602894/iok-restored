package androidx.core.util;

import p_0048.O_0010;
import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
final class ContinuationConsumer<T> extends AtomicBoolean implements java.util.function.Consumer<T> {
    private final O_0008 continuation;

    public ContinuationConsumer(O_0008 o_0008) {
        super(false);
        this.continuation = o_0008;
    }

    @Override // java.util.function.Consumer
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
