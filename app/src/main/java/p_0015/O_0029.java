package p_0015;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0029 implements p_0004.O_0010 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f351O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f352O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f353O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Class f354O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final Class f355O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final p_0004.O_0010 f356O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0032.O_0006 f357O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0004.O_0013 f358O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f359O_0012;

    public O_0029(Object obj, p_0004.O_0010 o_0010, int i, int i2, p_0032.O_0006 o_0006, Class cls, Class cls2, p_0004.O_0013 o_0013) {
        p_0032.O_0010.O_0003(obj, "Argument must not be null");
        this.f351O_0002 = obj;
        this.f356O_0008 = o_0010;
        this.f352O_0003 = i;
        this.f353O_0006 = i2;
        p_0032.O_0010.O_0003(o_0006, "Argument must not be null");
        this.f357O_0010 = o_0006;
        p_0032.O_0010.O_0003(cls, "Resource class must not be null");
        this.f354O_0005 = cls;
        p_0032.O_0010.O_0003(cls2, "Transcode class must not be null");
        this.f355O_0009 = cls2;
        p_0032.O_0010.O_0003(o_0013, "Argument must not be null");
        this.f358O_0007 = o_0013;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0029)) {
            return false;
        }
        O_0029 o_0029 = (O_0029) obj;
        return this.f351O_0002.equals(o_0029.f351O_0002) && this.f356O_0008.equals(o_0029.f356O_0008) && this.f353O_0006 == o_0029.f353O_0006 && this.f352O_0003 == o_0029.f352O_0003 && this.f357O_0010.equals(o_0029.f357O_0010) && this.f354O_0005.equals(o_0029.f354O_0005) && this.f355O_0009.equals(o_0029.f355O_0009) && this.f358O_0007.equals(o_0029.f358O_0007);
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        if (this.f359O_0012 == 0) {
            int iHashCode = this.f351O_0002.hashCode();
            this.f359O_0012 = iHashCode;
            int iHashCode2 = ((((this.f356O_0008.hashCode() + (iHashCode * 31)) * 31) + this.f352O_0003) * 31) + this.f353O_0006;
            this.f359O_0012 = iHashCode2;
            int iHashCode3 = this.f357O_0010.hashCode() + (iHashCode2 * 31);
            this.f359O_0012 = iHashCode3;
            int iHashCode4 = this.f354O_0005.hashCode() + (iHashCode3 * 31);
            this.f359O_0012 = iHashCode4;
            int iHashCode5 = this.f355O_0009.hashCode() + (iHashCode4 * 31);
            this.f359O_0012 = iHashCode5;
            this.f359O_0012 = this.f358O_0007.f201O_0002.hashCode() + (iHashCode5 * 31);
        }
        return this.f359O_0012;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f351O_0002 + ", width=" + this.f352O_0003 + ", height=" + this.f353O_0006 + ", resourceClass=" + this.f354O_0005 + ", transcodeClass=" + this.f355O_0009 + ", signature=" + this.f356O_0008 + ", hashCode=" + this.f359O_0012 + ", transformations=" + this.f357O_0010 + ", options=" + this.f358O_0007 + '}';
    }
}
