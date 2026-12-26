package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0151 extends O_0128 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0079 f3541O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3542O_0002 = false;

    public O_0151(int i) {
        this.f3541O_0001 = new O_0079(i);
    }

    @Override // com.google.common.collect.O_0128
    public final O_0128 O_0001(Object obj) {
        O_0006(1, obj);
        return this;
    }

    public final void O_0006(int i, Object obj) {
        Objects.requireNonNull(this.f3541O_0001);
        if (i == 0) {
            return;
        }
        if (this.f3542O_0002) {
            O_0079 o_0079 = this.f3541O_0001;
            O_0079 o_00792 = new O_0079();
            o_00792.O_0008(o_0079.f3650O_0003);
            for (int iO_0003 = o_0079.O_0003(); iO_0003 != -1; iO_0003 = o_0079.O_0012(iO_0003)) {
                org.eclipse.jetty.util.O_0007.O_0008(iO_0003, o_0079.f3650O_0003);
                o_00792.O_0013(o_0079.O_0005(iO_0003), o_0079.f3648O_0001[iO_0003]);
            }
            this.f3541O_0001 = o_00792;
        }
        this.f3542O_0002 = false;
        obj.getClass();
        O_0079 o_00793 = this.f3541O_0001;
        o_00793.O_0013(o_00793.O_0006(obj) + i, obj);
    }

    @Override // com.google.common.collect.O_0128
    /* JADX INFO: renamed from: O_0005, reason: merged with bridge method [inline-methods] */
    public final O_0125 O_0002() {
        Objects.requireNonNull(this.f3541O_0001);
        if (this.f3541O_0001.f3650O_0003 == 0) {
            return O_0125.of();
        }
        this.f3542O_0002 = true;
        return new O_0181(this.f3541O_0001);
    }
}
