package p_0095;

import p_0087.O_0004;
import p_0087.O_0021;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends org.eclipse.jetty.util.component.O_0003 implements O_0004 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final p_0034.O_0006 f1961O_0006;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0021 f1962O_0003;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1961O_0006 = p_0034.O_0003.O_0001(O_0001.class.getName());
    }

    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0005
    public void destroy() {
        if (!isStopped()) {
            throw new IllegalStateException("!STOPPED");
        }
        super.destroy();
        O_0021 o_0021 = this.f1962O_0003;
        if (o_0021 != null) {
            o_0021.f1941O_0009.O_0006();
        }
    }

    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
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
        ((p_0034.O_0005) f1961O_0006).O_0006("starting {}", this);
        super.doStart();
    }

    @Override // org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public void doStop() {
        ((p_0034.O_0005) f1961O_0006).O_0006("stopping {}", this);
        try { super.doStop(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
