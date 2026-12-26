package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class O_0029 implements O_0026 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final androidx.media3.exoplayer.analytics.O_0031 f3380O_0006 = new androidx.media3.exoplayer.analytics.O_0031(1);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3381O_0001 = new Object();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public volatile O_0026 f3382O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f3383O_0003;

    public O_0029(O_0026 o_0026) {
        this.f3382O_0002 = o_0026;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        O_0026 o_0026 = this.f3382O_0002;
        androidx.media3.exoplayer.analytics.O_0031 o_0031 = f3380O_0006;
        if (o_0026 != o_0031) {
            synchronized (this.f3381O_0001) {
                try {
                    if (this.f3382O_0002 != o_0031) {
                        Object obj = this.f3382O_0002.get();
                        this.f3383O_0003 = obj;
                        this.f3382O_0002 = o_0031;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f3383O_0003;
    }

    public final String toString() {
        Object obj = this.f3382O_0002;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f3380O_0006) {
            obj = "<supplier that returned " + this.f3383O_0003 + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
