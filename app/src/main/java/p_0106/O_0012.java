package p_0106;

import p_0024.O_0016;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.net.ssl.SSLEngine;
import org.eclipse.jetty.client.O_0022;
import org.eclipse.jetty.client.O_0018;
import org.eclipse.jetty.client.O_0021;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0102.O_0008 f1793O_0001;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile Selector f1795O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile Thread f1796O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f1797O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public long f1798O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f1799O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f1800O_0010;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final /* synthetic */ O_0014 f1803O_0014;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ConcurrentLinkedQueue f1794O_0002 = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final ConcurrentHashMap f1802O_0012 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public volatile long f1801O_0007 = System.currentTimeMillis();

    public O_0012(O_0014 o_0014, int i) {
        this.f1803O_0014 = o_0014;
        p_0102.O_0008 o_0008 = new p_0102.O_0008();
        o_0008.f2066O_0003 = System.currentTimeMillis();
        p_0102.O_0009 o_0009 = new p_0102.O_0009();
        o_0008.f2067O_0006 = o_0009;
        o_0008.f2064O_0001 = this;
        o_0009.f2061O_0003 = o_0008;
        this.f1793O_0001 = o_0008;
        o_0008.f2065O_0002 = 0L;
        try { this.f1795O_0003 = Selector.open(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f1798O_0009 = System.currentTimeMillis() + ((long) O_0014.f1805O_0009);
    }

    public final void O_0001(Object obj) {
        this.f1794O_0002.add(obj);
    }

    public final O_0009 O_0002(SocketChannel socketChannel, SelectionKey selectionKey) {
        p_0024.O_0005 o_0005;
        SSLEngine sSLEngineCreateSSLEngine;
        O_0022 o_0022 = (O_0022) this.f1803O_0014;
        p_0102.O_0009 o_0009 = (p_0102.O_0009) o_0022.f4260O_0012.f4266O_0005.remove(socketChannel);
        if (o_0009 != null) {
            o_0009.O_0001();
        }
        p_0034.O_0006 o_0006 = O_0021.f4263O_0009;
        if (((p_0034.O_0005) o_0006).O_0004()) {
            ((p_0034.O_0005) o_0006).O_0006("Channels with connection pending: {}", Integer.valueOf(o_0022.f4260O_0012.f4266O_0005.size()));
        }
        org.eclipse.jetty.client.O_0013 o_0013 = (org.eclipse.jetty.client.O_0013) selectionKey.attachment();
        O_0009 o_00092;
        try {
            o_00092 = new O_0009(socketChannel, this, selectionKey, (int) o_0022.f4260O_0012.f4264O_0003.f4233O_0014);
        } catch (java.net.SocketException e) {
            throw new RuntimeException(e);
        }
        if (o_0013.f4247O_0008) {
            ((p_0034.O_0005) o_0006).O_0006("secure to {}, proxied={}", socketChannel, Boolean.FALSE);
            p_0139.O_0001 o_0001 = o_0013.f4248O_0010;
            synchronized (o_0022) {
                try {
                    if (socketChannel != null) {
                        sSLEngineCreateSSLEngine = o_0001.f2036O_0014 ? o_0001.f2037O_0013.createSSLEngine(socketChannel.socket().getInetAddress().getHostAddress(), socketChannel.socket().getPort()) : o_0001.f2037O_0013.createSSLEngine();
                        sSLEngineCreateSSLEngine.setEnabledCipherSuites(o_0001.O_0013(sSLEngineCreateSSLEngine.getEnabledCipherSuites(), sSLEngineCreateSSLEngine.getSupportedCipherSuites()));
                        sSLEngineCreateSSLEngine.setEnabledProtocols(o_0001.O_0004(sSLEngineCreateSSLEngine.getEnabledProtocols(), sSLEngineCreateSSLEngine.getSupportedProtocols()));
                    } else {
                        sSLEngineCreateSSLEngine = o_0001.f2037O_0013.createSSLEngine();
                        sSLEngineCreateSSLEngine.setEnabledCipherSuites(o_0001.O_0013(sSLEngineCreateSSLEngine.getEnabledCipherSuites(), sSLEngineCreateSSLEngine.getSupportedCipherSuites()));
                        sSLEngineCreateSSLEngine.setEnabledProtocols(o_0001.O_0004(sSLEngineCreateSSLEngine.getEnabledProtocols(), sSLEngineCreateSSLEngine.getSupportedProtocols()));
                    }
                    sSLEngineCreateSSLEngine.setUseClientMode(true);
                    sSLEngineCreateSSLEngine.beginHandshake();
                } catch (Throwable th) {
                    try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
            O_0018 o_0018 = new O_0018();
            o_0018.f4262O_0002 = sSLEngineCreateSSLEngine;
            o_0018.f4261O_0001 = o_00092;
            o_0005 = o_0018;
        } else {
            o_0005 = o_00092;
        }
        O_0014 o_0014 = this.f1803O_0014;
        selectionKey.attachment();
        O_0022 o_00222 = (O_0022) o_0014;
        o_00222.getClass();
        org.eclipse.jetty.http.O_0006 o_00062 = o_00222.f4260O_0012.f4264O_0003.f4239O_0017;
        org.eclipse.jetty.client.O_0006 o_00063 = new org.eclipse.jetty.client.O_0006(o_00062.f4297O_0012, o_00062.f4298O_0014, o_0005);
        o_0005.O_0021(o_00063);
        o_00063.f4206O_0006 = o_0013;
        if (o_0013.f4247O_0008) {
            O_0018 o_00182 = (O_0018) o_0005;
            org.eclipse.jetty.client.O_0006 o_00064 = (org.eclipse.jetty.client.O_0006) o_00182.f4261O_0001.O_0015();
            O_0015 o_0015 = new O_0015(o_00182.f4262O_0002, o_00182.f4261O_0001);
            o_00182.f4261O_0001.O_0021(o_0015);
            O_0011 o_0011 = o_0015.f1825O_0010;
            o_00182.f4261O_0001 = o_0011;
            o_0011.getClass();
            o_0011.f1818O_0001.f1824O_0008 = o_00064;
            ((p_0034.O_0005) O_0021.f4263O_0009).O_0006("upgrade {} to {} for {}", o_00182, o_0015, o_00064);
        }
        o_0013.O_0003(o_00063);
        ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("created {}", o_00092);
        this.f1803O_0014.getClass();
        this.f1802O_0012.put(o_00092, this);
        return o_00092;
    }

    public final void O_0003() {
        SocketChannel socketChannel;
        Object objPoll;
        SocketChannel socketChannel2;
        try {
            try {
                this.f1796O_0006 = Thread.currentThread();
                Selector selector = this.f1795O_0003;
                if (selector == null) {
                    this.f1796O_0006 = null;
                    return;
                }
                int size = this.f1794O_0002.size();
                while (true) {
                    int i = size - 1;
                    if (size <= 0 || (objPoll = this.f1794O_0002.poll()) == null) {
                        break;
                    }
                    try {
                        try {
                            if (objPoll instanceof O_0016) {
                                O_0009 o_0009 = (O_0009) objPoll;
                                socketChannel2 = o_0009.f1757O_0001;
                                try {
                                    o_0009.O_0020();
                                } catch (Throwable th) {
                                    
                                    if (this.f1803O_0014.isRunning()) {
                                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0016(th);
                                    } else {
                                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0005(th);
                                    }
                                    if (socketChannel2 != null) {
                                        try {
                                            socketChannel2.close();
                                        } catch (IOException e) {
                                            ((p_0034.O_0005) O_0014.f1804O_0005).O_0005(e);
                                        }
                                    }
                                }
                            } else if (objPoll instanceof O_0010) {
                                O_0010 o_0010 = (O_0010) objPoll;
                                SelectableChannel selectableChannel = o_0010.f1790O_0001;
                                Object obj = o_0010.f1791O_0002;
                                if ((selectableChannel instanceof SocketChannel) && ((SocketChannel) selectableChannel).isConnected()) {
                                    SelectionKey selectionKeyRegister = selectableChannel.register(selector, 1, obj);
                                    O_0009 o_0009O_0002 = O_0002((SocketChannel) selectableChannel, selectionKeyRegister);
                                    selectionKeyRegister.attach(o_0009O_0002);
                                    o_0009O_0002.O_0031();
                                } else if (selectableChannel.isOpen()) {
                                    selectableChannel.register(selector, 8, obj);
                                }
                            } else if (objPoll instanceof SocketChannel) {
                                SocketChannel socketChannel3 = (SocketChannel) objPoll;
                                SelectionKey selectionKeyRegister2 = socketChannel3.register(selector, 1, null);
                                O_0009 o_0009O_00022 = O_0002(socketChannel3, selectionKeyRegister2);
                                selectionKeyRegister2.attach(o_0009O_00022);
                                o_0009O_00022.O_0031();
                            } else if (objPoll instanceof O_0007) {
                                ((Runnable) objPoll).run();
                            } else {
                                if (!(objPoll instanceof Runnable)) {
                                    throw new IllegalArgumentException(objPoll.toString());
                                }
                                this.f1803O_0014.dispatch((Runnable) objPoll);
                            }
                        } catch (Throwable th2) {
                            socketChannel2 = null;
                        }
                    } catch (CancelledKeyException e2) {
                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e2);
                    }
                    size = i;
                }
                int iSelectNow = selector.selectNow();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (iSelectNow == 0 && selector.selectedKeys().isEmpty()) {
                    if (this.f1799O_0008) {
                        try {
                            Thread.sleep(O_0014.f1807O_0010);
                        } catch (InterruptedException e3) {
                            ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e3);
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    this.f1793O_0001.f2066O_0003 = jCurrentTimeMillis;
                    long jO_0003 = this.f1793O_0001.O_0003();
                    long j = this.f1794O_0002.size() == 0 ? O_0014.f1808O_0007 : 0L;
                    if (j <= 0 || jO_0003 < 0 || j <= jO_0003) {
                        jO_0003 = j;
                    }
                    if (jO_0003 > 0) {
                        selector.select(jO_0003);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        this.f1793O_0001.f2066O_0003 = jCurrentTimeMillis2;
                        if (O_0014.f1805O_0009 > 0 && jCurrentTimeMillis2 - jCurrentTimeMillis <= 1) {
                            int i2 = this.f1797O_0005 + 1;
                            this.f1797O_0005 = i2;
                            if (i2 > O_0014.f1806O_0008) {
                                this.f1799O_0008 = true;
                                if (!this.f1800O_0010) {
                                    this.f1800O_0010 = true;
                                    ((p_0034.O_0005) O_0014.f1804O_0005).O_0015("Selector {} is too busy, pausing!", this);
                                }
                            }
                        }
                    }
                }
                if (this.f1795O_0003 != null && selector.isOpen()) {
                    for (SelectionKey selectionKey : selector.selectedKeys()) {
                        try {
                            try {
                                if (selectionKey.isValid()) {
                                    Object objAttachment = selectionKey.attachment();
                                    if (objAttachment instanceof O_0009) {
                                        if (selectionKey.isReadable() || selectionKey.isWritable()) {
                                            ((O_0009) objAttachment).O_0031();
                                        }
                                    } else if (selectionKey.isConnectable()) {
                                        socketChannel = (SocketChannel) selectionKey.channel();
                                        try {
                                            try {
                                                if (socketChannel.finishConnect()) {
                                                    try {
                                                        selectionKey.interestOps(1);
                                                        O_0009 o_0009O_00023 = O_0002(socketChannel, selectionKey);
                                                        selectionKey.attach(o_0009O_00023);
                                                        o_0009O_00023.O_0031();
                                                    } catch (Exception e4) {
                                                        
                                                        if (this.f1803O_0014.isRunning()) {
                                                            ((p_0034.O_0005) O_0014.f1804O_0005).O_0016(e4);
                                                        } else {
                                                            ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e4);
                                                        }
                                                        if (socketChannel != null) {
                                                            try {
                                                                socketChannel.close();
                                                            } catch (IOException e5) {
                                                                ((p_0034.O_0005) O_0014.f1804O_0005).O_0005(e5);
                                                            }
                                                        }
                                                        if (selectionKey != null && !(selectionKey.channel() instanceof ServerSocketChannel) && selectionKey.isValid()) {
                                                            selectionKey.cancel();
                                                        }
                                                    }
                                                } else {
                                                    selectionKey.cancel();
                                                    socketChannel.close();
                                                }
                                            } catch (Throwable th3) {
                                                selectionKey.cancel();
                                                socketChannel.close();
                                                throw th3;
                                            }
                                        } catch (Exception e6) {
                                            this.f1803O_0014.O_0014(socketChannel, e6, objAttachment);
                                            selectionKey.cancel();
                                        }
                                    } else {
                                        O_0009 o_0009O_00024 = O_0002((SocketChannel) selectionKey.channel(), selectionKey);
                                        selectionKey.attach(o_0009O_00024);
                                        if (selectionKey.isReadable()) {
                                            o_0009O_00024.O_0031();
                                        }
                                    }
                                } else {
                                    selectionKey.cancel();
                                    O_0009 o_00092 = (O_0009) selectionKey.attachment();
                                    if (o_00092 != null) {
                                        o_00092.O_0020();
                                    }
                                }
                            } catch (CancelledKeyException e7) {
                                ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e7);
                            }
                        } catch (Exception e8) {
                            socketChannel = null;
                        }
                    }
                    selector.selectedKeys().clear();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    this.f1793O_0001.f2066O_0003 = jCurrentTimeMillis3;
                    Object objO_0002 = this.f1793O_0001.O_0002();
                    while (objO_0002 != null) {
                        if (objO_0002 instanceof Runnable) {
                            this.f1803O_0014.dispatch((Runnable) objO_0002);
                        }
                        objO_0002 = this.f1793O_0001.O_0002();
                    }
                    if (jCurrentTimeMillis3 - this.f1801O_0007 > O_0014.f1808O_0007) {
                        this.f1801O_0007 = jCurrentTimeMillis3;
                        this.f1803O_0014.getClass();
                        this.f1803O_0014.dispatch(new p_0060.O_0009(this, jCurrentTimeMillis3, 2));
                    }
                    int i3 = O_0014.f1805O_0009;
                    if (i3 > 0 && jCurrentTimeMillis3 > this.f1798O_0009) {
                        this.f1797O_0005 = 0;
                        this.f1799O_0008 = false;
                        this.f1798O_0009 = jCurrentTimeMillis3 + ((long) i3);
                    }
                    this.f1796O_0006 = null;
                    return;
                }
                this.f1796O_0006 = null;
            } catch (CancelledKeyException e9) {
                ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e9);
            } catch (ClosedSelectorException e10) {
                if (this.f1803O_0014.isRunning()) {
                    ((p_0034.O_0005) O_0014.f1804O_0005).O_0016(e10);
                } else {
                    ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e10);
                }
            }
        } catch (Throwable th4) {
            this.f1796O_0006 = null;
            try { throw th4; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final void O_0006() {
        try {
            synchronized (this) {
                try {
                    Selector selector = this.f1795O_0003;
                    if (selector == null) {
                        return;
                    }
                    Selector selectorOpen = Selector.open();
                    for (SelectionKey selectionKey : selector.keys()) {
                        if (selectionKey.isValid() && selectionKey.interestOps() != 0) {
                            SelectableChannel selectableChannelChannel = selectionKey.channel();
                            Object objAttachment = selectionKey.attachment();
                            if (objAttachment == null) {
                                O_0001(selectableChannelChannel);
                            } else if (objAttachment instanceof O_0016) {
                                O_0001(objAttachment);
                            } else {
                                O_0001(new O_0010(selectableChannelChannel, objAttachment));
                            }
                        }
                    }
                    this.f1795O_0003.close();
                    this.f1795O_0003 = selectorOpen;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("recreating selector", e);
        }
    }

    public final void O_0005() {
        try {
            Selector selector = this.f1795O_0003;
            if (selector != null) {
                selector.wakeup();
            }
        } catch (Exception unused) {
            O_0001(new O_0007(this));
            O_0006();
        }
    }

    public final String toString() {
        Selector selector = this.f1795O_0003;
        String string = super.toString();
        int size = -1;
        Integer numValueOf = Integer.valueOf((selector == null || !selector.isOpen()) ? -1 : selector.keys().size());
        if (selector != null && selector.isOpen()) {
            size = selector.selectedKeys().size();
        }
        return String.format("%s keys=%d selected=%d", string, numValueOf, Integer.valueOf(size));
    }
}
