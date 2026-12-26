package androidx.core.os;

import p_0047.O_0001;
import p_0048.O_0010;
import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {
    private final O_0008 continuation;

    public ContinuationOutcomeReceiver(O_0008 o_0008) {
        super(false);
        this.continuation = o_0008;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(E e) {
        if (compareAndSet(false, true)) {
            try { this.continuation.resumeWith(O_0010.m1constructorimpl(O_0001.O_0006(e))); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(R r) {
        if (compareAndSet(false, true)) {
            try { this.continuation.resumeWith(O_0010.m1constructorimpl(r)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
