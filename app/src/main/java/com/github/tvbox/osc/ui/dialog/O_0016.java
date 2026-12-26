package com.github.tvbox.osc.ui.dialog;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Process;
import android.view.View;
import android.widget.TextView;
import com.player.ku9pz.R;
import com.github.tvbox.osc.ui.activity.CrashActivity;

/* JADX INFO: loaded from: classes.dex */
public final class O_0016 extends O_0003 implements View.OnClickListener, View.OnLongClickListener {
    public O_0016(CrashActivity arg0) {
        super(arg0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (view.getId() != R.id.Crash_text) {
            return true;
        }
        ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((TextView) view).getText().toString()));
        p_0023.O_0011.O_0016(0, "Crash日志已复制到剪贴板");
        return true;
    }
}
