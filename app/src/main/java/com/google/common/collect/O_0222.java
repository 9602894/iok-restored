package com.google.common.collect;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0222 extends O_0058 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient O_0121 f3559O_0003;

    public O_0222(O_0121 o_0121) {
        this.f3559O_0003 = o_0121;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f3559O_0003.containsEntry(entry.getKey(), entry.getValue());
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f3559O_0003.size();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.O_0058, com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return this.f3559O_0003.m736entryIterator();
    }
}
