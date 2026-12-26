package p_0106;

import p_0024.O_0016;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 extends p_0024.O_0006 implements O_0001 {

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public static final O_0006 f1819O_0021 = new O_0006(0);

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public static final ThreadLocal f1820O_0019 = new ThreadLocal();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0034.O_0006 f1821O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final SSLEngine f1822O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final SSLSession f1823O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0001 f1824O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final O_0011 f1825O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public int f1826O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0004 f1827O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0006 f1828O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public O_0006 f1829O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public O_0006 f1830O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final p_0024.O_0005 f1831O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final boolean f1832O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public boolean f1833O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public boolean f1834O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f1835O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public final AtomicBoolean f1836O_0018;

    public O_0015(SSLEngine sSLEngine, O_0016 o_0016) {
        super(o_0016, System.currentTimeMillis());
        this.f1821O_0006 = p_0034.O_0003.O_0001("org.eclipse.jetty.io.nio.ssl");
        this.f1832O_0015 = true;
        this.f1836O_0018 = new AtomicBoolean();
        this.f1822O_0005 = sSLEngine;
        this.f1823O_0009 = sSLEngine.getSession();
        this.f1831O_0011 = (p_0024.O_0005) o_0016;
        this.f1825O_0010 = new O_0011(this);
    }

    @Override // p_0024.O_0015
    public final p_0024.O_0015 O_0001() {
        p_0034.O_0006 o_0006 = this.f1821O_0006;
        O_0011 o_0011 = this.f1825O_0010;
        try {
            O_0005();
            boolean zO_0009 = true;
            while (zO_0009) {
                zO_0009 = this.f1822O_0005.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING ? O_0009(null, null) : false;
                O_0001 o_0001 = (O_0001) this.f1824O_0008.O_0001();
                if (o_0001 != this.f1824O_0008 && o_0001 != null) {
                    this.f1824O_0008 = o_0001;
                    zO_0009 = true;
                }
                ((p_0034.O_0005) o_0006).O_0006("{} handle {} progress={}", this.f1823O_0009, this, Boolean.valueOf(zO_0009));
            }
            return this;
        } finally {
            O_0008();
            if (!this.f1834O_0017 && o_0011.O_0012() && o_0011.isOpen()) {
                this.f1834O_0017 = true;
                try {
                    this.f1824O_0008.O_0003();
                } catch (Throwable th) {
                    p_0034.O_0005 o_0005 = (p_0034.O_0005) o_0006;
                    o_0005.O_0011("onInputShutdown failed", th);
                    try {
                        o_0011.close();
                    } catch (IOException e) {
                        o_0005.O_0014(e);
                    }
                }
            }
        }
    }

    @Override // p_0024.O_0015
    public final boolean O_0002() {
        return false;
    }

    @Override // p_0024.O_0006, p_0024.O_0015
    public final void O_0006(long j) {
        p_0034.O_0006 o_0006 = this.f1821O_0006;
        try {
            ((p_0034.O_0005) o_0006).O_0006("onIdleExpired {}ms on {}", Long.valueOf(j), this);
            boolean zO_0007 = this.f1726O_0002.O_0007();
            O_0011 o_0011 = this.f1825O_0010;
            if (zO_0007) {
                o_0011.close();
            } else {
                o_0011.O_0013();
            }
        } catch (IOException e) {
            ((p_0034.O_0005) o_0006).O_0016(e);
            super.O_0006(j);
        }
    }

    public final void O_0005() {
        synchronized (this) {
            try {
                int i = this.f1826O_0007;
                this.f1826O_0007 = i + 1;
                if (i == 0 && this.f1827O_0012 == null) {
                    ThreadLocal threadLocal = f1820O_0019;
                    O_0004 o_0004 = (O_0004) threadLocal.get();
                    this.f1827O_0012 = o_0004;
                    if (o_0004 == null) {
                        this.f1827O_0012 = new O_0004(this.f1823O_0009.getPacketBufferSize() * 2, this.f1823O_0009.getApplicationBufferSize() * 2);
                    }
                    O_0004 o_00042 = this.f1827O_0012;
                    this.f1828O_0014 = o_00042.f1815O_0001;
                    this.f1830O_0004 = o_00042.f1816O_0002;
                    this.f1829O_0013 = o_00042.f1817O_0003;
                    threadLocal.set(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean O_0009(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        int i;
        boolean z;
        int iO_0019;
        boolean z2;
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        boolean z3 = false;
        synchronized (this) {
            try {
                try {
                    O_0005();
                    if (o_0008 == null) {
                        this.f1829O_0013.O_0015();
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f1829O_0013;
                    } else {
                        if (o_0008.O_0001() < this.f1823O_0009.getApplicationBufferSize()) {
                            boolean zO_0009 = O_0009(null, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003);
                            O_0006 o_0006 = this.f1829O_0013;
                            if (o_0006 == null || !o_0006.O_0021()) {
                                O_0008();
                                return zO_0009;
                            }
                            O_0006 o_00062 = this.f1829O_0013;
                            o_00062.O_0041(((p_0024.O_0001) o_0008).O_0040(o_00062));
                            O_0008();
                            return true;
                        }
                        O_0006 o_00063 = this.f1829O_0013;
                        if (o_00063 != null && o_00063.O_0021()) {
                            O_0006 o_00064 = this.f1829O_0013;
                            o_00064.O_0041(((p_0024.O_0001) o_0008).O_0040(o_00064));
                            O_0008();
                            return true;
                        }
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0008;
                    }
                    if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 == null) {
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = f1819O_0021;
                    }
                    p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                    boolean z4 = true;
                    boolean z5 = false;
                    while (z4) {
                        try {
                            if (this.f1828O_0014.O_0016() > 0) {
                                int iO_0002 = this.f1726O_0002.O_0002(this.f1828O_0014);
                                i = iO_0002;
                                z = iO_0002 > 0;
                            } else {
                                z = false;
                                i = 0;
                            }
                            try {
                                try {
                                    if (this.f1830O_0004.O_0021()) {
                                        iO_0019 = this.f1726O_0002.O_0019(this.f1830O_0004);
                                        if (iO_0019 > 0) {
                                            z = true;
                                        }
                                    } else {
                                        iO_0019 = 0;
                                    }
                                    try {
                                        ((p_0034.O_0005) this.f1821O_0006).O_0006("{} {} {} filled={}/{} flushed={}/{}", this.f1823O_0009, this, this.f1822O_0005.getHandshakeStatus(), Integer.valueOf(i), Integer.valueOf(this.f1828O_0014.O_0020()), Integer.valueOf(iO_0019), Integer.valueOf(this.f1830O_0004.O_0020()));
                                        int i2 = O_0013.f1813O_0001[this.f1822O_0005.getHandshakeStatus().ordinal()];
                                        if (i2 == 1) {
                                            throw new IllegalStateException();
                                        }
                                        if (i2 != 2) {
                                            if (i2 == 3) {
                                                while (true) {
                                                    Runnable delegatedTask = this.f1822O_0005.getDelegatedTask();
                                                    if (delegatedTask == null) {
                                                        break;
                                                    }
                                                    delegatedTask.run();
                                                    z = true;
                                                }
                                            } else if (i2 != 4) {
                                                if (i2 == 5) {
                                                    if (this.f1833O_0016 && !this.f1832O_0015) {
                                                        this.f1726O_0002.close();
                                                    } else if (!this.f1828O_0014.O_0021() && i == -1) {
                                                        this.f1726O_0002.O_0003();
                                                    } else if (O_0010(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002)) {
                                                    }
                                                }
                                            } else if (this.f1833O_0016 && !this.f1832O_0015) {
                                                this.f1726O_0002.close();
                                            } else if (O_0007(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004)) {
                                            }
                                        } else {
                                            if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0016() > 0 && this.f1828O_0014.O_0021() && O_0010(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002)) {
                                                z = true;
                                            }
                                            p_0024.O_0001 o_0001 = (p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004;
                                            z2 = (o_0001.O_0021() && this.f1830O_0004.O_0016() > 0 && O_0007(o_0001)) ? true : z;
                                        }
                                        if (this.f1726O_0002.isOpen() && this.f1726O_0002.O_0012() && !this.f1828O_0014.O_0021()) {
                                            try {
                                                this.f1822O_0005.closeInbound();
                                            } catch (SSLException e) {
                                                ((p_0034.O_0005) this.f1821O_0006).O_0005(e);
                                            }
                                        }
                                        if (this.f1726O_0002.isOpen() && this.f1822O_0005.isOutboundDone() && !this.f1830O_0004.O_0021()) {
                                            this.f1726O_0002.O_0013();
                                        }
                                        z5 |= z2;
                                        z4 = z2;
                                    } catch (Throwable th) {
                                        th = th;
                                        z3 = z5;
                                        O_0008();
                                        if (z3) {
                                            this.f1836O_0018.set(true);
                                        }
                                        throw th;
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    this.f1726O_0002.close();
                                    throw e;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ((p_0034.O_0005) this.f1821O_0006).O_0006("{} {} {} filled={}/{} flushed={}/{}", this.f1823O_0009, this, this.f1822O_0005.getHandshakeStatus(), Integer.valueOf(i), Integer.valueOf(this.f1828O_0014.O_0020()), 0, Integer.valueOf(this.f1830O_0004.O_0020()));
                                throw th;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            i = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            i = 0;
                            ((p_0034.O_0005) this.f1821O_0006).O_0006("{} {} {} filled={}/{} flushed={}/{}", this.f1823O_0009, this, this.f1822O_0005.getHandshakeStatus(), Integer.valueOf(i), Integer.valueOf(this.f1828O_0014.O_0020()), 0, Integer.valueOf(this.f1830O_0004.O_0020()));
                            throw th;
                        }
                    }
                    O_0006 o_00065 = this.f1829O_0013;
                    if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == o_00065 && o_00065.O_0021()) {
                        this.f1824O_0008.getClass();
                        this.f1831O_0011.O_0014();
                    }
                    O_0008();
                    if (z5) {
                        this.f1836O_0018.set(true);
                    }
                    return z5;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void O_0008() {
        synchronized (this) {
            try {
                int i = this.f1826O_0007 - 1;
                this.f1826O_0007 = i;
                if (i == 0 && this.f1827O_0012 != null && this.f1828O_0014.O_0020() == 0 && this.f1830O_0004.O_0020() == 0 && this.f1829O_0013.O_0020() == 0) {
                    this.f1828O_0014 = null;
                    this.f1830O_0004 = null;
                    this.f1829O_0013 = null;
                    f1820O_0019.set(this.f1827O_0012);
                    this.f1827O_0012 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean O_0010(p_0024.O_0008 o_0008) {
        SSLEngineResult sSLEngineResultUnwrap;
        int iPosition;
        int iPosition2;
        p_0024.O_0001 o_0001;
        boolean z = true;
        synchronized (this) {
            try {
                if (!this.f1828O_0014.O_0021()) {
                    return false;
                }
                ByteBuffer byteBufferO_0004 = o_0008.buffer() instanceof O_0005 ? ((O_0005) o_0008.buffer()).O_0004() : ByteBuffer.wrap(o_0008.O_0010());
                synchronized (byteBufferO_0004) {
                    ByteBuffer byteBuffer = this.f1828O_0014.f1770O_0011;
                    synchronized (byteBuffer) {
                        try {
                            try {
                                try {
                                    byteBufferO_0004.position(((p_0024.O_0001) o_0008).f1711O_0006);
                                    byteBufferO_0004.limit(o_0008.O_0001());
                                    int iPosition3 = byteBufferO_0004.position();
                                    byteBuffer.position(this.f1828O_0014.f1710O_0003);
                                    byteBuffer.limit(this.f1828O_0014.f1711O_0006);
                                    int iPosition4 = byteBuffer.position();
                                    sSLEngineResultUnwrap = this.f1822O_0005.unwrap(byteBuffer, byteBufferO_0004);
                                    if (((p_0034.O_0005) this.f1821O_0006).O_0004()) {
                                        ((p_0034.O_0005) this.f1821O_0006).O_0006("{} unwrap {} {} consumed={} produced={}", this.f1823O_0009, sSLEngineResultUnwrap.getStatus(), sSLEngineResultUnwrap.getHandshakeStatus(), Integer.valueOf(sSLEngineResultUnwrap.bytesConsumed()), Integer.valueOf(sSLEngineResultUnwrap.bytesProduced()));
                                    }
                                    iPosition = byteBuffer.position() - iPosition4;
                                    this.f1828O_0014.O_0041(iPosition);
                                    this.f1828O_0014.O_0015();
                                    iPosition2 = byteBufferO_0004.position() - iPosition3;
                                    o_0001 = (p_0024.O_0001) o_0008;
                                    o_0001.O_0038(((p_0024.O_0001) o_0008).f1711O_0006 + iPosition2);
                                    byteBuffer.position(0);
                                    byteBuffer.limit(byteBuffer.capacity());
                                    byteBufferO_0004.position(0);
                                    byteBufferO_0004.limit(byteBufferO_0004.capacity());
                                } catch (SSLException e) {
                                    ((p_0034.O_0005) this.f1821O_0006).O_0003(String.valueOf(this.f1726O_0002), e);
                                    this.f1726O_0002.close();
                                    throw e;
                                } catch (Exception e2) {
                                    throw new IOException(e2);
                                }
                            } catch (IOException e3) {
                                throw e3;
                            }
                        } catch (Throwable th) {
                            byteBuffer.position(0);
                            byteBuffer.limit(byteBuffer.capacity());
                            byteBufferO_0004.position(0);
                            byteBufferO_0004.limit(byteBufferO_0004.capacity());
                            throw th;
                        }
                    }
                }
                int i = O_0013.f1814O_0002[sSLEngineResultUnwrap.getStatus().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                ((p_0034.O_0005) this.f1821O_0006).O_0006("{} wrap default {}", this.f1823O_0009, sSLEngineResultUnwrap);
                                throw new IOException(sSLEngineResultUnwrap.toString());
                            }
                            ((p_0034.O_0005) this.f1821O_0006).O_0006("unwrap CLOSE {} {}", this, sSLEngineResultUnwrap);
                            if (sSLEngineResultUnwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                                this.f1726O_0002.close();
                            }
                        } else if (sSLEngineResultUnwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                            this.f1833O_0016 = true;
                        }
                    } else if (((p_0034.O_0005) this.f1821O_0006).O_0004()) {
                        ((p_0034.O_0005) this.f1821O_0006).O_0006("{} unwrap {} {}->{}", this.f1823O_0009, sSLEngineResultUnwrap.getStatus(), this.f1828O_0014.O_0043(), o_0001.O_0043());
                    }
                } else if (this.f1726O_0002.O_0012()) {
                    this.f1828O_0014.clear();
                }
                if (iPosition <= 0 && iPosition2 <= 0) {
                    z = false;
                }
                return z;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized boolean O_0007(p_0024.O_0008 o_0008) {
        SSLEngineResult sSLEngineResultWrap;
        int iPosition;
        int iPosition2;
        boolean z = true;
        synchronized (this) {
            try {
                ByteBuffer byteBufferO_0004 = o_0008.buffer() instanceof O_0005 ? ((O_0005) o_0008.buffer()).O_0004() : ByteBuffer.wrap(o_0008.O_0010());
                synchronized (byteBufferO_0004) {
                    this.f1830O_0004.O_0015();
                    ByteBuffer byteBuffer = this.f1830O_0004.f1770O_0011;
                    synchronized (byteBuffer) {
                        try {
                            try {
                                try {
                                    byteBufferO_0004.position(((p_0024.O_0001) o_0008).f1710O_0003);
                                    byteBufferO_0004.limit(((p_0024.O_0001) o_0008).f1711O_0006);
                                    int iPosition3 = byteBufferO_0004.position();
                                    byteBuffer.position(this.f1830O_0004.f1711O_0006);
                                    byteBuffer.limit(byteBuffer.capacity());
                                    int iPosition4 = byteBuffer.position();
                                    sSLEngineResultWrap = this.f1822O_0005.wrap(byteBufferO_0004, byteBuffer);
                                    if (((p_0034.O_0005) this.f1821O_0006).O_0004()) {
                                        ((p_0034.O_0005) this.f1821O_0006).O_0006("{} wrap {} {} consumed={} produced={}", this.f1823O_0009, sSLEngineResultWrap.getStatus(), sSLEngineResultWrap.getHandshakeStatus(), Integer.valueOf(sSLEngineResultWrap.bytesConsumed()), Integer.valueOf(sSLEngineResultWrap.bytesProduced()));
                                    }
                                    iPosition = byteBufferO_0004.position() - iPosition3;
                                    ((p_0024.O_0001) o_0008).O_0041(iPosition);
                                    iPosition2 = byteBuffer.position() - iPosition4;
                                    O_0006 o_0006 = this.f1830O_0004;
                                    o_0006.O_0038(o_0006.f1711O_0006 + iPosition2);
                                    byteBuffer.position(0);
                                    byteBuffer.limit(byteBuffer.capacity());
                                    byteBufferO_0004.position(0);
                                    byteBufferO_0004.limit(byteBufferO_0004.capacity());
                                } catch (SSLException e) {
                                    ((p_0034.O_0005) this.f1821O_0006).O_0003(String.valueOf(this.f1726O_0002), e);
                                    this.f1726O_0002.close();
                                    throw e;
                                } catch (Exception e2) {
                                    throw new IOException(e2);
                                }
                            } catch (IOException e3) {
                                throw e3;
                            }
                        } catch (Throwable th) {
                            byteBuffer.position(0);
                            byteBuffer.limit(byteBuffer.capacity());
                            byteBufferO_0004.position(0);
                            byteBufferO_0004.limit(byteBufferO_0004.capacity());
                            throw th;
                        }
                    }
                }
                int i = O_0013.f1814O_0002[sSLEngineResultWrap.getStatus().ordinal()];
                if (i == 1) {
                    throw new IllegalStateException();
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((p_0034.O_0005) this.f1821O_0006).O_0006("{} wrap default {}", this.f1823O_0009, sSLEngineResultWrap);
                            throw new IOException(sSLEngineResultWrap.toString());
                        }
                        ((p_0034.O_0005) this.f1821O_0006).O_0006("wrap CLOSE {} {}", this, sSLEngineResultWrap);
                        if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                            this.f1726O_0002.close();
                        }
                    } else if (sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                        this.f1833O_0016 = true;
                    }
                }
                if (iPosition <= 0 && iPosition2 <= 0) {
                    z = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // p_0024.O_0015
    public final void onClose() {
        O_0001 o_0001 = this.f1825O_0010.f1818O_0001.f1824O_0008;
        if (o_0001 == null || o_0001 == this) {
            return;
        }
        o_0001.onClose();
    }

    @Override // p_0024.O_0006
    public final String toString() {
        StringBuilder sbO_0025 = p_0008.O_0001.O_0025(super.toString(), " ");
        sbO_0025.append(this.f1825O_0010);
        return sbO_0025.toString();
    }

    @Override // p_0106.O_0001
    public final void O_0003() {
    }
}
