package androidx.lifecycle;

import p_0048.O_0013;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class Transformations$switchMap$2$onChanged$1 extends O_0012 implements Function1 {
    final /* synthetic */ MediatorLiveData $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$2$onChanged$1(MediatorLiveData mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }


    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m45invoke(Object obj) {
        this.$result.setValue(obj);
    }
}
