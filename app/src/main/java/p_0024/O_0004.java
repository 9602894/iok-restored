package p_0024;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class O_0004 extends O_0001 {

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public static final int f1733O_0004 = Integer.getInteger("org.eclipse.jetty.io.ByteArrayBuffer.MAX_WRITE", 131072).intValue();

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final byte[] f1734O_0013;

    public O_0004(byte[] bArr) {
        this(0, bArr.length, 2, bArr);
    }

    @Override // p_0024.O_0008
    public final int O_0001() {
        return this.f1734O_0013.length;
    }

    @Override // p_0024.O_0008
    public final int O_0002(int i, int i2, int i3, byte[] bArr) {
        this.f1712O_0005 = 0;
        int i4 = i + i3;
        byte[] bArr2 = this.f1734O_0013;
        if (i4 > bArr2.length) {
            i3 = bArr2.length - i;
        }
        System.arraycopy(bArr, 0, bArr2, i, i3);
        return i3;
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final void O_0003(OutputStream outputStream) throws IOException {
        int iO_0020 = O_0020();
        byte[] bArr = this.f1734O_0013;
        int i = f1733O_0004;
        if (i <= 0 || iO_0020 <= i) {
            outputStream.write(bArr, this.f1710O_0003, iO_0020);
        } else {
            int i2 = this.f1710O_0003;
            while (iO_0020 > 0) {
                int i3 = iO_0020 > i ? i : iO_0020;
                outputStream.write(bArr, i2, i3);
                i2 += i3;
                iO_0020 -= i3;
            }
        }
        if (O_0019()) {
            return;
        }
        clear();
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final boolean O_0006(O_0008 o_0008) {
        int i;
        if (o_0008 == this) {
            return true;
        }
        if (o_0008 != null) {
            O_0001 o_0001 = (O_0001) o_0008;
            if (o_0001.O_0020() == O_0020()) {
                int i2 = this.f1712O_0005;
                if (i2 != 0 && (o_0008 instanceof O_0001) && (i = ((O_0001) o_0008).f1712O_0005) != 0 && i2 != i) {
                    return false;
                }
                int i3 = this.f1710O_0003;
                int i4 = o_0001.f1711O_0006;
                byte[] bArrO_0010 = o_0008.O_0010();
                byte[] bArr = this.f1734O_0013;
                if (bArrO_0010 != null) {
                    int i5 = this.f1711O_0006;
                    while (true) {
                        int i6 = i5 - 1;
                        if (i5 <= i3) {
                            break;
                        }
                        byte b = bArr[i6];
                        i4--;
                        byte b2 = bArrO_0010[i4];
                        if (b != b2) {
                            if (97 <= b && b <= 122) {
                                b = (byte) (b - 32);
                            }
                            if (97 <= b2 && b2 <= 122) {
                                b2 = (byte) (b2 - 32);
                            }
                            if (b != b2) {
                                return false;
                            }
                        }
                        i5 = i6;
                    }
                } else {
                    int i7 = this.f1711O_0006;
                    while (true) {
                        int i8 = i7 - 1;
                        if (i7 <= i3) {
                            break;
                        }
                        byte b3 = bArr[i8];
                        i4--;
                        byte bO_0008 = o_0008.O_0008(i4);
                        if (b3 != bO_0008) {
                            if (97 <= b3 && b3 <= 122) {
                                b3 = (byte) (b3 - 32);
                            }
                            if (97 <= bO_0008 && bO_0008 <= 122) {
                                bO_0008 = (byte) (bO_0008 - 32);
                            }
                            if (b3 != bO_0008) {
                                return false;
                            }
                        }
                        i7 = i8;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p_0024.O_0008
    public final byte O_0008(int i) {
        return this.f1734O_0013[i];
    }

    @Override // p_0024.O_0008
    public final byte[] O_0010() {
        return this.f1734O_0013;
    }

    @Override // p_0024.O_0008
    public final int O_0007(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        byte[] bArr2 = this.f1734O_0013;
        if ((i4 > bArr2.length && (i3 = bArr2.length - i) == 0) || i3 < 0) {
            return -1;
        }
        System.arraycopy(bArr2, i, bArr, i2, i3);
        return i3;
    }

    @Override // p_0024.O_0008
    public final void O_0014(int i, byte b) {
        this.f1734O_0013[i] = b;
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final int O_0013(InputStream inputStream, int i) throws IOException {
        if (i < 0 || i > O_0016()) {
            i = O_0016();
        }
        int i2 = this.f1711O_0006;
        int i3 = 0;
        int i4 = i;
        int i5 = 0;
        while (i3 < i) {
            i5 = inputStream.read(this.f1734O_0013, i2, i4);
            if (i5 < 0) {
                break;
            }
            if (i5 > 0) {
                i2 += i5;
                i3 += i5;
                i4 -= i5;
                O_0038(i2);
            }
            if (inputStream.available() <= 0) {
                break;
            }
        }
        if (i5 >= 0 || i3 != 0) {
            return i3;
        }
        return -1;
    }

    @Override // p_0024.O_0008
    public final int O_0011(int i, O_0008 o_0008) {
        int i2 = 0;
        this.f1712O_0005 = 0;
        O_0001 o_0001 = (O_0001) o_0008;
        int iO_0020 = o_0001.O_0020();
        int i3 = i + iO_0020;
        byte[] bArr = this.f1734O_0013;
        if (i3 > bArr.length) {
            iO_0020 = bArr.length - i;
        }
        byte[] bArrO_0010 = o_0001.O_0010();
        if (bArrO_0010 != null) {
            System.arraycopy(bArrO_0010, o_0001.f1710O_0003, bArr, i, iO_0020);
        } else {
            int i4 = o_0001.f1710O_0003;
            while (i2 < iO_0020) {
                bArr[i] = o_0001.O_0008(i4);
                i2++;
                i++;
                i4++;
            }
        }
        return iO_0020;
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final void O_0015() {
        if (O_0009()) {
            throw new IllegalStateException("READONLY");
        }
        int i = this.f1715O_0010;
        if (i < 0) {
            i = this.f1710O_0003;
        }
        if (i > 0) {
            int i2 = this.f1711O_0006 - i;
            if (i2 > 0) {
                byte[] bArr = this.f1734O_0013;
                System.arraycopy(bArr, i, bArr, 0, i2);
            }
            int i3 = this.f1715O_0010;
            if (i3 > 0) {
                this.f1715O_0010 = i3 - i;
            }
            O_0029(this.f1710O_0003 - i);
            O_0038(this.f1711O_0006 - i);
        }
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final int O_0016() {
        return this.f1734O_0013.length - this.f1711O_0006;
    }

    @Override // p_0024.O_0001
    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof O_0008)) {
            return false;
        }
        if (obj instanceof O_0009) {
            return O_0006((O_0008) obj);
        }
        O_0008 o_0008 = (O_0008) obj;
        O_0001 o_0001 = (O_0001) o_0008;
        if (o_0001.O_0020() != O_0020()) {
            return false;
        }
        int i2 = this.f1712O_0005;
        if (i2 != 0 && (obj instanceof O_0001) && (i = ((O_0001) obj).f1712O_0005) != 0 && i2 != i) {
            return false;
        }
        int i3 = this.f1710O_0003;
        int i4 = o_0001.f1711O_0006;
        int i5 = this.f1711O_0006;
        while (true) {
            int i6 = i5 - 1;
            if (i5 <= i3) {
                return true;
            }
            i4--;
            if (this.f1734O_0013[i6] != o_0008.O_0008(i4)) {
                return false;
            }
            i5 = i6;
        }
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final byte get() {
        int i = this.f1710O_0003;
        this.f1710O_0003 = i + 1;
        return this.f1734O_0013[i];
    }

    @Override // p_0024.O_0001
    public final int hashCode() {
        if (this.f1712O_0005 == 0 || this.f1713O_0009 != this.f1710O_0003 || this.f1714O_0008 != this.f1711O_0006) {
            int i = this.f1710O_0003;
            int i2 = this.f1711O_0006;
            while (true) {
                int i3 = i2 - 1;
                if (i2 <= i) {
                    break;
                }
                byte b = this.f1734O_0013[i3];
                if (97 <= b && b <= 122) {
                    b = (byte) (b - 32);
                }
                this.f1712O_0005 = (this.f1712O_0005 * 31) + b;
                i2 = i3;
            }
            if (this.f1712O_0005 == 0) {
                this.f1712O_0005 = -1;
            }
            this.f1713O_0009 = this.f1710O_0003;
            this.f1714O_0008 = this.f1711O_0006;
        }
        return this.f1712O_0005;
    }

    public O_0004(int i, int i2, int i3, byte[] bArr) {
        super(2, false);
        this.f1734O_0013 = bArr;
        O_0038(i2 + i);
        O_0029(i);
        this.f1708O_0001 = i3;
    }

    public O_0004(byte[] bArr, int i) {
        super(2, false);
        this.f1734O_0013 = bArr;
        O_0038(0);
        O_0029(0);
        this.f1708O_0001 = i;
    }

    public O_0004(int i) {
        this(0, 0, 2, new byte[i]);
        O_0038(0);
    }

    public O_0004(String str) {
        super(2, false);
        byte[] bArrO_0003 = org.eclipse.jetty.util.O_0022.O_0003(str);
        this.f1734O_0013 = bArrO_0003;
        O_0029(0);
        O_0038(bArrO_0003.length);
        this.f1708O_0001 = 0;
        this.f1716O_0007 = str;
    }

    public O_0004(String str, String str2) throws UnsupportedEncodingException {
        super(2, false);
        byte[] bytes = str.getBytes(str2);
        this.f1734O_0013 = bytes;
        O_0029(0);
        O_0038(bytes.length);
        this.f1708O_0001 = 0;
        this.f1716O_0007 = str;
    }
}
