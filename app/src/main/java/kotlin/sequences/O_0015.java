package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 implements Iterator, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Iterator f4043O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0006 f4044O_0002;

    public O_0015(O_0006 o_0006) {
        this.f4044O_0002 = o_0006;
        this.f4043O_0001 = ((O_0009) o_0006.f4031O_0002).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4043O_0001.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.O_0012] */
    @Override // java.util.Iterator
    public final Object next() {
        return ((kotlin.jvm.functions.Function1) this.f4044O_0002.f4032O_0003).invoke(this.f4043O_0001.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
