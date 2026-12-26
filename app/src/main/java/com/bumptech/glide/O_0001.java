package com.bumptech.glide;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements Cloneable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public p_0055.O_0001 f2829O_0001;

    /* JADX INFO: renamed from: O_0017, reason: merged with bridge method [inline-methods] */
    public final O_0001 clone() {
        try {
            return (O_0001) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean O_0022(Object obj) {
        if (obj instanceof O_0001) {
            return p_0032.O_0016.O_0002(this.f2829O_0001, ((O_0001) obj).f2829O_0001);
        }
        return false;
    }

    public final int O_0018() {
        p_0055.O_0001 o_0001 = this.f2829O_0001;
        if (o_0001 != null) {
            return o_0001.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof O_0001) && O_0022(obj);
    }

    public final int hashCode() {
        return O_0018();
    }
}
