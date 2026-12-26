package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0004 {
    <R> R fold(R initial, Function2<? super R, ? super O_0012, ? extends R> operation);

    <E extends O_0012> E get(O_0014 o_0014);

    O_0004 minusKey(O_0014 o_0014);

    O_0004 plus(O_0004 o_0004);
}
