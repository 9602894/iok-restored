package p_0120;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import java.util.Properties;
import org.eclipse.jetty.util.O_0021;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends O_0008 {
    public O_0002(URL arg0, URLConnection arg1) { super(arg0, arg1); }


    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0034.O_0006 f2001O_0012;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public File f2002O_0007;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f2001O_0012 = p_0034.O_0003.O_0001(O_0002.class.getName());
    }

    public O_0002(URL url) throws URISyntaxException, IOException {
        super(url, (URLConnection) null);
        try {
            this.f2002O_0007 = new File(new URI(url.toString()));
        } catch (URISyntaxException e) {
            throw e;
        } catch (Exception e2) {
            p_0034.O_0006 o_0006 = f2001O_0012;
            ((p_0034.O_0005) o_0006).O_0014(e2);
            try {
                URI uri = new URI("file:" + O_0021.O_0021(url.toString().substring(5)));
                if (uri.getAuthority() == null) {
                    this.f2002O_0007 = new File(uri);
                } else {
                    this.f2002O_0007 = new File("//" + uri.getAuthority() + O_0021.O_0018(url.getFile()));
                }
            } catch (Exception e3) {
                ((p_0034.O_0005) o_0006).O_0014(e3);
                O_0005();
                Permission permission = this.f2019O_0005.getPermission();
                this.f2002O_0007 = new File(permission == null ? url.getFile() : permission.getName());
            }
        }
        if (this.f2002O_0007.isDirectory()) {
            if (this.f2018O_0006.endsWith(ServiceReference.DELIMITER)) {
                return;
            }
            this.f2018O_0006 = p_0008.O_0001.O_0015(new StringBuilder(), this.f2018O_0006, ServiceReference.DELIMITER);
        } else if (this.f2018O_0006.endsWith(ServiceReference.DELIMITER)) {
            this.f2018O_0006 = p_0008.O_0001.O_0006(1, 0, this.f2018O_0006);
        }
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public final InputStream O_0001() {
        try { return new FileInputStream(this.f2002O_0007); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public final long O_0002() {
        return this.f2002O_0007.lastModified();
    }

    @Override // p_0120.O_0008
    public final boolean O_0009() {
        return this.f2002O_0007.exists();
    }

    @Override // p_0120.O_0008
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof O_0002)) {
            return false;
        }
        Object obj2 = ((O_0002) obj).f2002O_0007;
        File file = this.f2002O_0007;
        if (obj2 != file) {
            return file != null && file.equals(obj2);
        }
        return true;
    }

    @Override // p_0120.O_0008
    public final int hashCode() {
        File file = this.f2002O_0007;
        return file == null ? this.f2018O_0006.hashCode() : file.hashCode();
    }
}
