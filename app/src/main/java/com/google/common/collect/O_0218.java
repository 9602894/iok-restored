package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0218 extends O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3628O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f3629O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0109 f3630O_0003;

    public O_0218(O_0109 o_0109, Object obj, Object obj2) {
        this.f3630O_0003 = o_0109;
        this.f3628O_0001 = obj;
        this.f3629O_0002 = obj2;
    }

    @Override // com.google.common.collect.O_0040, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f3628O_0001.equals(entry.getKey()) && this.f3629O_0002.equals(entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3628O_0001;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f3629O_0002;
    }

    @Override // com.google.common.collect.O_0040, java.util.Map.Entry
    public final int hashCode() {
        return this.f3628O_0001.hashCode() ^ this.f3629O_0002.hashCode();
    }

    @Override // com.google.common.collect.O_0040, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.f3630O_0003.put(this.f3628O_0001, obj);
        this.f3629O_0002 = obj;
        return objPut;
    }
}
