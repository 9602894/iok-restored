package androidx.lifecycle;

import p_0048.O_0013;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: Add missing generic type declarations: [Y] */
/* JADX INFO: loaded from: classes.dex */
public final class Transformations$switchMap$1$onChanged$1<Y> extends O_0012 implements Function1<Y, O_0013> {
    final /* synthetic */ MediatorLiveData<Y> $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$1$onChanged$1(MediatorLiveData<Y> mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final O_0013 invoke(Y y) {
        this.$result.setValue(y);
                return O_0013.f1681O_0001;
        }
}
