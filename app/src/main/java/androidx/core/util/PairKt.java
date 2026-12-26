package androidx.core.util;

import p_0048.O_0005;
import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public final class PairKt {
    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(Pair<F, S> pair) {
        return pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(Pair<F, S> pair) {
        return pair.second;
    }

    public static final <F, S> android.util.Pair<F, S> toAndroidPair(O_0005 o_0005) {
        return new android.util.Pair<>((F) o_0005.getFirst(), (S) o_0005.getSecond());
    }

    public static final <F, S> Pair<F, S> toAndroidXPair(O_0005 o_0005) {
        return new Pair<>((F) o_0005.getFirst(), (S) o_0005.getSecond());
    }

    public static final <F, S> O_0005 toKotlinPair(Pair<F, S> pair) {
        return new O_0005(pair.first, pair.second);
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> F component1(android.util.Pair<F, S> pair) {
        return (F) pair.first;
    }

    @SuppressLint({"UnknownNullness"})
    public static final <F, S> S component2(android.util.Pair<F, S> pair) {
        return (S) pair.second;
    }

    public static final <F, S> O_0005 toKotlinPair(android.util.Pair<F, S> pair) {
        return new O_0005(pair.first, pair.second);
    }
}
