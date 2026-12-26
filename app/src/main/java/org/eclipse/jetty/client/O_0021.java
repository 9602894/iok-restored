package org.eclipse.jetty.client;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0021 extends org.eclipse.jetty.util.component.O_0003 implements O_0007 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0034.O_0006 f4263O_0009;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0014 f4264O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0022 f4265O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final ConcurrentHashMap f4266O_0005;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4263O_0009 = p_0034.O_0003.O_0001(O_0021.class.getName());
    }

    public O_0021(O_0014 o_0014) {
        O_0022 o_0022 = new O_0022(this);
        this.f4265O_0006 = o_0022;
        this.f4266O_0005 = new ConcurrentHashMap();
        this.f4264O_0003 = o_0014;
        O_0013(o_0014, false);
        O_0013(o_0022, true);
    }

    @Override // org.eclipse.jetty.client.O_0007
    public final void O_0002(O_0013 o_0013) throws IOException {
        O_0014 o_0014 = this.f4264O_0003;
        SocketChannel socketChannelOpen = null;
        try {
            socketChannelOpen = SocketChannel.open();
            o_0013.getClass();
            O_0003 o_0003 = o_0013.f4246O_0009;
            socketChannelOpen.socket().setTcpNoDelay(true);
            boolean z = o_0014.f4227O_0005;
            O_0022 o_0022 = this.f4265O_0006;
            if (z) {
                Socket socket = socketChannelOpen.socket();
                o_0003.getClass();
                socket.connect(new InetSocketAddress(o_0003.f4214O_0001, o_0003.f4215O_0002), o_0014.f4235O_0004);
                socketChannelOpen.configureBlocking(false);
                o_0022.O_0013(socketChannelOpen, o_0013);
            } else {
                socketChannelOpen.configureBlocking(false);
                o_0003.getClass();
                socketChannelOpen.connect(new InetSocketAddress(o_0003.f4214O_0001, o_0003.f4215O_0002));
                o_0022.O_0013(socketChannelOpen, o_0013);
                O_0017 o_0017 = new O_0017(this, socketChannelOpen, o_0013);
                long j = o_0014.f4235O_0004;
                p_0102.O_0008 o_0008 = o_0014.f4236O_0011;
                o_0008.O_0006(o_0017, j - o_0008.f2065O_0002);
                this.f4266O_0005.put(socketChannelOpen, o_0017);
            }
        } catch (IOException e) {
            if (socketChannelOpen != null) {
                socketChannelOpen.close();
            }
            o_0013.O_0002(e);
        } catch (UnresolvedAddressException e2) {
            if (socketChannelOpen != null) {
                socketChannelOpen.close();
            }
            o_0013.O_0002(e2);
        }
    }
}
