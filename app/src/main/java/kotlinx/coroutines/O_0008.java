package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends O_0033 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0005 f4065O_0005;

    public O_0008(O_0005 o_0005) {
        this.f4065O_0005 = o_0005;
    }

    @Override // kotlinx.coroutines.O_0073
    public final void O_0014(Throwable th) {
        O_0032 o_0032;
        O_0042 o_0042O_0012 = O_0012();
        O_0005 o_0005 = this.f4065O_0005;
        o_0005.getClass();
        CancellationException cancellationExceptionO_0014 = o_0042O_0012.O_0014();
        if (!o_0005.O_0015() ? false : ((kotlinx.coroutines.internal.O_0003) o_0005.f4061O_0006).O_0010(cancellationExceptionO_0014)) {
            return;
        }
        o_0005.O_0007(cancellationExceptionO_0014);
        if (o_0005.O_0015() || (o_0032 = o_0005.f4063O_0009) == null) {
            return;
        }
        o_0032.dispose();
        o_0005.f4063O_0009 = O_0037.f4120O_0001;
    }

}
