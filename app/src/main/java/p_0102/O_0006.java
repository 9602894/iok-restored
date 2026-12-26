package p_0102;

import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends Thread {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0034.O_0006 f2056O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0006 f2057O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final CopyOnWriteArrayList f2058O_0001 = new CopyOnWriteArrayList();

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2056O_0002 = p_0034.O_0003.O_0001(O_0006.class.getName());
        f2057O_0003 = new O_0006();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        p_0034.O_0006 o_0006 = f2056O_0002;
        for (org.eclipse.jetty.util.component.O_0008 o_0008 : (Iterable<org.eclipse.jetty.util.component.O_0008>) (Iterable) (f2057O_0003.f2058O_0001)) {
            try {
                if (o_0008.isStarted()) {
                    o_0008.stop();
                    ((p_0034.O_0005) o_0006).O_0006("Stopped {}", o_0008);
                }
                if (o_0008 instanceof org.eclipse.jetty.util.component.O_0005) {
                    ((org.eclipse.jetty.util.component.O_0005) o_0008).destroy();
                    ((p_0034.O_0005) o_0006).O_0006("Destroyed {}", o_0008);
                }
            } catch (Exception e) {
                ((p_0034.O_0005) o_0006).O_0005(e);
            }
        }
    }
}
