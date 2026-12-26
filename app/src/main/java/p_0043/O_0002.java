package p_0043;

import p_0004.O_0010;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0010 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f803O_0002;

    public O_0002(Object obj) {
        p_0032.O_0010.O_0003(obj, "Argument must not be null");
        this.f803O_0002 = obj;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        messageDigest.update(this.f803O_0002.toString().getBytes(O_0010.f189O_0001));
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (obj instanceof O_0002) {
            return this.f803O_0002.equals(((O_0002) obj).f803O_0002);
        }
        return false;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return this.f803O_0002.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f803O_0002 + '}';
    }
}
