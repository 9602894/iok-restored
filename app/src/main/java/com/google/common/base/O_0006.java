package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0006 implements O_0021 {
    public abstract boolean O_0001(char c);

    @Override // com.google.common.base.O_0021
    public final boolean apply(Object obj) {
        return O_0001(((Character) obj).charValue());
    }
}
