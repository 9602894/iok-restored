package p_0120;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends O_0008 {
    public O_0001(URL arg0, Object arg1) { super(arg0, (URLConnection) arg1); }


    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public String f2000O_0007;

    @Override // p_0120.O_0008, p_0120.O_0009
    public final InputStream O_0001() throws FileNotFoundException {
        throw new FileNotFoundException(this.f2000O_0007);
    }

    @Override // p_0120.O_0008, p_0120.O_0009
    public final long O_0002() {
        return -1L;
    }

    @Override // p_0120.O_0008
    public final boolean O_0009() {
        return false;
    }

    @Override // p_0120.O_0008
    public final String toString() {
        return this.f2018O_0006 + "; BadResource=" + this.f2000O_0007;
    }
}
