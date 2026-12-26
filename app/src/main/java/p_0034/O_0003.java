package p_0034;

import java.security.AccessController;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static String f1984O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static boolean f1985O_0003;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static O_0006 f1987O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static boolean f1988O_0009;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final ConcurrentHashMap f1986O_0006 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Properties f1983O_0001 = new Properties();

    static {
        AccessController.doPrivileged(new O_0002());
    }

    public static O_0006 O_0001(String str) {
        if (!O_0002()) {
            return null;
        }
        if (str == null) {
            return f1987O_0005;
        }
        O_0006 o_0006 = (O_0006) f1986O_0006.get(str);
        return o_0006 == null ? ((O_0001) f1987O_0005).O_0001(str) : o_0006;
    }

    public static boolean O_0002() {
        if (f1987O_0005 != null) {
            return true;
        }
        synchronized (O_0003.class) {
            try {
                if (f1988O_0009) {
                    return f1987O_0005 != null;
                }
                f1988O_0009 = true;
                try {
                    Class clsO_0028 = O_0007.O_0028(O_0003.class, f1984O_0002);
                    O_0006 o_0006 = f1987O_0005;
                    if (o_0006 == null || !o_0006.getClass().equals(clsO_0028)) {
                        O_0006 o_00062 = (O_0006) clsO_0028.newInstance();
                        f1987O_0005 = o_00062;
                        ((O_0005) o_00062).O_0006("Logging to {} via {}", o_00062, clsO_0028.getName());
                    }
                } catch (Throwable th) {
                    if (f1985O_0003) {
                        th.printStackTrace();
                    }
                    if (f1987O_0005 == null) {
                        O_0005 o_0005 = new O_0005(null);
                        f1987O_0005 = o_0005;
                        o_0005.O_0006("Logging to {} via {}", o_0005, O_0005.class.getName());
                    }
                }
                return f1987O_0005 != null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
