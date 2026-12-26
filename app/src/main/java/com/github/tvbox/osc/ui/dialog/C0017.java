package com.github.tvbox.osc.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.ui.SubtitleView;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.nagasoft.player.VJPlayer;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.github.tvbox.osc.ui.dialog.ۣ۠ۡ۠, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0017 {

    /* JADX INFO: renamed from: ۟ۤۧۧ۠, reason: not valid java name and contains not printable characters */
    public static int f10 = 821;

    /* JADX INFO: renamed from: ۟۟۟ۦ۟, reason: not valid java name and contains not printable characters */
    public static int m651(Object obj) {
        if (C0014.m223() > 0) {
            return ((p_0023.O_0018) obj).O_0010();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟۟ۢۡ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m652(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).O_0040;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۦۦ, reason: not valid java name and contains not printable characters */
    public static boolean m653(Object obj, Object obj2, Object obj3, int i) {
        if (C0014.m223() >= 0) {
            return ((Context) obj).bindService((Intent) obj2, (ServiceConnection) obj3, i);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۡۤۡ, reason: not valid java name and contains not printable characters */
    public static int m654(Object obj) {
        if (C0015.m553() <= 0) {
            return ((FragmentManager) obj).getBackStackEntryCount();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟۠ۢ۠ۦ, reason: not valid java name and contains not printable characters */
    public static Object m655(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            return ((HashMap) obj).get(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۢۤۥ, reason: not valid java name and contains not printable characters */
    public static void m656(Object obj) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O_0032();
        }
    }

    /* JADX INFO: renamed from: ۟۠ۥۢۦ, reason: not valid java name and contains not printable characters */
    public static int m657(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۟۠ۥۦ۠, reason: not valid java name and contains not printable characters */
    public static boolean m658(Object obj) {
        if (m696() > 0) {
            return ((p_0023.O_0018) obj).f1467O_0030;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۥۦۤ, reason: not valid java name and contains not printable characters */
    public static void m659(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            ((DateFormat) obj).setTimeZone((TimeZone) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟۠ۧ۟۠, reason: not valid java name and contains not printable characters */
    public static p_0004.O_0007 m660(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2976O_0007;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۨۦۥ, reason: not valid java name and contains not printable characters */
    public static Pattern m661() {
        if (C0014.m223() >= 0) {
            return LoginActivity.f3028O_0007;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡ۟ۨۥ, reason: not valid java name and contains not printable characters */
    public static Iterator m662(Object obj) {
        if (m696() >= 0) {
            return ((Set) obj).iterator();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۡ۟ۥ, reason: not valid java name and contains not printable characters */
    public static String[] m663(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((String) obj).split((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۤۢۧ, reason: not valid java name and contains not printable characters */
    public static void m664(Object obj, boolean z) {
        if (m696() > 0) {
            ((LivePlayActivity) obj).O_0016(z);
        }
    }

    /* JADX INFO: renamed from: ۟ۡۤۦۣ, reason: not valid java name and contains not printable characters */
    public static Object m665(Object obj, int i) {
        if (C0015.m553() <= 0) {
            return ((ArrayList) obj).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static void m666(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            ((View) obj).setBackground((Drawable) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۡۧ۠, reason: not valid java name and contains not printable characters */
    public static void m667(Object obj, Object obj2) {
        if (m696() > 0) {
            ((MutableLiveData) obj).postValue(obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۢ۟۠ۤ, reason: not valid java name and contains not printable characters */
    public static void m668(Object obj) {
        if (C0013.m114() > 0) {
            ((ReentrantLock) obj).unlock();
        }
    }

    /* JADX INFO: renamed from: ۟ۢ۠ۨۨ, reason: not valid java name and contains not printable characters */
    public static Iterator m669(Object obj) {
        if (m696() >= 0) {
            return ((ArrayList) obj).iterator();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۦۦ, reason: not valid java name and contains not printable characters */
    public static void m670(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            ((TextClock) obj).setFormat12Hour((CharSequence) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۢۦ۠۟, reason: not valid java name and contains not printable characters */
    public static p_0060.O_0008 m671(Object obj) {
        if (C0013.m114() >= 0) {
            return ((LivePlayActivity) obj).f3007O_0057;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۨۤۡ, reason: not valid java name and contains not printable characters */
    public static FragmentManager m672(Object obj) {
        if (C0013.m114() > 0) {
            return ((FragmentActivity) obj).getSupportFragmentManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟۟۠, reason: not valid java name and contains not printable characters */
    public static p_0060.O_0014 m673(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f3025O_0089;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۠ۤۨ, reason: not valid java name and contains not printable characters */
    public static PopupWindow m674(Object obj) {
        if (C0013.m114() > 0) {
            return ((O_0042) obj).f3292O_0011;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۦۥ, reason: not valid java name and contains not printable characters */
    public static void m675(Object obj) {
        if (C0013.m114() > 0) {
            ((PopupWindow) obj).dismiss();
        }
    }

    /* JADX INFO: renamed from: ۣۣ۟ۡۥ, reason: not valid java name and contains not printable characters */
    public static boolean m676(Object obj) {
        if (C0014.m223() >= 0) {
            return ((File) obj).isDirectory();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۥۨ, reason: not valid java name and contains not printable characters */
    public static void m677(Object obj) {
        if (C0013.m114() >= 0) {
            ((Activity) obj).finish();
        }
    }

    /* JADX INFO: renamed from: ۣۣ۟ۧ۠, reason: not valid java name and contains not printable characters */
    public static void m678(Object obj, int i, int i2, int i3) {
        if (C0013.m114() >= 0) {
            ((O_0015) obj).O_0011(i, i2, i3);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۤۡۡ, reason: not valid java name and contains not printable characters */
    public static int m679(Object obj) {
        if (C0015.m553() < 0) {
            return ((JSONArray) obj).length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟ۥۦۣ, reason: not valid java name and contains not printable characters */
    public static void m680(Object obj) {
        if (C0013.m114() >= 0) {
            ((LoginActivity) obj).O_0014();
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۦ۠ۢ, reason: not valid java name and contains not printable characters */
    public static void m681() {
        if (C0015.m553() < 0) {
            LivePlayActivity.O_0013();
        }
    }

    /* JADX INFO: renamed from: ۟ۤ۟۠ۦ, reason: not valid java name and contains not printable characters */
    public static Object m682(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            return ((ConcurrentHashMap) obj).remove(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۡۦ, reason: not valid java name and contains not printable characters */
    public static PorterDuff.Mode m683() {
        if (C0014.m223() >= 0) {
            return PorterDuff.Mode.SRC_IN;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۦۦۧ, reason: not valid java name and contains not printable characters */
    public static long m684(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3011O_0051;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ۟ۤۨ۟ۡ, reason: not valid java name and contains not printable characters */
    public static String m685(String str) {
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

    /* JADX INFO: renamed from: ۟ۤۨۧۦ, reason: not valid java name and contains not printable characters */
    public static boolean m686() {
        if (C0014.m223() >= 0) {
            return O_0015.f3063O_0069;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۤۢۦ, reason: not valid java name and contains not printable characters */
    public static boolean m687(Object obj) {
        if (C0015.m553() < 0) {
            return ((p_0023.O_0018) obj).f1473O_0035;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۥۧۧ, reason: not valid java name and contains not printable characters */
    public static boolean m688(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            return ((JSONObject) obj).has((String) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۨ۟ۨ, reason: not valid java name and contains not printable characters */
    public static void m689(Object obj, float f) {
        if (C0014.m223() >= 0) {
            ((View) obj).setTranslationX(f);
        }
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۡۧ, reason: not valid java name and contains not printable characters */
    public static void m690(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            ((Handler) obj).removeCallbacks((Runnable) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۢۥ, reason: not valid java name and contains not printable characters */
    public static int m691(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            return ((Calendar) obj).compareTo((Calendar) obj2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦ۠ۤۦ, reason: not valid java name and contains not printable characters */
    public static Calendar m692() {
        if (C0014.m223() > 0) {
            return Calendar.getInstance();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۡۨ, reason: not valid java name and contains not printable characters */
    public static boolean m693(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((ArrayList) obj).add(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۥۢۥ, reason: not valid java name and contains not printable characters */
    public static int m694(Object obj) {
        if (m696() > 0) {
            return ((KeyEvent) obj).getAction();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۨ۟ۨ, reason: not valid java name and contains not printable characters */
    public static boolean m695(Object obj, Object obj2) {
        if (m696() >= 0) {
            return ((HashMap) obj).containsKey(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۢۥ۟, reason: not valid java name and contains not printable characters */
    public static int m696() {
        return 403 ^ C0014.f3;
    }

    /* JADX INFO: renamed from: ۟ۧۦۤۦ, reason: not valid java name and contains not printable characters */
    public static void m698(Object obj, float f) {
        if (C0013.m114() >= 0) {
            ((GradientDrawable) obj).setCornerRadius(f);
        }
    }

    /* JADX INFO: renamed from: ۠۠ۥۨ, reason: not valid java name and contains not printable characters */
    public static boolean m699(Object obj) {
        if (C0014.m223() >= 0) {
            return ((Cursor) obj).moveToFirst();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۢ۠ۢ, reason: not valid java name and contains not printable characters */
    public static boolean m700(Object obj) {
        if (C0014.m223() > 0) {
            return ((Matcher) obj).find();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣۡ۠, reason: not valid java name and contains not printable characters */
    public static int m701(Object obj) {
        if (C0014.m223() > 0) {
            return ((p_0023.O_0018) obj).f1446O_0009;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۡۢۧۥ, reason: not valid java name and contains not printable characters */
    public static p_0060.O_0010 m702(Object obj) {
        if (C0013.m114() >= 0) {
            return ((LivePlayActivity) obj).f3022O_0044;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۡ۠ۤ, reason: not valid java name and contains not printable characters */
    public static void m703(Object obj) {
        if (C0015.m553() <= 0) {
            ((FragmentManager) obj).popBackStack();
        }
    }

    /* JADX INFO: renamed from: ۡۤۢ۟, reason: not valid java name and contains not printable characters */
    public static String m704(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            return String.format((String) obj, (Object[]) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡۦۣۣ, reason: not valid java name and contains not printable characters */
    public static boolean m705(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((Handler) obj).post((Runnable) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۡۧۨۥ, reason: not valid java name and contains not printable characters */
    public static int m706(Object obj, Object obj2) {
        if (m696() > 0) {
            try { return ((JSONObject) obj).getInt((String) obj2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۡۨۨۤ, reason: not valid java name and contains not printable characters */
    public static TimeZone m707() {
        if (m696() >= 0) {
            return TimeZone.getDefault();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۢۡۡ, reason: not valid java name and contains not printable characters */
    public static boolean m708(Object obj) {
        if (C0015.m553() < 0) {
            return ((p_0023.O_0018) obj).O_0030();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۢۧۥ۟, reason: not valid java name and contains not printable characters */
    public static Iterator m709(Object obj) {
        if (C0015.m553() <= 0) {
            return ((List) obj).iterator();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۠ۡۡ, reason: not valid java name and contains not printable characters */
    public static TextView m710(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2983O_0016;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣۤ, reason: not valid java name and contains not printable characters */
    public static void m711(Object obj) {
        if (C0014.m223() >= 0) {
            ((View) obj).clearAnimation();
        }
    }

    /* JADX INFO: renamed from: ۣۥ۟ۧ, reason: not valid java name and contains not printable characters */
    public static boolean m712(Object obj) {
        if (m696() >= 0) {
            return ((LivePlayActivity) obj).O_0017();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۥۣۤ, reason: not valid java name and contains not printable characters */
    public static boolean m713(Object obj) {
        if (m696() > 0) {
            return ((p_0023.O_0018) obj).O_0020();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۤ۠۟ۤ, reason: not valid java name and contains not printable characters */
    public static void m714(Object obj, Object obj2, Object obj3) {
        if (C0014.m223() >= 0) {
            ((LiveData) obj).observe((LifecycleOwner) obj2, (Observer) obj3);
        }
    }

    /* JADX INFO: renamed from: ۤ۠ۥۧ, reason: not valid java name and contains not printable characters */
    public static void m715(Object obj, Object obj2) {
        if (m696() >= 0) {
            ((Context) obj).startActivity((Intent) obj2);
        }
    }

    /* JADX INFO: renamed from: ۤ۠ۦۥ, reason: not valid java name and contains not printable characters */
    public static StringBuilder m716(Object obj, Object obj2) {
        if (m696() >= 0) {
            return ((StringBuilder) obj).append((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢ۠ۥ, reason: not valid java name and contains not printable characters */
    public static int m717(Object obj, int i) {
        if (C0013.m114() >= 0) {
            return ((Resources) obj).getDimensionPixelSize(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥ۠ۤۦ, reason: contains not printable characters */
    public static boolean m718() {
        if (C0013.m114() > 0) {
            return LivePlayActivity.f2969O_0105;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۥۤ۟ۤ, reason: contains not printable characters */
    public static ImageView m719(Object obj) {
        if (C0013.m114() >= 0) {
            return ((LivePlayActivity) obj).f2980O_0004;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۥۨ۟, reason: contains not printable characters */
    public static String m720(Object obj) {
        if (C0014.m223() > 0) {
            return URLEncoder.encode((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۥ۠ۨ, reason: contains not printable characters */
    public static boolean m721(Object obj) {
        if (C0014.m223() > 0) {
            return ((File) obj).mkdirs();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۦۧۥۡ, reason: contains not printable characters */
    public static String m722(Object obj) {
        if (C0013.m114() > 0) {
            return ((String) obj).trim();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۧۦ۟, reason: contains not printable characters */
    public static int m723(Object obj) {
        if (m696() > 0) {
            return Color.parseColor((String) obj);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۨۨۤ, reason: contains not printable characters */
    public static VJPlayer m724(Object obj) {
        if (C0013.m114() >= 0) {
            return ((LivePlayActivity) obj).f3018O_0042;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۡۧۢ, reason: not valid java name and contains not printable characters */
    public static void m725(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            ((View) obj).setOnClickListener((View.OnClickListener) obj2);
        }
    }

    /* JADX INFO: renamed from: ۧۢۧ۠, reason: not valid java name and contains not printable characters */
    public static void m726(Object obj, int i, int i2, int i3, boolean z) {
        if (C0014.m223() >= 0) {
            ((LivePlayActivity) obj).O_0021(i, i2, i3, z);
        }
    }

    /* JADX INFO: renamed from: ۧۥۨ, reason: not valid java name and contains not printable characters */
    public static Object m727(Object obj, Object obj2, Object obj3) {
        if (m696() >= 0) {
            return ((LruCache) obj).put(obj2, obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۧۡۧ, reason: not valid java name and contains not printable characters */
    public static void m728(Object obj) {
        if (m696() > 0) {
            ((LivePlayActivity) obj).O_0004();
        }
    }

    /* JADX INFO: renamed from: ۧۨ۟, reason: not valid java name and contains not printable characters */
    public static SubtitleView m729() {
        if (C0013.m114() >= 0) {
            return LivePlayActivity.f2960O_0092;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨ۟ۤۦ, reason: not valid java name and contains not printable characters */
    public static JSONObject m730(Object obj, Object obj2, int i) {
        if (C0014.m223() >= 0) {
            try { return ((JSONObject) obj).put((String) obj2, i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۨ۠, reason: not valid java name and contains not printable characters */
    public static Configuration m731(Object obj) {
        if (C0014.m223() > 0) {
            return ((Resources) obj).getConfiguration();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۤۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m732(Object obj) {
        if (C0013.m114() >= 0) {
            return ((p_0023.O_0018) obj).O_0043();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۨۦۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m733(Object obj) {
        if (m696() > 0) {
            return ((File) obj).canRead();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۥۥۨ, reason: not valid java name and contains not printable characters */
    public static String m697(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
