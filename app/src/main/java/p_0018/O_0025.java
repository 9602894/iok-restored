package p_0018;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0025 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0029 f516O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0050.O_0001 f517O_0002;

    public O_0025(p_0035.O_0006 o_0006) {
        O_0029 o_0029 = new O_0029(o_0006);
        this.f517O_0002 = new p_0050.O_0001(4);
        this.f516O_0001 = o_0029;
    }

    public final synchronized ArrayList O_0001(Class cls) {
        return this.f516O_0001.O_0006(cls);
    }
}
