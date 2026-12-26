package p_0060;

import p_0037.O_0026;
import p_0023.O_0011;
import p_0023.O_0018;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.github.tvbox.osc.ui.dialog.O_0033;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1091O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f1092O_0002;

    public /* synthetic */ O_0010(LivePlayActivity livePlayActivity, int i) {
        this.f1091O_0001 = i;
        this.f1092O_0002 = livePlayActivity;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02b8 A[LOOP:1: B:101:0x027d->B:113:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:142:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0074  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        p_0033.O_0009 o_0009;
        switch (this.f1091O_0001) {
            case 0:
                LivePlayActivity livePlayActivity = this.f1092O_0002;
                if (livePlayActivity.f2978O_0014.getVisibility() == 8) {
                    livePlayActivity.f2978O_0014.setVisibility(0);
                    livePlayActivity.f2978O_0014.startAnimation(AnimationUtils.loadAnimation(livePlayActivity, R.anim.bottom_group_slide_in_bottom));
                    livePlayActivity.f2993O_0028.setVisibility(0);
                    livePlayActivity.f2992O_0026.setVisibility(livePlayActivity.O_0040.getVisibility() == 0 ? 0 : 8);
                    livePlayActivity.f2990O_0025.setVisibility(0);
                }
                livePlayActivity.f2995O_0038.post(new O_0001(livePlayActivity, 1));
                if (O_0018.O_0004().O_0022()) {
                    livePlayActivity.f2986O_0018.setText("00:00 - 23:59");
                    livePlayActivity.f2985O_0022.setText("精彩节目");
                    livePlayActivity.f2989O_0020.setText("00:00 - 23:59");
                    livePlayActivity.f2987O_0021.setText("精彩节目");
                    break;
                } else {
                    p_0033.O_0009 o_00092 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    if (o_00092 != null) {
                        p_0047.O_0001.O_0012(new O_0005(livePlayActivity, o_00092, 2, 0));
                        break;
                    }
                }
                break;
            case 1:
                LivePlayActivity livePlayActivity2 = this.f1092O_0002;
                livePlayActivity2.f2975O_0010.setVisibility(8);
                livePlayActivity2.f2975O_0010.setText("");
                ArrayList arrayList = p_0051.O_0001.O_0002().f880O_0001;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 1;
                boolean z = false;
                for (int i7 = (O_0018.O_0004().O_0020() || p_0051.O_0001.O_0002().f881O_0002.isEmpty()) ? 0 : 1; i7 < arrayList.size(); i7++) {
                    int i8 = 0;
                    while (i8 < ((p_0033.O_0006) arrayList.get(i7)).f910O_0002.size()) {
                        LivePlayActivity.f2958O_0069.getClass();
                        int size = O_0015.O_0013(i7, i8).size();
                        int i9 = i6 + size;
                        int i10 = i9 - 1;
                        i5 += size;
                        int i11 = livePlayActivity2.f2974O_0008;
                        if (i11 < i6 || i11 > i10) {
                            i8++;
                            i6 = i9;
                        } else {
                            i4 = (i11 - i6) + 1;
                            i2 = i7;
                            i3 = i8;
                            z = true;
                            if (z) {
                                int i12 = i4 - 1;
                                i = livePlayActivity2.f2974O_0008;
                                if (i > 0 || i > i5) {
                                    O_0011.O_0016(1, "无效的节目序号，请重新选择！");
                                } else if (p_0051.O_0001.O_0002().O_0005(i2, i3).size() > i12) {
                                    livePlayActivity2.O_0021(i2, i3, i12, false);
                                }
                                livePlayActivity2.f2974O_0008 = 0;
                            }
                        }
                        break;
                    }
                    if (z) {
                        int i13 = i4 - 1;
                        i = livePlayActivity2.f2974O_0008;
                        if (i > 0) {
                            O_0011.O_0016(1, "无效的节目序号，请重新选择！");
                        } else {
                            O_0011.O_0016(1, "无效的节目序号，请重新选择！");
                        }
                        livePlayActivity2.f2974O_0008 = 0;
                    }
                    break;
                }
                int i14 = i4 - 1;
                i = livePlayActivity2.f2974O_0008;
                if (i > 0) {
                    O_0011.O_0016(1, "无效的节目序号，请重新选择！");
                } else {
                    O_0011.O_0016(1, "无效的节目序号，请重新选择！");
                }
                livePlayActivity2.f2974O_0008 = 0;
                break;
            case 2:
                LivePlayActivity livePlayActivity3 = this.f1092O_0002;
                livePlayActivity3.f3007O_0057.postDelayed(this, 1000L);
                if (((livePlayActivity3.f2970O_0003 != null) & (true ^ O_0033.f3242O_0028)) && !O_0026.f1153O_0008 && (o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043) != null && o_0009.O_0001()) {
                    O_0015.f3064O_0064++;
                    break;
                }
                break;
            case 3:
                LivePlayActivity livePlayActivity4 = this.f1092O_0002;
                VideoView videoView = livePlayActivity4.f2970O_0003;
                livePlayActivity4.f3007O_0057.postDelayed(this, (long) (1000.0f / (videoView == null ? 1.0f : videoView.getSpeed())));
                int iO_0012 = O_0018.O_0004().O_0012();
                VideoView videoView2 = livePlayActivity4.f2970O_0003;
                if ((true ^ O_0033.f3242O_0028) & (videoView2 != null)) {
                    int currentPosition = ((int) videoView2.getCurrentPosition()) / 1000;
                    if (livePlayActivity4.f2970O_0003.isPlaying()) {
                        O_0015.f3065O_0092++;
                        O_0015.f3066O_0077++;
                    }
                    if (O_0026.f1153O_0008) {
                        if (O_0015.f3066O_0077 >= O_0015.f3064O_0064 - O_0015.O_0082) {
                            O_0015.f3066O_0077 = O_0015.f3064O_0064 - O_0015.O_0082;
                        }
                        if (iO_0012 == 0) {
                            LivePlayActivity.f2959O_0064.f3253O_0008.setText(O_0011.O_0009(O_0015.f3066O_0077 + O_0015.O_0082));
                            LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(O_0015.f3066O_0077);
                        } else {
                            LivePlayActivity.f2959O_0064.f3253O_0008.setText(PlayerUtils.stringForTimeVod(currentPosition * 1000));
                            LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(currentPosition);
                        }
                    } else {
                        p_0033.O_0009 o_00093 = LivePlayActivity.f2958O_0069.f3097O_0043;
                        if (o_00093 == null || !o_00093.O_0001()) {
                            LivePlayActivity.f2959O_0064.f3253O_0008.setText(PlayerUtils.stringForTimeVod(currentPosition * 1000));
                            LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(currentPosition);
                        } else {
                            long j = O_0015.f3065O_0092 + O_0015.O_0082;
                            long j2 = O_0015.f3064O_0064;
                            if (j > j2) {
                                j = j2;
                            }
                            LivePlayActivity.f2959O_0064.f3253O_0008.setText(O_0011.O_0009(j));
                            LivePlayActivity.f2959O_0064.f3254O_0010.setText(O_0011.O_0009(O_0015.f3064O_0064));
                            LivePlayActivity.f2959O_0064.f3255O_0007.setProgress(O_0015.f3065O_0092);
                            if (LivePlayActivity.f2959O_0064.f3255O_0007.isShown()) {
                                TextView textView = O_0033.f3245O_0041;
                                O_0026 o_0026 = LivePlayActivity.f2958O_0069.f3096O_0055;
                                long j3 = j * 1000;
                                o_0026.getClass();
                                Date date = new Date(j3);
                                p_0033.O_0009 o_00094 = LivePlayActivity.f2958O_0069.f3097O_0043;
                                LivePlayActivity livePlayActivity5 = o_0026.f1156O_0003;
                                livePlayActivity5.getClass();
                                if (o_00094 != null) {
                                    p_0047.O_0001.O_0012(new p_0007.O_0012(livePlayActivity5, 2, o_00094, date));
                                }
                                ArrayList arrayList2 = LivePlayActivity.f2958O_0069.f3097O_0043.f948O_0012;
                                String str = "精彩节目";
                                if (arrayList2 != null) {
                                    for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                                        p_0033.O_0003 o_0003 = (p_0033.O_0003) arrayList2.get(i15);
                                        long j4 = o_0003.f902O_0010;
                                        long j5 = o_0003.f903O_0007;
                                        if (j3 >= j4 && j3 <= j5) {
                                            str = o_0003.f897O_0003;
                                        }
                                    }
                                }
                                textView.setText(str);
                                O_0033.f3244O_0038.setText(new SimpleDateFormat("MM月dd日 EE", Locale.CHINESE).format(new Date(j3)));
                            }
                        }
                    }
                }
                break;
            case 4:
                LivePlayActivity livePlayActivity6 = this.f1092O_0002;
                if (livePlayActivity6.f2978O_0014.getVisibility() == 0) {
                    livePlayActivity6.f2978O_0014.setVisibility(8);
                    livePlayActivity6.f2978O_0014.startAnimation(AnimationUtils.loadAnimation(livePlayActivity6, R.anim.bottom_group_slide_out_bottom));
                    livePlayActivity6.f2993O_0028.setVisibility(8);
                    livePlayActivity6.f2992O_0026.setVisibility(8);
                    livePlayActivity6.f2990O_0025.setVisibility(livePlayActivity6.O_0040.getVisibility() != 8 ? 0 : 8);
                }
                break;
            default:
                if (LivePlayActivity.f2958O_0069.f3097O_0043 != null) {
                    boolean z2 = O_0026.f1153O_0008;
                    LivePlayActivity livePlayActivity7 = this.f1092O_0002;
                    if (z2 || "时移".equals(LivePlayActivity.f2957O_0094)) {
                        livePlayActivity7.f3007O_0057.post(livePlayActivity7.f3023O_0023);
                        O_0011.O_0016(1, "回放失败，恢复播放");
                    } else {
                        livePlayActivity7.f2977O_0012++;
                        if (!((Boolean) Hawk.get("遍历多源", Boolean.valueOf(O_0018.O_0004().f1480O_0057))).booleanValue()) {
                            p_0033.O_0009 o_00095 = LivePlayActivity.f2958O_0069.f3097O_0043;
                            if (o_00095.f945O_0008 + 1 != o_00095.f946O_0010) {
                                if (LivePlayActivity.f2958O_0069.f3097O_0043.f946O_0010 != livePlayActivity7.f2977O_0012) {
                                    livePlayActivity7.O_0020();
                                }
                            }
                        } else if (LivePlayActivity.f2958O_0069.f3097O_0043.f946O_0010 != livePlayActivity7.f2977O_0012) {
                            livePlayActivity7.O_0020();
                        }
                        Integer[] numArrO_0015 = LivePlayActivity.O_0015(1);
                        this.f1092O_0002.O_0018(numArrO_0015[2].intValue(), numArrO_0015[0].intValue(), numArrO_0015[1].intValue(), false, false);
                    }
                    break;
                }
                break;
        }
    }
}
