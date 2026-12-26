package com.google.common.base;

import java.io.Serializable;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0022 implements Serializable {
    private static final long serialVersionUID = 0;

    public static <T> O_0022 absent() {
        return O_0001.withType();
    }

    public static <T> O_0022 fromNullable(@CheckForNull T t) {
        return t == null ? absent() : new O_0025(t);
    }

    public static <T> O_0022 of(T t) {
        t.getClass();
        return new O_0025(t);
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends O_0022> iterable) {
        iterable.getClass();
        return new p_0015.O_0026(iterable, 1);
    }

    public abstract Set<Object> asSet();

    public abstract boolean equals(@CheckForNull Object obj);

    public abstract Object get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract O_0022 or(O_0022 o_0022);

    public abstract Object or(O_0026 o_0026);

    public abstract Object or(Object obj);

    @CheckForNull
    public abstract Object orNull();

    public abstract String toString();

    public abstract <V> O_0022 transform(O_0004 o_0004);
}
