package p_0031;

import p_0007.O_0009;
import p_0004.O_0013;
import p_0004.O_0011;
import p_0015.O_0035;
import p_0016.O_0008;
import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f648O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0009 f649O_0002;

    public /* synthetic */ O_0001(O_0009 o_0009, int i) {
        this.f648O_0001 = i;
        this.f649O_0002 = o_0009;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, O_0013 o_0013) throws IOException {
        switch (this.f648O_0001) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0011 = p_0050.O_0003.O_0011((ArrayList) this.f649O_0002.f82O_0002, (ByteBuffer) obj);
                return imageHeaderParser$ImageTypeO_0011 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeO_0011 == ImageHeaderParser$ImageType.ANIMATED_AVIF);
            default:
                O_0009 o_0009 = this.f649O_0002;
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0004 = p_0050.O_0003.O_0004((ArrayList) o_0009.f82O_0002, (InputStream) obj, (O_0008) o_0009.f83O_0003);
                return imageHeaderParser$ImageTypeO_0004 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeO_0004 == ImageHeaderParser$ImageType.ANIMATED_AVIF);
        }
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, O_0013 o_0013) {
        switch (this.f648O_0001) {
            case 0:
                try { return O_0009.O_0004(ImageDecoder.createSource((ByteBuffer) obj), i, i2, o_0013); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            default:
                try { return O_0009.O_0004(ImageDecoder.createSource(p_0032.O_0003.O_0002((InputStream) obj)), i, i2, o_0013); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
