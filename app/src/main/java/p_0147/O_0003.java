package p_0147;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.O_0004;
import kotlin.jvm.internal.O_0007;
import kotlinx.coroutines.O_0018;
import kotlinx.coroutines.O_0021;
import kotlinx.coroutines.O_0030;
import kotlinx.coroutines.O_0043;
import kotlinx.coroutines.O_0051;
import kotlinx.coroutines.O_0042;
import kotlinx.coroutines.internal.O_0012;
import kotlinx.coroutines.scheduling.O_0009;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends O_0018 implements O_0030 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Handler f1701O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f1702O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final boolean f1703O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0003 f1704O_0006;
    private volatile O_0003 _immediate;

    public O_0003(Handler handler, String str, boolean z) {
        this.f1701O_0001 = handler;
        this.f1702O_0002 = str;
        this.f1703O_0003 = z;
        this._immediate = z ? this : null;
        O_0003 o_0003 = this._immediate;
        if (o_0003 == null) {
            o_0003 = new O_0003(handler, str, true);
            this._immediate = o_0003;
        }
        this.f1704O_0006 = o_0003;
    }

    @Override // kotlinx.coroutines.O_0018
    public final void dispatch(O_0004 o_0004, Runnable runnable) {
        if (this.f1701O_0001.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        O_0051 o_0051 = (O_0051) o_0004.get(O_0021.f4079O_0002);
        if (o_0051 != null) {
            ((O_0042) o_0051).O_0006(cancellationException);
        }
        O_0043.f4097O_0002.dispatch(o_0004, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof O_0003) && ((O_0003) obj).f1701O_0001 == this.f1701O_0001;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1701O_0001);
    }

    @Override // kotlinx.coroutines.O_0018
    public final boolean isDispatchNeeded(O_0004 o_0004) {
        return (this.f1703O_0003 && O_0007.O_0001(Looper.myLooper(), this.f1701O_0001.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.O_0018
    public O_0018 limitedParallelism(int i) {
        kotlinx.coroutines.internal.O_0001.O_0001(i);
        return this;
    }

    @Override // kotlinx.coroutines.O_0018
    public final String toString() {
        O_0003 o_0003;
        String str;
        O_0009 o_0009 = O_0043.f4096O_0001;
        O_0003 o_00032 = O_0012.f4152O_0001;
        if (this == o_00032) {
            str = "Dispatchers.Main";
        } else {
            try {
                o_0003 = o_00032.f1704O_0006;
            } catch (UnsupportedOperationException unused) {
                o_0003 = null;
            }
            str = this == o_0003 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f1702O_0002;
        if (string == null) {
            string = this.f1701O_0001.toString();
        }
        return this.f1703O_0003 ? p_0008.O_0001.O_0012(string, ".immediate") : string;
    }

    public O_0003(Handler handler) {
        this(handler, null, false);
    }
}
