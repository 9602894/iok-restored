package org.eclipse.jetty.client;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0017 extends p_0102.O_0009 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final SocketChannel f4257O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0013 f4258O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0021 f4259O_0008;

    public O_0017(O_0021 o_0021, SocketChannel socketChannel, O_0013 o_0013) {
        this.f4259O_0008 = o_0021;
        this.f4257O_0005 = socketChannel;
        this.f4258O_0009 = o_0013;
    }

    @Override // p_0102.O_0009
    public final void O_0002() {
        SocketChannel socketChannel = this.f4257O_0005;
        if (socketChannel.isConnectionPending()) {
            ((p_0034.O_0005) O_0021.f4263O_0009).O_0006("Channel {} timed out while connecting, closing it", socketChannel);
            try {
                socketChannel.close();
            } catch (IOException e) {
                ((p_0034.O_0005) O_0021.f4263O_0009).O_0014(e);
            }
            this.f4259O_0008.f4266O_0005.remove(socketChannel);
            this.f4258O_0009.O_0002(new SocketTimeoutException());
        }
    }
}
