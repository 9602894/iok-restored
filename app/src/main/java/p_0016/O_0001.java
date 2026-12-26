package p_0016;

import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import p_0018.O_0041;
import p_0032.O_0016;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 implements O_0019, p_0100.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f406O_0001;

    public /* synthetic */ O_0001(Object obj) {
        this.f406O_0001 = obj;
    }

    public static void O_0003(Runnable runnable) {
        p_0064.O_0001.f1615O_0001.f1616O_0001.post(runnable);
    }

    public void O_0002(O_0007 o_0007) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f406O_0001;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(o_0007);
        }
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        return new p_0018.O_0003((O_0041) this.f406O_0001, 2);
    }

    public O_0001() {
        char[] cArr = O_0016.f831O_0001;
        this.f406O_0001 = new ArrayDeque(20);
    }
}
