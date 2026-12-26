package p_0095;

import p_0087.O_0004;
import p_0087.O_0011;
import p_0087.O_0017;
import p_0087.O_0021;
import org.eclipse.jetty.util.O_0010;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 extends O_0002 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public O_0004 f1979O_0005;

    @Override // p_0087.O_0004
    public void O_0001(O_0021 o_0021) {
        O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = this.f1962O_0003;
        if (o_0021 == o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1) {
            return;
        }
        if (isStarted()) {
            throw new IllegalStateException(org.eclipse.jetty.util.component.O_0001.STARTED);
        }
        O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2 = this.f1962O_0003;
        if (o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2 != null && o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2 != o_0021) {
            o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2.f1941O_0009.O_0006();
        }
        this.f1962O_0003 = o_0021;
        if (o_0021 != null && o_0021 != o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2) {
            o_0021.f1941O_0009.O_0002();
        }
        O_0004 o_0004 = this.f1979O_0005;
        if (o_0004 != null) {
            o_0004.O_0001(o_0021);
        }
        if (o_0021 == null || o_0021 == o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1) {
            return;
        }
        O_0004 o_00042 = this.f1979O_0005;
        org.eclipse.jetty.util.component.O_0006 o_0006 = o_0021.f1941O_0009;
        o_0006.getClass();
        if (o_00042 == null || o_00042.equals(null)) {
            return;
        }
        o_0006.O_0001(this, o_00042, "handler");
    }

    @Override // p_0087.O_0004
    public void O_0006(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        if (this.f1979O_0005 == null || !isStarted()) {
            return;
        }
        this.f1979O_0005.O_0006(str, o_0017, o_0002, o_0003);
    }

    @Override // p_0095.O_0002
    public final Object O_0011(Object obj, Class cls) {
        O_0004 o_0004 = this.f1979O_0005;
        if (o_0004 == null) {
            return obj;
        }
        if (cls == null || cls.isAssignableFrom(o_0004.getClass())) {
            obj = O_0010.add(obj, o_0004);
        }
        if (o_0004 instanceof O_0002) {
            return ((O_0002) o_0004).O_0011(obj, cls);
        }
        if (!(o_0004 instanceof O_0011)) {
            return obj;
        }
        O_0002 o_0002 = (O_0002) ((O_0011) o_0004);
        return O_0010.addArray(obj, cls == null ? (O_0004[]) O_0010.toArray(o_0002.O_0011(null, null), O_0004.class) : (O_0004[]) O_0010.toArray(o_0002.O_0011(null, cls), cls));
    }

    public final void O_0015(O_0004 o_0004) {
        if (isStarted()) {
            throw new IllegalStateException(org.eclipse.jetty.util.component.O_0001.STARTED);
        }
        O_0004 o_00042 = this.f1979O_0005;
        this.f1979O_0005 = o_0004;
        if (o_0004 != null) {
            o_0004.O_0001(this.f1962O_0003);
        }
        O_0021 o_0021 = this.f1962O_0003;
        if (o_0021 != null) {
            org.eclipse.jetty.util.component.O_0006 o_0006 = o_0021.f1941O_0009;
            o_0006.getClass();
            if (o_00042 != null && !o_00042.equals(o_0004)) {
                o_0006.O_0003(this, o_00042, "handler");
            }
            if (o_0004 == null || o_0004.equals(o_00042)) {
                return;
            }
            o_0006.O_0001(this, o_0004, "handler");
        }
    }

    @Override // p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0005
    public final void destroy() {
        if (!isStopped()) {
            throw new IllegalStateException("!STOPPED");
        }
        O_0004 o_0004 = this.f1979O_0005;
        if (o_0004 != null) {
            O_0015(null);
            ((O_0009) o_0004).destroy();
        }
        super.destroy();
    }

    @Override // p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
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
        org.eclipse.jetty.util.component.O_0008 o_0008 = this.f1979O_0005;
        if (o_0008 != null) {
            ((org.eclipse.jetty.util.component.O_0001) o_0008).start();
        }
        super.doStart();
    }

    @Override // p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStop() {
        org.eclipse.jetty.util.component.O_0008 o_0008 = this.f1979O_0005;
        if (o_0008 != null) {
            try { ((org.eclipse.jetty.util.component.O_0001) o_0008).stop(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        super.doStop();
    }
}
