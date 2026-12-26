package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0134;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0047 implements O_0134, p_0044.O_0009 {
    public O_0047(O_0060 arg0) {
        this.f3305O_0001 = arg0;
    }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0060 f3305O_0001;

    @Override // p_0044.O_0009
    public void O_0001(int i) {
        O_0060 o_0060 = this.f3305O_0001;
        o_0060.f3307O_0001.post(new p_0037.O_0013(o_0060, i, 12));
    }
}
