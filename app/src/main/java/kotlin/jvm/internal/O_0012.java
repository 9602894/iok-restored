package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0012 implements FunctionBase, Serializable {
    private final int arity;

    public O_0012(int i) {
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        O_0022.f4023O_0001.getClass();
        String strO_0001 = O_0018.O_0001(this);
        O_0007.O_0006(strO_0001, "renderLambdaToString(this)");
        return strO_0001;
    }
}
