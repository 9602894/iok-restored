package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0261 extends O_0059 implements Serializable {
    private static final long serialVersionUID = 0;
    final O_0059 ordering;

    public O_0261(O_0059 o_0059) {
        this.ordering = o_0059;
    }

    @Override // java.util.Comparator
    public int compare(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return this.ordering.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0261) {
            return this.ordering.equals(((O_0261) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.O_0059
    public <S> O_0059 nullsFirst() {
        return this.ordering.nullsFirst();
    }

    @Override // com.google.common.collect.O_0059
    public <S> O_0059 nullsLast() {
        return this;
    }

    @Override // com.google.common.collect.O_0059
    public <S> O_0059 reverse() {
        return this.ordering.reverse().nullsFirst();
    }

    public String toString() {
        return this.ordering + ".nullsLast()";
    }
}
