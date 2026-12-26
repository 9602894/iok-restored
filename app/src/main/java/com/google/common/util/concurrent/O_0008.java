package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends p_0050.O_0003 {
    @Override // p_0050.O_0003
    public final boolean O_0002(O_0016 o_0016, O_0006 o_0006, O_0006 o_00062) {
        synchronized (o_0016) {
            try {
                if (o_0016.f3760O_0002 != o_0006) {
                    return false;
                }
                o_0016.f3760O_0002 = o_00062;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0050.O_0003
    public final boolean O_0003(O_0016 o_0016, Object obj, Object obj2) {
        synchronized (o_0016) {
            try {
                if (o_0016.f3759O_0001 != obj) {
                    return false;
                }
                o_0016.f3759O_0001 = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0050.O_0003
    public final boolean O_0006(O_0016 o_0016, O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        synchronized (o_0016) {
            try {
                if (o_0016.f3761O_0003 != o_0015) {
                    return false;
                }
                o_0016.f3761O_0003 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0050.O_0003
    public final O_0006 O_0012(O_0016 o_0016) {
        O_0006 o_0006;
        O_0006 o_00062 = O_0006.f3735O_0006;
        synchronized (o_0016) {
            o_0006 = o_0016.f3760O_0002;
            if (o_0006 != o_00062) {
                o_0016.f3760O_0002 = o_00062;
            }
        }
        return o_0006;
    }

    @Override // p_0050.O_0003
    public final O_0015 O_0014(O_0016 o_0016) {
        O_0015 o_0015;
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = O_0015.f3752O_0003;
        synchronized (o_0016) {
            o_0015 = o_0016.f3761O_0003;
            if (o_0015 != o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
                o_0016.f3761O_0003 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
            }
        }
        return o_0015;
    }

    @Override // p_0050.O_0003
    public final void O_0017(O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        o_0015.f3754O_0002 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
    }

    @Override // p_0050.O_0003
    public final void O_0022(O_0015 o_0015, Thread thread) {
        o_0015.f3753O_0001 = thread;
    }
}
