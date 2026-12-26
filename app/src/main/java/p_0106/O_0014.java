package p_0106;

import p_0024.O_0016;
import androidx.media3.extractor.AacUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0014 extends org.eclipse.jetty.util.component.O_0001 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final p_0034.O_0006 f1804O_0005 = p_0034.O_0003.O_0001("org.eclipse.jetty.io.nio");

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final int f1805O_0009 = Integer.getInteger("org.eclipse.jetty.io.nio.MONITOR_PERIOD", 1000).intValue();

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final int f1806O_0008 = Integer.getInteger("org.eclipse.jetty.io.nio.MAX_SELECTS", AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND).intValue();

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final int f1807O_0010 = Integer.getInteger("org.eclipse.jetty.io.nio.BUSY_PAUSE", 50).intValue();

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final int f1808O_0007 = Integer.getInteger("org.eclipse.jetty.io.nio.IDLE_TICK", TbsListener.ErrorCode.INFO_CODE_BASE).intValue();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0012[] f1809O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1810O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile int f1811O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1812O_0006;

    public abstract void O_0014(SocketChannel socketChannel, Exception exc, Object obj);

    public final void O_0013(SocketChannel socketChannel, Object o_0013) {
        int i = this.f1811O_0003;
        this.f1811O_0003 = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this.f1810O_0002;
        O_0012[] o_0012Arr = this.f1809O_0001;
        if (o_0012Arr != null) {
            O_0012 o_0012 = o_0012Arr[i2];
            if (o_0013 == null) {
                o_0012.O_0001(socketChannel);
            } else {
                o_0012.getClass();
                if (o_0013 instanceof O_0016) {
                    o_0012.O_0001(o_0013);
                } else {
                    o_0012.O_0001(new O_0010(socketChannel, o_0013));
                }
            }
            o_0012.O_0005();
        }
    }

    public abstract boolean dispatch(Runnable runnable);

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStart() {
        int i = this.f1810O_0002;
        this.f1809O_0001 = new O_0012[i];
        int i2 = 0;
        while (true) {
            O_0012[] o_0012Arr = this.f1809O_0001;
            if (i2 >= o_0012Arr.length) {
                break;
            }
            o_0012Arr[i2] = new O_0012(this, i2);
            i2++;
        }
        try { super.doStart(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        for (int i3 = 0; i3 < i; i3++) {
            if (!dispatch(new O_0008(this, i3, 0))) {
                throw new IllegalStateException("!Selecting");
            }
        }
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        O_0012[] o_0012Arr = this.f1809O_0001;
        this.f1809O_0001 = null;
        if (o_0012Arr != null) {
            for (O_0012 o_0012 : o_0012Arr) {
                if (o_0012 != null) {
                    for (int i = 0; i < 100; i++) {
                        try {
                            if (o_0012.f1796O_0006 == null) {
                                break;
                            }
                            o_0012.O_0005();
                            Thread.sleep(10L);
                        } catch (Exception e) {
                            ((p_0034.O_0005) f1804O_0005).O_0014(e);
                        }
                    }
                    synchronized (o_0012) {
                        for (SelectionKey selectionKey : o_0012.f1795O_0003.keys()) {
                            if (selectionKey != null) {
                                Object objAttachment = selectionKey.attachment();
                                if (objAttachment instanceof O_0016) {
                                    try {
                                        ((O_0016) objAttachment).close();
                                    } catch (Exception e2) {
                                        ((p_0034.O_0005) f1804O_0005).O_0014(e2);
                                    }
                                }
                            }
                        }
                        o_0012.f1793O_0001.O_0001();
                        try {
                            Selector selector = o_0012.f1795O_0003;
                            if (selector != null) {
                                selector.close();
                            }
                        } catch (IOException e3) {
                            ((p_0034.O_0005) f1804O_0005).O_0014(e3);
                        }
                        o_0012.f1795O_0003 = null;
                    }
                }
            }
        }
    }
}
