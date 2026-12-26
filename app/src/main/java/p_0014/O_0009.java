package p_0014;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0008 f133O_0001;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0009(O_0008 o_0008, int i) {
        super(i);
        this.f133O_0001 = o_0008;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            byte[] bArr = ((ByteArrayOutputStream) this).buf;
            this.f133O_0001.getClass();
            return new String(bArr, 0, i, O_0010.f138O_0001.name());
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
