package p_0087;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0020 extends Thread {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0025 f1947O_0001;

    public O_0020(O_0025 o_0025) {
        this.f1947O_0001 = o_0025;
        setDaemon(true);
        setName("ShutdownMonitor");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            runImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void runImpl() throws Throwable {
        Exception e;
        Socket socketAccept;
        O_0025 o_0025 = this.f1947O_0001;
        if (o_0025.f1952O_0005 == null) {
            return;
        }
        while (true) {
            ServerSocket serverSocket = o_0025.f1952O_0005;
            if (serverSocket == null) {
                return;
            }
            Socket socket = null;
            try {
                socketAccept = serverSocket.accept();
                try {
                    try {
                        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(socketAccept.getInputStream()));
                        if (o_0025.f1950O_0003.equals(lineNumberReader.readLine())) {
                            OutputStream outputStream = socketAccept.getOutputStream();
                            String line = lineNumberReader.readLine();
                            O_0025.O_0001(o_0025, "command=%s", new Object[]{line});
                            if ("stop".equals(line)) {
                                O_0025.O_0001(o_0025, "Issuing graceful shutdown..", new Object[0]);
                                p_0102.O_0006.f2057O_0003.run();
                                O_0025.O_0001(o_0025, "Informing client that we are stopped.", new Object[0]);
                                outputStream.write("Stopped\r\n".getBytes("UTF-8"));
                                outputStream.flush();
                                O_0025.O_0001(o_0025, "Shutting down monitor", new Object[0]);
                                O_0025.O_0002(o_0025, socketAccept);
                                ServerSocket serverSocket2 = o_0025.f1952O_0005;
                                if (serverSocket2 != null) {
                                    try {
                                        serverSocket2.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                o_0025.f1952O_0005 = null;
                                if (o_0025.f1951O_0006) {
                                    O_0025.O_0001(o_0025, "Killing JVM", new Object[0]);
                                    System.exit(0);
                                }
                            } else {
                                if ("status".equals(line)) {
                                    outputStream.write("OK\r\n".getBytes("UTF-8"));
                                    outputStream.flush();
                                }
                                socket = socketAccept;
                            }
                            O_0025.O_0002(o_0025, socket);
                        } else {
                            System.err.println("Ignoring command with incorrect key");
                            O_0025.O_0002(o_0025, socketAccept);
                        }
                    } catch (Throwable th) {
                        socket = socketAccept;
                        O_0025.O_0002(o_0025, socket);
                        throw th;
                    }
                } catch (Exception e2) {
                    if (o_0025.f1948O_0001) {
                        e2.printStackTrace(System.err);
                    }
                    System.err.println(e2.toString());
                }
            } catch (Exception e3) {
                socketAccept = null;
            } catch (Throwable th2) {
                
            }
        }
    }

    @Override // java.lang.Thread
    public final void start() {
        if (isAlive()) {
            System.err.printf("ShutdownMonitorThread already started", new Object[0]);
            return;
        }
        O_0025 o_0025 = this.f1947O_0001;
        try {
            if (o_0025.f1949O_0002 >= 0) {
                try {
                    ServerSocket serverSocket = new ServerSocket(o_0025.f1949O_0002, 1, InetAddress.getByName("127.0.0.1"));
                    o_0025.f1952O_0005 = serverSocket;
                    if (o_0025.f1949O_0002 == 0) {
                        int localPort = serverSocket.getLocalPort();
                        o_0025.f1949O_0002 = localPort;
                        System.out.printf("STOP.PORT=%d%n", Integer.valueOf(localPort));
                    }
                    if (o_0025.f1950O_0003 == null) {
                        String string = Long.toString((long) ((Math.random() * 9.223372036854776E18d) + ((double) hashCode()) + System.currentTimeMillis()), 36);
                        o_0025.f1950O_0003 = string;
                        System.out.printf("STOP.KEY=%s%n", string);
                    }
                    O_0025.O_0001(o_0025, "STOP.PORT=%d", new Object[]{Integer.valueOf(o_0025.f1949O_0002)});
                    O_0025.O_0001(o_0025, "STOP.KEY=%s", new Object[]{o_0025.f1950O_0003});
                    O_0025.O_0001(o_0025, "%s", new Object[]{o_0025.f1952O_0005});
                } catch (Exception e) {
                    if (o_0025.f1948O_0001) {
                        e.printStackTrace(System.err);
                    }
                    System.err.println("Error binding monitor port " + o_0025.f1949O_0002 + ": " + e.toString());
                    o_0025.f1952O_0005 = null;
                    O_0025.O_0001(o_0025, "STOP.PORT=%d", new Object[]{Integer.valueOf(o_0025.f1949O_0002)});
                    O_0025.O_0001(o_0025, "STOP.KEY=%s", new Object[]{o_0025.f1950O_0003});
                    O_0025.O_0001(o_0025, "%s", new Object[]{o_0025.f1952O_0005});
                }
            } else if (o_0025.f1948O_0001) {
                System.err.println("ShutdownMonitor not in use (port < 0): " + o_0025.f1949O_0002);
            }
            if (o_0025.f1952O_0005 == null) {
                return;
            }
            if (o_0025.f1948O_0001) {
                System.err.println("Starting ShutdownMonitorThread");
            }
            super.start();
        } catch (Throwable th) {
            O_0025.O_0001(o_0025, "STOP.PORT=%d", new Object[]{Integer.valueOf(o_0025.f1949O_0002)});
            O_0025.O_0001(o_0025, "STOP.KEY=%s", new Object[]{o_0025.f1950O_0003});
            O_0025.O_0001(o_0025, "%s", new Object[]{o_0025.f1952O_0005});
            throw th;
        }
    }
}
