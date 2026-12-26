package com.google.common.base;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0013 {
    public static O_0013 equals() {
        return O_0010.INSTANCE;
    }

    public static O_0013 identity() {
        return O_0012.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public final boolean equivalent(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final O_0021 equivalentTo(@CheckForNull Object obj) {
        return new O_0007(this, obj);
    }

    public final int hash(@CheckForNull Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> O_0013 onResultOf(O_0004 o_0004) {
        return new O_0011(o_0004, this);
    }

    public final <S> O_0013 pairwise() {
        return new O_0018(this);
    }

    public final <S> O_0014 wrap(S s) {
        return new O_0014(this, s, null);
    }
}
