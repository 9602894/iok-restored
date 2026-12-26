package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public class O_0008 extends O_0002 implements FunctionBase, p_0107.O_0006 {
    private final int arity;
    private final int flags;

    public O_0008(int i) {
        this(i, O_0002.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.O_0002
    public p_0107.O_0001 computeReflected() {
        O_0022.f4023O_0001.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0008) {
            O_0008 o_0008 = (O_0008) obj;
            return getName().equals(o_0008.getName()) && getSignature().equals(o_0008.getSignature()) && this.flags == o_0008.flags && this.arity == o_0008.arity && O_0007.O_0001(getBoundReceiver(), o_0008.getBoundReceiver()) && O_0007.O_0001(getOwner(), o_0008.getOwner());
        }
        if (obj instanceof p_0107.O_0006) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p_0107.O_0006
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p_0107.O_0006
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p_0107.O_0006
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p_0107.O_0006
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.O_0002, p_0107.O_0001
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        p_0107.O_0001 o_0001Compute = compute();
        if (o_0001Compute != this) {
            return o_0001Compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public O_0008(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.O_0002
    public p_0107.O_0006 getReflected() {
        return (p_0107.O_0006) super.getReflected();
    }

    public O_0008(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
