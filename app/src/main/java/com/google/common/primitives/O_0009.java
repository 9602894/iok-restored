package com.google.common.primitives;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final byte[] f3728O_0001;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < 10; i++) {
            bArr[i + 48] = (byte) i;
        }
        for (int i2 = 0; i2 < 26; i2++) {
            byte b = (byte) (i2 + 10);
            bArr[i2 + 65] = b;
            bArr[i2 + 97] = b;
        }
        f3728O_0001 = bArr;
    }
}
