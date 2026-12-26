package org.eclipse.jetty.util.component;

import java.util.Iterator;
import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;
import java.security.KeyStoreException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements O_0008 {
    public static final String FAILED = "FAILED";
    private static final p_0034.O_0006 LOG;
    public static final String RUNNING = "RUNNING";
    public static final String STARTED = "STARTED";
    public static final String STARTING = "STARTING";
    public static final String STOPPED = "STOPPED";
    public static final String STOPPING = "STOPPING";
    private final Object _lock = new Object();
    private final int __FAILED = -1;
    private final int __STOPPED = 0;
    private final int __STARTING = 1;
    private final int __STARTED = 2;
    private final int __STOPPING = 3;
    private volatile int _state = 0;
    protected final CopyOnWriteArrayList<O_0009> _listeners = new CopyOnWriteArrayList<>();

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        LOG = p_0034.O_0003.O_0001(O_0001.class.getName());
    }

    public final void O_0009(Throwable th) {
        this._state = -1;
        ((p_0034.O_0005) LOG).O_0011("FAILED " + this + ": " + th, th);
        Iterator<O_0009> it = this._listeners.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final void O_0008() {
        this._state = 2;
        ((p_0034.O_0005) LOG).O_0006("STARTED {}", this);
        Iterator<O_0009> it = this._listeners.iterator();
        if (it.hasNext()) {
            androidx.media3.common.O_0003.O_0009(it.next());
            throw null;
        }
    }

    public final void O_0010() {
        ((p_0034.O_0005) LOG).O_0006("starting {}", this);
        this._state = 1;
        Iterator<O_0009> it = this._listeners.iterator();
        if (it.hasNext()) {
            androidx.media3.common.O_0003.O_0009(it.next());
            throw null;
        }
    }

    public final void O_0007() {
        this._state = 0;
        ((p_0034.O_0005) LOG).O_0006("{} {}", STOPPED, this);
        Iterator<O_0009> it = this._listeners.iterator();
        if (it.hasNext()) {
            androidx.media3.common.O_0003.O_0009(it.next());
            throw null;
        }
    }

    public final void O_0012() {
        ((p_0034.O_0005) LOG).O_0006("stopping {}", this);
        this._state = 3;
        Iterator<O_0009> it = this._listeners.iterator();
        if (it.hasNext()) {
            androidx.media3.common.O_0003.O_0009(it.next());
            throw null;
        }
    }

    public void addLifeCycleListener(O_0009 o_0009) {
        this._listeners.add(o_0009);
    }

    public void doStart() throws Exception {
    }

    public void doStop() throws Exception {
    }

    public String getState() {
        int i = this._state;
        if (i == -1) {
            return FAILED;
        }
        if (i == 0) {
            return STOPPED;
        }
        if (i == 1) {
            return STARTING;
        }
        if (i == 2) {
            return STARTED;
        }
        if (i != 3) {
            return null;
        }
        return STOPPING;
    }

    public boolean isFailed() {
        return this._state == -1;
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public boolean isRunning() {
        int i = this._state;
        return i == 2 || i == 1;
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public boolean isStarted() {
        return this._state == 2;
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public boolean isStarting() {
        return this._state == 1;
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public boolean isStopped() {
        return this._state == 0;
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public boolean isStopping() {
        return this._state == 3;
    }

    public void removeLifeCycleListener(O_0009 o_0009) {
        this._listeners.remove(o_0009);
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public final void start() throws Exception {
        synchronized (this._lock) {
            try {
                try {
                    if (this._state != 2 && this._state != 1) {
                        O_0010();
                        doStart();
                        O_0008();
                    }
                } catch (Error e) {
                    O_0009(e);
                    throw e;
                } catch (Exception e2) {
                    O_0009(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.util.component.O_0008
    public final void stop() throws Exception {
        synchronized (this._lock) {
            try {
                try {
                    if (this._state != 3 && this._state != 0) {
                        O_0012();
                        doStop();
                        O_0007();
                    }
                } catch (Error e) {
                    O_0009(e);
                    throw e;
                } catch (Exception e2) {
                    O_0009(e2);
                    throw e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String getState(O_0008 o_0008) {
        if (o_0008.isStarting()) {
            return STARTING;
        }
        if (o_0008.isStarted()) {
            return STARTED;
        }
        if (o_0008.isStopping()) {
            return STOPPING;
        }
        return o_0008.isStopped() ? STOPPED : FAILED;
    }
}
