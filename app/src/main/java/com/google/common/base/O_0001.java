package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends O_0022 {
    static final O_0001 INSTANCE = new O_0001();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> O_0022 withType() {
        return INSTANCE;
    }

    @Override // com.google.common.base.O_0022
    public Set<Object> asSet() {
        return Collections.emptySet();
    }

    @Override // com.google.common.base.O_0022
    public boolean equals(@CheckForNull Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.O_0022
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.O_0022
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.O_0022
    public boolean isPresent() {
        return false;
    }

    @Override // com.google.common.base.O_0022
    public Object or(Object obj) {
        org.eclipse.jetty.util.O_0007.O_0010(obj, "use Optional.orNull() instead of Optional.or(null)");
        return obj;
    }

    @Override // com.google.common.base.O_0022
    @CheckForNull
    public Object orNull() {
        return null;
    }

    @Override // com.google.common.base.O_0022
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.O_0022
    public <V> O_0022 transform(O_0004 o_0004) {
        o_0004.getClass();
        return O_0022.absent();
    }

    @Override // com.google.common.base.O_0022
    public Object or(O_0026 o_0026) {
        Object obj = o_0026.get();
        org.eclipse.jetty.util.O_0007.O_0010(obj, "use Optional.orNull() instead of a Supplier that returns null");
        return obj;
    }

    @Override // com.google.common.base.O_0022
    public O_0022 or(O_0022 o_0022) {
        o_0022.getClass();
        return o_0022;
    }
}
