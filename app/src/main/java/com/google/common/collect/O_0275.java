package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0275 extends ClassCastException {
    private static final long serialVersionUID = 0;
    final Object value;

    public O_0275(Object obj) {
        super("Cannot compare value: " + obj);
        this.value = obj;
    }
}
