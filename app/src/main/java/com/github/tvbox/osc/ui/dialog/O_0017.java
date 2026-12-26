package com.github.tvbox.osc.ui.dialog;

import android.view.View;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 extends O_0003 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f3112O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final LivePlayActivity f3113O_0002;

    public O_0017(int i, LivePlayActivity livePlayActivity, String str) {
        super(livePlayActivity, R.style.CustomDialogStyleDim);
        setContentView(R.layout.dialog_delete);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(R.id.title);
        ((TextView) findViewById(R.id.mes)).setText(str);
        TextView textView2 = (TextView) findViewById(R.id.ok);
        TextView textView3 = (TextView) findViewById(R.id.cancel);
        textView.setText("删除提示 !");
        textView2.setText("确定");
        textView3.setText("取消");
        this.f3112O_0001 = i;
        this.f3113O_0002 = livePlayActivity;
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.cancel) {
            dismiss();
        } else {
            p_0047.O_0001.O_0014(new p_0007.O_0003(this, 12));
        }
    }
}
