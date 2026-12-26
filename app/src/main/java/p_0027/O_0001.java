package p_0027;

import p_0024.O_0008;
import p_0024.O_0011;
import p_0024.O_0015;
import p_0024.O_0017;
import p_0087.O_0009;
import p_0087.O_0007;
import p_0087.O_0014;
import p_0034.O_0005;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends p_0066.O_0001 implements Runnable, O_0011 {

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public volatile O_0015 f1954O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final Socket f1955O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final /* synthetic */ O_0002 f1956O_0013;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0001(O_0002 o_0002, Socket socket) {
        super(socket, o_0002.f1844O_0007);
        this.f1956O_0013 = o_0002;
        this.f1954O_0012 = new O_0014(o_0002, this, o_0002.f1838O_0003);
        this.f1955O_0014 = socket;
    }

    @Override // p_0066.O_0002, p_0024.O_0016
    public final int O_0002(O_0008 o_0008) throws IOException {
        int iO_0002 = super.O_0002(o_0008);
        if (iO_0002 < 0) {
            if (!O_0012()) {
                O_0003();
            }
            if (O_0007()) {
                close();
            }
        }
        return iO_0002;
    }

    @Override // p_0066.O_0001, p_0024.O_0016
    public final void close() {
        if (this.f1954O_0012 instanceof O_0009) {
            O_0007 o_0007 = ((O_0009) this.f1954O_0012).f1873O_0012.f1907O_0001;
            synchronized (o_0007) {
                o_0007.O_0002();
            }
        }
        super.close();
    }

    /* JADX WARN: Type inference failed for: r0v73, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    /* JADX WARN: Type inference failed for: r1v51, types: [p_0102.O_0005, org.eclipse.jetty.util.component.O_0001] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                try {
                    try {
                        O_0002.O_0015(this.f1956O_0013);
                        synchronized (this.f1956O_0013.f1959O_0021) {
                            this.f1956O_0013.f1959O_0021.add(this);
                        }
                        while (this.f1956O_0013.isStarted() && isOpen()) {
                            if (this.f1954O_0012.O_0002()) {
                                O_0002 o_0002 = this.f1956O_0013;
                                var r1 = o_0002.f1839O_0006;
                                if (r1 != 0 ? r1.isLowOnThreads() : o_0002.f1838O_0003.f1942O_0008.isLowOnThreads()) {
                                    O_0001(this.f1956O_0013.f1845O_0012);
                                }
                            }
                            this.f1954O_0012 = this.f1954O_0012.O_0001();
                        }
                        O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
                        synchronized (this.f1956O_0013.f1959O_0021) {
                            this.f1956O_0013.f1959O_0021.remove(this);
                        }
                        try {
                            if (this.f1955O_0014.isClosed()) {
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int i = this.f1753O_0003;
                            this.f1955O_0014.setSoTimeout(i);
                            while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis < i) {
                            }
                            if (this.f1955O_0014.isClosed()) {
                                return;
                            }
                            this.f1955O_0014.close();
                        } catch (IOException e) {
                            e = e;
                            ((O_0005) O_0002.f1957O_0020).O_0014(e);
                        }
                    } catch (O_0017 e2) {
                        ((O_0005) O_0002.f1957O_0020).O_0003("EOF", e2);
                        try {
                            close();
                        } catch (IOException e3) {
                            ((O_0005) O_0002.f1957O_0020).O_0014(e3);
                        }
                        O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
                        synchronized (this.f1956O_0013.f1959O_0021) {
                            this.f1956O_0013.f1959O_0021.remove(this);
                            try {
                                if (this.f1955O_0014.isClosed()) {
                                    return;
                                }
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                int i2 = this.f1753O_0003;
                                this.f1955O_0014.setSoTimeout(i2);
                                while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis2 < i2) {
                                }
                                if (this.f1955O_0014.isClosed()) {
                                    return;
                                }
                                this.f1955O_0014.close();
                            } catch (IOException e4) {
                                e = e4;
                                ((O_0005) O_0002.f1957O_0020).O_0014(e);
                            }
                        }
                    } catch (org.eclipse.jetty.http.O_0005 e5) {
                        ((O_0005) O_0002.f1957O_0020).O_0003("BAD", e5);
                        try {
                            close();
                        } catch (IOException e6) {
                            ((O_0005) O_0002.f1957O_0020).O_0014(e6);
                        }
                        O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
                        synchronized (this.f1956O_0013.f1959O_0021) {
                            this.f1956O_0013.f1959O_0021.remove(this);
                            try {
                                if (this.f1955O_0014.isClosed()) {
                                    return;
                                }
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                int i3 = this.f1753O_0003;
                                this.f1955O_0014.setSoTimeout(i3);
                                while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis3 < i3) {
                                }
                                if (this.f1955O_0014.isClosed()) {
                                    return;
                                }
                                this.f1955O_0014.close();
                            } catch (IOException e7) {
                                e = e7;
                                ((O_0005) O_0002.f1957O_0020).O_0014(e);
                            }
                        }
                    }
                } catch (SocketException e8) {
                    ((O_0005) O_0002.f1957O_0020).O_0003("EOF", e8);
                    try {
                        close();
                    } catch (IOException e9) {
                        ((O_0005) O_0002.f1957O_0020).O_0014(e9);
                    }
                    O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
                    synchronized (this.f1956O_0013.f1959O_0021) {
                        this.f1956O_0013.f1959O_0021.remove(this);
                        try {
                            if (this.f1955O_0014.isClosed()) {
                                return;
                            }
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            int i4 = this.f1753O_0003;
                            this.f1955O_0014.setSoTimeout(i4);
                            while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis4 < i4) {
                            }
                            if (this.f1955O_0014.isClosed()) {
                                return;
                            }
                            this.f1955O_0014.close();
                        } catch (IOException e10) {
                            e = e10;
                            ((O_0005) O_0002.f1957O_0020).O_0014(e);
                        }
                    }
                }
            } catch (Exception e11) {
                ((O_0005) O_0002.f1957O_0020).O_0011("handle failed?", e11);
                try {
                    close();
                } catch (IOException e12) {
                    ((O_0005) O_0002.f1957O_0020).O_0014(e12);
                }
                O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
                synchronized (this.f1956O_0013.f1959O_0021) {
                    this.f1956O_0013.f1959O_0021.remove(this);
                    try {
                        if (this.f1955O_0014.isClosed()) {
                            return;
                        }
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        int i5 = this.f1753O_0003;
                        this.f1955O_0014.setSoTimeout(i5);
                        while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis5 < i5) {
                        }
                        if (this.f1955O_0014.isClosed()) {
                            return;
                        }
                        this.f1955O_0014.close();
                    } catch (IOException e13) {
                        e = e13;
                        ((O_0005) O_0002.f1957O_0020).O_0014(e);
                    }
                }
            }
        } catch (Throwable th) {
            O_0002.O_0016(this.f1956O_0013, this.f1954O_0012);
            synchronized (this.f1956O_0013.f1959O_0021) {
                this.f1956O_0013.f1959O_0021.remove(this);
                try {
                    if (!this.f1955O_0014.isClosed()) {
                        long jCurrentTimeMillis6 = System.currentTimeMillis();
                        int i6 = this.f1753O_0003;
                        this.f1955O_0014.setSoTimeout(i6);
                        while (this.f1955O_0014.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis6 < i6) {
                        }
                        if (!this.f1955O_0014.isClosed()) {
                            this.f1955O_0014.close();
                        }
                    }
                } catch (IOException e14) {
                    ((O_0005) O_0002.f1957O_0020).O_0014(e14);
                }
                throw th;
            }
        }
    }
}
