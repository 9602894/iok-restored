package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class O_0006 implements Iterator, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f4003O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4004O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f4005O_0003;

    public O_0006(Object[] array) {
        kotlin.jvm.internal.O_0007.O_0005(array, "array");
        this.f4005O_0003 = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4003O_0001) {
            case 0:
                return this.f4004O_0002 < ((O_0008) this.f4005O_0003).size();
            default:
                return this.f4004O_0002 < ((Object[]) this.f4005O_0003).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4003O_0001) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.f4004O_0002;
                this.f4004O_0002 = i + 1;
                return ((O_0008) this.f4005O_0003).get(i);
            default:
                try {
                    Object[] objArr = (Object[]) this.f4005O_0003;
                    int i2 = this.f4004O_0002;
                    this.f4004O_0002 = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f4004O_0002--;
                    throw new NoSuchElementException(e.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4003O_0001) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public O_0006(O_0008 o_0008) {
        this.f4005O_0003 = o_0008;
    }
}
