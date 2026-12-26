package com.github.tvbox.osc.ui.dialog;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.github.tvbox.osc.ui.dialog.۟ۥ۠ۧۥ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0016 {

    /* JADX INFO: renamed from: ۣۣۤۡ, reason: not valid java name and contains not printable characters */
    public static int f9 = 442;

    /* JADX INFO: renamed from: ۟۟ۥۣۡ, reason: not valid java name and contains not printable characters */
    public static TextView m554(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).O_0029;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۦۤ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m555(Object obj) {
        if (C0013.m114() >= 0) {
            return ((FragmentManager) obj).beginTransaction();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۥ, reason: not valid java name and contains not printable characters */
    public static int m556() {
        if (C0015.m553() <= 0) {
            return O_0015.f3053O_0042;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۧ, reason: not valid java name and contains not printable characters */
    public static boolean m557(int i, int i2) {
        if (C0014.m223() >= 0) {
            return O_0015.O_0004(i, i2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static void m558(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            ((RecyclerView) obj).setAdapter((RecyclerView.Adapter) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟۟ۧۤ, reason: not valid java name and contains not printable characters */
    public static String m559(Object obj) {
        if (C0015.m553() < 0) {
            return ((p_0023.O_0018) obj).f1494O_0037;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۟۟ۨ, reason: not valid java name and contains not printable characters */
    public static TextView m560(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3003O_0061;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۥۥ, reason: not valid java name and contains not printable characters */
    public static JSONArray m561(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            try { return ((JSONObject) obj).getJSONArray((String) obj2); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۢ, reason: not valid java name and contains not printable characters */
    public static Object m562(Object obj, int i) {
        if (C0013.m114() > 0) {
            return ((List) obj).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۠ۨ, reason: not valid java name and contains not printable characters */
    public static boolean m563(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            return ((ArrayList) obj).addAll((Collection) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۨۤۡ, reason: not valid java name and contains not printable characters */
    public static p_0037.O_0075 m564(Object obj) {
        if (C0013.m114() >= 0) {
            return ((O_0042) obj).f3281O_0003;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡ۟ۧ۟, reason: not valid java name and contains not printable characters */
    public static boolean m565(Object obj, Object obj2, long j) {
        if (C0017.m696() > 0) {
            return ((Handler) obj).postDelayed((Runnable) obj2, j);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۢۢۤ, reason: not valid java name and contains not printable characters */
    public static TimeUnit m566() {
        if (C0015.m553() <= 0) {
            return TimeUnit.MILLISECONDS;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۡ۠ۨ, reason: not valid java name and contains not printable characters */
    public static boolean m567(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Matcher) obj).matches();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۡۥ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m568(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((FragmentTransaction) obj).addToBackStack((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۦ۠۟, reason: not valid java name and contains not printable characters */
    public static void m569(Object obj) {
        if (C0014.m223() > 0) {
            ((LivePlayActivity) obj).O_0025();
        }
    }

    /* JADX INFO: renamed from: ۟ۡۨۧۤ, reason: not valid java name and contains not printable characters */
    public static GradientDrawable.Orientation m570(Object obj) {
        if (C0015.m553() <= 0) {
            return GradientDrawable.Orientation.valueOf((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢ۟۠ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m571(Object obj) {
        if (C0013.m114() > 0) {
            return ((View) obj).requestFocus();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۠ۡ, reason: not valid java name and contains not printable characters */
    public static boolean m572(Object obj) {
        if (C0014.m223() >= 0) {
            return ((String) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢۡۥ۟, reason: not valid java name and contains not printable characters */
    public static App m573() {
        if (C0015.m553() < 0) {
            return App.f2953O_0001;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۤۡۨ, reason: not valid java name and contains not printable characters */
    public static void m574(Object obj) {
        if (C0013.m114() > 0) {
            ((HashMap) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۟ۢۥۢۧ, reason: not valid java name and contains not printable characters */
    public static boolean m575(Object obj) {
        if (C0013.m114() > 0) {
            try { return ((File) obj).createNewFile(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢۦۥۤ, reason: not valid java name and contains not printable characters */
    public static TextView m576(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f2981O_0011;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۟ۦۣ, reason: not valid java name and contains not printable characters */
    public static Boolean m577(boolean z) {
        if (C0013.m114() >= 0) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۥ۠, reason: not valid java name and contains not printable characters */
    public static JSONObject m578(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            try { return ((JSONObject) obj).getJSONObject((String) obj2); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۡۡ, reason: not valid java name and contains not printable characters */
    public static void m579(Object obj, int i) {
        if (C0015.m553() < 0) {
            ((TextView) obj).setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۨۧ۟, reason: not valid java name and contains not printable characters */
    public static GradientDrawable.Orientation m580() {
        if (C0015.m553() <= 0) {
            return GradientDrawable.Orientation.BL_TR;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۤۦۨ, reason: not valid java name and contains not printable characters */
    public static int m581(Object obj) {
        if (C0017.m696() > 0) {
            return ((String) obj).hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۥۡۧۢ, reason: not valid java name and contains not printable characters */
    public static O_0033 m582() {
        if (C0014.m223() > 0) {
            return LivePlayActivity.f2959O_0064;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۥۡۤ, reason: not valid java name and contains not printable characters */
    public static void m583(Object obj) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O_0031();
        }
    }

    /* JADX INFO: renamed from: ۟ۥۨۤۤ, reason: not valid java name and contains not printable characters */
    public static boolean m584(Object obj) {
        if (C0017.m696() >= 0) {
            return TextUtils.isEmpty((CharSequence) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۨۤۧ, reason: not valid java name and contains not printable characters */
    public static int m585() {
        if (C0017.m696() > 0) {
            return O_0015.f3057O_0044;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۡۧۡ, reason: not valid java name and contains not printable characters */
    public static boolean m586(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((HashSet) obj).contains(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۢ۟ۧ, reason: not valid java name and contains not printable characters */
    public static TextView m587(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2984O_0017;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۥۨۦ, reason: not valid java name and contains not printable characters */
    public static WindowManager m588(Object obj) {
        if (C0017.m696() > 0) {
            return ((Activity) obj).getWindowManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۦۣۧ, reason: not valid java name and contains not printable characters */
    public static Object m589(Object obj, Object obj2, Object obj3) {
        if (C0015.m553() < 0) {
            return ((HashMap) obj).put(obj2, obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۦۥۤ, reason: not valid java name and contains not printable characters */
    public static String m590(Object obj) {
        if (C0013.m114() > 0) {
            return ((p_0023.O_0018) obj).f1500O_0094;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧ۟۠۠, reason: not valid java name and contains not printable characters */
    public static TextView m591(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f2997O_0055;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static String m592(Object obj) {
        if (C0013.m114() >= 0) {
            return ((p_0023.O_0018) obj).f1499O_0091;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۧ۠, reason: not valid java name and contains not printable characters */
    public static Locale m593() {
        if (C0013.m114() > 0) {
            return Locale.CHINESE;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۢۢ, reason: not valid java name and contains not printable characters */
    public static boolean m594(Object obj) {
        if (C0017.m696() > 0) {
            return ((p_0023.O_0018) obj).f1501O_0069;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۤۦ۟, reason: not valid java name and contains not printable characters */
    public static HashSet m595() {
        if (C0017.m696() >= 0) {
            return LivePlayActivity.f2961O_0077;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۦۣۤ, reason: not valid java name and contains not printable characters */
    public static TextView m596(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2993O_0028;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۧ۟, reason: not valid java name and contains not printable characters */
    public static void m597(Object obj) {
        if (C0017.m696() > 0) {
            ((Throwable) obj).printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۟ۧۧ۠ۧ, reason: not valid java name and contains not printable characters */
    public static boolean m598(Object obj) {
        if (C0017.m696() > 0) {
            return ((p_0023.O_0018) obj).O_0029();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۨۤ, reason: not valid java name and contains not printable characters */
    public static String m599(String str) {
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
        while (str.length() > 0) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(-2)) << 4) | string.indexOf(str.charAt(-1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            byteArray[i2] = (byte) (byteArray[i2] ^ str2.charAt(i2 % length2));
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۣ۠ۢۡ, reason: not valid java name and contains not printable characters */
    public static JSONObject m600(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((JSONArray) obj).optJSONObject(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۢۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m601(Object obj) {
        if (C0014.m223() >= 0) {
            return ((p_0023.O_0018) obj).f1478O_0045;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۥ۠۠, reason: not valid java name and contains not printable characters */
    public static String m602(Object obj) {
        if (C0015.m553() <= 0) {
            return ((String) obj).toLowerCase();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۥ۟, reason: not valid java name and contains not printable characters */
    public static void m603(Object obj, int i) {
        if (C0013.m114() >= 0) {
            ((GradientDrawable) obj).setColor(i);
        }
    }

    /* JADX INFO: renamed from: ۠ۦۦۧ, reason: not valid java name and contains not printable characters */
    public static String m604(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((Cursor) obj).getString(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۧ۟, reason: not valid java name and contains not printable characters */
    public static String m605(Object obj, Object obj2, Object obj3) {
        if (C0013.m114() >= 0) {
            return ((JSONObject) obj).optString((String) obj2, (String) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۧۦۣ, reason: not valid java name and contains not printable characters */
    public static Object m606(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((LruCache) obj).remove(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡ۟ۦۧ, reason: not valid java name and contains not printable characters */
    public static ObjectAnimator m607(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3010O_0075;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣۡ۠, reason: not valid java name and contains not printable characters */
    public static boolean m608(Object obj, int i) {
        if (C0015.m553() <= 0) {
            return ((Handler) obj).sendEmptyMessage(i);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۡ۠ۨ, reason: not valid java name and contains not printable characters */
    public static void m609(Object obj, int i) {
        if (C0015.m553() <= 0) {
            ((ViewGroup) obj).setDescendantFocusability(i);
        }
    }

    /* JADX INFO: renamed from: ۡۨۨۦ, reason: not valid java name and contains not printable characters */
    public static boolean m610(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3013O_0033;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۢۡۤۥ, reason: not valid java name and contains not printable characters */
    public static Level m611() {
        if (C0013.m114() >= 0) {
            return Level.OFF;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۢۡۤ, reason: not valid java name and contains not printable characters */
    public static void m612(Object obj) {
        if (C0013.m114() > 0) {
            LivePlayActivity.O_0055((JSONObject) obj);
        }
    }

    /* JADX INFO: renamed from: ۣۢۦۦ, reason: not valid java name and contains not printable characters */
    public static int m613(Object obj) {
        if (C0014.m223() >= 0) {
            return ((p_0023.O_0018) obj).O_0003();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۢۤۡ۟, reason: not valid java name and contains not printable characters */
    public static TimeZone m614(Object obj) {
        if (C0013.m114() > 0) {
            return TimeZone.getTimeZone((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۡۧ, reason: not valid java name and contains not printable characters */
    public static String m615(Object obj) {
        if (C0014.m223() >= 0) {
            return ((p_0023.O_0018) obj).O_0082;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥ۠ۦ, reason: not valid java name and contains not printable characters */
    public static JSONObject m616(Object obj, Object obj2, Object obj3) {
        if (C0013.m114() >= 0) {
            try { return ((JSONObject) obj).put((String) obj2, obj3); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥۦۢ, reason: not valid java name and contains not printable characters */
    public static TextPaint m617(Object obj) {
        if (C0013.m114() >= 0) {
            return ((TextView) obj).getPaint();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۧۡ۟, reason: not valid java name and contains not printable characters */
    public static Drawable m618(Object obj) {
        if (C0014.m223() > 0) {
            return Drawable.createFromPath((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۢۨ۟, reason: not valid java name and contains not printable characters */
    public static Message m619(Object obj, int i, int i2, int i3, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((Handler) obj).obtainMessage(i, i2, i3, obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦۣ۟, reason: not valid java name and contains not printable characters */
    public static View m620(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2995O_0038;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦ۟ۤ, reason: not valid java name and contains not printable characters */
    public static Integer m621(int i) {
        if (C0014.m223() > 0) {
            return Integer.valueOf(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤ, reason: not valid java name and contains not printable characters */
    public static TextView m622(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2998O_0043;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۤۤۢ, reason: not valid java name and contains not printable characters */
    public static void m623(Object obj) {
        if (C0014.m223() > 0) {
            ((ArrayList) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۤۤۨۢ, reason: not valid java name and contains not printable characters */
    public static void m624(Object obj) {
        if (C0017.m696() >= 0) {
            ((HashSet) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۤۥ۟ۨ, reason: not valid java name and contains not printable characters */
    public static p_0060.O_0010 m625(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f3014O_0073;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۧۧۨ, reason: not valid java name and contains not printable characters */
    public static int m626(int i) {
        if (C0015.m553() <= 0) {
            return Math.abs(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥ۟ۡ۟, reason: contains not printable characters */
    public static float m628(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((Paint) obj).measureText((String) obj2);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ۥۥۤۨ, reason: contains not printable characters */
    public static int m629(Object obj) {
        if (C0014.m223() >= 0) {
            return ((p_0023.O_0018) obj).O_0002();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۧۤۨ, reason: contains not printable characters */
    public static int m630(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return Log.e((String) obj, (String) obj2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۣۨ۟, reason: contains not printable characters */
    public static int m631(Object obj) {
        if (C0013.m114() > 0) {
            return ((Point) obj).y;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۢ۠ۤ, reason: contains not printable characters */
    public static String m632(Object obj, int i) {
        if (C0015.m553() < 0) {
            return ((Matcher) obj).group(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣ۠ۦ, reason: contains not printable characters */
    public static String m633(Object obj) {
        if (C0017.m696() >= 0) {
            return ((p_0023.O_0018) obj).f1502O_0064;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۢ, reason: contains not printable characters */
    public static void m634() {
        if (C0015.m553() < 0) {
            System.gc();
        }
    }

    /* JADX INFO: renamed from: ۦۤ۟ۥ, reason: contains not printable characters */
    public static Handler m635(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LoginActivity) obj).f3031O_0005;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۥۧۦ, reason: contains not printable characters */
    public static void m636(Object obj, int i, int i2) {
        if (C0014.m223() >= 0) {
            ((Calendar) obj).set(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۦۦۣۨ, reason: contains not printable characters */
    public static Set m637(Object obj) {
        if (C0014.m223() >= 0) {
            return ((ConcurrentHashMap) obj).keySet();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۨ۠ۧ, reason: contains not printable characters */
    public static String m638(Object obj) {
        if (C0015.m553() <= 0) {
            return ((PackageInfo) obj).versionName;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۨۢ, reason: contains not printable characters */
    public static int m639(Object obj) {
        if (C0017.m696() > 0) {
            return ((KeyEvent) obj).getKeyCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۨۧ, reason: contains not printable characters */
    public static String m640(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((String) obj).concat((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۧ۟ۤ, reason: not valid java name and contains not printable characters */
    public static p_0037.O_0030 m641(Object obj) {
        if (C0015.m553() <= 0) {
            return ((O_0015) obj).f3095O_0041;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۟ۦۥ, reason: not valid java name and contains not printable characters */
    public static TextView m642(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2982O_0015;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۡۧۢ, reason: not valid java name and contains not printable characters */
    public static int m643(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۧۥۦۦ, reason: not valid java name and contains not printable characters */
    public static void m644(Object obj) {
        if (C0014.m223() > 0) {
            ((View) obj).requestLayout();
        }
    }

    /* JADX INFO: renamed from: ۨ۟ۨ۠, reason: not valid java name and contains not printable characters */
    public static long m645() {
        if (C0015.m553() < 0) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ۨ۠ۢۦ, reason: not valid java name and contains not printable characters */
    public static Drawable m646(Object obj) {
        if (C0014.m223() >= 0) {
            return ((ProgressBar) obj).getIndeterminateDrawable();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢ۟ۡ, reason: not valid java name and contains not printable characters */
    public static View m647(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f2992O_0026;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۤ۟, reason: not valid java name and contains not printable characters */
    public static void m648(Object obj, int i) {
        if (C0017.m696() >= 0) {
            ((RecyclerView.Adapter) obj).notifyItemChanged(i);
        }
    }

    /* JADX INFO: renamed from: ۣۨۨۥ, reason: not valid java name and contains not printable characters */
    public static int m649() {
        return 931 ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۨۨۧ۟, reason: not valid java name and contains not printable characters */
    public static PopupWindow m650(Object obj) {
        if (C0017.m696() >= 0) {
            return ((O_0015) obj).f3089O_0025;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۨۦ, reason: not valid java name and contains not printable characters */
    public static String m627(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
