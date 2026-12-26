package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class O_0014 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4072O_0002 = AtomicIntegerFieldUpdater.newUpdater(O_0014.class, "_handled");

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Throwable f4073O_0001;
    private volatile /* synthetic */ int _handled;

    public O_0014(Throwable th, boolean z) {
        this.f4073O_0001 = th;
        this._handled = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f4073O_0001 + ']';
    }
}
