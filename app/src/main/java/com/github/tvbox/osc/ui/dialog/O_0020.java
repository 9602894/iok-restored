package com.github.tvbox.osc.ui.dialog;

import android.content.Context;
import android.view.View;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0020 extends O_0003 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3124O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public com.github.tvbox.osc.base.O_0001 f3125O_0002;

    public /* synthetic */ O_0020(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3124O_0001) {
            case 0:
                int id = view.getId();
                LivePlayActivity livePlayActivity = (LivePlayActivity) this.f3125O_0002;
                if (id == R.id.ok) {
                    if (livePlayActivity != null) {
                        livePlayActivity.finish();
                    }
                    System.exit(0);
                } else if (id == R.id.showSet) {
                    if (!livePlayActivity.O_0017()) {
                        p_0023.O_0011.O_0016(2, "竖屏模式不允许此操作");
                    } else {
                        LivePlayActivity.O_0082.O_0018(1);
                        dismiss();
                    }
                }
                break;
            default:
                if (view.getId() != R.id.cancel) {
                    ((LoginActivity) this.f3125O_0002).O_0014();
                } else {
                    dismiss();
                }
                break;
        }
    }

    public /* synthetic */ O_0020(Context context, int i) {
        super(context, i);
    }
}
