package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0181 extends O_0125 {
    static final O_0181 EMPTY;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final transient int f3680O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient O_0224 f3681O_0009;
    final transient O_0079 contents;

    static {
        O_0079 o_0079 = new O_0079();
        o_0079.O_0008(3);
        EMPTY = new O_0181(o_0079);
    }

    public O_0181(O_0079 o_0079) {
        this.contents = o_0079;
        long jO_0005 = 0;
        for (int i = 0; i < o_0079.f3650O_0003; i++) {
            jO_0005 += (long) o_0079.O_0005(i);
        }
        this.f3680O_0005 = com.bumptech.glide.O_0003.O_0016(jO_0005);
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0098
    public int count(@CheckForNull Object obj) {
        return this.contents.O_0006(obj);
    }

    @Override // com.google.common.collect.O_0125
    public O_0097 getEntry(int i) {
        O_0079 o_0079 = this.contents;
        org.eclipse.jetty.util.O_0007.O_0008(i, o_0079.f3650O_0003);
        return new O_0270(o_0079, i);
    }

    @Override // com.google.common.collect.O_0062
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f3680O_0005;
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0062
    public Object writeReplace() {
        return new O_0339(this);
    }

    @Override // com.google.common.collect.O_0125, com.google.common.collect.O_0098
    public O_0058 elementSet() {
        O_0224 o_0224 = this.f3681O_0009;
        if (o_0224 != null) {
            return o_0224;
        }
        O_0224 o_02242 = new O_0224(this, null);
        this.f3681O_0009 = o_02242;
        return o_02242;
    }
}
