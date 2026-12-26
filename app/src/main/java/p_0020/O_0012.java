package p_0020;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 implements O_0004, p_0004.O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ByteBuffer f591O_0001;

    public O_0012() {
        this.f591O_0001 = ByteBuffer.allocate(8);
    }

    @Override // p_0004.O_0012
    public void O_0002(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.f591O_0001) {
            this.f591O_0001.position(0);
            messageDigest.update(this.f591O_0001.putLong(l.longValue()).array());
        }
    }

    @Override // p_0020.O_0004
    public int O_0003() {
        try { return (O_0009() << 8) | O_0009(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0020.O_0004
    public short O_0009() throws O_0013 {
        ByteBuffer byteBuffer = this.f591O_0001;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new O_0013();
    }

    @Override // p_0020.O_0004
    public int read(byte[] bArr, int i) {
        ByteBuffer byteBuffer = this.f591O_0001;
        int iMin = Math.min(i, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // p_0020.O_0004
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f591O_0001;
        int iMin = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public O_0012(ByteBuffer byteBuffer) {
        this.f591O_0001 = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
