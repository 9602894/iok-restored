package androidx.core.util;

import androidx.core.content.O_0006;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0003 {
    public static Predicate O_0001(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new O_0001(predicate, predicate2, 1);
    }

    public static Predicate O_0002(Predicate predicate) {
        return new O_0002(predicate, 1);
    }

    public static Predicate O_0003(Predicate predicate, Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new O_0001(predicate, predicate2, 0);
    }

    public static /* synthetic */ boolean O_0006(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) && predicate2.test(obj);
    }

    public static /* synthetic */ boolean O_0005(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    public static /* synthetic */ boolean O_0009(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) || predicate2.test(obj);
    }

    public static Predicate O_0008(Object obj) {
        return obj == null ? new O_0006(11) : new O_0002(obj, 0);
    }

    public static /* synthetic */ boolean O_0010(Object obj) {
        return obj == null;
    }

    public static Predicate O_0012(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }
}
