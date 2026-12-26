package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0043 implements O_0116 {
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O_0116) {
            return asRanges().equals(((O_0116) obj).asRanges());
        }
        return false;
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    public final String toString() {
        return asRanges().toString();
    }
}
