package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0011 extends O_0013 implements Serializable {
    private static final long serialVersionUID = 0;
    private final O_0004 function;
    private final O_0013 resultEquivalence;

    public O_0011(O_0004 o_0004, O_0013 o_0013) {
        o_0004.getClass();
        this.function = o_0004;
        o_0013.getClass();
        this.resultEquivalence = o_0013;
    }

    @Override // com.google.common.base.O_0013
    public boolean doEquivalent(Object obj, Object obj2) {
        return this.resultEquivalence.equivalent(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // com.google.common.base.O_0013
    public int doHash(Object obj) {
        return this.resultEquivalence.hash(this.function.apply(obj));
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O_0011)) {
            return false;
        }
        O_0011 o_0011 = (O_0011) obj;
        return this.function.equals(o_0011.function) && this.resultEquivalence.equals(o_0011.resultEquivalence);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.resultEquivalence});
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }
}
