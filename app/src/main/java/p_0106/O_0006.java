package p_0106;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends p_0024.O_0004 implements O_0005 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final ByteBuffer f1770O_0011;

    public O_0006(int i) {
        super(new byte[i], 2);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f1734O_0013);
        this.f1770O_0011 = byteBufferWrap;
        byteBufferWrap.position(0);
        byteBufferWrap.limit(byteBufferWrap.capacity());
    }

    @Override // p_0106.O_0005
    public final ByteBuffer O_0004() {
        return this.f1770O_0011;
    }

    public O_0006(ByteBuffer byteBuffer) {
        super(byteBuffer.array(), 0);
        if (!byteBuffer.isDirect()) {
            this.f1770O_0011 = byteBuffer;
            this.f1710O_0003 = byteBuffer.position();
            this.f1711O_0006 = byteBuffer.limit();
            byteBuffer.position(0);
            byteBuffer.limit(byteBuffer.capacity());
            return;
        }
        throw new IllegalArgumentException();
    }
}
