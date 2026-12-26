package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 implements Iterator, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object f4033O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4034O_0002 = -2;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0006 f4035O_0003;

    public O_0005(O_0006 o_0006) {
        this.f4035O_0003 = o_0006;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    public final void O_0001() {
        Object objInvoke;
        int i = this.f4034O_0002;
        O_0006 o_0006 = this.f4035O_0003;
        if (i == -2) {
            objInvoke = ((O_0013) o_0006.f4031O_0002).invoke();
        } else {
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) o_0006.f4032O_0003;
            Object obj = this.f4033O_0001;
            kotlin.jvm.internal.O_0007.O_0002(obj);
            objInvoke = r0.invoke(obj);
        }
        this.f4033O_0001 = objInvoke;
        this.f4034O_0002 = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4034O_0002 < 0) {
            O_0001();
        }
        return this.f4034O_0002 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4034O_0002 < 0) {
            O_0001();
        }
        if (this.f4034O_0002 == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f4033O_0001;
        kotlin.jvm.internal.O_0007.O_0003(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f4034O_0002 = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
