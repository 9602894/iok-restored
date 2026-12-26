package p_0081;

import kotlin.coroutines.O_0004;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements kotlin.coroutines.O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0002 f1682O_0001 = new O_0002();

    @Override // kotlin.coroutines.O_0008
    public final O_0004 getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
