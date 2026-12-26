package org.fourthline.cling.model.state;

import java.lang.reflect.Method;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public class GetterStateVariableAccessor extends StateVariableAccessor {
    private Method getter;

    public GetterStateVariableAccessor(Method method) {
        this.getter = method;
    }

    public Method getGetter() {
        return this.getter;
    }

    @Override // org.fourthline.cling.model.state.StateVariableAccessor
    public Class<?> getReturnType() {
        return getGetter().getReturnType();
    }

    @Override // org.fourthline.cling.model.state.StateVariableAccessor
    public Object read(Object obj) {
        try { return O_0007.O_0031(obj, getGetter(), new Object[0]); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // org.fourthline.cling.model.state.StateVariableAccessor
    public String toString() {
        return super.toString() + " Method: " + getGetter();
    }
}
