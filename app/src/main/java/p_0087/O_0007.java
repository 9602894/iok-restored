package p_0087;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 implements p_0065.O_0001 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final p_0034.O_0006 f1892O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0009 f1893O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public ArrayList f1894O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public ArrayList f1895O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1896O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f1897O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f1898O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f1899O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public long f1900O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public O_0008 f1901O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public volatile long f1902O_0012;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1892O_0014 = p_0034.O_0003.O_0001(O_0007.class.getName());
        new p_0062.O_0001();
    }

    public final void O_0001(p_0065.O_0003 o_0003) {
        synchronized (this) {
            try {
                if (this.f1895O_0003 == null) {
                    this.f1895O_0003 = new ArrayList();
                }
                this.f1895O_0003.add(o_0003);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0002() {
        p_0024.O_0016 o_0016 = this.f1893O_0001.f1726O_0002;
        if (o_0016.O_0005()) {
            synchronized (this) {
                this.f1902O_0012 = 0L;
                notifyAll();
            }
        } else {
            O_0008 o_0008 = this.f1901O_0007;
            if (o_0008 != null) {
                ((p_0024.O_0005) o_0016).O_0010(o_0008.f1890O_0006);
            }
        }
    }

    public final void O_0003() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i != 1) {
                    if (i == 2) {
                        this.f1896O_0006 = 7;
                        return;
                    }
                    if (i == 4) {
                        this.f1896O_0006 = 7;
                        boolean z = this.f1899O_0008;
                        if (z) {
                            return;
                        }
                        O_0002();
                        p_0024.O_0016 o_0016 = this.f1893O_0001.f1726O_0002;
                        if (o_0016.O_0005()) {
                            return;
                        }
                        ((p_0024.O_0005) o_0016).O_0018();
                        return;
                    }
                    if (i != 6) {
                        throw new IllegalStateException(O_0007());
                    }
                }
                throw new IllegalStateException(O_0007());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0006() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i == 2) {
                    this.f1896O_0006 = 3;
                    this.f1898O_0009 = true;
                    return;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException(O_0007());
                    }
                    return;
                }
                boolean z = this.f1899O_0008;
                this.f1896O_0006 = 5;
                this.f1898O_0009 = true;
                if (z) {
                    return;
                }
                O_0002();
                p_0024.O_0016 o_0016 = this.f1893O_0001.f1726O_0002;
                if (o_0016.O_0005()) {
                    return;
                }
                ((p_0024.O_0005) o_0016).O_0018();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0005(Throwable th) {
        ArrayList<p_0065.O_0003> arrayList;
        synchronized (this) {
            if (this.f1896O_0006 != 8) {
                throw new IllegalStateException(O_0007());
            }
            this.f1896O_0006 = 9;
            arrayList = this.f1895O_0003;
        }
        if (arrayList != null) {
            for (p_0065.O_0003 o_0003 : arrayList) {
                if (th != null) {
                    try {
                        ((O_0017) this.f1901O_0007.f1670O_0001).O_0014(th, "javax.servlet.error.exception");
                        ((O_0017) this.f1901O_0007.f1670O_0001).O_0014(th.getMessage(), "javax.servlet.error.message");
                        o_0003.onError(this.f1901O_0007);
                    } catch (Exception e) {
                        ((p_0034.O_0005) f1892O_0014).O_0016(e);
                    }
                } else {
                    o_0003.onComplete(this.f1901O_0007);
                }
            }
        }
    }

    public final void O_0009() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i == 2 || i == 3) {
                    this.f1896O_0006 = 7;
                    this.f1898O_0009 = false;
                } else if (i != 7) {
                    throw new IllegalStateException(O_0007());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0008() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i == 2 || i == 4) {
                    ArrayList arrayList = this.f1895O_0003;
                    this.f1899O_0008 = true;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                ((p_0065.O_0003) it.next()).onTimeout(this.f1901O_0007);
                            } catch (Exception e) {
                                ((p_0034.O_0005) f1892O_0014).O_0005(e);
                                this.f1893O_0001.f1873O_0012.O_0014(e, "javax.servlet.error.exception");
                            }
                        }
                    }
                    synchronized (this) {
                        try {
                            int i2 = this.f1896O_0006;
                            if (i2 == 2 || i2 == 4) {
                                O_0006();
                            } else {
                                this.f1899O_0008 = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    p_0024.O_0016 o_0016 = this.f1893O_0001.f1726O_0002;
                    if (o_0016.O_0005()) {
                        return;
                    }
                    ((p_0024.O_0005) o_0016).O_0018();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final p_0095.O_0003 O_0010() {
        O_0008 o_0008 = this.f1901O_0007;
        if (o_0008 != null) {
            return ((org.eclipse.jetty.servlet.O_0008) o_0008.f1889O_0003).f4418O_0001;
        }
        return null;
    }

    public final String O_0007() {
        String str;
        String string;
        synchronized (this) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = this.f1896O_0006;
                if (i == 0) {
                    str = "IDLE";
                } else if (i == 1) {
                    str = "DISPATCHED";
                } else if (i == 2) {
                    str = "ASYNCSTARTED";
                } else if (i == 4) {
                    str = "ASYNCWAIT";
                } else if (i == 3) {
                    str = "REDISPATCHING";
                } else if (i == 5) {
                    str = "REDISPATCH";
                } else if (i == 6) {
                    str = "REDISPATCHED";
                } else if (i == 7) {
                    str = "COMPLETING";
                } else if (i == 8) {
                    str = "UNCOMPLETED";
                } else if (i == 9) {
                    str = "COMPLETE";
                } else {
                    str = "UNKNOWN?" + this.f1896O_0006;
                }
                sb.append(str);
                sb.append(this.f1897O_0005 ? ",initial" : "");
                sb.append(this.f1898O_0009 ? ",resumed" : "");
                sb.append(this.f1899O_0008 ? ",expired" : "");
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public final boolean O_0012() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i != 0) {
                    if (i == 7) {
                        this.f1896O_0006 = 8;
                        return false;
                    }
                    if (i == 4) {
                        return false;
                    }
                    if (i != 5) {
                        throw new IllegalStateException(O_0007());
                    }
                    this.f1896O_0006 = 6;
                    return true;
                }
                this.f1897O_0005 = true;
                this.f1896O_0006 = 1;
                ArrayList arrayList = this.f1894O_0002;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.f1895O_0003;
                if (arrayList2 != null) {
                    arrayList2.clear();
                } else {
                    this.f1895O_0003 = this.f1894O_0002;
                    this.f1894O_0002 = null;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean O_0014() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                return i == 2 || i == 3 || i == 4 || i == 5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean O_0013() {
        boolean z;
        synchronized (this) {
            z = this.f1899O_0008;
        }
        return z;
    }

    public final boolean O_0004() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                return i == 2 || i == 3 || i == 4 || i == 7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean O_0011() {
        boolean z;
        synchronized (this) {
            z = this.f1896O_0006 == 8;
        }
        return z;
    }

    public final void O_0015() {
        p_0024.O_0016 o_0016 = this.f1893O_0001.f1726O_0002;
        if (this.f1900O_0010 > 0) {
            if (!o_0016.O_0005()) {
                ((p_0024.O_0005) o_0016).O_0022(this.f1901O_0007.f1890O_0006, this.f1900O_0010);
                return;
            }
            synchronized (this) {
                this.f1902O_0012 = System.currentTimeMillis() + this.f1900O_0010;
                long jCurrentTimeMillis = this.f1900O_0010;
                while (this.f1902O_0012 > 0 && jCurrentTimeMillis > 0 && this.f1893O_0001.f1869O_0009.isRunning()) {
                    try {
                        wait(jCurrentTimeMillis);
                    } catch (InterruptedException e) {
                        ((p_0034.O_0005) f1892O_0014).O_0014(e);
                    }
                    jCurrentTimeMillis = this.f1902O_0012 - System.currentTimeMillis();
                }
                if (this.f1902O_0012 > 0 && jCurrentTimeMillis <= 0 && this.f1893O_0001.f1869O_0009.isRunning()) {
                    O_0008();
                }
            }
        }
    }

    public final void O_0016(long j) {
        synchronized (this) {
            this.f1900O_0010 = j;
        }
    }

    public final boolean O_0017() {
        synchronized (this) {
            try {
                int i = this.f1896O_0006;
                if (i == 0) {
                    throw new IllegalStateException(O_0007());
                }
                if (i != 1) {
                    if (i == 2) {
                        this.f1897O_0005 = false;
                        this.f1896O_0006 = 4;
                        O_0015();
                        int i2 = this.f1896O_0006;
                        if (i2 == 4) {
                            return true;
                        }
                        if (i2 == 7) {
                            this.f1896O_0006 = 8;
                            return true;
                        }
                        this.f1897O_0005 = false;
                        this.f1896O_0006 = 6;
                        return false;
                    }
                    if (i == 3) {
                        this.f1897O_0005 = false;
                        this.f1896O_0006 = 6;
                        return false;
                    }
                    if (i != 6) {
                        if (i != 7) {
                            throw new IllegalStateException(O_0007());
                        }
                        this.f1897O_0005 = false;
                        this.f1896O_0006 = 8;
                        return true;
                    }
                }
                this.f1896O_0006 = 8;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this) {
            str = super.toString() + "@" + O_0007();
        }
        return str;
    }
}
