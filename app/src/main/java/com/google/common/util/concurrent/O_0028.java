package com.google.common.util.concurrent;

import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0028 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3772O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f3773O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f3774O_0003;

    public /* synthetic */ O_0028(Object obj, int i, Object obj2, boolean z) {
        this.f3772O_0001 = i;
        this.f3774O_0003 = obj;
        this.f3773O_0002 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thO_0001;
        switch (this.f3772O_0001) {
            case 0:
                O_0032 o_0032 = (O_0032) this.f3773O_0002;
                boolean z = o_0032 instanceof p_0069.O_0001;
                O_0026 o_0026 = (O_0026) this.f3774O_0003;
                if (z && (thO_0001 = ((p_0069.O_0001) o_0032).O_0001()) != null) {
                    o_0026.onFailure(thO_0001);
                    return;
                }
                try {
                    org.eclipse.jetty.util.O_0007.O_0014("Future was expected to be done: %s", o_0032.isDone(), o_0032);
                    o_0026.onSuccess(com.bumptech.glide.O_0003.O_0012(o_0032));
                    return;
                } catch (ExecutionException e) {
                    o_0026.onFailure(e.getCause());
                    return;
                } catch (Throwable th) {
                    o_0026.onFailure(th);
                    return;
                }
            case 1:
                p_0022.O_0003 o_0003 = (p_0022.O_0003) this.f3774O_0003;
                if (o_0003.f469O_0006) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f3773O_0002).run();
                    return;
                } catch (Throwable th2) {
                    o_0003.f468O_0003.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
                        return;
                    }
                    return;
                }
            case 2:
                p_0080.O_0007 o_0007O_0018 = ((p_0007.O_0009) this.f3773O_0002).O_0018();
                if (o_0007O_0018 == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((p_0080.O_0006) this.f3774O_0003).O_0003(o_0007O_0018);
                return;
            case 3:
                p_0020.O_0031 o_0031O_0001 = p_0020.O_0031.O_0001();
                o_0031O_0001.getClass();
                p_0032.O_0016.O_0001();
                o_0031O_0001.f627O_0006.set(true);
                ((com.bumptech.glide.manager.O_0005) this.f3774O_0003).f2920O_0002.f2922O_0002 = true;
                ((com.bumptech.glide.manager.O_0005) this.f3774O_0003).f2919O_0001.getViewTreeObserver().removeOnDrawListener((com.bumptech.glide.manager.O_0005) this.f3773O_0002);
                ((com.bumptech.glide.manager.O_0005) this.f3774O_0003).f2920O_0002.f2921O_0001.clear();
                return;
            default:
                org.eclipse.jetty.client.O_0013 o_0013 = (org.eclipse.jetty.client.O_0013) this.f3774O_0003;
                org.eclipse.jetty.client.O_0005 o_0005 = (org.eclipse.jetty.client.O_0005) this.f3773O_0002;
                p_0024.O_0015 o_0015 = o_0005;
                while (true) {
                    try {
                        try {
                            p_0024.O_0015 o_0015O_0001 = o_0015.O_0001();
                            if (o_0015O_0001 == o_0015) {
                                try {
                                    o_0013.O_0006(o_0005, true);
                                    return;
                                } catch (IOException e2) {
                                    e = e2;
                                    ((p_0034.O_0005) org.eclipse.jetty.client.O_0019.f4267O_0002).O_0005(e);
                                    return;
                                }
                            }
                            o_0015 = o_0015O_0001;
                        } catch (IOException e3) {
                            if (e3 instanceof InterruptedIOException) {
                                ((p_0034.O_0005) org.eclipse.jetty.client.O_0019.f4267O_0002).O_0014(e3);
                            } else {
                                ((p_0034.O_0005) org.eclipse.jetty.client.O_0019.f4267O_0002).O_0005(e3);
                                synchronized (o_0013) {
                                    try {
                                        o_0013.f4252O_0013--;
                                        if (o_0013.f4241O_0001.size() > 0) {
                                            org.eclipse.jetty.client.O_0016 o_0016 = (org.eclipse.jetty.client.O_0016) o_0013.f4241O_0001.remove(0);
                                            if (o_0016.setStatus(9)) {
                                                o_0016.getEventListener().O_0009(e3);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            try {
                                o_0013.O_0006(o_0005, true);
                                return;
                            } catch (IOException e4) {
                                e = e4;
                                ((p_0034.O_0005) org.eclipse.jetty.client.O_0019.f4267O_0002).O_0005(e);
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            o_0013.O_0006(o_0005, true);
                            break;
                        } catch (IOException e5) {
                            ((p_0034.O_0005) org.eclipse.jetty.client.O_0019.f4267O_0002).O_0005(e5);
                        }
                        throw th4;
                    }
                    break;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f3772O_0001) {
            case 0:
                p_0015.O_0008 o_0008 = new p_0015.O_0008(O_0028.class.getSimpleName());
                p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new p_0015.O_0008(12, false);
                ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                o_0008.f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f233O_0003 = (O_0026) this.f3774O_0003;
                return o_0008.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ O_0028(Object obj, Object obj2, int i) {
        this.f3772O_0001 = i;
        this.f3773O_0002 = obj;
        this.f3774O_0003 = obj2;
    }

    public O_0028(p_0080.O_0006 o_0006) {
        this.f3772O_0001 = 2;
        this.f3774O_0003 = o_0006;
        this.f3773O_0002 = new p_0007.O_0009(14, false);
    }
}
