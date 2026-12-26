package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0047 extends O_0056 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final kotlin.coroutines.O_0008 f4119O_0003;

    public O_0047(kotlin.coroutines.O_0004 o_0004, Function2 function2) {
        super(o_0004, false);
        this.f4119O_0003 = com.bumptech.glide.O_0006.O_0008(function2, this, this);
    }

    @Override // kotlinx.coroutines.O_0042
    public final void O_0040() {
        try {
            kotlinx.coroutines.internal.O_0001.O_0002(com.bumptech.glide.O_0006.O_0012(this.f4119O_0003), p_0048.O_0010.m1constructorimpl(p_0048.O_0013.f1681O_0001), null);
        } catch (Throwable th) {
            resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th)));
            throw th;
        }
    }
}
