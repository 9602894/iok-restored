package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0025 extends O_0022 {
    private static final long serialVersionUID = 0;
    private final Object reference;

    public O_0025(Object obj) {
        this.reference = obj;
    }

    @Override // com.google.common.base.O_0022
    public Set<Object> asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // com.google.common.base.O_0022
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof O_0025) {
            return this.reference.equals(((O_0025) obj).reference);
        }
        return false;
    }

    @Override // com.google.common.base.O_0022
    public Object get() {
        return this.reference;
    }

    @Override // com.google.common.base.O_0022
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.O_0022
    public boolean isPresent() {
        return true;
    }

    @Override // com.google.common.base.O_0022
    public Object or(Object obj) {
        org.eclipse.jetty.util.O_0007.O_0010(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override // com.google.common.base.O_0022
    public Object orNull() {
        return this.reference;
    }

    @Override // com.google.common.base.O_0022
    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }

    @Override // com.google.common.base.O_0022
    public <V> O_0022 transform(O_0004 o_0004) {
        Object objApply = o_0004.apply(this.reference);
        org.eclipse.jetty.util.O_0007.O_0010(objApply, "the Function passed to Optional.transform() must not return null.");
        return new O_0025(objApply);
    }

    @Override // com.google.common.base.O_0022
    public O_0022 or(O_0022 o_0022) {
        o_0022.getClass();
        return this;
    }

    @Override // com.google.common.base.O_0022
    public Object or(O_0026 o_0026) {
        o_0026.getClass();
        return this.reference;
    }
}
