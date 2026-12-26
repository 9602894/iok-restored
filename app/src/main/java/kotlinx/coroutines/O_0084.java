package kotlinx.coroutines;

import androidx.activity.contextaware.ContextAwareKt$withContextAvailable$2$1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0084 implements O_0044, Function1 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ContextAwareKt$withContextAvailable$2$1 f4105O_0001;

    public O_0084(ContextAwareKt$withContextAvailable$2$1 contextAwareKt$withContextAvailable$2$1) {
        this.f4105O_0001 = contextAwareKt$withContextAvailable$2$1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f4105O_0001.invoke((Throwable) obj);
        return p_0048.O_0013.f1681O_0001;
    }

    public final String toString() {
        return "InvokeOnCancel[@" + O_0026.O_0003(this) + ']';
    }
}
