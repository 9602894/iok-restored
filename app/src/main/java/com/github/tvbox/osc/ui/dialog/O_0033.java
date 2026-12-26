package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0101;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.Renderer;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.warkiz.widget.IndicatorSeekBar;
import java.util.ArrayList;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class O_0033 implements p_0067.O_0005, View.OnKeyListener, View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public static boolean f3242O_0028 = false;
    public static String O_0029 = "";

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public static String f3243O_0030 = "";

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public static TextView f3244O_0038 = null;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public static TextView f3245O_0041 = null;

    /* JADX INFO: renamed from: O_0055, reason: collision with root package name */
    public static long f3246O_0055 = 10;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f3247O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final LinearLayout f3248O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final LinearLayout f3249O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final LinearLayout f3250O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final LinearLayout f3251O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final PopupWindow f3252O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final TextView f3253O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final TextView f3254O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final IndicatorSeekBar f3255O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final TextView f3256O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final TextView f3257O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final TextView f3258O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final TextView f3259O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final TextView f3260O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final TextView f3261O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final TextView f3262O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public final ImageView f3263O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public final ImageView f3264O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public final ImageView f3265O_0018;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public p_0033.O_0009 f3268O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public O_0071 f3269O_0025;
    public int O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public long f3271O_0026;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public final Handler f3266O_0021 = new Handler();

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public float f3267O_0019 = 1.0f;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public final p_0015.O_0001 f3270O_0031 = new p_0015.O_0001(this, 16);

    public O_0033(LivePlayActivity livePlayActivity) {
        this.f3247O_0001 = livePlayActivity;
        View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_seek_bar, (ViewGroup) null, false);
        this.f3248O_0002 = (LinearLayout) viewInflate.findViewById(R.id.video_start_layout);
        this.f3249O_0003 = (LinearLayout) viewInflate.findViewById(R.id.seekbar_layout);
        this.f3250O_0006 = (LinearLayout) viewInflate.findViewById(R.id.seekBack_Layout);
        this.f3253O_0008 = (TextView) viewInflate.findViewById(R.id.curr_time);
        this.f3255O_0007 = (IndicatorSeekBar) viewInflate.findViewById(R.id.seekBar);
        this.f3254O_0010 = (TextView) viewInflate.findViewById(R.id.total_time);
        this.f3251O_0005 = (LinearLayout) viewInflate.findViewById(R.id.seekBackTimeLayout);
        this.f3256O_0012 = (TextView) viewInflate.findViewById(R.id.seekbar_channel_name);
        this.f3257O_0014 = (TextView) viewInflate.findViewById(R.id.seekbar_channel_number);
        f3244O_0038 = (TextView) viewInflate.findViewById(R.id.seekBarProgram_time);
        f3245O_0041 = (TextView) viewInflate.findViewById(R.id.seekBarProgram_name);
        this.f3258O_0013 = (TextView) viewInflate.findViewById(R.id.playerSetting);
        this.f3259O_0004 = (TextView) viewInflate.findViewById(R.id.scaleSetting);
        this.f3260O_0011 = (TextView) viewInflate.findViewById(R.id.speedSetting);
        this.f3261O_0015 = (TextView) viewInflate.findViewById(R.id.videoSetting);
        this.f3262O_0016 = (TextView) viewInflate.findViewById(R.id.showListGroup);
        this.f3263O_0017 = (ImageView) viewInflate.findViewById(R.id.seekBar_play_pause);
        this.f3264O_0022 = (ImageView) viewInflate.findViewById(R.id.seekBar_play_left);
        this.f3265O_0018 = (ImageView) viewInflate.findViewById(R.id.seekBar_play_right);
        PopupWindow popupWindow = new PopupWindow(livePlayActivity);
        this.f3252O_0009 = popupWindow;
        popupWindow.setContentView(viewInflate);
        this.f3252O_0009.setHeight(-2);
        this.f3252O_0009.setWidth(-1);
        this.f3252O_0009.setBackgroundDrawable(new ColorDrawable(0));
        this.f3248O_0002.setOnClickListener(this);
        this.f3260O_0011.setOnClickListener(this);
        this.f3260O_0011.setOnLongClickListener(this);
        this.f3261O_0015.setOnClickListener(this);
        this.f3262O_0016.setOnClickListener(this);
        this.f3258O_0013.setOnClickListener(this);
        this.f3259O_0004.setOnClickListener(this);
        this.f3263O_0017.setOnClickListener(this);
        this.f3264O_0022.setOnClickListener(this);
        this.f3265O_0018.setOnClickListener(this);
        this.f3255O_0007.setOnSeekChangeListener(this);
        this.f3255O_0007.setOnKeyListener(this);
    }

    @Override // p_0067.O_0005
    public final void O_0001(IndicatorSeekBar indicatorSeekBar) {
        f3242O_0028 = true;
        O_0005();
    }

    @Override // p_0067.O_0005
    public final void O_0002(IndicatorSeekBar indicatorSeekBar) {
        f3242O_0028 = false;
        int iO_0012 = p_0023.O_0018.O_0004().O_0012();
        boolean z = p_0037.O_0026.f1153O_0008;
        LivePlayActivity livePlayActivity = this.f3247O_0001;
        if (z) {
            LivePlayActivity.f2957O_0094 = "回看";
            if (iO_0012 == 0) {
                String strO_0015 = ((long) indicatorSeekBar.getProgress()) >= O_0015.f3064O_0064 - O_0015.O_0082 ? p_0023.O_0011.O_0015(this.f3268O_0020, O_0015.f3064O_0064, true) : p_0023.O_0011.O_0015(this.f3268O_0020, ((long) indicatorSeekBar.getProgress()) + O_0015.O_0082, true);
                O_0015.f3066O_0077 = indicatorSeekBar.getProgress();
                livePlayActivity.O_0028(strO_0015);
            } else {
                livePlayActivity.f2970O_0003.seekTo(((long) indicatorSeekBar.getProgress()) * 1000);
            }
        } else {
            p_0033.O_0009 o_0009 = this.f3268O_0020;
            if (o_0009 == null || !o_0009.O_0001()) {
                livePlayActivity.f2970O_0003.seekTo(((long) indicatorSeekBar.getProgress()) * 1000);
                LivePlayActivity.f2957O_0094 = "直播";
            } else {
                LivePlayActivity.f2957O_0094 = "时移";
                String strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = p_0023.O_0011.O_0015(this.f3268O_0020, ((long) indicatorSeekBar.getProgress()) + O_0015.O_0082, false);
                O_0015.f3065O_0092 = indicatorSeekBar.getProgress();
                livePlayActivity.O_0028(strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
            }
        }
        O_0005();
    }

    public final void O_0003() {
        int progress;
        long j;
        if (f3242O_0028) {
            long j2 = f3246O_0055;
            f3246O_0055 = 2 + j2;
            int iO_0012 = p_0023.O_0018.O_0004().O_0012();
            if (!p_0037.O_0026.f1153O_0008) {
                p_0033.O_0009 o_0009 = this.f3268O_0020;
                if (o_0009 == null || !o_0009.O_0001()) {
                    progress = this.f3255O_0007.getProgress();
                    j = progress;
                } else {
                    j = O_0015.f3065O_0092;
                }
            } else if (iO_0012 == 0) {
                j = O_0015.f3066O_0077;
            } else {
                progress = this.f3255O_0007.getProgress();
                j = progress;
            }
            long max = (long) this.f3255O_0007.getMax();
            long min = (long) this.f3255O_0007.getMin();
            long j3 = this.O_0040 == 22 ? j + j2 : j - j2;
            this.f3271O_0026 = j3;
            long jMax = Math.max(min, Math.min(j3, max));
            this.f3271O_0026 = jMax;
            if (p_0037.O_0026.f1153O_0008) {
                TextView textView = this.f3253O_0008;
                if (textView != null) {
                    if (iO_0012 == 0) {
                        textView.setText(p_0023.O_0011.O_0009(jMax + O_0015.O_0082));
                        O_0015.f3066O_0077 = this.f3271O_0026;
                    } else {
                        textView.setText(PlayerUtils.stringForTimeVod((int) (jMax * 1000)));
                    }
                }
            } else {
                p_0033.O_0009 o_00092 = this.f3268O_0020;
                if (o_00092 == null || !o_00092.O_0001()) {
                    TextView textView2 = this.f3253O_0008;
                    if (textView2 != null) {
                        textView2.setText(PlayerUtils.stringForTimeVod((int) (this.f3271O_0026 * 1000)));
                    }
                } else {
                    TextView textView3 = this.f3253O_0008;
                    if (textView3 != null) {
                        textView3.setText(p_0023.O_0011.O_0009(this.f3271O_0026 + O_0015.O_0082));
                    }
                    O_0015.f3065O_0092 = this.f3271O_0026;
                }
            }
            this.f3255O_0007.setProgress(this.f3271O_0026);
        }
    }

    @Override // p_0067.O_0005
    public final void O_0006(p_0067.O_0009 o_0009) {
        if (o_0009.f1669O_0003) {
            int iO_0012 = p_0023.O_0018.O_0004().O_0012();
            boolean z = p_0037.O_0026.f1153O_0008;
            IndicatorSeekBar indicatorSeekBar = o_0009.f1667O_0001;
            if (!z) {
                p_0033.O_0009 o_00092 = this.f3268O_0020;
                if (o_00092 == null || !o_00092.O_0001()) {
                    TextView textView = this.f3253O_0008;
                    if (textView != null) {
                        textView.setText(PlayerUtils.stringForTimeVod(o_0009.f1668O_0002 * 1000));
                    }
                } else {
                    TextView textView2 = this.f3253O_0008;
                    if (textView2 != null) {
                        textView2.setText(p_0023.O_0011.O_0009(((long) o_0009.f1668O_0002) + O_0015.O_0082));
                    }
                    indicatorSeekBar.setMin(0.0f);
                    indicatorSeekBar.setMax(O_0015.f3064O_0064 - O_0015.O_0082);
                }
            } else if (iO_0012 == 0) {
                TextView textView3 = this.f3253O_0008;
                if (textView3 != null) {
                    textView3.setText(p_0023.O_0011.O_0009(((long) o_0009.f1668O_0002) + O_0015.O_0082));
                }
                indicatorSeekBar.setMin(0.0f);
                indicatorSeekBar.setMax(O_0015.f3064O_0064 - O_0015.O_0082);
            } else {
                TextView textView4 = this.f3253O_0008;
                if (textView4 != null) {
                    textView4.setText(PlayerUtils.stringForTimeVod(o_0009.f1668O_0002 * 1000));
                }
            }
            O_0005();
        }
    }

    public final void O_0005() {
        Handler handler = this.f3266O_0021;
        p_0015.O_0001 o_0001 = this.f3270O_0031;
        handler.removeCallbacks(o_0001);
        handler.postDelayed(o_0001, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
    }

    public final void O_0009() {
        this.f3268O_0020 = LivePlayActivity.f2958O_0069.f3097O_0043;
        this.f3252O_0009.setFocusable(true);
        this.f3252O_0009.setOutsideTouchable(true);
        this.f3252O_0009.setClippingEnabled(false);
        LivePlayActivity livePlayActivity = this.f3247O_0001;
        if (livePlayActivity.O_0017()) {
            int dimensionPixelSize = livePlayActivity.getResources().getDimensionPixelSize(R.dimen.seekbar_dialog_padding_landscape);
            this.f3248O_0002.getLayoutParams().height = -1;
            this.f3249O_0003.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
            this.f3255O_0007.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
            this.f3250O_0006.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        } else {
            int dimensionPixelSize2 = livePlayActivity.getResources().getDimensionPixelSize(R.dimen.seekbar_dialog_padding);
            this.f3248O_0002.getLayoutParams().height = p_0023.O_0022.f1436O_0003;
            this.f3249O_0003.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            this.f3255O_0007.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            this.f3250O_0006.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        }
        this.f3252O_0009.update();
        this.f3252O_0009.setAnimationStyle(android.R.style.Animation_Dialog);
        this.f3252O_0009.showAtLocation(livePlayActivity.f2970O_0003, 81, 0, 0);
        this.f3255O_0007.requestFocus();
        if (this.f3268O_0020 == null) {
            return;
        }
        this.f3258O_0013.setText(p_0004.O_0007.O_0016());
        this.f3259O_0004.setText(p_0004.O_0007.O_0015());
        this.f3267O_0019 = livePlayActivity.f2970O_0003.getSpeed();
        this.f3260O_0011.setText(this.f3267O_0019 + "倍速");
        this.f3256O_0012.setText(this.f3268O_0020.f942O_0006);
        this.f3257O_0014.setText("" + this.f3268O_0020.f941O_0003);
        boolean zO_0017 = livePlayActivity.O_0017();
        this.f3258O_0013.setVisibility(!zO_0017 ? 0 : 8);
        this.f3259O_0004.setVisibility(zO_0017 ? 8 : 0);
        f3245O_0041.setTextColor(livePlayActivity.O_0007());
        if (p_0037.O_0026.f1153O_0008 && zO_0017) {
            f3244O_0038.setText(f3243O_0030);
            f3245O_0041.setText(O_0029);
            this.f3251O_0005.setVisibility(0);
        } else if (this.f3268O_0020.O_0001() && zO_0017) {
            this.f3251O_0005.setVisibility(0);
        } else {
            this.f3251O_0005.setVisibility(4);
        }
        this.f3263O_0017.setImageResource(livePlayActivity.f2970O_0003.isPlaying() ? R.drawable.icon_play_pause : R.drawable.icon_play_start);
    }

    public final void O_0008() {
        f3246O_0055 = 10L;
        f3242O_0028 = false;
        int iO_0012 = p_0023.O_0018.O_0004().O_0012();
        boolean z = p_0037.O_0026.f1153O_0008;
        LivePlayActivity livePlayActivity = this.f3247O_0001;
        if (z) {
            LivePlayActivity.f2957O_0094 = "回看";
            if (iO_0012 == 0) {
                long j = this.f3271O_0026;
                long j2 = O_0015.f3064O_0064;
                long j3 = O_0015.O_0082;
                livePlayActivity.O_0028(j >= j2 - j3 ? p_0023.O_0011.O_0015(this.f3268O_0020, O_0015.f3064O_0064, true) : p_0023.O_0011.O_0015(this.f3268O_0020, j + j3, true));
            } else {
                livePlayActivity.f2970O_0003.seekTo(this.f3271O_0026 * 1000);
                this.f3255O_0007.setProgress(this.f3271O_0026);
            }
        } else {
            p_0033.O_0009 o_0009 = this.f3268O_0020;
            if (o_0009 == null || !o_0009.O_0001()) {
                livePlayActivity.f2970O_0003.seekTo(this.f3271O_0026 * 1000);
                this.f3255O_0007.setProgress(this.f3271O_0026);
                LivePlayActivity.f2957O_0094 = "直播";
            } else {
                LivePlayActivity.f2957O_0094 = "时移";
                livePlayActivity.O_0028(p_0023.O_0011.O_0015(this.f3268O_0020, this.f3271O_0026 + O_0015.O_0082, false));
            }
        }
        O_0005();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        O_0042 o_0042;
        int i;
        int i2;
        if (view == this.f3248O_0002) {
            if (this.f3252O_0009.isShowing()) {
                this.f3252O_0009.dismiss();
                return;
            }
            return;
        }
        ImageView imageView = this.f3263O_0017;
        LivePlayActivity livePlayActivity = this.f3247O_0001;
        if (view == imageView) {
            if (livePlayActivity.f2970O_0003.isPlaying()) {
                this.f3263O_0017.setImageResource(R.drawable.icon_play_start);
                livePlayActivity.f2970O_0003.pause();
                return;
            } else {
                this.f3263O_0017.setImageResource(R.drawable.icon_play_pause);
                livePlayActivity.f2970O_0003.start();
                return;
            }
        }
        if (view == this.f3264O_0022) {
            f3242O_0028 = true;
            this.O_0040 = 21;
            O_0003();
            O_0008();
            return;
        }
        if (view == this.f3265O_0018) {
            f3242O_0028 = true;
            this.O_0040 = 22;
            O_0003();
            O_0008();
            return;
        }
        if (view == this.f3260O_0011) {
            float f = this.f3267O_0019;
            if (f < 1.0f) {
                this.f3267O_0019 = f + p_0023.O_0018.O_0004().f1512O_0105;
            } else if (f < p_0023.O_0018.O_0004().f1515O_0067) {
                this.f3267O_0019 += p_0023.O_0018.O_0004().f1513O_0124;
            } else if (this.f3267O_0019 < p_0023.O_0018.O_0004().f1511O_0074) {
                this.f3267O_0019 += p_0023.O_0018.O_0004().f1514O_0134;
            } else {
                this.f3267O_0019 = p_0023.O_0018.O_0004().f1510O_0046;
            }
            livePlayActivity.f2970O_0003.setSpeed(this.f3267O_0019);
            this.f3260O_0011.setText(this.f3267O_0019 + "倍速");
            LivePlayActivity.f2958O_0069.getClass();
            p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
            Float fValueOf = Float.valueOf(this.f3267O_0019);
            o_0018O_0004.getClass();
            Hawk.put("GET_VIDEO_SPEED", fValueOf);
            O_0005();
            return;
        }
        if (view == this.f3261O_0015) {
            livePlayActivity.setRequestedOrientation(livePlayActivity.getResources().getConfiguration().orientation != 2 ? 6 : 7);
            return;
        }
        if (view != this.f3262O_0016) {
            if (view == this.f3258O_0013) {
                O_0042 o_00422 = LivePlayActivity.O_0082;
                if (o_00422 == null) {
                    return;
                }
                o_00422.O_0004((p_0004.O_0007.f190O_0002 + 1) % 7);
                this.f3258O_0013.setText(p_0004.O_0007.O_0016());
                return;
            }
            if (view != this.f3259O_0004 || (o_0042 = LivePlayActivity.O_0082) == null) {
                return;
            }
            o_0042.O_0011((p_0004.O_0007.f191O_0003 + 1) % 7);
            this.f3259O_0004.setText(p_0004.O_0007.O_0015());
            return;
        }
        if (this.f3269O_0025 == null) {
            O_0071 o_0071 = new O_0071();
            o_0071.f3236O_0001 = livePlayActivity;
            View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_seekbar_channel, (ViewGroup) null, false);
            CustomRecyclerView customRecyclerView = (CustomRecyclerView) viewInflate.findViewById(R.id.seekbar_channel_gridView);
            o_0071.f3237O_0002 = customRecyclerView;
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.mChannelLayout);
            o_0071.f3241O_0009 = linearLayout;
            linearLayout.setBackground(p_0023.O_0002.f1357O_0014);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -1);
            o_0071.f3239O_0006 = popupWindow;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            o_0071.f3239O_0006.setFocusable(true);
            o_0071.f3239O_0006.setOutsideTouchable(true);
            o_0071.f3239O_0006.setClippingEnabled(false);
            if (!o_0071.f3239O_0006.isShowing()) {
                o_0071.f3239O_0006.setAnimationStyle(R.style.Set_Group_PopupAnimation);
            }
            O_0101 o_0101 = new O_0101(livePlayActivity);
            o_0071.f3238O_0003 = o_0101;
            customRecyclerView.setAdapter(o_0101);
            o_0071.f3238O_0003.setOnItemClickListener(new p_0023.O_0019(o_0071, 19));
            this.f3269O_0025 = o_0071;
        }
        O_0101 o_01012 = this.f3269O_0025.f3238O_0003;
        ArrayList arrayListO_0005 = p_0051.O_0001.O_0002().O_0005(O_0015.f3052O_0039, O_0015.f3053O_0042);
        ArrayList arrayList = o_01012.f1286O_0003;
        arrayList.clear();
        arrayList.addAll(arrayListO_0005);
        o_01012.notifyDataSetChanged();
        O_0071 o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001 = this.f3269O_0025;
        LivePlayActivity livePlayActivity2 = o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3236O_0001;
        if (livePlayActivity2.O_0017()) {
            i2 = p_0023.O_0022.f1438O_0005;
            i = 9;
        } else {
            Point point = new Point();
            livePlayActivity2.getWindowManager().getDefaultDisplay().getSize(point);
            int i3 = point.y;
            int i4 = p_0023.O_0022.f1437O_0006;
            int i5 = i3 / i4;
            int i6 = i4 * i5;
            i = i5;
            i2 = i6;
        }
        int iMax = Math.max(0, O_0015.f3054O_0047 - (i / 2));
        CustomRecyclerView customRecyclerView2 = o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3237O_0002;
        customRecyclerView2.O_0006(iMax);
        ViewGroup.LayoutParams layoutParams = customRecyclerView2.getLayoutParams();
        layoutParams.height = i2;
        customRecyclerView2.setLayoutParams(layoutParams);
        if (o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3240O_0005 == null) {
            o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3240O_0005 = new TextView(livePlayActivity2);
        }
        o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3240O_0005.setTextSize(0, p_0023.O_0022.f1435O_0002 + p_0023.O_0018.O_0004().O_0008());
        LinearLayout linearLayout2 = o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3241O_0009;
        ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
        if (p_0023.O_0018.O_0004().O_0040()) {
            layoutParams2.width = (int) o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3240O_0005.getPaint().measureText("频道节目列表的宽度测量图标");
        } else {
            layoutParams2.width = (int) o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3240O_0005.getPaint().measureText("频道节目列表的宽度测");
        }
        linearLayout2.setLayoutParams(layoutParams2);
        if (p_0023.O_0018.O_0004().O_0007() != 2) {
            livePlayActivity2.O_0012(true, o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3239O_0006.getContentView());
        }
        o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3239O_0006.update();
        o0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0001.f3239O_0006.showAtLocation(livePlayActivity2.f2970O_0003, 8388629, 0, 0);
        customRecyclerView2.setSelection(O_0015.f3054O_0047);
        this.f3252O_0009.dismiss();
        PopupWindow popupWindow2 = LivePlayActivity.f2958O_0069.f3089O_0025;
        if (popupWindow2 == null || !popupWindow2.isShowing()) {
            return;
        }
        LivePlayActivity.f2958O_0069.f3089O_0025.dismiss();
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view == this.f3255O_0007) {
            if (keyEvent.getAction() == 0) {
                if (i == 21 || i == 22) {
                    f3242O_0028 = true;
                    this.O_0040 = i;
                    O_0003();
                } else if (i == 23 || i == 66) {
                    LivePlayActivity livePlayActivity = this.f3247O_0001;
                    if (livePlayActivity.f2970O_0003.isPlaying()) {
                        this.f3263O_0017.setImageResource(R.drawable.icon_play_start);
                        livePlayActivity.f2970O_0003.pause();
                        this.f3266O_0021.removeCallbacks(this.f3270O_0031);
                    } else {
                        this.f3263O_0017.setImageResource(R.drawable.icon_play_pause);
                        livePlayActivity.f2970O_0003.start();
                    }
                } else if (i == 20) {
                    this.f3260O_0011.requestFocus();
                }
            } else if (keyEvent.getAction() == 1 && f3242O_0028 && (i == 21 || i == 22)) {
                O_0008();
            }
        } else if (view == this.f3260O_0011) {
            if (keyEvent.getAction() == 0) {
                if (i == 19) {
                    this.f3255O_0007.requestFocus();
                } else if (i == 22) {
                    this.f3261O_0015.requestFocus();
                } else if (i == 21 && this.f3259O_0004.getVisibility() == 0) {
                    this.f3259O_0004.requestFocus();
                }
            }
        } else if (view == this.f3261O_0015) {
            if (keyEvent.getAction() == 0) {
                if (i == 19) {
                    this.f3255O_0007.requestFocus();
                } else if (i == 21) {
                    this.f3260O_0011.requestFocus();
                } else if (i == 22) {
                    this.f3262O_0016.requestFocus();
                }
            }
        } else if (view == this.f3262O_0016) {
            if (keyEvent.getAction() == 0) {
                if (i == 19) {
                    this.f3255O_0007.requestFocus();
                } else if (i == 21) {
                    this.f3261O_0015.requestFocus();
                }
            }
        } else if (view == this.f3258O_0013) {
            if (keyEvent.getAction() == 0) {
                if (i == 19) {
                    this.f3255O_0007.requestFocus();
                } else if (i == 22 && this.f3259O_0004.getVisibility() == 0) {
                    this.f3259O_0004.requestFocus();
                }
            }
        } else if (view == this.f3259O_0004 && keyEvent.getAction() == 0) {
            if (i == 19) {
                this.f3255O_0007.requestFocus();
            } else if (i == 21) {
                if (this.f3258O_0013.getVisibility() == 0) {
                    this.f3258O_0013.requestFocus();
                }
            } else if (i == 22) {
                this.f3260O_0011.requestFocus();
            }
        }
        O_0005();
        return true;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (view.getId() != R.id.speedSetting) {
            return true;
        }
        this.f3267O_0019 = 1.0f;
        this.f3247O_0001.f2970O_0003.setSpeed(1.0f);
        this.f3260O_0011.setText(this.f3267O_0019 + "倍速");
        LivePlayActivity.f2958O_0069.getClass();
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        Float fValueOf = Float.valueOf(this.f3267O_0019);
        o_0018O_0004.getClass();
        Hawk.put("GET_VIDEO_SPEED", fValueOf);
        return true;
    }
}
