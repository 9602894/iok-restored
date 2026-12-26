package org.eclipse.jetty.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final p_0034.O_0006 f4240O_0011;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0014 f4245O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0003 f4246O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final boolean f4247O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0139.O_0001 f4248O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0024.O_0004 f4249O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public volatile int f4250O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public volatile int f4251O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LinkedList f4241O_0001 = new LinkedList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final LinkedList f4242O_0002 = new LinkedList();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayBlockingQueue f4243O_0003 = new ArrayBlockingQueue(10, true);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f4244O_0006 = new ArrayList();

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public int f4252O_0013 = 0;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public int f4253O_0004 = 0;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4240O_0011 = p_0034.O_0003.O_0001(O_0013.class.getName());
    }

    public O_0013(O_0014 o_0014, O_0003 o_0003, boolean z, p_0139.O_0001 o_0001) {
        this.f4245O_0005 = o_0014;
        this.f4246O_0009 = o_0003;
        this.f4247O_0008 = z;
        this.f4248O_0010 = o_0001;
        this.f4250O_0012 = o_0014.f4228O_0009;
        this.f4251O_0014 = o_0014.f4229O_0008;
        String string = o_0003.f4214O_0001;
        if (o_0003.f4215O_0002 != (z ? 443 : 80)) {
            StringBuilder sbO_0025 = p_0008.O_0001.O_0025(string, ":");
            sbO_0025.append(o_0003.f4215O_0002);
            string = sbO_0025.toString();
        }
        this.f4249O_0007 = new p_0024.O_0004(string);
    }

    public final O_0002 O_0001() {
        O_0002 o_0002 = null;
        do {
            synchronized (this) {
                if (o_0002 != null) {
                    try {
                        this.f4242O_0002.remove(o_0002);
                        o_0002.O_0009();
                        o_0002 = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.f4244O_0006.size() > 0) {
                    ArrayList arrayList = this.f4244O_0006;
                    o_0002 = (O_0002) arrayList.remove(arrayList.size() - 1);
                }
            }
            if (o_0002 == null) {
                return null;
            }
        } while (!o_0002.O_0005());
        return o_0002;
    }

    public final void O_0002(Exception exc) {
        boolean z;
        synchronized (this) {
            try {
                z = true;
                this.f4252O_0013--;
                int i = this.f4253O_0004;
                if (i > 0) {
                    this.f4253O_0004 = i - 1;
                } else {
                    if (this.f4241O_0001.size() > 0) {
                        O_0016 o_0016 = (O_0016) this.f4241O_0001.remove(0);
                        if (o_0016.setStatus(9)) {
                            o_0016.getEventListener().O_0002(exc);
                        }
                        if (!this.f4241O_0001.isEmpty() && this.f4245O_0005.isStarted()) {
                            exc = null;
                        }
                    }
                    exc = null;
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            O_0010();
        }
        if (exc != null) {
            try {
                this.f4243O_0003.put(exc);
            } catch (InterruptedException e) {
                ((p_0034.O_0005) f4240O_0011).O_0014(e);
            }
        }
    }

    public final void O_0003(O_0002 o_0002) {
        synchronized (this) {
            try {
                this.f4252O_0013--;
                this.f4242O_0002.add(o_0002);
                int i = this.f4253O_0004;
                if (i > 0) {
                    this.f4253O_0004 = i - 1;
                } else {
                    if (this.f4241O_0001.size() == 0) {
                        ((p_0034.O_0005) f4240O_0011).O_0006("No exchanges for new connection {}", o_0002);
                        o_0002.O_0012();
                        this.f4244O_0006.add(o_0002);
                    } else {
                        O_0009(o_0002, (O_0016) this.f4241O_0001.remove(0));
                    }
                    o_0002 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (o_0002 != null) {
            try {
                this.f4243O_0003.put(o_0002);
            } catch (InterruptedException e) {
                ((p_0034.O_0005) f4240O_0011).O_0014(e);
            }
        }
    }

    public final void O_0006(O_0002 o_0002, boolean z) {
        o_0002.getClass();
        if (z) {
            try {
                o_0002.O_0009();
            } catch (IOException e) {
                ((p_0034.O_0005) f4240O_0011).O_0014(e);
            }
        }
        if (this.f4245O_0005.isStarted()) {
            boolean z2 = false;
            if (!z && o_0002.f1726O_0002.isOpen()) {
                synchronized (this) {
                    try {
                        if (this.f4241O_0001.size() == 0) {
                            o_0002.O_0012();
                            this.f4244O_0006.add(o_0002);
                        } else {
                            O_0009(o_0002, (O_0016) this.f4241O_0001.remove(0));
                        }
                        notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            synchronized (this) {
                try {
                    this.f4242O_0002.remove(o_0002);
                    if (this.f4241O_0001.isEmpty()) {
                        this.f4245O_0005.getClass();
                    } else if (this.f4245O_0005.isStarted()) {
                        z2 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z2) {
                O_0010();
            }
        }
    }

    public final void O_0005(O_0002 o_0002) {
        boolean z;
        p_0024.O_0016 o_0016 = o_0002.f1726O_0002;
        o_0002.O_0006(o_0016 != null ? o_0016.O_0008() : -1L);
        synchronized (this) {
            try {
                this.f4244O_0006.remove(o_0002);
                this.f4242O_0002.remove(o_0002);
                z = false;
                if (this.f4241O_0001.isEmpty()) {
                    this.f4245O_0005.getClass();
                } else if (this.f4245O_0005.isStarted()) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            O_0010();
        }
    }

    public final void O_0009(O_0002 o_0002, O_0016 o_0016) {
        synchronized (this) {
            try {
                if (!o_0002.O_0007(o_0016)) {
                    if (o_0016.getStatus() <= 1) {
                        this.f4241O_0001.add(0, o_0016);
                    }
                    O_0005(o_0002);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0008(O_0016 o_0016) {
        boolean z;
        o_0016.setStatus(1);
        O_0014 o_0014 = this.f4245O_0005;
        o_0014.getClass();
        o_0014.getClass();
        synchronized (this) {
        }
        o_0016.scheduleTimeout(this);
        O_0002 o_0002O_0001 = O_0001();
        if (o_0002O_0001 != null) {
            O_0009(o_0002O_0001, o_0016);
            return;
        }
        synchronized (this) {
            if (this.f4241O_0001.size() == this.f4251O_0014) {
                throw new RejectedExecutionException("Queue full for address " + this.f4246O_0009);
            }
            this.f4241O_0001.add(o_0016);
            z = this.f4242O_0002.size() + this.f4252O_0013 < this.f4250O_0012;
        }
        if (z) {
            O_0010();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [org.eclipse.jetty.client.O_0007, org.eclipse.jetty.util.component.O_0001] */
    public final void O_0010() {
        try {
            synchronized (this) {
                this.f4252O_0013++;
            }
            var r0 = this.f4245O_0005.f4232O_0012;
            if (r0 != null) {
                r0.O_0002(this);
            }
        } catch (Exception e) {
            ((p_0034.O_0005) f4240O_0011).O_0005(e);
            O_0002(e);
        }
    }

    public final synchronized String toString() {
        Integer numValueOf;
        O_0003 o_0003;
        numValueOf = Integer.valueOf(hashCode());
        o_0003 = this.f4246O_0009;
        return String.format("HttpDestination@%x//%s:%d(%d/%d,%d,%d/%d)%n", numValueOf, o_0003.f4214O_0001, Integer.valueOf(o_0003.f4215O_0002), Integer.valueOf(this.f4242O_0002.size()), Integer.valueOf(this.f4250O_0012), Integer.valueOf(this.f4244O_0006.size()), Integer.valueOf(this.f4241O_0001.size()), Integer.valueOf(this.f4251O_0014));
    }
}
