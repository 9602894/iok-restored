package com.google.common.primitives;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int[] f3724O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3725O_0002 = 0;

    public O_0003(int i) {
        this.f3724O_0001 = new int[i];
    }

    public final void O_0001(int i) {
        int i2 = this.f3725O_0002 + i;
        int[] iArr = this.f3724O_0001;
        if (i2 > iArr.length) {
            int length = iArr.length;
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = length + (length >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                iHighestOneBit = Integer.MAX_VALUE;
            }
            this.f3724O_0001 = Arrays.copyOf(iArr, iHighestOneBit);
        }
    }
}
