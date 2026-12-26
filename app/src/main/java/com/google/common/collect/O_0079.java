package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class O_0079 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Object[] f3648O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient int[] f3649O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient int f3650O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient int f3651O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public transient int[] f3652O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient long[] f3653O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public transient float f3654O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public transient int f3655O_0010;

    public O_0079() {
    }

    public O_0079(int i) {
        O_0008(i);
    }

    public void O_0001() {
        this.f3651O_0006++;
        Arrays.fill(this.f3648O_0001, 0, this.f3650O_0003, (Object) null);
        Arrays.fill(this.f3649O_0002, 0, this.f3650O_0003, 0);
        Arrays.fill(this.f3652O_0005, -1);
        Arrays.fill(this.f3653O_0009, -1L);
        this.f3650O_0003 = 0;
    }

    public final void O_0002(int i) {
        if (i > this.f3653O_0009.length) {
            O_0015(i);
        }
        if (i >= this.f3655O_0010) {
            O_0016(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    public int O_0003() {
        return this.f3650O_0003 == 0 ? -1 : 0;
    }

    public final int O_0006(Object obj) {
        int iO_0009 = O_0009(obj);
        if (iO_0009 == -1) {
            return 0;
        }
        return this.f3649O_0002[iO_0009];
    }

    public final int O_0005(int i) {
        org.eclipse.jetty.util.O_0007.O_0008(i, this.f3650O_0003);
        return this.f3649O_0002[i];
    }

    public final int O_0009(Object obj) {
        int iO_0035 = O_0039.O_0035(obj);
        int[] iArr = this.f3652O_0005;
        int i = iArr[(iArr.length - 1) & iO_0035];
        while (i != -1) {
            long j = this.f3653O_0009[i];
            if (((int) (j >>> 32)) == iO_0035 && com.bumptech.glide.O_0006.O_0010(obj, this.f3648O_0001[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    public void O_0008(int i) {
        org.eclipse.jetty.util.O_0007.O_0006("Initial capacity must be non-negative", i >= 0);
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) 1.0f) * ((double) iHighestOneBit)))) {
            int i2 = iHighestOneBit << 1;
            iHighestOneBit = i2 > 0 ? i2 : 1073741824;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f3652O_0005 = iArr;
        this.f3654O_0008 = 1.0f;
        this.f3648O_0001 = new Object[i];
        this.f3649O_0002 = new int[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        this.f3653O_0009 = jArr;
        this.f3655O_0010 = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    public void O_0010(int i, Object obj, int i2, int i3) {
        this.f3653O_0009[i] = (((long) i3) << 32) | 4294967295L;
        this.f3648O_0001[i] = obj;
        this.f3649O_0002[i] = i2;
    }

    public void O_0007(int i) {
        int i2 = this.f3650O_0003 - 1;
        if (i >= i2) {
            this.f3648O_0001[i] = null;
            this.f3649O_0002[i] = 0;
            this.f3653O_0009[i] = -1;
            return;
        }
        Object[] objArr = this.f3648O_0001;
        objArr[i] = objArr[i2];
        int[] iArr = this.f3649O_0002;
        iArr[i] = iArr[i2];
        objArr[i2] = null;
        iArr[i2] = 0;
        long[] jArr = this.f3653O_0009;
        long j = jArr[i2];
        jArr[i] = j;
        jArr[i2] = -1;
        int[] iArr2 = this.f3652O_0005;
        int length = ((int) (j >>> 32)) & (iArr2.length - 1);
        int i3 = iArr2[length];
        if (i3 == i2) {
            iArr2[length] = i;
            return;
        }
        while (true) {
            long[] jArr2 = this.f3653O_0009;
            long j2 = jArr2[i3];
            int i4 = (int) j2;
            if (i4 == i2) {
                jArr2[i3] = (j2 & (-4294967296L)) | (4294967295L & ((long) i));
                return;
            }
            i3 = i4;
        }
    }

    public int O_0012(int i) {
        int i2 = i + 1;
        if (i2 < this.f3650O_0003) {
            return i2;
        }
        return -1;
    }

    public int O_0014(int i, int i2) {
        return i - 1;
    }

    public final int O_0013(int i, Object obj) {
        if (i <= 0) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0005(i, "count must be positive but was: "));
        }
        long[] jArr = this.f3653O_0009;
        Object[] objArr = this.f3648O_0001;
        int[] iArr = this.f3649O_0002;
        int iO_0035 = O_0039.O_0035(obj);
        int[] iArr2 = this.f3652O_0005;
        int length = (iArr2.length - 1) & iO_0035;
        int i2 = this.f3650O_0003;
        int i3 = iArr2[length];
        if (i3 == -1) {
            iArr2[length] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (((int) (j >>> 32)) == iO_0035 && com.bumptech.glide.O_0006.O_0010(obj, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return i4;
                }
                int i5 = (int) j;
                if (i5 == -1) {
                    jArr[i3] = ((-4294967296L) & j) | (4294967295L & ((long) i2));
                    break;
                }
                i3 = i5;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i6 = i2 + 1;
        int length2 = this.f3653O_0009.length;
        if (i6 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            int i7 = iMax >= 0 ? iMax : Integer.MAX_VALUE;
            if (i7 != length2) {
                O_0015(i7);
            }
        }
        O_0010(i2, obj, i, iO_0035);
        this.f3650O_0003 = i6;
        if (i2 >= this.f3655O_0010) {
            O_0016(this.f3652O_0005.length * 2);
        }
        this.f3651O_0006++;
        return 0;
    }

    public final int O_0004(Object obj, int i) {
        int[] iArr = this.f3652O_0005;
        int length = (iArr.length - 1) & i;
        int i2 = iArr[length];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (((int) (this.f3653O_0009[i2] >>> 32)) == i && com.bumptech.glide.O_0006.O_0010(obj, this.f3648O_0001[i2])) {
                int i4 = this.f3649O_0002[i2];
                if (i3 == -1) {
                    this.f3652O_0005[length] = (int) this.f3653O_0009[i2];
                } else {
                    long[] jArr = this.f3653O_0009;
                    jArr[i3] = (jArr[i3] & (-4294967296L)) | (4294967295L & ((long) ((int) jArr[i2])));
                }
                O_0007(i2);
                this.f3650O_0003--;
                this.f3651O_0006++;
                return i4;
            }
            int i5 = (int) this.f3653O_0009[i2];
            if (i5 == -1) {
                return 0;
            }
            i3 = i2;
            i2 = i5;
        }
    }

    public final int O_0011(int i) {
        return O_0004(this.f3648O_0001[i], (int) (this.f3653O_0009[i] >>> 32));
    }

    public void O_0015(int i) {
        this.f3648O_0001 = Arrays.copyOf(this.f3648O_0001, i);
        this.f3649O_0002 = Arrays.copyOf(this.f3649O_0002, i);
        long[] jArr = this.f3653O_0009;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.f3653O_0009 = jArrCopyOf;
    }

    public final void O_0016(int i) {
        if (this.f3652O_0005.length >= 1073741824) {
            this.f3655O_0010 = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f3654O_0008)) + 1;
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f3653O_0009;
        int i3 = i - 1;
        for (int i4 = 0; i4 < this.f3650O_0003; i4++) {
            int i5 = (int) (jArr[i4] >>> 32);
            int i6 = i5 & i3;
            int i7 = iArr[i6];
            iArr[i6] = i4;
            jArr[i4] = (((long) i5) << 32) | (((long) i7) & 4294967295L);
        }
        this.f3655O_0010 = i2;
        this.f3652O_0005 = iArr;
    }
}
