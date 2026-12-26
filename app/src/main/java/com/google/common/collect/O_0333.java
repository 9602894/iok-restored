package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0333 extends O_0059 implements Serializable {
    static final O_0059 INSTANCE = new O_0333();
    private static final long serialVersionUID = 0;

    // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        O_0036 o_0036 = (O_0036) obj;
        O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = (O_0036) obj2;
        return O_0064.f3492O_0001.O_0003(o_0036.lowerBound, o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBound).O_0003(o_0036.upperBound, o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound).O_0008();
    }
}
