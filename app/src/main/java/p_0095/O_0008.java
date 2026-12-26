package p_0095;

import p_0087.O_0004;
import p_0087.O_0017;
import org.eclipse.jetty.util.O_0010;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0008 extends O_0009 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final ThreadLocal f1980O_0010 = new ThreadLocal();

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0008 f1981O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0008 f1982O_0008;

    @Override // p_0095.O_0009, p_0087.O_0004
    public final void O_0006(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        if (this.f1981O_0009 == null) {
            try { O_0017(str, o_0017, o_0002, o_0003); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        } else {
            O_0016(str, o_0017, o_0002, o_0003);
        }
    }

    public abstract void O_0016(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003);

    public abstract void O_0017(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) throws Throwable;

    public final void O_0022(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        O_0008 o_0008 = this.f1982O_0008;
        if (o_0008 != null && o_0008 == this.f1979O_0005) {
            o_0008.O_0016(str, o_0017, o_0002, o_0003);
            return;
        }
        O_0004 o_0004 = this.f1979O_0005;
        if (o_0004 != null) {
            o_0004.O_0006(str, o_0017, o_0002, o_0003);
        }
    }

    @Override // p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStart() throws Exception {
        try {
            doStartImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Exception e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void doStartImpl() throws Throwable {
        ThreadLocal threadLocal = f1980O_0010;
        try {
            O_0008 o_0008 = (O_0008) threadLocal.get();
            this.f1981O_0009 = o_0008;
            if (o_0008 == null) {
                threadLocal.set(this);
            }
            super.doStart();
            Object objO_0011 = O_0011(null, O_0008.class);
            this.f1982O_0008 = (O_0008) (objO_0011 == null ? null : (O_0004) O_0010.get(objO_0011, 0));
        } finally {
            if (this.f1981O_0009 == null) {
                threadLocal.set(null);
            }
        }
    }
}
