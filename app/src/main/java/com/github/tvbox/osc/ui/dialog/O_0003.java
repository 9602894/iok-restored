package com.github.tvbox.osc.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Window;
import androidx.core.content.ContextCompat;
import com.player.ku9pz.R;
import xyz.doikki.videoplayer.util.CutoutUtil;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;

/* JADX INFO: loaded from: classes.dex */
public class O_0003 extends Dialog {
    public O_0003(Context arg0, int arg1) {
        super(arg0, arg1);
    }

    public O_0003(LivePlayActivity arg0, int arg1) {
        super(arg0, arg1);
    }

    public O_0003(Context context) {
        super(context, R.style.CustomDialogStyle);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CutoutUtil.adaptCutoutAboveAndroidP((Dialog) this, true);
        super.onCreate(bundle);
    }

    @Override // android.app.Dialog
    public final void show() {
        getWindow().setFlags(8, 8);
        super.show();
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
        int i = systemUiVisibility | 6405;
        if (p_0023.O_0018.O_0004().O_0007() == 0) {
            i = systemUiVisibility | 6919;
        }
        getWindow().getDecorView().setSystemUiVisibility(i);
        getWindow().clearFlags(8);
        Window window = getWindow();
        if (window != null) {
            GradientDrawable gradientDrawable = p_0023.O_0002.f1357O_0014;
            if (gradientDrawable == null) {
                gradientDrawable = (GradientDrawable) ContextCompat.getDrawable(getContext(), R.drawable.shape_dialog_drawable);
            }
            window.setBackgroundDrawable(gradientDrawable.getConstantState().newDrawable().mutate());
        }
    }
}
