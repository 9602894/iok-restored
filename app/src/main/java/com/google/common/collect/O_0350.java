package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0350 extends O_0079 {
    public O_0350(int arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public transient long[] f3656O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public transient int f3657O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public transient int f3658O_0014;

    @Override // com.google.common.collect.O_0079
    public final void O_0001() {
        super.O_0001();
        this.f3657O_0012 = -2;
        this.f3658O_0014 = -2;
    }

    @Override // com.google.common.collect.O_0079
    public final int O_0003() {
        int i = this.f3657O_0012;
        if (i == -2) {
            return -1;
        }
        return i;
    }

    @Override // com.google.common.collect.O_0079
    public final void O_0008(int i) {
        super.O_0008(i);
        this.f3657O_0012 = -2;
        this.f3658O_0014 = -2;
        long[] jArr = new long[i];
        this.f3656O_0007 = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.O_0079
    public final void O_0010(int i, Object obj, int i2, int i3) {
        super.O_0010(i, obj, i2, i3);
        O_0017(this.f3658O_0014, i);
        O_0017(i, -2);
    }

    @Override // com.google.common.collect.O_0079
    public final void O_0007(int i) {
        int i2 = this.f3650O_0003 - 1;
        long j = this.f3656O_0007[i];
        O_0017((int) (j >>> 32), (int) j);
        if (i < i2) {
            O_0017((int) (this.f3656O_0007[i2] >>> 32), i);
            O_0017(i, (int) this.f3656O_0007[i2]);
        }
        super.O_0007(i);
    }

    @Override // com.google.common.collect.O_0079
    public final int O_0012(int i) {
        int i2 = (int) this.f3656O_0007[i];
        if (i2 == -2) {
            return -1;
        }
        return i2;
    }

    @Override // com.google.common.collect.O_0079
    public final int O_0014(int i, int i2) {
        return i == this.f3650O_0003 ? i2 : i;
    }

    @Override // com.google.common.collect.O_0079
    public final void O_0015(int i) {
        super.O_0015(i);
        long[] jArr = this.f3656O_0007;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        this.f3656O_0007 = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i, -1L);
    }

    public final void O_0017(int i, int i2) {
        if (i == -2) {
            this.f3657O_0012 = i2;
        } else {
            long[] jArr = this.f3656O_0007;
            jArr[i] = (jArr[i] & (-4294967296L)) | (((long) i2) & 4294967295L);
        }
        if (i2 == -2) {
            this.f3658O_0014 = i;
        } else {
            long[] jArr2 = this.f3656O_0007;
            jArr2[i2] = (4294967295L & jArr2[i2]) | (((long) i) << 32);
        }
    }
}
