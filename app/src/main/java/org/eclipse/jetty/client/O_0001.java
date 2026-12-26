package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends p_0102.O_0009 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0002 f4204O_0005;

    public O_0001(O_0002 o_0002) {
        this.f4204O_0005 = o_0002;
    }

    @Override // p_0102.O_0009
    public final void O_0002() {
        O_0002 o_0002 = this.f4204O_0005;
        if (o_0002.f4213O_0014.compareAndSet(true, false)) {
            o_0002.f4206O_0006.O_0005(o_0002);
        }
    }
}
