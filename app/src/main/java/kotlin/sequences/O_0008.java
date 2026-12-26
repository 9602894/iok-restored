package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends O_0010 implements Iterator, kotlin.coroutines.O_0008, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f4036O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f4037O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Iterator f4038O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public kotlin.coroutines.O_0008 f4039O_0006;

    @Override // kotlin.sequences.O_0010
    public final kotlin.coroutines.intrinsics.O_0001 O_0001(Object obj, p_0081.O_0010 o_0010) {
        this.f4037O_0002 = obj;
        this.f4036O_0001 = 3;
        this.f4039O_0006 = o_0010;
        return kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
    }

    public final RuntimeException O_0002() {
        int i = this.f4036O_0001;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f4036O_0001);
    }

    @Override // kotlin.coroutines.O_0008
    public final kotlin.coroutines.O_0004 getContext() {
        return kotlin.coroutines.O_0011.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.f4036O_0001;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw O_0002();
                }
                Iterator it = this.f4038O_0003;
                kotlin.jvm.internal.O_0007.O_0002(it);
                if (it.hasNext()) {
                    this.f4036O_0001 = 2;
                    return true;
                }
                this.f4038O_0003 = null;
            }
            this.f4036O_0001 = 5;
            kotlin.coroutines.O_0008 o_0008 = this.f4039O_0006;
            kotlin.jvm.internal.O_0007.O_0002(o_0008);
            this.f4039O_0006 = null;
            try { o_0008.resumeWith(p_0048.O_0010.m1constructorimpl(p_0048.O_0013.f1681O_0001)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f4036O_0001;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.f4036O_0001 = 1;
            Iterator it = this.f4038O_0003;
            kotlin.jvm.internal.O_0007.O_0002(it);
            return it.next();
        }
        if (i != 3) {
            throw O_0002();
        }
        this.f4036O_0001 = 0;
        Object obj = this.f4037O_0002;
        this.f4037O_0002 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.O_0008
    public final void resumeWith(Object obj) throws Throwable {
        p_0047.O_0001.O_0029(obj);
        this.f4036O_0001 = 4;
    }
}
