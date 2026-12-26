package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0014 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4064O_0003 = AtomicIntegerFieldUpdater.newUpdater(O_0009.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public O_0009(O_0005 o_0005, Throwable th, boolean z) {
        super(th, z);
        this._resumed = 0;
    }
}
