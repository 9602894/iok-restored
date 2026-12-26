package org.eclipse.jetty.util;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0016 implements Map.Entry {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0017 f4490O_0001;

    public O_0016(O_0017 o_0017) {
        this.f4490O_0001 = o_0017;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4490O_0001._nullValue;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        O_0017 o_0017 = this.f4490O_0001;
        Object obj2 = o_0017._nullValue;
        o_0017._nullValue = obj;
        return obj2;
    }

    public final String toString() {
        return "[:null=" + this.f4490O_0001._nullValue + "]";
    }
}
