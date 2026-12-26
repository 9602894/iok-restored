package kotlin.coroutines;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0016;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 implements O_0004, Serializable {
    private final O_0012 element;
    private final O_0004 left;

    public O_0009(O_0004 left, O_0012 element) {
        kotlin.jvm.internal.O_0007.O_0005(left, "left");
        kotlin.jvm.internal.O_0007.O_0005(element, "element");
        this.left = left;
        this.element = element;
    }

    private final Object writeReplace() {
        int iO_0001 = O_0001();
        O_0004[] o_0004Arr = new O_0004[iO_0001];
        O_0016 o_0016 = new O_0016();
        fold(p_0048.O_0013.f1681O_0001, new O_0005(o_0004Arr, o_0016));
        if (o_0016.element == iO_0001) {
            return new O_0003(o_0004Arr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int O_0001() {
        int i = 2;
        O_0009 o_0009 = this;
        while (true) {
            O_0004 o_0004 = o_0009.left;
            o_0009 = o_0004 instanceof O_0009 ? (O_0009) o_0004 : null;
            if (o_0009 == null) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        boolean zO_0001;
        if (this != obj) {
            if (!(obj instanceof O_0009)) {
                return false;
            }
            O_0009 o_0009 = (O_0009) obj;
            if (o_0009.O_0001() != O_0001()) {
                return false;
            }
            O_0009 o_00092 = this;
            while (true) {
                O_0012 o_0012 = o_00092.element;
                if (!kotlin.jvm.internal.O_0007.O_0001(o_0009.get(o_0012.getKey()), o_0012)) {
                    zO_0001 = false;
                    break;
                }
                O_0004 o_0004 = o_00092.left;
                if (!(o_0004 instanceof O_0009)) {
                    kotlin.jvm.internal.O_0007.O_0003(o_0004, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    O_0012 o_00122 = (O_0012) o_0004;
                    zO_0001 = kotlin.jvm.internal.O_0007.O_0001(o_0009.get(o_00122.getKey()), o_00122);
                    break;
                }
                o_00092 = (O_0009) o_0004;
            }
            if (!zO_0001) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.coroutines.O_0004
    public <R> R fold(R r, Function2<? super R, ? super O_0012, ? extends R> operation) {
        kotlin.jvm.internal.O_0007.O_0005(operation, "operation");
        return operation.invoke(this.left.fold(r, operation), this.element);
    }

    @Override // kotlin.coroutines.O_0004
    public <E extends O_0012> E get(O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        O_0009 o_0009 = this;
        while (true) {
            E e = (E) o_0009.element.get(key);
            if (e != null) {
                return e;
            }
            O_0004 o_0004 = o_0009.left;
            if (!(o_0004 instanceof O_0009)) {
                return (E) o_0004.get(key);
            }
            o_0009 = (O_0009) o_0004;
        }
    }

    public int hashCode() {
        return this.element.hashCode() + this.left.hashCode();
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 minusKey(O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        O_0004 o_0004MinusKey = this.left.minusKey(key);
        if (o_0004MinusKey == this.left) {
            return this;
        }
        return o_0004MinusKey == O_0011.INSTANCE ? this.element : new O_0009(o_0004MinusKey, this.element);
    }

    @Override // kotlin.coroutines.O_0004
    public O_0004 plus(O_0004 context) {
        kotlin.jvm.internal.O_0007.O_0005(context, "context");
        return context == O_0011.INSTANCE ? this : (O_0004) context.fold(this, O_0013.INSTANCE);
    }

    public String toString() {
        return "[" + ((String) fold("", O_0006.INSTANCE)) + ']';
    }
}
