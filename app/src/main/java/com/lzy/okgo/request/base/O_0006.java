package com.lzy.okgo.request.base;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends RequestBody {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public RequestBody f3791O_0001;

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        try {
            return this.f3791O_0001.contentLength();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f3791O_0001.contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        BufferedSink bufferedSinkBuffer = Okio.buffer(new O_0002(this, bufferedSink));
        this.f3791O_0001.writeTo(bufferedSinkBuffer);
        try { bufferedSinkBuffer.flush(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
