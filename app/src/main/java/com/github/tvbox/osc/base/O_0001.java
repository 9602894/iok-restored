package com.github.tvbox.osc.base;

import p_0033.O_0013;
import p_0023.O_0002;
import p_0023.O_0018;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.O_0003;
import com.github.tvbox.osc.R$styleable;
import com.orhanobut.hawk.Hawk;
import java.util.Stack;
import me.jessyan.autosize.AutoSizeCompat;
import me.jessyan.autosize.AutoSizeConfig;
import me.jessyan.autosize.internal.CustomAdapt;
import org.eclipse.jetty.util.O_0007;
import xyz.doikki.videoplayer.util.CutoutUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 extends AppCompatActivity implements CustomAdapt {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static float f2954O_0002 = -100.0f;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0001 f2955O_0001;

    public abstract int O_0010();

    public final int O_0007() {
        return this.f2955O_0001.obtainStyledAttributes(R$styleable.themeColor).getColor(0, 0);
    }

    public final void O_0012(boolean z, View view) {
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
        int i = systemUiVisibility | 6405;
        int iO_0007 = O_0018.O_0004().O_0007();
        if ((iO_0007 == 0 && !z) || iO_0007 == 2) {
            i = systemUiVisibility | 6919;
        }
        view.setSystemUiVisibility(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(O_0007.O_0038(context, PreferenceManager.getDefaultSharedPreferences(context).getString("Locale.Helper.Selected.Language", "zh")));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int screenWidth = AutoSizeConfig.getInstance().getScreenWidth();
        int screenHeight = AutoSizeConfig.getInstance().getScreenHeight();
        int i = (-((Integer) Hawk.get("字体设置", Integer.valueOf(O_0018.O_0004().f1460O_0021))).intValue()) * 30;
        boolean z = screenWidth > screenHeight;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AutoSizeCompat.autoConvertDensity(super.getResources(), getSizeInDp() + i, z);
        }
        return super.getResources();
    }

    @Override // me.jessyan.autosize.internal.CustomAdapt
    public final float getSizeInDp() {
        return isBaseOnWidth() ? 960.0f : 720.0f;
    }

    public abstract void init();

    @Override // me.jessyan.autosize.internal.CustomAdapt
    public final boolean isBaseOnWidth() {
        return f2954O_0002 < 4.0f;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        try {
            if (f2954O_0002 < 0.0f) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i = displayMetrics.widthPixels;
                int i2 = displayMetrics.heightPixels;
                f2954O_0002 = Math.max(i, i2) / Math.min(i, i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        setTheme(((O_0013) O_0002.f1370O_0031.get(((Integer) Hawk.get("主题切换", Integer.valueOf(O_0018.O_0004().f1445O_0005))).intValue())).f970O_0002);
        super.onCreate(bundle);
        setContentView(O_0010());
        this.f2955O_0001 = this;
        CutoutUtil.adaptCutoutAboveAndroidP((Context) this, true);
        if (O_0003.f2840O_0002 == null) {
            O_0003.f2840O_0002 = new Stack();
        }
        O_0003.f2840O_0002.add(this);
        init();
        getWindow().addFlags(128);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O_0012(false, getWindow().getDecorView());
    }
}
