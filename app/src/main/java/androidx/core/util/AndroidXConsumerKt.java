package androidx.core.util;

import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidXConsumerKt {
    public static final <T> Consumer<T> asAndroidXConsumer(O_0008 o_0008) {
        return new AndroidXContinuationConsumer(o_0008);
    }
}
