package p_0020;

import p_0015.O_0035;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0019 implements p_0004.O_0016 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0004.O_0016 f617O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final boolean f618O_0003;

    public O_0019(p_0004.O_0016 o_0016, boolean z) {
        this.f617O_0002 = o_0016;
        this.f618O_0003 = z;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        this.f617O_0002.O_0001(messageDigest);
    }

    @Override // p_0004.O_0016
    public final O_0035 O_0002(com.bumptech.glide.O_0005 o_0005, O_0035 o_0035, int i, int i2) {
        p_0016.O_0002 o_0002 = com.bumptech.glide.O_0002.O_0002(o_0005).f2832O_0001;
        Drawable drawable = (Drawable) o_0035.get();
        O_0006 o_0006O_0001 = O_0021.O_0001(o_0002, drawable, i, i2);
        if (o_0006O_0001 != null) {
            O_0035 o_0035O_0002 = this.f617O_0002.O_0002(o_0005, o_0006O_0001, i, i2);
            if (!o_0035O_0002.equals(o_0006O_0001)) {
                return new O_0006(o_0005.getResources(), o_0035O_0002);
            }
            o_0035O_0002.recycle();
            return o_0035;
        }
        if (!this.f618O_0003) {
            return o_0035;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (obj instanceof O_0019) {
            return this.f617O_0002.equals(((O_0019) obj).f617O_0002);
        }
        return false;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return this.f617O_0002.hashCode();
    }
}
