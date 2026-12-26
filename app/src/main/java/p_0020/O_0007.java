package p_0020;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 extends O_0005 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final byte[] f590O_0002 = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(p_0004.O_0010.f189O_0001);

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        messageDigest.update(f590O_0002);
    }

    @Override // p_0020.O_0005
    public final Bitmap O_0003(p_0016.O_0002 o_0002, Bitmap bitmap, int i, int i2) {
        Paint paint = O_0029.f634O_0001;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return O_0029.O_0002(o_0002, bitmap, i, i2);
        }
        if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        }
        Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        return bitmap;
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        return obj instanceof O_0007;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return -670243078;
    }
}
