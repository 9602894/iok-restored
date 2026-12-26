package org.eclipse.jetty.client;

import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 extends p_0106.O_0014 {

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final /* synthetic */ O_0021 f4260O_0012;

    public O_0022(O_0021 o_0021) {
        this.f4260O_0012 = o_0021;
        this.f1810O_0002 = 1;
        this.f1811O_0003 = 0;
        this.f1812O_0006 = true;
        p_0034.O_0006 o_0006 = O_0021.f4263O_0009;
    }

    @Override // p_0106.O_0014
    public final void O_0014(SocketChannel socketChannel, Exception exc, Object obj) {
        p_0102.O_0009 o_0009 = (p_0102.O_0009) this.f4260O_0012.f4266O_0005.remove(socketChannel);
        if (o_0009 != null) {
            o_0009.O_0001();
        }
        if (obj instanceof O_0013) {
            ((O_0013) obj).O_0002(exc);
            return;
        }
        p_0034.O_0005 o_0005 = (p_0034.O_0005) p_0106.O_0014.f1804O_0005;
        o_0005.O_0015(exc + "," + socketChannel + "," + obj, new Object[0]);
        o_0005.O_0005(exc);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // p_0106.O_0014
    public final boolean dispatch(Runnable runnable) {
        return this.f4260O_0012.f4264O_0003.f4231O_0007.dispatch(runnable);
    }
}
