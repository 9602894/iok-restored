package p_0050;

import p_0004.O_0011;
import p_0016.O_0008;
import p_0018.O_0012;
import p_0018.O_0030;
import p_0018.O_0041;
import p_0020.O_0009;
import p_0020.O_0022;
import p_0020.O_0020;
import p_0020.O_0026;
import p_0020.O_0038;
import p_0020.O_0032;
import p_0026.O_0014;
import p_0080.O_0010;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.O_0005;
import com.bumptech.glide.O_0004;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.O_0013;
import com.github.tvbox.osc.base.App;
import com.google.common.util.concurrent.O_0015;
import com.google.common.util.concurrent.O_0016;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static boolean f842O_0001;

    public static void O_0001(Throwable th, Throwable exception) {
        O_0007.O_0005(th, "<this>");
        O_0007.O_0005(exception, "exception");
        if (th != exception) {
            p_0137.O_0003.f1686O_0001.O_0001(th, exception);
        }
    }

    public static void O_0005(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        StringBuilder sb = new StringBuilder("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(i);
        sb.append(", ");
        throw new ArithmeticException(p_0008.O_0001.O_0011(sb, ")", i2));
    }

    public static void O_0009(String str, long j) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static void O_0008(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static void O_0010(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static O_0004 O_0007(com.bumptech.glide.O_0002 o_0002, ArrayList arrayList) {
        O_0011 o_0009;
        O_0011 o_0001;
        p_0016.O_0002 o_00022 = o_0002.f2832O_0001;
        O_0005 o_0005 = o_0002.f2834O_0003;
        Context applicationContext = o_0005.getApplicationContext();
        O_0010 o_0010 = o_0005.f2849O_0010;
        O_0004 o_0004 = new O_0004();
        p_0020.O_0011 o_0011 = new p_0020.O_0011();
        O_0010 o_00102 = o_0004.f2861O_0008;
        synchronized (o_00102) {
            ((ArrayList) o_00102.f2103O_0002).add(o_0011);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            o_0004.O_0007(new O_0020());
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListO_0009 = o_0004.O_0009();
        O_0008 o_0008 = o_0002.f2835O_0006;
        p_0026.O_0001 o_00012 = new p_0026.O_0001(applicationContext, arrayListO_0009, o_00022, o_0008);
        O_0032 o_0032 = new O_0032(o_00022, new p_0004.O_0007(14));
        O_0022 o_0022 = new O_0022(o_0004.O_0009(), resources.getDisplayMetrics(), o_00022, o_0008);
        if (i < 28 || !((Map) o_0010.f2103O_0002).containsKey(com.bumptech.glide.O_0003.class)) {
            o_0009 = new O_0009(o_0022, 0);
            o_0001 = new p_0020.O_0001(o_0022, o_0008, 2);
        } else {
            o_0001 = new p_0020.O_0008(1);
            o_0009 = new p_0020.O_0008(0);
        }
        if (i >= 28) {
            o_0004.O_0006("Animation", InputStream.class, Drawable.class, new p_0031.O_0001(new p_0007.O_0009(arrayListO_0009, o_0008, 7), 1));
            o_0004.O_0006("Animation", ByteBuffer.class, Drawable.class, new p_0031.O_0001(new p_0007.O_0009(arrayListO_0009, o_0008, 7), 0));
        }
        p_0031.O_0003 o_0003 = new p_0031.O_0003(applicationContext);
        p_0020.O_0002 o_00023 = new p_0020.O_0002(o_0008);
        p_0028.O_0001 o_00013 = new p_0028.O_0001();
        p_0028.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new p_0028.O_0005(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        o_0004.O_0001(ByteBuffer.class, new O_0041(5));
        o_0004.O_0001(InputStream.class, new O_0001(o_0008, 6));
        o_0004.O_0006("Bitmap", ByteBuffer.class, Bitmap.class, o_0009);
        o_0004.O_0006("Bitmap", InputStream.class, Bitmap.class, o_0001);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            o_0004.O_0006("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new O_0009(o_0022, 1));
        }
        o_0004.O_0006("Bitmap", AssetFileDescriptor.class, Bitmap.class, new O_0032(o_00022, new p_0004.O_0007(11)));
        o_0004.O_0006("Bitmap", ParcelFileDescriptor.class, Bitmap.class, o_0032);
        O_0041 o_0041 = O_0041.f539O_0002;
        o_0004.O_0003(Bitmap.class, Bitmap.class, o_0041);
        o_0004.O_0006("Bitmap", Bitmap.class, Bitmap.class, new O_0038(0));
        o_0004.O_0002(Bitmap.class, o_00023);
        o_0004.O_0006("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new p_0020.O_0001(resources, o_0009));
        o_0004.O_0006("BitmapDrawable", InputStream.class, BitmapDrawable.class, new p_0020.O_0001(resources, o_0001));
        o_0004.O_0006("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new p_0020.O_0001(resources, o_0032));
        o_0004.O_0002(BitmapDrawable.class, new p_0007.O_0009(o_00022, o_00023, 5));
        o_0004.O_0006("Animation", InputStream.class, p_0026.O_0003.class, new O_0014(arrayListO_0009, o_00012, o_0008));
        o_0004.O_0006("Animation", ByteBuffer.class, p_0026.O_0003.class, o_00012);
        o_0004.O_0002(p_0026.O_0003.class, new p_0004.O_0007(16));
        o_0004.O_0003(p_0013.O_0006.class, p_0013.O_0006.class, o_0041);
        o_0004.O_0006("Bitmap", p_0013.O_0006.class, Bitmap.class, new p_0020.O_0003(o_00022));
        o_0004.O_0006("legacy_append", Uri.class, Drawable.class, o_0003);
        o_0004.O_0006("legacy_append", Uri.class, Bitmap.class, new p_0020.O_0001(o_0003, o_00022, 1));
        o_0004.O_0012(new p_0025.O_0001(0));
        o_0004.O_0003(File.class, ByteBuffer.class, new O_0041(6));
        o_0004.O_0003(File.class, InputStream.class, new p_0018.O_0007(new O_0041(9)));
        o_0004.O_0006("legacy_append", File.class, File.class, new O_0038(2));
        o_0004.O_0003(File.class, ParcelFileDescriptor.class, new p_0018.O_0007(new O_0041(8)));
        o_0004.O_0003(File.class, File.class, o_0041);
        o_0004.O_0012(new O_0013(o_0008));
        if (!"robolectric".equals(str)) {
            o_0004.O_0012(new p_0025.O_0001(2));
        }
        p_0018.O_0009 o_00092 = new p_0018.O_0009(applicationContext, 0);
        p_0017.O_0006 o_0006 = new p_0017.O_0006(applicationContext, 1);
        p_0018.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = new p_0018.O_0005(applicationContext, 0);
        Class cls = Integer.TYPE;
        o_0004.O_0003(cls, InputStream.class, o_00092);
        o_0004.O_0003(Integer.class, InputStream.class, o_00092);
        o_0004.O_0003(cls, AssetFileDescriptor.class, o_0006);
        o_0004.O_0003(Integer.class, AssetFileDescriptor.class, o_0006);
        o_0004.O_0003(cls, Drawable.class, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2);
        o_0004.O_0003(Integer.class, Drawable.class, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2);
        o_0004.O_0003(Uri.class, InputStream.class, new p_0018.O_0005(applicationContext, 1));
        o_0004.O_0003(Uri.class, AssetFileDescriptor.class, new p_0017.O_0006(applicationContext, 3));
        O_0001 o_00014 = new O_0001(resources, 5);
        p_0042.O_0001 o_00015 = new p_0042.O_0001(resources, 3);
        O_0030 o_0030 = new O_0030(resources);
        o_0004.O_0003(Integer.class, Uri.class, o_00014);
        o_0004.O_0003(cls, Uri.class, o_00014);
        o_0004.O_0003(Integer.class, AssetFileDescriptor.class, o_00015);
        o_0004.O_0003(cls, AssetFileDescriptor.class, o_00015);
        o_0004.O_0003(Integer.class, InputStream.class, o_0030);
        o_0004.O_0003(cls, InputStream.class, o_0030);
        o_0004.O_0003(String.class, InputStream.class, new O_0001(3));
        o_0004.O_0003(Uri.class, InputStream.class, new O_0001(3));
        o_0004.O_0003(String.class, InputStream.class, new O_0041(12));
        o_0004.O_0003(String.class, ParcelFileDescriptor.class, new O_0041(11));
        o_0004.O_0003(String.class, AssetFileDescriptor.class, new O_0041(10));
        o_0004.O_0003(Uri.class, InputStream.class, new O_0010(applicationContext.getAssets(), 3));
        o_0004.O_0003(Uri.class, AssetFileDescriptor.class, new p_0042.O_0001(applicationContext.getAssets(), 2));
        o_0004.O_0003(Uri.class, InputStream.class, new p_0018.O_0005(applicationContext, 2));
        o_0004.O_0003(Uri.class, InputStream.class, new p_0018.O_0009(applicationContext, 1));
        if (i >= 29) {
            o_0004.O_0003(Uri.class, InputStream.class, new p_0021.O_0002(applicationContext, InputStream.class));
            o_0004.O_0003(Uri.class, ParcelFileDescriptor.class, new p_0021.O_0002(applicationContext, ParcelFileDescriptor.class));
        }
        o_0004.O_0003(Uri.class, InputStream.class, new O_0001(contentResolver, 7));
        o_0004.O_0003(Uri.class, ParcelFileDescriptor.class, new O_0010(contentResolver, 5));
        o_0004.O_0003(Uri.class, AssetFileDescriptor.class, new p_0042.O_0001(contentResolver, 4));
        o_0004.O_0003(Uri.class, InputStream.class, new O_0041(13));
        o_0004.O_0003(URL.class, InputStream.class, new p_0004.O_0007(9));
        o_0004.O_0003(Uri.class, File.class, new p_0017.O_0006(applicationContext, 2));
        o_0004.O_0003(O_0012.class, InputStream.class, new p_0042.O_0001(5));
        o_0004.O_0003(byte[].class, ByteBuffer.class, new O_0041(2));
        o_0004.O_0003(byte[].class, InputStream.class, new O_0041(4));
        o_0004.O_0003(Uri.class, Uri.class, o_0041);
        o_0004.O_0003(Drawable.class, Drawable.class, o_0041);
        o_0004.O_0006("legacy_append", Drawable.class, Drawable.class, new O_0038(1));
        o_0004.O_0014(Bitmap.class, BitmapDrawable.class, new O_0030(resources));
        o_0004.O_0014(Bitmap.class, byte[].class, o_00013);
        o_0004.O_0014(Drawable.class, byte[].class, new p_0015.O_0008(o_00022, 6, o_00013, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1));
        o_0004.O_0014(p_0026.O_0003.class, byte[].class, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
        if (i >= 23) {
            O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001 = new O_0032(o_00022, new p_0004.O_0007(12));
            o_0004.O_0006("legacy_append", ByteBuffer.class, Bitmap.class, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001);
            o_0004.O_0006("legacy_append", ByteBuffer.class, BitmapDrawable.class, new p_0020.O_0001(resources, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001));
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return o_0004;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public static int O_0013(ArrayList arrayList, InputStream inputStream, O_0008 o_0008) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new O_0026(inputStream, o_0008);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                int iO_0006 = ((p_0004.O_0008) arrayList.get(i)).O_0006(inputStream, o_0008);
                inputStream.reset();
                if (iO_0006 != -1) {
                    return iO_0006;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType O_0004(ArrayList arrayList, InputStream inputStream, O_0008 o_0008) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new O_0026(inputStream, o_0008);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0002 = ((p_0004.O_0008) arrayList.get(i)).O_0002(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeO_0002 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeO_0002;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType O_0011(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0001 = ((p_0004.O_0008) arrayList.get(i)).O_0001(byteBuffer);
                AtomicReference atomicReference = p_0032.O_0003.f809O_0001;
                if (imageHeaderParser$ImageTypeO_0001 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeO_0001;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = p_0032.O_0003.f809O_0001;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static String O_0015(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e);
                    StringBuilder sbO_0031 = p_0008.O_0001.O_0031("<", str2, " threw ");
                    sbO_0031.append(e.getClass().getName());
                    sbO_0031.append(">");
                    string = sbO_0031.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String O_0016(String str) {
        return str == null ? "" : str;
    }

    public static String O_0018() {
        try {
            DataInputStream dataInputStream = new DataInputStream(App.f2953O_0001.getAssets().open("ua.db"));
            int i = dataInputStream.readInt();
            int iNextInt = new Random().nextInt(i);
            dataInputStream.skipBytes(iNextInt * 4);
            dataInputStream.skipBytes((((i - 1) - iNextInt) * 4) + dataInputStream.readInt());
            return dataInputStream.readUTF();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.114 Safari/537.36";
        } catch (IOException e2) {
            e2.printStackTrace();
            return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.114 Safari/537.36";
        }
    }

    public static void O_0021(Function2 function2, Object obj, kotlin.coroutines.O_0008 o_0008) {
        try {
            kotlinx.coroutines.internal.O_0001.O_0002(com.bumptech.glide.O_0006.O_0012(com.bumptech.glide.O_0006.O_0008(function2, obj, o_0008)), p_0048.O_0010.m1constructorimpl(p_0048.O_0013.f1681O_0001), null);
        } catch (Throwable th) {
            try { o_0008.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th))); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            throw th;
        }
    }

    public static synchronized void O_0019() {
        if (f842O_0001) {
            return;
        }
        f842O_0001 = true;
    }

    public abstract boolean O_0002(O_0016 o_0016, com.google.common.util.concurrent.O_0006 o_0006, com.google.common.util.concurrent.O_0006 o_00062);

    public abstract boolean O_0003(O_0016 o_0016, Object obj, Object obj2);

    public abstract boolean O_0006(O_0016 o_0016, O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);

    public abstract com.google.common.util.concurrent.O_0006 O_0012(O_0016 o_0016);

    public abstract O_0015 O_0014(O_0016 o_0016);

    public abstract void O_0017(O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);

    public abstract void O_0022(O_0015 o_0015, Thread thread);
}
