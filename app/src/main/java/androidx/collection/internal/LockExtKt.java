package androidx.collection.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class LockExtKt {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m36synchronized(Lock lock, Function0<? extends T> block) {
        T tInvoke;
        O_0007.O_0005(lock, "<this>");
        O_0007.O_0005(block, "block");
        synchronized (lock) {
            tInvoke = block.invoke();
        }
        return tInvoke;
    }
}
