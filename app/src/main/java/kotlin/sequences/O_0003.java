package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 implements Iterator, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Iterator f4026O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4027O_0002 = -1;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f4028O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0006 f4029O_0006;

    public O_0003(O_0006 o_0006) {
        this.f4029O_0006 = o_0006;
        this.f4026O_0001 = new O_0015((O_0006) o_0006.f4031O_0002);
    }

    public final void O_0001() {
        Object next;
        do {
            Iterator it = this.f4026O_0001;
            if (!it.hasNext()) {
                this.f4027O_0002 = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((O_0011) this.f4029O_0006.f4032O_0003).invoke(next)).booleanValue());
        this.f4028O_0003 = next;
        this.f4027O_0002 = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4027O_0002 == -1) {
            O_0001();
        }
        return this.f4027O_0002 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4027O_0002 == -1) {
            O_0001();
        }
        if (this.f4027O_0002 == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f4028O_0003;
        this.f4028O_0003 = null;
        this.f4027O_0002 = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
