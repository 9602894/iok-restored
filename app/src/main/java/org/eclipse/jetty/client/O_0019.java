package org.eclipse.jetty.client;

import com.google.common.util.concurrent.O_0028;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Properties;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0019 extends org.eclipse.jetty.util.component.O_0001 implements O_0007 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0034.O_0006 f4267O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0014 f4268O_0001;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4267O_0002 = p_0034.O_0003.O_0001(O_0019.class.getName());
    }

    public O_0019(O_0014 o_0014) {
        this.f4268O_0001 = o_0014;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // org.eclipse.jetty.client.O_0007
    public final void O_0002(O_0013 o_0013) throws IOException {
        Socket socketCreateSocket;
        if (o_0013.f4247O_0008) {
            p_0139.O_0001 o_0001 = o_0013.f4248O_0010;
            SSLSocket sSLSocket = (SSLSocket) o_0001.f2037O_0013.getSocketFactory().createSocket();
            sSLSocket.setEnabledCipherSuites(o_0001.O_0013(sSLSocket.getEnabledCipherSuites(), sSLSocket.getSupportedCipherSuites()));
            sSLSocket.setEnabledProtocols(o_0001.O_0004(sSLSocket.getEnabledProtocols(), sSLSocket.getSupportedProtocols()));
            socketCreateSocket = sSLSocket;
        } else {
            socketCreateSocket = SocketFactory.getDefault().createSocket();
        }
        socketCreateSocket.setSoTimeout(0);
        socketCreateSocket.setTcpNoDelay(true);
        O_0003 o_0003 = o_0013.f4246O_0009;
        o_0003.getClass();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(o_0003.f4214O_0001, o_0003.f4215O_0002);
        O_0014 o_0014 = this.f4268O_0001;
        socketCreateSocket.connect(inetSocketAddress, o_0014.f4235O_0004);
        p_0066.O_0001 o_00012 = new p_0066.O_0001(socketCreateSocket);
        org.eclipse.jetty.http.O_0006 o_0006 = o_0014.f4239O_0017;
        O_0005 o_0005 = new O_0005(o_0006.f4297O_0012, o_0006.f4298O_0014, o_00012);
        o_0005.f4223O_0015 = false;
        o_0005.f4206O_0006 = o_0013;
        o_0013.O_0003(o_0005);
        o_0014.f4231O_0007.dispatch(new O_0028(o_0005, o_0013, 4));
    }
}
