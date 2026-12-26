package p_0004;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0007 f196O_0005 = new O_0007(0);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f197O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0012 f198O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String f199O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile byte[] f200O_0006;

    public O_0014(String str, Object obj, O_0012 o_0012) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f199O_0003 = str;
        this.f197O_0001 = obj;
        this.f198O_0002 = o_0012;
    }

    public static O_0014 O_0001(Object obj, String str) {
        return new O_0014(str, obj, f196O_0005);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O_0014) {
            return this.f199O_0003.equals(((O_0014) obj).f199O_0003);
        }
        return false;
    }

    public final int hashCode() {
        return this.f199O_0003.hashCode();
    }

    public final String toString() {
        return p_0008.O_0001.O_0015(new StringBuilder("Option{key='"), this.f199O_0003, "'}");
    }
}
