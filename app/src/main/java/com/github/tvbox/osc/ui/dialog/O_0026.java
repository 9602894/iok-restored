package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0105;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.warkiz.widget.IndicatorSeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class O_0026 extends O_0003 implements p_0067.O_0005, View.OnKeyListener {
    public O_0026(LivePlayActivity arg0) {
        super(arg0);
    }


    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public static int f3134O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static boolean f3135O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public static int f3136O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static int f3137O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static int f3138O_0017;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f3139O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public IndicatorSeekBar f3140O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public IndicatorSeekBar f3141O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public IndicatorSeekBar f3142O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public TextView f3143O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public TextView f3144O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public TextView f3145O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public CustomRecyclerView f3146O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public p_0037.O_0003 f3147O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public CustomRecyclerView f3148O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0105 f3149O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public TextView[] f3150O_0013;

    @Override // p_0067.O_0005
    public final void O_0001(IndicatorSeekBar indicatorSeekBar) {
        if (indicatorSeekBar.getId() == R.id.textSizeSeekBar || indicatorSeekBar.getId() == R.id.listWidthSeekBar) {
            return;
        }
        indicatorSeekBar.getId();
    }

    @Override // p_0067.O_0005
    public final void O_0002(IndicatorSeekBar indicatorSeekBar) {
        if (indicatorSeekBar.getId() == R.id.textSizeSeekBar) {
            p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
            int progress = indicatorSeekBar.getProgress();
            o_0018O_0004.getClass();
            p_0023.O_0018.O_0045(progress);
            this.f3140O_0002.setProgress(indicatorSeekBar.getProgress());
            this.f3143O_0005.setText(indicatorSeekBar.getProgress() + "");
            return;
        }
        if (indicatorSeekBar.getId() == R.id.listWidthSeekBar) {
            p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
            int progress2 = indicatorSeekBar.getProgress();
            o_0018O_00042.getClass();
            p_0023.O_0018.O_0061(progress2);
            this.f3141O_0003.setProgress(indicatorSeekBar.getProgress());
            this.f3144O_0009.setText(indicatorSeekBar.getProgress() + "");
            LivePlayActivity.f2958O_0069.O_0021();
            LivePlayActivity.O_0082.O_0017();
            LivePlayActivity.O_0082.f3294O_0016.O_0002();
            return;
        }
        if (indicatorSeekBar.getId() == R.id.bottomWidthSeekBar) {
            p_0023.O_0018 o_0018O_00043 = p_0023.O_0018.O_0004();
            int progress3 = indicatorSeekBar.getProgress();
            o_0018O_00043.getClass();
            p_0023.O_0018.O_0050(progress3);
            this.f3142O_0006.setProgress(indicatorSeekBar.getProgress());
            this.f3145O_0008.setText(indicatorSeekBar.getProgress() + "");
            this.f3139O_0001.O_0029();
        }
    }

    @Override // p_0067.O_0005
    public final void O_0006(p_0067.O_0009 o_0009) {
        if (o_0009.f1669O_0003) {
            IndicatorSeekBar indicatorSeekBar = o_0009.f1667O_0001;
            if (indicatorSeekBar.getId() == R.id.textSizeSeekBar) {
                this.f3143O_0005.setText(indicatorSeekBar.getProgress() + "");
                return;
            }
            if (indicatorSeekBar.getId() == R.id.listWidthSeekBar) {
                this.f3144O_0009.setText(indicatorSeekBar.getProgress() + "");
                return;
            }
            if (indicatorSeekBar.getId() == R.id.bottomWidthSeekBar) {
                this.f3145O_0008.setText(indicatorSeekBar.getProgress() + "");
            }
        }
    }

    public final void O_0009(int i, boolean z) {
        if (z) {
            p_0023.O_0018.O_0004().getClass();
            Hawk.put("主题切换", Integer.valueOf(i));
        } else {
            p_0023.O_0018.O_0004().getClass();
            Hawk.put("背景色系", Integer.valueOf(i));
        }
        this.f3139O_0001.O_0040();
        O_0015.f3063O_0069 = true;
    }

    public final void O_0008(int i) {
        int i2 = 0;
        while (true) {
            TextView[] textViewArr = this.f3150O_0013;
            if (i2 >= textViewArr.length) {
                return;
            }
            if (i2 == i) {
                textViewArr[i2].setTextColor(this.f3139O_0001.O_0007());
            } else {
                textViewArr[i2].setTextColor(-1);
            }
            i2++;
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        int i2;
        int i3;
        int action = keyEvent.getAction();
        IndicatorSeekBar indicatorSeekBar = this.f3142O_0006;
        IndicatorSeekBar indicatorSeekBar2 = this.f3141O_0003;
        IndicatorSeekBar indicatorSeekBar3 = this.f3140O_0002;
        if (action != 0) {
            if (keyEvent.getAction() != 1 || !f3135O_0011) {
                return false;
            }
            if (i != 21 && i != 22) {
                return false;
            }
            f3135O_0011 = false;
            f3134O_0004 = 0;
            int i4 = f3136O_0015;
            if (i4 == 2) {
                p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
                int progress = indicatorSeekBar3.getProgress();
                o_0018O_0004.getClass();
                p_0023.O_0018.O_0045(progress);
                return false;
            }
            if (i4 == 3) {
                p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
                int progress2 = indicatorSeekBar2.getProgress();
                o_0018O_00042.getClass();
                p_0023.O_0018.O_0061(progress2);
                return false;
            }
            if (i4 != 4) {
                return false;
            }
            p_0023.O_0018 o_0018O_00043 = p_0023.O_0018.O_0004();
            int progress3 = indicatorSeekBar.getProgress();
            o_0018O_00043.getClass();
            p_0023.O_0018.O_0050(progress3);
            return false;
        }
        if (i == 23 || i == 66) {
            int i5 = f3136O_0015;
            if (i5 == 0) {
                O_0009(f3138O_0017, true);
                return false;
            }
            if (i5 != 1) {
                return false;
            }
            O_0009(f3137O_0016, false);
            return false;
        }
        O_0105 o_0105 = this.f3149O_0014;
        p_0037.O_0003 o_0003 = this.f3147O_0007;
        if (i == 19) {
            int i6 = f3136O_0015 - 1;
            f3136O_0015 = i6;
            if (i6 < 0) {
                f3136O_0015 = 0;
            }
            O_0008(f3136O_0015);
            int i7 = f3136O_0015;
            if (i7 == 0) {
                o_0105.notifyItemChanged(f3138O_0017, 0);
                o_0003.notifyItemChanged(f3137O_0016, 0);
                return false;
            }
            if (i7 != 1) {
                return false;
            }
            o_0003.notifyItemChanged(f3137O_0016, 0);
            return false;
        }
        if (i == 20) {
            int i8 = f3136O_0015 + 1;
            f3136O_0015 = i8;
            if (i8 > this.f3150O_0013.length - 1) {
                f3136O_0015 = 4;
            }
            O_0008(f3136O_0015);
            int i9 = f3136O_0015;
            if (i9 == 1) {
                o_0105.notifyItemChanged(f3138O_0017, 0);
                o_0003.notifyItemChanged(f3137O_0016, 0);
                return false;
            }
            if (i9 != 2) {
                return false;
            }
            o_0003.notifyItemChanged(f3137O_0016, 0);
            return false;
        }
        TextView textView = this.f3145O_0008;
        TextView textView2 = this.f3144O_0009;
        TextView textView3 = this.f3143O_0005;
        CustomRecyclerView customRecyclerView = this.f3146O_0010;
        CustomRecyclerView customRecyclerView2 = this.f3148O_0012;
        if (i == 21) {
            f3135O_0011 = true;
            f3134O_0004--;
            int i10 = f3136O_0015;
            if (i10 == 0) {
                int i11 = f3138O_0017;
                if (i11 > 0) {
                    f3138O_0017 = i11 - 1;
                    o_0105.notifyItemChanged(i11, 0);
                    customRecyclerView2.O_0002(f3138O_0017);
                } else {
                    f3138O_0017 = o_0105.getItemCount() - 1;
                    o_0105.notifyItemChanged(0, 0);
                    customRecyclerView2.O_0006(f3138O_0017);
                }
                o_0105.notifyItemChanged(f3138O_0017, 0);
                return false;
            }
            if (i10 == 1) {
                int i12 = f3137O_0016;
                if (i12 > 0) {
                    f3137O_0016 = i12 - 1;
                    o_0003.notifyItemChanged(i12, 0);
                    customRecyclerView.O_0002(f3137O_0016);
                } else {
                    f3137O_0016 = o_0003.getItemCount() - 1;
                    o_0003.notifyItemChanged(0, 0);
                    customRecyclerView.O_0006(f3137O_0016);
                }
                o_0003.notifyItemChanged(f3137O_0016, 0);
                return false;
            }
            if (i10 == 2) {
                int progress4 = indicatorSeekBar3.getProgress() + f3134O_0004;
                i3 = progress4 >= -12 ? progress4 : -12;
                indicatorSeekBar3.setProgress(i3);
                textView3.setText(i3 + "");
                return false;
            }
            if (i10 == 3) {
                int progress5 = indicatorSeekBar2.getProgress() + f3134O_0004;
                i3 = progress5 >= -12 ? progress5 : -12;
                indicatorSeekBar2.setProgress(i3);
                textView2.setText(i3 + "");
                return false;
            }
            if (i10 != 4) {
                return false;
            }
            int progress6 = indicatorSeekBar.getProgress() + f3134O_0004;
            i3 = progress6 >= -12 ? progress6 : -12;
            indicatorSeekBar.setProgress(i3);
            textView.setText(i3 + "");
            return false;
        }
        if (i != 22) {
            return false;
        }
        f3135O_0011 = true;
        f3134O_0004++;
        int i13 = f3136O_0015;
        if (i13 == 0) {
            int i14 = f3138O_0017;
            if (i14 < o_0105.getItemCount() - 1) {
                f3138O_0017++;
                o_0105.notifyItemChanged(i14, 0);
                customRecyclerView2.O_0002(f3138O_0017);
            } else {
                f3138O_0017 = 0;
                o_0105.notifyItemChanged(o_0105.getItemCount() - 1, 0);
                customRecyclerView2.O_0006(f3138O_0017);
            }
            o_0105.notifyItemChanged(f3138O_0017, 0);
            return false;
        }
        if (i13 == 1) {
            int i15 = f3137O_0016;
            if (i15 < o_0003.getItemCount() - 1) {
                f3137O_0016++;
                o_0003.notifyItemChanged(i15, 0);
                customRecyclerView.O_0002(f3137O_0016);
            } else {
                f3137O_0016 = 0;
                o_0003.notifyItemChanged(o_0003.getItemCount() - 1, 0);
                customRecyclerView.O_0006(f3137O_0016);
            }
            o_0003.notifyItemChanged(f3137O_0016, 0);
            return false;
        }
        if (i13 == 2) {
            int progress7 = indicatorSeekBar3.getProgress() + f3134O_0004;
            i2 = progress7 <= 12 ? progress7 : 12;
            indicatorSeekBar3.setProgress(i2);
            textView3.setText(i2 + "");
            return false;
        }
        if (i13 == 3) {
            int progress8 = indicatorSeekBar2.getProgress() + f3134O_0004;
            i2 = progress8 <= 12 ? progress8 : 12;
            indicatorSeekBar2.setProgress(i2);
            textView2.setText(i2 + "");
            return false;
        }
        if (i13 != 4) {
            return false;
        }
        int progress9 = indicatorSeekBar.getProgress() + f3134O_0004;
        i2 = progress9 <= 12 ? progress9 : 12;
        indicatorSeekBar.setProgress(i2);
        textView.setText(i2 + "");
        return false;
    }
}
