package p_0067;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.warkiz.widget.indicatorseekbar.R$drawable;
import com.github.warkiz.widget.indicatorseekbar.R$id;
import com.github.warkiz.widget.indicatorseekbar.R$layout;
import com.warkiz.widget.ArrowView;
import com.warkiz.widget.IndicatorSeekBar;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f1650O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int[] f1651O_0002 = new int[2];

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrowView f1652O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public TextView f1653O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public PopupWindow f1654O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LinearLayout f1655O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final int f1656O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final int f1657O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final Context f1658O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final int f1659O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final IndicatorSeekBar f1660O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final View f1661O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final View f1662O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final View f1663O_0011;

    public O_0003(Context context, IndicatorSeekBar indicatorSeekBar, int i, int i2, int i3, int i4, View view, View view2) {
        View viewFindViewById;
        this.f1658O_0007 = context;
        this.f1660O_0014 = indicatorSeekBar;
        this.f1657O_0010 = i;
        this.f1659O_0012 = i2;
        this.f1662O_0004 = view;
        this.f1663O_0011 = view2;
        float f = i3;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.f1650O_0001 = windowManager != null ? windowManager.getDefaultDisplay().getWidth() : 0;
        this.f1656O_0008 = O_0007.O_0017(context, 2.0f);
        if (i2 == 4) {
            if (view == null) {
                throw new IllegalArgumentException("the attr：indicator_custom_layout must be set while you set the indicator type to CUSTOM.");
            }
            this.f1661O_0013 = view;
            int identifier = context.getResources().getIdentifier("isb_progress", TtmlNode.ATTR_ID, context.getApplicationContext().getPackageName());
            if (identifier <= 0 || (viewFindViewById = this.f1661O_0013.findViewById(identifier)) == null) {
                return;
            }
            if (!(viewFindViewById instanceof TextView)) {
                throw new ClassCastException("the view identified by isb_progress in indicator custom layout can not be cast to TextView");
            }
            TextView textView = (TextView) viewFindViewById;
            this.f1653O_0006 = textView;
            textView.setText(indicatorSeekBar.getIndicatorTextString());
            this.f1653O_0006.setTextSize((int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
            this.f1653O_0006.setTextColor(i4);
            return;
        }
        if (i2 == 1) {
            O_0001 o_0001 = new O_0001(context, null, 0);
            o_0001.f1641O_0001 = i4;
            o_0001.f1642O_0002 = i;
            Paint paint = new Paint();
            o_0001.f1644O_0006 = paint;
            paint.setAntiAlias(true);
            o_0001.f1644O_0006.setStrokeWidth(1.0f);
            o_0001.f1644O_0006.setTextAlign(Paint.Align.CENTER);
            o_0001.f1644O_0006.setTextSize(f);
            Rect rect = new Rect();
            o_0001.f1644O_0006.getTextBounds("1000", 0, 4, rect);
            o_0001.f1645O_0005 = O_0007.O_0017(context, 4.0f) + rect.width();
            float fO_0017 = O_0007.O_0017(context, 36.0f);
            if (o_0001.f1645O_0005 < fO_0017) {
                o_0001.f1645O_0005 = fO_0017;
            }
            o_0001.f1647O_0008 = rect.height();
            o_0001.f1646O_0009 = o_0001.f1645O_0005 * 1.2f;
            o_0001.f1643O_0003 = new Path();
            float f2 = o_0001.f1645O_0005;
            o_0001.f1643O_0003.arcTo(new RectF(0.0f, 0.0f, f2, f2), 135.0f, 270.0f);
            o_0001.f1643O_0003.lineTo(o_0001.f1645O_0005 / 2.0f, o_0001.f1646O_0009);
            o_0001.f1643O_0003.close();
            this.f1661O_0013 = o_0001;
            o_0001.setProgress(indicatorSeekBar.getIndicatorTextString());
            return;
        }
        View viewInflate = View.inflate(context, R$layout.isb_indicator, null);
        this.f1661O_0013 = viewInflate;
        this.f1655O_0009 = (LinearLayout) viewInflate.findViewById(R$id.indicator_container);
        ArrowView arrowView = (ArrowView) this.f1661O_0013.findViewById(R$id.indicator_arrow);
        this.f1652O_0003 = arrowView;
        arrowView.setColor(i);
        TextView textView2 = (TextView) this.f1661O_0013.findViewById(R$id.isb_progress);
        this.f1653O_0006 = textView2;
        textView2.setText(indicatorSeekBar.getIndicatorTextString());
        this.f1653O_0006.setTextSize((int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.f1653O_0006.setTextColor(i4);
        this.f1655O_0009.setBackground(O_0002());
        if (view2 != null) {
            int identifier2 = context.getResources().getIdentifier("isb_progress", TtmlNode.ATTR_ID, context.getApplicationContext().getPackageName());
            if (identifier2 <= 0) {
                O_0005(view2, null);
                return;
            }
            View viewFindViewById2 = view2.findViewById(identifier2);
            if (viewFindViewById2 == null || !(viewFindViewById2 instanceof TextView)) {
                O_0005(view2, null);
            } else {
                O_0005(view2, (TextView) viewFindViewById2);
            }
        }
    }

    public static void O_0006(View view, int i, int i2, int i3, int i4) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (i == -1) {
                i = marginLayoutParams.leftMargin;
            }
            if (i2 == -1) {
                i2 = marginLayoutParams.topMargin;
            }
            if (i3 == -1) {
                i3 = marginLayoutParams.rightMargin;
            }
            if (i4 == -1) {
                i4 = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public final void O_0001(float f) {
        int i = this.f1659O_0012;
        if (i == 4 || i == 1) {
            return;
        }
        IndicatorSeekBar indicatorSeekBar = this.f1660O_0014;
        int[] iArr = this.f1651O_0002;
        indicatorSeekBar.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        if (i2 + f < this.f1654O_0005.getContentView().getMeasuredWidth() / 2) {
            O_0006(this.f1652O_0003, -((int) (((this.f1654O_0005.getContentView().getMeasuredWidth() / 2) - i2) - f)), -1, -1, -1);
            return;
        }
        float f2 = (this.f1650O_0001 - i2) - f;
        if (f2 < this.f1654O_0005.getContentView().getMeasuredWidth() / 2) {
            O_0006(this.f1652O_0003, (int) ((this.f1654O_0005.getContentView().getMeasuredWidth() / 2) - f2), -1, -1, -1);
        } else {
            O_0006(this.f1652O_0003, 0, 0, 0, 0);
        }
    }

    public final GradientDrawable O_0002() {
        int i = this.f1659O_0012;
        Context context = this.f1658O_0007;
        GradientDrawable gradientDrawable = i == 2 ? (GradientDrawable) context.getResources().getDrawable(R$drawable.isb_indicator_rounded_corners) : (GradientDrawable) context.getResources().getDrawable(R$drawable.isb_indicator_square_corners);
        gradientDrawable.setColor(this.f1657O_0010);
        return gradientDrawable;
    }

    public final void O_0003() {
        String indicatorTextString = this.f1660O_0014.getIndicatorTextString();
        View view = this.f1661O_0013;
        if (view instanceof O_0001) {
            ((O_0001) view).setProgress(indicatorTextString);
            return;
        }
        TextView textView = this.f1653O_0006;
        if (textView != null) {
            textView.setText(indicatorTextString);
        }
    }

    public final void O_0005(View view, TextView textView) {
        this.f1653O_0006 = textView;
        this.f1655O_0009.removeAllViews();
        view.setBackground(O_0002());
        this.f1655O_0009.addView(view);
    }
}
