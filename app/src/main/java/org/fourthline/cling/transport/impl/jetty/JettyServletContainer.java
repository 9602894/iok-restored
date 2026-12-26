package org.fourthline.cling.transport.impl.jetty;

import p_0065.O_0009;
import p_0104.O_0002;
import p_0087.O_0001;
import p_0087.O_0013;
import p_0087.O_0017;
import p_0087.O_0021;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.servlet.O_0004;
import org.eclipse.jetty.util.O_0010;
import org.fourthline.cling.transport.spi.ServletContainerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class JettyServletContainer implements ServletContainerAdapter {
    protected O_0021 server;
    private static final Logger log = Logger.getLogger(JettyServletContainer.class.getName());
    public static final JettyServletContainer INSTANCE = new JettyServletContainer();

    private JettyServletContainer() {
        resetServer();
    }

    public static boolean isConnectionOpen(O_0002 o_0002) {
        return isConnectionOpen(o_0002, " ".getBytes());
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized int addConnector(String str, int i) {
        p_0027.O_0002 o_0002;
        o_0002 = new p_0027.O_0002();
        o_0002.f1840O_0005 = str;
        o_0002.f1841O_0009 = i;
        try { o_0002.O_0022(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        O_0021 o_0021 = this.server;
        o_0021.O_0022((O_0013[]) O_0010.addToArray(o_0021.f1943O_0010, o_0002, O_0013.class));
        if (this.server.isStarted()) {
            try {
                o_0002.start();
            } catch (Exception e) {
                log.severe("Couldn't start connector: " + o_0002 + " " + e);
                throw new RuntimeException(e);
            }
        }
        return o_0002.f1960O_0019;
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void registerServlet(String str, O_0009 o_0009) {
        try {
            if (this.server.f1979O_0005 != null) {
                return;
            }
            log.info("Registering UPnP servlet under context path: " + str);
            org.eclipse.jetty.servlet.O_0010 o_0010 = new org.eclipse.jetty.servlet.O_0010();
            if (str != null && str.length() > 0) {
                o_0010.O_0021(str);
            }
            o_0010.O_0020(new O_0004(o_0009));
            this.server.O_0015(o_0010);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void removeConnector(String str, int i) {
        Object[] objArr = this.server.f1943O_0010;
        for (Object obj : objArr) {
            if (((O_0001) obj).f1840O_0005.equals(str) && ((p_0027.O_0002) obj).f1960O_0019 == i) {
                org.eclipse.jetty.util.component.O_0001 o_0001 = (org.eclipse.jetty.util.component.O_0001) obj;
                if (o_0001.isStarted() || o_0001.isStarting()) {
                    try {
                        o_0001.stop();
                    } catch (Exception e) {
                        log.severe("Couldn't stop connector: " + obj + " " + e);
                        throw new RuntimeException(e);
                    }
                }
                O_0021 o_0021 = this.server;
                o_0021.O_0022((O_0013[]) O_0010.removeFromArray(o_0021.f1943O_0010, obj));
                if (objArr.length != 1) {
                    break;
                }
                log.info("No more connectors, stopping Jetty server");
                stopIfRunning();
                break;
            }
        }
    }

    public void resetServer() {
        O_0021 o_0021 = new O_0021();
        this.server = o_0021;
        o_0021.f1945O_0012 = 1000;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void setExecutorService(ExecutorService executorService) {
        O_0021 o_0021 = INSTANCE.server;
        if (o_0021.f1942O_0008 == null) {
            p_0102.O_0001 o_0001 = new p_0102.O_0001(executorService) { // from class: org.fourthline.cling.transport.impl.jetty.JettyServletContainer.1
                @Override // org.eclipse.jetty.util.component.O_0001
                public void doStop() {
                }
            };
            org.eclipse.jetty.util.component.O_0001 o_00012 = o_0021.f1942O_0008;
            if (o_00012 != null) {
                o_0021.O_0004(o_00012);
            }
            o_0021.f1941O_0009.O_0005(o_0021, o_0021.f1942O_0008, o_0001, "threadpool", false);
            o_0021.f1942O_0008 = o_0001;
            o_0021.O_0014(o_0001);
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void startIfNotRunning() {
        if (!this.server.isStarted() && !this.server.isStarting()) {
            log.info("Starting Jetty server... ");
            try {
                this.server.start();
            } catch (Exception e) {
                log.severe("Couldn't start Jetty server: " + e);
                throw new RuntimeException(e);
            }
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void stopIfRunning() {
        if (!this.server.isStopped() && !this.server.isStopping()) {
            log.info("Stopping Jetty server...");
            try {
                try {
                    this.server.stop();
                    resetServer();
                } catch (Exception e) {
                    log.severe("Couldn't stop Jetty server: " + e);
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                resetServer();
                throw th;
            }
        }
    }

    public static boolean isConnectionOpen(O_0002 o_0002, byte[] bArr) {
        Socket socket = (Socket) ((O_0017) o_0002).f1910O_0006.f1726O_0002.getTransport();
        Logger logger = log;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("Checking if client connection is still open: " + socket.getRemoteSocketAddress());
        }
        try {
            socket.getOutputStream().write(bArr);
            socket.getOutputStream().flush();
            return true;
        } catch (IOException unused) {
            Logger logger2 = log;
            if (!logger2.isLoggable(Level.FINE)) {
                return false;
            }
            logger2.fine("Client connection has been closed: " + socket.getRemoteSocketAddress());
            return false;
        }
    }
}
