package org.eclipse.jetty.servlet;

import p_0065.O_0015;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends O_0015 {
    final /* synthetic */ O_0004 this$0;
    final /* synthetic */ Throwable val$e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0014(O_0004 o_0004, String str, int i, Throwable th) {
        super(str, i);
        this.this$0 = o_0004;
        this.val$e = th;
        initCause(th);
    }
}
