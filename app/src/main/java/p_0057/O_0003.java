package p_0057;

import com.facebook.crypto.cipher.NativeGCMCipher;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends OutputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0001 f858O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final NativeGCMCipher f859O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f860O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final byte[] f861O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final byte[] f862O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f863O_0009 = false;

    public O_0003(O_0001 o_0001, NativeGCMCipher nativeGCMCipher, int i) {
        this.f858O_0001 = o_0001;
        this.f859O_0002 = nativeGCMCipher;
        this.f862O_0005 = new byte[i];
        int iO_0008 = nativeGCMCipher.O_0008();
        byte[] bArr = new byte[iO_0008 + 256];
        this.f860O_0003 = bArr.length - iO_0008;
        this.f861O_0006 = bArr;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        O_0001 o_0001 = this.f858O_0001;
        try {
            byte[] bArr = this.f862O_0005;
            NativeGCMCipher nativeGCMCipher = this.f859O_0002;
            if (!this.f863O_0009) {
                this.f863O_0009 = true;
                try {
                    nativeGCMCipher.O_0006(bArr, bArr.length);
                    o_0001.write(bArr);
                    nativeGCMCipher.O_0003();
                } catch (Throwable th) {
                    nativeGCMCipher.O_0003();
                    throw th;
                }
            }
            o_0001.close();
        } catch (Throwable th2) {
            o_0001.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f858O_0001.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2;
        O_0001 o_0001;
        int i3 = i + i2;
        if (bArr.length < i3) {
            throw new ArrayIndexOutOfBoundsException(i3);
        }
        int i4 = this.f860O_0003;
        int i5 = i2 / i4;
        int i6 = i2 % i4;
        int i7 = i;
        int i8 = 0;
        while (true) {
            bArr2 = this.f861O_0006;
            o_0001 = this.f858O_0001;
            if (i8 >= i5) {
                break;
            }
            o_0001.write(bArr2, 0, this.f859O_0002.O_0010(bArr, i7, this.f860O_0003, bArr2, 0));
            i7 += i4;
            i8++;
        }
        if (i6 > 0) {
            o_0001.write(bArr2, 0, this.f859O_0002.O_0010(bArr, i7, i6, bArr2, 0));
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }
}
