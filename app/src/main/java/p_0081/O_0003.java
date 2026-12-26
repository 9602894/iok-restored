package p_0081;

import kotlin.coroutines.O_0012;
import kotlin.coroutines.O_0004;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 extends O_0001 {
    private final O_0004 _context;
    private transient kotlin.coroutines.O_0008 intercepted;

    public O_0003(kotlin.coroutines.O_0008 o_0008, O_0004 o_0004) {
        super(o_0008);
        this._context = o_0004;
    }

    @Override // p_0081.O_0001, kotlin.coroutines.O_0008
    public O_0004 getContext() {
        O_0004 o_0004 = this._context;
        kotlin.jvm.internal.O_0007.O_0002(o_0004);
        return o_0004;
    }

    public final kotlin.coroutines.O_0008 intercepted() {
        kotlin.coroutines.O_0008 o_0008InterceptContinuation = this.intercepted;
        if (o_0008InterceptContinuation == null) {
            kotlin.coroutines.O_0007 o_0007 = (kotlin.coroutines.O_0007) getContext().get(kotlin.coroutines.O_0010.f4016O_0001);
            if (o_0007 == null || (o_0008InterceptContinuation = o_0007.interceptContinuation(this)) == null) {
                o_0008InterceptContinuation = this;
            }
            this.intercepted = o_0008InterceptContinuation;
        }
        return o_0008InterceptContinuation;
    }

    @Override // p_0081.O_0001
    public void releaseIntercepted() {
        kotlin.coroutines.O_0008 o_0008 = this.intercepted;
        if (o_0008 != null && o_0008 != this) {
            O_0012 o_0012 = getContext().get(kotlin.coroutines.O_0010.f4016O_0001);
            kotlin.jvm.internal.O_0007.O_0002(o_0012);
            ((kotlin.coroutines.O_0007) o_0012).releaseInterceptedContinuation(o_0008);
        }
        this.intercepted = O_0002.f1682O_0001;
    }

    public O_0003(kotlin.coroutines.O_0008 o_0008) {
        this(o_0008, o_0008 != null ? o_0008.getContext() : null);
    }
}
