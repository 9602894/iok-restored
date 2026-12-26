package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0055;
import kotlinx.coroutines.O_0032;
import kotlinx.coroutines.O_0061;
import kotlinx.coroutines.O_0037;
import kotlinx.coroutines.O_0094;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends O_0055 implements p_0081.O_0006, kotlin.coroutines.O_0008 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4131O_0010 = AtomicReferenceFieldUpdater.newUpdater(O_0003.class, Object.class, "_reusableCancellableContinuation");

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final kotlinx.coroutines.O_0018 f4132O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final kotlin.coroutines.O_0008 f4133O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public Object f4134O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final Object f4135O_0008;
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    public O_0003(kotlinx.coroutines.O_0018 o_0018, kotlin.coroutines.O_0008 o_0008) {
        super(-1);
        this.f4132O_0006 = o_0018;
        this.f4133O_0005 = o_0008;
        this.f4134O_0009 = O_0001.f4127O_0002;
        Object objFold = o_0008.getContext().fold(0, O_0018.f4157O_0002);
        kotlin.jvm.internal.O_0007.O_0002(objFold);
        this.f4135O_0008 = objFold;
        this._reusableCancellableContinuation = null;
    }

    @Override // kotlinx.coroutines.O_0055
    public final void O_0001(Object obj, CancellationException cancellationException) {
        if (obj instanceof kotlinx.coroutines.O_0013) {
            ((kotlinx.coroutines.O_0013) obj).f4075O_0002.invoke(cancellationException);
        }
    }

    @Override // kotlinx.coroutines.O_0055
    public final kotlin.coroutines.O_0008 O_0002() {
        return this;
    }

    @Override // kotlinx.coroutines.O_0055
    public final Object O_0009() {
        Object obj = this.f4134O_0009;
        this.f4134O_0009 = O_0001.f4127O_0002;
        return obj;
    }

    public final boolean O_0008() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean O_0010(CancellationException cancellationException) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            p_0008.O_0002 o_0002 = O_0001.f4128O_0003;
            boolean zO_0001 = kotlin.jvm.internal.O_0007.O_0001(obj, o_0002);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4131O_0010;
            if (zO_0001) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, o_0002, cancellationException)) {
                    if (atomicReferenceFieldUpdater.get(this) != o_0002) {
                    }
                }
                return true;
            }
            if (obj instanceof Throwable) {
                return true;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return false;
        }
    }

    public final void O_0007() {
        O_0032 o_0032;
        Object obj = this._reusableCancellableContinuation;
        kotlinx.coroutines.O_0005 o_0005 = obj instanceof kotlinx.coroutines.O_0005 ? (kotlinx.coroutines.O_0005) obj : null;
        if (o_0005 == null || (o_0032 = o_0005.f4063O_0009) == null) {
            return;
        }
        o_0032.dispose();
        o_0005.f4063O_0009 = O_0037.f4120O_0001;
    }

    public final Throwable O_0012(kotlinx.coroutines.O_0005 o_0005) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            p_0008.O_0002 o_0002 = O_0001.f4128O_0003;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4131O_0010;
            if (obj == o_0002) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, o_0002, o_0005)) {
                    if (atomicReferenceFieldUpdater.get(this) != o_0002) {
                    }
                }
                return null;
            }
            if (!(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            return (Throwable) obj;
        }
    }

    @Override // p_0081.O_0006
    public final p_0081.O_0006 getCallerFrame() {
        kotlin.coroutines.O_0008 o_0008 = this.f4133O_0005;
        if (o_0008 instanceof p_0081.O_0006) {
            return (p_0081.O_0006) o_0008;
        }
        return null;
    }

    @Override // kotlin.coroutines.O_0008
    public final kotlin.coroutines.O_0004 getContext() {
        return this.f4133O_0005.getContext();
    }

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) {
        kotlin.coroutines.O_0008 o_0008 = this.f4133O_0005;
        kotlin.coroutines.O_0004 context = o_0008.getContext();
        Throwable thM4exceptionOrNullimpl = p_0048.O_0010.m4exceptionOrNullimpl(obj);
        Object o_0014 = thM4exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.O_0014(thM4exceptionOrNullimpl, false);
        kotlinx.coroutines.O_0018 o_0018 = this.f4132O_0006;
        if (o_0018.isDispatchNeeded(context)) {
            this.f4134O_0009 = o_0014;
            this.f4095O_0003 = 0;
            o_0018.dispatch(context, this);
            return;
        }
        O_0061 o_0061O_0001 = O_0094.O_0001();
        if (o_0061O_0001.f4100O_0001 >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            this.f4134O_0009 = o_0014;
            this.f4095O_0003 = 0;
            o_0061O_0001.O_0002(this);
            return;
        }
        o_0061O_0001.O_0006(true);
        try {
            kotlin.coroutines.O_0004 context2 = o_0008.getContext();
            Object objO_0002 = O_0018.O_0002(context2, this.f4135O_0008);
            try {
                o_0008.resumeWith(obj);
                O_0018.O_0001(context2, objO_0002);
                while (o_0061O_0001.O_0005()) {
                }
            } catch (Throwable th) {
                O_0018.O_0001(context2, objO_0002);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                O_0005(th2, null);
            } finally {
                o_0061O_0001.O_0001();
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f4132O_0006 + ", " + O_0026.O_0012(this.f4133O_0005) + ']';
    }
}
