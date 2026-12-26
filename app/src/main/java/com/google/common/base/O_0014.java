package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 implements Serializable {
    private static final long serialVersionUID = 0;
    private final O_0013 equivalence;
    private final Object reference;

    public O_0014(O_0013 o_0013, Object obj, Object o_0008) {
        o_0013.getClass();
        this.equivalence = o_0013;
        this.reference = obj;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O_0014)) {
            return false;
        }
        O_0014 o_0014 = (O_0014) obj;
        if (this.equivalence.equals(o_0014.equivalence)) {
            return this.equivalence.equivalent(this.reference, o_0014.reference);
        }
        return false;
    }

    public Object get() {
        return this.reference;
    }

    public int hashCode() {
        return this.equivalence.hash(this.reference);
    }

    public String toString() {
        return this.equivalence + ".wrap(" + this.reference + ")";
    }
}
