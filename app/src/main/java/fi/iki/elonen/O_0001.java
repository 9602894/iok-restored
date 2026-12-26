package fi.iki.elonen;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final InputStream f3951O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Socket f3952O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ p_0042.O_0005 f3953O_0003;

    public O_0001(p_0042.O_0005 o_0005, InputStream inputStream, Socket socket) {
        this.f3953O_0003 = o_0005;
        this.f3951O_0001 = inputStream;
        this.f3952O_0002 = socket;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OutputStream outputStream;
        Throwable th;
        Exception e;
        InputStream inputStream = this.f3951O_0001;
        p_0042.O_0005 o_0005 = this.f3953O_0003;
        Socket socket = this.f3952O_0002;
        try {
            outputStream = socket.getOutputStream();
            try {
                try {
                    O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new O_0005(o_0005, new p_0007.O_0009(16), this.f3951O_0001, outputStream, socket.getInetAddress());
                    while (!socket.isClosed()) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0006();
                    }
                    O_0004.O_0006(outputStream);
                    O_0004.O_0006(inputStream);
                    O_0004.O_0006(socket);
                } catch (Throwable th2) {
                    O_0004.O_0006(outputStream);
                    O_0004.O_0006(inputStream);
                    O_0004.O_0006(socket);
                    o_0005.f4001O_0006.f3962O_0002.remove(this);
                    throw O_0001.<RuntimeException>sneakyThrow(th2);
                }
            } catch (Exception e2) {
                if ((!(e2 instanceof SocketException) || !"NanoHttpd Shutdown".equals(e2.getMessage())) && !(e2 instanceof SocketTimeoutException)) {
                    O_0004.f3997O_0010.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e2);
                }
                O_0004.O_0006(outputStream);
                O_0004.O_0006(inputStream);
                O_0004.O_0006(socket);
            }
        } catch (Exception e3) {
            outputStream = null;
            
        } catch (Throwable th3) {
            outputStream = null;
            
            O_0004.O_0006(outputStream);
            O_0004.O_0006(inputStream);
            O_0004.O_0006(socket);
            o_0005.f4001O_0006.f3962O_0002.remove(this);
            throw O_0001.<RuntimeException>sneakyThrow(th3);
        }
        o_0005.f4001O_0006.f3962O_0002.remove(this);
    }
}
