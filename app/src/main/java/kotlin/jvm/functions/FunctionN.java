package kotlin.jvm.functions;

import p_0048.O_0001;
import kotlin.jvm.internal.FunctionBase;

/* JADX INFO: loaded from: classes2.dex */
public interface FunctionN<R> extends O_0001, FunctionBase<R> {
    @Override // kotlin.jvm.internal.FunctionBase
    int getArity();

    R invoke(Object... objArr);
}
