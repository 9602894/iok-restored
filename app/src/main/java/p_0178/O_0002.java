package p_0178;

import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1705O_0001;
    private volatile /* synthetic */ Object _state;

    public O_0002(Object obj) {
        this._state = obj;
    }

    public final void O_0001(Object obj) {
        int i;
        if (obj == null) {
            obj = p_0230.O_0001.f1706O_0001;
        }
        synchronized (this) {
            if (O_0007.O_0001(this._state, obj)) {
                return;
            }
            this._state = obj;
            int i2 = this.f1705O_0001;
            if ((i2 & 1) != 0) {
                this.f1705O_0001 = i2 + 2;
                return;
            }
            int i3 = i2 + 1;
            this.f1705O_0001 = i3;
            while (true) {
                synchronized (this) {
                    i = this.f1705O_0001;
                    if (i == i3) {
                        this.f1705O_0001 = i3 + 1;
                        return;
                    }
                }
                i3 = i;
            }
        }
    }
}
