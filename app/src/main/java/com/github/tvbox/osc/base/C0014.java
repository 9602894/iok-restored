package com.github.tvbox.osc.base;

import p_0007.O_0003;
import p_0033.O_0009;
import p_0037.O_0026;
import p_0023.O_0018;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.cast.dlna.dmr.DLNARendererService;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O_0010;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.github.tvbox.osc.ui.dialog.O_0022;
import com.github.tvbox.osc.ui.dialog.O_0042;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.github.tvbox.osc.base.ۣ۟ۡۦۨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0014 {

    /* JADX INFO: renamed from: ۡۦۣۦ, reason: not valid java name and contains not printable characters */
    public static int f3 = 563;

    /* JADX INFO: renamed from: ۣۣ۟۟۠, reason: not valid java name and contains not printable characters */
    public static boolean m186(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((Handler) obj).sendMessage((Message) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۟ۢ۠۠, reason: not valid java name and contains not printable characters */
    public static boolean m187(Object obj) {
        if (C0015.m553() <= 0) {
            return ((O_0018) obj).O_0041();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟۟ۤ۠, reason: not valid java name and contains not printable characters */
    public static Bitmap.Config m188() {
        if (C0013.m114() > 0) {
            return Bitmap.Config.RGB_565;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۤ, reason: not valid java name and contains not printable characters */
    public static String m189(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).f1509O_0113;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۤ۟, reason: not valid java name and contains not printable characters */
    public static void m190(Object obj, int i) {
        if (m223() >= 0) {
            ((Handler) obj).removeMessages(i);
        }
    }

    /* JADX INFO: renamed from: ۟۠۟۟ۥ, reason: not valid java name and contains not printable characters */
    public static Pattern m191(Object obj) {
        if (C0017.m696() > 0) {
            return Pattern.compile((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۥ۟, reason: not valid java name and contains not printable characters */
    public static TextClock m192(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2991O_0031;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۦ۠, reason: not valid java name and contains not printable characters */
    public static int m193() {
        if (C0013.m114() > 0) {
            return O_0042.O_0029;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟ۢ, reason: not valid java name and contains not printable characters */
    public static boolean m194(Object obj, Object obj2) {
        if (m223() > 0) {
            return ((String) obj).endsWith((String) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۦۤ۠, reason: not valid java name and contains not printable characters */
    public static String m195(Object obj) {
        if (C0015.m553() < 0) {
            return ((O_0018) obj).f1504O_0077;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡ۟۠ۧ, reason: not valid java name and contains not printable characters */
    public static void m196(Object obj) {
        if (C0013.m114() > 0) {
            ((O_0018) obj).O_0053();
        }
    }

    /* JADX INFO: renamed from: ۟ۡ۠ۢ۠, reason: not valid java name and contains not printable characters */
    public static O_0022 m197(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3005O_0045;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۡۧ, reason: not valid java name and contains not printable characters */
    public static void m198(Object obj) {
        if (C0015.m553() <= 0) {
            ((O_0015) obj).O_0020();
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۟ۦ, reason: not valid java name and contains not printable characters */
    public static DisplayMetrics m199(Object obj) {
        if (m223() > 0) {
            return ((Resources) obj).getDisplayMetrics();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۡ۟ۤ, reason: not valid java name and contains not printable characters */
    public static int m200() {
        if (C0013.m114() > 0) {
            return Build.VERSION.SDK_INT;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۡۡ, reason: not valid java name and contains not printable characters */
    public static String m201(Object obj, Object obj2) {
        if (m223() >= 0) {
            try { return ((JSONObject) obj).getString((String) obj2); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۥۣۢ, reason: not valid java name and contains not printable characters */
    public static void m202(Object obj, Object obj2) {
        if (m223() > 0) {
            ((Handler) obj).removeCallbacksAndMessages(obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۢۦۨ۟, reason: not valid java name and contains not printable characters */
    public static Date m203(Object obj) {
        if (C0015.m553() < 0) {
            return ((Calendar) obj).getTime();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۡۨ, reason: not valid java name and contains not printable characters */
    public static RelativeLayout m204(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3032O_0009;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۦۥ, reason: not valid java name and contains not printable characters */
    public static O_0026 m205(Object obj) {
        if (m223() >= 0) {
            return ((O_0015) obj).f3096O_0055;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۨ۠, reason: not valid java name and contains not printable characters */
    public static boolean m206(Object obj) {
        if (C0013.m114() > 0) {
            return ((Activity) obj).isTaskRoot();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟, reason: not valid java name and contains not printable characters */
    public static DisplayMetrics m207(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3002O_0050;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۡۧۤ, reason: not valid java name and contains not printable characters */
    public static Display m208(Object obj) {
        if (C0015.m553() < 0) {
            return ((WindowManager) obj).getDefaultDisplay();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۧۨ, reason: not valid java name and contains not printable characters */
    public static void m209(Object obj) {
        if (C0015.m553() <= 0) {
            ((LivePlayActivity) obj).O_0020();
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۧۡۨ, reason: not valid java name and contains not printable characters */
    public static boolean m210(Object obj) {
        if (m223() > 0) {
            return ((O_0018) obj).O_0031();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۦ۟, reason: not valid java name and contains not printable characters */
    public static TextView m211(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LoginActivity) obj).f3029O_0003;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۟۠۟, reason: not valid java name and contains not printable characters */
    public static String m212(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).f1506O_0101;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۥۥ, reason: not valid java name and contains not printable characters */
    public static void m213(Object obj, int i, Object obj2) {
        if (C0013.m114() > 0) {
            ((Drawable) obj).setColorFilter(i, (PorterDuff.Mode) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۢ۟ۤ, reason: not valid java name and contains not printable characters */
    public static String m214() {
        if (C0013.m114() >= 0) {
            return LivePlayActivity.f2957O_0094;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۢۡۤ, reason: not valid java name and contains not printable characters */
    public static Integer[] m215(int i) {
        if (C0015.m553() < 0) {
            return LivePlayActivity.O_0015(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥ۟ۢۧ, reason: not valid java name and contains not printable characters */
    public static boolean m216(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            return ((String) obj).equals(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۡ۠ۦ, reason: not valid java name and contains not printable characters */
    public static void m217(Object obj, boolean z) {
        if (C0017.m696() >= 0) {
            ((ProgressBar) obj).setIndeterminate(z);
        }
    }

    /* JADX INFO: renamed from: ۟ۥۣۡۡ, reason: not valid java name and contains not printable characters */
    public static Object m218(Object obj) {
        if (C0015.m553() < 0) {
            return ((Iterator) obj).next();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۡۧۦ, reason: not valid java name and contains not printable characters */
    public static O_0042 m219() {
        if (C0015.m553() < 0) {
            return LivePlayActivity.O_0082;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۤۡ, reason: not valid java name and contains not printable characters */
    public static int m220(Object obj) {
        if (C0015.m553() < 0) {
            return ((O_0018) obj).f1505O_0100;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۣۡۢ, reason: not valid java name and contains not printable characters */
    public static int m221(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۟ۦۡۨۢ, reason: not valid java name and contains not printable characters */
    public static File m222(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((Context) obj).getExternalFilesDir((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۣۤۧ, reason: not valid java name and contains not printable characters */
    public static int m223() {
        return (-576) ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۟ۦۤۦ۟, reason: not valid java name and contains not printable characters */
    public static void m224(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            ((Display) obj).getSize((Point) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۦۥۤ۠, reason: not valid java name and contains not printable characters */
    public static ViewGroup.LayoutParams m225(Object obj) {
        if (C0015.m553() < 0) {
            return ((View) obj).getLayoutParams();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۥۧۡ, reason: not valid java name and contains not printable characters */
    public static File m226(Object obj) {
        if (C0017.m696() > 0) {
            return ((Context) obj).getCacheDir();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۧۨ۠, reason: not valid java name and contains not printable characters */
    public static boolean m227(Object obj) {
        if (C0015.m553() <= 0) {
            return ((SQLiteDatabase) obj).isOpen();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۠ۡ, reason: not valid java name and contains not printable characters */
    public static O_0010 m228(Object obj) {
        if (m223() > 0) {
            return ((O_0015) obj).f3106O_0057;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۢۨۢ, reason: not valid java name and contains not printable characters */
    public static int m229() {
        if (C0013.m114() >= 0) {
            return Process.myPid();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۧۤۦۧ, reason: not valid java name and contains not printable characters */
    public static boolean m230(Object obj) {
        if (m223() >= 0) {
            return ((O_0018) obj).f1468O_0038;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۦۨۢ, reason: not valid java name and contains not printable characters */
    public static String m231(Object obj) {
        if (C0013.m114() >= 0) {
            return ((StringBuilder) obj).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۨۥ۟, reason: not valid java name and contains not printable characters */
    public static String m232(Object obj, Object obj2, Object obj3) {
        if (m223() > 0) {
            return ((String) obj).replace((CharSequence) obj2, (CharSequence) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۢ۟۠, reason: not valid java name and contains not printable characters */
    public static String m233(String str) {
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

    /* JADX INFO: renamed from: ۣ۠ۡۧ, reason: not valid java name and contains not printable characters */
    public static void m234(Object obj) {
        if (m223() > 0) {
            ((LivePlayActivity) obj).O_0019();
        }
    }

    /* JADX INFO: renamed from: ۣ۠ۧۥ, reason: not valid java name and contains not printable characters */
    public static DLNARendererService m235(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3006O_0086;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۥۡۧ, reason: not valid java name and contains not printable characters */
    public static long m236(Object obj, Object obj2, long j) {
        if (C0017.m696() > 0) {
            return ((JSONObject) obj).optLong((String) obj2, j);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ۠ۨۥۥ, reason: not valid java name and contains not printable characters */
    public static boolean m237(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((HashSet) obj).add(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۨۧۥ, reason: not valid java name and contains not printable characters */
    public static int m238(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۡۡۤ, reason: not valid java name and contains not printable characters */
    public static Matcher m240(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((Pattern) obj).matcher((CharSequence) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۡۥۡ, reason: not valid java name and contains not printable characters */
    public static TextView m241(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2975O_0010;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡۥ۠۠, reason: not valid java name and contains not printable characters */
    public static void m242(Object obj) {
        if (m223() > 0) {
            ((LivePlayActivity) obj).finish();
        }
    }

    /* JADX INFO: renamed from: ۣۡۧۢ, reason: not valid java name and contains not printable characters */
    public static String m243() {
        if (C0015.m553() <= 0) {
            return Environment.DIRECTORY_DOCUMENTS;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡۨۥ۟, reason: not valid java name and contains not printable characters */
    public static void m244(int i) {
        if (m223() >= 0) {
            Process.killProcess(i);
        }
    }

    /* JADX INFO: renamed from: ۢ۟ۡۤ, reason: not valid java name and contains not printable characters */
    public static void m245(Object obj, boolean z) {
        if (C0017.m696() > 0) {
            ((Dialog) obj).setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: ۣۢ۟ۤ, reason: not valid java name and contains not printable characters */
    public static String m246() {
        if (m223() > 0) {
            return "";
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۢۡۢ, reason: not valid java name and contains not printable characters */
    public static PackageManager m247(Object obj) {
        if (C0017.m696() >= 0) {
            return ((Context) obj).getPackageManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۤ, reason: not valid java name and contains not printable characters */
    public static View m248(Object obj, int i) {
        if (C0013.m114() >= 0) {
            return ((Dialog) obj).findViewById(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۧۥ, reason: not valid java name and contains not printable characters */
    public static int m249(Object obj, int i) {
        if (C0017.m696() >= 0) {
            return ((Resources) obj).getColor(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۢۦ۟ۧ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m250(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f2979O_0013;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۦۣۧ, reason: not valid java name and contains not printable characters */
    public static p_0060.O_0001 m251(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3023O_0023;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۥۢ, reason: not valid java name and contains not printable characters */
    public static void m252(Object obj, int i) {
        if (m223() >= 0) {
            ((O_0042) obj).O_0018(i);
        }
    }

    /* JADX INFO: renamed from: ۣۣۡۥ, reason: not valid java name and contains not printable characters */
    public static ProgressBar m253(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3030O_0006;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦۨ۟, reason: not valid java name and contains not printable characters */
    public static boolean m254(Object obj) {
        if (C0017.m696() >= 0) {
            return ((ArrayList) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۧۡ, reason: not valid java name and contains not printable characters */
    public static p_0015.O_0001 m255(Object obj) {
        if (m223() > 0) {
            return ((O_0042) obj).f3303O_0026;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۧۧ۠, reason: not valid java name and contains not printable characters */
    public static HashMap m256(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3017O_0039;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۨۡ, reason: not valid java name and contains not printable characters */
    public static String m257(Object obj) {
        if (C0013.m114() >= 0) {
            return ((File) obj).getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۧ, reason: not valid java name and contains not printable characters */
    public static void m258(Object obj, int i) {
        if (m223() >= 0) {
            ((ImageView) obj).setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ۤۥۣۢ, reason: not valid java name and contains not printable characters */
    public static int m259() {
        if (C0017.m696() > 0) {
            return O_0015.f3054O_0047;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۣۣۧ, reason: contains not printable characters */
    public static O_0009 m260(Object obj) {
        if (C0015.m553() < 0) {
            return ((O_0015) obj).f3097O_0043;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۥۣۧۦ, reason: contains not printable characters */
    public static int m261() {
        if (m223() >= 0) {
            return O_0015.f3056O_0037;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۣ۟ۨ, reason: contains not printable characters */
    public static String m262(Object obj) {
        if (C0017.m696() > 0) {
            return ((O_0018) obj).f1507O_0117;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦ۠ۧۥ, reason: contains not printable characters */
    public static Object m263(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((HashMap) obj).remove(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۢ۟ۥ, reason: contains not printable characters */
    public static String m264(Object obj) {
        if (C0013.m114() >= 0) {
            return ((JSONObject) obj).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۢۨ, reason: contains not printable characters */
    public static Context m265(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Context) obj).getApplicationContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۤۥ, reason: contains not printable characters */
    public static int m266(Object obj, Object obj2, Object obj3, Object obj4) {
        if (m223() >= 0) {
            return ((SQLiteDatabase) obj).delete((String) obj2, (String) obj3, (String[]) obj4);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۨۢۨ, reason: contains not printable characters */
    public static void m267(Object obj, int i, float f) {
        if (m223() > 0) {
            ((TextView) obj).setTextSize(i, f);
        }
    }

    /* JADX INFO: renamed from: ۣۧ۠۠, reason: not valid java name and contains not printable characters */
    public static void m268(int i) {
        if (C0013.m114() >= 0) {
            System.exit(i);
        }
    }

    /* JADX INFO: renamed from: ۧۥۢ۠, reason: not valid java name and contains not printable characters */
    public static Level m269() {
        if (C0015.m553() < 0) {
            return Level.WARNING;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۨۥۦ, reason: not valid java name and contains not printable characters */
    public static Boolean m270() {
        if (C0015.m553() <= 0) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨ۠ۧۡ, reason: not valid java name and contains not printable characters */
    public static void m271(Object obj, int i) {
        if (C0015.m553() <= 0) {
            ((Dialog) obj).setContentView(i);
        }
    }

    /* JADX INFO: renamed from: ۨۦ۠ۡ, reason: not valid java name and contains not printable characters */
    public static void m272(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            ((RecyclerView) obj).addItemDecoration((RecyclerView.ItemDecoration) obj2);
        }
    }

    /* JADX INFO: renamed from: ۨۦۦ۠, reason: not valid java name and contains not printable characters */
    public static O_0003 m273(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3033O_0008;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۧۧۧ, reason: not valid java name and contains not printable characters */
    public static boolean m274(Object obj) {
        if (C0015.m553() < 0) {
            return ((HashSet) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۡۡۧۨ, reason: not valid java name and contains not printable characters */
    public static String m239(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
