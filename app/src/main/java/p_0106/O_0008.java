package p_0106;

import p_0024.O_0017;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1787O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1788O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ org.eclipse.jetty.util.component.O_0001 f1789O_0003;

    public /* synthetic */ O_0008(org.eclipse.jetty.util.component.O_0001 o_0001, int i, int i2) {
        this.f1787O_0001 = i2;
        this.f1789O_0003 = o_0001;
        this.f1788O_0002 = i;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[Catch: all -> 0x00b3, TryCatch #1 {all -> 0x00b3, blocks: (B:33:0x00a6, B:35:0x00ae, B:38:0x00b5), top: B:79:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Thread[] threadArr;
        switch (this.f1787O_0001) {
            case 0:
                int i = this.f1788O_0002;
                O_0014 o_0014 = (O_0014) this.f1789O_0003;
                String name = Thread.currentThread().getName();
                Thread.currentThread().getPriority();
                try {
                    O_0012[] o_0012Arr = o_0014.f1809O_0001;
                    if (o_0012Arr == null) {
                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("Stopped {} on {}", Thread.currentThread(), this);
                    } else {
                        O_0012 o_0012 = o_0012Arr[i];
                        Thread.currentThread().setName(name + " Selector" + i);
                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("Starting {} on {}", Thread.currentThread(), this);
                        while (o_0014.isRunning()) {
                            try {
                                o_0012.O_0003();
                            } catch (IOException e) {
                                ((p_0034.O_0005) O_0014.f1804O_0005).O_0014(e);
                            } catch (Exception e2) {
                                ((p_0034.O_0005) O_0014.f1804O_0005).O_0016(e2);
                            }
                            break;
                        }
                        ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("Stopped {} on {}", Thread.currentThread(), this);
                    }
                    Thread.currentThread().setName(name);
                    return;
                } catch (Throwable th) {
                    ((p_0034.O_0005) O_0014.f1804O_0005).O_0006("Stopped {} on {}", Thread.currentThread(), this);
                    Thread.currentThread().setName(name);
                    o_0014.getClass();
                    throw th;
                }
            default:
                Thread threadCurrentThread = Thread.currentThread();
                synchronized (((p_0087.O_0001) this.f1789O_0003)) {
                    try {
                        Thread[] threadArr2 = ((p_0087.O_0001) this.f1789O_0003).f1847O_0013;
                        if (threadArr2 == null) {
                            return;
                        }
                        threadArr2[this.f1788O_0002] = threadCurrentThread;
                        String name2 = threadCurrentThread.getName();
                        threadCurrentThread.setName(name2 + " Acceptor" + this.f1788O_0002 + " " + ((p_0087.O_0001) this.f1789O_0003));
                        int priority = threadCurrentThread.getPriority();
                        try {
                            ((p_0087.O_0001) this.f1789O_0003).getClass();
                            threadCurrentThread.setPriority(priority);
                            while (((p_0087.O_0001) this.f1789O_0003).isRunning()) {
                                p_0087.O_0001 o_0001 = (p_0087.O_0001) this.f1789O_0003;
                                if (((p_0027.O_0002) o_0001).f1958O_0018 == null) {
                                    threadCurrentThread.setPriority(priority);
                                    threadCurrentThread.setName(name2);
                                    synchronized (((p_0087.O_0001) this.f1789O_0003)) {
                                        try {
                                            threadArr = ((p_0087.O_0001) this.f1789O_0003).f1847O_0013;
                                            if (threadArr != null) {
                                                threadArr[this.f1788O_0002] = null;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    return;
                                }
                                try {
                                    try {
                                        o_0001.O_0011();
                                    } catch (O_0017 e3) {
                                        ((p_0034.O_0005) p_0087.O_0001.f1837O_0022).O_0014(e3);
                                    } catch (InterruptedException e4) {
                                        ((p_0034.O_0005) p_0087.O_0001.f1837O_0022).O_0014(e4);
                                    }
                                } catch (IOException e5) {
                                    ((p_0034.O_0005) p_0087.O_0001.f1837O_0022).O_0014(e5);
                                } catch (Throwable th3) {
                                    ((p_0034.O_0005) p_0087.O_0001.f1837O_0022).O_0016(th3);
                                }
                                break;
                            }
                            threadCurrentThread.setPriority(priority);
                            threadCurrentThread.setName(name2);
                            synchronized (((p_0087.O_0001) this.f1789O_0003)) {
                                threadArr = ((p_0087.O_0001) this.f1789O_0003).f1847O_0013;
                                if (threadArr != null) {
                                    threadArr[this.f1788O_0002] = null;
                                }
                                return;
                            }
                        } catch (Throwable th4) {
                            threadCurrentThread.setPriority(priority);
                            threadCurrentThread.setName(name2);
                            synchronized (((p_0087.O_0001) this.f1789O_0003)) {
                                try {
                                    Thread[] threadArr3 = ((p_0087.O_0001) this.f1789O_0003).f1847O_0013;
                                    if (threadArr3 != null) {
                                        threadArr3[this.f1788O_0002] = null;
                                    }
                                    throw th4;
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
        }
    }
}
