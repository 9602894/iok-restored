package com.lzy.okgo.request.base;

import p_0074.O_0008;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends ForwardingSink {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0008 f3789O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0006 f3790O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0002(O_0006 o_0006, BufferedSink bufferedSink) {
        super(bufferedSink);
        this.f3790O_0002 = o_0006;
        O_0008 o_0008 = new O_0008();
        this.f3789O_0001 = o_0008;
        o_0008.totalSize = o_0006.contentLength();
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer buffer, long j) {
        try { super.write(buffer, j); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        O_0008.changeProgress(this.f3789O_0001, j, new p_0042.O_0001(this, 9));
    }
}
