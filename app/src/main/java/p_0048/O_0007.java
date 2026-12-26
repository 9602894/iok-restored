package p_0048;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 implements O_0003, Serializable {
    private volatile Object _value;
    private Function0<Object> initializer;
    private final Object lock;

    public O_0007(Function0<Object> initializer, Object obj) {
        kotlin.jvm.internal.O_0007.O_0005(initializer, "initializer");
        this.initializer = initializer;
        this._value = O_0012.f1680O_0001;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new O_0002(getValue());
    }

    @Override // p_0048.O_0003
    public Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        O_0012 o_0012 = O_0012.f1680O_0001;
        if (obj != o_0012) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == o_0012) {
                Function0<Object> function0 = this.initializer;
                kotlin.jvm.internal.O_0007.O_0002(function0);
                objInvoke = function0.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    public boolean isInitialized() {
        return this._value != O_0012.f1680O_0001;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ O_0007(Function0 function0, Object obj, int i, kotlin.jvm.internal.O_0005 o_0005) {
        this(function0, (i & 2) != 0 ? null : obj);
    }
}
