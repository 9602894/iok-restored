package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 implements O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0016 f4256O_0001;

    public O_0015(O_0016 o_0016) {
        this.f4256O_0001 = o_0016;
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0001() {
        O_0016 o_0016 = this.f4256O_0001;
        try {
            o_0016.onExpire();
        } finally {
            o_0016.O_0002();
        }
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0002(Exception exc) {
        O_0016 o_0016 = this.f4256O_0001;
        try {
            o_0016.onConnectionFailed(exc);
        } finally {
            o_0016.O_0002();
        }
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0003() {
        this.f4256O_0001.onRequestCommitted();
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0006() {
        try {
            this.f4256O_0001.onResponseComplete();
            synchronized (this.f4256O_0001) {
                try {
                    O_0016 o_0016 = this.f4256O_0001;
                    o_0016._onResponseCompleteDone = true;
                    boolean z = o_0016._onDone | o_0016._onRequestCompleteDone;
                    o_0016._onDone = z;
                    if (z) {
                        o_0016.disassociate();
                    }
                    this.f4256O_0001.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            synchronized (this.f4256O_0001) {
                try {
                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = this.f4256O_0001;
                    o00000OOoOOO00O00o0ooooooooO000ooooO0001._onResponseCompleteDone = true;
                    boolean z2 = o00000OOoOOO00O00o0ooooooooO000ooooO0001._onDone | o00000OOoOOO00O00o0ooooooooO000ooooO0001._onRequestCompleteDone;
                    o00000OOoOOO00O00o0ooooooooO000ooooO0001._onDone = z2;
                    if (z2) {
                        o00000OOoOOO00O00o0ooooooooO000ooooO0001.disassociate();
                    }
                    this.f4256O_0001.notifyAll();
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0005(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        this.f4256O_0001.onResponseHeader(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0009(Throwable th) {
        O_0016 o_0016 = this.f4256O_0001;
        try {
            o_0016.onException(th);
        } finally {
            o_0016.O_0002();
        }
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0008(p_0024.O_0001 o_0001) {
        this.f4256O_0001.onResponseContent(o_0001);
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0010() {
        this.f4256O_0001.onResponseHeaderComplete();
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0012() {
        try {
            this.f4256O_0001.onRequestComplete();
            synchronized (this.f4256O_0001) {
                try {
                    O_0016 o_0016 = this.f4256O_0001;
                    o_0016._onRequestCompleteDone = true;
                    boolean z = o_0016._onDone | o_0016._onResponseCompleteDone;
                    o_0016._onDone = z;
                    if (z) {
                        o_0016.disassociate();
                    }
                    this.f4256O_0001.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            synchronized (this.f4256O_0001) {
                try {
                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = this.f4256O_0001;
                    o00000OOoOOO00O00o0ooooooooO000ooooO0001._onRequestCompleteDone = true;
                    boolean z2 = o00000OOoOOO00O00o0ooooooooO000ooooO0001._onDone | o00000OOoOOO00O00o0ooooooooO000ooooO0001._onResponseCompleteDone;
                    o00000OOoOOO00O00o0ooooooooO000ooooO0001._onDone = z2;
                    if (z2) {
                        o00000OOoOOO00O00o0ooooooooO000ooooO0001.disassociate();
                    }
                    this.f4256O_0001.notifyAll();
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // org.eclipse.jetty.client.O_0004
    public final void O_0014(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        this.f4256O_0001.onResponseStatus(o_0008, i, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }
}
