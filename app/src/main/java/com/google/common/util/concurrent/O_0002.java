package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends Throwable {
    public O_0002(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
