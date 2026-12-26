package kotlinx.coroutines.internal;

import kotlinx.coroutines.O_0026;

/* JADX INFO: loaded from: classes2.dex */
public class O_0011 extends kotlinx.coroutines.O_0001 implements p_0081.O_0006 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final kotlin.coroutines.O_0008 f4154O_0003;

    public O_0011(kotlin.coroutines.O_0008 o_0008, kotlin.coroutines.O_0004 o_0004) {
        super(o_0004, true);
        this.f4154O_0003 = o_0008;
    }

    @Override // kotlinx.coroutines.O_0042
    public void O_0002(Object obj) {
        O_0001.O_0002(com.bumptech.glide.O_0006.O_0012(this.f4154O_0003), O_0026.O_0010(obj), null);
    }

    @Override // kotlinx.coroutines.O_0042
    public void O_0003(Object obj) {
        try { this.f4154O_0003.resumeWith(O_0026.O_0010(obj)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // kotlinx.coroutines.O_0042
    public final boolean O_0021() {
        return true;
    }

    @Override // p_0081.O_0006
    public final p_0081.O_0006 getCallerFrame() {
        kotlin.coroutines.O_0008 o_0008 = this.f4154O_0003;
        if (o_0008 instanceof p_0081.O_0006) {
            return (p_0081.O_0006) o_0008;
        }
        return null;
    }
}
