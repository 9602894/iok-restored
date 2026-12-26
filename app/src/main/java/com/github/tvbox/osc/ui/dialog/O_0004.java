package com.github.tvbox.osc.ui.dialog;

import androidx.lifecycle.Observer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 implements Observer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3046O_0001;

    public O_0004(O_0015 o_0015) {
        this.f3046O_0001 = o_0015;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        p_0037.O_0025 o_0025 = this.f3046O_0001.f3094O_0038;
        ArrayList arrayList = o_0025.f1145O_0001;
        arrayList.clear();
        arrayList.addAll((ArrayList) obj);
        o_0025.notifyDataSetChanged();
    }
}
