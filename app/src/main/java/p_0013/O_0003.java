package p_0013;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public ByteBuffer f162O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0002 f163O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final byte[] f161O_0001 = new byte[256];

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f164O_0006 = 0;

    public final boolean O_0001() {
        return this.f163O_0003.f151O_0002 != 0;
    }

    public final O_0002 O_0002() {
        byte[] bArr;
        if (this.f162O_0002 == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (O_0001()) {
            return this.f163O_0003;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) O_0003());
        }
        if (sb.toString().startsWith("GIF")) {
            this.f163O_0003.f155O_0009 = this.f162O_0002.getShort();
            this.f163O_0003.f156O_0008 = this.f162O_0002.getShort();
            int iO_0003 = O_0003();
            O_0002 o_0002 = this.f163O_0003;
            o_0002.f157O_0010 = (iO_0003 & 128) != 0;
            o_0002.f158O_0007 = (int) Math.pow(2.0d, (iO_0003 & 7) + 1);
            this.f163O_0003.f159O_0012 = O_0003();
            O_0002 o_00022 = this.f163O_0003;
            O_0003();
            o_00022.getClass();
            if (this.f163O_0003.f157O_0010 && !O_0001()) {
                O_0002 o_00023 = this.f163O_0003;
                o_00023.f150O_0001 = O_0005(o_00023.f158O_0007);
                O_0002 o_00024 = this.f163O_0003;
                o_00024.f160O_0014 = o_00024.f150O_0001[o_00024.f159O_0012];
            }
        } else {
            this.f163O_0003.f151O_0002 = 1;
        }
        if (!O_0001()) {
            boolean z = false;
            while (!z && !O_0001() && this.f163O_0003.f152O_0003 <= Integer.MAX_VALUE) {
                int iO_00032 = O_0003();
                if (iO_00032 == 33) {
                    int iO_00033 = O_0003();
                    if (iO_00033 == 1) {
                        O_0009();
                    } else if (iO_00033 == 249) {
                        this.f163O_0003.f153O_0006 = new O_0001();
                        O_0003();
                        int iO_00034 = O_0003();
                        O_0001 o_0001 = this.f163O_0003.f153O_0006;
                        int i2 = (iO_00034 & 28) >> 2;
                        o_0001.f145O_0008 = i2;
                        if (i2 == 0) {
                            o_0001.f145O_0008 = 1;
                        }
                        o_0001.f144O_0009 = (iO_00034 & 1) != 0;
                        short s = this.f162O_0002.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        O_0001 o_00012 = this.f163O_0003.f153O_0006;
                        o_00012.f147O_0007 = s * 10;
                        o_00012.f146O_0010 = O_0003();
                        O_0003();
                    } else if (iO_00033 == 254) {
                        O_0009();
                    } else if (iO_00033 != 255) {
                        O_0009();
                    } else {
                        O_0006();
                        StringBuilder sb2 = new StringBuilder();
                        int i3 = 0;
                        while (true) {
                            bArr = this.f161O_0001;
                            if (i3 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i3]);
                            i3++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                O_0006();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.f163O_0003.getClass();
                                }
                                if (this.f164O_0006 <= 0) {
                                    break;
                                }
                            } while (!O_0001());
                        } else {
                            O_0009();
                        }
                    }
                } else if (iO_00032 == 44) {
                    O_0002 o_00025 = this.f163O_0003;
                    if (o_00025.f153O_0006 == null) {
                        o_00025.f153O_0006 = new O_0001();
                    }
                    o_00025.f153O_0006.f139O_0001 = this.f162O_0002.getShort();
                    this.f163O_0003.f153O_0006.f140O_0002 = this.f162O_0002.getShort();
                    this.f163O_0003.f153O_0006.f141O_0003 = this.f162O_0002.getShort();
                    this.f163O_0003.f153O_0006.f142O_0006 = this.f162O_0002.getShort();
                    int iO_00035 = O_0003();
                    boolean z2 = (iO_00035 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iO_00035 & 7) + 1);
                    O_0001 o_00013 = this.f163O_0003.f153O_0006;
                    o_00013.f143O_0005 = (iO_00035 & 64) != 0;
                    if (z2) {
                        o_00013.f149O_0014 = O_0005(iPow);
                    } else {
                        o_00013.f149O_0014 = null;
                    }
                    this.f163O_0003.f153O_0006.f148O_0012 = this.f162O_0002.position();
                    O_0003();
                    O_0009();
                    if (!O_0001()) {
                        O_0002 o_00026 = this.f163O_0003;
                        o_00026.f152O_0003++;
                        o_00026.f154O_0005.add(o_00026.f153O_0006);
                    }
                } else if (iO_00032 != 59) {
                    this.f163O_0003.f151O_0002 = 1;
                } else {
                    z = true;
                }
            }
            O_0002 o_00027 = this.f163O_0003;
            if (o_00027.f152O_0003 < 0) {
                o_00027.f151O_0002 = 1;
            }
        }
        return this.f163O_0003;
    }

    public final int O_0003() {
        try {
            return this.f162O_0002.get() & 255;
        } catch (Exception unused) {
            this.f163O_0003.f151O_0002 = 1;
            return 0;
        }
    }

    public final void O_0006() {
        int iO_0003 = O_0003();
        this.f164O_0006 = iO_0003;
        if (iO_0003 <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.f164O_0006;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.f162O_0002.get(this.f161O_0001, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbO_0016 = p_0008.O_0001.O_0016(i, i2, "Error Reading Block n: ", " count: ", " blockSize: ");
                    sbO_0016.append(this.f164O_0006);
                    Log.d("GifHeaderParser", sbO_0016.toString(), e);
                }
                this.f163O_0003.f151O_0002 = 1;
                return;
            }
        }
    }

    public final int[] O_0005(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f162O_0002.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f163O_0003.f151O_0002 = 1;
        }
        return iArr;
    }

    public final void O_0009() {
        int iO_0003;
        do {
            iO_0003 = O_0003();
            this.f162O_0002.position(Math.min(this.f162O_0002.position() + iO_0003, this.f162O_0002.limit()));
        } while (iO_0003 > 0);
    }
}
