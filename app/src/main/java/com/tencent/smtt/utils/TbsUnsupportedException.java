package com.tencent.smtt.utils;

/* JADX INFO: loaded from: classes2.dex */
// Formerly com.tencent.smtt.utils.a.a; a package and a class both named "a"
// cannot coexist in Java, so this was moved/renamed.
public class TbsUnsupportedException extends UnsupportedOperationException {
    public TbsUnsupportedException() {
        super("Current TBS SDK doesn't support");
    }
}
