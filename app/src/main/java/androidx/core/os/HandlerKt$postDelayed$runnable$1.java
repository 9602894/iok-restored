package androidx.core.os;

import p_0048.O_0013;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final /* synthetic */ Function0<O_0013> $action;

    public HandlerKt$postDelayed$runnable$1(Function0<O_0013> function0) {
        this.$action = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
