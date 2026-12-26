package p_0020;

import p_0015.O_0035;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0038 implements p_0004.O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f638O_0001;

    public /* synthetic */ O_0038(int i) {
        this.f638O_0001 = i;
    }


    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        switch (this.f638O_0001) {
            case 0:
                return new O_0030((Bitmap) obj, 0);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new p_0031.O_0002(drawable, 0);
                }
                return null;
            default:
                return new O_0030((File) obj);
        }
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, p_0004.O_0013 o_0013) {
        return this.f638O_0001 == 0 ? obj instanceof Bitmap : this.f638O_0001 == 1 ? obj instanceof Drawable : obj instanceof File;
    }
}
