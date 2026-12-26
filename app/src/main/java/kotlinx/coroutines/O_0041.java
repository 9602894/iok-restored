package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0041 extends kotlinx.coroutines.internal.O_0011 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4094O_0006 = AtomicIntegerFieldUpdater.newUpdater(O_0041.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public O_0041(kotlin.coroutines.O_0008 o_0008, kotlin.coroutines.O_0004 o_0004) {
        super(o_0008, o_0004);
        this._decision = 0;
    }

    @Override // kotlinx.coroutines.internal.O_0011, kotlinx.coroutines.O_0042
    public final void O_0002(Object obj) {
        O_0003(obj);
    }

    @Override // kotlinx.coroutines.internal.O_0011, kotlinx.coroutines.O_0042
    public final void O_0003(Object obj) {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                kotlinx.coroutines.internal.O_0001.O_0002(com.bumptech.glide.O_0006.O_0012(this.f4154O_0003), O_0026.O_0010(obj), null);
                return;
            }
        } while (!f4094O_0006.compareAndSet(this, 0, 2));
    }

    public final Object O_0030() throws Throwable {
        O_0057 o_0057;
        do {
            int i = this._decision;
            if (i != 0) {
                if (i != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                Object objO_0016 = O_0016();
                O_0070 o_0070 = objO_0016 instanceof O_0070 ? (O_0070) objO_0016 : null;
                if (o_0070 != null && (o_0057 = o_0070.f4104O_0001) != null) {
                    objO_0016 = o_0057;
                }
                if (objO_0016 instanceof O_0014) {
                    throw ((O_0014) objO_0016).f4073O_0001;
                }
                return objO_0016;
            }
        } while (!f4094O_0006.compareAndSet(this, 0, 1));
        return kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
    }
}
