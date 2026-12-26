package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.O_0018;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 extends O_0018 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0011 f4198O_0001 = new O_0011();

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        O_0009 o_0009 = O_0009.f4184O_0002;
        o_0009.f4186O_0001.O_0002(runnable, O_0004.f4197O_0008, false);
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatchYield(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        O_0009 o_0009 = O_0009.f4184O_0002;
        o_0009.f4186O_0001.O_0002(runnable, O_0004.f4197O_0008, true);
    }
}
