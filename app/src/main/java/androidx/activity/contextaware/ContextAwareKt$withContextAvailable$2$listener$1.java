package androidx.activity.contextaware;

import p_0047.O_0001;
import p_0048.O_0010;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0007;
import kotlinx.coroutines.O_0006;
import kotlinx.coroutines.O_0005;

/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt$withContextAvailable$2$listener$1<R> implements OnContextAvailableListener {
    final /* synthetic */ O_0006 $co;
    final /* synthetic */ Function1<Context, R> $onContextAvailable;

    public ContextAwareKt$withContextAvailable$2$listener$1(O_0006 o_0006, Function1<Context, R> function1) {
        this.$co = o_0006;
        this.$onContextAvailable = function1;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objM1constructorimpl;
        O_0007.O_0005(context, "context");
        O_0006 o_0006 = this.$co;
        try {
            objM1constructorimpl = O_0010.m1constructorimpl(this.$onContextAvailable.invoke(context));
        } catch (Throwable th) {
            objM1constructorimpl = O_0010.m1constructorimpl(O_0001.O_0006(th));
        }
        ((O_0005) o_0006).resumeWith(objM1constructorimpl);
    }
}
