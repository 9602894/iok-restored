package p_0057;

import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final byte[] f864O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f865O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f866O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f867O_0006;

    public O_0006(ByteArrayInputStream byteArrayInputStream, int i) {
        super(byteArrayInputStream);
        this.f864O_0001 = new byte[i];
        this.f865O_0002 = i;
    }

    public final int O_0001(int i, int i2, int i3, byte[] bArr) {
        int i4 = this.f865O_0002 - i2;
        int iMax = Math.max(0, i - i4) + i3;
        int iMin = Math.min(i4, i);
        if (iMin > 0) {
            byte[] bArr2 = this.f864O_0001;
            if (i2 > 0) {
                System.arraycopy(bArr2, 0, bArr2, iMin, i2);
            }
            System.arraycopy(bArr, iMax, bArr2, 0, iMin);
        }
        this.f866O_0003 = iMin + i2;
        return iMax - i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        int i = read(bArr, 0, 1);
        while (i == 0) {
            i = read(bArr, 0, 1);
        }
        if (i == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f867O_0006) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        int iO_0001 = 0;
        while (iO_0001 == null) {
            int i3 = this.f866O_0003;
            if (i2 >= i3) {
                int i4 = ((FilterInputStream) this).in.read(bArr, this.f866O_0003 + i, i2 - i3);
                if (i4 == -1) {
                    this.f867O_0006 = true;
                    iO_0001 = -1;
                } else {
                    int i5 = this.f866O_0003;
                    if (i5 > 0) {
                        System.arraycopy(this.f864O_0001, 0, bArr, i, i5);
                    }
                    int i6 = this.f866O_0003 + i4;
                    int i7 = ((FilterInputStream) this).in.read(this.f864O_0001, 0, this.f865O_0002);
                    if (i7 == -1) {
                        this.f867O_0006 = true;
                        i7 = 0;
                    }
                    iO_0001 = O_0001(i6, i7, i, bArr);
                }
            } else {
                int i8 = i3 - i2;
                System.arraycopy(this.f864O_0001, 0, bArr, i, i2);
                byte[] bArr2 = this.f864O_0001;
                System.arraycopy(bArr2, i2, bArr2, 0, i8);
                int i9 = ((FilterInputStream) this).in.read(this.f864O_0001, i8, this.f865O_0002 - i8);
                if (i9 == -1) {
                    byte[] bArr3 = this.f864O_0001;
                    System.arraycopy(bArr3, 0, bArr3, i2, i8);
                    System.arraycopy(bArr, i, this.f864O_0001, 0, i2);
                    this.f867O_0006 = true;
                    iO_0001 = -1;
                } else {
                    iO_0001 = O_0001(i2, i9 + i8, i, bArr);
                }
            }
        }
        return iO_0001;
    }
}
