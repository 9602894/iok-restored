package p_0024;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements O_0008 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0034.O_0006 f1707O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1708O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f1709O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f1710O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1711O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f1712O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f1713O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f1714O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f1715O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public String f1716O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0025 f1717O_0012;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1707O_0014 = p_0034.O_0003.O_0001(O_0001.class.getName());
        Boolean.getBoolean("org.eclipse.jetty.io.AbstractBuffer.boundsChecking");
    }

    public O_0001(int i, boolean z) {
        if (i == 0 && z) {
            throw new IllegalArgumentException("IMMUTABLE && VOLATILE");
        }
        this.f1715O_0010 = -1;
        this.f1708O_0001 = i;
        this.f1709O_0002 = z;
    }

    @Override // p_0024.O_0008
    public void O_0003(OutputStream outputStream) throws IOException {
        byte[] bArrO_0010 = O_0010();
        if (bArrO_0010 != null) {
            outputStream.write(bArrO_0010, this.f1710O_0003, O_0020());
        } else {
            int iO_0020 = O_0020();
            int i = iO_0020 <= 1024 ? iO_0020 : 1024;
            byte[] bArr = new byte[i];
            int i2 = this.f1710O_0003;
            while (iO_0020 > 0) {
                int iO_0007 = O_0007(i2, 0, iO_0020 > i ? i : iO_0020, bArr);
                outputStream.write(bArr, 0, iO_0007);
                i2 += iO_0007;
                iO_0020 -= iO_0007;
            }
        }
        clear();
    }

    @Override // p_0024.O_0008
    public boolean O_0006(O_0008 o_0008) {
        int i;
        if (o_0008 == this) {
            return true;
        }
        O_0001 o_0001 = (O_0001) o_0008;
        if (o_0001.O_0020() != O_0020()) {
            return false;
        }
        int i2 = this.f1712O_0005;
        if (i2 != 0 && (i = o_0001.f1712O_0005) != 0 && i2 != i) {
            return false;
        }
        int i3 = this.f1710O_0003;
        int i4 = o_0001.f1711O_0006;
        byte[] bArrO_0010 = O_0010();
        byte[] bArrO_00102 = o_0001.O_0010();
        if (bArrO_0010 != null && bArrO_00102 != null) {
            int i5 = this.f1711O_0006;
            while (true) {
                int i6 = i5 - 1;
                if (i5 <= i3) {
                    break;
                }
                byte b = bArrO_0010[i6];
                i4--;
                byte b2 = bArrO_00102[i4];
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
                byte bO_0008 = O_0008(i8);
                i4--;
                byte bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0001.O_0008(i4);
                if (bO_0008 != bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
                    if (97 <= bO_0008 && bO_0008 <= 122) {
                        bO_0008 = (byte) (bO_0008 - 32);
                    }
                    if (97 <= bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 && bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 <= 122) {
                        bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (byte) (bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 - 32);
                    }
                    if (bO_0008 != bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
                        return false;
                    }
                }
                i7 = i8;
            }
        }
        return true;
    }

    @Override // p_0024.O_0008
    public O_0008 O_0005(int i, int i2) {
        O_0025 o_0025 = this.f1717O_0012;
        if (o_0025 == null) {
            int i3 = i2 + i;
            int i4 = O_0009() ? 1 : 2;
            O_0025 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = new O_0025(2, true ^ O_0019());
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1746O_0013 = buffer();
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.O_0038(i3);
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.O_0029(i);
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1715O_0010 = -1;
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1708O_0001 = i4;
            this.f1717O_0012 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
        } else {
            o_0025.O_0053(buffer());
            O_0025 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002 = this.f1717O_0012;
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002.f1715O_0010 = -1;
            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002.O_0029(0);
            this.f1717O_0012.O_0038(i2 + i);
            this.f1717O_0012.O_0029(i);
        }
        return this.f1717O_0012;
    }

    @Override // p_0024.O_0008
    public boolean O_0009() {
        return this.f1708O_0001 <= 1;
    }

    @Override // p_0024.O_0008
    public boolean O_0012() {
        return this.f1709O_0002;
    }

    @Override // p_0024.O_0008
    public int O_0013(InputStream inputStream, int i) throws IOException {
        byte[] bArrO_0010 = O_0010();
        int iO_0016 = O_0016();
        if (iO_0016 <= i) {
            i = iO_0016;
        }
        if (bArrO_0010 != null) {
            int i2 = inputStream.read(bArrO_0010, this.f1711O_0006, i);
            if (i2 > 0) {
                this.f1711O_0006 += i2;
            }
            return i2;
        }
        int i3 = i <= 1024 ? i : 1024;
        byte[] bArr = new byte[i3];
        while (i > 0) {
            int i4 = inputStream.read(bArr, 0, i3);
            if (i4 < 0) {
                return -1;
            }
            int i5 = this.f1711O_0006;
            O_0038(O_0002(i5, 0, i4, bArr) + i5);
            i -= i4;
        }
        return 0;
    }

    @Override // p_0024.O_0008
    public void O_0015() {
        if (O_0009()) {
            throw new IllegalStateException("READONLY");
        }
        int i = this.f1715O_0010;
        if (i < 0) {
            i = this.f1710O_0003;
        }
        if (i > 0) {
            byte[] bArrO_0010 = O_0010();
            int i2 = this.f1711O_0006 - i;
            if (i2 > 0) {
                if (bArrO_0010 != null) {
                    System.arraycopy(O_0010(), i, O_0010(), 0, i2);
                } else {
                    O_0011(0, O_0005(i, i2));
                }
            }
            int i3 = this.f1715O_0010;
            if (i3 > 0) {
                this.f1715O_0010 = i3 - i;
            }
            O_0029(this.f1710O_0003 - i);
            O_0038(this.f1711O_0006 - i);
        }
    }

    @Override // p_0024.O_0008
    public int O_0016() {
        return O_0001() - this.f1711O_0006;
    }

    public final byte[] O_0017() {
        int iO_0020 = O_0020();
        byte[] bArr = new byte[iO_0020];
        byte[] bArrO_0010 = O_0010();
        if (bArrO_0010 != null) {
            System.arraycopy(bArrO_0010, this.f1710O_0003, bArr, 0, iO_0020);
        } else {
            O_0007(this.f1710O_0003, 0, O_0020(), bArr);
        }
        return bArr;
    }

    public final O_0001 O_0022() {
        if (O_0019()) {
            return this;
        }
        O_0008 o_0008Buffer = buffer();
        if ((this instanceof O_0009) || (o_0008Buffer instanceof O_0009)) {
            return new O_0013(0, O_0020(), 0, O_0017());
        }
        return new O_0004(0, O_0020(), 0, O_0017());
    }

    public final int O_0018() {
        return this.f1710O_0003;
    }

    public final boolean O_0021() {
        return this.f1711O_0006 > this.f1710O_0003;
    }

    public final boolean O_0019() {
        return this.f1708O_0001 <= 0;
    }

    public final int O_0020() {
        return this.f1711O_0006 - this.f1710O_0003;
    }

    public final void O_0025() {
        this.f1715O_0010 = this.f1710O_0003 - 1;
    }

    public final int O_0031() {
        return this.f1715O_0010;
    }

    public final int O_0040(O_0008 o_0008) {
        int i = this.f1711O_0006;
        int iO_0011 = O_0011(i, o_0008);
        O_0038(i + iO_0011);
        return iO_0011;
    }

    public final int O_0026(byte[] bArr) {
        int i = this.f1711O_0006;
        int iO_0002 = O_0002(i, 0, bArr.length, bArr);
        O_0038(i + iO_0002);
        return iO_0002;
    }

    public final void O_0028(byte b) {
        int i = this.f1711O_0006;
        O_0014(i, b);
        O_0038(i + 1);
    }

    public final void O_0029(int i) {
        this.f1710O_0003 = i;
        this.f1712O_0005 = 0;
    }

    public final void O_0030() {
        this.f1715O_0010 = -1;
    }

    public final void O_0038(int i) {
        this.f1711O_0006 = i;
        this.f1712O_0005 = 0;
    }

    public final int O_0041(int i) {
        if (O_0020() < i) {
            i = O_0020();
        }
        O_0029(this.f1710O_0003 + i);
        return i;
    }

    public final O_0008 O_0055() {
        int i = this.f1710O_0003;
        int i2 = this.f1715O_0010;
        int i3 = (i - i2) - 1;
        if (i2 < 0) {
            return null;
        }
        O_0008 o_0008O_0005 = O_0005(i2, i3);
        this.f1715O_0010 = -1;
        return o_0008O_0005;
    }

    public final String O_0043() {
        StringBuilder sbO_0020 = p_0008.O_0001.O_0020("[");
        sbO_0020.append(super.hashCode());
        sbO_0020.append(",");
        sbO_0020.append(buffer().hashCode());
        sbO_0020.append(",m=");
        sbO_0020.append(this.f1715O_0010);
        sbO_0020.append(",g=");
        sbO_0020.append(this.f1710O_0003);
        sbO_0020.append(",p=");
        sbO_0020.append(this.f1711O_0006);
        sbO_0020.append(",c=");
        sbO_0020.append(O_0001());
        sbO_0020.append("]={");
        int i = this.f1715O_0010;
        if (i >= 0) {
            while (i < this.f1710O_0003) {
                org.eclipse.jetty.util.O_0018.O_0006(O_0008(i), sbO_0020);
                i++;
            }
            sbO_0020.append("}{");
        }
        int i2 = this.f1710O_0003;
        int i3 = 0;
        while (i2 < this.f1711O_0006) {
            org.eclipse.jetty.util.O_0018.O_0006(O_0008(i2), sbO_0020);
            int i4 = i3 + 1;
            if (i3 == 50 && this.f1711O_0006 - i2 > 20) {
                sbO_0020.append(" ... ");
                i2 = this.f1711O_0006 - 20;
            }
            i2++;
            i3 = i4;
        }
        sbO_0020.append('}');
        return sbO_0020.toString();
    }

    public final String O_0032(String str) {
        try {
            byte[] bArrO_0010 = O_0010();
            return bArrO_0010 != null ? new String(bArrO_0010, this.f1710O_0003, O_0020(), str) : new String(O_0017(), 0, O_0020(), str);
        } catch (Exception e) {
            ((p_0034.O_0005) f1707O_0014).O_0016(e);
            return new String(O_0017(), 0, O_0020());
        }
    }

    @Override // p_0024.O_0008
    public void clear() {
        this.f1715O_0010 = -1;
        O_0029(0);
        O_0038(0);
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof O_0008)) {
            return false;
        }
        O_0008 o_0008 = (O_0008) obj;
        if ((this instanceof O_0009) || (o_0008 instanceof O_0009)) {
            return O_0006(o_0008);
        }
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
            if (O_0008(i6) != o_0008.O_0008(i4)) {
                return false;
            }
            i5 = i6;
        }
    }

    @Override // p_0024.O_0008
    public byte get() {
        int i = this.f1710O_0003;
        this.f1710O_0003 = i + 1;
        return O_0008(i);
    }

    public int hashCode() {
        if (this.f1712O_0005 == 0 || this.f1713O_0009 != this.f1710O_0003 || this.f1714O_0008 != this.f1711O_0006) {
            int i = this.f1710O_0003;
            byte[] bArrO_0010 = O_0010();
            if (bArrO_0010 != null) {
                int i2 = this.f1711O_0006;
                while (true) {
                    int i3 = i2 - 1;
                    if (i2 <= i) {
                        break;
                    }
                    byte b = bArrO_0010[i3];
                    if (97 <= b && b <= 122) {
                        b = (byte) (b - 32);
                    }
                    this.f1712O_0005 = (this.f1712O_0005 * 31) + b;
                    i2 = i3;
                }
            } else {
                int i4 = this.f1711O_0006;
                while (true) {
                    int i5 = i4 - 1;
                    if (i4 <= i) {
                        break;
                    }
                    byte bO_0008 = O_0008(i5);
                    if (97 <= bO_0008 && bO_0008 <= 122) {
                        bO_0008 = (byte) (bO_0008 - 32);
                    }
                    this.f1712O_0005 = (this.f1712O_0005 * 31) + bO_0008;
                    i4 = i5;
                }
            }
            if (this.f1712O_0005 == 0) {
                this.f1712O_0005 = -1;
            }
            this.f1713O_0009 = this.f1710O_0003;
            this.f1714O_0008 = this.f1711O_0006;
        }
        return this.f1712O_0005;
    }

    public String toString() {
        if (!O_0019()) {
            return new String(O_0017(), 0, O_0020());
        }
        if (this.f1716O_0007 == null) {
            this.f1716O_0007 = new String(O_0017(), 0, O_0020());
        }
        return this.f1716O_0007;
    }

    @Override // p_0024.O_0008
    public O_0008 buffer() {
        return this;
    }
}
