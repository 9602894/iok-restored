package androidx.core.util;

import androidx.annotation.RequiresApi;
import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
public final class ConsumerKt {
    @RequiresApi(24)
    public static final <T> java.util.function.Consumer<T> asConsumer(O_0008 o_0008) {
        return androidx.core.location.O_0001.O_0017(new ContinuationConsumer(o_0008));
    }
}
