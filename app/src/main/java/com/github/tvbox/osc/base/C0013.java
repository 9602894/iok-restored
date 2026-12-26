package com.github.tvbox.osc.base;

import p_0015.O_0008;
import p_0063.O_0003;
import p_0060.O_0009;
import p_0060.O_0010;
import p_0037.O_0025;
import p_0023.O_0018;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.east.android.zlive.ZLives;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O_0015;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: renamed from: com.github.tvbox.osc.base.۟۟ۥۤۡ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0013 {

    /* JADX INFO: renamed from: ۣ۟ۡ۠ۦ, reason: not valid java name and contains not printable characters */
    public static int f2 = -394;

    /* JADX INFO: renamed from: ۟۟۠ۥۦ, reason: not valid java name and contains not printable characters */
    public static void m93(Object obj) {
        if (m114() > 0) {
            ((ReentrantLock) obj).lock();
        }
    }

    /* JADX INFO: renamed from: ۟۟۠ۧۥ, reason: not valid java name and contains not printable characters */
    public static String m94(Object obj) {
        if (m114() > 0) {
            return obj.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۡ۟ۡ, reason: not valid java name and contains not printable characters */
    public static int m95(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f2974O_0008;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟۟ۡ۟ۧ, reason: not valid java name and contains not printable characters */
    public static float m96(Object obj) {
        if (C0017.m696() >= 0) {
            return ((DisplayMetrics) obj).density;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ۟۟ۢۤۢ, reason: not valid java name and contains not printable characters */
    public static O_0010 m97(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3015O_0076;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۟۠ۡ, reason: not valid java name and contains not printable characters */
    public static int m98(Object obj) {
        if (C0015.m553() <= 0) {
            return ((ArrayList) obj).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۣ۟۟ۤ, reason: not valid java name and contains not printable characters */
    public static O_0008 m99(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3008O_0070;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۣۥ, reason: not valid java name and contains not printable characters */
    public static File m100(Object obj) {
        if (C0015.m553() < 0) {
            return ((Context) obj).getFilesDir();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static VideoView m101(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2970O_0003;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧۧۨ, reason: not valid java name and contains not printable characters */
    public static Looper m102() {
        if (C0014.m223() >= 0) {
            return Looper.getMainLooper();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۡۥۥ, reason: not valid java name and contains not printable characters */
    public static void m103(Object obj, boolean z) {
        if (m114() >= 0) {
            ((Dialog) obj).setCanceledOnTouchOutside(z);
        }
    }

    /* JADX INFO: renamed from: ۣ۟۠۟۟, reason: not valid java name and contains not printable characters */
    public static String m104(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((DateFormat) obj).format((Date) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟ۡ, reason: not valid java name and contains not printable characters */
    public static View m105(Object obj, int i) {
        if (C0015.m553() <= 0) {
            return ((AppCompatActivity) obj).findViewById(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۨۥ, reason: not valid java name and contains not printable characters */
    public static void m106(Object obj, Object obj2) {
        if (m114() > 0) {
            ((LivePlayActivity) obj).O_0028((String) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۡ۠۟ۤ, reason: not valid java name and contains not printable characters */
    public static void m107(Object obj, int i) {
        if (m114() >= 0) {
            ((View) obj).setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ۟ۡۡۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m108(Object obj) {
        if (C0017.m696() > 0) {
            return ((Cursor) obj).moveToNext();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۢ۠ۢ, reason: not valid java name and contains not printable characters */
    public static int m109(Object obj) {
        if (C0017.m696() > 0) {
            return ((Message) obj).what;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۡۤ۟, reason: not valid java name and contains not printable characters */
    public static ArrayList m110(int i, int i2) {
        if (C0017.m696() > 0) {
            return O_0015.O_0013(i, i2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۤۡۥ, reason: not valid java name and contains not printable characters */
    public static boolean m111(Object obj) {
        if (m114() >= 0) {
            return ((File) obj).exists();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۤۢۥ, reason: not valid java name and contains not printable characters */
    public static Context m112(Object obj) {
        if (m114() >= 0) {
            return ((View) obj).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m113(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).O_0028();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢ۟ۤ۠, reason: not valid java name and contains not printable characters */
    public static int m114() {
        return (-931) ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۠ۧ, reason: not valid java name and contains not printable characters */
    public static ZLives m115(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f3019O_0047;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۢ۠۠, reason: not valid java name and contains not printable characters */
    public static LinearLayout m116(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2990O_0025;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۢۢۡ, reason: not valid java name and contains not printable characters */
    public static void m117(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O_0038((String) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۢۢۤ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m118(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O_0015) obj).f3102O_0061;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧ۟ۧ, reason: not valid java name and contains not printable characters */
    public static StringBuilder m119(Object obj, int i) {
        if (C0017.m696() > 0) {
            return ((StringBuilder) obj).append(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۦۡ, reason: not valid java name and contains not printable characters */
    public static int m120(Object obj) {
        if (m114() >= 0) {
            return ((TimeZone) obj).getRawOffset();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۢۨۦ۟, reason: not valid java name and contains not printable characters */
    public static void m121(Object obj) {
        if (C0014.m223() >= 0) {
            ((LivePlayActivity) obj).O_0029();
        }
    }

    /* JADX INFO: renamed from: ۣ۟۠۠۠, reason: not valid java name and contains not printable characters */
    public static int m122(Object obj) {
        if (C0017.m696() > 0) {
            return ((Point) obj).x;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟۠ۡۤ, reason: not valid java name and contains not printable characters */
    public static JSONArray m123(Object obj, Object obj2) {
        if (m114() >= 0) {
            return ((JSONArray) obj).put(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۠ۦ, reason: not valid java name and contains not printable characters */
    public static Bitmap m124(Object obj, int i, int i2, int i3, int i4, Object obj2) {
        if (C0017.m696() > 0) {
            return Bitmap.createBitmap((int[]) obj, i, i2, i3, i4, (Bitmap.Config) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۢ, reason: not valid java name and contains not printable characters */
    public static boolean m125(Object obj) {
        if (m114() > 0) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۨ, reason: not valid java name and contains not printable characters */
    public static void m126(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            ((LivePlayActivity) obj).setTimeAbdSpeedColor((View) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۢۦۨ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m127(Object obj) {
        if (m114() >= 0) {
            return ((LivePlayActivity) obj).f2978O_0014;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۥۤ, reason: not valid java name and contains not printable characters */
    public static String m128(Object obj) {
        if (m114() > 0) {
            return ((Context) obj).getPackageName();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۥۨ, reason: not valid java name and contains not printable characters */
    public static View m129(Object obj) {
        if (C0017.m696() > 0) {
            return ((Window) obj).getDecorView();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۦۡۡ, reason: not valid java name and contains not printable characters */
    public static O_0010 m130(Object obj) {
        if (m114() > 0) {
            return ((LivePlayActivity) obj).f3012O_0071;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static void m131(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            ((TextView) obj).setText((CharSequence) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۧۤ, reason: not valid java name and contains not printable characters */
    public static PackageInfo m132(Object obj, Object obj2, int i) {
        if (m114() > 0) {
            try { return ((PackageManager) obj).getPackageInfo((String) obj2, i); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۨۦۨ, reason: not valid java name and contains not printable characters */
    public static Cursor m133(Object obj, Object obj2, Object obj3) {
        if (C0014.m223() >= 0) {
            return ((SQLiteDatabase) obj).rawQuery((String) obj2, (String[]) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۡۤ۟, reason: not valid java name and contains not printable characters */
    public static boolean m134(Object obj, int i, long j) {
        if (C0014.m223() > 0) {
            return ((Handler) obj).sendEmptyMessageDelayed(i, j);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۣ۟ۢ, reason: not valid java name and contains not printable characters */
    public static void m135(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            ((TextClock) obj).setFormat24Hour((CharSequence) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m136(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            return ((String) obj).contains((CharSequence) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦ۠ۡۨ, reason: not valid java name and contains not printable characters */
    public static Window m137(Object obj) {
        if (m114() >= 0) {
            return ((Activity) obj).getWindow();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦ۠ۦۢ, reason: not valid java name and contains not printable characters */
    public static Object m138(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return ((LruCache) obj).get(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۢۨ, reason: not valid java name and contains not printable characters */
    public static int m139(Object obj) {
        if (C0015.m553() <= 0) {
            return ((FragmentTransaction) obj).commit();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۥۣۡ, reason: not valid java name and contains not printable characters */
    public static boolean m140(Object obj) {
        if (m114() > 0) {
            return ((O_0018) obj).O_0040;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۦۨۤ, reason: not valid java name and contains not printable characters */
    public static void m141(Object obj, int i, int i2, int i3, boolean z, boolean z2) {
        if (C0014.m223() >= 0) {
            ((LivePlayActivity) obj).O_0018(i, i2, i3, z, z2);
        }
    }

    /* JADX INFO: renamed from: ۟ۧ۟ۥۦ, reason: not valid java name and contains not printable characters */
    public static O_0015 m142() {
        if (m114() >= 0) {
            return LivePlayActivity.f2958O_0069;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m143(Object obj) {
        if (C0017.m696() >= 0) {
            return ((PopupWindow) obj).isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۨۡ, reason: not valid java name and contains not printable characters */
    public static void m144(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            ((View) obj).setLayoutParams((ViewGroup.LayoutParams) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۧۥۣ۠, reason: not valid java name and contains not printable characters */
    public static void m145(Object obj, Object obj2) {
        if (m114() > 0) {
            ((Activity) obj).runOnUiThread((Runnable) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۨ۟, reason: not valid java name and contains not printable characters */
    public static boolean m146(Object obj) {
        if (C0017.m696() >= 0) {
            return ((File) obj).canWrite();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۥۣۢ, reason: not valid java name and contains not printable characters */
    public static void m147(Object obj, int i, int i2) {
        if (C0014.m223() > 0) {
            ((Calendar) obj).add(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۠ۦ۟۟, reason: not valid java name and contains not printable characters */
    public static O_0025 m148(Object obj) {
        if (C0015.m553() < 0) {
            return ((O_0015) obj).f3094O_0038;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۦۦ, reason: not valid java name and contains not printable characters */
    public static int m149(Object obj, Object obj2) {
        if (m114() >= 0) {
            return ((Context) obj).checkCallingOrSelfPermission((String) obj2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۠ۧۦۡ, reason: not valid java name and contains not printable characters */
    public static int m150(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).f1462O_0020;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۠ۨۦۥ, reason: not valid java name and contains not printable characters */
    public static void m151(Object obj) {
        if (C0017.m696() > 0) {
            Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler) obj);
        }
    }

    /* JADX INFO: renamed from: ۣ۠ۨۧ, reason: not valid java name and contains not printable characters */
    public static int m152(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۡۡۤۦ, reason: not valid java name and contains not printable characters */
    public static boolean m153(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            return ((String) obj).startsWith((String) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۡۤۥۨ, reason: not valid java name and contains not printable characters */
    public static void m154(Object obj, int i, int i2) {
        if (C0017.m696() >= 0) {
            ((Activity) obj).overridePendingTransition(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۡۧۥۤ, reason: not valid java name and contains not printable characters */
    public static String m155(Object obj) {
        if (C0017.m696() >= 0) {
            return ((File) obj).getPath();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥۣۢ, reason: not valid java name and contains not printable characters */
    public static int m156(Object obj) {
        if (C0014.m223() >= 0) {
            return ((List) obj).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۠۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m157(Object obj) {
        if (m114() > 0) {
            return ((Iterator) obj).hasNext();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣۧ۟, reason: not valid java name and contains not printable characters */
    public static int m158() {
        if (m114() > 0) {
            return O_0015.f3052O_0039;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۤۤۧ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0015 m159(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3020O_0060;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۥۡ, reason: not valid java name and contains not printable characters */
    public static Thread.UncaughtExceptionHandler m160() {
        if (C0015.m553() < 0) {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۥۣۡ, reason: not valid java name and contains not printable characters */
    public static int m161(Object obj) {
        if (C0017.m696() >= 0) {
            return ((Configuration) obj).orientation;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۧۡۧ, reason: not valid java name and contains not printable characters */
    public static Object m162(Object obj) {
        if (m114() > 0) {
            return Objects.requireNonNull(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۤ۟, reason: not valid java name and contains not printable characters */
    public static Object m163(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((List) obj).remove(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۨۥ, reason: not valid java name and contains not printable characters */
    public static void m164(Object obj) {
        if (C0015.m553() < 0) {
            ((Cursor) obj).close();
        }
    }

    /* JADX INFO: renamed from: ۣۤۡ, reason: not valid java name and contains not printable characters */
    public static void m165(Object obj) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O_0035();
        }
    }

    /* JADX INFO: renamed from: ۣۤۨ۟, reason: not valid java name and contains not printable characters */
    public static int m166(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2973O_0009;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۤۧ۠ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m167(Object obj) {
        if (C0017.m696() >= 0) {
            return ((O_0018) obj).O_0017();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۥ۟۠, reason: contains not printable characters */
    public static void m168(Object obj) {
        if (m114() >= 0) {
            ((O_0015) obj).O_0010();
        }
    }

    /* JADX INFO: renamed from: ۥۣ۟ۢ, reason: contains not printable characters */
    public static Iterator m169(Object obj) {
        if (C0015.m553() < 0) {
            return ((JSONObject) obj).keys();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۥۢۨۧ, reason: contains not printable characters */
    public static int m170() {
        if (m114() >= 0) {
            return O_0015.f3059O_0056;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۤۢۧ, reason: contains not printable characters */
    public static O_0003 m172(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f2971O_0006;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۡۢ۟, reason: contains not printable characters */
    public static int m173(Object obj) {
        if (m114() > 0) {
            return ((View) obj).getVisibility();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۡۢۢ, reason: contains not printable characters */
    public static StringBuilder m174(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return ((StringBuilder) obj).append(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۟۟ۦ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m175(Object obj, int i, Object obj2) {
        if (C0014.m223() > 0) {
            return ((FragmentTransaction) obj).replace(i, (Fragment) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۠۟ۢ, reason: not valid java name and contains not printable characters */
    public static void m176(Object obj, Object obj2) {
        if (m114() > 0) {
            ((Context) obj).unbindService((ServiceConnection) obj2);
        }
    }

    /* JADX INFO: renamed from: ۧ۠ۥۣ, reason: not valid java name and contains not printable characters */
    public static O_0018 m177() {
        if (C0014.m223() > 0) {
            return O_0018.O_0004();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣۧۤ, reason: not valid java name and contains not printable characters */
    public static O_0009 m178(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3024O_0056;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨ۟ۤۤ, reason: not valid java name and contains not printable characters */
    public static String m179(int i) {
        if (C0017.m696() >= 0) {
            return Integer.toString(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۢ۠, reason: not valid java name and contains not printable characters */
    public static String m180(String str) {
        String string = "";
        int i = 0;
        String str2 = "";
        while (i < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i).toString();
            i++;
            str2 = string2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(i2)) << 4) | string.indexOf(str.charAt(i2 + 1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        for (int i3 = 0; i3 < length; i3++) {
            byteArray[i3] = (byte) (byteArray[i3] ^ str2.charAt(i3 % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۨۢۤۧ, reason: not valid java name and contains not printable characters */
    public static Drawable m181(Object obj, int i) {
        if (C0014.m223() >= 0) {
            return ((Context) obj).getDrawable(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۨۦ, reason: not valid java name and contains not printable characters */
    public static Class m182(Object obj) {
        if (C0017.m696() >= 0) {
            return obj.getClass();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۨۢۤ, reason: not valid java name and contains not printable characters */
    public static int m183(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).f1442O_0002;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۨۤۡ, reason: not valid java name and contains not printable characters */
    public static void m184(Object obj) {
        if (C0017.m696() > 0) {
            ((Animator) obj).cancel();
        }
    }

    /* JADX INFO: renamed from: ۨۥۣۤ, reason: not valid java name and contains not printable characters */
    public static void m185(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            ((Calendar) obj).setTime((Date) obj2);
        }
    }

    /* JADX INFO: renamed from: ۥۣۢۨ, reason: contains not printable characters */
    public static String m171(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
