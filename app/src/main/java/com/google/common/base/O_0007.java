package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 implements O_0021, Serializable {
    private static final long serialVersionUID = 0;
    private final O_0013 equivalence;

    @CheckForNull
    private final Object target;

    public O_0007(O_0013 o_0013, @CheckForNull Object obj) {
        o_0013.getClass();
        this.equivalence = o_0013;
        this.target = obj;
    }

    @Override // com.google.common.base.O_0021
    public boolean apply(@CheckForNull Object obj) {
        return this.equivalence.equivalent(obj, this.target);
    }

    public boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O_0007)) {
            return false;
        }
        O_0007 o_0007 = (O_0007) obj;
        return this.equivalence.equals(o_0007.equivalence) && com.bumptech.glide.O_0006.O_0010(this.target, o_0007.target);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.equivalence, this.target});
    }

    public String toString() {
        return this.equivalence + ".equivalentTo(" + this.target + ")";
    }
}
