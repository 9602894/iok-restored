package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0137;
import android.view.View;
import android.widget.TextView;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;

/* JADX INFO: loaded from: classes.dex */
public final class O_0044 extends O_0003 implements View.OnClickListener {
    public O_0044(LivePlayActivity arg0, int arg1) {
        super(arg0, arg1);
    }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0137 f3311O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public TextView f3312O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public CustomRecyclerView f3313O_0003;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.backup) {
            p_0047.O_0001.O_0014(new p_0007.O_0003(this, 14));
        }
    }
}
