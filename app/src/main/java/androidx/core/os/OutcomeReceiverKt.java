package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import androidx.core.app.O_0003;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
public final class OutcomeReceiverKt {
    @RequiresApi(31)
    public static final <R, E extends Throwable> OutcomeReceiver<R, E> asOutcomeReceiver(O_0008 o_0008) {
        return O_0003.O_0010(new ContinuationOutcomeReceiver(o_0008));
    }
}
