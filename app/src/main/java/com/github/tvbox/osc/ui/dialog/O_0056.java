package com.github.tvbox.osc.ui.dialog;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final class O_0056 extends O_0003 implements View.OnClickListener {
    public O_0056(LivePlayActivity arg0) {
        super(arg0);
    }


    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static String f3316O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static String f3317O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public static String f3318O_0022;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f3319O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3320O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f3321O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f3322O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ProgressBar f3323O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f3324O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f3325O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f3326O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public String f3327O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public TextView f3328O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public TextView f3329O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public FrameLayout f3330O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public TextView f3331O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public p_0015.O_0001 f3332O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public p_0060.O_0008 f3333O_0015;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.cancel) {
            dismiss();
            return;
        }
        new Thread(this.f3332O_0011).start();
        this.f3330O_0013.setVisibility(0);
        this.f3328O_0012.setVisibility(8);
        this.f3329O_0014.setVisibility(8);
    }
}
