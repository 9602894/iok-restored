package p_0020;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 extends O_0005 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final byte[] f589O_0002 = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(p_0004.O_0010.f189O_0001);

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        messageDigest.update(f589O_0002);
    }

    @Override // p_0020.O_0005
    public final Bitmap O_0003(p_0016.O_0002 o_0002, Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = O_0029.f634O_0001;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapO_0007 = o_0002.O_0007(i, i2, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapO_0007.setHasAlpha(bitmap.hasAlpha());
        O_0029.O_0001(bitmap, bitmapO_0007, matrix);
        return bitmapO_0007;
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        return obj instanceof O_0010;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return -599754482;
    }
}
