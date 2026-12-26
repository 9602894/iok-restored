package com.github.tvbox.osc.ui.dialog;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3045O_0001;

    public O_0013(O_0015 o_0015) {
        this.f3045O_0001 = o_0015;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        this.f3045O_0001.O_0008();
    }
}
