package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 implements p_0107.O_0001, Serializable {
    public static final Object NO_RECEIVER = O_0001.f4018O_0001;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient p_0107.O_0001 reflected;
    private final String signature;

    public O_0002() {
        this(NO_RECEIVER);
    }

    @Override // p_0107.O_0001
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p_0107.O_0001
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public p_0107.O_0001 compute() {
        p_0107.O_0001 o_0001 = this.reflected;
        if (o_0001 != null) {
            return o_0001;
        }
        p_0107.O_0001 o_0001ComputeReflected = computeReflected();
        this.reflected = o_0001ComputeReflected;
        return o_0001ComputeReflected;
    }

    public abstract p_0107.O_0001 computeReflected();

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public p_0107.O_0003 getOwner() {
        p_0107.O_0003 o_0006;
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            O_0022.f4023O_0001.getClass();
            o_0006 = new O_0014(cls);
        } else {
            O_0022.f4023O_0001.getClass();
            o_0006 = new O_0006(cls);
        }
        return o_0006;
    }

    @Override // p_0107.O_0001
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public p_0107.O_0001 getReflected() {
        p_0107.O_0001 o_0001Compute = compute();
        if (o_0001Compute != this) {
            return o_0001Compute;
        }
        throw new p_0208.O_0001();
    }

    @Override // p_0107.O_0001
    public p_0107.O_0007 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p_0107.O_0001
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p_0107.O_0001
    public p_0107.O_0012 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p_0107.O_0001
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p_0107.O_0001
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p_0107.O_0001
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p_0107.O_0001
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public O_0002(Object obj) {
        this(obj, null, null, null, false);
    }

    public O_0002(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
