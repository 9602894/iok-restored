package p_0106;

import p_0024.O_0016;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 implements O_0016 {

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0034.O_0006 f1756O_0007;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final SocketChannel f1757O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ByteBuffer[] f1758O_0002 = new ByteBuffer[2];

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Socket f1759O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final InetSocketAddress f1760O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final InetSocketAddress f1761O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public volatile int f1762O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public volatile boolean f1763O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile boolean f1764O_0010;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1756O_0007 = p_0034.O_0003.O_0001(O_0002.class.getName());
    }

    public O_0002(SocketChannel socketChannel, int i) throws SocketException {
        this.f1757O_0001 = socketChannel;
        this.f1762O_0009 = i;
        Socket socket = socketChannel instanceof SocketChannel ? socketChannel.socket() : null;
        this.f1759O_0003 = socket;
        if (socket == null) {
            this.f1761O_0005 = null;
            this.f1760O_0006 = null;
        } else {
            this.f1760O_0006 = (InetSocketAddress) socket.getLocalSocketAddress();
            this.f1761O_0005 = (InetSocketAddress) socket.getRemoteSocketAddress();
            socket.setSoTimeout(this.f1762O_0009);
        }
    }

    @Override // p_0024.O_0016
    public final void O_0003() {
        Socket socket;
        p_0034.O_0006 o_0006 = f1756O_0007;
        ((p_0034.O_0005) o_0006).O_0006("ishut {}", this);
        this.f1763O_0008 = true;
        if (!this.f1757O_0001.isOpen() || (socket = this.f1759O_0003) == null) {
            return;
        }
        try {
            if (!socket.isInputShutdown()) {
                try { this.f1759O_0003.shutdownInput(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        } catch (Exception e) {
            ((p_0034.O_0005) o_0006).O_0006(e.toString(), new Object[0]);
            ((p_0034.O_0005) o_0006).O_0014(e);
        } finally {
            if (this.f1764O_0010) {
                close();
            }
        }
    }

    @Override // p_0024.O_0016
    public final boolean O_0005() {
        SocketChannel socketChannel = this.f1757O_0001;
        return !(socketChannel instanceof SelectableChannel) || socketChannel.isBlocking();
    }

    @Override // p_0024.O_0016
    public final String O_0009() {
        if (this.f1759O_0003 == null) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.f1760O_0006;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || inetSocketAddress.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : inetSocketAddress.getAddress().getHostAddress();
    }

    @Override // p_0024.O_0016
    public final int O_0008() {
        return this.f1762O_0009;
    }

    @Override // p_0024.O_0016
    public final boolean O_0007() {
        Socket socket;
        return this.f1764O_0010 || !this.f1757O_0001.isOpen() || ((socket = this.f1759O_0003) != null && socket.isOutputShutdown());
    }

    @Override // p_0024.O_0016
    public final boolean O_0012() {
        Socket socket;
        return this.f1763O_0008 || !this.f1757O_0001.isOpen() || ((socket = this.f1759O_0003) != null && socket.isInputShutdown());
    }

    @Override // p_0024.O_0016
    public final void O_0013() {
        Socket socket;
        p_0034.O_0006 o_0006 = f1756O_0007;
        ((p_0034.O_0005) o_0006).O_0006("oshut {}", this);
        this.f1764O_0010 = true;
        if (!this.f1757O_0001.isOpen() || (socket = this.f1759O_0003) == null) {
            return;
        }
        try {
            if (!socket.isOutputShutdown()) {
                try { this.f1759O_0003.shutdownOutput(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        } catch (Exception e) {
            ((p_0034.O_0005) o_0006).O_0006(e.toString(), new Object[0]);
            ((p_0034.O_0005) o_0006).O_0014(e);
        } finally {
            if (this.f1763O_0008) {
                close();
            }
        }
    }

    @Override // p_0024.O_0016
    public int O_0016(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        int iO_0019;
        p_0024.O_0008 o_0008Buffer = o_0008 == null ? null : o_0008.buffer();
        p_0024.O_0008 o_0008Buffer2 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null ? o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.buffer() : null;
        int iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 = 0;
        if (!(this.f1757O_0001 instanceof GatheringByteChannel) || o_0008 == null || ((p_0024.O_0001) o_0008).O_0020() == 0 || !(o_0008Buffer instanceof O_0005) || o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020() == 0 || !(o_0008Buffer2 instanceof O_0005)) {
            if (o_0008 != null && ((p_0024.O_0001) o_0008).O_0020() > 0) {
                iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 = O_0019(o_0008);
            }
            iO_0019 = ((o_0008 == null || ((p_0024.O_0001) o_0008).O_0020() == 0) && o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020() > 0) ? O_0019(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) + iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1 : iO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo1;
            if ((o_0008 == null || ((p_0024.O_0001) o_0008).O_0020() == 0) && o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null) {
                ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020();
            }
        } else {
            ByteBuffer byteBufferO_0004 = ((O_0005) o_0008Buffer).O_0004();
            ByteBuffer byteBufferO_00042 = ((O_0005) o_0008Buffer2).O_0004();
            synchronized (this) {
                try {
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferO_0004.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.position(((p_0024.O_0001) o_0008).f1710O_0003);
                    byteBufferAsReadOnlyBuffer.limit(((p_0024.O_0001) o_0008).f1711O_0006);
                    ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferO_00042.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer2.position(((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1710O_0003);
                    byteBufferAsReadOnlyBuffer2.limit(((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1711O_0006);
                    ByteBuffer[] byteBufferArr = this.f1758O_0002;
                    byteBufferArr[0] = byteBufferAsReadOnlyBuffer;
                    byteBufferArr[1] = byteBufferAsReadOnlyBuffer2;
                    iO_0019 = (int) this.f1757O_0001.write(byteBufferArr);
                    p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
                    int iO_0020 = o_0001.O_0020();
                    if (iO_0019 > iO_0020) {
                        o_0008.clear();
                        ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0041(iO_0019 - iO_0020);
                    } else if (iO_0019 > 0) {
                        o_0001.O_0041(iO_0019);
                    }
                } catch (Throwable th) {
                    try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
        }
        return iO_0019;
    }

    @Override // p_0024.O_0016
    public final String O_0017() {
        InetSocketAddress inetSocketAddress;
        if (this.f1759O_0003 == null || (inetSocketAddress = this.f1761O_0005) == null) {
            return null;
        }
        return inetSocketAddress.getAddress().getHostAddress();
    }

    @Override // p_0024.O_0016
    public final int getLocalPort() {
        if (this.f1759O_0003 == null) {
            return 0;
        }
        InetSocketAddress inetSocketAddress = this.f1760O_0006;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // p_0024.O_0016
    public final Object getTransport() {
        return this.f1757O_0001;
    }

    @Override // p_0024.O_0016
    public final boolean isOpen() {
        return this.f1757O_0001.isOpen();
    }

    @Override // p_0024.O_0016
    public final void flush() {
    }
}
