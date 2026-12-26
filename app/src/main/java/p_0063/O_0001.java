package p_0063;

import p_0026.O_0008;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.Map;
import xyz.doikki.videoplayer.controller.BaseVideoController;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.controller.IGestureComponent;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 extends BaseVideoController implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, View.OnTouchListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public GestureDetector f1022O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public AudioManager f1023O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1024O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1025O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f1026O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f1027O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f1028O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f1029O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public boolean f1030O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f1031O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public boolean f1032O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f1033O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public int f1034O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final Handler f1035O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public boolean f1036O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public LinearLayout f1037O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public LinearLayout f1038O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public ProgressBar f1039O_0022;

    public O_0001(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        this.f1024O_0003 = true;
        this.f1031O_0012 = true;
        this.f1036O_0015 = true;
        p_0015.O_0001 o_0001 = new p_0015.O_0001(this, 2);
        Handler handler = new Handler(new O_0008(this, 1));
        this.f1035O_0011 = handler;
        handler.post(o_0001);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void initView() {
        super.initView();
        this.f1023O_0002 = (AudioManager) getContext().getSystemService("audio");
        this.f1022O_0001 = new GestureDetector(getContext(), this);
        setOnTouchListener(this);
        this.f1037O_0016 = (LinearLayout) findViewWithTag("dialog_volume");
        this.f1038O_0017 = (LinearLayout) findViewWithTag("dialog_brightness");
        this.f1039O_0022 = (ProgressBar) findViewWithTag("progressbar_volume");
    }

    public final boolean isInPlaybackState() {
        int i;
        return (this.mControlWrapper == null || (i = this.f1034O_0004) == -1 || i == 0 || i == 1 || i == 2 || i == 8 || i == 5) ? false : true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        if (!this.f1036O_0015 || isLocked() || !isInPlaybackState()) {
            return true;
        }
        togglePlay();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (isInPlaybackState() && this.f1024O_0003 && !PlayerUtils.isEdge(getContext(), motionEvent)) {
            this.f1025O_0006 = this.f1023O_0002.getStreamVolume(3);
            Activity activityScanForActivity = PlayerUtils.scanForActivity(getContext());
            if (activityScanForActivity != null) {
                float f = activityScanForActivity.getWindow().getAttributes().screenBrightness;
            }
            this.f1027O_0009 = true;
            this.f1028O_0008 = false;
            this.f1029O_0010 = false;
            this.f1030O_0007 = false;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (isInPlaybackState() && this.f1024O_0003 && this.f1033O_0013 && !isLocked() && !PlayerUtils.isEdge(getContext(), motionEvent)) {
            float x = motionEvent.getX() - motionEvent2.getX();
            float y = motionEvent.getY() - motionEvent2.getY();
            if (this.f1027O_0009) {
                boolean z = Math.abs(f) >= Math.abs(f2);
                this.f1028O_0008 = z;
                if (!z) {
                    if (motionEvent2.getX() < PlayerUtils.getScreenWidth(getContext(), true) / 2) {
                        this.f1030O_0007 = true;
                    } else {
                        this.f1029O_0010 = true;
                    }
                }
                if (this.f1028O_0008) {
                    this.f1028O_0008 = this.f1031O_0012;
                }
                if (this.f1028O_0008 || this.f1029O_0010 || this.f1030O_0007) {
                    Iterator<Map.Entry<IControlComponent, Boolean>> it = this.mControlComponents.entrySet().iterator();
                    while (it.hasNext()) {
                        IControlComponent key = it.next().getKey();
                        if (key instanceof IGestureComponent) {
                            ((IGestureComponent) key).onStartSlide();
                        }
                    }
                }
                this.f1027O_0009 = false;
            }
            if (this.f1028O_0008) {
                int measuredWidth = getMeasuredWidth();
                int duration = (int) this.mControlWrapper.getDuration();
                int currentPosition = (int) this.mControlWrapper.getCurrentPosition();
                int i = (int) ((((-x) / measuredWidth) * 120000.0f) + currentPosition);
                if (i > duration) {
                    i = duration;
                }
                int i2 = i >= 0 ? i : 0;
                Iterator<Map.Entry<IControlComponent, Boolean>> it2 = this.mControlComponents.entrySet().iterator();
                while (it2.hasNext()) {
                    IControlComponent key2 = it2.next().getKey();
                    if (key2 instanceof IGestureComponent) {
                        ((IGestureComponent) key2).onPositionChange(i2, currentPosition, duration);
                    }
                }
                this.f1026O_0005 = i2;
            } else if (!this.f1029O_0010 && this.f1030O_0007) {
                float streamMaxVolume = this.f1023O_0002.getStreamMaxVolume(3);
                float measuredHeight = this.f1025O_0006 + (((y * 2.0f) / getMeasuredHeight()) * streamMaxVolume);
                if (measuredHeight > streamMaxVolume) {
                    measuredHeight = streamMaxVolume;
                }
                if (measuredHeight < 0.0f) {
                    measuredHeight = 0.0f;
                }
                int i3 = (int) ((measuredHeight / streamMaxVolume) * 100.0f);
                this.f1023O_0002.setStreamVolume(3, (int) measuredHeight, 0);
                Iterator<Map.Entry<IControlComponent, Boolean>> it3 = this.mControlComponents.entrySet().iterator();
                while (it3.hasNext()) {
                    IControlComponent key3 = it3.next().getKey();
                    if (key3 instanceof IGestureComponent) {
                        ((IGestureComponent) key3).onVolumeChange(i3);
                    }
                }
                this.f1039O_0022.setProgress(i3);
                Message messageObtain = Message.obtain();
                messageObtain.what = TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM;
                messageObtain.obj = p_0008.O_0001.O_0009(i3, "音量 ", "%");
                Handler handler = this.f1035O_0011;
                handler.sendMessage(messageObtain);
                handler.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                handler.sendEmptyMessageDelayed(TbsListener.ErrorCode.APK_PATH_ERROR, 600L);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (!isInPlaybackState()) {
            return true;
        }
        this.mControlWrapper.toggleShowState();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f1022O_0001.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f1022O_0001.onTouchEvent(motionEvent)) {
            int action = motionEvent.getAction();
            if (action == 1) {
                stopSlide();
                int i = this.f1026O_0005;
                if (i > 0) {
                    this.mControlWrapper.seekTo(i);
                    this.f1026O_0005 = 0;
                }
            } else if (action == 3) {
                stopSlide();
                this.f1026O_0005 = 0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCanChangePosition(boolean z) {
        this.f1031O_0012 = z;
    }

    public void setDoubleTapTogglePlayEnabled(boolean z) {
        this.f1036O_0015 = z;
    }

    public void setEnableInNormal(boolean z) {
        this.f1032O_0014 = z;
    }

    public void setGestureEnabled(boolean z) {
        this.f1024O_0003 = z;
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void setPlayState(int i) {
        super.setPlayState(i);
        this.f1034O_0004 = i;
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public void setPlayerState(int i) {
        super.setPlayerState(i);
        if (i == 10) {
            this.f1033O_0013 = this.f1032O_0014;
        } else if (i == 11) {
            this.f1033O_0013 = true;
        }
    }

    public final void stopSlide() {
        Iterator<Map.Entry<IControlComponent, Boolean>> it = this.mControlComponents.entrySet().iterator();
        while (it.hasNext()) {
            IControlComponent key = it.next().getKey();
            if (key instanceof IGestureComponent) {
                ((IGestureComponent) key).onStopSlide();
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
