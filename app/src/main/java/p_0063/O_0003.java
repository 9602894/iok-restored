package p_0063;

import p_0004.O_0007;
import p_0033.O_0009;
import p_0060.O_0008;
import p_0060.O_0010;
import p_0037.O_0026;
import p_0023.O_0011;
import p_0023.O_0018;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import androidx.media3.common.C;
import androidx.media3.exoplayer.Renderer;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.github.tvbox.osc.ui.dialog.O_0051;
import com.github.tvbox.osc.ui.dialog.O_0042;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.regex.Pattern;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends O_0001 {
    public O_0003(LivePlayActivity arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public int f1040O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public int f1041O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public int f1042O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public O_0002 f1043O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public boolean f1044O_0025;

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public int getLayoutId() {
        return R.layout.player_live_control_view;
    }

    @Override // p_0063.O_0001, xyz.doikki.videoplayer.controller.BaseVideoController
    public final void initView() {
        super.initView();
    }

    @Override // p_0063.O_0001, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f1044O_0025 = false;
        super.onDown(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        double degrees = Math.toDegrees(Math.atan2(Math.abs(y), Math.abs(x)));
        float fAbs = Math.abs(x);
        float f3 = this.f1040O_0018;
        int i = this.f1041O_0021;
        if (fAbs > f3 && Math.abs(f) > i && degrees <= 45.0d) {
            if (x > 0.0f) {
                ((p_0042.O_0001) this.f1043O_0020).O_0002(1);
            } else {
                ((p_0042.O_0001) this.f1043O_0020).O_0002(0);
            }
            return true;
        }
        if (Math.abs(y) <= f3 || Math.abs(f2) <= i || degrees <= 45.0d) {
            return false;
        }
        if (y > 0.0f) {
            if (motionEvent2.getX() > this.f1042O_0019) {
                ((p_0042.O_0001) this.f1043O_0020).O_0002(3);
            }
        } else if (motionEvent2.getX() > this.f1042O_0019) {
            ((p_0042.O_0001) this.f1043O_0020).O_0002(2);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.f1044O_0025 = true;
        LivePlayActivity livePlayActivity = (LivePlayActivity) ((p_0042.O_0001) this.f1043O_0020).f1055O_0002;
        if (livePlayActivity.O_0017()) {
            int screenWidth = PlayerUtils.getScreenWidth(livePlayActivity.f2955O_0001, true) / 5;
            if (motionEvent.getX() <= 0.0f || motionEvent.getX() >= screenWidth * 2) {
                if (motionEvent.getX() > screenWidth * 3) {
                    LivePlayActivity.O_0082.O_0018(-1);
                    return;
                }
                return;
            }
            O_0042 o_0042 = LivePlayActivity.O_0082;
            if (o_0042.f3294O_0016 == null) {
                o_0042.f3294O_0016 = new O_0051(livePlayActivity);
            }
            LivePlayActivity.O_0082.f3294O_0016.O_0003();
            O_0051 o_0051 = LivePlayActivity.O_0082.f3294O_0016;
            o_0051.getClass();
            p_0047.O_0001.O_0014(new p_0007.O_0003(o_0051, 13));
            if (livePlayActivity.f2978O_0014.getVisibility() == 0 && livePlayActivity.f3001O_0053) {
                livePlayActivity.f3007O_0057.post(livePlayActivity.f3021O_0037);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public final void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        LivePlayActivity livePlayActivity = (LivePlayActivity) ((p_0042.O_0001) this.f1043O_0020).f1055O_0002;
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    int iO_0012 = O_0018.O_0004().O_0012();
                    int duration = ((int) livePlayActivity.f2970O_0003.getDuration()) / 1000;
                    if (O_0026.f1153O_0008) {
                        if (iO_0012 == 0) {
                            LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                            LivePlayActivity.f2959O_0064.f3255O_0007.setMax(O_0015.f3064O_0064 - O_0015.O_0082);
                            LivePlayActivity.f2959O_0064.f3254O_0010.setText(O_0011.O_0009(O_0015.f3064O_0064));
                            return;
                        } else {
                            if (duration > 0) {
                                LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                                LivePlayActivity.f2959O_0064.f3255O_0007.setMax(duration);
                                LivePlayActivity.f2959O_0064.f3254O_0010.setText(PlayerUtils.stringForTimeVod(duration * 1000));
                                return;
                            }
                            return;
                        }
                    }
                    O_0009 o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    if (o_0009 != null && o_0009.O_0001()) {
                        LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                        LivePlayActivity.f2959O_0064.f3255O_0007.setMax(O_0015.f3064O_0064 - O_0015.O_0082);
                        LivePlayActivity.f2959O_0064.f3254O_0010.setText(O_0011.O_0009(O_0015.f3064O_0064));
                        return;
                    } else {
                        if (duration > 0) {
                            LivePlayActivity.f2959O_0064.f3255O_0007.setMin(0.0f);
                            LivePlayActivity.f2959O_0064.f3255O_0007.setMax(duration);
                            LivePlayActivity.f2959O_0064.f3254O_0010.setText(PlayerUtils.stringForTimeVod(duration * 1000));
                            return;
                        }
                        return;
                    }
                }
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                return;
                            }
                        }
                    }
                }
                if (((Boolean) Hawk.get("音频屏保", Boolean.valueOf(O_0018.O_0004().f1492O_0047))).booleanValue() && livePlayActivity.f2970O_0003.isAudio()) {
                    livePlayActivity.f2970O_0003.addTv_Radio();
                } else {
                    livePlayActivity.f2970O_0003.removeTv_Radio();
                }
                LivePlayActivity.O_0014(livePlayActivity);
                livePlayActivity.f2994O_0030.setVisibility(8);
                ObjectAnimator objectAnimator = livePlayActivity.f3010O_0075;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                livePlayActivity.f3010O_0075 = null;
                livePlayActivity.f2995O_0038.clearAnimation();
                livePlayActivity.f2995O_0038.setTranslationX(0.0f);
                livePlayActivity.f2996O_0041.setVisibility(0);
                O_0008 o_0008 = livePlayActivity.f3007O_0057;
                O_0010 o_0010 = livePlayActivity.f3021O_0037;
                o_0008.removeCallbacks(o_0010);
                o_0008.postDelayed(o_0010, 5000L);
                livePlayActivity.f3001O_0053 = true;
                livePlayActivity.f2977O_0012 = 0;
                o_0008.removeCallbacks(livePlayActivity.f3022O_0044);
                o_0008.removeCallbacks(livePlayActivity.f3023O_0023);
                LivePlayActivity.f2958O_0069.getClass();
                O_0018 o_0018O_0004 = O_0018.O_0004();
                Float fValueOf = Float.valueOf(1.0f);
                o_0018O_0004.getClass();
                livePlayActivity.f2970O_0003.setSpeed(((Float) Hawk.get("GET_VIDEO_SPEED", fValueOf)).floatValue());
                return;
            }
            String str = LivePlayActivity.f2957O_0094;
            livePlayActivity.getClass();
            O_0009 o_00092 = LivePlayActivity.f2958O_0069.f3097O_0043;
            if (o_00092 != null) {
                boolean zO_0001 = o_00092.O_0001();
                while (o_00092.f945O_0008 > o_00092.f944O_0009.size() - 1) {
                    o_00092.f945O_0008--;
                }
                boolean zMatches = Pattern.compile("^((http|https)://)?(\\[[0-9a-fA-F:]+])(:[0-9]+)?(/.*)?$").matcher((String) o_00092.f944O_0009.get(o_00092.f945O_0008)).matches();
                if (zO_0001) {
                    livePlayActivity.f2999O_0032.setText("可时移");
                    livePlayActivity.f2999O_0032.setVisibility(0);
                } else {
                    livePlayActivity.f2999O_0032.setVisibility(8);
                }
                if (O_0007.f190O_0002 == 101) {
                    livePlayActivity.f3000O_0035.setText("浏览模式");
                    livePlayActivity.f3000O_0035.setVisibility(0);
                } else if (zMatches) {
                    livePlayActivity.f3000O_0035.setText("IPV6");
                    livePlayActivity.f3000O_0035.setVisibility(0);
                } else {
                    livePlayActivity.f3000O_0035.setText("IPV4");
                    livePlayActivity.f3000O_0035.setVisibility(0);
                }
            }
            boolean zIsShowing = LivePlayActivity.f2959O_0064.f3252O_0009.isShowing();
            O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = livePlayActivity.f3007O_0057;
            if (!zIsShowing && !"时移".equals(LivePlayActivity.f2957O_0094)) {
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.post(livePlayActivity.f3009O_0084);
                livePlayActivity.f2994O_0030.setVisibility(0);
                livePlayActivity.f2996O_0041.setVisibility(8);
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.removeCallbacks(livePlayActivity.f3021O_0037);
            }
            livePlayActivity.f3001O_0053 = false;
            livePlayActivity.f2997O_0055.setVisibility(8);
            livePlayActivity.f2998O_0043.setVisibility(8);
            livePlayActivity.f2982O_0015.setVisibility(8);
            O_0010 o_00102 = livePlayActivity.f3022O_0044;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.removeCallbacks(o_00102);
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.removeCallbacks(livePlayActivity.f3023O_0023);
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.postDelayed(o_00102, (((long) O_0018.O_0004().O_0010()) * 5000) + 5000);
            return;
        }
        boolean z = O_0026.f1153O_0008;
        if ((z && i == 5) || (z && O_0015.f3066O_0077 >= O_0015.f3064O_0064 - O_0015.O_0082)) {
            int i2 = O_0015.f3061O_0091 + 1;
            if (i2 == LivePlayActivity.f2958O_0069.f3096O_0055.getItemCount()) {
                livePlayActivity.f3007O_0057.post(livePlayActivity.f3023O_0023);
                O_0011.O_0016(2, "当天回放已播放至最后，恢复播放");
                return;
            } else {
                LivePlayActivity.f2958O_0069.O_0009(O_0015.f3062O_0094, i2, O_0015.f3052O_0039, O_0015.f3053O_0042, O_0015.f3054O_0047);
                O_0011.O_0016(2, "回放结束，准备播放下一段");
                return;
            }
        }
        if (i != -1) {
            if (O_0018.O_0004().O_0011() != 0 || LivePlayActivity.f2958O_0069.f3097O_0043 == null || (!O_0026.f1153O_0008 && !"时移".equals(LivePlayActivity.f2957O_0094))) {
                livePlayActivity.f3007O_0057.post(livePlayActivity.f3022O_0044);
                return;
            }
            String strO_0015 = O_0011.O_0015(LivePlayActivity.f2958O_0069.f3097O_0043, ((long) LivePlayActivity.f2959O_0064.f3255O_0007.getProgress()) + O_0015.O_0082, false);
            O_0015.f3065O_0092 = LivePlayActivity.f2959O_0064.f3255O_0007.getProgress();
            livePlayActivity.O_0028(strO_0015);
            return;
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = livePlayActivity.f3007O_0057;
        O_0010 o_00103 = livePlayActivity.f3022O_0044;
        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.removeCallbacks(o_00103);
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = livePlayActivity.f3007O_0057;
        p_0060.O_0001 o_0001 = livePlayActivity.f3023O_0023;
        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.removeCallbacks(o_0001);
        if (O_0018.O_0004().O_0014() == 0) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.postDelayed(o_00103, (((long) O_0018.O_0004().O_0010()) * 5000) + 5000);
            return;
        }
        if (O_0018.O_0004().O_0014() == 1) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.postDelayed(o_0001, 1000L);
            return;
        }
        if (O_0018.O_0004().O_0014() == 2) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.postDelayed(o_0001, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        } else if (O_0018.O_0004().O_0014() == 3) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.postDelayed(o_0001, 5000L);
        } else if (O_0018.O_0004().O_0014() == 4) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.postDelayed(o_0001, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (this.f1044O_0025) {
            this.f1044O_0025 = false;
            return true;
        }
        LivePlayActivity livePlayActivity = (LivePlayActivity) ((p_0042.O_0001) this.f1043O_0020).f1055O_0002;
        if (livePlayActivity.O_0017()) {
            int screenWidth = PlayerUtils.getScreenWidth(livePlayActivity.f2955O_0001, true) / 5;
            if (motionEvent.getX() > 0.0f && motionEvent.getX() < screenWidth * 2) {
                O_0015.f3051O_0063 = -1;
                O_0015 o_0015 = LivePlayActivity.f2958O_0069;
                o_0015.O_0020();
                o_0015.O_0011(O_0015.f3052O_0039, O_0015.f3053O_0042, O_0015.f3054O_0047);
                LivePlayActivity.f2958O_0069.O_0010();
            } else if (motionEvent.getX() > screenWidth * 2 && motionEvent.getX() < screenWidth * 3) {
                int visibility = livePlayActivity.f2978O_0014.getVisibility();
                O_0010 o_0010 = livePlayActivity.f3021O_0037;
                O_0008 o_0008 = livePlayActivity.f3007O_0057;
                if (visibility == 8) {
                    o_0008.post(livePlayActivity.f3009O_0084);
                    o_0008.removeCallbacks(o_0010);
                    o_0008.postDelayed(o_0010, 5000L);
                } else if (livePlayActivity.f2978O_0014.getVisibility() == 0 && livePlayActivity.f3001O_0053) {
                    o_0008.post(o_0010);
                }
                LivePlayActivity.O_0014(livePlayActivity);
            } else if (motionEvent.getX() > screenWidth * 3) {
                O_0015.f3051O_0063 = -1;
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = LivePlayActivity.f2958O_0069;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O_0020();
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O_0011(O_0015.f3052O_0039, O_0015.f3053O_0042, O_0015.f3054O_0047);
                LivePlayActivity.f2958O_0069.O_0010();
            }
        } else {
            LivePlayActivity.f2959O_0064.O_0009();
            LivePlayActivity.O_0013();
        }
        return true;
    }

    public void setFiveScreen(int i) {
        this.f1042O_0019 = i;
    }

    public void setListener(O_0002 o_0002) {
        this.f1043O_0020 = o_0002;
    }
}
