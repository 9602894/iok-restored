package p_0120;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Properties;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class O_0008 extends O_0009 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final p_0034.O_0006 f2016O_0010;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public URL f2017O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f2018O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public URLConnection f2019O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public InputStream f2020O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public transient boolean f2021O_0008;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2016O_0010 = p_0034.O_0003.O_0001(O_0008.class.getName());
    }

    public O_0008(URL url, URLConnection uRLConnection) {
        this.f2020O_0009 = null;
        this.f2021O_0008 = O_0009.f2015O_0002;
        this.f2017O_0003 = url;
        this.f2018O_0006 = url.toString();
        this.f2019O_0005 = uRLConnection;
    }

    @Override // p_0120.O_0009
    public synchronized InputStream O_0001() throws FileNotFoundException {
        if (!O_0005()) {
            try { throw new IOException("Invalid resource"); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        try {
            InputStream inputStream = this.f2020O_0009;
            if (inputStream != null) {
                this.f2020O_0009 = null;
                this.f2019O_0005 = null;
                return inputStream;
            }
            InputStream inputStream2 = this.f2019O_0005.getInputStream();
            this.f2019O_0005 = null;
            return inputStream2;
        } catch (Throwable th) {
            this.f2019O_0005 = null;
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // p_0120.O_0009
    public long O_0002() {
        if (O_0005()) {
            return this.f2019O_0005.getLastModified();
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001a A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0006, B:12:0x0014, B:13:0x0016, B:15:0x001a, B:11:0x000d), top: B:20:0x0001, inners: #1 }] */
    @Override // p_0120.O_0009
    public synchronized void O_0006() {
        InputStream inputStream = this.f2020O_0009;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                ((p_0034.O_0005) f2016O_0010).O_0014(e);
            }
            this.f2020O_0009 = null;
            if (this.f2019O_0005 != null) {
                this.f2019O_0005 = null;
            }
        } else if (this.f2019O_0005 != null) {
            this.f2019O_0005 = null;
        }
    }

    public synchronized boolean O_0005() {
        if (this.f2019O_0005 == null) {
            try {
                URLConnection uRLConnectionOpenConnection = this.f2017O_0003.openConnection();
                this.f2019O_0005 = uRLConnectionOpenConnection;
                uRLConnectionOpenConnection.setUseCaches(this.f2021O_0008);
            } catch (IOException e) {
                ((p_0034.O_0005) f2016O_0010).O_0014(e);
            }
        }
        return this.f2019O_0005 != null;
    }

    public boolean O_0009() {
        try {
            synchronized (this) {
                try {
                    if (O_0005() && this.f2020O_0009 == null) {
                        this.f2020O_0009 = this.f2019O_0005.getInputStream();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IOException e) {
            ((p_0034.O_0005) f2016O_0010).O_0014(e);
        }
        return this.f2020O_0009 != null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof O_0008) && this.f2018O_0006.equals(((O_0008) obj).f2018O_0006);
    }

    public int hashCode() {
        return this.f2018O_0006.hashCode();
    }

    public String toString() {
        return this.f2018O_0006;
    }

    public O_0008(URL url, boolean z) {
        this(url, (URLConnection) null);
        this.f2021O_0008 = z;
    }
}
