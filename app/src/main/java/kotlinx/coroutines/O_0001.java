package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends O_0042 implements kotlin.coroutines.O_0008, O_0020 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final kotlin.coroutines.O_0004 f4056O_0002;

    public O_0001(kotlin.coroutines.O_0004 o_0004, boolean z) {
        super(z);
        O_0018((O_0051) o_0004.get(O_0021.f4079O_0002));
        this.f4056O_0002 = o_0004.plus(this);
    }

    @Override // kotlinx.coroutines.O_0042
    public final String O_0009() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.O_0042
    public final void O_0022(O_0004 o_0004) {
        O_0026.O_0006(this.f4056O_0002, o_0004);
    }

    @Override // kotlinx.coroutines.O_0042
    public final void O_0031(Object obj) {
        if (obj instanceof O_0014) {
            Throwable th = ((O_0014) obj).f4073O_0001;
        }
    }

    @Override // kotlin.coroutines.O_0008
    public final kotlin.coroutines.O_0004 getContext() {
        return this.f4056O_0002;
    }

    @Override // kotlinx.coroutines.O_0020
    public final kotlin.coroutines.O_0004 getCoroutineContext() {
        return this.f4056O_0002;
    }

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) {
        Throwable thM4exceptionOrNullimpl = p_0048.O_0010.m4exceptionOrNullimpl(obj);
        if (thM4exceptionOrNullimpl != null) {
            obj = new O_0014(thM4exceptionOrNullimpl, false);
        }
        Object objO_0019 = O_0019(obj);
        if (objO_0019 == O_0026.f4085O_0003) {
            return;
        }
        O_0003(objO_0019);
    }
}
