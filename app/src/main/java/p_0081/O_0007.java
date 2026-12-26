package p_0081;

import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.O_0022;
import kotlin.jvm.internal.O_0018;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0007 extends O_0003 implements FunctionBase {
    private final int arity;

    public O_0007(int i, kotlin.coroutines.O_0008 o_0008) {
        super(o_0008);
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    @Override // p_0081.O_0001
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        O_0022.f4023O_0001.getClass();
        String strO_0001 = O_0018.O_0001(this);
        kotlin.jvm.internal.O_0007.O_0006(strO_0001, "renderLambdaToString(this)");
        return strO_0001;
    }

    public O_0007(int i) {
        this(i, null);
    }
}
