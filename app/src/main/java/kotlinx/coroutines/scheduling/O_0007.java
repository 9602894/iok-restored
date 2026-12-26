package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.O_0045;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0007 extends O_0045 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0006 f4186O_0001;

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        O_0006.O_0003(this.f4186O_0001, runnable, false, 6);
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatchYield(kotlin.coroutines.O_0004 o_0004, Runnable runnable) {
        O_0006.O_0003(this.f4186O_0001, runnable, true, 2);
    }
}
