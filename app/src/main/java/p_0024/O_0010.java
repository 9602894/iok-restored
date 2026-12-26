package p_0024;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0010 extends O_0013 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final int f1727O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public HashMap f1728O_0015;

    public O_0010(String str, int i) {
        super(str);
        this.f1728O_0015 = null;
        this.f1727O_0011 = i;
    }

    public final void O_0035(O_0010 o_0010, String str) {
        if (this.f1728O_0015 == null) {
            this.f1728O_0015 = new HashMap();
        }
        this.f1728O_0015.put(str, o_0010);
    }
}
