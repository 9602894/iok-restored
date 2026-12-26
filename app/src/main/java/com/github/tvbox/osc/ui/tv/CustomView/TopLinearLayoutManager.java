package com.github.tvbox.osc.ui.tv.CustomView;

import android.content.Context;
import android.util.AttributeSet;
import p_0044.O_0010;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class TopLinearLayoutManager extends LinearLayoutManager {
    public TopLinearLayoutManager(Context context) {
        super(context);
    }

    public TopLinearLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
    }

    public TopLinearLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        O_0010 o_0010 = new O_0010(this, recyclerView.getContext());
        o_0010.setTargetPosition(i);
        startSmoothScroll(o_0010);
    }
}
