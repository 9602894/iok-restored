package p_0024;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0008 extends Cloneable {
    int O_0001();

    int O_0002(int i, int i2, int i3, byte[] bArr);

    void O_0003(OutputStream outputStream) throws IOException;

    boolean O_0006(O_0008 o_0008);

    O_0008 O_0005(int i, int i2);

    boolean O_0009();

    byte O_0008(int i);

    byte[] O_0010();

    int O_0007(int i, int i2, int i3, byte[] bArr);

    boolean O_0012();

    void O_0014(int i, byte b);

    int O_0013(InputStream inputStream, int i) throws IOException;

    int O_0011(int i, O_0008 o_0008);

    void O_0015();

    int O_0016();

    O_0008 buffer();

    void clear();

    byte get();
}
