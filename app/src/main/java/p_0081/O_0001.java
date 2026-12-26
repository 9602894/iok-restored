package p_0081;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.coroutines.O_0004;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements kotlin.coroutines.O_0008, O_0006, Serializable {
    private final kotlin.coroutines.O_0008 completion;

    public O_0001(kotlin.coroutines.O_0008 o_0008) {
        this.completion = o_0008;
    }

    public kotlin.coroutines.O_0008 create(kotlin.coroutines.O_0008 completion) {
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // p_0081.O_0006
    public O_0006 getCallerFrame() {
        kotlin.coroutines.O_0008 o_0008 = this.completion;
        if (o_0008 instanceof O_0006) {
            return (O_0006) o_0008;
        }
        return null;
    }

    public final kotlin.coroutines.O_0008 getCompletion() {
        return this.completion;
    }

    @Override // kotlin.coroutines.O_0008
    public abstract /* synthetic */ O_0004 getContext();

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        O_0005 o_0005 = (O_0005) getClass().getAnnotation(O_0005.class);
        String str = null;
        if (o_0005 == null) {
            return null;
        }
        int iV = o_0005.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? o_0005.l()[iIntValue] : -1;
        p_0015.O_0008 o_0008 = O_0009.f1684O_0002;
        p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0009.f1683O_0001;
        if (o_0008 == null) {
            try {
                p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = new p_0015.O_0008(Class.class.getDeclaredMethod("getModule", null), 9, getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                O_0009.f1684O_0002 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
                o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
            } catch (Exception unused2) {
                O_0009.f1684O_0002 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            }
        }
        if (o_0008 != o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
            try {
                Method method = (Method) o_0008.f232O_0002;
                Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
                if (objInvoke != null) {
                    Method method2 = (Method) o_0008.f233O_0003;
                    Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                    if (objInvoke2 != null) {
                        Method method3 = (Method) o_0008.f234O_0006;
                        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                        if (objInvoke3 instanceof String) {
                            str = (String) objInvoke3;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        }
        if (str == null) {
            strC = o_0005.c();
        } else {
            strC = str + '/' + o_0005.c();
        }
        return new StackTraceElement(strC, o_0005.m(), o_0005.f(), i);
    }

    public abstract Object invokeSuspend(Object obj) throws Throwable;

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) {
        kotlin.coroutines.O_0008 o_0008 = this;
        while (true) {
            O_0001 o_0001 = (O_0001) o_0008;
            kotlin.coroutines.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0001.completion;
            kotlin.jvm.internal.O_0007.O_0002(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            try {
                Object objInvokeSuspend = o_0001.invokeSuspend(obj);
                if (objInvokeSuspend == kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED) {
                    return;
                } else {
                    obj = p_0048.O_0010.m1constructorimpl(objInvokeSuspend);
                }
            } catch (Throwable th) {
                obj = p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th));
            }
            o_0001.releaseIntercepted();
            if (!(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 instanceof O_0001)) {
                try {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.resumeWith(obj);
                } catch (Throwable th2) {
                    if (th2 instanceof RuntimeException) {
                        throw (RuntimeException) th2;
                    }
                    if (th2 instanceof Error) {
                        throw (Error) th2;
                    }
                    throw new RuntimeException(th2);
                }
                return;
            }
            o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public kotlin.coroutines.O_0008 create(Object obj, kotlin.coroutines.O_0008 completion) {
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
