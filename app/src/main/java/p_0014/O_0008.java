package p_0014;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements Closeable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final FileInputStream f134O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public byte[] f135O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f136O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f137O_0006;

    public O_0008(FileInputStream fileInputStream) {
        Charset charset = O_0010.f138O_0001;
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(charset)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f134O_0001 = fileInputStream;
        this.f135O_0002 = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String O_0001() {
        int i;
        synchronized (this.f134O_0001) {
            try {
                byte[] bArr = this.f135O_0002;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f136O_0003 >= this.f137O_0006) {
                    int i2 = this.f134O_0001.read(bArr, 0, bArr.length);
                    if (i2 == -1) {
                        throw new EOFException();
                    }
                    this.f136O_0003 = 0;
                    this.f137O_0006 = i2;
                }
                for (int i3 = this.f136O_0003; i3 != this.f137O_0006; i3++) {
                    byte[] bArr2 = this.f135O_0002;
                    if (bArr2[i3] == 10) {
                        int i4 = this.f136O_0003;
                        if (i3 != i4) {
                            i = i3 - 1;
                            if (bArr2[i] != 13) {
                                i = i3;
                            }
                        } else {
                            i = i3;
                        }
                        String str = new String(bArr2, i4, i - i4, O_0010.f138O_0001.name());
                        this.f136O_0003 = i3 + 1;
                        return str;
                    }
                }
                O_0009 o_0009 = new O_0009(this, (this.f137O_0006 - this.f136O_0003) + 80);
                while (true) {
                    byte[] bArr3 = this.f135O_0002;
                    int i5 = this.f136O_0003;
                    o_0009.write(bArr3, i5, this.f137O_0006 - i5);
                    this.f137O_0006 = -1;
                    byte[] bArr4 = this.f135O_0002;
                    int i6 = this.f134O_0001.read(bArr4, 0, bArr4.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.f136O_0003 = 0;
                    this.f137O_0006 = i6;
                    for (int i7 = 0; i7 != this.f137O_0006; i7++) {
                        byte[] bArr5 = this.f135O_0002;
                        if (bArr5[i7] == 10) {
                            int i8 = this.f136O_0003;
                            if (i7 != i8) {
                                o_0009.write(bArr5, i8, i7 - i8);
                            }
                            this.f136O_0003 = i7 + 1;
                            return o_0009.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f134O_0001) {
            try {
                if (this.f135O_0002 != null) {
                    this.f135O_0002 = null;
                    this.f134O_0001.close();
                }
            } catch (Throwable th) {
                try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }
}
