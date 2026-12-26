package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0018 extends p_0047.O_0001 {
    @Override // p_0047.O_0001
    public final int O_0005(O_0031 o_0031) {
        int i;
        synchronized (o_0031) {
            i = o_0031.f3767O_0007 - 1;
            o_0031.f3767O_0007 = i;
        }
        return i;
    }
}
