package androidx.core.util;

import kotlin.coroutines.O_0008;

/* JADX INFO: loaded from: classes.dex */
public final class RunnableKt {
    public static final Runnable asRunnable(O_0008 o_0008) {
        return new ContinuationRunnable(o_0008);
    }
}
