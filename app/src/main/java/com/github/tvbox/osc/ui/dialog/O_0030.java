package com.github.tvbox.osc.ui.dialog;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0029 f3153O_0001 = new O_0029(this);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0041 f3154O_0002;

    public O_0030(O_0041 o_0041) {
        this.f3154O_0002 = o_0041;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        O_0041 o_0041 = this.f3154O_0002;
        String str = (String) this.f3153O_0001.get(o_0041.f3162O_0009.getText().toString());
        if (str == null) {
            str = "XML";
        }
        o_0041.f3162O_0009.setText(str);
    }
}
