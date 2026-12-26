package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0276 extends O_0288 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final Object element;

    public O_0276(Object obj, int i) {
        this.element = obj;
        this.count = i;
        O_0039.O_0009(i, "count");
    }

    @Override // com.google.common.collect.O_0097
    public final int getCount() {
        return this.count;
    }

    @Override // com.google.common.collect.O_0097
    public final Object getElement() {
        return this.element;
    }

    @CheckForNull
    public O_0276 nextInBucket() {
        return null;
    }
}
