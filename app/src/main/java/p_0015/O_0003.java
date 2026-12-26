package p_0015;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends WeakReference {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0029 f217O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f218O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0035 f219O_0003;

    public O_0003(O_0029 o_0029, O_0030 o_0030, ReferenceQueue referenceQueue) {
        super(o_0030, referenceQueue);
        p_0032.O_0010.O_0003(o_0029, "Argument must not be null");
        this.f217O_0001 = o_0029;
        boolean z = o_0030.f360O_0001;
        this.f219O_0003 = null;
        this.f218O_0002 = z;
    }
}
