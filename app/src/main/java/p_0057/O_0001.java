package p_0057;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends ByteArrayOutputStream {
    public O_0001(int arg0) {}

    public byte[] O_0001() {
        return this.buf;
    }

    public byte[] O_0002() throws IOException {
        byte[] bArr = this.buf;
        if (bArr.length == this.count) {
            return bArr;
        }
        throw new IOException("Size supplied is too small");
    }

    public void O_0003(int i) {
        this.count = i;
    }

    public int getCount() {
        return this.count;
    }
}
