package p_0017;

import p_0032.O_0013;
import p_0032.O_0016;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0013 f464O_0001 = new O_0013(1000);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0006 f465O_0002 = p_0035.O_0008.O_0001(10, new p_0004.O_0007(8));

    public final String O_0001(p_0004.O_0010 o_0010) {
        String str;
        O_0010 o_00102 = (O_0010) this.f465O_0002.acquire();
        try {
            o_0010.O_0001(o_00102.f462O_0001);
            byte[] bArrDigest = o_00102.f462O_0001.digest();
            char[] cArr = O_0016.f832O_0002;
            synchronized (cArr) {
                for (int i = 0; i < bArrDigest.length; i++) {
                    byte b = bArrDigest[i];
                    int i2 = i * 2;
                    char[] cArr2 = O_0016.f831O_0001;
                    cArr[i2] = cArr2[(b & 255) >>> 4];
                    cArr[i2 + 1] = cArr2[b & 15];
                }
                str = new String(cArr);
            }
            this.f465O_0002.release(o_00102);
            return str;
        } catch (Throwable th) {
            this.f465O_0002.release(o_00102);
            throw th;
        }
    }

    public final String O_0002(p_0004.O_0010 o_0010) {
        String strO_0001;
        synchronized (this.f464O_0001) {
            strO_0001 = (String) this.f464O_0001.O_0001(o_0010);
        }
        if (strO_0001 == null) {
            strO_0001 = O_0001(o_0010);
        }
        synchronized (this.f464O_0001) {
            this.f464O_0001.O_0006(o_0010, strO_0001);
        }
        return strO_0001;
    }
}
