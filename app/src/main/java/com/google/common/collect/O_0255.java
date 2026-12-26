package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0255 extends O_0233 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f3631O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0255(Iterator it, int i) {
        super(it);
        this.f3631O_0002 = i;
    }

    @Override // com.google.common.collect.O_0233
    public final Object O_0001(Object obj) {
        switch (this.f3631O_0002) {
            case 0:
                return ((Map.Entry) obj).getValue();
            default:
                return new O_0331((Map.Entry) obj);
        }
    }
}
