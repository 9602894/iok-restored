package org.seamless.swing.logging;

import javax.swing.ImageIcon;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends O_0018 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0017 f4518O_0001;

    public O_0008(O_0017 o_0017) {
        this.f4518O_0001 = o_0017;
    }

    @Override // org.seamless.swing.logging.O_0018
    public final ImageIcon getDebugIcon() {
        return this.f4518O_0001.getDebugIcon();
    }

    @Override // org.seamless.swing.logging.O_0018
    public final ImageIcon getInfoIcon() {
        return this.f4518O_0001.getInfoIcon();
    }

    @Override // org.seamless.swing.logging.O_0018
    public final ImageIcon getTraceIcon() {
        return this.f4518O_0001.getTraceIcon();
    }

    @Override // org.seamless.swing.logging.O_0018
    public final ImageIcon getWarnErrorIcon() {
        return this.f4518O_0001.getWarnErrorIcon();
    }
}
