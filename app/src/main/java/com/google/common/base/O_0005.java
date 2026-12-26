package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final char f3367O_0001;

    public O_0005(char c) {
        this.f3367O_0001 = c;
    }

    @Override // com.google.common.base.O_0006
    public final boolean O_0001(char c) {
        return c == this.f3367O_0001;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c = this.f3367O_0001;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        sb.append(String.copyValueOf(cArr));
        sb.append("')");
        return sb.toString();
    }
}
