package p_0168;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final byte[] f2137O_0001 = new byte[255];

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final byte[] f2138O_0002 = new byte[16];

    static {
        int i;
        int i2 = 0;
        for (int i3 = 0; i3 < 255; i3++) {
            f2137O_0001[i3] = -1;
        }
        for (int i4 = 57; i4 >= 48; i4--) {
            f2137O_0001[i4] = (byte) (i4 - 48);
        }
        for (int i5 = 70; i5 >= 65; i5--) {
            f2137O_0001[i5] = (byte) (i5 - 55);
        }
        for (int i6 = 102; i6 >= 97; i6--) {
            f2137O_0001[i6] = (byte) (i6 - 87);
        }
        while (true) {
            if (i2 >= 10) {
                break;
            }
            f2138O_0002[i2] = (byte) (i2 + 48);
            i2++;
        }
        for (i = 10; i <= 15; i++) {
            f2138O_0002[i] = (byte) (i + 55);
        }
    }

    public static byte[] O_0001(byte[] bArr) {
        byte b;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        if (length % 2 != 0) {
            return null;
        }
        int i = length / 2;
        byte[] bArr2 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            byte b2 = bArr[i3];
            byte[] bArr3 = f2137O_0001;
            byte b3 = bArr3[b2];
            if (b3 == -1 || (b = bArr3[bArr[i3 + 1]]) == -1) {
                return null;
            }
            bArr2[i2] = (byte) (b | (b3 << 4));
        }
        return bArr2;
    }

    public static byte[] O_0002(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byte[] bArr3 = f2138O_0002;
            bArr2[i2] = bArr3[(bArr[i] >> 4) & 15];
            bArr2[i2 + 1] = bArr3[bArr[i] & 15];
        }
        return bArr2;
    }
}
