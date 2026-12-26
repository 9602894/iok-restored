package p_0066;

import p_0024.O_0008;
import p_0024.O_0016;
import p_0034.O_0005;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 implements O_0016 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public InputStream f1751O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public OutputStream f1752O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f1753O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1754O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f1755O_0005;

    public O_0002(InputStream inputStream, OutputStream outputStream) {
        this.f1751O_0001 = inputStream;
        this.f1752O_0002 = outputStream;
    }

    @Override // p_0024.O_0016
    public int O_0002(O_0008 o_0008) throws IOException {
        if (this.f1754O_0006) {
            return -1;
        }
        if (this.f1751O_0001 == null) {
            return 0;
        }
        int iO_0016 = o_0008.O_0016();
        if (iO_0016 <= 0) {
            if (((p_0024.O_0001) o_0008).O_0021()) {
                return 0;
            }
            throw new IOException("FULL");
        }
        try {
            int iO_0013 = o_0008.O_0013(this.f1751O_0001, iO_0016);
            if (iO_0013 < 0) {
                O_0003();
            }
            return iO_0013;
        } catch (SocketTimeoutException unused) {
            O_0001 o_0001 = (O_0001) this;
            try {
                if (!o_0001.O_0012()) {
                    o_0001.O_0003();
                }
            } catch (Exception e) {
                ((O_0005) O_0001.f1747O_0007).O_0014(e);
                o_0001.f1748O_0009.close();
            }
            return -1;
        }
    }

    @Override // p_0024.O_0016
    public final boolean O_0006(long j) {
        return true;
    }

    @Override // p_0024.O_0016
    public final boolean O_0005() {
        return true;
    }

    @Override // p_0024.O_0016
    public final int O_0008() {
        return this.f1753O_0003;
    }

    @Override // p_0024.O_0016
    public final boolean O_0011(long j) {
        return true;
    }

    @Override // p_0024.O_0016
    public final int O_0016(O_0008 o_0008, O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        int iO_0019;
        int iO_0020;
        int iO_00202;
        if (o_0008 == null || (iO_00202 = ((p_0024.O_0001) o_0008).O_0020()) <= 0) {
            iO_0019 = 0;
        } else {
            iO_0019 = O_0019(o_0008);
            if (iO_0019 < iO_00202) {
                return iO_0019;
            }
        }
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && (iO_0020 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020()) > 0) {
            int iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 = O_0019(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            if (iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 < 0) {
                return iO_0019 > 0 ? iO_0019 : iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1;
            }
            iO_0019 += iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1;
            if (iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 < iO_0020) {
            }
        }
        return iO_0019;
    }

    @Override // p_0024.O_0016
    public final int O_0019(O_0008 o_0008) {
        if (this.f1755O_0005) {
            return -1;
        }
        if (this.f1752O_0002 == null) {
            return 0;
        }
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        int iO_0020 = o_0001.O_0020();
        if (iO_0020 > 0) {
            try { o_0001.O_0003(this.f1752O_0002); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        if (!o_0001.O_0019()) {
            o_0001.clear();
        }
        return iO_0020;
    }

    @Override // p_0024.O_0016
    public final void flush() throws IOException {
        OutputStream outputStream = this.f1752O_0002;
        if (outputStream != null) {
            outputStream.flush();
        }
    }
}
