package p_0066;

import p_0034.O_0003;
import p_0034.O_0006;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Properties;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public class O_0001 extends O_0002 {

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final O_0006 f1747O_0007;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final Socket f1748O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final InetSocketAddress f1749O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final InetSocketAddress f1750O_0010;

    static {
        Properties properties = O_0003.f1983O_0001;
        f1747O_0007 = O_0003.O_0001(O_0001.class.getName());
    }

    public O_0001(Socket socket) {
        try { super(socket.getInputStream(), socket.getOutputStream()); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f1748O_0009 = socket;
        this.f1749O_0008 = (InetSocketAddress) socket.getLocalSocketAddress();
        this.f1750O_0010 = (InetSocketAddress) socket.getRemoteSocketAddress();
        try { this.f1753O_0003 = socket.getSoTimeout(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0024.O_0016
    public final void O_0001(int i) {
        try {
            O_0001Impl(i);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0001Impl(int i) throws SocketException {
        if (i != this.f1753O_0003) {
            this.f1748O_0009.setSoTimeout(i > 0 ? i : 0);
        }
        this.f1753O_0003 = i;
    }

    @Override // p_0024.O_0016
    public final void O_0003() {
        try {
            O_0003Impl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0003Impl() throws IOException {
        InputStream inputStream;
        Socket socket = this.f1748O_0009;
        if (socket instanceof SSLSocket) {
            this.f1754O_0006 = true;
            if (!this.f1755O_0005 || (inputStream = this.f1751O_0001) == null) {
                return;
            }
            inputStream.close();
            return;
        }
        if (socket.isClosed()) {
            return;
        }
        if (!socket.isInputShutdown()) {
            socket.shutdownInput();
        }
        if (socket.isOutputShutdown()) {
            socket.close();
        }
    }

    @Override // p_0024.O_0016
    public final String O_0009() {
        InetSocketAddress inetSocketAddress = this.f1749O_0008;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || inetSocketAddress.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : inetSocketAddress.getAddress().getHostAddress();
    }

    @Override // p_0024.O_0016
    public final boolean O_0007() {
        Socket socket = this.f1748O_0009;
        if (socket instanceof SSLSocket) {
            return this.f1755O_0005;
        }
        return socket.isClosed() || socket.isOutputShutdown();
    }

    @Override // p_0024.O_0016
    public final boolean O_0012() {
        Socket socket = this.f1748O_0009;
        if (socket instanceof SSLSocket) {
            return this.f1754O_0006;
        }
        return socket.isClosed() || socket.isInputShutdown();
    }

    @Override // p_0024.O_0016
    public final void O_0013() {
        try {
            O_0013Impl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0013Impl() throws IOException {
        OutputStream outputStream;
        Socket socket = this.f1748O_0009;
        if (socket instanceof SSLSocket) {
            this.f1755O_0005 = true;
            if (!this.f1754O_0006 || (outputStream = this.f1752O_0002) == null) {
                return;
            }
            outputStream.close();
            return;
        }
        if (socket.isClosed()) {
            return;
        }
        if (!socket.isOutputShutdown()) {
            socket.shutdownOutput();
        }
        if (socket.isInputShutdown()) {
            socket.close();
        }
    }

    @Override // p_0024.O_0016
    public final String O_0017() {
        InetAddress address;
        InetSocketAddress inetSocketAddress = this.f1750O_0010;
        if (inetSocketAddress == null || (address = inetSocketAddress.getAddress()) == null) {
            return null;
        }
        return address.getHostAddress();
    }

    @Override // p_0024.O_0016
    public void close() {
        try {
            closeImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void closeImpl() throws IOException {
        this.f1748O_0009.close();
        this.f1751O_0001 = null;
        this.f1752O_0002 = null;
    }

    @Override // p_0024.O_0016
    public final int getLocalPort() {
        InetSocketAddress inetSocketAddress = this.f1749O_0008;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // p_0024.O_0016
    public final Object getTransport() {
        return this.f1748O_0009;
    }

    @Override // p_0024.O_0016
    public final boolean isOpen() {
        Socket socket;
        return (this.f1751O_0001 == null || (socket = this.f1748O_0009) == null || socket.isClosed()) ? false : true;
    }

    public final String toString() {
        return this.f1749O_0008 + " <--> " + this.f1750O_0010;
    }

    public O_0001(Socket socket, int i) throws SocketException {
        try { super(socket.getInputStream(), socket.getOutputStream()); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f1748O_0009 = socket;
        this.f1749O_0008 = (InetSocketAddress) socket.getLocalSocketAddress();
        this.f1750O_0010 = (InetSocketAddress) socket.getRemoteSocketAddress();
        socket.setSoTimeout(i > 0 ? i : 0);
        this.f1753O_0003 = i;
    }
}
