package com.bumptech.glide.load.data;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends OutputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final FileOutputStream f2895O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public byte[] f2896O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0016.O_0008 f2897O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f2898O_0006;

    public O_0003(FileOutputStream fileOutputStream, p_0016.O_0008 o_0008) {
        this.f2895O_0001 = fileOutputStream;
        this.f2897O_0003 = o_0008;
        this.f2896O_0002 = (byte[]) o_0008.O_0006(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f2895O_0001;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f2896O_0002;
            if (bArr != null) {
                this.f2897O_0003.O_0010(bArr);
                this.f2896O_0002 = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.f2898O_0006;
        FileOutputStream fileOutputStream = this.f2895O_0001;
        if (i > 0) {
            fileOutputStream.write(this.f2896O_0002, 0, i);
            this.f2898O_0006 = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.f2896O_0002;
        int i2 = this.f2898O_0006;
        int i3 = i2 + 1;
        this.f2898O_0006 = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.f2895O_0001.write(bArr, 0, i3);
        this.f2898O_0006 = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f2898O_0006;
            FileOutputStream fileOutputStream = this.f2895O_0001;
            if (i6 == 0 && i4 >= this.f2896O_0002.length) {
                fileOutputStream.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f2896O_0002.length - i6);
            System.arraycopy(bArr, i5, this.f2896O_0002, this.f2898O_0006, iMin);
            int i7 = this.f2898O_0006 + iMin;
            this.f2898O_0006 = i7;
            i3 += iMin;
            byte[] bArr2 = this.f2896O_0002;
            if (i7 == bArr2.length && i7 > 0) {
                fileOutputStream.write(bArr2, 0, i7);
                this.f2898O_0006 = 0;
            }
        } while (i3 < i2);
    }
}
