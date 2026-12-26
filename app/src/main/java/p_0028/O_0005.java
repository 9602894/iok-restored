package p_0028;

import p_0004.O_0013;
import p_0015.O_0035;
import p_0020.O_0030;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0002 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0005 f707O_0002 = new O_0005(0);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f708O_0001;

    public /* synthetic */ O_0005(int i) {
        this.f708O_0001 = i;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    @Override // p_0028.O_0002
    public final O_0035 O_0007(O_0035 o_0035, O_0013 o_0013) {
        p_0032.O_0002 o_0002;
        byte[] bArrArray;
        switch (this.f708O_0001) {
            case 0:
                return o_0035;
            default:
                ByteBuffer byteBufferAsReadOnlyBuffer = ((p_0026.O_0003) o_0035.get()).f662O_0001.f661O_0001.f680O_0001.f168O_0006.asReadOnlyBuffer();
                AtomicReference atomicReference = p_0032.O_0003.f809O_0001;
                if (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) {
                    o_0002 = null;
                } else {
                    byte[] bArrArray2 = byteBufferAsReadOnlyBuffer.array();
                    int iArrayOffset = byteBufferAsReadOnlyBuffer.arrayOffset();
                    int iLimit = byteBufferAsReadOnlyBuffer.limit();
                    o_0002 = new p_0032.O_0002();
                    o_0002.f808O_0003 = bArrArray2;
                    o_0002.f806O_0001 = iArrayOffset;
                    o_0002.f807O_0002 = iLimit;
                }
                if (o_0002 == null || o_0002.f806O_0001 != 0) {
                    ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
                    byteBufferAsReadOnlyBuffer2.get(bArr);
                    bArrArray = bArr;
                } else {
                    if (o_0002.f807O_0002 == ((byte[]) o_0002.f808O_0003).length) {
                        bArrArray = byteBufferAsReadOnlyBuffer.array();
                    } else {
                        ByteBuffer byteBufferAsReadOnlyBuffer3 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                        byte[] bArr2 = new byte[byteBufferAsReadOnlyBuffer3.limit()];
                        byteBufferAsReadOnlyBuffer3.get(bArr2);
                        bArrArray = bArr2;
                    }
                }
                return new O_0030(bArrArray);
        }
    }
}
