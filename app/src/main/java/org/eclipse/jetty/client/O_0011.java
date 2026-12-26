package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 extends p_0102.O_0009 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0013 f4254O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0016 f4255O_0009;

    public O_0011(O_0016 o_0016, O_0013 o_0013) {
        this.f4255O_0009 = o_0016;
        this.f4254O_0005 = o_0013;
    }

    @Override // p_0102.O_0009
    public final void O_0002() {
        this.f4255O_0009.expire(this.f4254O_0005);
    }
}
