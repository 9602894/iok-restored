package p_0020;

import p_0015.O_0035;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements p_0004.O_0015 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0004.O_0014 f577O_0002 = p_0004.O_0014.O_0001(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0004.O_0014 f578O_0003 = new p_0004.O_0014("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, p_0004.O_0014.f196O_0005);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0016.O_0008 f579O_0001;

    public O_0002(p_0016.O_0008 o_0008) {
        this.f579O_0001 = o_0008;
    }

    @Override // p_0004.O_0015
    public final p_0004.O_0003 O_0001(p_0004.O_0013 o_0013) {
        return p_0004.O_0003.TRANSFORMED;
    }

    @Override // p_0004.O_0006
    public final boolean O_0012(Object obj, File file, p_0004.O_0013 o_0013) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((O_0035) obj).get();
        p_0004.O_0014 o_0014 = f578O_0003;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) o_0013.O_0003(o_0014);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = p_0032.O_0012.f820O_0002;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) o_0013.O_0003(f577O_0002)).intValue();
        OutputStream o_0003 = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    p_0016.O_0008 o_0008 = this.f579O_0001;
                    if (o_0008 != null) {
                        try {
                            o_0003 = new com.bumptech.glide.load.data.O_0003(fileOutputStream, o_0008);
                        } catch (IOException e) {
                            e = e;
                            o_0003 = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (o_0003 != null) {
                                try {
                                    o_0003.close();
                                } catch (IOException unused) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            o_0003 = fileOutputStream;
                            if (o_0003 != null) {
                                try {
                                    o_0003.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        o_0003 = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, o_0003);
                    o_0003.close();
                    try {
                        o_0003.close();
                    } catch (IOException unused3) {
                    }
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + p_0032.O_0016.O_0003(bitmap) + " in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos) + ", options format: " + o_0013.O_0003(o_0014) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
