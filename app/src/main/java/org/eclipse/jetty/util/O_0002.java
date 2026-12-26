package org.eclipse.jetty.util;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends Writer {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4461O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public p_0057.O_0001 f4462O_0003 = null;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public OutputStreamWriter f4463O_0006 = null;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public byte[] f4460O_0001 = new byte[2048];

    public final void O_0001(int i) {
        int i2 = this.f4461O_0002;
        int i3 = i2 + i;
        byte[] bArr = this.f4460O_0001;
        if (i3 > bArr.length) {
            byte[] bArr2 = new byte[((bArr.length + i) * 4) / 3];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.f4460O_0001 = bArr2;
        }
    }

    public final void O_0002(char[] cArr, int i, int i2) throws IOException {
        p_0057.O_0001 o_0001 = this.f4462O_0003;
        if (o_0001 == null) {
            this.f4462O_0003 = new p_0057.O_0001(i2 * 2);
            this.f4463O_0006 = new OutputStreamWriter(this.f4462O_0003, "ISO-8859-1");
        } else {
            o_0001.reset();
        }
        this.f4463O_0006.write(cArr, i, i2);
        this.f4463O_0006.flush();
        O_0001(this.f4462O_0003.getCount());
        System.arraycopy(this.f4462O_0003.O_0001(), 0, this.f4460O_0001, this.f4461O_0002, this.f4462O_0003.getCount());
        this.f4461O_0002 = this.f4462O_0003.getCount() + this.f4461O_0002;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) throws IOException {
        O_0001(cArr.length);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 0 || c > 127) {
                O_0002(cArr, i, cArr.length - i);
                return;
            }
            byte[] bArr = this.f4460O_0001;
            int i2 = this.f4461O_0002;
            this.f4461O_0002 = i2 + 1;
            bArr[i2] = (byte) c;
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) throws IOException {
        O_0001(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char c = cArr[i4];
            if (c >= 0 && c <= 127) {
                byte[] bArr = this.f4460O_0001;
                int i5 = this.f4461O_0002;
                this.f4461O_0002 = i5 + 1;
                bArr[i5] = (byte) c;
            } else {
                O_0002(cArr, i4, i2 - i3);
                return;
            }
        }
    }

    @Override // java.io.Writer
    public final void write(String str) throws IOException {
        if (str == null) {
            write("null", 0, 4);
            return;
        }
        int length = str.length();
        O_0001(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 0 && cCharAt <= 127) {
                byte[] bArr = this.f4460O_0001;
                int i2 = this.f4461O_0002;
                this.f4461O_0002 = i2 + 1;
                bArr[i2] = (byte) cCharAt;
            } else {
                O_0002(str.toCharArray(), i, length - i);
                return;
            }
        }
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) throws IOException {
        O_0001(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 0 && cCharAt <= 127) {
                byte[] bArr = this.f4460O_0001;
                int i5 = this.f4461O_0002;
                this.f4461O_0002 = i5 + 1;
                bArr[i5] = (byte) cCharAt;
            } else {
                O_0002(str.toCharArray(), i4, i2 - i3);
                return;
            }
        }
    }
}
