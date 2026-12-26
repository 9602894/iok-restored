package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public class O_0042 implements O_0051, O_0023 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4118O_0001 = AtomicReferenceFieldUpdater.newUpdater(O_0042.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public O_0042(boolean z) {
        this._state = z ? O_0026.f4090O_0010 : O_0026.f4089O_0008;
        this._parentHandle = null;
    }

    public static O_0007 O_0020(kotlinx.coroutines.internal.O_0009 o_0009) {
        while (o_0009.O_0010()) {
            o_0009 = o_0009.O_0008();
        }
        while (true) {
            o_0009 = o_0009.O_0009();
            if (!o_0009.O_0010()) {
                if (o_0009 instanceof O_0007) {
                    return (O_0007) o_0009;
                }
                if (o_0009 instanceof O_0060) {
                    return null;
                }
            }
        }
    }

    public static String O_0028(Object obj) {
        if (!(obj instanceof O_0063)) {
            if (obj instanceof O_0057) {
                return ((O_0057) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof O_0014 ? "Cancelled" : "Completed";
        }
        O_0063 o_0063 = (O_0063) obj;
        if (o_0063.O_0006()) {
            return "Cancelling";
        }
        return o_0063.O_0005() ? "Completing" : "Active";
    }

    public final boolean O_0001(O_0057 o_0057, O_0060 o_0060, O_0073 o_0073) {
        char c;
        O_0039 o_0039 = new O_0039(o_0073, this, o_0057);
        do {
            kotlinx.coroutines.internal.O_0009 o_0009O_0008 = o_0060.O_0008();
            kotlinx.coroutines.internal.O_0009.f4141O_0002.lazySet(o_0073, o_0009O_0008);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.O_0009.f4140O_0001;
            atomicReferenceFieldUpdater.lazySet(o_0073, o_0060);
            o_0039.f4115O_0003 = o_0060;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(o_0009O_0008, o_0060, o_0039)) {
                    if (o_0039.O_0001(o_0009O_0008) != null) {
                        c = 2;
                        break;
                    }
                    c = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(o_0009O_0008) != o_0060) {
                    c = 0;
                    break;
                }
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    public void O_0002(Object obj) {
    }

    public void O_0003(Object obj) {
        O_0002(obj);
    }

    public final boolean O_0006(Object obj) {
        p_0008.O_0002 o_0002 = null;
        Object objO_0029 = O_0026.f4084O_0002;
        if (this instanceof O_0089) {
            do {
                Object objO_0016 = O_0016();
                if (!(objO_0016 instanceof O_0057) || ((objO_0016 instanceof O_0063) && ((O_0063) objO_0016).O_0005())) {
                    objO_0029 = O_0026.f4084O_0002;
                    break;
                }
                objO_0029 = O_0029(objO_0016, new O_0014(O_0007(obj), false));
            } while (objO_0029 == O_0026.f4086O_0006);
            if (objO_0029 == O_0026.f4085O_0003) {
                return true;
            }
        }
        if (objO_0029 == O_0026.f4084O_0002) {
            Throwable thO_0007 = null;
            loop1: while (true) {
                Object objO00000OOoOOO00O00o0ooooooooO000ooooO0001 = O_0016();
                if (objO00000OOoOOO00O00o0ooooooooO000ooooO0001 instanceof O_0063) {
                    synchronized (objO00000OOoOOO00O00o0ooooooooO000ooooO0001) {
                        try {
                            if (((O_0063) objO00000OOoOOO00O00o0ooooooooO000ooooO0001).O_0009()) {
                                o_0002 = O_0026.f4087O_0005;
                            } else {
                                boolean zO_0006 = ((O_0063) objO00000OOoOOO00O00o0ooooooooO000ooooO0001).O_0006();
                                if (thO_0007 == null) {
                                    thO_0007 = O_0007(obj);
                                }
                                ((O_0063) objO00000OOoOOO00O00o0ooooooooO000ooooO0001).O_0001(thO_0007);
                                Throwable thO_0003 = zO_0006 ? null : ((O_0063) objO00000OOoOOO00O00o0ooooooooO000ooooO0001).O_0003();
                                if (thO_0003 != null) {
                                    O_0025(((O_0063) objO00000OOoOOO00O00o0ooooooooO000ooooO0001).f4113O_0001, thO_0003);
                                }
                                o_0002 = O_0026.f4084O_0002;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objO00000OOoOOO00O00o0ooooooooO000ooooO0001 instanceof O_0057) {
                    if (thO_0007 == null) {
                        thO_0007 = O_0007(obj);
                    }
                    O_0057 o_0057 = (O_0057) objO00000OOoOOO00O00o0ooooooooO000ooooO0001;
                    if (o_0057.isActive()) {
                        O_0060 o_0060O_0011 = O_0011(o_0057);
                        if (o_0060O_0011 == null) {
                            continue;
                        } else {
                            O_0063 o_0063 = new O_0063(o_0060O_0011, thO_0007);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4118O_0001;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, o_0057, o_0063)) {
                                    O_0025(o_0060O_0011, thO_0007);
                                    o_0002 = O_0026.f4084O_0002;
                                } else if (atomicReferenceFieldUpdater.get(this) != o_0057) {
                                }
                            }
                        }
                    } else {
                        Object objO_00292 = O_0029(objO00000OOoOOO00O00o0ooooooooO000ooooO0001, new O_0014(thO_0007, false));
                        if (objO_00292 == O_0026.f4084O_0002) {
                            throw new IllegalStateException(("Cannot happen in " + objO00000OOoOOO00O00o0ooooooooO000ooooO0001).toString());
                        }
                        if (objO_00292 != O_0026.f4086O_0006) {
                            objO_0029 = objO_00292;
                            break;
                        }
                    }
                } else {
                    o_0002 = O_0026.f4087O_0005;
                }
                objO_0029 = o_0002;
                break;
            }
        }
        if (objO_0029 != O_0026.f4084O_0002 && objO_0029 != O_0026.f4085O_0003) {
            if (objO_0029 == O_0026.f4087O_0005) {
                return false;
            }
            O_0002(objO_0029);
        }
        return true;
    }

    public final boolean O_0005(Throwable th) {
        if (O_0021()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        O_0010 o_0010 = (O_0010) this._parentHandle;
        if (o_0010 == null || o_0010 == O_0037.f4120O_0001) {
            return z;
        }
        return o_0010.O_0001(th) || z;
    }

    public String O_0009() {
        return "Job was cancelled";
    }

    public boolean O_0008(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return O_0006(th) && O_0004();
    }

    public final void O_0010(O_0057 o_0057, Object obj) {
        O_0010 o_0010 = (O_0010) this._parentHandle;
        if (o_0010 != null) {
            o_0010.dispose();
            this._parentHandle = O_0037.f4120O_0001;
        }
        O_0004 o_0004 = null;
        O_0014 o_0014 = obj instanceof O_0014 ? (O_0014) obj : null;
        Throwable th = o_0014 != null ? o_0014.f4073O_0001 : null;
        if (o_0057 instanceof O_0073) {
            try {
                ((O_0073) o_0057).O_0014(th);
                return;
            } catch (Throwable th2) {
                O_0022(new O_0004("Exception in completion handler " + o_0057 + " for " + this, th2));
                return;
            }
        }
        O_0060 o_0060O_0002 = o_0057.O_0002();
        if (o_0060O_0002 != null) {
            for (kotlinx.coroutines.internal.O_0009 O_00092 = (kotlinx.coroutines.internal.O_0009) o_0060O_0002.O_0005(); !kotlin.jvm.internal.O_0007.O_0001(O_00092, o_0060O_0002); O_00092 = O_00092.O_0009()) {
                if (O_00092 instanceof O_0073) {
                    O_0073 o_0073 = (O_0073) O_00092;
                    try {
                        o_0073.O_0014(th);
                    } catch (Throwable th3) {
                        if (o_0004 != null) {
                            p_0050.O_0003.O_0001(o_0004, th3);
                        } else {
                            o_0004 = new O_0004("Exception in completion handler " + o_0073 + " for " + this, th3);
                        }
                    }
                }
            }
            if (o_0004 != null) {
                O_0022(o_0004);
            }
        }
    }

    public final Throwable O_0007(Object obj) {
        Throwable thO_0003;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        O_0042 o_0042 = (O_0042) ((O_0023) obj);
        Object objO_0016 = o_0042.O_0016();
        if (objO_0016 instanceof O_0063) {
            thO_0003 = ((O_0063) objO_0016).O_0003();
        } else if (objO_0016 instanceof O_0014) {
            thO_0003 = ((O_0014) objO_0016).f4073O_0001;
        } else {
            if (objO_0016 instanceof O_0057) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objO_0016).toString());
            }
            thO_0003 = null;
        }
        CancellationException o_0071 = thO_0003 instanceof CancellationException ? (CancellationException) thO_0003 : null;
        if (o_0071 == null) {
            o_0071 = new O_0071("Parent job is ".concat(O_0028(objO_0016)), thO_0003, o_0042);
        }
        return o_0071;
    }

    public final Object O_0012(O_0063 o_0063, Object obj) {
        Throwable thO_0013;
        O_0014 o_0014 = obj instanceof O_0014 ? (O_0014) obj : null;
        Throwable th = o_0014 != null ? o_0014.f4073O_0001 : null;
        synchronized (o_0063) {
            o_0063.O_0006();
            ArrayList<Throwable> arrayListO_0008 = o_0063.O_0008(th);
            thO_0013 = O_0013(o_0063, arrayListO_0008);
            if (thO_0013 != null && arrayListO_0008.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListO_0008.size()));
                for (Throwable th2 : arrayListO_0008) {
                    if (th2 != thO_0013 && th2 != thO_0013 && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p_0050.O_0003.O_0001(thO_0013, th2);
                    }
                }
            }
        }
        if (thO_0013 != null && thO_0013 != th) {
            obj = new O_0014(thO_0013, false);
        }
        if (thO_0013 != null && (O_0005(thO_0013) || O_0017(thO_0013))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            O_0014.f4072O_0002.compareAndSet((O_0014) obj, 0, 1);
        }
        O_0031(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4118O_0001;
        Object o_0070 = obj instanceof O_0057 ? new O_0070((O_0057) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, o_0063, o_0070) && atomicReferenceFieldUpdater.get(this) == o_0063) {
        }
        O_0010(o_0063, obj);
        return obj;
    }

    public final CancellationException O_0014() {
        CancellationException cancellationException;
        Object objO_0016 = O_0016();
        if (!(objO_0016 instanceof O_0063)) {
            if (objO_0016 instanceof O_0057) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objO_0016 instanceof O_0014)) {
                return new O_0071(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((O_0014) objO_0016).f4073O_0001;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new O_0071(O_0009(), th, this) : cancellationException;
        }
        Throwable thO_0003 = ((O_0063) objO_0016).O_0003();
        if (thO_0003 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thO_0003 instanceof CancellationException ? (CancellationException) thO_0003 : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = O_0009();
        }
        return new O_0071(strConcat, thO_0003, this);
    }

    public final Throwable O_0013(O_0063 o_0063, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (o_0063.O_0006()) {
                return new O_0071(O_0009(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof O_0069) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof O_0069)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean O_0004() {
        return true;
    }

    public final O_0060 O_0011(O_0057 o_0057) {
        O_0060 o_0060O_0002 = o_0057.O_0002();
        if (o_0060O_0002 != null) {
            return o_0060O_0002;
        }
        if (o_0057 instanceof O_0035) {
            return new O_0060();
        }
        if (o_0057 instanceof O_0073) {
            O_0026((O_0073) o_0057);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + o_0057).toString());
    }

    public final O_0010 O_0015() {
        return (O_0010) this._parentHandle;
    }

    public final Object O_0016() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.O_0014)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.O_0014) obj).O_0001(this);
        }
    }

    public boolean O_0017(Throwable th) {
        return false;
    }

    public final void O_0018(O_0051 o_0051) {
        byte b;
        O_0037 o_0037 = O_0037.f4120O_0001;
        if (o_0051 == null) {
            this._parentHandle = o_0037;
            return;
        }
        O_0042 o_0042 = (O_0042) o_0051;
        do {
            Object objO_0016 = o_0042.O_0016();
            boolean z = objO_0016 instanceof O_0035;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4118O_0001;
            b = 0;
            if (z) {
                if (!((O_0035) objO_0016).f4098O_0001) {
                    O_0035 o_0035 = O_0026.f4090O_0010;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(o_0042, objO_0016, o_0035)) {
                            o_0042.O_0040();
                            b = 1;
                        } else if (atomicReferenceFieldUpdater.get(o_0042) != objO_0016) {
                            b = -1;
                        }
                    }
                }
            } else if (objO_0016 instanceof O_0086) {
                O_0060 o_0060 = ((O_0086) objO_0016).f4103O_0001;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(o_0042, objO_0016, o_0060)) {
                        o_0042.O_0040();
                        b = 1;
                    } else if (atomicReferenceFieldUpdater.get(o_0042) != objO_0016) {
                        b = -1;
                    }
                }
            }
            if (b == 0) {
                break;
            }
        } while (b != 1);
        O_0010 o_0010 = (O_0010) O_0026.O_0005(o_0042, true, new O_0007(this), 2);
        this._parentHandle = o_0010;
        if (O_0016() instanceof O_0057) {
            return;
        }
        o_0010.dispose();
        this._parentHandle = o_0037;
    }

    public boolean O_0021() {
        return false;
    }

    public final Object O_0019(Object obj) {
        Object objO_0029;
        do {
            objO_0029 = O_0029(O_0016(), obj);
            if (objO_0029 == O_0026.f4084O_0002) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                O_0014 o_0014 = obj instanceof O_0014 ? (O_0014) obj : null;
                throw new IllegalStateException(str, o_0014 != null ? o_0014.f4073O_0001 : null);
            }
        } while (objO_0029 == O_0026.f4086O_0006);
        return objO_0029;
    }

    public final void O_0025(O_0060 o_0060, Throwable th) {
        O_0004 o_0004 = null;
        for (kotlinx.coroutines.internal.O_0009 O_00092 = (kotlinx.coroutines.internal.O_0009) o_0060.O_0005(); !kotlin.jvm.internal.O_0007.O_0001(O_00092, o_0060); O_00092 = O_00092.O_0009()) {
            if (O_00092 instanceof O_0033) {
                O_0073 o_0073 = (O_0073) O_00092;
                try {
                    o_0073.O_0014(th);
                } catch (Throwable th2) {
                    if (o_0004 != null) {
                        p_0050.O_0003.O_0001(o_0004, th2);
                    } else {
                        o_0004 = new O_0004("Exception in completion handler " + o_0073 + " for " + this, th2);
                    }
                }
            }
        }
        if (o_0004 != null) {
            O_0022(o_0004);
        }
        O_0005(th);
    }

    public void O_0031(Object obj) {
    }

    public void O_0040() {
    }

    public final void O_0026(O_0073 o_0073) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O_0060 o_0060 = new O_0060();
        o_0073.getClass();
        kotlinx.coroutines.internal.O_0009.f4141O_0002.lazySet(o_0060, o_0073);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.O_0009.f4140O_0001;
        atomicReferenceFieldUpdater2.lazySet(o_0060, o_0073);
        loop0: while (o_0073.O_0005() == o_0073) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(o_0073, o_0073, o_0060)) {
                    o_0060.O_0006(o_0073);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(o_0073) == o_0073);
        }
        kotlinx.coroutines.internal.O_0009 O_00092 = o_0073.O_0009();
        do {
            atomicReferenceFieldUpdater = f4118O_0001;
            if (atomicReferenceFieldUpdater.compareAndSet(this, o_0073, O_00092)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == o_0073);
    }

    public final Object O_0029(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof O_0057)) {
            return O_0026.f4084O_0002;
        }
        if (((obj instanceof O_0035) || (obj instanceof O_0073)) && !(obj instanceof O_0007) && !(obj2 instanceof O_0014)) {
            O_0057 o_0057 = (O_0057) obj;
            Object o_0070 = obj2 instanceof O_0057 ? new O_0070((O_0057) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f4118O_0001;
                if (atomicReferenceFieldUpdater.compareAndSet(this, o_0057, o_0070)) {
                    O_0031(obj2);
                    O_0010(o_0057, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == o_0057);
            return O_0026.f4086O_0006;
        }
        O_0057 o_00572 = (O_0057) obj;
        O_0060 o_0060O_0011 = O_0011(o_00572);
        if (o_0060O_0011 == null) {
            return O_0026.f4086O_0006;
        }
        O_0007 o_0007O_0020 = null;
        O_0063 o_0063 = o_00572 instanceof O_0063 ? (O_0063) o_00572 : null;
        if (o_0063 == null) {
            o_0063 = new O_0063(o_0060O_0011, null);
        }
        kotlin.jvm.internal.O_0017 o_0017 = new kotlin.jvm.internal.O_0017();
        synchronized (o_0063) {
            if (o_0063.O_0005()) {
                return O_0026.f4084O_0002;
            }
            o_0063.O_0010();
            if (o_0063 != o_00572) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4118O_0001;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, o_00572, o_0063)) {
                    if (atomicReferenceFieldUpdater2.get(this) != o_00572) {
                        return O_0026.f4086O_0006;
                    }
                }
            }
            boolean zO_0006 = o_0063.O_0006();
            O_0014 o_0014 = obj2 instanceof O_0014 ? (O_0014) obj2 : null;
            if (o_0014 != null) {
                o_0063.O_0001(o_0014.f4073O_0001);
            }
            Throwable thO_0003 = o_0063.O_0003();
            if (zO_0006) {
                thO_0003 = null;
            }
            o_0017.element = thO_0003;
            if (thO_0003 != null) {
                O_0025(o_0060O_0011, thO_0003);
            }
            O_0007 o_0007 = o_00572 instanceof O_0007 ? (O_0007) o_00572 : null;
            if (o_0007 == null) {
                O_0060 o_0060O_0002 = o_00572.O_0002();
                if (o_0060O_0002 != null) {
                    o_0007O_0020 = O_0020(o_0060O_0002);
                }
            } else {
                o_0007O_0020 = o_0007;
            }
            if (o_0007O_0020 != null) {
                while (O_0026.O_0005(o_0007O_0020.f4066O_0005, false, new O_0076(this, o_0063, o_0007O_0020, obj2), 1) == O_0037.f4120O_0001) {
                    o_0007O_0020 = O_0020(o_0007O_0020);
                    if (o_0007O_0020 == null) {
                    }
                }
                return O_0026.f4085O_0003;
            }
            return O_0012(o_0063, obj2);
        }
    }

    @Override // kotlin.coroutines.O_0004
    public final <R> R fold(R obj, Function2<? super R, ? super kotlin.coroutines.O_0012, ? extends R> operation) {
        kotlin.jvm.internal.O_0007.O_0005(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.O_0004
    public final <E extends kotlin.coroutines.O_0012> E get(kotlin.coroutines.O_0014 o_0014) {
        return (E) com.bumptech.glide.O_0003.O_0009(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0012
    public final kotlin.coroutines.O_0014 getKey() {
        return O_0021.f4079O_0002;
    }

    @Override // kotlinx.coroutines.O_0051
    public boolean isActive() {
        Object objO_0016 = O_0016();
        return (objO_0016 instanceof O_0057) && ((O_0057) objO_0016).isActive();
    }

    @Override // kotlin.coroutines.O_0004
    public final kotlin.coroutines.O_0004 minusKey(kotlin.coroutines.O_0014 o_0014) {
        return com.bumptech.glide.O_0003.O_0015(this, o_0014);
    }

    @Override // kotlin.coroutines.O_0004
    public final kotlin.coroutines.O_0004 plus(kotlin.coroutines.O_0004 context) {
        kotlin.jvm.internal.O_0007.O_0005(context, "context");
        return context == kotlin.coroutines.O_0011.INSTANCE ? this : (kotlin.coroutines.O_0004) context.fold(this, kotlin.coroutines.O_0013.INSTANCE);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + O_0028(O_0016()) + '}');
        sb.append('@');
        sb.append(O_0026.O_0003(this));
        return sb.toString();
    }

    public void O_0022(O_0004 o_0004) {
        throw o_0004;
    }
}
