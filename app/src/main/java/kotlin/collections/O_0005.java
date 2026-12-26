package kotlin.collections;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0006 implements ListIterator {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0008 f4006O_0006;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0005(O_0008 o_0008, int i) {
        super(o_0008);
        this.f4006O_0006 = o_0008;
        O_0003 o_0003 = O_0008.Companion;
        int size = o_0008.size();
        o_0003.getClass();
        O_0003.O_0002(i, size);
        this.f4004O_0002 = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4004O_0002 > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4004O_0002;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f4004O_0002 - 1;
        this.f4004O_0002 = i;
        return this.f4006O_0006.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4004O_0002 - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
