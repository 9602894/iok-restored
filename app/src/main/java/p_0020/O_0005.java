package p_0020;

import p_0015.O_0035;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0005 implements p_0004.O_0016 {
    @Override // p_0004.O_0016
    public final O_0035 O_0002(com.bumptech.glide.O_0005 o_0005, O_0035 o_0035, int i, int i2) {
        if (!p_0032.O_0016.O_0007(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        p_0016.O_0002 o_0002 = com.bumptech.glide.O_0002.O_0002(o_0005).f2832O_0001;
        Bitmap bitmap = (Bitmap) o_0035.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapO_0003 = O_0003(o_0002, bitmap, i, i2);
        return bitmap.equals(bitmapO_0003) ? o_0035 : O_0006.O_0002(o_0002, bitmapO_0003);
    }

    public abstract Bitmap O_0003(p_0016.O_0002 o_0002, Bitmap bitmap, int i, int i2);
}
