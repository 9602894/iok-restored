package fi.iki.elonen;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public IOException f3991O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3992O_0002 = false;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ p_0042.O_0005 f3993O_0003;

    public O_0013(p_0042.O_0005 o_0005) {
        this.f3993O_0003 = o_0005;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3993O_0003.f3999O_0002.bind(new InetSocketAddress(this.f3993O_0003.f3998O_0001));
            this.f3992O_0002 = true;
            do {
                try {
                    Socket socketAccept = this.f3993O_0003.f3999O_0002.accept();
                    socketAccept.setSoTimeout(5000);
                    InputStream inputStream = socketAccept.getInputStream();
                    p_0042.O_0005 o_0005 = this.f3993O_0003;
                    o_0005.f4001O_0006.O_0001(new O_0001(o_0005, inputStream, socketAccept));
                } catch (IOException e) {
                    O_0004.f3997O_0010.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
            } while (!this.f3993O_0003.f3999O_0002.isClosed());
        } catch (IOException e2) {
            this.f3991O_0001 = e2;
        }
    }
}
