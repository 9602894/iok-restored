package p_0013;

import p_0007.O_0009;
import p_0016.O_0008;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int[] f165O_0001;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0009 f167O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ByteBuffer f168O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public byte[] f169O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public short[] f170O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public byte[] f171O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public byte[] f172O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public byte[] f173O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int[] f174O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f175O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public O_0002 f176O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public Bitmap f177O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final boolean f178O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public int f179O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final int f180O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public final int f181O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public final int f182O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public Boolean f183O_0018;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int[] f166O_0002 = new int[256];

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public Bitmap.Config f184O_0021 = Bitmap.Config.ARGB_8888;

    public O_0006(O_0009 o_0009, O_0002 o_0002, ByteBuffer byteBuffer, int i) {
        this.f167O_0003 = o_0009;
        this.f176O_0013 = new O_0002();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                this.f179O_0015 = 0;
                this.f176O_0013 = o_0002;
                this.f175O_0014 = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f168O_0006 = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f168O_0006.order(ByteOrder.LITTLE_ENDIAN);
                this.f178O_0011 = false;
                Iterator it = o_0002.f154O_0005.iterator();
                while (it.hasNext()) {
                    if (((O_0001) it.next()).f145O_0008 == 3) {
                        this.f178O_0011 = true;
                        break;
                    }
                }
                this.f180O_0016 = iHighestOneBit;
                int i2 = o_0002.f155O_0009;
                this.f182O_0022 = i2 / iHighestOneBit;
                int i3 = o_0002.f156O_0008;
                this.f181O_0017 = i3 / iHighestOneBit;
                int i4 = i2 * i3;
                O_0008 o_0008 = (O_0008) this.f167O_0003.f83O_0003;
                this.f173O_0007 = o_0008 == null ? new byte[i4] : (byte[]) o_0008.O_0006(i4, byte[].class);
                O_0009 o_00092 = this.f167O_0003;
                int i5 = this.f182O_0022 * this.f181O_0017;
                O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (O_0008) o_00092.f83O_0003;
                this.f174O_0012 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null ? new int[i5] : (int[]) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.O_0006(i5, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap O_0001() {
        Boolean bool = this.f183O_0018;
        Bitmap bitmapO_0003 = ((p_0016.O_0002) this.f167O_0003.f82O_0002).O_0003(this.f182O_0022, this.f181O_0017, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f184O_0021);
        bitmapO_0003.setHasAlpha(true);
        return bitmapO_0003;
    }

    public final synchronized Bitmap O_0002() {
        try {
            if (this.f176O_0013.f152O_0003 <= 0 || this.f175O_0014 < 0) {
                if (Log.isLoggable("O_0006", 3)) {
                    Log.d("O_0006", "Unable to decode frame, frameCount=" + this.f176O_0013.f152O_0003 + ", framePointer=" + this.f175O_0014);
                }
                this.f179O_0015 = 1;
            }
            int i = this.f179O_0015;
            if (i != 1 && i != 2) {
                this.f179O_0015 = 0;
                if (this.f169O_0005 == null) {
                    O_0008 o_0008 = (O_0008) this.f167O_0003.f83O_0003;
                    this.f169O_0005 = o_0008 == null ? new byte[255] : (byte[]) o_0008.O_0006(255, byte[].class);
                }
                O_0001 o_0001 = (O_0001) this.f176O_0013.f154O_0005.get(this.f175O_0014);
                int i2 = this.f175O_0014 - 1;
                O_0001 o_00012 = i2 >= 0 ? (O_0001) this.f176O_0013.f154O_0005.get(i2) : null;
                int[] iArr = o_0001.f149O_0014;
                if (iArr == null) {
                    iArr = this.f176O_0013.f150O_0001;
                }
                this.f165O_0001 = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("O_0006", 3)) {
                        Log.d("O_0006", "No valid color table found for frame #" + this.f175O_0014);
                    }
                    this.f179O_0015 = 1;
                    return null;
                }
                if (o_0001.f144O_0009) {
                    System.arraycopy(iArr, 0, this.f166O_0002, 0, iArr.length);
                    int[] iArr2 = this.f166O_0002;
                    this.f165O_0001 = iArr2;
                    iArr2[o_0001.f146O_0010] = 0;
                    if (o_0001.f145O_0008 == 2 && this.f175O_0014 == 0) {
                        this.f183O_0018 = Boolean.TRUE;
                    }
                }
                return O_0006(o_0001, o_00012);
            }
            if (Log.isLoggable("O_0006", 3)) {
                Log.d("O_0006", "Unable to decode frame, status=" + this.f179O_0015);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void O_0003(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f184O_0021 = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v32, types: [short] */
    /* JADX WARN: Type inference failed for: r5v34 */
    public final Bitmap O_0006(O_0001 o_0001, O_0001 o_00012) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s;
        int i9;
        Bitmap bitmap;
        int i10;
        int[] iArr = this.f174O_0012;
        O_0009 o_0009 = this.f167O_0003;
        if (o_00012 == null) {
            Bitmap bitmap2 = this.f177O_0004;
            if (bitmap2 != null) {
                ((p_0016.O_0002) o_0009.f82O_0002).O_0006(bitmap2);
            }
            this.f177O_0004 = null;
            Arrays.fill(iArr, 0);
        }
        if (o_00012 != null && o_00012.f145O_0008 == 3 && this.f177O_0004 == null) {
            Arrays.fill(iArr, 0);
        }
        if (o_00012 != null && (i9 = o_00012.f145O_0008) > 0) {
            if (i9 == 2) {
                if (o_0001.f144O_0009) {
                    i10 = 0;
                } else {
                    O_0002 o_0002 = this.f176O_0013;
                    i10 = o_0002.f160O_0014;
                    if (o_0001.f149O_0014 != null && o_0002.f159O_0012 == o_0001.f146O_0010) {
                        i10 = 0;
                    }
                }
                int i11 = o_00012.f142O_0006;
                int i12 = this.f180O_0016;
                int i13 = i11 / i12;
                int i14 = o_00012.f140O_0002 / i12;
                int i15 = o_00012.f141O_0003 / i12;
                int i16 = o_00012.f139O_0001 / i12;
                int i17 = this.f182O_0022;
                int i18 = (i14 * i17) + i16;
                int i19 = (i13 * i17) + i18;
                while (i18 < i19) {
                    int i20 = i18 + i15;
                    for (int i21 = i18; i21 < i20; i21++) {
                        iArr[i21] = i10;
                    }
                    i18 += this.f182O_0022;
                }
            } else if (i9 == 3 && (bitmap = this.f177O_0004) != null) {
                int i22 = this.f182O_0022;
                bitmap.getPixels(iArr, 0, i22, 0, 0, i22, this.f181O_0017);
            }
        }
        this.f168O_0006.position(o_0001.f148O_0012);
        int i23 = o_0001.f141O_0003 * o_0001.f142O_0006;
        byte[] bArr = this.f173O_0007;
        if (bArr == null || bArr.length < i23) {
            O_0008 o_0008 = (O_0008) o_0009.f83O_0003;
            this.f173O_0007 = o_0008 == null ? new byte[i23] : (byte[]) o_0008.O_0006(i23, byte[].class);
        }
        byte[] bArr2 = this.f173O_0007;
        if (this.f170O_0009 == null) {
            this.f170O_0009 = new short[4096];
        }
        short[] sArr = this.f170O_0009;
        if (this.f171O_0008 == null) {
            this.f171O_0008 = new byte[4096];
        }
        byte[] bArr3 = this.f171O_0008;
        if (this.f172O_0010 == null) {
            this.f172O_0010 = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        byte[] bArr4 = this.f172O_0010;
        int i24 = this.f168O_0006.get() & 255;
        int i25 = 1 << i24;
        int i26 = i25 + 1;
        int i27 = i25 + 2;
        int i28 = i24 + 1;
        int i29 = (1 << i28) - 1;
        for (int i30 = 0; i30 < i25; i30++) {
            sArr[i30] = 0;
            bArr3[i30] = (byte) i30;
        }
        byte[] bArr5 = this.f169O_0005;
        int i31 = i28;
        int i32 = i27;
        int i33 = i29;
        int i34 = 0;
        int i35 = -1;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        while (i34 < i23) {
            if (i36 == 0) {
                int i43 = this.f168O_0006.get() & 255;
                if (i43 > 0) {
                    ByteBuffer byteBuffer = this.f168O_0006;
                    byteBuffer.get(this.f169O_0005, 0, Math.min(i43, byteBuffer.remaining()));
                }
                if (i43 <= 0) {
                    this.f179O_0015 = 3;
                    break;
                }
                i36 = i43;
                i37 = 0;
            } else {
                i28 = i28;
                i34 = i34;
            }
            i39 += (bArr5[i37] & 255) << i38;
            i37++;
            i36--;
            i35 = i35;
            int i44 = i38 + 8;
            i32 = i32;
            i31 = i31;
            i34 = i34;
            bArr5 = bArr5;
            i41 = i41;
            while (true) {
                if (i44 < i31) {
                    i38 = i44;
                    break;
                }
                iArr = iArr;
                int i45 = i39 & i33;
                i39 >>= i31;
                i44 -= i31;
                if (i45 == i25) {
                    i32 = i27;
                    i33 = i29;
                    i31 = i28;
                    i35 = -1;
                } else {
                    if (i45 == i26) {
                        iArr = iArr;
                        i38 = i44;
                        break;
                    }
                    if (i35 == -1) {
                        bArr2[i40] = bArr3[i45];
                        i40++;
                        i34++;
                        i41 = i45;
                        i35 = i41;
                        i44 = i44;
                    } else {
                        if (i45 >= i32) {
                            bArr4[i42] = (byte) i41;
                            i42++;
                            s = (short) i35;
                        } else {
                            s = (short) i45;
                        }
                        while (s >= i25) {
                            bArr4[i42] = bArr3[s];
                            i42++;
                            s = sArr[s];
                        }
                        int i46 = bArr3[s] & 255;
                        byte b = (byte) i46;
                        bArr2[i40] = b;
                        while (true) {
                            i40++;
                            i34++;
                            if (i42 <= 0) {
                                break;
                            }
                            i42--;
                            bArr2[i40] = bArr4[i42];
                        }
                        if (i32 < 4096) {
                            sArr[i32] = (short) i35;
                            bArr3[i32] = b;
                            i32++;
                            if ((i32 & i33) == 0 && i32 < 4096) {
                                i31++;
                                i33 += i32;
                            }
                        }
                        i35 = i45;
                        i44 = i44;
                        i41 = i46;
                    }
                }
            }
        }
        int[] iArr2 = iArr;
        Arrays.fill(bArr2, i40, i23, (byte) 0);
        if (o_0001.f143O_0005 || this.f180O_0016 != 1) {
            int[] iArr3 = this.f174O_0012;
            int i47 = o_0001.f142O_0006;
            int i48 = this.f180O_0016;
            int i49 = i47 / i48;
            int i50 = o_0001.f140O_0002 / i48;
            int i51 = o_0001.f141O_0003 / i48;
            int i52 = o_0001.f139O_0001 / i48;
            boolean z = this.f175O_0014 == 0;
            int i53 = this.f182O_0022;
            int i54 = this.f181O_0017;
            byte[] bArr6 = this.f173O_0007;
            int[] iArr4 = this.f165O_0001;
            Boolean bool = this.f183O_0018;
            int i55 = 0;
            int i56 = 0;
            int i57 = 1;
            int i58 = 8;
            while (i55 < i49) {
                Boolean bool2 = bool;
                if (o_0001.f143O_0005) {
                    if (i56 >= i49) {
                        int i59 = i57 + 1;
                        i = i49;
                        if (i59 == 2) {
                            i57 = i59;
                            i56 = 4;
                        } else if (i59 == 3) {
                            i57 = i59;
                            i56 = 2;
                            i58 = 4;
                        } else if (i59 != 4) {
                            i57 = i59;
                        } else {
                            i57 = i59;
                            i56 = 1;
                            i58 = 2;
                        }
                    } else {
                        i = i49;
                    }
                    i2 = i56 + i58;
                } else {
                    i = i49;
                    i2 = i56;
                    i56 = i55;
                }
                int i60 = i56 + i50;
                boolean z2 = i48 == 1;
                if (i60 < i54) {
                    int i61 = i60 * i53;
                    int i62 = i61 + i52;
                    int i63 = i62 + i51;
                    int i64 = i61 + i53;
                    if (i64 < i63) {
                        i63 = i64;
                    }
                    int i65 = i55 * i48 * o_0001.f141O_0003;
                    if (z2) {
                        bool = bool2;
                        int i66 = i62;
                        while (i66 < i63) {
                            int i67 = i51;
                            int i68 = iArr4[bArr6[i65] & 255];
                            if (i68 != 0) {
                                iArr3[i66] = i68;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i65 += i48;
                            i66++;
                            i51 = i67;
                        }
                        i3 = i51;
                    } else {
                        i3 = i51;
                        int i69 = ((i63 - i62) * i48) + i65;
                        bool = bool2;
                        int i70 = i62;
                        while (i70 < i63) {
                            int i71 = i63;
                            int i72 = o_0001.f141O_0003;
                            int i73 = i52;
                            int i74 = i53;
                            int i75 = i65;
                            int i76 = 0;
                            int i77 = 0;
                            int i78 = 0;
                            int i79 = 0;
                            int i80 = 0;
                            while (true) {
                                if (i75 >= this.f180O_0016 + i65) {
                                    i7 = i54;
                                    break;
                                }
                                byte[] bArr7 = this.f173O_0007;
                                i7 = i54;
                                if (i75 >= bArr7.length || i75 >= i69) {
                                    break;
                                }
                                int i81 = this.f165O_0001[bArr7[i75] & 255];
                                if (i81 != 0) {
                                    i76 += (i81 >> 24) & 255;
                                    i77 += (i81 >> 16) & 255;
                                    i78 += (i81 >> 8) & 255;
                                    i79 += i81 & 255;
                                    i80++;
                                }
                                i75++;
                                i54 = i7;
                            }
                            int i82 = i72 + i65;
                            for (int i83 = i82; i83 < this.f180O_0016 + i82; i83++) {
                                byte[] bArr8 = this.f173O_0007;
                                if (i83 >= bArr8.length || i83 >= i69) {
                                    break;
                                }
                                int i84 = this.f165O_0001[bArr8[i83] & 255];
                                if (i84 != 0) {
                                    i76 += (i84 >> 24) & 255;
                                    i77 += (i84 >> 16) & 255;
                                    i78 += (i84 >> 8) & 255;
                                    i79 += i84 & 255;
                                    i80++;
                                }
                            }
                            int i85 = i80 == 0 ? 0 : ((i76 / i80) << 24) | ((i77 / i80) << 16) | ((i78 / i80) << 8) | (i79 / i80);
                            if (i85 != 0) {
                                iArr3[i70] = i85;
                            } else if (z && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i65 += i48;
                            i70++;
                            i63 = i71;
                            i52 = i73;
                            i53 = i74;
                            i54 = i7;
                        }
                    }
                    i4 = i52;
                    i5 = i53;
                    i6 = i54;
                } else {
                    i3 = i51;
                    i4 = i52;
                    i5 = i53;
                    i6 = i54;
                    bool = bool2;
                }
                i55++;
                i49 = i;
                i56 = i2;
                i50 = i50;
                i51 = i3;
                i52 = i4;
                i53 = i5;
                i54 = i6;
            }
            Boolean bool3 = bool;
            if (this.f183O_0018 == null) {
                this.f183O_0018 = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
            }
        } else {
            int[] iArr5 = this.f174O_0012;
            int i86 = o_0001.f142O_0006;
            int i87 = o_0001.f140O_0002;
            int i88 = o_0001.f141O_0003;
            int i89 = o_0001.f139O_0001;
            boolean z3 = this.f175O_0014 == 0;
            int i90 = this.f182O_0022;
            byte[] bArr9 = this.f173O_0007;
            int[] iArr6 = this.f165O_0001;
            byte b2 = -1;
            for (int i91 = 0; i91 < i86; i91++) {
                int i92 = (i91 + i87) * i90;
                int i93 = i92 + i89;
                int i94 = i93 + i88;
                int i95 = i92 + i90;
                if (i95 < i94) {
                    i94 = i95;
                }
                int i96 = o_0001.f141O_0003 * i91;
                while (i93 < i94) {
                    int i97 = i86;
                    byte b3 = bArr9[i96];
                    int i98 = i87;
                    int i99 = b3 & 255;
                    if (i99 != b2) {
                        int i100 = iArr6[i99];
                        if (i100 != 0) {
                            iArr5[i93] = i100;
                        } else {
                            b2 = b3;
                        }
                    }
                    i96++;
                    i93++;
                    i86 = i97;
                    i87 = i98;
                }
            }
            Boolean bool4 = this.f183O_0018;
            this.f183O_0018 = Boolean.valueOf((bool4 != null && bool4.booleanValue()) || (this.f183O_0018 == null && z3 && b2 != -1));
        }
        if (this.f178O_0011 && ((i8 = o_0001.f145O_0008) == 0 || i8 == 1)) {
            if (this.f177O_0004 == null) {
                this.f177O_0004 = O_0001();
            }
            Bitmap bitmap3 = this.f177O_0004;
            int i101 = this.f182O_0022;
            bitmap3.setPixels(iArr2, 0, i101, 0, 0, i101, this.f181O_0017);
        }
        Bitmap bitmapO_0001 = O_0001();
        int i102 = this.f182O_0022;
        bitmapO_0001.setPixels(iArr2, 0, i102, 0, 0, i102, this.f181O_0017);
        return bitmapO_0001;
    }
}
