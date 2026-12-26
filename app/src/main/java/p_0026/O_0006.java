package p_0026;

import p_0004.O_0016;
import p_0015.O_0035;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements O_0016 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0016 f673O_0002;

    public O_0006(O_0016 o_0016) {
        p_0032.O_0010.O_0003(o_0016, "Argument must not be null");
        this.f673O_0002 = o_0016;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        this.f673O_0002.O_0001(messageDigest);
    }

    @Override // p_0004.O_0016
    public final O_0035 O_0002(com.bumptech.glide.O_0005 o_0005, O_0035 o_0035, int i, int i2) {
        O_0003 o_0003 = (O_0003) o_0035.get();
        O_0035 o_0006 = new p_0020.O_0006(com.bumptech.glide.O_0002.O_0002(o_0005).f2832O_0001, o_0003.f662O_0001.f661O_0001.f691O_0013);
        O_0016 o_0016 = this.f673O_0002;
        O_0035 o_0035O_0002 = o_0016.O_0002(o_0005, o_0006, i, i2);
        if (!o_0006.equals(o_0035O_0002)) {
            o_0006.recycle();
        }
        o_0003.f662O_0001.f661O_0001.O_0003(o_0016, (Bitmap) o_0035O_0002.get());
        return o_0035;
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (obj instanceof O_0006) {
            return this.f673O_0002.equals(((O_0006) obj).f673O_0002);
        }
        return false;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return this.f673O_0002.hashCode();
    }
}
