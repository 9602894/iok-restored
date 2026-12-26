package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0045 extends O_0007 {
    public final boolean O_0015(O_0032 o_0032) {
        O_0003 o_0003;
        o_0032.getClass();
        Object obj = this.f3759O_0001;
        if (obj == null) {
            if (o_0032.isDone()) {
                if (!O_0016.f3757O_0009.O_0003(this, null, O_0016.O_0010(o_0032))) {
                    return false;
                }
                O_0016.O_0005(this, false);
            } else {
                O_0009 o_0009 = new O_0009(this, o_0032);
                if (O_0016.f3757O_0009.O_0003(this, null, o_0009)) {
                    try {
                        o_0032.addListener(o_0009, O_0040.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            o_0003 = new O_0003(th);
                        } catch (Error | Exception unused) {
                            o_0003 = O_0003.f3733O_0002;
                        }
                        O_0016.f3757O_0009.O_0003(this, o_0009, o_0003);
                    }
                } else {
                    obj = this.f3759O_0001;
                }
            }
            return true;
        }
        if (!(obj instanceof O_0001)) {
            return false;
        }
        o_0032.cancel(((O_0001) obj).f3731O_0001);
        return false;
    }
}
