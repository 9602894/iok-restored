package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0013 extends O_0011 implements p_0107.O_0008 {
    public O_0013() {
    }

    @Override // kotlin.jvm.internal.O_0002
    public p_0107.O_0001 computeReflected() {
        O_0022.f4023O_0001.getClass();
        return this;
    }

    public abstract /* synthetic */ Object get();

    public Object getDelegate() {
        return ((O_0013) ((p_0107.O_0008) getReflected())).getDelegate();
    }


    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    public O_0013(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.O_0011
    public p_0107.O_0009 getGetter() {
        ((O_0013) ((p_0107.O_0008) getReflected())).getGetter();
        return null;
    }

    public O_0013(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
