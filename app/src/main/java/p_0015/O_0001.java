package p_0015;

import android.os.Environment;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import com.github.tvbox.osc.ui.dialog.O_0051;
import com.github.tvbox.osc.ui.dialog.O_0033;
import com.github.tvbox.osc.ui.dialog.O_0042;
import com.github.tvbox.osc.ui.dialog.O_0056;
import com.warkiz.widget.IndicatorSeekBar;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f215O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f216O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f215O_0001 = i;
        this.f216O_0002 = obj;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Type inference failed for: r0v121, types: [java.util.AbstractCollection, java.util.Queue] */
    /* JADX WARN: Type inference failed for: r0v138, types: [java.util.AbstractCollection, java.util.concurrent.BlockingQueue] */
    /* JADX WARN: Type inference failed for: r0v144, types: [java.util.AbstractCollection, java.util.concurrent.BlockingQueue] */
    /* JADX WARN: Type inference failed for: r0v148, types: [java.util.AbstractCollection, java.util.Queue] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        boolean z2 = false;
        switch (this.f215O_0001) {
            case 0:
                Process.setThreadPriority(10);
                ((Runnable) this.f216O_0002).run();
                return;
            case 1:
                p_0007.O_0005 o_0005 = (p_0007.O_0005) this.f216O_0002;
                o_0005.getClass();
                while (true) {
                    try {
                        o_0005.O_0003((O_0003) ((ReferenceQueue) o_0005.f79O_0003).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 2:
                ((p_0063.O_0001) this.f216O_0002).f1035O_0011.postDelayed(this, 1000L);
                return;
            case 3:
                p_0023.O_0043 o_0043 = (p_0023.O_0043) this.f216O_0002;
                try {
                    o_0043.evaluateJavascript("localStorage.clear();", null);
                    o_0043.evaluateJavascript("sessionStorage.clear();", null);
                    o_0043.freeMemory();
                    Log.e("SimpleWebView", "DOM storage cleared successfully");
                    break;
                } catch (Exception e) {
                    Log.e("SimpleWebView", "Failed to clear DOM storage: " + e.getMessage());
                }
                Handler handler = o_0043.f1551O_0005;
                if (handler != null) {
                    handler.postDelayed(this, o_0043.f1552O_0009);
                    return;
                }
                return;
            case 4:
                ((View) this.f216O_0002).setClickable(true);
                return;
            case 5:
                p_0047.O_0001.O_0016((String) this.f216O_0002, null);
                return;
            case 6:
                p_0100.O_0002 o_0002 = (p_0100.O_0002) this.f216O_0002;
                o_0002.getClass();
                Object obj = o_0002.f406O_0001;
                throw null;
            case 7:
                p_0100.O_0002 o_00022 = (p_0100.O_0002) this.f216O_0002;
                o_00022.getClass();
                Object obj2 = o_00022.f406O_0001;
                throw null;
            case 8:
                p_0100.O_0002 o_00023 = (p_0100.O_0002) this.f216O_0002;
                o_00023.getClass();
                Object obj3 = o_00023.f406O_0001;
                throw null;
            case 9:
                p_0100.O_0002 o_00024 = (p_0100.O_0002) this.f216O_0002;
                o_00024.getClass();
                Object obj4 = o_00024.f406O_0001;
                throw null;
            case 10:
                p_0100.O_0002 o_00025 = (p_0100.O_0002) this.f216O_0002;
                o_00025.getClass();
                Object obj5 = o_00025.f406O_0001;
                throw null;
            case 11:
                ((IndicatorSeekBar) this.f216O_0002).requestLayout();
                return;
            case 12:
                p_0106.O_0009 o_0009 = (p_0106.O_0009) this.f216O_0002;
                o_0009.getClass();
                boolean z3 = true;
                while (z3) {
                    while (true) {
                        try {
                            try {
                                p_0106.O_0001 o_0001 = (p_0106.O_0001) o_0009.f1778O_0016.O_0001();
                                if (o_0001 != o_0009.f1778O_0016) {
                                    ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0006("{} replaced {}", o_0001, o_0009.f1778O_0016);
                                    o_0009.f1778O_0016 = o_0001;
                                    o_0009.f1774O_0013.getClass();
                                } else {
                                    try {
                                        if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                            o_0009.O_0040 = true;
                                            try {
                                                o_0009.f1778O_0016.O_0003();
                                            } catch (Throwable th) {
                                                try {
                                                    ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th);
                                                    try {
                                                        o_0009.close();
                                                    } catch (IOException e2) {
                                                        ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e2);
                                                    }
                                                } catch (Throwable th2) {
                                                    o_0009.O_0028();
                                                    throw th2;
                                                }
                                            }
                                            o_0009.O_0028();
                                        }
                                        z3 = !o_0009.O_0026();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z = true;
                                    }
                                }
                            } catch (ClosedChannelException e3) {
                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e3);
                                if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                    o_0009.O_0040 = true;
                                    try {
                                        o_0009.f1778O_0016.O_0003();
                                    } catch (Throwable th4) {
                                        try {
                                            ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th4);
                                            try {
                                                o_0009.close();
                                            } catch (IOException e4) {
                                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e4);
                                            }
                                        } catch (Throwable th5) {
                                            o_0009.O_0028();
                                            throw th5;
                                        }
                                    }
                                    o_0009.O_0028();
                                }
                            } catch (Throwable th6) {
                                try {
                                    ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("handle failed", th6);
                                    try {
                                        o_0009.close();
                                    } catch (IOException e5) {
                                        ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e5);
                                    }
                                    if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                        o_0009.O_0040 = true;
                                        try {
                                            o_0009.f1778O_0016.O_0003();
                                        } catch (Throwable th7) {
                                            try {
                                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th7);
                                                try {
                                                    o_0009.close();
                                                } catch (IOException e6) {
                                                    ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e6);
                                                }
                                            } catch (Throwable th8) {
                                                o_0009.O_0028();
                                                throw th8;
                                            }
                                        }
                                        o_0009.O_0028();
                                    }
                                } catch (Throwable th9) {
                                    if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                        o_0009.O_0040 = true;
                                        try {
                                            o_0009.f1778O_0016.O_0003();
                                        } catch (Throwable th10) {
                                            try {
                                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th10);
                                                try {
                                                    o_0009.close();
                                                } catch (IOException e7) {
                                                    ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e7);
                                                }
                                            } catch (Throwable th11) {
                                                o_0009.O_0028();
                                                throw th11;
                                            }
                                        }
                                        o_0009.O_0028();
                                    }
                                    z = true;
                                    z3 = !o_0009.O_0026();
                                    try {
                                        throw th9;
                                    } catch (Throwable th12) {
                                        th = th12;
                                    }
                                }
                            }
                            break;
                        } catch (p_0024.O_0017 e8) {
                            ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0003("EOF", e8);
                            try {
                                o_0009.close();
                            } catch (IOException e9) {
                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e9);
                            }
                            if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                o_0009.O_0040 = true;
                                try {
                                    o_0009.f1778O_0016.O_0003();
                                } catch (Throwable th13) {
                                    try {
                                        ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th13);
                                        try {
                                            o_0009.close();
                                        } catch (IOException e10) {
                                            ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e10);
                                        }
                                    } catch (Throwable th14) {
                                        o_0009.O_0028();
                                        throw th14;
                                    }
                                }
                                o_0009.O_0028();
                            }
                            break;
                        } catch (IOException e11) {
                            ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0015(e11.toString(), new Object[0]);
                            try {
                                o_0009.close();
                            } catch (IOException e12) {
                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e12);
                            }
                            if (!o_0009.O_0040 && o_0009.O_0012() && o_0009.f1757O_0001.isOpen()) {
                                o_0009.O_0040 = true;
                                try {
                                    o_0009.f1778O_0016.O_0003();
                                } catch (Throwable th15) {
                                    try {
                                        ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0011("onInputShutdown failed", th15);
                                        try {
                                            o_0009.close();
                                        } catch (IOException e13) {
                                            ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0014(e13);
                                        }
                                    } catch (Throwable th16) {
                                        o_0009.O_0028();
                                        throw th16;
                                    }
                                }
                                o_0009.O_0028();
                            }
                            break;
                        }
                        th = th3;
                        z = true;
                        if (z3) {
                            for (boolean zO_0026 = o_0009.O_0026(); zO_0026 ^ z; zO_0026 = o_0009.O_0026()) {
                                ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0015("SCEP.run() finally DISPATCHED", new Object[0]);
                            }
                        }
                        throw th;
                    }
                }
                if (z3) {
                    for (boolean zO_00262 = o_0009.O_0026(); !zO_00262; zO_00262 = o_0009.O_0026()) {
                        ((p_0034.O_0005) p_0106.O_0009.f1771O_0026).O_0015("SCEP.run() finally DISPATCHED", new Object[0]);
                    }
                    return;
                }
                return;
            case 13:
                p_0102.O_0003 o_0003 = (p_0102.O_0003) this.f216O_0002;
                try {
                    try {
                        var r0 = o_0003.f2046O_0009;
                        AtomicInteger atomicInteger3 = o_0003.f2042O_0002;
                        Runnable runnable = (Runnable) r0.poll();
                        boolean z4 = false;
                        while (true) {
                            try {
                                boolean zIsRunning = o_0003.isRunning();
                                org.eclipse.jetty.util.O_0003 o_00032 = o_0003.f2044O_0006;
                                atomicInteger = o_0003.f2041O_0001;
                                if (zIsRunning) {
                                    while (runnable != null && o_0003.isRunning()) {
                                        runnable.run();
                                        runnable = (Runnable) o_0003.f2046O_0009.poll();
                                    }
                                    try {
                                        try {
                                            atomicInteger3.incrementAndGet();
                                            while (true) {
                                                if (o_0003.isRunning() && runnable == null) {
                                                    try {
                                                        if (o_0003.f2048O_0010 <= 0) {
                                                            runnable = (Runnable) o_0003.f2046O_0009.take();
                                                        } else {
                                                            int i = atomicInteger.get();
                                                            if (i > o_0003.f2050O_0012) {
                                                                AtomicLong atomicLong = o_0003.f2043O_0003;
                                                                long j = atomicLong.get();
                                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                                if (j != 0) {
                                                                    atomicInteger2 = atomicInteger3;
                                                                    if (jCurrentTimeMillis - j > o_0003.f2048O_0010) {
                                                                    }
                                                                } else {
                                                                    atomicInteger2 = atomicInteger3;
                                                                }
                                                                boolean z5 = atomicLong.compareAndSet(j, jCurrentTimeMillis) && atomicInteger.compareAndSet(i, i + (-1));
                                                                if (z5) {
                                                                    atomicInteger2.decrementAndGet();
                                                                    if (!z5) {
                                                                    }
                                                                } else {
                                                                    z4 = z5;
                                                                }
                                                            } else {
                                                                atomicInteger2 = atomicInteger3;
                                                            }
                                                            try {
                                                                runnable = (Runnable) o_0003.f2046O_0009.poll(o_0003.f2048O_0010, TimeUnit.MILLISECONDS);
                                                                atomicInteger3 = atomicInteger2;
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                atomicInteger2.decrementAndGet();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th18) {
                                                        th = th18;
                                                        atomicInteger2 = atomicInteger3;
                                                        atomicInteger2.decrementAndGet();
                                                        throw th;
                                                    }
                                                } else {
                                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                                    atomicInteger4.decrementAndGet();
                                                    atomicInteger3 = atomicInteger4;
                                                    z2 = false;
                                                }
                                            }
                                        } catch (InterruptedException e14) {
                                            e = e14;
                                            ((p_0034.O_0005) p_0102.O_0003.f2040O_0016).O_0014(e);
                                            if (!z2) {
                                                o_0003.f2041O_0001.decrementAndGet();
                                            }
                                            o_0003.f2044O_0006.remove(Thread.currentThread());
                                            return;
                                        } catch (Exception e15) {
                                            e = e15;
                                            ((p_0034.O_0005) p_0102.O_0003.f2040O_0016).O_0016(e);
                                            if (!z2) {
                                                o_0003.f2041O_0001.decrementAndGet();
                                            }
                                            o_0003.f2044O_0006.remove(Thread.currentThread());
                                            return;
                                        }
                                    } catch (Throwable th19) {
                                        th = th19;
                                    }
                                } else if (!z4) {
                                }
                                o_00032.remove(Thread.currentThread());
                                return;
                            } catch (InterruptedException e16) {
                                e = e16;
                                z2 = z4;
                            } catch (Exception e17) {
                                e = e17;
                                z2 = z4;
                            } catch (Throwable th20) {
                                th = th20;
                                z2 = z4;
                                if (!z2) {
                                    o_0003.f2041O_0001.decrementAndGet();
                                }
                                o_0003.f2044O_0006.remove(Thread.currentThread());
                                throw th;
                            }
                        }
                        atomicInteger.decrementAndGet();
                        o_00032.remove(Thread.currentThread());
                        return;
                    } catch (InterruptedException e18) {
                        e = e18;
                        z2 = false;
                    } catch (Exception e19) {
                        e = e19;
                        z2 = false;
                    } catch (Throwable th21) {
                        th = th21;
                        z2 = false;
                    }
                } catch (Throwable th22) {
                    th = th22;
                }
                break;
            case 14:
                com.bumptech.glide.O_0022 o_0022 = (com.bumptech.glide.O_0022) this.f216O_0002;
                o_0022.f2882O_0003.O_0001(o_0022);
                return;
            case 15:
                O_0051 o_0051 = (O_0051) this.f216O_0002;
                PopupWindow popupWindow = o_0051.f3230O_0012;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    return;
                }
                o_0051.f3230O_0012.dismiss();
                return;
            case 16:
                O_0033 o_0033 = (O_0033) this.f216O_0002;
                PopupWindow popupWindow2 = o_0033.f3252O_0009;
                if (popupWindow2 == null || !popupWindow2.isShowing()) {
                    return;
                }
                o_0033.f3252O_0009.dismiss();
                return;
            case 17:
                O_0042 o_0042 = (O_0042) this.f216O_0002;
                PopupWindow popupWindow3 = o_0042.f3292O_0011;
                if (popupWindow3 == null || !popupWindow3.isShowing()) {
                    return;
                }
                o_0042.f3292O_0011.dismiss();
                return;
            case 18:
                O_0056 o_0056 = (O_0056) this.f216O_0002;
                try {
                    if (!Environment.getExternalStorageState().equals("mounted")) {
                        return;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(o_0056.f3321O_0003).openConnection();
                    httpURLConnection.connect();
                    int contentLength = httpURLConnection.getContentLength();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    File file = new File(O_0056.f3316O_0016);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    O_0056.f3317O_0017 = O_0056.f3316O_0016 + "ApkUpdate.apk";
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(O_0056.f3317O_0017));
                    byte[] bArr = new byte[1024];
                    int i2 = 0;
                    while (true) {
                        int i3 = inputStream.read(bArr);
                        i2 += i3;
                        o_0056.f3322O_0006 = (int) ((i2 / contentLength) * 100.0f);
                        o_0056.f3333O_0015.sendEmptyMessage(1);
                        if (i3 <= 0) {
                            o_0056.f3333O_0015.sendEmptyMessage(2);
                            fileOutputStream.close();
                            inputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i3);
                    }
                } catch (Exception e20) {
                    e20.printStackTrace();
                    return;
                }
                break;
            default:
                ((com.lzy.okgo.request.base.O_0006) this.f216O_0002).getClass();
                return;
        }
    }

    public O_0001(com.lzy.okgo.request.base.O_0006 o_0006, p_0074.O_0008 o_0008) {
        this.f215O_0001 = 19;
        this.f216O_0002 = o_0006;
    }
}
