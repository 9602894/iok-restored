package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final byte[] f2902O_0003 = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final int f2903O_0006 = 31;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final byte f2904O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f2905O_0002;

    public O_0007(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0005(i, "Cannot add invalid orientation: "));
        }
        this.f2904O_0001 = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        int i2;
        int i3 = this.f2905O_0002;
        if (i3 < 2 || i3 > (i2 = f2903O_0006)) {
            i = super.read();
        } else {
            i = i3 == i2 ? this.f2904O_0001 : f2902O_0003[i3 - 2] & 255;
        }
        if (i != -1) {
            this.f2905O_0002++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f2905O_0002 = (int) (((long) this.f2905O_0002) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.f2905O_0002;
        int i5 = f2903O_0006;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f2904O_0001;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(f2902O_0003, this.f2905O_0002 - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.f2905O_0002 += i3;
        }
        return i3;
    }
}
