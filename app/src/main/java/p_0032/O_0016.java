package p_0032;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0016 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final char[] f831O_0001 = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final char[] f832O_0002 = new char[64];

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static volatile Handler f833O_0003;

    public static void O_0001() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean O_0002(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int O_0003(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static int O_0006(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = O_0015.f830O_0001[config.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2 || i == 3) {
            return 2;
        }
        return i != 4 ? 4 : 8;
    }

    public static ArrayList O_0005(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler O_0009() {
        if (f833O_0003 == null) {
            synchronized (O_0016.class) {
                try {
                    if (f833O_0003 == null) {
                        f833O_0003 = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f833O_0003;
    }

    public static int O_0008(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int O_0010(int i, Object obj) {
        return O_0008(obj == null ? 0 : obj.hashCode(), i);
    }

    public static boolean O_0007(int i, int i2) {
        return (i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE);
    }

    public static void O_0012(Runnable runnable) {
        O_0009().post(runnable);
    }
}
