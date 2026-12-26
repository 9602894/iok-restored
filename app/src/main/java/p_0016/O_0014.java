package p_0016;

import p_0032.O_0016;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 implements O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f433O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f434O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Bitmap.Config f435O_0003;

    public O_0014(O_0009 o_0009) {
        this.f433O_0001 = o_0009;
    }

    @Override // p_0016.O_0007
    public final void O_0001() {
        this.f433O_0001.O_0002(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0014)) {
            return false;
        }
        O_0014 o_0014 = (O_0014) obj;
        return this.f434O_0002 == o_0014.f434O_0002 && O_0016.O_0002(this.f435O_0003, o_0014.f435O_0003);
    }

    public final int hashCode() {
        int i = this.f434O_0002 * 31;
        Bitmap.Config config = this.f435O_0003;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return O_0013.O_0003(this.f434O_0002, this.f435O_0003);
    }
}
