package p_0026;

import p_0004.O_0013;
import p_0004.O_0011;
import p_0015.O_0035;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0011 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0004.O_0007 f654O_0009 = new p_0004.O_0007(15);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0042.O_0001 f655O_0008 = new p_0042.O_0001(6);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f656O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f657O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0042.O_0001 f658O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0004.O_0007 f659O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0007.O_0009 f660O_0005;

    public O_0001(Context context, ArrayList arrayList, p_0016.O_0002 o_0002, p_0016.O_0008 o_0008) {
        p_0004.O_0007 o_0007 = f654O_0009;
        this.f656O_0001 = context.getApplicationContext();
        this.f657O_0002 = arrayList;
        this.f659O_0006 = o_0007;
        this.f660O_0005 = new p_0007.O_0009(o_0002, o_0008, 8);
        this.f658O_0003 = f655O_0008;
    }

    public static int O_0006(p_0013.O_0002 o_0002, int i, int i2) {
        int iMin = Math.min(o_0002.f156O_0008 / i2, o_0002.f155O_0009 / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbO_0016 = p_0008.O_0001.O_0016(iMax, i, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            sbO_0016.append(i2);
            sbO_0016.append("], actual dimens: [");
            sbO_0016.append(o_0002.f155O_0009);
            sbO_0016.append("x");
            sbO_0016.append(o_0002.f156O_0008);
            sbO_0016.append("]");
            Log.v("BufferGifDecoder", sbO_0016.toString());
        }
        return iMax;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, O_0013 o_0013) {
        return !((Boolean) o_0013.O_0003(O_0012.f697O_0002)).booleanValue() && p_0050.O_0003.O_0011(this.f657O_0002, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, O_0013 o_0013) {
        p_0013.O_0003 o_0003;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        p_0042.O_0001 o_0001 = this.f658O_0003;
        synchronized (o_0001) {
            try {
                p_0013.O_0003 o_00032 = (p_0013.O_0003) ((ArrayDeque) o_0001.f1055O_0002).poll();
                if (o_00032 == null) {
                    o_00032 = new p_0013.O_0003();
                }
                o_0003 = o_00032;
                o_0003.f162O_0002 = null;
                Arrays.fill(o_0003.f161O_0001, (byte) 0);
                o_0003.f163O_0003 = new p_0013.O_0002();
                o_0003.f164O_0006 = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                o_0003.f162O_0002 = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                o_0003.f162O_0002.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return O_0003(byteBuffer, i, i2, o_0003, o_0013);
        } finally {
            this.f658O_0003.O_0006(o_0003);
        }
    }

    public final p_0031.O_0002 O_0003(ByteBuffer byteBuffer, int i, int i2, p_0013.O_0003 o_0003, O_0013 o_0013) throws Throwable {
        Bitmap.Config config;
        int i3 = p_0032.O_0012.f820O_0002;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int i4 = 2;
        try {
            p_0013.O_0002 O_00022 = o_0003.O_0002();
            if (O_00022.f152O_0003 > 0 && O_00022.f151O_0002 == 0) {
                if (o_0013.O_0003(O_0012.f696O_0001) == p_0004.O_0002.PREFER_RGB_565) {
                    try {
                        config = Bitmap.Config.RGB_565;
                    } catch (Throwable th) {
                        th = th;
                    }
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                int iO_0006 = O_0006(O_00022, i, i2);
                p_0004.O_0007 o_0007 = this.f659O_0006;
                p_0007.O_0009 o_0009 = this.f660O_0005;
                o_0007.getClass();
                p_0013.O_0006 o_0006 = new p_0013.O_0006(o_0009, O_00022, byteBuffer, iO_0006);
                o_0006.O_0003(config);
                o_0006.f175O_0014 = (o_0006.f175O_0014 + 1) % o_0006.f176O_0013.f152O_0003;
                Bitmap bitmapO_0002 = o_0006.O_0002();
                if (bitmapO_0002 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
                    }
                    return null;
                }
                p_0031.O_0002 o_0002 = new p_0031.O_0002(new O_0003(new O_0002(new O_0007(com.bumptech.glide.O_0002.O_0002(this.f656O_0001), o_0006, i, i2, bitmapO_0002))), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
                }
                return o_0002;
                if (Log.isLoggable("BufferGifDecoder", i4)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
                }
                throw th;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            i4 = 2;
        }
    }
}
