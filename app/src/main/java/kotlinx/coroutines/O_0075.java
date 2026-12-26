package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0075 extends O_0033 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4106O_0009 = AtomicIntegerFieldUpdater.newUpdater(O_0075.class, "_invoked");

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0073 f4107O_0005;
    private volatile /* synthetic */ int _invoked = 0;

    public O_0075(O_0073 o_0073) {
        this.f4107O_0005 = o_0073;
    }

    @Override // kotlinx.coroutines.O_0073
    public final void O_0014(Throwable th) {
        if (f4106O_0009.compareAndSet(this, 0, 1)) {
            this.f4107O_0005.invoke(th);
        }
    }

}
