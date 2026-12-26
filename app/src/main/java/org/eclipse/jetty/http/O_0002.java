package org.eclipse.jetty.http;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends O_0021 {
    @Override // org.eclipse.jetty.http.O_0021
    public final String O_0001() {
        int i;
        int i2 = this.f4375O_0010;
        int i3 = this.f4376O_0007;
        byte[] bArr = null;
        if (i2 == i3) {
            return null;
        }
        byte[] bArr2 = this.f4368O_0001;
        int i4 = i3 - i2;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            String str = org.eclipse.jetty.util.O_0021.f4495O_0001;
            int i7 = i5 + i2;
            byte bO_0002 = bArr2[i7];
            if (bO_0002 == 37 && (i = i5 + 2) < i4) {
                bO_0002 = (byte) (org.eclipse.jetty.util.O_0018.O_0002(i7 + 1, 2, 16, bArr2) & 255);
                i5 = i;
            } else {
                if (bO_0002 == 59) {
                    i4 = i5;
                    break;
                }
                if (bArr == null) {
                    i6++;
                }
                i5++;
            }
            if (bArr == null) {
                bArr = new byte[i4];
                for (int i8 = 0; i8 < i6; i8++) {
                    bArr[i8] = bArr2[i8 + i2];
                }
            }
            bArr[i6] = bO_0002;
            i6++;
            i5++;
        }
        String str2 = org.eclipse.jetty.util.O_0021.f4495O_0001;
        return bArr == null ? org.eclipse.jetty.util.O_0022.O_0005(str2, bArr2, i2, i4) : org.eclipse.jetty.util.O_0022.O_0005(str2, bArr, 0, i6);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final String O_0003() {
        int i = this.f4372O_0005;
        int i2 = this.f4373O_0009;
        if (i == i2) {
            return null;
        }
        return org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i, i2 - i);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final String O_0006() {
        int i = this.f4375O_0010;
        int i2 = this.f4377O_0012;
        if (i == i2) {
            return null;
        }
        return org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i, i2 - i);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final int O_0005() {
        int i = this.f4373O_0009;
        int i2 = this.f4375O_0010;
        if (i == i2) {
            return -1;
        }
        return org.eclipse.jetty.util.O_0018.O_0002(i + 1, (i2 - i) - 1, 10, this.f4368O_0001);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final String O_0009() {
        int i = this.f4377O_0012;
        int i2 = this.f4378O_0014;
        if (i == i2) {
            return null;
        }
        return org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i + 1, (i2 - i) - 1);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final String O_0008() {
        int i = this.f4370O_0003;
        int i2 = this.f4371O_0006;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        if (i3 == 5) {
            byte[] bArr = this.f4368O_0001;
            if (bArr[i] == 104 && bArr[i + 1] == 116 && bArr[i + 2] == 116 && bArr[i + 3] == 112) {
                return "http";
            }
        }
        if (i3 == 6) {
            byte[] bArr2 = this.f4368O_0001;
            if (bArr2[i] == 104 && bArr2[i + 1] == 116 && bArr2[i + 2] == 116 && bArr2[i + 3] == 112 && bArr2[i + 4] == 115) {
                return "https";
            }
        }
        return org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i, i3 - 1);
    }

    @Override // org.eclipse.jetty.http.O_0021
    public final String toString() {
        if (this.f4369O_0002 == null) {
            byte[] bArr = this.f4368O_0001;
            int i = this.f4370O_0003;
            this.f4369O_0002 = org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, bArr, i, this.f4379O_0013 - i);
        }
        return this.f4369O_0002;
    }
}
