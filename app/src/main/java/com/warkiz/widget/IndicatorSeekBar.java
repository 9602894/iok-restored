package com.warkiz.widget;

import p_0008.O_0001;
import p_0067.O_0002;
import p_0067.O_0003;
import p_0067.O_0006;
import p_0067.O_0005;
import p_0067.O_0009;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.github.warkiz.widget.indicatorseekbar.R$styleable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public class IndicatorSeekBar extends View {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f3874O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Paint f3875O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final TextPaint f3876O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0005 f3877O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Rect f3878O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public float f3879O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public float f3880O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public float f3881O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public float f3882O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final boolean f3883O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0009 f3884O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public int f3885O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public int f3886O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public int f3887O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public int f3888O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public float f3889O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public float f3890O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f3891O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public float f3892O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public float f3893O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public float f3894O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public final boolean f3895O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public int f3896O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public boolean f3897O_0031;
    public final boolean O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public final boolean f3898O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public float[] f3899O_0028;
    public boolean O_0029;

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public final boolean f3900O_0030;

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public final int f3901O_0038;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public String[] f3902O_0041;

    /* JADX INFO: renamed from: O_0055, reason: collision with root package name */
    public float[] f3903O_0055;

    /* JADX INFO: renamed from: O_0043, reason: collision with root package name */
    public float[] f3904O_0043;

    /* JADX INFO: renamed from: O_0032, reason: collision with root package name */
    public float f3905O_0032;

    /* JADX INFO: renamed from: O_0035, reason: collision with root package name */
    public final int f3906O_0035;

    /* JADX INFO: renamed from: O_0053, reason: collision with root package name */
    public final Typeface f3907O_0053;

    /* JADX INFO: renamed from: O_0050, reason: collision with root package name */
    public int f3908O_0050;

    /* JADX INFO: renamed from: O_0061, reason: collision with root package name */
    public int f3909O_0061;

    /* JADX INFO: renamed from: O_0083, reason: collision with root package name */
    public int f3910O_0083;

    /* JADX INFO: renamed from: O_0045, reason: collision with root package name */
    public final CharSequence[] f3911O_0045;

    /* JADX INFO: renamed from: O_0086, reason: collision with root package name */
    public final O_0003 f3912O_0086;

    /* JADX INFO: renamed from: O_0057, reason: collision with root package name */
    public final int f3913O_0057;

    /* JADX INFO: renamed from: O_0070, reason: collision with root package name */
    public final int f3914O_0070;

    /* JADX INFO: renamed from: O_0084, reason: collision with root package name */
    public boolean f3915O_0084;

    /* JADX INFO: renamed from: O_0075, reason: collision with root package name */
    public final int f3916O_0075;

    /* JADX INFO: renamed from: O_0051, reason: collision with root package name */
    public final View f3917O_0051;

    /* JADX INFO: renamed from: O_0071, reason: collision with root package name */
    public final View f3918O_0071;

    /* JADX INFO: renamed from: O_0033, reason: collision with root package name */
    public final int f3919O_0033;

    /* JADX INFO: renamed from: O_0073, reason: collision with root package name */
    public String f3920O_0073;

    /* JADX INFO: renamed from: O_0076, reason: collision with root package name */
    public float[] f3921O_0076;

    /* JADX INFO: renamed from: O_0063, reason: collision with root package name */
    public int f3922O_0063;

    /* JADX INFO: renamed from: O_0039, reason: collision with root package name */
    public int f3923O_0039;

    /* JADX INFO: renamed from: O_0042, reason: collision with root package name */
    public int f3924O_0042;

    /* JADX INFO: renamed from: O_0047, reason: collision with root package name */
    public float f3925O_0047;

    /* JADX INFO: renamed from: O_0060, reason: collision with root package name */
    public Bitmap f3926O_0060;

    /* JADX INFO: renamed from: O_0037, reason: collision with root package name */
    public Bitmap f3927O_0037;

    /* JADX INFO: renamed from: O_0044, reason: collision with root package name */
    public Drawable f3928O_0044;

    /* JADX INFO: renamed from: O_0023, reason: collision with root package name */
    public final int f3929O_0023;

    /* JADX INFO: renamed from: O_0056, reason: collision with root package name */
    public final boolean f3930O_0056;

    /* JADX INFO: renamed from: O_0089, reason: collision with root package name */
    public final boolean f3931O_0089;

    /* JADX INFO: renamed from: O_0091, reason: collision with root package name */
    public final int f3932O_0091;

    /* JADX INFO: renamed from: O_0094, reason: collision with root package name */
    public final boolean f3933O_0094;

    /* JADX INFO: renamed from: O_0069, reason: collision with root package name */
    public final RectF f3934O_0069;
    public final RectF O_0082;

    /* JADX INFO: renamed from: O_0064, reason: collision with root package name */
    public final int f3935O_0064;

    /* JADX INFO: renamed from: O_0092, reason: collision with root package name */
    public final int f3936O_0092;

    /* JADX INFO: renamed from: O_0077, reason: collision with root package name */
    public final int f3937O_0077;

    /* JADX INFO: renamed from: O_0100, reason: collision with root package name */
    public final int f3938O_0100;

    /* JADX INFO: renamed from: O_0101, reason: collision with root package name */
    public float f3939O_0101;

    /* JADX INFO: renamed from: O_0117, reason: collision with root package name */
    public float f3940O_0117;

    /* JADX INFO: renamed from: O_0126, reason: collision with root package name */
    public Bitmap f3941O_0126;

    /* JADX INFO: renamed from: O_0113, reason: collision with root package name */
    public int f3942O_0113;

    /* JADX INFO: renamed from: O_0046, reason: collision with root package name */
    public final int f3943O_0046;

    /* JADX INFO: renamed from: O_0074, reason: collision with root package name */
    public Drawable f3944O_0074;

    /* JADX INFO: renamed from: O_0105, reason: collision with root package name */
    public Bitmap f3945O_0105;

    /* JADX INFO: renamed from: O_0124, reason: collision with root package name */
    public int f3946O_0124;

    /* JADX INFO: renamed from: O_0134, reason: collision with root package name */
    public final boolean f3947O_0134;

    /* JADX INFO: renamed from: O_0067, reason: collision with root package name */
    public float f3948O_0067;

    /* JADX INFO: renamed from: O_0171, reason: collision with root package name */
    public final int f3949O_0171;

    /* JADX INFO: renamed from: O_0065, reason: collision with root package name */
    public boolean f3950O_0065;

    public IndicatorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2;
        float f;
        this.f3881O_0010 = -1.0f;
        this.f3882O_0007 = -1.0f;
        this.f3896O_0025 = 1;
        this.f3874O_0001 = context;
        int color = Color.parseColor("#FF4081");
        int color2 = Color.parseColor("#FFFFFF");
        int color3 = Color.parseColor("#D7D7D7");
        int color4 = Color.parseColor("#FF4081");
        int color5 = Color.parseColor("#FF4081");
        int color6 = Color.parseColor("#FF4081");
        int color7 = Color.parseColor("#FF4081");
        Typeface typeface = Typeface.DEFAULT;
        int color8 = Color.parseColor("#FF4081");
        int i = (int) ((context.getResources().getDisplayMetrics().scaledDensity * 14.0f) + 0.5f);
        int iO_0017 = O_0007.O_0017(context, 2.0f);
        int iO_00172 = O_0007.O_0017(context, 2.0f);
        int iO_00173 = O_0007.O_0017(context, 10.0f);
        int i2 = (int) ((13.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
        int iO_00174 = O_0007.O_0017(context, 14.0f);
        if (attributeSet == null) {
            this.f3892O_0018 = 100.0f;
            this.f3893O_0021 = 0.0f;
            this.f3894O_0019 = 0.0f;
            this.f3895O_0020 = false;
            this.f3922O_0063 = 0;
            this.f3898O_0026 = false;
            this.O_0029 = false;
            this.f3897O_0031 = true;
            this.f3883O_0012 = false;
            this.O_0040 = false;
            this.f3919O_0033 = 2;
            this.f3913O_0057 = color;
            this.f3914O_0070 = color2;
            this.f3916O_0075 = i;
            this.f3917O_0051 = null;
            this.f3918O_0071 = null;
            this.f3935O_0064 = iO_0017;
            this.f3937O_0077 = color3;
            this.f3936O_0092 = iO_00172;
            this.f3938O_0100 = color4;
            this.f3933O_0094 = false;
            this.f3943O_0046 = iO_00174;
            this.f3944O_0074 = null;
            this.f3949O_0171 = color5;
            O_0004(null, color6);
            this.f3947O_0134 = false;
            this.f3929O_0023 = 0;
            this.f3932O_0091 = iO_00173;
            this.f3928O_0044 = null;
            this.f3930O_0056 = false;
            this.f3931O_0089 = false;
            O_0015(null, color8);
            this.f3900O_0030 = false;
            this.f3906O_0035 = i2;
            this.f3911O_0045 = null;
            this.f3907O_0053 = typeface;
            O_0016(null, color7);
            context2 = context;
        } else {
            context2 = context;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.IndicatorSeekBar);
            this.f3892O_0018 = typedArrayObtainStyledAttributes.getFloat(R$styleable.IndicatorSeekBar_isb_max, 100.0f);
            this.f3893O_0021 = typedArrayObtainStyledAttributes.getFloat(R$styleable.IndicatorSeekBar_isb_min, 0.0f);
            this.f3894O_0019 = typedArrayObtainStyledAttributes.getFloat(R$styleable.IndicatorSeekBar_isb_progress, 0.0f);
            this.f3895O_0020 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_progress_value_float, false);
            this.f3897O_0031 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_user_seekable, true);
            this.f3883O_0012 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_clear_default_padding, false);
            this.O_0040 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_only_thumb_draggable, false);
            this.f3898O_0026 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_seek_smoothly, false);
            this.O_0029 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_r2l, false);
            this.f3935O_0064 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_track_background_size, iO_0017);
            this.f3936O_0092 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_track_progress_size, iO_00172);
            this.f3937O_0077 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorSeekBar_isb_track_background_color, color3);
            this.f3938O_0100 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorSeekBar_isb_track_progress_color, color4);
            this.f3933O_0094 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_track_rounded_corners, false);
            this.f3943O_0046 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_thumb_size, iO_00174);
            this.f3944O_0074 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.IndicatorSeekBar_isb_thumb_drawable);
            this.f3950O_0065 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_thumb_adjust_auto, true);
            O_0004(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.IndicatorSeekBar_isb_thumb_color), color6);
            this.f3947O_0134 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_show_thumb_text, false);
            this.f3949O_0171 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorSeekBar_isb_thumb_text_color, color5);
            this.f3922O_0063 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorSeekBar_isb_ticks_count, 0);
            this.f3929O_0023 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorSeekBar_isb_show_tick_marks_type, 0);
            this.f3932O_0091 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_tick_marks_size, iO_00173);
            O_0015(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.IndicatorSeekBar_isb_tick_marks_color), color8);
            this.f3928O_0044 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.IndicatorSeekBar_isb_tick_marks_drawable);
            this.f3931O_0089 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_tick_marks_swept_hide, false);
            this.f3930O_0056 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_tick_marks_ends_hide, false);
            this.f3900O_0030 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.IndicatorSeekBar_isb_show_tick_texts, false);
            this.f3906O_0035 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_tick_texts_size, i2);
            O_0016(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.IndicatorSeekBar_isb_tick_texts_color), color7);
            this.f3911O_0045 = typedArrayObtainStyledAttributes.getTextArray(R$styleable.IndicatorSeekBar_isb_tick_texts_array);
            int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorSeekBar_isb_tick_texts_typeface, -1);
            if (i3 == 0) {
                this.f3907O_0053 = typeface;
            } else if (i3 == 1) {
                this.f3907O_0053 = Typeface.MONOSPACE;
            } else if (i3 == 2) {
                this.f3907O_0053 = Typeface.SANS_SERIF;
            } else if (i3 == 3) {
                this.f3907O_0053 = Typeface.SERIF;
            } else if (typeface == null) {
                this.f3907O_0053 = typeface;
            } else {
                this.f3907O_0053 = typeface;
            }
            this.f3919O_0033 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorSeekBar_isb_show_indicator, 2);
            this.f3913O_0057 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorSeekBar_isb_indicator_color, color);
            this.f3916O_0075 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.IndicatorSeekBar_isb_indicator_text_size, i);
            this.f3914O_0070 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorSeekBar_isb_indicator_text_color, color2);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.IndicatorSeekBar_isb_indicator_content_layout, 0);
            if (resourceId > 0) {
                this.f3917O_0051 = View.inflate(context2, resourceId, null);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.IndicatorSeekBar_isb_indicator_top_content_layout, 0);
            if (resourceId2 > 0) {
                this.f3918O_0071 = View.inflate(context2, resourceId2, null);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        O_0007();
        int i4 = this.f3935O_0064;
        int i5 = this.f3936O_0092;
        if (i4 > i5) {
            this.f3935O_0064 = i5;
        }
        if (this.f3944O_0074 == null) {
            f = 2.0f;
            float f2 = this.f3943O_0046 / 2.0f;
            this.f3939O_0101 = f2;
            this.f3940O_0117 = f2 * 1.2f;
        } else {
            f = 2.0f;
            float fMin = Math.min(O_0007.O_0017(context2, 30.0f), this.f3943O_0046) / 2.0f;
            this.f3939O_0101 = fMin;
            this.f3940O_0117 = fMin;
        }
        if (this.f3928O_0044 == null) {
            this.f3925O_0047 = this.f3932O_0091 / f;
        } else {
            this.f3925O_0047 = Math.min(O_0007.O_0017(context2, 30.0f), this.f3932O_0091) / f;
        }
        this.f3879O_0009 = Math.max(this.f3940O_0117, this.f3925O_0047) * f;
        if (this.f3875O_0002 == null) {
            this.f3875O_0002 = new Paint();
        }
        if (this.f3933O_0094) {
            this.f3875O_0002.setStrokeCap(Paint.Cap.ROUND);
        }
        this.f3875O_0002.setAntiAlias(true);
        int i6 = this.f3935O_0064;
        if (i6 > this.f3936O_0092) {
            this.f3936O_0092 = i6;
        }
        if (this.f3947O_0134 || (this.f3922O_0063 != 0 && this.f3900O_0030)) {
            if (this.f3876O_0003 == null) {
                TextPaint textPaint = new TextPaint();
                this.f3876O_0003 = textPaint;
                textPaint.setAntiAlias(true);
                this.f3876O_0003.setTextAlign(Paint.Align.CENTER);
                this.f3876O_0003.setTextSize(this.f3906O_0035);
            }
            if (this.f3878O_0005 == null) {
                this.f3878O_0005 = new Rect();
            }
            this.f3876O_0003.setTypeface(this.f3907O_0053);
            this.f3876O_0003.getTextBounds("j", 0, 1, this.f3878O_0005);
            this.f3901O_0038 = this.f3878O_0005.height() + ((int) ((3.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        }
        this.f3880O_0008 = this.f3894O_0019;
        O_0002();
        this.f3934O_0069 = new RectF();
        this.O_0082 = new RectF();
        if (!this.f3883O_0012) {
            int iO_00175 = O_0007.O_0017(context2, 16.0f);
            if (getPaddingLeft() == 0) {
                setPadding(iO_00175, getPaddingTop(), getPaddingRight(), getPaddingBottom());
            }
            if (getPaddingRight() == 0) {
                setPadding(getPaddingLeft(), getPaddingTop(), iO_00175, getPaddingBottom());
            }
        }
        int i7 = this.f3919O_0033;
        if (i7 != 0 && this.f3912O_0086 == null) {
            O_0003 o_0003 = new O_0003(context, this, this.f3913O_0057, i7, this.f3916O_0075, this.f3914O_0070, this.f3917O_0051, this.f3918O_0071);
            this.f3912O_0086 = o_0003;
            this.f3917O_0051 = o_0003.f1661O_0013;
        }
    }

    private float getAmplitude() {
        float f = this.f3892O_0018;
        float f2 = this.f3893O_0021;
        if (f - f2 > 0.0f) {
            return f - f2;
        }
        return 1.0f;
    }

    private int getClosestIndex() {
        float fAbs = Math.abs(this.f3892O_0018 - this.f3893O_0021);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.f3899O_0028;
            if (i >= fArr.length) {
                return i2;
            }
            float fAbs2 = Math.abs(fArr[i] - this.f3894O_0019);
            if (fAbs2 <= fAbs) {
                i2 = i;
                fAbs = fAbs2;
            }
            i++;
        }
    }

    private int getLeftSideTickColor() {
        return this.O_0029 ? this.f3923O_0039 : this.f3924O_0042;
    }

    private int getLeftSideTickTextsColor() {
        return this.O_0029 ? this.f3909O_0061 : this.f3908O_0050;
    }

    private int getLeftSideTrackSize() {
        return this.O_0029 ? this.f3935O_0064 : this.f3936O_0092;
    }

    private int getRightSideTickColor() {
        return this.O_0029 ? this.f3924O_0042 : this.f3923O_0039;
    }

    private int getRightSideTickTextsColor() {
        return this.O_0029 ? this.f3908O_0050 : this.f3909O_0061;
    }

    private int getRightSideTrackSize() {
        return this.O_0029 ? this.f3936O_0092 : this.f3935O_0064;
    }

    private float getThumbCenterX() {
        return this.O_0029 ? this.O_0082.right : this.f3934O_0069.right;
    }

    private int getThumbPosOnTick() {
        if (this.f3922O_0063 != 0) {
            return Math.round((getThumbCenterX() - this.f3885O_0013) / this.f3890O_0017);
        }
        return 0;
    }

    private float getThumbPosOnTickFloat() {
        if (this.f3922O_0063 != 0) {
            return (getThumbCenterX() - this.f3885O_0013) / this.f3890O_0017;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeekListener(boolean z) {
        String[] strArr;
        if (this.f3877O_0006 == null) {
            return;
        }
        if (this.f3895O_0020) {
            if (this.f3880O_0008 == this.f3894O_0019) {
                return;
            }
        } else if (Math.round(this.f3880O_0008) == Math.round(this.f3894O_0019)) {
            return;
        }
        O_0005 o_0005 = this.f3877O_0006;
        if (this.f3884O_0014 == null) {
            O_0009 o_0009 = new O_0009();
            o_0009.f1667O_0001 = this;
            this.f3884O_0014 = o_0009;
        }
        this.f3884O_0014.f1668O_0002 = getProgress();
        O_0009 o_00092 = this.f3884O_0014;
        getProgressFloat();
        o_00092.getClass();
        this.f3884O_0014.f1669O_0003 = z;
        if (this.f3922O_0063 > 2) {
            int thumbPosOnTick = getThumbPosOnTick();
            if (this.f3900O_0030 && (strArr = this.f3902O_0041) != null) {
                O_0009 o_00093 = this.f3884O_0014;
                String str = strArr[thumbPosOnTick];
                o_00093.getClass();
            }
            if (this.O_0029) {
                this.f3884O_0014.getClass();
            } else {
                this.f3884O_0014.getClass();
            }
        }
        o_0005.O_0006(this.f3884O_0014);
    }

    public final void O_0002() {
        int i = this.f3922O_0063;
        if (i < 0 || i > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between (0-50), Now is " + this.f3922O_0063);
        }
        if (i == 0) {
            return;
        }
        this.f3921O_0076 = new float[i];
        if (this.f3900O_0030) {
            this.f3904O_0043 = new float[i];
            this.f3903O_0055 = new float[i];
        }
        this.f3899O_0028 = new float[i];
        int i2 = 0;
        while (true) {
            float[] fArr = this.f3899O_0028;
            if (i2 >= fArr.length) {
                return;
            }
            float f = this.f3893O_0021;
            float f2 = (this.f3892O_0018 - f) * i2;
            int i3 = this.f3922O_0063;
            fArr[i2] = (f2 / (i3 + (-1) > 0 ? i3 - 1 : 1)) + f;
            i2++;
        }
    }

    public final void O_0003(Canvas canvas) {
        float thumbCenterX = getThumbCenterX();
        if (this.f3944O_0074 == null) {
            if (this.f3891O_0022) {
                this.f3875O_0002.setColor(this.f3946O_0124);
            } else {
                this.f3875O_0002.setColor(this.f3942O_0113);
            }
            canvas.drawCircle(thumbCenterX, this.f3934O_0069.top, this.f3891O_0022 ? this.f3940O_0117 : this.f3939O_0101, this.f3875O_0002);
            return;
        }
        if (this.f3941O_0126 == null || this.f3945O_0105 == null) {
            O_0013();
        }
        if (this.f3941O_0126 == null || this.f3945O_0105 == null) {
            throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
        }
        this.f3875O_0002.setAlpha(255);
        if (this.f3891O_0022) {
            Bitmap bitmap = this.f3945O_0105;
            canvas.drawBitmap(bitmap, thumbCenterX - (bitmap.getWidth() / 2.0f), this.f3934O_0069.top - (this.f3945O_0105.getHeight() / 2.0f), this.f3875O_0002);
        } else {
            Bitmap bitmap2 = this.f3941O_0126;
            canvas.drawBitmap(bitmap2, thumbCenterX - (bitmap2.getWidth() / 2.0f), this.f3934O_0069.top - (this.f3941O_0126.getHeight() / 2.0f), this.f3875O_0002);
        }
    }

    public final void O_0006(Canvas canvas) {
        Bitmap bitmap;
        if (this.f3922O_0063 != 0) {
            if (this.f3929O_0023 == 0 && this.f3928O_0044 == null) {
                return;
            }
            float thumbCenterX = getThumbCenterX();
            for (int i = 0; i < this.f3921O_0076.length; i++) {
                float thumbPosOnTickFloat = getThumbPosOnTickFloat();
                if ((!this.f3931O_0089 || thumbCenterX < this.f3921O_0076[i]) && ((!this.f3930O_0056 || (i != 0 && i != this.f3921O_0076.length - 1)) && (i != getThumbPosOnTick() || this.f3922O_0063 <= 2 || this.f3898O_0026))) {
                    float f = i;
                    if (f <= thumbPosOnTickFloat) {
                        this.f3875O_0002.setColor(getLeftSideTickColor());
                    } else {
                        this.f3875O_0002.setColor(getRightSideTickColor());
                    }
                    if (this.f3928O_0044 != null) {
                        if (this.f3927O_0037 == null || this.f3926O_0060 == null) {
                            O_0011();
                        }
                        Bitmap bitmap2 = this.f3927O_0037;
                        if (bitmap2 == null || (bitmap = this.f3926O_0060) == null) {
                            throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
                        }
                        if (f <= thumbPosOnTickFloat) {
                            canvas.drawBitmap(bitmap2, this.f3921O_0076[i] - (bitmap.getWidth() / 2.0f), this.f3934O_0069.top - (this.f3926O_0060.getHeight() / 2.0f), this.f3875O_0002);
                        } else {
                            canvas.drawBitmap(bitmap, this.f3921O_0076[i] - (bitmap.getWidth() / 2.0f), this.f3934O_0069.top - (this.f3926O_0060.getHeight() / 2.0f), this.f3875O_0002);
                        }
                    } else {
                        int i2 = this.f3929O_0023;
                        if (i2 == 1) {
                            canvas.drawCircle(this.f3921O_0076[i], this.f3934O_0069.top, this.f3925O_0047, this.f3875O_0002);
                        } else if (i2 == 3) {
                            int iO_0017 = O_0007.O_0017(this.f3874O_0001, 1.0f);
                            float leftSideTrackSize = thumbCenterX >= this.f3921O_0076[i] ? getLeftSideTrackSize() : getRightSideTrackSize();
                            float f2 = this.f3921O_0076[i];
                            float f3 = iO_0017;
                            float f4 = this.f3934O_0069.top;
                            float f5 = leftSideTrackSize / 2.0f;
                            canvas.drawRect(f2 - f3, f4 - f5, f2 + f3, f4 + f5, this.f3875O_0002);
                        } else if (i2 == 2) {
                            float f6 = this.f3921O_0076[i];
                            int i3 = this.f3932O_0091;
                            float f7 = this.f3934O_0069.top;
                            canvas.drawRect(f6 - (i3 / 2.0f), f7 - (i3 / 2.0f), (i3 / 2.0f) + f6, (i3 / 2.0f) + f7, this.f3875O_0002);
                        }
                    }
                }
            }
        }
    }

    public final void O_0005(Canvas canvas) {
        if (this.f3902O_0041 == null) {
            return;
        }
        float thumbPosOnTickFloat = getThumbPosOnTickFloat();
        for (int i = 0; i < this.f3902O_0041.length; i++) {
            if (i == getThumbPosOnTick() && i == thumbPosOnTickFloat) {
                this.f3876O_0003.setColor(this.f3910O_0083);
            } else if (i < thumbPosOnTickFloat) {
                this.f3876O_0003.setColor(getLeftSideTickTextsColor());
            } else {
                this.f3876O_0003.setColor(getRightSideTickTextsColor());
            }
            int length = this.O_0029 ? (this.f3902O_0041.length - i) - 1 : i;
            if (i == 0) {
                canvas.drawText(this.f3902O_0041[length], (this.f3903O_0055[length] / 2.0f) + this.f3904O_0043[i], this.f3905O_0032, this.f3876O_0003);
            } else {
                String[] strArr = this.f3902O_0041;
                if (i == strArr.length - 1) {
                    canvas.drawText(strArr[length], this.f3904O_0043[i] - (this.f3903O_0055[length] / 2.0f), this.f3905O_0032, this.f3876O_0003);
                } else {
                    canvas.drawText(strArr[length], this.f3904O_0043[i], this.f3905O_0032, this.f3876O_0003);
                }
            }
        }
    }

    public final void O_0009(Canvas canvas) {
        this.f3875O_0002.setColor(this.f3938O_0100);
        this.f3875O_0002.setStrokeWidth(this.f3936O_0092);
        RectF rectF = this.f3934O_0069;
        canvas.drawLine(rectF.left, rectF.top, rectF.right, rectF.bottom, this.f3875O_0002);
        this.f3875O_0002.setColor(this.f3937O_0077);
        this.f3875O_0002.setStrokeWidth(this.f3935O_0064);
        RectF rectF2 = this.O_0082;
        canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.f3875O_0002);
    }

    public final Bitmap O_0008(Drawable drawable, boolean z) {
        int intrinsicHeight;
        if (drawable == null) {
            return null;
        }
        int iO_0017 = O_0007.O_0017(this.f3874O_0001, 30.0f);
        if (drawable.getIntrinsicWidth() > iO_0017) {
            int i = z ? this.f3943O_0046 : this.f3932O_0091;
            intrinsicHeight = Math.round(((i * 1.0f) * drawable.getIntrinsicHeight()) / drawable.getIntrinsicWidth());
            if (i > iO_0017) {
                intrinsicHeight = Math.round(((iO_0017 * 1.0f) * drawable.getIntrinsicHeight()) / drawable.getIntrinsicWidth());
            } else {
                iO_0017 = i;
            }
        } else {
            iO_0017 = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iO_0017, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final String O_0010(float f) {
        char[] cArr;
        if (!this.f3895O_0020) {
            return String.valueOf(Math.round(f));
        }
        double d = f;
        int i = this.f3896O_0025;
        char[][] cArr2 = O_0002.f1649O_0001;
        int iAbs = Math.abs(i);
        double dPow = (Math.pow(10.0d, iAbs) * Math.abs(d)) + 0.5d;
        if (dPow > 9.99999999999999E14d || iAbs > 16) {
            String string = new BigDecimal(Double.toString(d)).setScale(Math.abs(iAbs), RoundingMode.HALF_UP).toString();
            if (iAbs == 0) {
                return string;
            }
            int length = string.length() - 1;
            while (length >= 0 && string.charAt(length) == '0') {
                length--;
            }
            String strSubstring = string.substring(0, length + 1);
            return strSubstring.charAt(strSubstring.length() - 1) == '.' ? O_0001.O_0006(1, 0, strSubstring) : strSubstring;
        }
        long jNextUp = (long) Math.nextUp(dPow);
        if (jNextUp < 1) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        char[] charArray = Long.toString(jNextUp).toCharArray();
        if (charArray.length > iAbs) {
            int length2 = charArray.length - 1;
            int length3 = charArray.length - iAbs;
            while (length2 >= length3 && charArray[length2] == '0') {
                length2--;
            }
            if (length2 >= length3) {
                cArr = new char[length2 + 2];
                System.arraycopy(charArray, 0, cArr, 0, length3);
                cArr[length3] = '.';
                System.arraycopy(charArray, length3, cArr, length3 + 1, (length2 - length3) + 1);
            } else {
                cArr = new char[length3];
                System.arraycopy(charArray, 0, cArr, 0, length3);
            }
        } else {
            int length4 = charArray.length - 1;
            while (length4 >= 0 && charArray[length4] == '0') {
                length4--;
            }
            char[] cArr3 = O_0002.f1649O_0001[iAbs - charArray.length];
            char[] cArrCopyOf = Arrays.copyOf(cArr3, cArr3.length + length4 + 1);
            System.arraycopy(charArray, 0, cArrCopyOf, cArr3.length, length4 + 1);
            cArr = cArrCopyOf;
        }
        return Math.signum(d) > 0.0d ? new String(cArr) : "-".concat(new String(cArr));
    }

    public final void O_0007() {
        float f = this.f3892O_0018;
        float f2 = this.f3893O_0021;
        if (f < f2) {
            throw new IllegalArgumentException("the Argument: MAX's value must be larger than MIN's.");
        }
        if (this.f3894O_0019 < f2) {
            this.f3894O_0019 = f2;
        }
        if (this.f3894O_0019 > f) {
            this.f3894O_0019 = f;
        }
    }

    public final void O_0012() {
        this.f3887O_0011 = getMeasuredWidth();
        this.f3885O_0013 = getPaddingStart();
        this.f3886O_0004 = getPaddingEnd();
        this.f3888O_0015 = getPaddingTop();
        float f = (this.f3887O_0011 - this.f3885O_0013) - this.f3886O_0004;
        this.f3889O_0016 = f;
        int i = this.f3922O_0063;
        this.f3890O_0017 = f / (i + (-1) > 0 ? i - 1 : 1);
    }

    public final void O_0014() {
        String strValueOf;
        int i = this.f3922O_0063;
        if (i == 0) {
            return;
        }
        if (this.f3900O_0030) {
            this.f3902O_0041 = new String[i];
        }
        int i2 = 0;
        while (i2 < this.f3921O_0076.length) {
            if (this.f3900O_0030) {
                String[] strArr = this.f3902O_0041;
                CharSequence[] charSequenceArr = this.f3911O_0045;
                if (charSequenceArr == null) {
                    strValueOf = O_0010(this.f3899O_0028[i2]);
                } else {
                    strValueOf = i2 < charSequenceArr.length ? String.valueOf(charSequenceArr[i2]) : "";
                }
                strArr[i2] = strValueOf;
                TextPaint textPaint = this.f3876O_0003;
                String str = this.f3902O_0041[i2];
                textPaint.getTextBounds(str, 0, str.length(), this.f3878O_0005);
                this.f3903O_0055[i2] = this.f3878O_0005.width();
                this.f3904O_0043[i2] = (this.f3890O_0017 * i2) + this.f3885O_0013;
            }
            this.f3921O_0076[i2] = (this.f3890O_0017 * i2) + this.f3885O_0013;
            i2++;
        }
    }

    public final void O_0013() {
        Drawable drawable = this.f3944O_0074;
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapO_0008 = O_0008(drawable, true);
            this.f3941O_0126 = bitmapO_0008;
            this.f3945O_0105 = bitmapO_0008;
            return;
        }
        try {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", null).invoke(stateListDrawable, null)).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.f3941O_0126 = O_0008((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                } else {
                    if (iArr[0] != 16842919) {
                        throw new IllegalArgumentException("the state of the selector thumb drawable is wrong!");
                    }
                    this.f3945O_0105 = O_0008((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008(this.f3944O_0074, true);
            this.f3941O_0126 = bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            this.f3945O_0105 = bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        }
    }

    public final void O_0004(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f3942O_0113 = i;
            this.f3946O_0124 = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f3942O_0113 = i2;
                this.f3946O_0124 = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.f3946O_0124 = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842919) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                        }
                        this.f3942O_0113 = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    public final void O_0011() {
        Drawable drawable = this.f3928O_0044;
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapO_0008 = O_0008(drawable, false);
            this.f3926O_0060 = bitmapO_0008;
            this.f3927O_0037 = bitmapO_0008;
            return;
        }
        StateListDrawable stateListDrawable = (StateListDrawable) drawable;
        try {
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", null).invoke(stateListDrawable, null)).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.f3926O_0060 = O_0008((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                } else {
                    if (iArr[0] != 16842913) {
                        throw new IllegalArgumentException("the state of the selector TickMarks drawable is wrong!");
                    }
                    this.f3927O_0037 = O_0008((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008(this.f3928O_0044, false);
            this.f3926O_0060 = bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            this.f3927O_0037 = bitmapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        }
    }

    public final void O_0015(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f3924O_0042 = i;
            this.f3923O_0039 = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f3924O_0042 = i2;
                this.f3923O_0039 = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.f3923O_0039 = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842913) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                        }
                        this.f3924O_0042 = iArr2[i3];
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Something wrong happened when parsing thumb selector color." + e.getMessage());
        }
    }

    public final void O_0016(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.f3909O_0061 = i;
            this.f3908O_0050 = i;
            this.f3910O_0083 = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.f3909O_0061 = i2;
                this.f3908O_0050 = i2;
                this.f3910O_0083 = i2;
                return;
            }
            if (iArr.length != 3) {
                throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
            }
            for (int i3 = 0; i3 < iArr.length; i3++) {
                int[] iArr3 = iArr[i3];
                if (iArr3.length == 0) {
                    this.f3909O_0061 = iArr2[i3];
                } else {
                    int i4 = iArr3[0];
                    if (i4 == 16842913) {
                        this.f3908O_0050 = iArr2[i3];
                    } else {
                        if (i4 != 16843623) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
                        }
                        this.f3910O_0083 = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    public final void O_0017(MotionEvent motionEvent) {
        View view;
        float x = motionEvent.getX();
        float fRound = this.f3885O_0013;
        if (x >= fRound) {
            float x2 = motionEvent.getX();
            fRound = this.f3887O_0011 - this.f3886O_0004;
            if (x2 <= fRound) {
                fRound = motionEvent.getX();
            }
        }
        if (this.f3922O_0063 > 2 && !this.f3898O_0026) {
            fRound = (this.f3890O_0017 * Math.round((fRound - this.f3885O_0013) / this.f3890O_0017)) + this.f3885O_0013;
        }
        if (this.O_0029) {
            fRound = (this.f3885O_0013 * 2) + (this.f3889O_0016 - fRound);
        }
        this.f3880O_0008 = this.f3894O_0019;
        float amplitude = (((fRound - this.f3885O_0013) * getAmplitude()) / this.f3889O_0016) + this.f3893O_0021;
        this.f3894O_0019 = amplitude;
        O_0018(amplitude);
        setSeekListener(true);
        invalidate();
        if (this.f3915O_0084) {
            O_0021();
            return;
        }
        O_0003 o_0003 = this.f3912O_0086;
        if (o_0003 == null) {
            return;
        }
        if (o_0003.f1654O_0005 == null && o_0003.f1659O_0012 != 0 && (view = o_0003.f1661O_0013) != null) {
            view.measure(0, 0);
            o_0003.f1654O_0005 = new PopupWindow(o_0003.f1661O_0013, -2, -2, false);
        }
        PopupWindow popupWindow = this.f3912O_0086.f1654O_0005;
        if (popupWindow == null || !popupWindow.isShowing()) {
            O_0003 o_00032 = this.f3912O_0086;
            float thumbCenterX = getThumbCenterX();
            IndicatorSeekBar indicatorSeekBar = o_00032.f1660O_0014;
            if (indicatorSeekBar.isEnabled() && indicatorSeekBar.getVisibility() == 0) {
                o_00032.O_0003();
                PopupWindow popupWindow2 = o_00032.f1654O_0005;
                if (popupWindow2 != null) {
                    popupWindow2.getContentView().measure(0, 0);
                    PopupWindow popupWindow3 = o_00032.f1654O_0005;
                    popupWindow3.showAsDropDown(indicatorSeekBar, (int) (thumbCenterX - (popupWindow3.getContentView().getMeasuredWidth() / 2.0f)), -(((o_00032.f1654O_0005.getContentView().getMeasuredHeight() + indicatorSeekBar.getMeasuredHeight()) - indicatorSeekBar.getPaddingTop()) + o_00032.f1656O_0008));
                    o_00032.O_0001(thumbCenterX);
                    return;
                }
                return;
            }
            return;
        }
        O_0003 o_00033 = this.f3912O_0086;
        float thumbCenterX2 = getThumbCenterX();
        IndicatorSeekBar indicatorSeekBar2 = o_00033.f1660O_0014;
        if (indicatorSeekBar2.isEnabled() && indicatorSeekBar2.getVisibility() == 0) {
            o_00033.O_0003();
            PopupWindow popupWindow4 = o_00033.f1654O_0005;
            if (popupWindow4 != null) {
                popupWindow4.getContentView().measure(0, 0);
                PopupWindow popupWindow5 = o_00033.f1654O_0005;
                popupWindow5.update(o_00033.f1660O_0014, (int) (thumbCenterX2 - (popupWindow5.getContentView().getMeasuredWidth() / 2)), -(((o_00033.f1654O_0005.getContentView().getMeasuredHeight() + indicatorSeekBar2.getMeasuredHeight()) - indicatorSeekBar2.getPaddingTop()) + o_00033.f1656O_0008), -1, -1);
                o_00033.O_0001(thumbCenterX2);
            }
        }
    }

    public final void O_0022() {
        if (this.O_0029) {
            RectF rectF = this.O_0082;
            float f = this.f3885O_0013;
            rectF.left = f;
            rectF.top = this.f3888O_0015 + this.f3940O_0117;
            rectF.right = ((1.0f - ((this.f3894O_0019 - this.f3893O_0021) / getAmplitude())) * this.f3889O_0016) + f;
            RectF rectF2 = this.O_0082;
            float f2 = rectF2.top;
            rectF2.bottom = f2;
            RectF rectF3 = this.f3934O_0069;
            rectF3.left = rectF2.right;
            rectF3.top = f2;
            rectF3.right = this.f3887O_0011 - this.f3886O_0004;
            rectF3.bottom = f2;
        } else {
            RectF rectF4 = this.f3934O_0069;
            rectF4.left = this.f3885O_0013;
            rectF4.top = this.f3888O_0015 + this.f3940O_0117;
            rectF4.right = (((this.f3894O_0019 - this.f3893O_0021) * this.f3889O_0016) / getAmplitude()) + this.f3885O_0013;
            RectF rectF5 = this.f3934O_0069;
            float f3 = rectF5.top;
            rectF5.bottom = f3;
            RectF rectF6 = this.O_0082;
            rectF6.left = rectF5.right;
            rectF6.top = f3;
            rectF6.right = this.f3887O_0011 - this.f3886O_0004;
            rectF6.bottom = f3;
        }
        if (this.f3947O_0134 || (this.f3922O_0063 != 0 && this.f3900O_0030)) {
            this.f3876O_0003.getTextBounds("j", 0, 1, this.f3878O_0005);
            float fRound = this.f3888O_0015 + this.f3879O_0009 + Math.round(this.f3878O_0005.height() - this.f3876O_0003.descent()) + O_0007.O_0017(this.f3874O_0001, 3.0f);
            this.f3905O_0032 = fRound;
            this.f3948O_0067 = fRound;
        }
        if (this.f3921O_0076 == null) {
            return;
        }
        O_0014();
        if (this.f3922O_0063 > 2) {
            float f4 = this.f3899O_0028[getClosestIndex()];
            this.f3894O_0019 = f4;
            this.f3880O_0008 = f4;
        }
        O_0018(this.f3894O_0019);
    }

    public final void O_0018(float f) {
        if (!this.O_0029) {
            this.f3934O_0069.right = (((f - this.f3893O_0021) * this.f3889O_0016) / getAmplitude()) + this.f3885O_0013;
            this.O_0082.left = this.f3934O_0069.right;
            return;
        }
        this.O_0082.right = ((1.0f - ((f - this.f3893O_0021) / getAmplitude())) * this.f3889O_0016) + this.f3885O_0013;
        this.f3934O_0069.left = this.O_0082.right;
    }

    public final void O_0021() {
        O_0003 o_0003;
        int i;
        if (!this.f3915O_0084 || (o_0003 = this.f3912O_0086) == null) {
            return;
        }
        String indicatorTextString = getIndicatorTextString();
        View view = o_0003.f1661O_0013;
        if (view instanceof p_0067.O_0001) {
            ((p_0067.O_0001) view).setProgress(indicatorTextString);
        } else {
            TextView textView = o_0003.f1653O_0006;
            if (textView != null) {
                textView.setText(indicatorTextString);
            }
        }
        int thumbCenterX = 0;
        this.f3917O_0051.measure(0, 0);
        int measuredWidth = this.f3917O_0051.getMeasuredWidth();
        float thumbCenterX2 = getThumbCenterX();
        if (this.f3882O_0007 == -1.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) this.f3874O_0001.getSystemService("window");
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                this.f3882O_0007 = displayMetrics.widthPixels;
            }
        }
        float f = measuredWidth / 2;
        float f2 = f + thumbCenterX2;
        int i2 = this.f3887O_0011;
        if (f2 > i2) {
            thumbCenterX = i2 - measuredWidth;
            i = (int) ((thumbCenterX2 - thumbCenterX) - f);
        } else if (thumbCenterX2 - f < 0.0f) {
            i = -((int) (f - thumbCenterX2));
        } else {
            thumbCenterX = (int) (getThumbCenterX() - f);
            i = 0;
        }
        O_0003.O_0006(this.f3912O_0086.f1661O_0013, thumbCenterX, -1, -1, -1);
        O_0003.O_0006(this.f3912O_0086.f1652O_0003, i, -1, -1, -1);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            parent.requestDisallowInterceptTouchEvent(true);
        } else if (action == 1 || action == 3) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public O_0003 getIndicator() {
        return this.f3912O_0086;
    }

    public View getIndicatorContentView() {
        return this.f3917O_0051;
    }

    public String getIndicatorTextString() {
        String[] strArr;
        String str = this.f3920O_0073;
        if (str == null || !str.contains("${TICK_TEXT}")) {
            String str2 = this.f3920O_0073;
            if (str2 != null && str2.contains("${PROGRESS}")) {
                return this.f3920O_0073.replace("${PROGRESS}", O_0010(this.f3894O_0019));
            }
        } else if (this.f3922O_0063 > 2 && (strArr = this.f3902O_0041) != null) {
            return this.f3920O_0073.replace("${TICK_TEXT}", strArr[getThumbPosOnTick()]);
        }
        return O_0010(this.f3894O_0019);
    }

    public float getMax() {
        return this.f3892O_0018;
    }

    public float getMin() {
        return this.f3893O_0021;
    }

    public O_0005 getOnSeekChangeListener() {
        return this.f3877O_0006;
    }

    public int getProgress() {
        return Math.round(this.f3894O_0019);
    }

    public synchronized float getProgressFloat() {
        return BigDecimal.valueOf(this.f3894O_0019).setScale(this.f3896O_0025, 4).floatValue();
    }

    public int getTickCount() {
        return this.f3922O_0063;
    }

    @Override // android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        O_0009(canvas);
        O_0006(canvas);
        O_0005(canvas);
        O_0003(canvas);
        if (this.f3947O_0134 && (!this.f3900O_0030 || this.f3922O_0063 <= 2)) {
            this.f3876O_0003.setColor(this.f3949O_0171);
            canvas.drawText(O_0010(this.f3894O_0019), getThumbCenterX(), this.f3948O_0067, this.f3876O_0003);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.resolveSize(O_0007.O_0017(this.f3874O_0001, 170.0f), i), Math.round(this.f3879O_0009 + getPaddingTop() + getPaddingBottom()) + this.f3901O_0038);
        O_0012();
        O_0022();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        setProgress(bundle.getFloat("isb_progress"));
        super.onRestoreInstanceState(bundle.getParcelable("isb_instance_state"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("isb_instance_state", super.onSaveInstanceState());
        bundle.putFloat("isb_progress", this.f3894O_0019);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new p_0015.O_0001(this, 11));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        O_0005 o_0005;
        O_0003 o_0003;
        PopupWindow popupWindow;
        RectF rectF = this.f3934O_0069;
        if (!this.f3897O_0031 || !isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            super.performClick();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.f3881O_0010 == -1.0f) {
                this.f3881O_0010 = O_0007.O_0017(this.f3874O_0001, 5.0f);
            }
            float f = this.f3885O_0013;
            float f2 = this.f3881O_0010;
            float f3 = f2 * 2.0f;
            boolean z = x >= f - f3 && x <= f3 + ((float) (this.f3887O_0011 - this.f3886O_0004));
            float f4 = rectF.top;
            float f5 = this.f3940O_0117;
            boolean z2 = y >= (f4 - f5) - f2 && y <= (f4 + f5) + f2;
            if (z && z2) {
                if (this.O_0040) {
                    O_0018(this.f3894O_0019);
                    float f6 = this.O_0029 ? this.O_0082.right : rectF.right;
                    float f7 = this.f3943O_0046 / 2.0f;
                    if (f6 - f7 > x || x > f7 + f6) {
                        return false;
                    }
                }
                this.f3891O_0022 = true;
                O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = this.f3877O_0006;
                if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 != null) {
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0001(this);
                }
                O_0017(motionEvent);
                return true;
            }
        } else if (action == 1) {
            this.f3891O_0022 = false;
            o_0005 = this.f3877O_0006;
            if (o_0005 != null) {
                o_0005.O_0002(this);
            }
            if (this.f3922O_0063 < 3 && this.f3898O_0026 && this.f3950O_0065) {
                int closestIndex = getClosestIndex();
                float f8 = this.f3894O_0019;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, Math.abs(f8 - this.f3899O_0028[closestIndex]));
                valueAnimatorOfFloat.start();
                valueAnimatorOfFloat.addUpdateListener(new O_0006(this, f8, closestIndex));
            } else {
                invalidate();
            }
            o_0003 = this.f3912O_0086;
            if (o_0003 != null && (popupWindow = o_0003.f1654O_0005) != null) {
                popupWindow.dismiss();
            }
        } else if (action == 2) {
            O_0017(motionEvent);
        } else if (action == 3) {
            this.f3891O_0022 = false;
            o_0005 = this.f3877O_0006;
            if (o_0005 != null) {
                o_0005.O_0002(this);
            }
            if (this.f3922O_0063 < 3) {
                invalidate();
            } else {
                invalidate();
            }
            o_0003 = this.f3912O_0086;
            if (o_0003 != null) {
                popupWindow.dismiss();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDecimalScale(int i) {
        this.f3896O_0025 = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (z == isEnabled()) {
            return;
        }
        super.setEnabled(z);
        if (isEnabled()) {
            setAlpha(1.0f);
            if (this.f3915O_0084) {
                this.f3917O_0051.setAlpha(1.0f);
                return;
            }
            return;
        }
        setAlpha(0.3f);
        if (this.f3915O_0084) {
            this.f3917O_0051.setAlpha(0.3f);
        }
    }

    public void setIndicatorStayAlways(boolean z) {
        this.f3915O_0084 = z;
    }

    public void setIndicatorTextFormat(String str) {
        this.f3920O_0073 = str;
        O_0014();
        O_0021();
    }

    public synchronized void setMax(float f) {
        this.f3892O_0018 = Math.max(this.f3893O_0021, f);
        O_0007();
        O_0002();
        O_0022();
        invalidate();
        O_0021();
    }

    public synchronized void setMin(float f) {
        this.f3893O_0021 = Math.min(this.f3892O_0018, f);
        O_0007();
        O_0002();
        O_0022();
        invalidate();
        O_0021();
    }

    public void setOnSeekChangeListener(@NonNull O_0005 o_0005) {
        this.f3877O_0006 = o_0005;
    }

    public synchronized void setProgress(float f) {
        try {
            this.f3880O_0008 = this.f3894O_0019;
            float f2 = this.f3893O_0021;
            if (f < f2) {
                f = f2;
            } else {
                f2 = this.f3892O_0018;
                if (f > f2) {
                    f = f2;
                }
            }
            this.f3894O_0019 = f;
            if (!this.f3898O_0026 && this.f3922O_0063 > 2) {
                this.f3894O_0019 = this.f3899O_0028[getClosestIndex()];
            }
            setSeekListener(false);
            O_0018(this.f3894O_0019);
            postInvalidate();
            O_0021();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setR2L(boolean z) {
        this.O_0029 = z;
        requestLayout();
        invalidate();
        O_0021();
    }

    public void setThumbAdjustAuto(boolean z) {
        this.f3950O_0065 = z;
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            this.f3944O_0074 = null;
            this.f3941O_0126 = null;
            this.f3945O_0105 = null;
        } else {
            this.f3944O_0074 = drawable;
            float fMin = Math.min(O_0007.O_0017(this.f3874O_0001, 30.0f), this.f3943O_0046) / 2.0f;
            this.f3939O_0101 = fMin;
            this.f3940O_0117 = fMin;
            this.f3879O_0009 = Math.max(fMin, this.f3925O_0047) * 2.0f;
            O_0013();
        }
        requestLayout();
        invalidate();
    }

    public synchronized void setTickCount(int i) {
        int i2 = this.f3922O_0063;
        if (i2 < 0 || i2 > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between (0-50), Now is " + this.f3922O_0063);
        }
        this.f3922O_0063 = i;
        O_0002();
        O_0014();
        O_0012();
        O_0022();
        invalidate();
        O_0021();
    }

    public void setTickMarksDrawable(Drawable drawable) {
        if (drawable == null) {
            this.f3928O_0044 = null;
            this.f3926O_0060 = null;
            this.f3927O_0037 = null;
        } else {
            this.f3928O_0044 = drawable;
            float fMin = Math.min(O_0007.O_0017(this.f3874O_0001, 30.0f), this.f3932O_0091) / 2.0f;
            this.f3925O_0047 = fMin;
            this.f3879O_0009 = Math.max(this.f3940O_0117, fMin) * 2.0f;
            O_0011();
        }
        invalidate();
    }

    public void setUserSeekAble(boolean z) {
        this.f3897O_0031 = z;
    }
}
