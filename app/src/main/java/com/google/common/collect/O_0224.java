package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0224 extends O_0190 {
    final /* synthetic */ O_0181 this$0;

    public O_0224(O_0181 o_0181, Object o_0356) {
        this.this$0 = o_0181;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.this$0.contains(obj);
    }

    @Override // com.google.common.collect.O_0190
    public Object get(int i) {
        O_0079 o_0079 = this.this$0.contents;
        org.eclipse.jetty.util.O_0007.O_0008(i, o_0079.f3650O_0003);
        return o_0079.f3648O_0001[i];
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.contents.f3650O_0003;
    }

    @Override // com.google.common.collect.O_0190, com.google.common.collect.O_0058, com.google.common.collect.O_0062
    public Object writeReplace() {
        return super.writeReplace();
    }
}
