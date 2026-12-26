package p_0020;

import p_0015.O_0035;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements p_0004.O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f580O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0016.O_0002 f581O_0002;

    public O_0003() {
        this.f580O_0001 = 0;
        this.f581O_0002 = new p_0004.O_0007(5);
    }


    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        switch (this.f580O_0001) {
            case 0:
                try { return O_0003(p_0019.O_0001.O_0007(obj), i, i2, o_0013); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            default:
                return O_0006.O_0002(this.f581O_0002, ((p_0013.O_0006) obj).O_0002());
        }
    }

    public O_0006 O_0003(ImageDecoder.Source source, int i, int i2, p_0004.O_0013 o_0013) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new p_0019.O_0003(i, i2, o_0013));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new O_0006((p_0004.O_0007) this.f581O_0002, bitmapDecodeBitmap);
    }

    public O_0003(p_0016.O_0002 o_0002) {
        this.f580O_0001 = 1;
        this.f581O_0002 = o_0002;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, p_0004.O_0013 o_0013) {
        return this.f580O_0001 == 0 ? obj instanceof ImageDecoder.Source : obj instanceof p_0013.O_0006;
    }
}
