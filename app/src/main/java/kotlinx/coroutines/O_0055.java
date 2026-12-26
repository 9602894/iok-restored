package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0055 extends kotlinx.coroutines.scheduling.O_0012 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4095O_0003;

    public O_0055(int i) {
        super(0L, kotlinx.coroutines.scheduling.O_0004.f4196O_0009);
        this.f4095O_0003 = i;
    }

    public abstract void O_0001(Object obj, CancellationException cancellationException);

    public abstract kotlin.coroutines.O_0008 O_0002();

    public Throwable O_0003(Object obj) {
        O_0014 o_0014 = obj instanceof O_0014 ? (O_0014) obj : null;
        if (o_0014 != null) {
            return o_0014.f4073O_0001;
        }
        return null;
    }

    public Object O_0006(Object obj) {
        return obj;
    }

    public final void O_0005(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            p_0050.O_0003.O_0001(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.O_0007.O_0002(th);
        O_0026.O_0006(O_0002().getContext(), new O_0040("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object O_0009();

    @Override // java.lang.Runnable
    public final void run() {
        Object objM1constructorimpl;
        Object objM1constructorimpl2;
        p_0048.O_0013 o_0013 = p_0048.O_0013.f1681O_0001;
        kotlinx.coroutines.scheduling.O_0014 o_0014 = this.f4188O_0002;
        try {
            kotlinx.coroutines.internal.O_0003 o_0003 = (kotlinx.coroutines.internal.O_0003) O_0002();
            kotlin.coroutines.O_0008 o_0008 = o_0003.f4133O_0005;
            Object obj = o_0003.f4135O_0008;
            kotlin.coroutines.O_0004 context = o_0008.getContext();
            Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(context, obj);
            O_0064 o_0064O_0014 = objO_0002 != kotlinx.coroutines.internal.O_0018.f4156O_0001 ? O_0026.O_0014(o_0008, context, objO_0002) : null;
            try {
                kotlin.coroutines.O_0004 context2 = o_0008.getContext();
                Object objO_0009 = O_0009();
                Throwable thO_0003 = O_0003(objO_0009);
                O_0051 o_0051 = (thO_0003 == null && O_0026.O_0009(this.f4095O_0003)) ? (O_0051) context2.get(O_0021.f4079O_0002) : null;
                if (o_0051 != null && !o_0051.isActive()) {
                    CancellationException cancellationExceptionO_0014 = ((O_0042) o_0051).O_0014();
                    O_0001(objO_0009, cancellationExceptionO_0014);
                    o_0008.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(cancellationExceptionO_0014)));
                } else if (thO_0003 != null) {
                    o_0008.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(thO_0003)));
                } else {
                    o_0008.resumeWith(p_0048.O_0010.m1constructorimpl(O_0006(objO_0009)));
                }
                if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                    kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                }
                try {
                    o_0014.getClass();
                    objM1constructorimpl2 = p_0048.O_0010.m1constructorimpl(o_0013);
                } catch (Throwable th) {
                    objM1constructorimpl2 = p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th));
                }
                O_0005(null, p_0048.O_0010.m4exceptionOrNullimpl(objM1constructorimpl2));
            } catch (Throwable th2) {
                if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                    kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                o_0014.getClass();
                objM1constructorimpl = p_0048.O_0010.m1constructorimpl(o_0013);
            } catch (Throwable th4) {
                objM1constructorimpl = p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th4));
            }
            O_0005(th3, p_0048.O_0010.m4exceptionOrNullimpl(objM1constructorimpl));
        }
    }
}
