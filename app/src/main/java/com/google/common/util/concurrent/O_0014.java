package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0014 {
    public static /* synthetic */ boolean O_0001(Unsafe unsafe, O_0016 o_0016, long j, O_0006 o_0006, O_0006 o_00062) {
        while (!unsafe.compareAndSwapObject(o_0016, j, o_0006, o_00062)) {
            if (unsafe.getObject(o_0016, j) != o_0006) {
                return false;
            }
        }
        return true;
    }
}
