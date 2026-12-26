package p_0120;

import java.io.File;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Properties;
import org.fourthline.cling.model.ServiceReference;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0034.O_0006 f2014O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final boolean f2015O_0002;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2014O_0001 = p_0034.O_0003.O_0001(O_0009.class.getName());
        f2015O_0002 = true;
    }

    public static O_0008 O_0003(String str) throws MalformedURLException {
        p_0034.O_0006 o_0006 = f2014O_0001;
        boolean z = f2015O_0002;
        try {
            URL url = new URL(str);
            String externalForm = url.toExternalForm();
            if (!externalForm.startsWith("file:")) {
                boolean zStartsWith = externalForm.startsWith("jar:file:");
                boolean z2 = f2015O_0002;
                if (zStartsWith) {
                    return new O_0003(url, z2);
                }
                return externalForm.startsWith("jar:") ? new O_0005(url, z2) : new O_0008(url, z2);
            }
            try {
                return new O_0002(url);
            } catch (Exception e) {
                ((p_0034.O_0005) o_0006).O_0003("EXCEPTION ", e);
                String string = e.toString();
                O_0001 o_0001 = new O_0001(url, null);
                o_0001.f2000O_0007 = string;
                return o_0001;
            }
        } catch (MalformedURLException e2) {
            if (str.startsWith("ftp:") || str.startsWith("file:") || str.startsWith("jar:")) {
                ((p_0034.O_0005) o_0006).O_0015("Bad Resource: ".concat(str), new Object[0]);
                throw e2;
            }
            try {
                if (str.startsWith("./")) {
                    str = str.substring(2);
                }
                File canonicalFile = new File(str).getCanonicalFile();
                URL url2 = canonicalFile.toURI().toURL();
                URLConnection uRLConnectionOpenConnection = url2.openConnection();
                uRLConnectionOpenConnection.setUseCaches(z);
                O_0002 o_0002 = new O_0002(url2, uRLConnectionOpenConnection);
                o_0002.f2002O_0007 = canonicalFile;
                if (canonicalFile.isDirectory() && !o_0002.f2018O_0006.endsWith(ServiceReference.DELIMITER)) {
                    o_0002.f2018O_0006 += ServiceReference.DELIMITER;
                }
                return o_0002;
            } catch (Exception e3) {
                ((p_0034.O_0005) o_0006).O_0003("EXCEPTION ", e3);
                throw e2;
            }
        }
    }

    public abstract InputStream O_0001() throws FileNotFoundException;

    public abstract long O_0002();

    public abstract void O_0006();

    public final void finalize() {
        O_0006();
    }
}
