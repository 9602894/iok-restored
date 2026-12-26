package org.fourthline.cling.transport.impl;

import p_0065.O_0009;
import p_0104.O_0001;
import p_0104.O_0002;
import p_0104.O_0003;
import p_0024.O_0016;
import p_0087.O_0007;
import p_0087.O_0017;
import p_0087.O_0022;
import p_0034.O_0005;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.servlet.O_0008;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.StreamServer;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncServletStreamServerImpl implements StreamServer<AsyncServletStreamServerConfigurationImpl> {
    private static final Logger log = Logger.getLogger(StreamServer.class.getName());
    protected final AsyncServletStreamServerConfigurationImpl configuration;
    protected String hostAddress;
    protected int localPort;
    private int mCounter = 0;

    public class AsyncServletConnection implements Connection {
        protected O_0002 request;

        public AsyncServletConnection(O_0002 o_0002) {
            this.request = o_0002;
        }

        @Override // org.fourthline.cling.model.message.Connection
        public InetAddress getLocalAddress() {
            try {
                O_0016 o_0016 = ((O_0017) getRequest()).f1915O_0007;
                return InetAddress.getByName(o_0016 == null ? null : o_0016.O_0009());
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.fourthline.cling.model.message.Connection
        public InetAddress getRemoteAddress() {
            try {
                O_0017 o_0017 = (O_0017) getRequest();
                o_0017.getClass();
                O_0016 o_0016 = o_0017.f1915O_0007;
                return InetAddress.getByName(o_0016 == null ? null : o_0016.O_0017());
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            }
        }

        public O_0002 getRequest() {
            return this.request;
        }

        @Override // org.fourthline.cling.model.message.Connection
        public boolean isOpen() {
            return AsyncServletStreamServerImpl.this.isConnectionOpen(getRequest());
        }
    }

    public AsyncServletStreamServerImpl(AsyncServletStreamServerConfigurationImpl asyncServletStreamServerConfigurationImpl) {
        this.configuration = asyncServletStreamServerConfigurationImpl;
    }

    public static /* synthetic */ int access$008(AsyncServletStreamServerImpl asyncServletStreamServerImpl) {
        int i = asyncServletStreamServerImpl.mCounter;
        asyncServletStreamServerImpl.mCounter = i + 1;
        return i;
    }

    public O_0009 createServlet(final Router router) {
        return new O_0001() { // from class: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl.1
            @Override // p_0104.O_0001
            public void service(O_0002 o_0002, O_0003 o_0003) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final int iAccess$008 = AsyncServletStreamServerImpl.access$008(AsyncServletStreamServerImpl.this);
                if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                    AsyncServletStreamServerImpl.log.fine(String.format("HttpServlet.service(): id: %3d, request URI: %s", Integer.valueOf(iAccess$008), ((O_0017) o_0002).O_0008()));
                }
                O_0017 o_0017 = (O_0017) o_0002;
                if (!o_0017.f1908O_0002) {
                    throw new IllegalStateException("!asyncSupported");
                }
                O_0007 o_0007 = o_0017.f1907O_0001;
                o_0007.getClass();
                p_0087.O_0009 o_0009 = o_0007.f1893O_0001;
                O_0017 o_00172 = o_0009.f1873O_0012;
                O_0008 o_0008 = o_00172.f1911O_0005;
                O_0022 o_0022 = o_0009.f1877O_0011;
                synchronized (o_0007) {
                    try {
                        int i = o_0007.f1896O_0006;
                        if (i != 1 && i != 6) {
                            throw new IllegalStateException(o_0007.O_0007());
                        }
                        o_0007.f1898O_0009 = false;
                        o_0007.f1899O_0008 = false;
                        p_0087.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0007.f1901O_0007;
                        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && o_00172 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f1670O_0001 && o_0022 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f1671O_0002 && o_0008 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f1889O_0003) {
                            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getClass();
                        } else {
                            o_0007.f1901O_0007 = new p_0087.O_0008(o_0007, o_0008, o_00172, o_0022);
                        }
                        o_0007.f1896O_0006 = 2;
                        ArrayList arrayList = o_0007.f1894O_0002;
                        o_0007.f1894O_0002 = o_0007.f1895O_0003;
                        o_0007.f1895O_0003 = arrayList;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ArrayList arrayList2 = o_0007.f1894O_0002;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            ((p_0065.O_0003) it.next()).onStartAsync(o_0007.f1901O_0007);
                        } catch (Exception e) {
                            ((O_0005) O_0007.f1892O_0014).O_0016(e);
                        }
                    }
                }
                O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0017.f1907O_0001;
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.O_0016(AsyncServletStreamServerImpl.this.getConfiguration().getAsyncTimeoutSeconds() * 1000);
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.O_0001(new p_0065.O_0003() { // from class: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl.1.1
                    @Override // p_0065.O_0003
                    public void onComplete(p_0065.O_0002 o_00022) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onComplete(): id: %3d, duration: %,4d, response: %s", Integer.valueOf(iAccess$008), Long.valueOf(jCurrentTimeMillis2), o_00022.f1671O_0002));
                        }
                    }

                    @Override // p_0065.O_0003
                    public void onError(p_0065.O_0002 o_00022) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onError(): id: %3d, duration: %,4d, response: %s", Integer.valueOf(iAccess$008), Long.valueOf(jCurrentTimeMillis2), o_00022.f1671O_0002));
                        }
                    }

                    @Override // p_0065.O_0003
                    public void onStartAsync(p_0065.O_0002 o_00022) {
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onStartAsync(): id: %3d, request: %s", Integer.valueOf(iAccess$008), o_00022.f1670O_0001));
                        }
                    }

                    @Override // p_0065.O_0003
                    public void onTimeout(p_0065.O_0002 o_00022) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onTimeout(): id: %3d, duration: %,4d, request: %s", Integer.valueOf(iAccess$008), Long.valueOf(jCurrentTimeMillis2), o_00022.f1670O_0001));
                        }
                    }
                });
                router.received(new AsyncServletUpnpStream(router.getProtocolFactory(), o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1, o_0002) { // from class: org.fourthline.cling.transport.impl.AsyncServletStreamServerImpl.1.2
                    @Override // org.fourthline.cling.transport.impl.AsyncServletUpnpStream
                    public Connection createConnection() {
                        return AsyncServletStreamServerImpl.this.new AsyncServletConnection(getRequest());
                    }
                });
            }
        };
    }

    @Override // org.fourthline.cling.transport.spi.StreamServer
    public synchronized int getPort() {
        return this.localPort;
    }

    @Override // org.fourthline.cling.transport.spi.StreamServer
    public synchronized void init(InetAddress inetAddress, Router router) {
        try {
            try {
                Logger logger = log;
                Level level = Level.FINE;
                if (logger.isLoggable(level)) {
                    logger.fine("Setting executor service on servlet container adapter");
                }
                getConfiguration().getServletContainerAdapter().setExecutorService(router.getConfiguration().getStreamServerExecutorService());
                if (logger.isLoggable(level)) {
                    logger.fine("Adding connector: " + inetAddress + ":" + getConfiguration().getListenPort());
                }
                this.hostAddress = inetAddress.getHostAddress();
                this.localPort = getConfiguration().getServletContainerAdapter().addConnector(this.hostAddress, getConfiguration().getListenPort());
                getConfiguration().getServletContainerAdapter().registerServlet(router.getConfiguration().getNamespace().getBasePath().getPath(), createServlet(router));
            } catch (Exception e) {
                throw new InitializationException("Could not initialize " + getClass().getSimpleName() + ": " + e.toString(), e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean isConnectionOpen(O_0002 o_0002) {
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        getConfiguration().getServletContainerAdapter().startIfNotRunning();
    }

    @Override // org.fourthline.cling.transport.spi.StreamServer
    public synchronized void stop() {
        getConfiguration().getServletContainerAdapter().removeConnector(this.hostAddress, this.localPort);
    }

    @Override // org.fourthline.cling.transport.spi.StreamServer
    public AsyncServletStreamServerConfigurationImpl getConfiguration() {
        return this.configuration;
    }
}
