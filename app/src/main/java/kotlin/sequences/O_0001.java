package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final AtomicReference f4024O_0001;

    public O_0001(O_0012 o_0012) {
        this.f4024O_0001 = new AtomicReference(o_0012);
    }

    @Override // kotlin.sequences.O_0009
    public final Iterator iterator() {
        O_0009 o_0009 = (O_0009) this.f4024O_0001.getAndSet(null);
        if (o_0009 != null) {
            return o_0009.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
