package p_0034;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URL;
import java.security.PrivilegedAction;
import java.util.Enumeration;
import java.util.Properties;
import org.eclipse.jetty.util.O_0008;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements PrivilegedAction {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.security.PrivilegedAction
    public final Object run() {
        try {
            return runImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private Object runImpl() throws Throwable {
        InputStream inputStreamOpenStream = null;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        URL systemResource = null;
        while (systemResource == null && contextClassLoader != null) {
            systemResource = contextClassLoader.getResource("jetty-logging.properties");
            contextClassLoader = systemResource == null ? contextClassLoader.getParent() : null;
        }
        var classLoader = O_0003.class.getClassLoader();
        while (systemResource == null && classLoader != null) {
            systemResource = classLoader.getResource("jetty-logging.properties");
            classLoader = systemResource == null ? classLoader.getParent() : null;
        }
        if (systemResource == null) {
            systemResource = ClassLoader.getSystemResource("jetty-logging.properties");
        }
        try {
            if (systemResource != null) {
                try {
                    inputStreamOpenStream = systemResource.openStream();
                    try {
                        O_0003.f1983O_0001.load(inputStreamOpenStream);
                    } catch (IOException e) {
                        PrintStream printStream = System.err;
                        printStream.println("Unable to load " + systemResource);
                        e.printStackTrace(printStream);
                    }
                } catch (IOException e2) {
                    inputStreamOpenStream = null;
                } catch (Throwable th) {
                    O_0008.O_0001(inputStreamOpenStream);
                    throw th;
                }
                O_0008.O_0001(inputStreamOpenStream);
            }
            Enumeration<?> enumerationPropertyNames = System.getProperties().propertyNames();
            while (enumerationPropertyNames.hasMoreElements()) {
                String str = (String) enumerationPropertyNames.nextElement();
                String property = System.getProperty(str);
                if (property != null) {
                    O_0003.f1983O_0001.setProperty(str, property);
                }
            }
            Properties properties = O_0003.f1983O_0001;
            O_0003.f1984O_0002 = properties.getProperty("org.eclipse.jetty.util.log.class", "org.eclipse.jetty.util.log.Slf4jLog");
            O_0003.f1985O_0003 = Boolean.parseBoolean(properties.getProperty("org.eclipse.jetty.util.log.IGNORED", "false"));
            return null;
        } catch (Throwable th2) {
        }
        return null;
    }
}
