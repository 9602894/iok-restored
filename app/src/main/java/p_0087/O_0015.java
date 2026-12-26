package p_0087;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 extends InputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f1905O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0015 f1906O_0002;

    public O_0015(O_0009 o_0009) {
        this.f1905O_0001 = o_0009;
        this.f1906O_0002 = o_0009.f1871O_0010;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        org.eclipse.jetty.http.O_0015 o_0015 = this.f1906O_0002;
        p_0024.O_0025 o_0025 = o_0015.f4353O_0004;
        if (o_0025 != null && o_0025.O_0020() > 0) {
            return o_0025.O_0020();
        }
        p_0024.O_0016 o_0016 = o_0015.f4343O_0003;
        if (!o_0016.O_0005()) {
            o_0015.O_0008();
            if (o_0025 != null) {
                return o_0025.O_0020();
            }
        } else if (o_0015.f4354O_0011 > 0 && (o_0016 instanceof p_0066.O_0002) && ((p_0066.O_0002) o_0016).f1751O_0001.available() > 0) {
            return 1;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        O_0009 o_0009 = this.f1905O_0001;
        long jO_0009 = o_0009.O_0009();
        org.eclipse.jetty.http.O_0015 o_0015 = this.f1906O_0002;
        p_0024.O_0016 o_0016 = o_0015.f4343O_0003;
        p_0024.O_0025 o_0025 = o_0015.f4353O_0004;
        if (o_0025.O_0020() <= 0) {
            if (o_0015.f4354O_0011 <= 0 || o_0015.O_0005(7)) {
                o_0025 = null;
            } else {
                try {
                    o_0015.O_0008();
                    while (o_0025.O_0020() == 0 && !o_0015.O_0005(0) && !o_0015.O_0005(7) && o_0016 != null && o_0016.isOpen()) {
                        if (!o_0016.O_0005()) {
                            if (o_0015.O_0008() <= 0) {
                                if (!o_0016.O_0006(jO_0009)) {
                                    o_0016.close();
                                    throw new p_0024.O_0017("timeout");
                                }
                            }
                        }
                        o_0015.O_0008();
                    }
                    if (o_0025.O_0020() <= 0) {
                        o_0025 = null;
                    }
                } catch (IOException e) {
                    o_0016.close();
                    throw e;
                }
            }
        }
        int iO_0007 = -1;
        if (o_0025 != null) {
            int i3 = o_0025.f1710O_0003;
            int iO_0020 = o_0025.O_0020();
            if (iO_0020 != 0) {
                if (i2 > iO_0020) {
                    i2 = iO_0020;
                }
                iO_0007 = o_0025.f1746O_0013.O_0007(i3, i, i2, bArr);
                if (iO_0007 > 0) {
                    o_0025.O_0029(i3 + iO_0007);
                }
            }
        } else if (o_0009.f1888O_0026) {
            throw new p_0024.O_0017("early EOF");
        }
        return iO_0007;
    }
}
