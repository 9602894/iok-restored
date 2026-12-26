package p_0020;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0025 extends O_0005 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final byte[] f619O_0002 = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(p_0004.O_0010.f189O_0001);

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        messageDigest.update(f619O_0002);
    }

    @Override // p_0020.O_0005
    public final Bitmap O_0003(p_0016.O_0002 o_0002, Bitmap bitmap, int i, int i2) {
        return O_0029.O_0002(o_0002, bitmap, i, i2);
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        return obj instanceof O_0025;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return 1572326941;
    }
}
