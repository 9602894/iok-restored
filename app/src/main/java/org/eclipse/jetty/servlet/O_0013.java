package org.eclipse.jetty.servlet;

import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 implements p_0065.O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Stack f4438O_0001 = new Stack();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0004 f4439O_0002;

    public O_0013(O_0004 o_0004) {
        this.f4439O_0002 = o_0004;
    }

    @Override // p_0065.O_0009
    public final void destroy() {
        synchronized (this) {
            while (this.f4438O_0001.size() > 0) {
                try {
                    ((p_0065.O_0009) this.f4438O_0001.pop()).destroy();
                } catch (Exception e) {
                    ((p_0034.O_0005) O_0004.f4440O_0016).O_0016(e);
                }
            }
        }
    }

    @Override // p_0065.O_0009
    public final void init(p_0065.O_0008 o_0008) {
        synchronized (this) {
            if (this.f4438O_0001.size() == 0) {
                try {
                    p_0065.O_0009 o_0009O_0021 = this.f4439O_0002.O_0021();
                    o_0009O_0021.init(o_0008);
                    this.f4438O_0001.push(o_0009O_0021);
                } catch (p_0065.O_0007 e) {
                    try { throw e; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                } catch (Exception e2) {
                    try { throw new p_0065.O_0007(e2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
        }
    }

    @Override // p_0065.O_0009
    public final void service(p_0065.O_0014 o_0014, p_0065.O_0004 o_0004) {
        p_0065.O_0009 o_0009O_0021;
        synchronized (this) {
            if (this.f4438O_0001.size() > 0) {
                o_0009O_0021 = (p_0065.O_0009) this.f4438O_0001.pop();
            } else {
                try {
                    try {
                        o_0009O_0021 = this.f4439O_0002.O_0021();
                        o_0009O_0021.init(this.f4439O_0002.f4444O_0013);
                    } catch (p_0065.O_0007 e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    try { throw new p_0065.O_0007(e2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
        }
        try {
            o_0009O_0021.service(o_0014, o_0004);
            synchronized (this) {
                this.f4438O_0001.push(o_0009O_0021);
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f4438O_0001.push(o_0009O_0021);
                throw th;
            }
        }
    }
}
