package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0012 {
    public static /* synthetic */ boolean O_0001(Unsafe unsafe, O_0016 o_0016, long j, O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        while (!unsafe.compareAndSwapObject(o_0016, j, o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01)) {
            if (unsafe.getObject(o_0016, j) != o_0015) {
                return false;
            }
        }
        return true;
    }
}
