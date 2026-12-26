package p_0004;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 implements O_0010 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0032.O_0006 f201O_0002 = new p_0032.O_0006();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        for (int i = 0; i < this.f201O_0002.size(); i++) {
            O_0014 o_0014 = (O_0014) this.f201O_0002.keyAt(i);
            Object objValueAt = this.f201O_0002.valueAt(i);
            O_0012 o_0012 = o_0014.f198O_0002;
            if (o_0014.f200O_0006 == null) {
                o_0014.f200O_0006 = o_0014.f199O_0003.getBytes(O_0010.f189O_0001);
            }
            o_0012.O_0002(o_0014.f200O_0006, objValueAt, messageDigest);
        }
    }

    public final Object O_0003(O_0014 o_0014) {
        p_0032.O_0006 o_0006 = this.f201O_0002;
        return o_0006.containsKey(o_0014) ? o_0006.get(o_0014) : o_0014.f197O_0001;
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (obj instanceof O_0013) {
            return this.f201O_0002.equals(((O_0013) obj).f201O_0002);
        }
        return false;
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        return this.f201O_0002.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f201O_0002 + '}';
    }
}
