package p_0020;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 implements p_0004.O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ByteBuffer f592O_0001;

    public O_0014() {
        this.f592O_0001 = ByteBuffer.allocate(4);
    }

    public short O_0001(int i) {
        ByteBuffer byteBuffer = this.f592O_0001;
        if (byteBuffer.remaining() - i >= 2) {
            return byteBuffer.getShort(i);
        }
        return (short) -1;
    }

    @Override // p_0004.O_0012
    public void O_0002(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.f592O_0001) {
            this.f592O_0001.position(0);
            messageDigest.update(this.f592O_0001.putInt(num.intValue()).array());
        }
    }

    public O_0014(byte[] bArr, int i) {
        this.f592O_0001 = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
    }
}
