package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class Transformations$sam$androidx_lifecycle_Observer$0 implements Observer, kotlin.jvm.internal.O_0009 {
    private final /* synthetic */ Function1 function;

    public Transformations$sam$androidx_lifecycle_Observer$0(Function1 function) {
        O_0007.O_0005(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.O_0009)) {
            return O_0007.O_0001(getFunctionDelegate(), ((kotlin.jvm.internal.O_0009) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.O_0009
    public final p_0048.O_0001 getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
