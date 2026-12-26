package p_0020;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O_0022 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0004.O_0014 f604O_0009 = p_0004.O_0014.O_0001(p_0004.O_0002.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0004.O_0014 f605O_0008 = new p_0004.O_0014("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, p_0004.O_0014.f196O_0005);

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final p_0004.O_0014 f606O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0004.O_0014 f607O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final Set f608O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0004.O_0007 f609O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static final ArrayDeque f610O_0013;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0016.O_0002 f611O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final DisplayMetrics f612O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0016.O_0008 f613O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f614O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0031 f615O_0005 = O_0031.O_0001();

    static {
        O_0015 o_0015 = O_0015.f595O_0002;
        Boolean bool = Boolean.FALSE;
        f606O_0010 = p_0004.O_0014.O_0001(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f607O_0007 = p_0004.O_0014.O_0001(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f608O_0012 = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f609O_0014 = new p_0004.O_0007(10);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = p_0032.O_0016.f831O_0001;
        f610O_0013 = new ArrayDeque(0);
    }

    public O_0022(ArrayList arrayList, DisplayMetrics displayMetrics, p_0016.O_0002 o_0002, p_0016.O_0008 o_0008) {
        this.f614O_0006 = arrayList;
        p_0032.O_0010.O_0003(displayMetrics, "Argument must not be null");
        this.f612O_0002 = displayMetrics;
        p_0032.O_0010.O_0003(o_0002, "Argument must not be null");
        this.f611O_0001 = o_0002;
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        this.f613O_0003 = o_0008;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap O_0003(p_0015.O_0008 r9, android.graphics.BitmapFactory.Options r10, p_0020.O_0017 r11, p_0016.O_0002 r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != null) goto L22
            r11.O_0008()
            int r1 = r9.f231O_0001
            switch(r1) {
                case 3: goto L22;
                case 4: goto Lf;
                default: goto Le;
            }
        Le:
            goto L22
        Lf:
            java.lang.Object r1 = r9.f232O_0002
            com.bumptech.glide.load.data.O_0010 r1 = (com.bumptech.glide.load.data.O_0010) r1
            java.lang.Object r1 = r1.f2901O_0002
            p_0020.O_0026 r1 = (p_0020.O_0026) r1
            monitor-enter(r1)
            byte[] r2 = r1.f628O_0001     // Catch: java.lang.Throwable -> L1f
            int r2 = r2.length     // Catch: java.lang.Throwable -> L1f
            r1.f630O_0003 = r2     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)
            goto L22
        L1f:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r9
        L22:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = p_0020.O_0029.f635O_0002
            r4.lock()
            android.graphics.Bitmap r9 = r9.O_0004(r10)     // Catch: java.lang.Throwable -> L35 java.lang.IllegalArgumentException -> L37
            r4.unlock()
            return r9
        L35:
            r9 = move-exception
            goto L7e
        L37:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L35
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = p_0008.O_0001.O_0016(r1, r2, r6, r7, r8)     // Catch: java.lang.Throwable -> L35
            r1.append(r3)     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L35
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = O_0006(r2)     // Catch: java.lang.Throwable -> L35
            r1.append(r2)     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L35
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L35
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L35
            if (r1 == null) goto L68
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L35
        L68:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L35
            if (r0 == null) goto L7d
            r12.O_0006(r0)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L7c
            r0 = 0
            r10.inBitmap = r0     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L7c
            android.graphics.Bitmap r9 = O_0003(r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L7c
            java.util.concurrent.locks.Lock r10 = p_0020.O_0029.f635O_0002
            r10.unlock()
            return r9
        L7c:
            throw r5     // Catch: java.lang.Throwable -> L35
        L7d:
            throw r5     // Catch: java.lang.Throwable -> L35
        L7e:
            java.util.concurrent.locks.Lock r10 = p_0020.O_0029.f635O_0002
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p_0020.O_0022.O_0003(p_0015.O_0008, android.graphics.BitmapFactory$Options, p_0020.O_0017, p_0016.O_0002):android.graphics.Bitmap");
    }

    public static String O_0006(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void O_0005(BitmapFactory.Options options) {
        O_0009(options);
        ArrayDeque arrayDeque = f610O_0013;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void O_0009(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final O_0006 O_0001(p_0015.O_0008 o_0008, int i, int i2, p_0004.O_0013 o_0013, O_0017 o_0017) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        byte[] bArr = (byte[]) this.f613O_0003.O_0006(65536, byte[].class);
        synchronized (O_0022.class) {
            ArrayDeque arrayDeque = f610O_0013;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                O_0009(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        p_0004.O_0002 o_0002 = (p_0004.O_0002) o_0013.O_0003(f604O_0009);
        p_0004.O_0004 o_0004 = (p_0004.O_0004) o_0013.O_0003(f605O_0008);
        O_0015 o_0015 = (O_0015) o_0013.O_0003(O_0015.f600O_0008);
        boolean zBooleanValue = ((Boolean) o_0013.O_0003(f606O_0010)).booleanValue();
        p_0004.O_0014 o_0014 = f607O_0007;
        try {
            try { return O_0006.O_0002(this.f611O_0001, O_0002(o_0008, options2, o_0015, o_0002, o_0004, o_0013.O_0003(o_0014) != null && ((Boolean) o_0013.O_0003(o_0014)).booleanValue(), i, i2, zBooleanValue, o_0017)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } finally {
            O_0005(options2);
            this.f613O_0003.O_0010(bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    /* JADX WARN: Code duplicated, block: B:105:0x020b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0213  */
    /* JADX WARN: Code duplicated, block: B:127:0x0282  */
    /* JADX WARN: Code duplicated, block: B:128:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:135:0x02be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:143:0x0338  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x03df  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:159:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:169:0x040f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0412  */
    /* JADX WARN: Code duplicated, block: B:173:0x041a  */
    /* JADX WARN: Code duplicated, block: B:174:0x041e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0430  */
    /* JADX WARN: Code duplicated, block: B:182:0x0434  */
    /* JADX WARN: Code duplicated, block: B:186:0x043c  */
    /* JADX WARN: Code duplicated, block: B:188:0x043f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0445  */
    /* JADX WARN: Code duplicated, block: B:192:0x0473  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:208:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:217:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:220:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:223:0x050a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x050c  */
    /* JADX WARN: Code duplicated, block: B:227:0x0526  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:231:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:235:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:236:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:238:0x05db  */
    /* JADX WARN: Code duplicated, block: B:239:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:240:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:241:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:244:0x061f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0624  */
    /* JADX WARN: Code duplicated, block: B:249:0x0644  */
    /* JADX WARN: Code duplicated, block: B:250:0x0648 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:254:0x03ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x0526, please report this as an issue */
    public final Bitmap O_0002(p_0015.O_0008 o_0008, BitmapFactory.Options options, O_0015 o_0015, p_0004.O_0002 o_0002, p_0004.O_0004 o_0004, boolean z, int i, int i2, boolean z2, O_0017 o_0017) throws Throwable {
        String str;
        boolean z3 = false;
        int iO_0003;
        int iO_0013 = 0;
        int i3;
        boolean z4;
        String str2;
        int i4;
        boolean zO_0003;
        boolean zHasAlpha;
        Bitmap.Config config;
        int i5;
        int i6;
        boolean z5;
        float f;
        int i7;
        int iRound;
        int iRound2;
        String str3;
        int i8;
        p_0016.O_0002 o_00022;
        Bitmap bitmapO_0003;
        Matrix matrix;
        Bitmap.Config config2;
        Bitmap bitmap;
        boolean z6;
        ColorSpace.Named named;
        Bitmap.Config config3 = null;
        int i9;
        int i10;
        String str4;
        int iMax = 0;
        p_0016.O_0002 o_00023 = null;
        int iFloor;
        int iFloor2;
        double dO_0002;
        double d;
        double d2;
        int i11;
        int i12;
        O_0026 o_0026;
        int i13 = p_0032.O_0012.f820O_0002;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        p_0016.O_0002 o_00024 = this.f611O_0001;
        O_0003(o_0008, options, o_0017, o_00024);
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i14 = iArr[0];
        int i15 = iArr[1];
        String str5 = options.outMimeType;
        boolean z7 = (i14 == -1 || i15 == -1) ? false : z;
        switch (o_0008.f231O_0001) {
            case 3:
                str = str5;
                z3 = z7;
                ByteBuffer byteBufferO_0003 = p_0032.O_0003.O_0003((ByteBuffer) o_0008.f232O_0002);
                p_0016.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (p_0016.O_0008) o_0008.f234O_0006;
                if (byteBufferO_0003 == null) {
                    iO_0003 = -1;
                } else {
                    ArrayList arrayList = (ArrayList) o_0008.f233O_0003;
                    int size = arrayList.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 < size) {
                            try {
                                iO_0003 = ((p_0004.O_0008) arrayList.get(i16)).O_0003(byteBufferO_0003, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
                                if (iO_0003 == -1) {
                                    i16++;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            iO_0003 = -1;
                        }
                    }
                }
                iO_0013 = iO_0003;
                break;
            case 4:
                str = str5;
                z3 = z7;
                O_0026 o_00262 = (O_0026) ((com.bumptech.glide.load.data.O_0010) o_0008.f232O_0002).f2901O_0002;
                o_00262.reset();
                iO_0013 = p_0050.O_0003.O_0013((ArrayList) o_0008.f234O_0006, o_00262, (p_0016.O_0008) o_0008.f233O_0003);
                break;
            default:
                com.bumptech.glide.load.data.O_0010 o_0010 = (com.bumptech.glide.load.data.O_0010) o_0008.f234O_0006;
                p_0016.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = (p_0016.O_0008) o_0008.f232O_0002;
                str = str5;
                ArrayList arrayList2 = (ArrayList) o_0008.f233O_0003;
                int size2 = arrayList2.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size2) {
                        z3 = z7;
                        iO_0013 = -1;
                    } else {
                        int i18 = size2;
                        p_0004.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = (p_0004.O_0008) arrayList2.get(i17);
                        ArrayList arrayList3 = arrayList2;
                        try {
                            z3 = z7;
                            O_0026 o_00263 = new O_0026(new FileInputStream(o_0010.O_0005().getFileDescriptor()), o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);
                            try {
                                iO_0013 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.O_0006(o_00263, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);
                                o_00263.O_0002();
                                o_0010.O_0005();
                                if (iO_0013 == -1) {
                                    i17++;
                                    size2 = i18;
                                    arrayList2 = arrayList3;
                                    z7 = z3;
                                }
                            } catch (Throwable th2) {
                                o_0026 = o_00263;
                                if (o_0026 != null) {
                                    o_0026.O_0002();
                                }
                                o_0010.O_0005();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            o_0026 = null;
                        }
                    }
                    break;
                }
                break;
        }
        switch (iO_0013) {
            case 3:
            case 4:
                i3 = 180;
                break;
            case 5:
            case 6:
                i3 = 90;
                break;
            case 7:
            case 8:
                i3 = 270;
                break;
            default:
                i3 = 0;
                break;
        }
        switch (iO_0013) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z4 = true;
                break;
            default:
                z4 = false;
                break;
        }
        int i19 = i == Integer.MIN_VALUE ? (i3 == 90 || i3 == 270) ? i15 : i14 : i;
        int i20 = i2 == Integer.MIN_VALUE ? (i3 == 90 || i3 == 270) ? i14 : i15 : i2;
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0016 = o_0008.O_0016();
        int i21 = iO_0013;
        String str6 = ", density: ";
        String str7 = "x";
        String str8 = "Downsampler";
        boolean z8 = z4;
        if (i14 > 0) {
            if (i15 <= 0) {
                i4 = 3;
                str2 = ", target density: ";
            } else {
                if (i3 == 90 || i3 == 270) {
                    i9 = i15;
                    i10 = i14;
                } else {
                    i10 = i15;
                    i9 = i14;
                }
                float fO_0002 = o_0015.O_0002(i9, i10, i19, i20);
                if (fO_0002 <= 0.0f) {
                    throw new IllegalArgumentException("Cannot scale with factor: " + fO_0002 + " from: " + o_0015 + ", source: [" + i14 + "x" + i15 + "], target: [" + i19 + "x" + i20 + "]");
                }
                int i22 = i3;
                O_0016 o_0016O_0001 = o_0015.O_0001(i9, i10, i19, i20);
                if (o_0016O_0001 == null) {
                    throw new IllegalArgumentException("Cannot round with null rounding");
                }
                float f2 = i9;
                i20 = i20;
                i19 = i19;
                float f3 = i10;
                int i23 = i9 / ((int) (((double) (fO_0002 * f2)) + 0.5d));
                int i24 = i10 / ((int) (((double) (fO_0002 * f3)) + 0.5d));
                O_0016 o_0016 = O_0016.MEMORY;
                int iMax2 = o_0016O_0001 == o_0016 ? Math.max(i23, i24) : Math.min(i23, i24);
                int i25 = Build.VERSION.SDK_INT;
                if (i25 <= 23) {
                    str4 = "Downsampler";
                    if (f608O_0012.contains(options.outMimeType)) {
                        iMax = 1;
                    }
                    options.inSampleSize = iMax;
                    if (imageHeaderParser$ImageTypeO_0016 == ImageHeaderParser$ImageType.JPEG) {
                        float fMin = Math.min(iMax, 8);
                        iFloor = (int) Math.ceil(f2 / fMin);
                        iFloor2 = (int) Math.ceil(f3 / fMin);
                        i12 = iMax / 8;
                        if (i12 > 0) {
                            iFloor /= i12;
                            iFloor2 /= i12;
                        }
                    } else {
                        if (imageHeaderParser$ImageTypeO_0016 != ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeO_0016 == ImageHeaderParser$ImageType.PNG_A) {
                            o_00023 = o_00024;
                            float f4 = iMax;
                            iFloor = (int) Math.floor(f2 / f4);
                            iFloor2 = (int) Math.floor(f3 / f4);
                        } else if (imageHeaderParser$ImageTypeO_0016.isWebp()) {
                            if (i25 >= 24) {
                                float f5 = iMax;
                                iFloor = Math.round(f2 / f5);
                                iFloor2 = Math.round(f3 / f5);
                            } else {
                                float f6 = iMax;
                                iFloor = (int) Math.floor(f2 / f6);
                                iFloor2 = (int) Math.floor(f3 / f6);
                            }
                        } else if (i9 % iMax == 0 && i10 % iMax == 0) {
                            iFloor = i9 / iMax;
                            iFloor2 = i10 / iMax;
                        } else {
                            options.inJustDecodeBounds = true;
                            o_00023 = o_00024;
                            O_0003(o_0008, options, o_0017, o_00023);
                            options.inJustDecodeBounds = false;
                            int[] iArr2 = {options.outWidth, options.outHeight};
                            int i26 = iArr2[0];
                            iFloor2 = iArr2[1];
                            iFloor = i26;
                        }
                        dO_0002 = o_0015.O_0002(iFloor, iFloor2, i19, i20);
                        if (dO_0002 <= 1.0d) {
                            d = dO_0002;
                        } else {
                            d = 1.0d / dO_0002;
                        }
                        int iRound3 = (int) Math.round(d * 2.147483647E9d);
                        int i27 = (int) ((((double) iRound3) * dO_0002) + 0.5d);
                        o_00024 = o_00023;
                        options.inTargetDensity = (int) (((dO_0002 / ((double) (i27 / iRound3))) * ((double) i27)) + 0.5d);
                        if (dO_0002 <= 1.0d) {
                            d2 = dO_0002;
                        } else {
                            d2 = 1.0d / dO_0002;
                        }
                        int iRound4 = (int) Math.round(d2 * 2.147483647E9d);
                        options.inDensity = iRound4;
                        i11 = options.inTargetDensity;
                        if (i11 > 0 || iRound4 <= 0 || i11 == iRound4) {
                            options.inTargetDensity = 0;
                            options.inDensity = 0;
                        } else {
                            options.inScaled = true;
                        }
                        str8 = str4;
                        if (Log.isLoggable(str8, 2)) {
                            str7 = "x";
                            i15 = i15;
                            i14 = i14;
                            StringBuilder sbO_0016 = p_0008.O_0001.O_0016(i14, i15, "Calculate scaling, source: [", str7, "], degreesToRotate: ");
                            sbO_0016.append(i22);
                            sbO_0016.append(", target: [");
                            sbO_0016.append(i19);
                            sbO_0016.append(str7);
                            sbO_0016.append(i20);
                            sbO_0016.append("], power of two scaled: [");
                            sbO_0016.append(iFloor);
                            sbO_0016.append(str7);
                            sbO_0016.append(iFloor2);
                            sbO_0016.append("], exact scale factor: ");
                            sbO_0016.append(fO_0002);
                            sbO_0016.append(", power of 2 sample size: ");
                            sbO_0016.append(iMax);
                            sbO_0016.append(", adjusted scale factor: ");
                            sbO_0016.append(dO_0002);
                            str2 = ", target density: ";
                            sbO_0016.append(str2);
                            sbO_0016.append(options.inTargetDensity);
                            str6 = ", density: ";
                            sbO_0016.append(str6);
                            sbO_0016.append(options.inDensity);
                            Log.v(str8, sbO_0016.toString());
                        } else {
                            str6 = str6;
                            str2 = ", target density: ";
                            str7 = "x";
                            i15 = i15;
                            i14 = i14;
                        }
                    }
                    o_00023 = o_00024;
                    dO_0002 = o_0015.O_0002(iFloor, iFloor2, i19, i20);
                    if (dO_0002 <= 1.0d) {
                        d = dO_0002;
                    } else {
                        d = 1.0d / dO_0002;
                    }
                    int iRound5 = (int) Math.round(d * 2.147483647E9d);
                    int i28 = (int) ((((double) iRound5) * dO_0002) + 0.5d);
                    o_00024 = o_00023;
                    options.inTargetDensity = (int) (((dO_0002 / ((double) (i28 / iRound5))) * ((double) i28)) + 0.5d);
                    if (dO_0002 <= 1.0d) {
                        d2 = dO_0002;
                    } else {
                        d2 = 1.0d / dO_0002;
                    }
                    int iRound6 = (int) Math.round(d2 * 2.147483647E9d);
                    options.inDensity = iRound6;
                    i11 = options.inTargetDensity;
                    if (i11 > 0) {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    str8 = str4;
                    if (Log.isLoggable(str8, 2)) {
                        str7 = "x";
                        i15 = i15;
                        i14 = i14;
                        StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0001 = p_0008.O_0001.O_0016(i14, i15, "Calculate scaling, source: [", str7, "], degreesToRotate: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(i22);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(", target: [");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(i19);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(str7);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(i20);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append("], power of two scaled: [");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(iFloor);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(str7);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(iFloor2);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append("], exact scale factor: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(fO_0002);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(", power of 2 sample size: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(iMax);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(", adjusted scale factor: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(dO_0002);
                        str2 = ", target density: ";
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(str2);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(options.inTargetDensity);
                        str6 = ", density: ";
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(str6);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.append(options.inDensity);
                        Log.v(str8, sbO00000OOoOOO00O00o0ooooooooO000ooooO0001.toString());
                    } else {
                        str6 = str6;
                        str2 = ", target density: ";
                        str7 = "x";
                        i15 = i15;
                        i14 = i14;
                    }
                } else {
                    str4 = "Downsampler";
                }
                iMax = Math.max(1, Integer.highestOneBit(iMax2));
                if (o_0016O_0001 == o_0016 && iMax < 1.0f / fO_0002) {
                    iMax <<= 1;
                }
                options.inSampleSize = iMax;
                if (imageHeaderParser$ImageTypeO_0016 == ImageHeaderParser$ImageType.JPEG) {
                    float fMin2 = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f2 / fMin2);
                    iFloor2 = (int) Math.ceil(f3 / fMin2);
                    i12 = iMax / 8;
                    if (i12 > 0) {
                        iFloor /= i12;
                        iFloor2 /= i12;
                    }
                } else {
                    if (imageHeaderParser$ImageTypeO_0016 != ImageHeaderParser$ImageType.PNG) {
                        o_00023 = o_00024;
                        float f7 = iMax;
                        iFloor = (int) Math.floor(f2 / f7);
                        iFloor2 = (int) Math.floor(f3 / f7);
                    } else {
                        o_00023 = o_00024;
                        float f8 = iMax;
                        iFloor = (int) Math.floor(f2 / f8);
                        iFloor2 = (int) Math.floor(f3 / f8);
                    }
                    dO_0002 = o_0015.O_0002(iFloor, iFloor2, i19, i20);
                    if (dO_0002 <= 1.0d) {
                        d = dO_0002;
                    } else {
                        d = 1.0d / dO_0002;
                    }
                    int iRound7 = (int) Math.round(d * 2.147483647E9d);
                    int i29 = (int) ((((double) iRound7) * dO_0002) + 0.5d);
                    o_00024 = o_00023;
                    options.inTargetDensity = (int) (((dO_0002 / ((double) (i29 / iRound7))) * ((double) i29)) + 0.5d);
                    if (dO_0002 <= 1.0d) {
                        d2 = dO_0002;
                    } else {
                        d2 = 1.0d / dO_0002;
                    }
                    int iRound8 = (int) Math.round(d2 * 2.147483647E9d);
                    options.inDensity = iRound8;
                    i11 = options.inTargetDensity;
                    if (i11 > 0) {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    str8 = str4;
                    if (Log.isLoggable(str8, 2)) {
                        str7 = "x";
                        i15 = i15;
                        i14 = i14;
                        StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0002 = p_0008.O_0001.O_0016(i14, i15, "Calculate scaling, source: [", str7, "], degreesToRotate: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(i22);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(", target: [");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(i19);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(str7);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(i20);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append("], power of two scaled: [");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(iFloor);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(str7);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(iFloor2);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append("], exact scale factor: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(fO_0002);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(", power of 2 sample size: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(iMax);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(", adjusted scale factor: ");
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(dO_0002);
                        str2 = ", target density: ";
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(str2);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(options.inTargetDensity);
                        str6 = ", density: ";
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(str6);
                        sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.append(options.inDensity);
                        Log.v(str8, sbO00000OOoOOO00O00o0ooooooooO000ooooO0002.toString());
                    } else {
                        str6 = str6;
                        str2 = ", target density: ";
                        str7 = "x";
                        i15 = i15;
                        i14 = i14;
                    }
                }
                o_00023 = o_00024;
                dO_0002 = o_0015.O_0002(iFloor, iFloor2, i19, i20);
                if (dO_0002 <= 1.0d) {
                    d = dO_0002;
                } else {
                    d = 1.0d / dO_0002;
                }
                int iRound9 = (int) Math.round(d * 2.147483647E9d);
                int i210 = (int) ((((double) iRound9) * dO_0002) + 0.5d);
                o_00024 = o_00023;
                options.inTargetDensity = (int) (((dO_0002 / ((double) (i210 / iRound9))) * ((double) i210)) + 0.5d);
                if (dO_0002 <= 1.0d) {
                    d2 = dO_0002;
                } else {
                    d2 = 1.0d / dO_0002;
                }
                int iRound10 = (int) Math.round(d2 * 2.147483647E9d);
                options.inDensity = iRound10;
                i11 = options.inTargetDensity;
                if (i11 > 0) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                }
                str8 = str4;
                if (Log.isLoggable(str8, 2)) {
                    str7 = "x";
                    i15 = i15;
                    i14 = i14;
                    StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0003 = p_0008.O_0001.O_0016(i14, i15, "Calculate scaling, source: [", str7, "], degreesToRotate: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(i22);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(", target: [");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(i19);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(str7);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(i20);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append("], power of two scaled: [");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(iFloor);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(str7);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(iFloor2);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append("], exact scale factor: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(fO_0002);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(", power of 2 sample size: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(iMax);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(", adjusted scale factor: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(dO_0002);
                    str2 = ", target density: ";
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(str2);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(options.inTargetDensity);
                    str6 = ", density: ";
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(str6);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.append(options.inDensity);
                    Log.v(str8, sbO00000OOoOOO00O00o0ooooooooO000ooooO0003.toString());
                } else {
                    str6 = str6;
                    str2 = ", target density: ";
                    str7 = "x";
                    i15 = i15;
                    i14 = i14;
                }
            }
            zO_0003 = this.f615O_0005.O_0003(i19, i20, z3, z8);
            if (zO_0003) {
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                options.inMutable = false;
            }
            if (!zO_0003) {
                if (o_0002 != p_0004.O_0002.PREFER_ARGB_8888) {
                    try {
                        zHasAlpha = o_0008.O_0016().hasAlpha();
                    } catch (Exception e) {
                        if (Log.isLoggable(str8, 3)) {
                            Log.d(str8, "Cannot determine whether the image has alpha or not from header, format " + o_0002, e);
                        }
                        zHasAlpha = false;
                    }
                    if (zHasAlpha) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config;
                    if (config == Bitmap.Config.RGB_565) {
                        options.inDither = true;
                    }
                } else {
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
            }
            i5 = Build.VERSION.SDK_INT;
            if (i14 >= 0 || i15 < 0 || !z2) {
                i6 = options.inTargetDensity;
                if (i6 > 0 || (i8 = options.inDensity) <= 0 || i6 == i8) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    f = i6 / options.inDensity;
                } else {
                    f = 1.0f;
                }
                i7 = options.inSampleSize;
                float f9 = i7;
                String str9 = str8;
                int iCeil = (int) Math.ceil(i14 / f9);
                int iCeil2 = (int) Math.ceil(i15 / f9);
                iRound = Math.round(iCeil * f);
                iRound2 = Math.round(iCeil2 * f);
                str3 = str9;
                if (Log.isLoggable(str3, 2)) {
                    StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0004 = p_0008.O_0001.O_0016(iRound, iRound2, "Calculated target [", str7, "] for source [");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(i14);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(str7);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(i15);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append("], sampleSize: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(i7);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(", targetDensity: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(options.inTargetDensity);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(str6);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(options.inDensity);
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(", density multiplier: ");
                    sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.append(f);
                    Log.v(str3, sbO00000OOoOOO00O00o0ooooooooO000ooooO0004.toString());
                }
            } else {
                iRound2 = i20;
                str3 = str8;
                iRound = i19;
            }
            if (iRound > 0 || iRound2 <= 0) {
                o_00022 = o_00024;
            } else {
                if (i5 < 26) {
                    config3 = null;
                } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
                    o_00022 = o_00024;
                } else {
                    config3 = options.outConfig;
                }
                if (config3 == null) {
                    config3 = options.inPreferredConfig;
                }
                p_0016.O_0002 o_00025 = o_00024;
                options.inBitmap = o_00025.O_0003(iRound, iRound2, config3);
                o_00022 = o_00025;
            }
            if (o_0004 != null) {
                if (i5 >= 28) {
                    if (o_0004 == p_0004.O_0004.DISPLAY_P3 || options.outColorSpace == null || !options.outColorSpace.isWideGamut()) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        named = ColorSpace.Named.DISPLAY_P3;
                    } else {
                        named = ColorSpace.Named.SRGB;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                } else if (i5 >= 26) {
                    options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
            }
            bitmapO_0003 = O_0003(o_0008, options, o_0017, o_00022);
            o_0017.O_0014(o_00022, bitmapO_0003);
            if (Log.isLoggable(str3, 2)) {
                Log.v(str3, "Decoded " + O_0006(bitmapO_0003) + " from [" + i14 + str7 + i15 + "] " + str + " with inBitmap " + O_0006(options.inBitmap) + " for [" + i + str7 + i2 + "], sample size: " + options.inSampleSize + str6 + options.inDensity + str2 + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
            }
            if (bitmapO_0003 != null) {
                return null;
            }
            bitmapO_0003.setDensity(this.f612O_0002.densityDpi);
            switch (i21) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    matrix = new Matrix();
                    switch (i21) {
                        case 2:
                            matrix.setScale(-1.0f, 1.0f);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, bitmapO_0003.getWidth(), bitmapO_0003.getHeight());
                    matrix.mapRect(rectF);
                    int iRound11 = Math.round(rectF.width());
                    int iRound12 = Math.round(rectF.height());
                    if (bitmapO_0003.getConfig() != null) {
                        config2 = bitmapO_0003.getConfig();
                    } else {
                        config2 = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapO_0007 = o_00022.O_0007(iRound11, iRound12, config2);
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    bitmapO_0007.setHasAlpha(bitmapO_0003.hasAlpha());
                    O_0029.O_0001(bitmapO_0003, bitmapO_0007, matrix);
                    bitmap = bitmapO_0007;
                    break;
                default:
                    bitmap = bitmapO_0003;
                    break;
            }
            if (!bitmapO_0003.equals(bitmap)) {
                return bitmap;
            }
            o_00022.O_0006(bitmapO_0003);
            return bitmap;
        }
        str2 = ", target density: ";
        i4 = 3;
        if (Log.isLoggable(str8, i4)) {
            Log.d(str8, "Unable to determine dimensions for: " + imageHeaderParser$ImageTypeO_0016 + " with target [" + i19 + str7 + i20 + "]");
        }
        zO_0003 = this.f615O_0005.O_0003(i19, i20, z3, z8);
        if (zO_0003) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        if (!zO_0003) {
            if (o_0002 != p_0004.O_0002.PREFER_ARGB_8888) {
                zHasAlpha = o_0008.O_0016().hasAlpha();
                if (zHasAlpha) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        i5 = Build.VERSION.SDK_INT;
        if (i14 >= 0) {
            i6 = options.inTargetDensity;
            if (i6 > 0) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z5) {
                f = i6 / options.inDensity;
            } else {
                f = 1.0f;
            }
            i7 = options.inSampleSize;
            float f10 = i7;
            String str10 = str8;
            int iCeil3 = (int) Math.ceil(i14 / f10);
            int iCeil4 = (int) Math.ceil(i15 / f10);
            iRound = Math.round(iCeil3 * f);
            iRound2 = Math.round(iCeil4 * f);
            str3 = str10;
            if (Log.isLoggable(str3, 2)) {
                StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0005 = p_0008.O_0001.O_0016(iRound, iRound2, "Calculated target [", str7, "] for source [");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(i14);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(str7);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(i15);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append("], sampleSize: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(i7);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(", targetDensity: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(options.inTargetDensity);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(str6);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(options.inDensity);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(", density multiplier: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.append(f);
                Log.v(str3, sbO00000OOoOOO00O00o0ooooooooO000ooooO0005.toString());
            }
        } else {
            i6 = options.inTargetDensity;
            if (i6 > 0) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z5) {
                f = i6 / options.inDensity;
            } else {
                f = 1.0f;
            }
            i7 = options.inSampleSize;
            float f11 = i7;
            String str11 = str8;
            int iCeil5 = (int) Math.ceil(i14 / f11);
            int iCeil6 = (int) Math.ceil(i15 / f11);
            iRound = Math.round(iCeil5 * f);
            iRound2 = Math.round(iCeil6 * f);
            str3 = str11;
            if (Log.isLoggable(str3, 2)) {
                StringBuilder sbO00000OOoOOO00O00o0ooooooooO000ooooO0006 = p_0008.O_0001.O_0016(iRound, iRound2, "Calculated target [", str7, "] for source [");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(i14);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(str7);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(i15);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append("], sampleSize: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(i7);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(", targetDensity: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(options.inTargetDensity);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(str6);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(options.inDensity);
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(", density multiplier: ");
                sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.append(f);
                Log.v(str3, sbO00000OOoOOO00O00o0ooooooooO000ooooO0006.toString());
            }
        }
        if (iRound > 0) {
            o_00022 = o_00024;
        } else {
            o_00022 = o_00024;
        }
        if (o_0004 != null) {
            if (i5 >= 28) {
                if (o_0004 == p_0004.O_0004.DISPLAY_P3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    named = ColorSpace.Named.DISPLAY_P3;
                } else {
                    named = ColorSpace.Named.SRGB;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
            } else if (i5 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        bitmapO_0003 = O_0003(o_0008, options, o_0017, o_00022);
        o_0017.O_0014(o_00022, bitmapO_0003);
        if (Log.isLoggable(str3, 2)) {
            Log.v(str3, "Decoded " + O_0006(bitmapO_0003) + " from [" + i14 + str7 + i15 + "] " + str + " with inBitmap " + O_0006(options.inBitmap) + " for [" + i + str7 + i2 + "], sample size: " + options.inSampleSize + str6 + options.inDensity + str2 + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
        }
        if (bitmapO_0003 != null) {
            return null;
        }
        bitmapO_0003.setDensity(this.f612O_0002.densityDpi);
        switch (i21) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                matrix = new Matrix();
                switch (i21) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF2 = new RectF(0.0f, 0.0f, bitmapO_0003.getWidth(), bitmapO_0003.getHeight());
                matrix.mapRect(rectF2);
                int iRound13 = Math.round(rectF2.width());
                int iRound14 = Math.round(rectF2.height());
                if (bitmapO_0003.getConfig() != null) {
                    config2 = bitmapO_0003.getConfig();
                } else {
                    config2 = Bitmap.Config.ARGB_8888;
                }
                Bitmap bitmapO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_00022.O_0007(iRound13, iRound14, config2);
                matrix.postTranslate(-rectF2.left, -rectF2.top);
                bitmapO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.setHasAlpha(bitmapO_0003.hasAlpha());
                O_0029.O_0001(bitmapO_0003, bitmapO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1, matrix);
                bitmap = bitmapO000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                break;
            default:
                bitmap = bitmapO_0003;
                break;
        }
        if (!bitmapO_0003.equals(bitmap)) {
            return bitmap;
        }
        o_00022.O_0006(bitmapO_0003);
        return bitmap;
    }
}
