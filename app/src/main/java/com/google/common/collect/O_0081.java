package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0081 extends O_0121 {
    public O_0081(O_0049 arg0, int arg1, Object arg2) { super(arg0, arg1, (java.util.Comparator<Object>) arg2); }

    static final O_0081 INSTANCE = new O_0081(O_0049.of(), 0, null);
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.O_0112, com.google.common.collect.O_0029, com.google.common.collect.O_0088
    public O_0049 asMap() {
        return super.asMap();
    }
}
