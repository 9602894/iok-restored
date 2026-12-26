package p_0015;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0038.O_0010 f324O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Executor f325O_0002;

    public O_0040(p_0038.O_0010 o_0010, Executor executor) {
        this.f324O_0001 = o_0010;
        this.f325O_0002 = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O_0040) {
            return this.f324O_0001.equals(((O_0040) obj).f324O_0001);
        }
        return false;
    }

    public final int hashCode() {
        return this.f324O_0001.hashCode();
    }
}
