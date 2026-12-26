package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0031 extends RuntimeException {
    private String name;

    public O_0031(String str, String str2) {
        super(p_0008.O_0001.O_0030(str, ",", str2));
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public O_0031(String str, Throwable th) {
        super(str, th);
    }

    public O_0031(Throwable th) {
        super(th);
    }
}
