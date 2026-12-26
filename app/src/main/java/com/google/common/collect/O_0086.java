package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0086 extends O_0059 implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.O_0004 function;
    final O_0059 ordering;

    public O_0086(com.google.common.base.O_0004 o_0004, O_0059 o_0059) {
        o_0004.getClass();
        this.function = o_0004;
        o_0059.getClass();
        this.ordering = o_0059;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.ordering.compare(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O_0086)) {
            return false;
        }
        O_0086 o_0086 = (O_0086) obj;
        return this.function.equals(o_0086.function) && this.ordering.equals(o_0086.ordering);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.ordering});
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
