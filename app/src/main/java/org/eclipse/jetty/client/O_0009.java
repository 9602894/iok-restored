package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 extends O_0016 {
    private final org.eclipse.jetty.http.O_0012 _responseFields;
    private volatile int _responseStatus;

    public O_0009(boolean z) {
        this._responseFields = z ? new org.eclipse.jetty.http.O_0012() : null;
    }

    public synchronized org.eclipse.jetty.http.O_0012 getResponseFields() {
        if (getStatus() < 6) {
            throw new IllegalStateException("Headers not completely received yet");
        }
        return this._responseFields;
    }

    public synchronized int getResponseStatus() {
        if (getStatus() < 5) {
            throw new IllegalStateException("Response not received yet");
        }
        return this._responseStatus;
    }

    @Override // org.eclipse.jetty.client.O_0016
    public synchronized void onResponseHeader(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        org.eclipse.jetty.http.O_0012 o_0012 = this._responseFields;
        if (o_0012 != null) {
            o_0012.O_0001(o_0008, ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0022());
        }
    }

    @Override // org.eclipse.jetty.client.O_0016
    public synchronized void onResponseStatus(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        this._responseStatus = i;
    }
}
