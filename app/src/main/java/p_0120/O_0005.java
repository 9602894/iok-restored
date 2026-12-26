package p_0120;

import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public class O_0005 extends O_0008 {
    public O_0005(URL arg0, boolean arg1) { super(arg0, arg1); }


    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0034.O_0006 f2012O_0012;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public JarURLConnection f2013O_0007;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2012O_0012 = p_0034.O_0003.O_0001(O_0005.class.getName());
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public final InputStream O_0001() {
        O_0005();
        try { return !this.f2018O_0006.endsWith("!/") ? new O_0006(this, super.O_0001()) : new URL(p_0008.O_0001.O_0006(2, 4, this.f2018O_0006)).openStream(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public synchronized void O_0006() {
        this.f2013O_0007 = null;
        super.O_0006();
    }

    @Override // p_0120.O_0008
    public synchronized boolean O_0005() {
        super.O_0005();
        try {
            if (this.f2013O_0007 != this.f2019O_0005) {
                O_0008();
            }
        } catch (Exception e) {
            ((p_0034.O_0005) f2012O_0012).O_0014(e);
            this.f2013O_0007 = null;
        }
        return this.f2013O_0007 != null;
    }

    @Override // p_0120.O_0008
    public boolean O_0009() {
        return this.f2018O_0006.endsWith("!/") ? O_0005() : super.O_0009();
    }

    public void O_0008() {
        this.f2013O_0007 = (JarURLConnection) this.f2019O_0005;
    }
}
