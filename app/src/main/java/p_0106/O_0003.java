package p_0106;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends p_0024.O_0001 implements O_0005 {

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final ByteBuffer f1765O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public ReadableByteChannel f1766O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public InputStream f1767O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public WritableByteChannel f1768O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public OutputStream f1769O_0016;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        p_0034.O_0003.O_0001(O_0003.class.getName());
    }

    public O_0003(int i) {
        super(2, false);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        this.f1765O_0013 = byteBufferAllocateDirect;
        byteBufferAllocateDirect.position(0);
        byteBufferAllocateDirect.limit(byteBufferAllocateDirect.capacity());
    }

    @Override // p_0024.O_0008
    public final int O_0001() {
        return this.f1765O_0013.capacity();
    }

    @Override // p_0024.O_0008
    public final int O_0002(int i, int i2, int i3, byte[] bArr) {
        if (O_0009()) {
            throw new IllegalStateException("READONLY");
        }
        if (i < 0) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0009(i, "index<0: ", "<0"));
        }
        int i4 = i + i3;
        ByteBuffer byteBuffer = this.f1765O_0013;
        if (i4 > byteBuffer.capacity() && (i3 = byteBuffer.capacity() - i) < 0) {
            StringBuilder sbO_0017 = p_0008.O_0001.O_0017(i, "index>capacity(): ", ">");
            sbO_0017.append(byteBuffer.capacity());
            throw new IllegalArgumentException(sbO_0017.toString());
        }
        try {
            byteBuffer.position(i);
            int iRemaining = byteBuffer.remaining();
            if (i3 > iRemaining) {
                i3 = iRemaining;
            }
            if (i3 > 0) {
                byteBuffer.put(bArr, i2, i3);
            }
            return i3;
        } finally {
            byteBuffer.position(0);
        }
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final void O_0003(OutputStream outputStream) {
        int iWrite;
        WritableByteChannel writableByteChannel = this.f1768O_0015;
        if (writableByteChannel == null || !writableByteChannel.isOpen() || outputStream != this.f1769O_0016) {
            this.f1768O_0015 = Channels.newChannel(outputStream);
            this.f1769O_0016 = outputStream;
        }
        synchronized (this.f1765O_0013) {
            loop0: while (true) {
                int i = 0;
                while (true) {
                    try {
                        try {
                            try {
                                if (!O_0021() || !this.f1768O_0015.isOpen()) {
                                    break loop0;
                                }
                                this.f1765O_0013.position(this.f1710O_0003);
                                this.f1765O_0013.limit(this.f1711O_0006);
                                iWrite = this.f1768O_0015.write(this.f1765O_0013);
                                if (iWrite < 0) {
                                    break loop0;
                                }
                                if (iWrite > 0) {
                                    break;
                                }
                                int i2 = i + 1;
                                if (i > 1) {
                                    break loop0;
                                } else {
                                    i = i2;
                                }
                            } catch (IOException e) {
                                this.f1768O_0015 = null;
                                this.f1769O_0016 = null;
                                throw e;
                            }
                        } catch (Throwable th) {
                            WritableByteChannel writableByteChannel2 = this.f1768O_0015;
                            if (writableByteChannel2 != null && !writableByteChannel2.isOpen()) {
                                this.f1768O_0015 = null;
                                this.f1769O_0016 = null;
                            }
                            this.f1765O_0013.position(0);
                            ByteBuffer byteBuffer = this.f1765O_0013;
                            byteBuffer.limit(byteBuffer.capacity());
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try { throw th2; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                    }
                }
                O_0041(iWrite);
            }
            WritableByteChannel writableByteChannel3 = this.f1768O_0015;
            if (writableByteChannel3 != null && !writableByteChannel3.isOpen()) {
                this.f1768O_0015 = null;
                this.f1769O_0016 = null;
            }
            this.f1765O_0013.position(0);
            ByteBuffer byteBuffer2 = this.f1765O_0013;
            byteBuffer2.limit(byteBuffer2.capacity());
        }
    }

    @Override // p_0024.O_0008
    public final byte O_0008(int i) {
        return this.f1765O_0013.get(i);
    }

    @Override // p_0024.O_0008
    public final byte[] O_0010() {
        return null;
    }

    @Override // p_0024.O_0008
    public final int O_0007(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        ByteBuffer byteBuffer = this.f1765O_0013;
        if ((i4 > byteBuffer.capacity() && (i3 = byteBuffer.capacity() - i) == 0) || i3 < 0) {
            return -1;
        }
        try {
            byteBuffer.position(i);
            byteBuffer.get(bArr, i2, i3);
            return i3;
        } finally {
            byteBuffer.position(0);
        }
    }

    @Override // p_0024.O_0008
    public final void O_0014(int i, byte b) {
        if (O_0009()) {
            throw new IllegalStateException("READONLY");
        }
        if (i < 0) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0009(i, "index<0: ", "<0"));
        }
        ByteBuffer byteBuffer = this.f1765O_0013;
        if (i <= byteBuffer.capacity()) {
            byteBuffer.put(i, b);
        } else {
            StringBuilder sbO_0017 = p_0008.O_0001.O_0017(i, "index>capacity(): ", ">");
            sbO_0017.append(byteBuffer.capacity());
            throw new IllegalArgumentException(sbO_0017.toString());
        }
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final int O_0013(InputStream inputStream, int i) {
        ByteBuffer byteBuffer;
        ReadableByteChannel readableByteChannel = this.f1766O_0004;
        if (readableByteChannel == null || !readableByteChannel.isOpen() || inputStream != this.f1767O_0011) {
            this.f1766O_0004 = Channels.newChannel(inputStream);
            this.f1767O_0011 = inputStream;
        }
        if (i < 0 || i > O_0016()) {
            i = O_0016();
        }
        int i2 = this.f1711O_0006;
        int i3 = i;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        try { do {
            byteBuffer = this.f1765O_0013;
            if (i4 >= i) {
                break;
            }
            try {
                try {
                    byteBuffer.position(i2);
                    byteBuffer.limit(i2 + i3);
                    i6 = this.f1766O_0004.read(byteBuffer);
                    if (i6 < 0) {
                        this.f1766O_0004 = null;
                        this.f1767O_0011 = inputStream;
                        break;
                    }
                    if (i6 > 0) {
                        i2 += i6;
                        i4 += i6;
                        i3 -= i6;
                        O_0038(i2);
                        i5 = 0;
                    } else {
                        int i7 = i5 + 1;
                        if (i5 > 1) {
                            break;
                        }
                        i5 = i7;
                    }
                } catch (IOException e) {
                    this.f1766O_0004 = null;
                    this.f1767O_0011 = inputStream;
                    throw e;
                }
            } catch (Throwable th) {
                ReadableByteChannel readableByteChannel2 = this.f1766O_0004;
                if (readableByteChannel2 != null && !readableByteChannel2.isOpen()) {
                    this.f1766O_0004 = null;
                    this.f1767O_0011 = inputStream;
                }
                byteBuffer.position(0);
                byteBuffer.limit(byteBuffer.capacity());
                try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        } while (inputStream.available() > 0); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        if (i6 >= 0 || i4 != 0) {
            ReadableByteChannel readableByteChannel3 = this.f1766O_0004;
            if (readableByteChannel3 != null && !readableByteChannel3.isOpen()) {
                this.f1766O_0004 = null;
                this.f1767O_0011 = inputStream;
            }
            byteBuffer.position(0);
            byteBuffer.limit(byteBuffer.capacity());
            return i4;
        }
        ReadableByteChannel readableByteChannel4 = this.f1766O_0004;
        if (readableByteChannel4 != null && !readableByteChannel4.isOpen()) {
            this.f1766O_0004 = null;
            this.f1767O_0011 = inputStream;
        }
        byteBuffer.position(0);
        byteBuffer.limit(byteBuffer.capacity());
        return -1;
    }

    @Override // p_0106.O_0005
    public final ByteBuffer O_0004() {
        return this.f1765O_0013;
    }

    @Override // p_0024.O_0008
    public final int O_0011(int i, p_0024.O_0008 o_0008) {
        if (O_0009()) {
            throw new IllegalStateException("READONLY");
        }
        byte[] bArrO_0010 = o_0008.O_0010();
        if (bArrO_0010 != null) {
            p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
            return O_0002(i, o_0001.f1710O_0003, o_0001.O_0020(), bArrO_0010);
        }
        p_0024.O_0008 o_0008Buffer = o_0008.buffer();
        int i2 = 0;
        if (o_0008Buffer instanceof O_0003) {
            ByteBuffer byteBufferDuplicate = ((O_0003) o_0008Buffer).f1765O_0013;
            ByteBuffer byteBuffer = this.f1765O_0013;
            if (byteBufferDuplicate == byteBuffer) {
                byteBufferDuplicate = byteBuffer.duplicate();
            }
            try {
                byteBuffer.position(i);
                int iRemaining = byteBuffer.remaining();
                int iO_0020 = ((p_0024.O_0001) o_0008).O_0020();
                if (iO_0020 <= iRemaining) {
                    iRemaining = iO_0020;
                }
                byteBufferDuplicate.position(((p_0024.O_0001) o_0008).f1710O_0003);
                byteBufferDuplicate.limit(((p_0024.O_0001) o_0008).f1710O_0003 + iRemaining);
                byteBuffer.put(byteBufferDuplicate);
                return iRemaining;
            } finally {
                byteBuffer.position(0);
                byteBufferDuplicate.limit(byteBufferDuplicate.capacity());
                byteBufferDuplicate.position(0);
            }
        }
        this.f1712O_0005 = 0;
        p_0024.O_0001 o_00012 = (p_0024.O_0001) o_0008;
        int iO_00202 = o_00012.O_0020();
        if (i + iO_00202 > O_0001()) {
            iO_00202 = O_0001() - i;
        }
        byte[] bArrO_00102 = o_00012.O_0010();
        if (bArrO_00102 != null) {
            int i3 = o_00012.f1710O_0003;
            while (i2 < iO_00202) {
                O_0014(i, bArrO_00102[i3]);
                i2++;
                i++;
                i3++;
            }
        } else {
            int i4 = o_00012.f1710O_0003;
            while (i2 < iO_00202) {
                O_0014(i, o_00012.O_0008(i4));
                i2++;
                i++;
                i4++;
            }
        }
        return iO_00202;
    }

    public O_0003(ByteBuffer byteBuffer) {
        super(0, false);
        if (byteBuffer.isDirect()) {
            this.f1765O_0013 = byteBuffer;
            O_0029(byteBuffer.position());
            O_0038(byteBuffer.limit());
            return;
        }
        throw new IllegalArgumentException();
    }
}
