package org.eclipse.jetty.http;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0025 implements Map.Entry {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f4401O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f4402O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f4403O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient String f4404O_0006;

    public O_0025(String str, Object obj) {
        this.f4401O_0001 = str;
        this.f4402O_0002 = obj;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4401O_0001;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4402O_0002;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        if (this.f4404O_0006 == null) {
            this.f4404O_0006 = ((Object) this.f4401O_0001) + "=" + this.f4402O_0002;
        }
        return this.f4404O_0006;
    }
}
