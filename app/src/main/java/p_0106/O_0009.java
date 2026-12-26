package p_0106;

import p_0024.O_0017;
import androidx.media3.exoplayer.Renderer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0002 implements p_0024.O_0005, p_0024.O_0011 {

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public static final p_0034.O_0006 f1771O_0026 = p_0034.O_0003.O_0001("org.eclipse.jetty.io.nio");

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final boolean f1772O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final O_0012 f1773O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final O_0014 f1774O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public SelectionKey f1775O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final p_0015.O_0001 f1776O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public int f1777O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public volatile O_0001 f1778O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public int f1779O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f1780O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public volatile boolean f1781O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public boolean f1782O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public boolean f1783O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public boolean f1784O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public volatile long f1785O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public volatile boolean f1786O_0031;
    public boolean O_0040;

    public O_0009(SocketChannel socketChannel, O_0012 o_0012, SelectionKey selectionKey, int i) {
        try { super(socketChannel, i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        this.f1772O_0012 = System.getProperty("os.name").toLowerCase(Locale.ENGLISH).contains("win");
        this.f1776O_0011 = new p_0015.O_0001(this, 12);
        this.f1781O_0018 = true;
        this.f1774O_0013 = o_0012.f1803O_0014;
        this.f1773O_0014 = o_0012;
        this.f1779O_0017 = 0;
        this.f1780O_0022 = false;
        this.f1784O_0020 = true;
        this.f1775O_0004 = selectionKey;
        O_0040(true);
    }

    @Override // p_0024.O_0016
    public final void O_0001(int i) {
        this.f1762O_0009 = i;
    }

    @Override // p_0024.O_0016
    public final int O_0002(p_0024.O_0008 o_0008) throws IOException {
        try {
            return O_0002Impl(o_0008);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private int O_0002Impl(p_0024.O_0008 o_0008) throws Throwable {
        int i = -1;
        if (!this.f1763O_0008) {
            p_0024.O_0008 o_0008Buffer = o_0008.buffer();
            if (!(o_0008Buffer instanceof O_0005)) {
                throw new IOException("Not Implemented");
            }
            ByteBuffer byteBufferO_0004 = ((O_0005) o_0008Buffer).O_0004();
            int i2 = 0;
            try {
                synchronized (byteBufferO_0004) {
                    try {
                        try {
                            byteBufferO_0004.position(((p_0024.O_0001) o_0008).f1711O_0006);
                            int i3 = this.f1757O_0001.read(byteBufferO_0004);
                            try {
                                ((p_0024.O_0001) o_0008).O_0038(byteBufferO_0004.position());
                                byteBufferO_0004.position(0);
                                if (i3 < 0) {
                                    try {
                                        if (this.f1757O_0001.isOpen()) {
                                            if (!O_0012()) {
                                                O_0003();
                                            }
                                            if (O_0007()) {
                                                this.f1757O_0001.close();
                                            }
                                        }
                                    } catch (IOException e) {
                                        
                                        i2 = i3;
                                        ((p_0034.O_0005) O_0002.f1756O_0007).O_0003("Exception while filling", e);
                                        try {
                                            if (this.f1757O_0001.isOpen()) {
                                                this.f1757O_0001.close();
                                            }
                                        } catch (Exception e2) {
                                            ((p_0034.O_0005) O_0002.f1756O_0007).O_0014(e2);
                                        }
                                        if (i2 > 0) {
                                            throw e;
                                        }
                                    }
                                }
                                i = i3;
                            } catch (Throwable th) {
                                i2 = i3;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            ((p_0024.O_0001) o_0008).O_0038(byteBufferO_0004.position());
                            byteBufferO_0004.position(0);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                    }
                }
            } catch (Exception e3) {
            }
        }
        if (i > 0) {
            this.f1785O_0025 = System.currentTimeMillis();
        }
        return i;
    }

    @Override // p_0024.O_0016
    public final boolean O_0006(long j) {
        p_0102.O_0008 o_0008;
        synchronized (this) {
            if (O_0012()) {
                try { throw new O_0017(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            long j2 = this.f1773O_0014.f1793O_0001.f2066O_0003;
            long j3 = j2 + j;
            boolean z = this.f1786O_0031;
            O_0040(true);
            try {
                this.f1782O_0021 = true;
                while (!O_0012() && this.f1782O_0021) {
                    try {
                        try {
                            O_0028();
                            wait(j > 0 ? j3 - j2 : Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                            o_0008 = this.f1773O_0014.f1793O_0001;
                        } catch (Throwable th) {
                            long j4 = this.f1773O_0014.f1793O_0001.f2066O_0003;
                            throw th;
                        }
                    } catch (InterruptedException e) {
                        ((p_0034.O_0005) f1771O_0026).O_0016(e);
                        o_0008 = this.f1773O_0014.f1793O_0001;
                    }
                    j2 = o_0008.f2066O_0003;
                    if (this.f1782O_0021 && j > 0 && j2 >= j3) {
                        this.f1782O_0021 = false;
                        O_0040(z);
                        return false;
                    }
                }
                this.f1782O_0021 = false;
                O_0040(z);
                return true;
            } catch (Throwable th2) {
                this.f1782O_0021 = false;
                O_0040(z);
                throw th2;
            }
        }
    }

    @Override // p_0024.O_0005
    public final void O_0010(p_0087.O_0010 o_0010) {
        this.f1773O_0014.getClass();
        o_0010.O_0001();
    }

    @Override // p_0024.O_0005
    public final void O_0014() {
        synchronized (this) {
            try {
                if (this.f1779O_0017 <= 0) {
                    if (this.f1780O_0022) {
                        this.f1779O_0017 = -1;
                    } else {
                        this.f1779O_0017 = 1;
                        if (!this.f1774O_0013.dispatch(this.f1776O_0011)) {
                            this.f1779O_0017 = -1;
                            ((p_0034.O_0005) f1771O_0026).O_0015("Dispatched Failed! " + this + " to " + this.f1774O_0013, new Object[0]);
                            O_0028();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0024.O_0005
    public final boolean O_0004() {
        return false;
    }

    @Override // p_0024.O_0016
    public final boolean O_0011(long j) {
        p_0102.O_0008 o_0008;
        synchronized (this) {
            if (O_0007()) {
                try { throw new O_0017(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            long j2 = this.f1773O_0014.f1793O_0001.f2066O_0003;
            long j3 = j2 + j;
            boolean z = this.f1786O_0031;
            O_0040(true);
            try {
                this.f1783O_0019 = true;
                while (this.f1783O_0019 && !O_0007()) {
                    try {
                        try {
                            O_0028();
                            wait(j > 0 ? j3 - j2 : Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                            o_0008 = this.f1773O_0014.f1793O_0001;
                        } catch (Throwable th) {
                            long j4 = this.f1773O_0014.f1793O_0001.f2066O_0003;
                            throw th;
                        }
                    } catch (InterruptedException e) {
                        ((p_0034.O_0005) f1771O_0026).O_0016(e);
                        o_0008 = this.f1773O_0014.f1793O_0001;
                    }
                    j2 = o_0008.f2066O_0003;
                    if (this.f1783O_0019 && j > 0 && j2 >= j3) {
                        this.f1783O_0019 = false;
                        O_0040(z);
                        return false;
                    }
                }
                this.f1783O_0019 = false;
                O_0040(z);
                return true;
            } catch (Throwable th2) {
                this.f1783O_0019 = false;
                O_0040(z);
                throw th2;
            }
        }
    }

    @Override // p_0024.O_0011
    public final p_0024.O_0015 O_0015() {
        return this.f1778O_0016;
    }

    @Override // p_0106.O_0002, p_0024.O_0016
    public final int O_0016(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        int iO_0016 = super.O_0016(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
        if (iO_0016 == 0 && ((o_0008 != null && ((p_0024.O_0001) o_0008).O_0021()) || (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0021()))) {
            synchronized (this) {
                try {
                    this.f1781O_0018 = false;
                    if (this.f1779O_0017 < 1) {
                        O_0028();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iO_0016 > 0) {
            this.f1781O_0018 = true;
            this.f1785O_0025 = System.currentTimeMillis();
        }
        return iO_0016;
    }

    @Override // p_0024.O_0005
    public final void O_0022(p_0087.O_0010 o_0010, long j) {
        O_0012 o_0012 = this.f1773O_0014;
        o_0012.getClass();
        o_0012.f1793O_0001.O_0006(o_0010, j);
    }

    @Override // p_0024.O_0005
    public final void O_0018() {
        synchronized (this) {
            try {
                int i = this.f1779O_0017;
                if (i == -1 || i == 0) {
                    O_0014();
                } else if (i == 1 || i == 2) {
                    this.f1779O_0017 = 2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p_0024.O_0011
    public final void O_0021(p_0024.O_0006 o_0006) {
        O_0001 o_0001 = this.f1778O_0016;
        this.f1778O_0016 = (O_0001) o_0006;
        if (o_0001 == null || o_0001 == this.f1778O_0016) {
            return;
        }
        this.f1774O_0013.getClass();
    }

    @Override // p_0024.O_0016
    public final int O_0019(p_0024.O_0008 o_0008) {
        try {
            return O_0019Impl(o_0008);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private int O_0019Impl(p_0024.O_0008 o_0008) throws IOException {
        int iWrite;
        p_0024.O_0008 o_0008Buffer = o_0008.buffer();
        boolean z = o_0008Buffer instanceof O_0005;
        SocketChannel socketChannel = this.f1757O_0001;
        if (z) {
            ByteBuffer byteBufferAsReadOnlyBuffer = ((O_0005) o_0008Buffer).O_0004().asReadOnlyBuffer();
            p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
            byteBufferAsReadOnlyBuffer.position(o_0001.f1710O_0003);
            byteBufferAsReadOnlyBuffer.limit(o_0001.f1711O_0006);
            iWrite = socketChannel.write(byteBufferAsReadOnlyBuffer);
            if (iWrite > 0) {
                o_0001.O_0041(iWrite);
            }
        } else {
            if (o_0008.O_0010() == null) {
                throw new IOException("Not Implemented");
            }
            p_0024.O_0001 o_00012 = (p_0024.O_0001) o_0008;
            iWrite = socketChannel.write(ByteBuffer.wrap(o_0008.O_0010(), o_00012.f1710O_0003, o_00012.O_0020()));
            if (iWrite > 0) {
                o_00012.O_0041(iWrite);
            }
        }
        if (iWrite == 0 && ((p_0024.O_0001) o_0008).O_0021()) {
            synchronized (this) {
                try {
                    this.f1781O_0018 = false;
                    if (this.f1779O_0017 < 1) {
                        O_0028();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iWrite > 0) {
            this.f1781O_0018 = true;
            this.f1785O_0025 = System.currentTimeMillis();
        }
        return iWrite;
    }

    public final void O_0020() {
        synchronized (this) {
            try {
                if (!this.f1757O_0001.isOpen()) {
                    SelectionKey selectionKey = this.f1775O_0004;
                    if (selectionKey != null && selectionKey.isValid()) {
                        this.f1775O_0004.cancel();
                    }
                    if (this.f1784O_0020) {
                        this.f1784O_0020 = false;
                        O_0012 o_0012 = this.f1773O_0014;
                        o_0012.getClass();
                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("destroyEndPoint {}", this);
                        o_0012.f1802O_0012.remove(this);
                        o_0012.f1803O_0014.getClass();
                    }
                    this.f1775O_0004 = null;
                } else if (this.f1777O_0015 > 0) {
                    SelectionKey selectionKey2 = this.f1775O_0004;
                    if (selectionKey2 != null && selectionKey2.isValid()) {
                        this.f1775O_0004.interestOps(this.f1777O_0015);
                    } else if (this.f1757O_0001.isRegistered()) {
                        O_0028();
                    } else {
                        try {
                            this.f1775O_0004 = this.f1757O_0001.register(this.f1773O_0014.f1795O_0003, this.f1777O_0015, this);
                        } catch (Exception e) {
                            ((p_0034.O_0005) f1771O_0026).O_0014(e);
                            SelectionKey selectionKey3 = this.f1775O_0004;
                            if (selectionKey3 != null && selectionKey3.isValid()) {
                                this.f1775O_0004.cancel();
                            }
                            if (this.f1784O_0020) {
                                O_0012 o_00122 = this.f1773O_0014;
                                o_00122.getClass();
                                ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("destroyEndPoint {}", this);
                                o_00122.f1802O_0012.remove(this);
                                o_00122.f1803O_0014.getClass();
                            }
                            this.f1784O_0020 = false;
                            this.f1775O_0004 = null;
                        }
                    }
                } else {
                    SelectionKey selectionKey4 = this.f1775O_0004;
                    if (selectionKey4 == null || !selectionKey4.isValid()) {
                        this.f1775O_0004 = null;
                    } else {
                        this.f1775O_0004.interestOps(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0025(long j) {
        try {
            synchronized (this) {
                this.f1780O_0022 = true;
            }
            this.f1778O_0016.O_0006(j);
            synchronized (this) {
                try {
                    this.f1780O_0022 = false;
                    if (this.f1779O_0017 == -1) {
                        O_0014();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            synchronized (this) {
                try {
                    this.f1780O_0022 = false;
                    if (this.f1779O_0017 == -1) {
                        O_0014();
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void O_0031() {
        synchronized (this) {
            try {
                SelectionKey selectionKey = this.f1775O_0004;
                if (selectionKey != null && selectionKey.isValid()) {
                    boolean z = this.f1782O_0021;
                    if (!z && !this.f1783O_0019) {
                        if ((this.f1775O_0004.readyOps() & 4) == 4 && (this.f1775O_0004.interestOps() & 4) == 4) {
                            int iInterestOps = this.f1775O_0004.interestOps() & (-5);
                            this.f1777O_0015 = iInterestOps;
                            this.f1775O_0004.interestOps(iInterestOps);
                            this.f1781O_0018 = true;
                        }
                        if (this.f1779O_0017 >= 1) {
                            this.f1775O_0004.interestOps(0);
                        } else {
                            O_0014();
                            if (this.f1779O_0017 >= 1 && !this.f1773O_0014.f1803O_0014.f1812O_0006) {
                                this.f1775O_0004.interestOps(0);
                            }
                        }
                        return;
                    }
                    if (z && this.f1775O_0004.isReadable()) {
                        this.f1782O_0021 = false;
                    }
                    if (this.f1783O_0019 && this.f1775O_0004.isWritable()) {
                        this.f1783O_0019 = false;
                    }
                    notifyAll();
                    this.f1775O_0004.interestOps(0);
                    if (this.f1779O_0017 < 1) {
                        O_0028();
                    }
                    return;
                }
                this.f1782O_0021 = false;
                this.f1783O_0019 = false;
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0040(boolean z) {
        if (!z) {
            this.f1786O_0031 = false;
        } else {
            this.f1785O_0025 = System.currentTimeMillis();
            this.f1786O_0031 = true;
        }
    }

    public final boolean O_0026() {
        synchronized (this) {
            try {
                if (this.f1779O_0017 == 2) {
                    this.f1779O_0017 = 1;
                    return false;
                }
                this.f1779O_0017 = 0;
                O_0028();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0028() {
        boolean z;
        boolean z2;
        synchronized (this) {
            try {
                int iInterestOps = -1;
                if (this.f1757O_0001.isOpen()) {
                    if (this.f1782O_0021) {
                        z2 = true;
                    } else if (this.f1779O_0017 < 1) {
                        this.f1778O_0016.getClass();
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.f1777O_0015 = ((this.f1759O_0003.isInputShutdown() || !z2) ? 0 : 1) | ((this.f1759O_0003.isOutputShutdown() || !(this.f1783O_0019 || (this.f1779O_0017 < 1 && !this.f1781O_0018))) ? 0 : 4);
                    try {
                        SelectionKey selectionKey = this.f1775O_0004;
                        if (selectionKey != null && selectionKey.isValid()) {
                            iInterestOps = this.f1775O_0004.interestOps();
                        }
                    } catch (Exception e) {
                        this.f1775O_0004 = null;
                        ((p_0034.O_0005) f1771O_0026).O_0014(e);
                    }
                }
                z = this.f1777O_0015 != iInterestOps;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f1773O_0014.O_0001(this);
            this.f1773O_0014.O_0005();
        }
    }

    @Override // p_0024.O_0016
    public final void close() {
        boolean z = this.f1772O_0012;
        p_0034.O_0006 o_0006 = f1771O_0026;
        if (z) {
            try {
                SelectionKey selectionKey = this.f1775O_0004;
                if (selectionKey != null) {
                    selectionKey.cancel();
                }
            } catch (Throwable th) {
                ((p_0034.O_0005) o_0006).O_0014(th);
            }
        }
        try {
            try {
                ((p_0034.O_0005) O_0002.f1756O_0007).O_0006("close {}", this);
                this.f1757O_0001.close();
            } catch (IOException e) {
                ((p_0034.O_0005) o_0006).O_0014(e);
            }
        } finally {
            O_0028();
        }
    }

    public final String toString() {
        String strConcat;
        SelectionKey selectionKey = this.f1775O_0004;
        if (selectionKey == null) {
            strConcat = "-";
        } else if (selectionKey.isValid()) {
            strConcat = selectionKey.isReadable() ? "r" : "";
            if (selectionKey.isWritable()) {
                strConcat = strConcat.concat("w");
            }
        } else {
            strConcat = "!";
        }
        return String.format("SCEP@%x{l(%s)<->r(%s),s=%d,open=%b,ishut=%b,oshut=%b,rb=%b,wb=%b,w=%b,i=%d%s}-{%s}", Integer.valueOf(hashCode()), this.f1759O_0003.getRemoteSocketAddress(), this.f1759O_0003.getLocalSocketAddress(), Integer.valueOf(this.f1779O_0017), Boolean.valueOf(this.f1757O_0001.isOpen()), Boolean.valueOf(O_0012()), Boolean.valueOf(O_0007()), Boolean.valueOf(this.f1782O_0021), Boolean.valueOf(this.f1783O_0019), Boolean.valueOf(this.f1781O_0018), Integer.valueOf(this.f1777O_0015), strConcat, this.f1778O_0016);
    }
}
