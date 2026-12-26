package p_0081;

import kotlin.coroutines.O_0004;
import kotlin.coroutines.O_0011;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0008 extends O_0001 {
    public O_0008(kotlin.coroutines.O_0008 o_0008) {
        super(o_0008);
        if (o_0008 != null && o_0008.getContext() != O_0011.INSTANCE) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p_0081.O_0001, kotlin.coroutines.O_0008
    public O_0004 getContext() {
        return O_0011.INSTANCE;
    }
}
