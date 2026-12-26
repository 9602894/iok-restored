package kotlinx.coroutines;

import androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0055 implements O_0006, p_0081.O_0006 {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4059O_0008 = AtomicIntegerFieldUpdater.newUpdater(O_0005.class, "_decision");

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4060O_0010 = AtomicReferenceFieldUpdater.newUpdater(O_0005.class, Object.class, "_state");

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final kotlin.coroutines.O_0008 f4061O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final kotlin.coroutines.O_0004 f4062O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0032 f4063O_0009;
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    public O_0005(kotlin.coroutines.O_0008 o_0008) {
        super(1);
        this.f4061O_0006 = o_0008;
        this.f4062O_0005 = o_0008.getContext();
        this._decision = 0;
        this._state = O_0002.f4057O_0001;
    }

    public static void O_0016(ContextAwareKt$withContextAvailable$2$1 contextAwareKt$withContextAvailable$2$1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + contextAwareKt$withContextAvailable$2$1 + ", already has " + obj).toString());
    }

    @Override // kotlinx.coroutines.O_0055
    public final void O_0001(Object obj, CancellationException cancellationException) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof O_0044) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof O_0014) {
                return;
            }
            boolean z = obj2 instanceof O_0012;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4060O_0010;
            if (!z) {
                O_0012 o_0012 = new O_0012(obj2, (O_0084) null, (Function1) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, o_0012)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            O_0012 o_00122 = (O_0012) obj2;
            if (o_00122.f4071O_0005 != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            O_0012 o_0012O_0001 = O_0012.O_0001(o_00122, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, o_0012O_0001)) {
                    O_0084 o_0084 = o_00122.f4068O_0002;
                    if (o_0084 != null) {
                        O_0010(o_0084, cancellationException);
                    }
                    Function1 function1 = o_00122.f4069O_0003;
                    if (function1 != null) {
                        try {
                            function1.invoke(cancellationException);
                            return;
                        } catch (Throwable th) {
                            O_0026.O_0006(this.f4062O_0005, new O_0004("Exception in resume onCancellation handler for " + this, th));
                            return;
                        }
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // kotlinx.coroutines.O_0055
    public final kotlin.coroutines.O_0008 O_0002() {
        return this.f4061O_0006;
    }

    @Override // kotlinx.coroutines.O_0055
    public final Throwable O_0003(Object obj) {
        Throwable thO_0003 = super.O_0003(obj);
        if (thO_0003 != null) {
            return thO_0003;
        }
        return null;
    }

    @Override // kotlinx.coroutines.O_0055
    public final Object O_0006(Object obj) {
        return obj instanceof O_0012 ? ((O_0012) obj).f4067O_0001 : obj;
    }

    @Override // kotlinx.coroutines.O_0055
    public final Object O_0009() {
        return this._state;
    }

    public final void O_0008(ContextAwareKt$withContextAvailable$2$1 contextAwareKt$withContextAvailable$2$1, Throwable th) {
        try {
            contextAwareKt$withContextAvailable$2$1.invoke(th);
        } catch (Throwable th2) {
            O_0026.O_0006(this.f4062O_0005, new O_0004("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void O_0010(O_0084 o_0084, Throwable th) {
        try {
            o_0084.f4105O_0001.invoke(th);
        } catch (Throwable th2) {
            O_0026.O_0006(this.f4062O_0005, new O_0004("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void O_0007(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O_0032 o_0032;
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof O_0044)) {
                return;
            }
            boolean z = obj instanceof O_0084;
            O_0009 o_0009 = new O_0009(this, th, z);
            do {
                atomicReferenceFieldUpdater = f4060O_0010;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0009)) {
                    O_0084 o_0084 = z ? (O_0084) obj : null;
                    if (o_0084 != null) {
                        O_0010(o_0084, th);
                    }
                    if (!O_0015() && (o_0032 = this.f4063O_0009) != null) {
                        o_0032.dispose();
                        this.f4063O_0009 = O_0037.f4120O_0001;
                    }
                    O_0012(this.f4095O_0003);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void O_0012(int i) {
        do {
            int i2 = this._decision;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                kotlin.coroutines.O_0008 o_0008 = this.f4061O_0006;
                boolean z = i == 4;
                if (z || !(o_0008 instanceof kotlinx.coroutines.internal.O_0003) || O_0026.O_0009(i) != O_0026.O_0009(this.f4095O_0003)) {
                    O_0026.O_0007(this, o_0008, z);
                    return;
                }
                O_0018 o_0018 = ((kotlinx.coroutines.internal.O_0003) o_0008).f4132O_0006;
                kotlin.coroutines.O_0004 context = ((kotlinx.coroutines.internal.O_0003) o_0008).f4133O_0005.getContext();
                if (o_0018.isDispatchNeeded(context)) {
                    o_0018.dispatch(context, this);
                    return;
                }
                O_0061 o_0061O_0001 = O_0094.O_0001();
                if (o_0061O_0001.f4100O_0001 >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
                    o_0061O_0001.O_0002(this);
                    return;
                }
                o_0061O_0001.O_0006(true);
                try {
                    O_0026.O_0007(this, this.f4061O_0006, true);
                    do {
                    } while (o_0061O_0001.O_0005());
                } catch (Throwable th) {
                    try {
                        O_0005(th, null);
                    } finally {
                        o_0061O_0001.O_0001();
                    }
                }
                return;
            }
        } while (!f4059O_0008.compareAndSet(this, 0, 2));
    }

    public final Object O_0014() throws Throwable {
        O_0037 o_0037;
        O_0051 o_0051;
        kotlinx.coroutines.internal.O_0003 o_0003;
        Throwable thO_0012;
        Throwable thO_00122;
        boolean zO_0015 = O_0015();
        do {
            int i = this._decision;
            o_0037 = O_0037.f4120O_0001;
            if (i != 0) {
                if (i != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zO_0015) {
                    kotlin.coroutines.O_0008 o_0008 = this.f4061O_0006;
                    o_0003 = o_0008 instanceof kotlinx.coroutines.internal.O_0003 ? (kotlinx.coroutines.internal.O_0003) o_0008 : null;
                    if (o_0003 != null && (thO_0012 = o_0003.O_0012(this)) != null) {
                        O_0032 o_0032 = this.f4063O_0009;
                        if (o_0032 != null) {
                            o_0032.dispose();
                            this.f4063O_0009 = o_0037;
                        }
                        O_0007(thO_0012);
                    }
                }
                Object obj = this._state;
                if (obj instanceof O_0014) {
                    throw ((O_0014) obj).f4073O_0001;
                }
                if (!O_0026.O_0009(this.f4095O_0003) || (o_0051 = (O_0051) this.f4062O_0005.get(O_0021.f4079O_0002)) == null || o_0051.isActive()) {
                    return O_0006(obj);
                }
                CancellationException cancellationExceptionO_0014 = ((O_0042) o_0051).O_0014();
                O_0001(obj, cancellationExceptionO_0014);
                throw cancellationExceptionO_0014;
            }
        } while (!f4059O_0008.compareAndSet(this, 0, 1));
        if (this.f4063O_0009 == null) {
            O_0004();
        }
        if (zO_0015) {
            kotlin.coroutines.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4061O_0006;
            o_0003 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 instanceof kotlinx.coroutines.internal.O_0003 ? (kotlinx.coroutines.internal.O_0003) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 : null;
            if (o_0003 != null && (thO_00122 = o_0003.O_0012(this)) != null) {
                O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001 = this.f4063O_0009;
                if (o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001 != null) {
                    o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001.dispose();
                    this.f4063O_0009 = o_0037;
                }
                O_0007(thO_00122);
            }
        }
        return kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
    }

    public final void O_0013() {
        O_0032 o_0032O_0004 = O_0004();
        if (o_0032O_0004 == null || (this._state instanceof O_0044)) {
            return;
        }
        o_0032O_0004.dispose();
        this.f4063O_0009 = O_0037.f4120O_0001;
    }

    public final O_0032 O_0004() {
        O_0051 o_0051 = (O_0051) this.f4062O_0005.get(O_0021.f4079O_0002);
        if (o_0051 == null) {
            return null;
        }
        O_0032 o_0032O_0005 = O_0026.O_0005(o_0051, true, new O_0008(this), 2);
        this.f4063O_0009 = o_0032O_0005;
        return o_0032O_0005;
    }

    public final void O_0011(ContextAwareKt$withContextAvailable$2$1 contextAwareKt$withContextAvailable$2$1) {
        O_0084 o_0084 = new O_0084(contextAwareKt$withContextAvailable$2$1);
        while (true) {
            Object obj = this._state;
            boolean z = obj instanceof O_0002;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4060O_0010;
            if (z) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0084)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof O_0084) {
                O_0016(contextAwareKt$withContextAvailable$2$1, obj);
                throw null;
            }
            if (obj instanceof O_0014) {
                O_0014 o_0014 = (O_0014) obj;
                o_0014.getClass();
                if (!O_0014.f4072O_0002.compareAndSet(o_0014, 0, 1)) {
                    O_0016(contextAwareKt$withContextAvailable$2$1, obj);
                    throw null;
                }
                if (obj instanceof O_0009) {
                    if (!(obj instanceof O_0014)) {
                        o_0014 = null;
                    }
                    O_0008(contextAwareKt$withContextAvailable$2$1, o_0014 != null ? o_0014.f4073O_0001 : null);
                    return;
                }
                return;
            }
            if (!(obj instanceof O_0012)) {
                O_0012 o_0012 = new O_0012(obj, o_0084, (Function1) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0012)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            O_0012 o_00122 = (O_0012) obj;
            if (o_00122.f4068O_0002 != null) {
                O_0016(contextAwareKt$withContextAvailable$2$1, obj);
                throw null;
            }
            Throwable th = o_00122.f4071O_0005;
            if (th != null) {
                O_0008(contextAwareKt$withContextAvailable$2$1, th);
                return;
            }
            O_0012 o_0012O_0001 = O_0012.O_0001(o_00122, o_0084, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, o_0012O_0001)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean O_0015() {
        return this.f4095O_0003 == 2 && ((kotlinx.coroutines.internal.O_0003) this.f4061O_0006).O_0008();
    }

    @Override // p_0081.O_0006
    public final p_0081.O_0006 getCallerFrame() {
        kotlin.coroutines.O_0008 o_0008 = this.f4061O_0006;
        if (o_0008 instanceof p_0081.O_0006) {
            return (p_0081.O_0006) o_0008;
        }
        return null;
    }

    @Override // kotlin.coroutines.O_0008
    public final kotlin.coroutines.O_0004 getContext() {
        return this.f4062O_0005;
    }

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) {
        Object o_0012;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        O_0032 o_0032;
        Throwable thM4exceptionOrNullimpl = p_0048.O_0010.m4exceptionOrNullimpl(obj);
        if (thM4exceptionOrNullimpl != null) {
            obj = new O_0014(thM4exceptionOrNullimpl, false);
        }
        int i = this.f4095O_0003;
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof O_0044)) {
                if (obj2 instanceof O_0009) {
                    O_0009 o_0009 = (O_0009) obj2;
                    o_0009.getClass();
                    if (O_0009.f4064O_0003.compareAndSet(o_0009, 0, 1)) {
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            O_0044 o_0044 = (O_0044) obj2;
            if (!(obj instanceof O_0014) && O_0026.O_0009(i) && (o_0044 instanceof O_0084)) {
                o_0012 = new O_0012(obj, o_0044 instanceof O_0084 ? (O_0084) o_0044 : null, (Function1) null, (CancellationException) null, 16);
            } else {
                o_0012 = obj;
            }
            do {
                atomicReferenceFieldUpdater = f4060O_0010;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, o_0012)) {
                    if (!O_0015() && (o_0032 = this.f4063O_0009) != null) {
                        o_0032.dispose();
                        this.f4063O_0009 = O_0037.f4120O_0001;
                    }
                    O_0012(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(O_0026.O_0012(this.f4061O_0006));
        sb.append("){");
        Object obj = this._state;
        if (obj instanceof O_0044) {
            str = "Active";
        } else {
            str = obj instanceof O_0009 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(O_0026.O_0003(this));
        return sb.toString();
    }
}
