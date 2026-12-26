package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class O_0013 {
    public static /* synthetic */ boolean O_0001(Unsafe unsafe, O_0016 o_0016, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(o_0016, j, obj, obj2)) {
            if (unsafe.getObject(o_0016, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
