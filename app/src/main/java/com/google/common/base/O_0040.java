package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0040 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0080.O_0010 f3377O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f3376O_0001 = O_0009.f3368O_0001;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f3378O_0003 = Integer.MAX_VALUE;

    public O_0040(p_0080.O_0010 o_0010) {
        this.f3377O_0002 = o_0010;
    }

    public final List O_0001(CharSequence charSequence) {
        charSequence.getClass();
        p_0080.O_0010 o_0010 = this.f3377O_0002;
        o_0010.getClass();
        O_0031 o_0031 = new O_0031(o_0010, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (o_0031.hasNext()) {
            arrayList.add((String) o_0031.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
