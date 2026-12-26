package kotlinx.coroutines;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0063 implements O_0057 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0060 f4113O_0001;
    private volatile /* synthetic */ Object _rootCause;
    private volatile /* synthetic */ int _isCompleting = 0;
    private volatile /* synthetic */ Object _exceptionsHolder = null;

    public O_0063(O_0060 o_0060, Throwable th) {
        this.f4113O_0001 = o_0060;
        this._rootCause = th;
    }

    public final void O_0001(Throwable th) {
        Throwable th2 = (Throwable) this._rootCause;
        if (th2 == null) {
            this._rootCause = th;
            return;
        }
        if (th == th2) {
            return;
        }
        Object obj = this._exceptionsHolder;
        if (obj == null) {
            this._exceptionsHolder = th;
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        this._exceptionsHolder = arrayList;
    }

    @Override // kotlinx.coroutines.O_0057
    public final O_0060 O_0002() {
        return this.f4113O_0001;
    }

    public final Throwable O_0003() {
        return (Throwable) this._rootCause;
    }

    public final boolean O_0006() {
        return ((Throwable) this._rootCause) != null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean O_0005() {
        return this._isCompleting;
    }

    public final boolean O_0009() {
        return this._exceptionsHolder == O_0026.f4088O_0009;
    }

    public final ArrayList O_0008(Throwable th) {
        ArrayList arrayList;
        Object obj = this._exceptionsHolder;
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable th2 = (Throwable) this._rootCause;
        if (th2 != null) {
            arrayList.add(0, th2);
        }
        if (th != null && !th.equals(th2)) {
            arrayList.add(th);
        }
        this._exceptionsHolder = O_0026.f4088O_0009;
        return arrayList;
    }

    public final void O_0010() {
        this._isCompleting = 1;
    }

    @Override // kotlinx.coroutines.O_0057
    public final boolean isActive() {
        return ((Throwable) this._rootCause) == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public final String toString() {
        return "Finishing[cancelling=" + O_0006() + ", completing=" + ((boolean) this._isCompleting) + ", rootCause=" + ((Throwable) this._rootCause) + ", exceptions=" + this._exceptionsHolder + ", list=" + this.f4113O_0001 + ']';
    }
}
