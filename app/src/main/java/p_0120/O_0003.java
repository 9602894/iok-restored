package p_0120;

import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Properties;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends O_0005 {
    public O_0003(URL arg0, boolean arg1) { super(arg0, arg1); }


    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public static final p_0034.O_0006 f2003O_0022;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public JarFile f2004O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public File f2005O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public JarEntry f2006O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public boolean f2007O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public String f2008O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public String f2009O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public boolean f2010O_0017;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2003O_0022 = p_0034.O_0003.O_0001(O_0003.class.getName());
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public final long O_0002() {
        JarEntry jarEntry;
        if (!O_0005() || this.f2005O_0013 == null) {
            return -1L;
        }
        return (!O_0009() || (jarEntry = this.f2006O_0004) == null) ? this.f2005O_0013.lastModified() : jarEntry.getTime();
    }

    @Override // p_0120.O_0005, p_0120.O_0008, p_0120.O_0009
    public final synchronized void O_0006() {
        this.f2006O_0004 = null;
        this.f2005O_0013 = null;
        if (!this.f2021O_0008 && this.f2004O_0014 != null) {
            try {
                ((p_0034.O_0005) f2003O_0022).O_0006("Closing JarFile " + this.f2004O_0014.getName(), new Object[0]);
                this.f2004O_0014.close();
            } catch (IOException e) {
                ((p_0034.O_0005) f2003O_0022).O_0014(e);
            }
        }
        this.f2004O_0014 = null;
        super.O_0006();
    }

    @Override // p_0120.O_0005, p_0120.O_0008
    public final boolean O_0005() {
        try {
            super.O_0005();
            if (this.f2013O_0007 == null) {
                this.f2006O_0004 = null;
                this.f2005O_0013 = null;
                this.f2004O_0014 = null;
            }
            return this.f2004O_0014 != null;
        } catch (Throwable th) {
            if (this.f2013O_0007 == null) {
                this.f2006O_0004 = null;
                this.f2005O_0013 = null;
                this.f2004O_0014 = null;
            }
            throw th;
        }
    }

    @Override // p_0120.O_0005, p_0120.O_0008
    public final boolean O_0009() {
        JarFile jarFile;
        boolean z = true;
        if (this.f2010O_0017) {
            return true;
        }
        boolean zEndsWith = this.f2018O_0006.endsWith("!/");
        p_0034.O_0006 o_0006 = f2003O_0022;
        if (zEndsWith) {
            try {
                return O_0009.O_0003(p_0008.O_0001.O_0006(2, 4, this.f2018O_0006)).O_0009();
            } catch (Exception e) {
                ((p_0034.O_0005) o_0006).O_0014(e);
                return false;
            }
        }
        boolean zO_0005 = O_0005();
        if (this.f2008O_0015 != null && this.f2009O_0016 == null) {
            this.f2007O_0011 = zO_0005;
            return true;
        }
        if (zO_0005) {
            jarFile = this.f2004O_0014;
        } else {
            try {
                JarURLConnection jarURLConnection = (JarURLConnection) new URL(this.f2008O_0015).openConnection();
                jarURLConnection.setUseCaches(this.f2021O_0008);
                jarFile = jarURLConnection.getJarFile();
            } catch (Exception e2) {
                ((p_0034.O_0005) o_0006).O_0014(e2);
                jarFile = null;
            }
        }
        if (jarFile != null && this.f2006O_0004 == null && !this.f2007O_0011) {
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                String strReplace = jarEntryNextElement.getName().replace('\\', '/');
                if (!strReplace.equals(this.f2009O_0016)) {
                    if (!this.f2009O_0016.endsWith(ServiceReference.DELIMITER)) {
                        if (strReplace.startsWith(this.f2009O_0016) && strReplace.length() > this.f2009O_0016.length() && strReplace.charAt(this.f2009O_0016.length()) == '/') {
                            this.f2007O_0011 = true;
                            break;
                        }
                    } else if (strReplace.startsWith(this.f2009O_0016)) {
                        this.f2007O_0011 = true;
                        break;
                    }
                } else {
                    this.f2006O_0004 = jarEntryNextElement;
                    this.f2007O_0011 = this.f2009O_0016.endsWith(ServiceReference.DELIMITER);
                    break;
                }
            }
            if (this.f2007O_0011 && !this.f2018O_0006.endsWith(ServiceReference.DELIMITER)) {
                this.f2018O_0006 = p_0008.O_0001.O_0015(new StringBuilder(), this.f2018O_0006, ServiceReference.DELIMITER);
                try {
                    this.f2017O_0003 = new URL(this.f2018O_0006);
                } catch (MalformedURLException e3) {
                    ((p_0034.O_0005) o_0006).O_0016(e3);
                }
            }
        }
        if (!this.f2007O_0011 && this.f2006O_0004 == null) {
            z = false;
        }
        this.f2010O_0017 = z;
        return z;
    }

    @Override // p_0120.O_0005
    public final synchronized void O_0008() {
        try {
            super.O_0008();
            this.f2006O_0004 = null;
            this.f2005O_0013 = null;
            this.f2004O_0014 = null;
            int iIndexOf = this.f2018O_0006.indexOf("!/") + 2;
            this.f2008O_0015 = this.f2018O_0006.substring(0, iIndexOf);
            String strSubstring = this.f2018O_0006.substring(iIndexOf);
            this.f2009O_0016 = strSubstring;
            if (strSubstring.length() == 0) {
                this.f2009O_0016 = null;
            }
            this.f2004O_0014 = this.f2013O_0007.getJarFile();
            this.f2005O_0013 = new File(this.f2004O_0014.getName());
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
