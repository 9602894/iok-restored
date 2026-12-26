package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f4030O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f4031O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f4032O_0003;

    public O_0006(O_0006 o_0006, O_0011 predicate) {
        kotlin.jvm.internal.O_0007.O_0005(predicate, "predicate");
        this.f4031O_0002 = o_0006;
        this.f4032O_0003 = predicate;
    }

    @Override // kotlin.sequences.O_0009
    public final Iterator iterator() {
        switch (this.f4030O_0001) {
            case 0:
                return new O_0003(this);
            case 1:
                return new O_0005(this);
            default:
                return new O_0015(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public O_0006(O_0009 o_0009, Function1 transformer) {
        kotlin.jvm.internal.O_0007.O_0005(transformer, "transformer");
        this.f4031O_0002 = o_0009;
        this.f4032O_0003 = (kotlin.jvm.internal.O_0012) transformer;
    }

    public O_0006(O_0013 o_0013, Function1 getNextValue) {
        kotlin.jvm.internal.O_0007.O_0005(getNextValue, "getNextValue");
        this.f4031O_0002 = o_0013;
        this.f4032O_0003 = getNextValue;
    }
}
