package com.github.tvbox.osc.ui.dialog;

import android.os.Handler;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3040O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0015 f3041O_0002;

    public /* synthetic */ O_0010(O_0015 o_0015, int i) {
        this.f3040O_0001 = i;
        this.f3041O_0002 = o_0015;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3040O_0001) {
            case 0:
                O_0015 o_0015 = this.f3041O_0002;
                PopupWindow popupWindow = o_0015.f3089O_0025;
                if (popupWindow != null && popupWindow.isShowing()) {
                    o_0015.f3089O_0025.dismiss();
                    break;
                }
                break;
            case 1:
                O_0015.O_0002(this.f3041O_0002, O_0015.f3056O_0037);
                break;
            case 2:
                this.f3041O_0002.O_0017(O_0015.f3056O_0037, O_0015.f3057O_0044);
                break;
            case 3:
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f3041O_0002;
                if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3085O_0018.getVisibility() == 0) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3085O_0018.setVisibility(8);
                }
                break;
            case 4:
                if (!p_0023.O_0018.O_0004().O_0022()) {
                    this.f3041O_0002.O_0011(O_0015.f3056O_0037, O_0015.f3057O_0044, O_0015.f3058O_0023);
                }
                break;
            default:
                int i = O_0015.f3051O_0063;
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = this.f3041O_0002;
                if (i != 1) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3098O_0032.removeCallbacks(this);
                    int i2 = O_0015.f3051O_0063;
                    if (i2 == 3) {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0009(O_0015.f3059O_0056, O_0015.f3060O_0089, O_0015.f3056O_0037, O_0015.f3057O_0044, O_0015.f3058O_0023);
                    } else if (i2 == 4) {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0019(O_0015.f3055O_0060);
                    }
                } else {
                    long j = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3104O_0045 + 100;
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3104O_0045 = j;
                    Handler handler = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3098O_0032;
                    if (j > 800) {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0015(O_0015.f3058O_0023);
                        handler.removeCallbacks(this);
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3104O_0045 = 0L;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0008();
                    } else if (!o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3105O_0086) {
                        O_0015.O_0001(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02, O_0015.f3058O_0023);
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f3104O_0045 = 0L;
                        handler.removeCallbacks(this);
                    } else {
                        handler.postDelayed(this, 100L);
                    }
                }
                break;
        }
    }
}
