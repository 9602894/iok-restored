package com.github.tvbox.osc.ui.activity;

import p_0023.O_0011;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import com.github.tvbox.osc.base.O_0001;
import com.github.tvbox.osc.ui.dialog.O_0016;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public class CrashActivity extends O_0001 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public long f2956O_0003 = 0;

    @Override // com.github.tvbox.osc.base.O_0001
    public final int O_0010() {
        return R.layout.activity_crash;
    }

    @Override // com.github.tvbox.osc.base.O_0001
    public final void init() {
        if (!isTaskRoot()) {
            finish();
            return;
        }
        O_0016 o_0016 = new O_0016(this);
        o_0016.setContentView(R.layout.dialog_crash);
        o_0016.setCanceledOnTouchOutside(false);
        TextView textView = (TextView) o_0016.findViewById(R.id.Crash_title);
        TextView textView2 = (TextView) o_0016.findViewById(R.id.Crash_text);
        TextView textView3 = (TextView) o_0016.findViewById(R.id.CrashHint);
        TextView textView4 = (TextView) o_0016.findViewById(R.id.exit);
        textView.setText("Crash日志");
        textView3.setText("——请截图或长按复制内容并反馈——");
        String str = p_0023.O_0001.f1326O_0002;
        textView2.setText(p_0075.O_0001.O_0002(p_0071.O_0001.f890O_0002 + "/errorLog.txt"));
        textView4.setText("退出程序");
        textView4.setOnClickListener(o_0016);
        textView2.setOnLongClickListener(o_0016);
        o_0016.show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (System.currentTimeMillis() - this.f2956O_0003 < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            super.onBackPressed();
            System.exit(0);
        } else {
            this.f2956O_0003 = System.currentTimeMillis();
            O_0011.O_0016(2, "再按一次返回键退出程序");
        }
    }

    @Override // com.github.tvbox.osc.base.O_0001, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        O_0012(true, getWindow().getDecorView());
    }
}
