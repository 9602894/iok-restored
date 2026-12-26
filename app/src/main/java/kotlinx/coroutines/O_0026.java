package kotlinx.coroutines;

import androidx.lifecycle.LifecycleCoroutineScope;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0008.O_0002 f4083O_0001 = new p_0008.O_0002("CLOSED_EMPTY", 1);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0008.O_0002 f4084O_0002 = new p_0008.O_0002("COMPLETING_ALREADY", 1);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0008.O_0002 f4085O_0003 = new p_0008.O_0002("COMPLETING_WAITING_CHILDREN", 1);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final p_0008.O_0002 f4086O_0006 = new p_0008.O_0002("COMPLETING_RETRY", 1);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final p_0008.O_0002 f4087O_0005 = new p_0008.O_0002("TOO_LATE_TO_CANCEL", 1);

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0008.O_0002 f4088O_0009 = new p_0008.O_0002("SEALED", 1);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final O_0035 f4089O_0008 = new O_0035(false);

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final O_0035 f4090O_0010 = new O_0035(true);

    public static void O_0001(O_0051 o_0051) {
        O_0042 o_0042 = (O_0042) o_0051;
        o_0042.getClass();
        o_0042.O_0006(new O_0071(o_0042.O_0009(), null, o_0042));
    }

    public static final kotlin.coroutines.O_0004 O_0002(kotlin.coroutines.O_0004 o_0004, kotlin.coroutines.O_0004 o_00042, boolean z) {
        Boolean bool = Boolean.FALSE;
        O_0016 o_0016 = O_0016.INSTANCE;
        boolean zBooleanValue = ((Boolean) o_0004.fold(bool, o_0016)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) o_00042.fold(bool, o_0016)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return o_0004.plus(o_00042);
        }
        kotlin.jvm.internal.O_0017 o_0017 = new kotlin.jvm.internal.O_0017();
        o_0017.element = o_00042;
        kotlin.coroutines.O_0011 o_0011 = kotlin.coroutines.O_0011.INSTANCE;
        kotlin.coroutines.O_0004 o_00043 = (kotlin.coroutines.O_0004) o_0004.fold(o_0011, new O_0015(o_0017, z));
        if (zBooleanValue2) {
            o_0017.element = ((kotlin.coroutines.O_0004) o_0017.element).fold(o_0011, O_0011.INSTANCE);
        }
        return o_00043.plus((kotlin.coroutines.O_0004) o_0017.element);
    }

    public static final String O_0003(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final void O_0006(kotlin.coroutines.O_0004 o_0004, Throwable th) {
        try {
            p_0147.O_0002 o_0002 = (p_0147.O_0002) o_0004.get(O_0021.f4078O_0001);
            if (o_0002 != null) {
                o_0002.O_0001(o_0004, th);
            } else {
                O_0019.O_0001(o_0004, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p_0050.O_0003.O_0001(runtimeException, th);
                th = runtimeException;
            }
            O_0019.O_0001(o_0004, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c5  */
    public static O_0032 O_0005(O_0051 o_0051, boolean z, O_0073 o_0073, int i) {
        O_0073 o_0075;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thO_0003;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        O_0042 o_0042 = (O_0042) o_0051;
        o_0042.getClass();
        if (z) {
            o_0075 = o_0073 instanceof O_0033 ? (O_0033) o_0073 : null;
            if (o_0075 == null) {
                o_0075 = new O_0075(o_0073);
            }
        } else {
            o_0075 = o_0073;
        }
        o_0075.f4108O_0006 = o_0042;
        while (true) {
            Object objO_0016 = o_0042.O_0016();
            if (objO_0016 instanceof O_0035) {
                O_0035 o_0035 = (O_0035) objO_0016;
                if (o_0035.f4098O_0001) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = O_0042.f4118O_0001;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(o_0042, objO_0016, o_0075)) {
                        if (atomicReferenceFieldUpdater2.get(o_0042) != objO_0016) {
                        }
                    }
                    return o_0075;
                }
                O_0060 o_0060 = new O_0060();
                O_0057 o_0086 = o_0035.f4098O_0001 ? o_0060 : new O_0086(o_0060);
                do {
                    atomicReferenceFieldUpdater = O_0042.f4118O_0001;
                    if (atomicReferenceFieldUpdater.compareAndSet(o_0042, o_0035, o_0086)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(o_0042) == o_0035);
            } else {
                if (!(objO_0016 instanceof O_0057)) {
                    if (z2) {
                        O_0014 o_0014 = objO_0016 instanceof O_0014 ? (O_0014) objO_0016 : null;
                        o_0073.invoke(o_0014 != null ? o_0014.f4073O_0001 : null);
                    }
                    return O_0037.f4120O_0001;
                }
                O_0060 o_0060O_0002 = ((O_0057) objO_0016).O_0002();
                if (o_0060O_0002 != null) {
                    O_0032 o_0032 = O_0037.f4120O_0001;
                    if (z && (objO_0016 instanceof O_0063)) {
                        synchronized (objO_0016) {
                            try {
                                thO_0003 = ((O_0063) objO_0016).O_0003();
                                if (thO_0003 == null || ((o_0073 instanceof O_0007) && !((O_0063) objO_0016).O_0005())) {
                                    if (o_0042.O_0001((O_0057) objO_0016, o_0060O_0002, o_0075)) {
                                        if (thO_0003 == null) {
                                            return o_0075;
                                        }
                                        o_0032 = o_0075;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thO_0003 != null) {
                            if (z2) {
                                o_0073.invoke(thO_0003);
                            }
                            return o_0032;
                        }
                        if (o_0042.O_0001((O_0057) objO_0016, o_0060O_0002, o_0075)) {
                            return o_0075;
                        }
                    } else {
                        thO_0003 = null;
                        if (thO_0003 != null) {
                            if (z2) {
                                o_0073.invoke(thO_0003);
                            }
                            return o_0032;
                        }
                        if (o_0042.O_0001((O_0057) objO_0016, o_0060O_0002, o_0075)) {
                            return o_0075;
                        }
                    }
                } else {
                    if (objO_0016 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    o_0042.O_0026((O_0073) objO_0016);
                }
            }
        }
    }

    public static final boolean O_0009(int i) {
        return i == 1 || i == 2;
    }

    public static O_0056 O_0008(LifecycleCoroutineScope lifecycleCoroutineScope, p_0147.O_0003 o_0003, Function2 function2, int i) {
        kotlin.coroutines.O_0004 o_0004 = o_0003;
        if ((i & 1) != 0) {
            o_0004 = kotlin.coroutines.O_0011.INSTANCE;
        }
        O_0031 o_0031 = O_0031.DEFAULT;
        kotlin.coroutines.O_0004 o_0004O_0002 = O_0002(lifecycleCoroutineScope.getCoroutineContext(), o_0004, true);
        kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
        if (o_0004O_0002 != o_0009 && o_0004O_0002.get(kotlin.coroutines.O_0010.f4016O_0001) == null) {
            o_0004O_0002 = o_0004O_0002.plus(o_0009);
        }
        O_0056 o_0047 = o_0031.isLazy() ? new O_0047(o_0004O_0002, function2) : new O_0056(o_0004O_0002, true);
        o_0031.invoke(function2, o_0047, o_0047);
        return o_0047;
    }

    public static final Object O_0010(Object obj) {
        return obj instanceof O_0014 ? p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(((O_0014) obj).f4073O_0001)) : p_0048.O_0010.m1constructorimpl(obj);
    }

    public static final void O_0007(O_0005 o_0005, kotlin.coroutines.O_0008 o_0008, boolean z) {
        Object objO_0009 = o_0005.O_0009();
        Throwable thO_0003 = o_0005.O_0003(objO_0009);
        Object objM1constructorimpl = p_0048.O_0010.m1constructorimpl(thO_0003 != null ? p_0047.O_0001.O_0006(thO_0003) : o_0005.O_0006(objO_0009));
        if (!z) {
            try { o_0008.resumeWith(objM1constructorimpl); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            return;
        }
        kotlinx.coroutines.internal.O_0003 o_0003 = (kotlinx.coroutines.internal.O_0003) o_0008;
        kotlin.coroutines.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0003.f4133O_0005;
        kotlin.coroutines.O_0004 context = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getContext();
        Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(context, o_0003.f4135O_0008);
        O_0064 o_0064O_0014 = objO_0002 != kotlinx.coroutines.internal.O_0018.f4156O_0001 ? O_0014(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, context, objO_0002) : null;
        try {
            try { o_0003.f4133O_0005.resumeWith(objM1constructorimpl); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
            }
        }
    }

    public static final String O_0012(kotlin.coroutines.O_0008 o_0008) {
        Object objM1constructorimpl;
        if (o_0008 instanceof kotlinx.coroutines.internal.O_0003) {
            return o_0008.toString();
        }
        try {
            objM1constructorimpl = p_0048.O_0010.m1constructorimpl(String.valueOf(o_0008) + '@' + O_0003(o_0008));
        } catch (Throwable th) {
            objM1constructorimpl = p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th));
        }
        if (p_0048.O_0010.m4exceptionOrNullimpl(objM1constructorimpl) != null) {
            objM1constructorimpl = o_0008.getClass().getName() + '@' + O_0003(o_0008);
        }
        return (String) objM1constructorimpl;
    }

    public static final O_0064 O_0014(kotlin.coroutines.O_0008 o_0008, kotlin.coroutines.O_0004 o_0004, Object obj) {
        O_0064 o_0064 = null;
        if (!(o_0008 instanceof p_0081.O_0006)) {
            return null;
        }
        if (o_0004.get(O_0092.f4125O_0001) != null) {
            p_0081.O_0006 callerFrame = (p_0081.O_0006) o_0008;
            while (!(callerFrame instanceof O_0041) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof O_0064) {
                    o_0064 = (O_0064) callerFrame;
                    break;
                }
            }
            if (o_0064 != null) {
                o_0064.f4124O_0006.set(new p_0048.O_0005(o_0004, obj));
            }
        }
        return o_0064;
    }

    public static final Object O_0013(O_0018 o_0018, Function2 function2, kotlin.coroutines.O_0008 o_0008) {
        kotlin.coroutines.O_0004 context = o_0008.getContext();
        kotlin.coroutines.O_0004 o_0004Plus = !((Boolean) o_0018.fold(Boolean.FALSE, O_0016.INSTANCE)).booleanValue() ? context.plus(o_0018) : O_0002(context, o_0018, false);
        O_0051 o_0051 = (O_0051) o_0004Plus.get(O_0021.f4079O_0002);
        if (o_0051 != null && !o_0051.isActive()) {
            throw ((O_0042) o_0051).O_0014();
        }
        if (o_0004Plus == context) {
            kotlinx.coroutines.internal.O_0011 o_0011 = new kotlinx.coroutines.internal.O_0011(o_0008, o_0004Plus);
            try { return p_0047.O_0001.O_0028(o_0011, o_0011, function2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        kotlin.coroutines.O_0010 o_0010 = kotlin.coroutines.O_0010.f4016O_0001;
        if (!kotlin.jvm.internal.O_0007.O_0001(o_0004Plus.get(o_0010), context.get(o_0010))) {
            O_0041 o_0041 = new O_0041(o_0008, o_0004Plus);
            p_0050.O_0003.O_0021(function2, o_0041, o_0041);
            try { return o_0041.O_0030(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        O_0092 o_0092 = O_0092.f4125O_0001;
        O_0064 o_0064 = new O_0064(o_0008, o_0004Plus.get(o_0092) == null ? o_0004Plus.plus(o_0092) : o_0004Plus);
        o_0064.f4124O_0006 = new ThreadLocal();
        if (!(o_0008.getContext().get(o_0010) instanceof O_0018)) {
            Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(o_0004Plus, null);
            kotlinx.coroutines.internal.O_0018.O_0001(o_0004Plus, objO_0002);
            o_0064.f4124O_0006.set(new p_0048.O_0005(o_0004Plus, objO_0002));
        }
        Object objO_00022 = kotlinx.coroutines.internal.O_0018.O_0002(o_0004Plus, null);
        try {
            try { return p_0047.O_0001.O_0028(o_0064, o_0064, function2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            kotlinx.coroutines.internal.O_0018.O_0001(o_0004Plus, objO_00022);
        }
    }
}
