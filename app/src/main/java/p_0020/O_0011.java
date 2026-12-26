package p_0020;

import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class O_0011 implements p_0004.O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final byte[] f593O_0001 = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final int[] f594O_0002 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int O_0005(O_0004 o_0004, p_0016.O_0008 o_0008) {
        try {
            int iO_0003 = o_0004.O_0003();
            if (!((iO_0003 & 65496) == 65496 || iO_0003 == 19789 || iO_0003 == 18761)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iO_0003);
                }
                return -1;
            }
            int iO_0008 = O_0008(o_0004);
            if (iO_0008 == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) o_0008.O_0006(iO_0008, byte[].class);
            try {
                return O_0010(o_0004, bArr, iO_0008);
            } finally {
                o_0008.O_0010(bArr);
            }
        } catch (Exception unused) {
            return -1;
        }
    }

    public static ImageHeaderParser$ImageType O_0009(O_0004 o_0004) {
        try {
            int iO_0003 = o_0004.O_0003();
            if (iO_0003 == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iO_0009 = 0;
            try { iO_0009 = (iO_0003 << 8) | o_0004.O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (iO_0009 == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iO_00092 = 0;
            try { iO_00092 = (iO_0009 << 8) | o_0004.O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (iO_00092 == -1991225785) {
                try { o_0004.skip(21L); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                try {
                    try { return o_0004.O_0009() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                } catch (Exception unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iO_00092 == 1380533830) {
                try { o_0004.skip(4L); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                if (((o_0004.O_0003() << 16) | o_0004.O_0003()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int iO_00032 = (o_0004.O_0003() << 16) | o_0004.O_0003();
                if ((iO_00032 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i = iO_00032 & 255;
                if (i != 88) {
                    if (i != 76) {
                        return ImageHeaderParser$ImageType.WEBP;
                    }
                    try { o_0004.skip(4L); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    try { return (o_0004.O_0009() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
                try { o_0004.skip(4L); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                short sO_0009 = 0;
                try { sO_0009 = o_0004.O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                if ((sO_0009 & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                return (sO_0009 & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((o_0004.O_0003() << 16) | o_0004.O_0003()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iO_00033 = (o_0004.O_0003() << 16) | o_0004.O_0003();
            if (iO_00033 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i2 = 0;
            boolean z = iO_00033 == 1635150182;
            try { o_0004.skip(4L); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            int i3 = iO_00092 - 16;
            if (i3 % 4 == 0) {
                while (i2 < 5 && i3 > 0) {
                    int iO_00034 = (o_0004.O_0003() << 16) | o_0004.O_0003();
                    if (iO_00034 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (iO_00034 == 1635150182) {
                        z = true;
                    }
                    i2++;
                    i3 -= 4;
                }
            }
            return z ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (Exception unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int O_0008(O_0004 o_0004) {
        short sO_0009;
        int iO_0003;
        long j;
        long jSkip;
        do {
            short sO_00092 = 0;
            try { sO_00092 = o_0004.O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (sO_00092 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sO_00092));
                }
                return -1;
            }
            try { sO_0009 = o_0004.O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            if (sO_0009 == 218) {
                return -1;
            }
            if (sO_0009 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iO_0003 = o_0004.O_0003() - 2;
            if (sO_0009 == 225) {
                return iO_0003;
            }
            j = iO_0003;
            try { jSkip = o_0004.skip(j); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbO_0016 = p_0008.O_0001.O_0016(sO_0009, iO_0003, "Unable to skip enough data, type: ", ", wanted to skip: ", ", but actually skipped: ");
            sbO_0016.append(jSkip);
            Log.d("DfltImageHeaderParser", sbO_0016.toString());
        }
        return -1;
    }

    public static int O_0010(O_0004 o_0004, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int i2 = 0;
        try { i2 = o_0004.read(bArr, i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        if (i2 != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + i2);
            }
            return -1;
        }
        short s = 1;
        int i3 = 0;
        byte[] bArr2 = f593O_0001;
        boolean z = bArr != null && i > bArr2.length;
        if (z) {
            for (int i4 = 0; i4 < bArr2.length; i4++) {
                if (bArr[i4] != bArr2[i4]) {
                    z = false;
                    break;
                }
            }
        }
        if (!z) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        O_0014 o_0014 = new O_0014(bArr, i);
        short sO_0001 = o_0014.O_0001(6);
        if (sO_0001 != 18761) {
            if (sO_0001 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sO_0001));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        ByteBuffer byteBuffer = o_0014.f592O_0001;
        byteBuffer.order(byteOrder);
        int i5 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        short sO_00012 = o_0014.O_0001(i5 + 6);
        while (i3 < sO_00012) {
            int i6 = (i3 * 12) + i5 + 8;
            short sO_00013 = o_0014.O_0001(i6);
            if (sO_00013 == 274) {
                short sO_00014 = o_0014.O_0001(i6 + 2);
                if (sO_00014 >= s && sO_00014 <= 12) {
                    int i7 = i6 + 4;
                    int i8 = byteBuffer.remaining() - i7 >= 4 ? byteBuffer.getInt(i7) : -1;
                    if (i8 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            StringBuilder sbO_0016 = p_0008.O_0001.O_0016(i3, sO_00013, "Got tagIndex=", " tagType=", " formatCode=");
                            sbO_0016.append((int) sO_00014);
                            sbO_0016.append(" componentCount=");
                            sbO_0016.append(i8);
                            Log.d("DfltImageHeaderParser", sbO_0016.toString());
                        }
                        int i9 = i8 + f594O_0002[sO_00014];
                        if (i9 <= 4) {
                            int i10 = i6 + 8;
                            if (i10 >= 0 && i10 <= byteBuffer.remaining()) {
                                if (i9 >= 0 && i9 + i10 <= byteBuffer.remaining()) {
                                    return o_0014.O_0001(i10);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sO_00013));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) sO_00013));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sO_00014));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sO_00014));
                }
            }
            i3++;
            s = 1;
        }
        return -1;
    }

    @Override // p_0004.O_0008
    public final ImageHeaderParser$ImageType O_0001(ByteBuffer byteBuffer) {
        p_0032.O_0010.O_0003(byteBuffer, "Argument must not be null");
        return O_0009(new O_0012(byteBuffer));
    }

    @Override // p_0004.O_0008
    public final ImageHeaderParser$ImageType O_0002(InputStream inputStream) {
        try {
            return O_0002Impl(inputStream);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private ImageHeaderParser$ImageType O_0002Impl(InputStream inputStream) throws Throwable {
        return O_0009(new p_0050.O_0001(inputStream, 8));
    }

    @Override // p_0004.O_0008
    public final int O_0003(ByteBuffer byteBuffer, p_0016.O_0008 o_0008) {
        O_0012 o_0012 = new O_0012(byteBuffer);
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        return O_0005(o_0012, o_0008);
    }

    @Override // p_0004.O_0008
    public final int O_0006(InputStream inputStream, p_0016.O_0008 o_0008) {
        p_0050.O_0001 o_0001 = new p_0050.O_0001(inputStream, 8);
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        return O_0005(o_0001, o_0008);
    }
}
