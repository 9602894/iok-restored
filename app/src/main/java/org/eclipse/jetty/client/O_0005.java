package org.eclipse.jetty.client;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0002 {
    public O_0005(p_0024.O_0003 arg0, p_0024.O_0003 arg1, p_0024.O_0016 arg2) { super(arg0, arg1, arg2); }


    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final p_0034.O_0006 f4220O_0016;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f4221O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public p_0024.O_0008 f4222O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public boolean f4223O_0015;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4220O_0016 = p_0034.O_0003.O_0001(O_0005.class.getName());
    }

    @Override // p_0024.O_0015
    public final p_0024.O_0015 O_0001() {
        p_0024.O_0008 o_0008;
        O_0016 o_0016;
        boolean z;
        Throwable th;
        boolean z2 = false;
        p_0024.O_0015 o_0015OnSwitchProtocol = this;
        while (this.f1726O_0002.isOpen() && o_0015OnSwitchProtocol == this) {
            try {
                p_0034.O_0006 o_0006 = f4220O_0016;
                Boolean boolValueOf = Boolean.valueOf(this.f1726O_0002.isOpen());
                org.eclipse.jetty.http.O_0015 o_0015 = this.f4208O_0009;
                p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0015.f4344O_0006;
                ((p_0034.O_0005) o_0006).O_0006("open={} more={}", boolValueOf, Boolean.valueOf((o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0021()) || ((o_0008 = o_0015.f4345O_0005) != null && ((p_0024.O_0001) o_0008).O_0021())));
                synchronized (this) {
                    o_0016 = this.f4210O_0010;
                    while (o_0016 == null) {
                        try {
                            wait();
                            o_0016 = this.f4210O_0010;
                            if (this.f4223O_0015) {
                                throw new InterruptedException();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                        throw th = null;
                    }
                }
                p_0034.O_0006 o_00062 = f4220O_0016;
                ((p_0034.O_0005) o_00062).O_0006("exchange {}", o_0016);
                try {
                    if (!this.f4207O_0005.O_0006() && o_0016.getStatus() == 2) {
                        ((p_0034.O_0005) o_00062).O_0006("commit", new Object[0]);
                        O_0008();
                    }
                    while (this.f4207O_0005.O_0006() && !this.f4207O_0005.O_0005()) {
                        if (this.f4207O_0005.O_0016() > 0) {
                            ((p_0034.O_0005) f4220O_0016).O_0006("flushed", new Object[0]);
                        }
                        if (this.f4207O_0005.f4272O_0003 == 2) {
                            if (this.f4222O_0011 == null) {
                                this.f4222O_0011 = o_0016.getRequestContentChunk(null);
                            }
                            if (this.f4222O_0011 == null) {
                                ((p_0034.O_0005) f4220O_0016).O_0006("complete", new Object[0]);
                                this.f4207O_0005.O_0002();
                            } else if (this.f4207O_0005.O_0018()) {
                                ((p_0034.O_0005) f4220O_0016).O_0006("addChunk", new Object[0]);
                                p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4222O_0011;
                                p_0024.O_0008 requestContentChunk = o_0016.getRequestContentChunk(null);
                                this.f4222O_0011 = requestContentChunk;
                                this.f4207O_0005.O_0011(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002, requestContentChunk == null);
                                if (this.f4222O_0011 == null) {
                                    o_0016.setStatus(4);
                                }
                            }
                        }
                    }
                    if (this.f4207O_0005.O_0005() && !this.f4221O_0004) {
                        ((p_0034.O_0005) f4220O_0016).O_0006("requestComplete", new Object[0]);
                        this.f4221O_0004 = true;
                        o_0016.getEventListener().O_0012();
                    }
                    if (!this.f4208O_0009.O_0003() && this.f4208O_0009.O_0009()) {
                        ((p_0034.O_0005) f4220O_0016).O_0006("parsed", new Object[0]);
                    }
                    this.f1726O_0002.flush();
                    p_0034.O_0006 o_00063 = f4220O_0016;
                    ((p_0034.O_0005) o_00063).O_0006("{} {}", this.f4207O_0005, this.f4208O_0009);
                    ((p_0034.O_0005) o_00063).O_0006("{}", this.f1726O_0002);
                    if (z2 || (this.f4207O_0005.O_0005() && this.f4208O_0009.O_0003())) {
                        boolean z3 = !z2 && this.f4208O_0009.f4352O_0013 && this.f4207O_0005.O_0008();
                        this.f4207O_0005.O_0014(z3);
                        this.f4221O_0004 = false;
                        this.f4223O_0015 = false;
                        this.f4208O_0009.O_0010();
                        this.f4207O_0005.O_0025();
                        if (z3) {
                            this.f1726O_0002.O_0001((int) this.f4206O_0006.f4245O_0005.f4233O_0014);
                        }
                        synchronized (this) {
                            try {
                                O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = this.f4210O_0010;
                                this.f4210O_0010 = null;
                                if (o00000OOoOOO00O00o0ooooooooO000ooooO0001 != null) {
                                    o00000OOoOOO00O00o0ooooooooO000ooooO0001.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                }
                                if (this.f4209O_0008 == 101) {
                                    o_0015OnSwitchProtocol = o00000OOoOOO00O00o0ooooooooO000ooooO0001.onSwitchProtocol(this.f1726O_0002);
                                    this.f4211O_0007 = null;
                                }
                                O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0002 = this.f4211O_0007;
                                if (o00000OOoOOO00O00o0ooooooooO000ooooO0002 != null) {
                                    if (z3 && o_0015OnSwitchProtocol == this) {
                                        this.f4210O_0010 = o00000OOoOOO00O00o0ooooooooO000ooooO0002;
                                    } else {
                                        this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0002);
                                    }
                                    this.f4211O_0007 = null;
                                }
                                if (this.f4210O_0010 == null) {
                                    this.f4206O_0006.O_0006(this, !z3);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        p_0034.O_0006 o_00064 = f4220O_0016;
                        ((p_0034.O_0005) o_00064).O_0003("Failure on " + this.f4210O_0010, th3);
                        try {
                            synchronized (this) {
                                try {
                                    if (o_0016.getStatus() != 10 && o_0016.getStatus() != 11 && !o_0016.isDone() && o_0016.setStatus(9)) {
                                        o_0016.getEventListener().O_0009(th3);
                                    }
                                    ((p_0034.O_0005) o_00064).O_0006("{} {}", this.f4207O_0005, this.f4208O_0009);
                                    ((p_0034.O_0005) o_00064).O_0006("{}", this.f1726O_0002);
                                    this.f4207O_0005.O_0014(false);
                                    this.f4221O_0004 = false;
                                    this.f4223O_0015 = false;
                                    this.f4208O_0009.O_0010();
                                    this.f4207O_0005.O_0025();
                                    synchronized (this) {
                                        try {
                                            O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0003 = this.f4210O_0010;
                                            this.f4210O_0010 = null;
                                            if (o00000OOoOOO00O00o0ooooooooO000ooooO0003 != null) {
                                                o00000OOoOOO00O00o0ooooooooO000ooooO0003.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                            }
                                            if (this.f4209O_0008 == 101) {
                                                o_0015OnSwitchProtocol = o00000OOoOOO00O00o0ooooooooO000ooooO0003.onSwitchProtocol(this.f1726O_0002);
                                                this.f4211O_0007 = null;
                                            }
                                            O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0004 = this.f4211O_0007;
                                            if (o00000OOoOOO00O00o0ooooooooO000ooooO0004 != null) {
                                                this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0004);
                                                this.f4211O_0007 = null;
                                            }
                                            if (this.f4210O_0010 == null) {
                                                this.f4206O_0006.O_0006(this, true);
                                            }
                                            z2 = true;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            
                            z = true;
                            p_0034.O_0006 o_00065 = f4220O_0016;
                            ((p_0034.O_0005) o_00065).O_0006("{} {}", this.f4207O_0005, this.f4208O_0009);
                            ((p_0034.O_0005) o_00065).O_0006("{}", this.f1726O_0002);
                            if (z || (this.f4207O_0005.O_0005() && this.f4208O_0009.O_0003())) {
                                boolean z4 = !z && this.f4208O_0009.f4352O_0013 && this.f4207O_0005.O_0008();
                                this.f4207O_0005.O_0014(z4);
                                this.f4221O_0004 = false;
                                this.f4223O_0015 = false;
                                this.f4208O_0009.O_0010();
                                this.f4207O_0005.O_0025();
                                if (z4) {
                                    this.f1726O_0002.O_0001((int) this.f4206O_0006.f4245O_0005.f4233O_0014);
                                }
                                synchronized (this) {
                                    try {
                                        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0005 = this.f4210O_0010;
                                        this.f4210O_0010 = null;
                                        if (o00000OOoOOO00O00o0ooooooooO000ooooO0005 != null) {
                                            o00000OOoOOO00O00o0ooooooooO000ooooO0005.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                        }
                                        if (this.f4209O_0008 == 101) {
                                            o_0015OnSwitchProtocol = o00000OOoOOO00O00o0ooooooooO000ooooO0005.onSwitchProtocol(this.f1726O_0002);
                                            this.f4211O_0007 = null;
                                        }
                                        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0006 = this.f4211O_0007;
                                        if (o00000OOoOOO00O00o0ooooooooO000ooooO0006 != null) {
                                            if (z4 && o_0015OnSwitchProtocol == this) {
                                                this.f4210O_0010 = o00000OOoOOO00O00o0ooooooooO000ooooO0006;
                                            } else {
                                                this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0006);
                                            }
                                            this.f4211O_0007 = null;
                                        }
                                        if (this.f4210O_0010 == null) {
                                            this.f4206O_0006.O_0006(this, !z4);
                                        }
                                    } catch (Throwable th7) {
                                        throw th7;
                                    }
                                }
                            }
                            throw th6;
                        }
                    } catch (Throwable th8) {
                        z = z2;
                        
                    }
                }
            } catch (Throwable th9) {
                this.f4208O_0009.O_0007();
                this.f4207O_0005.O_0010();
                try { throw th9; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
        this.f4208O_0009.O_0007();
        this.f4207O_0005.O_0010();
        return o_0015OnSwitchProtocol;
    }

    @Override // p_0024.O_0006, p_0024.O_0015
    public final void O_0006(long j) {
        try {
            ((p_0034.O_0005) f4220O_0016).O_0006("onIdleExpired {}ms {} {}", Long.valueOf(j), this, this.f1726O_0002);
            this.f4223O_0015 = true;
            this.f1726O_0002.close();
        } catch (Exception e) {
            ((p_0034.O_0005) f4220O_0016).O_0014(e);
            try {
                this.f1726O_0002.close();
            } catch (Exception e2) {
                ((p_0034.O_0005) f4220O_0016).O_0014(e2);
            }
        }
        synchronized (this) {
            notifyAll();
        }
    }

    @Override // org.eclipse.jetty.client.O_0002
    public final void O_0010(O_0016 o_0016) {
        synchronized (this) {
            super.O_0010(o_0016);
            this.f4223O_0015 = true;
            notifyAll();
        }
    }

    @Override // org.eclipse.jetty.client.O_0002
    public final boolean O_0007(O_0016 o_0016) {
        boolean zO_0007 = super.O_0007(o_0016);
        if (zO_0007) {
            synchronized (this) {
                notifyAll();
            }
        }
        return zO_0007;
    }
}
