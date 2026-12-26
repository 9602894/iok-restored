package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0011 extends O_0002 implements p_0107.O_0010 {
    private final boolean syntheticJavaProperty;

    public O_0011() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.O_0002
    public p_0107.O_0001 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0011) {
            O_0011 o_0011 = (O_0011) obj;
            return getOwner().equals(o_0011.getOwner()) && getName().equals(o_0011.getName()) && getSignature().equals(o_0011.getSignature()) && O_0007.O_0001(getBoundReceiver(), o_0011.getBoundReceiver());
        }
        if (obj instanceof p_0107.O_0010) {
            return obj.equals(compute());
        }
        return false;
    }

    public abstract /* synthetic */ p_0107.O_0005 getGetter();

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public boolean isConst() {
        return ((O_0011) getReflected()).isConst();
    }

    public boolean isLateinit() {
        return ((O_0011) getReflected()).isLateinit();
    }

    public String toString() {
        p_0107.O_0001 o_0001Compute = compute();
        if (o_0001Compute != this) {
            return o_0001Compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.O_0002
    public p_0107.O_0010 getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        return (p_0107.O_0010) super.getReflected();
    }

    public O_0011(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public O_0011(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }
}
