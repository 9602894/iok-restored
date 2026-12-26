package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 implements kotlin.coroutines.O_0014 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final kotlin.jvm.internal.O_0012 f4076O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final kotlin.coroutines.O_0014 f4077O_0002;

    /* JADX WARN: Multi-variable type inference failed */
    public O_0022(kotlin.coroutines.O_0014 baseKey, Function1 safeCast) {
        kotlin.jvm.internal.O_0007.O_0005(baseKey, "baseKey");
        kotlin.jvm.internal.O_0007.O_0005(safeCast, "safeCast");
        this.f4076O_0001 = (kotlin.jvm.internal.O_0012) safeCast;
        this.f4077O_0002 = baseKey instanceof O_0022 ? ((O_0022) baseKey).f4077O_0002 : baseKey;
    }
}
