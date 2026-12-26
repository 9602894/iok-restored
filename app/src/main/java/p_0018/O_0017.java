package p_0018;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 extends p_0032.O_0013 {
    public O_0017(long arg0) { super(arg0); }

    @Override // p_0032.O_0013
    public final void O_0003(Object obj, Object obj2) {
        O_0022 o_0022 = (O_0022) obj;
        o_0022.getClass();
        ArrayDeque arrayDeque = O_0022.f510O_0002;
        synchronized (arrayDeque) {
            arrayDeque.offer(o_0022);
        }
    }
}
