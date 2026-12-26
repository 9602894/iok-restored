package p_0104;

import p_0065.O_0012;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0012 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final ResourceBundle f1676O_0003 = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1677O_0002;

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f1677O_0002++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        ResourceBundle resourceBundle = f1676O_0003;
        if (bArr == null) {
            throw new NullPointerException(resourceBundle.getString("err.io.nullArray"));
        }
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException(MessageFormat.format(resourceBundle.getString("err.io.indexOutOfBounds"), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
        }
        this.f1677O_0002 += i2;
    }
}
