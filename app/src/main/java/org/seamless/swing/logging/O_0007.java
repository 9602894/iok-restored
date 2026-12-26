package org.seamless.swing.logging;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0022 f4519O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0017 f4520O_0002;

    public O_0007(O_0017 o_0017, O_0022 o_0022) {
        this.f4520O_0002 = o_0017;
        this.f4519O_0001 = o_0022;
    }

    @Override // java.lang.Runnable
    public final void run() {
        O_0017 o_0017 = this.f4520O_0002;
        o_0017.logTableModel.O_0005(this.f4519O_0001);
        if (o_0017.logTableModel.O_0006()) {
            return;
        }
        o_0017.logTable.scrollRectToVisible(o_0017.logTable.getCellRect(o_0017.logTableModel.O_0002() - 1, 0, true));
    }
}
