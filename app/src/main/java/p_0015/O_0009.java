package p_0015;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements p_0004.O_0010 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0004.O_0010 f229O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0004.O_0010 f230O_0003;

    public O_0009(p_0004.O_0010 o_0010, p_0004.O_0010 o_00102) {
        this.f229O_0002 = o_0010;
        this.f230O_0003 = o_00102;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        this.f229O_0002.O_0001(messageDigest);
        this.f230O_0003.O_0001(messageDigest);
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0009)) {
            return false;
        }
        O_0009 o_0009 = (O_0009) obj;
        return this.f229O_0002.equals(o_0009.f229O_0002) && this.f230O_0003.equals(o_0009.f230O_0003);
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return this.f230O_0003.hashCode() + (this.f229O_0002.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f229O_0002 + ", signature=" + this.f230O_0003 + '}';
    }
}
