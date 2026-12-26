package com.github.tvbox.osc.ui.activity;

import p_0007.O_0003;
import p_0015.O_0017;
import p_0038.O_0009;
import p_0041.O_0010;
import p_0023.O_0008;
import p_0023.O_0016;
import p_0023.O_0018;
import p_0056.O_0006;
import p_0056.O_0005;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.LruCache;
import android.view.Display;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import com.bumptech.glide.O_0002;
import com.bumptech.glide.O_0015;
import com.bumptech.glide.O_0022;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.base.O_0001;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.github.tvbox.osc.ui.dialog.C0016;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O_0020;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.TbsListener;
import defpackage.jkqj;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public class LoginActivity extends O_0001 implements Handler.Callback, Runnable {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static String f3027O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static Pattern f3028O_0007;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static short[] f5short;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public TextView f3029O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ProgressBar f3030O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Handler f3031O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public RelativeLayout f3032O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0003 f3033O_0008;

    static {
        int iM552 = C0015.m552("ۡۥۡ");
        __initLoop: while (true) {
            switch (iM552) {
                case 1748797:
                    f5short = new short[]{1590, 1597, 1614, 1573, 1592, 1580, 1652, 1592, 1651, 1620, 1592, 1619, 1608, 1646, 1571, 1640, 1641, 1614, 1573, 1592, 1580, 1652, 1592, 1651, 1620, 1592, 1619, 1608, 1646, 1581, 1640, 1596, 2796, 2787, 2793, 2815, 2786, 2788, 2793, 2723, 2813, 2792, 2815, 2784, 2788, 2814, 2814, 2788, 2786, 2787, 2723, 2783, 2760, 2764, 2761, 2770, 2760, 2773, 2777, 2760, 2783, 2755, 2764, 2753, 2770, 2782, 2777, 2754, 2783, 2764, 2762, 2760, 579, 588, 582, 592, 589, 587, 582, 524, 594, 583, 592, 591, 587, 593, 593, 587, 589, 588, 524, 629, 624, 619, 630, 615, 637, 615, 634, 630, 615, 624, 620, 611, 622, 637, 625, 630, 621, 624, 611, 613, 615, 1473, 1410, 1409, 1417, 1409, 2117, 2117, 2117, 2117, 2161, 2161, 2136, 2136, 2164, 2164, 2129, 2129, 2127, 2127, 3056, 2995, 2992, 3000, 2992, 3057, 2991, 2993, 3000, 24165, 22754, -30074, 27685, -32268, 29988, 21371, -30865, -2736, 26861, 21670, 20782, -29453, 26366, 24800, -894, -30599, 31107, 22400, 928, 928, 928, -32448, 21943, 24216, 23071, 20975, 28148, -25369, 17672, 17465, 25044, 21647, 17864, 32671, -2634, 21244, 22796, 25879, -27644, 24964, -27706, 628, 629, 31326, 22954, 23393, 25919, 2693, 1309, 1373, 1372, 1374, 1366, 1367, 1370, 1362, 997, 1015, 1008, 996, 1019, 1015, 997, 973, 1016, 993, 1009, 1021, 1014, 1015, 956, 1016, 993, 1065, 2858, 2898, -30301, 28416, -29923, 30100, -30947, 25022, -31325, 31530, 21964, 24090, 21703, 22059, -27960, 579, 579, 579, 579, 535, 631, 631, 535, 606, 606, 3009, 3031, 3038, 3031, 3025, 3014, 2994, 3057, 3066, 3059, 3068, 3068, 3063, 3070, 3021, 3065, 3063, 3051, 2994, 3028, 3008, 3037, 3039, 2994, 3063, 3042, 3061, 3021, 3062, 3059, 3046, 3059, 2994, 3013, 3034, 3031, 3008, 3031, 2994, 3062, 3059, 3046, 3063, 2994, 2990, 2994, 2989, 2695, 2706, 2693, 2749, 2694, 2691, 2710, 2691, 655, 650, 671, 654, 715, 727, 715, 724, 1399, 1378, 1397, 1357, 1398, 1395, 1382, 1395, 1340, 1400, 1377, 1405, 1404, 2970, 2959, 2968, 2956, 1070, 1057, 1069, 1061, 780, 2351, 2412, 2415, 2407, 2415};
                    if ((C0016.f9 | (C0015.f6 - 7666)) < 0) {
                        iM552 = (C0016.f9 % C0014.f3) + 1753165;
                    } else {
                        C0016.f9 = 20;
                        iM552 = C0015.m552("ۦۥۨ");
                    }
                    break;
                case 1751527:
                    break __initLoop;
                case 1753607:
                    f3028O_0007 = C0014.m191(C0017.m697(m501(), 0, 32, 1557));
                    if (C0017.f10 - (C0017.f10 - 8545) > 0) {
                        iM552 = (C0014.f3 - C0015.f6) + 1750189;
                    } else {
                        C0014.m223();
                        iM552 = C0017.m657("ۡۥۡ");
                    }
                    break;
                case 1753609:
                    if (C0013.f2 < 0) {
                        iM552 = (C0013.f2 / C0013.f2) + 1748796;
                    } else {
                        C0016.f9 = 77;
                        iM552 = C0016.m643("ۢۢۤ");
                    }
                    break;
            }
        }
    }

    public LoginActivity() {
        int iM152 = C0013.m152("ۢۥۧ");
        while (true) {
            switch (iM152) {
                case 1749764:
                    this.f3031O_0005 = new Handler(C0013.m102(), this);
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                    }
                    iM152 = C0013.m152("ۧۨۦ");
                    break;
                case 1751620:
                    if (C0016.m649() < 0) {
                        iM152 = (C0017.f10 * C0013.f2) + 2073238;
                    } else {
                        C0015.f6 = 9;
                        iM152 = C0016.m643("۟ۧۦ");
                    }
                    break;
                case 1754661:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟۟ۦۣ, reason: not valid java name and contains not printable characters */
    public static void m483() {
        String str;
        int iM643 = C0016.m643("ۢ۟۟");
        while (true) {
            switch (iM643) {
                case 56514:
                case 1752493:
                    if ((C0014.f3 | (C0016.f9 * 4495)) <= 0) {
                        C0014.f3 = 81;
                        iM643 = C0015.m552("ۧۧ۟");
                    } else {
                        iM643 = (C0015.f6 - C0017.f10) + 1753187;
                    }
                    break;
                case 1746974:
                    iM643 = C0015.f6 >= 0 ? C0016.m643("ۤۤ۠") : (C0015.f6 | C0014.f3) ^ (-1748569);
                    break;
                case 1748828:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 27;
                        iM643 = C0015.m552("۟ۨۧ");
                    } else {
                        iM643 = C0014.f3 + C0016.f9 + 1751488;
                    }
                    break;
                case 1749570:
                    if (C0017.m696() > 0) {
                        iM643 = (C0015.f6 ^ C0013.f2) ^ 1756015;
                    } else if (C0015.f6 >= 0) {
                    }
                    break;
                case 1751591:
                    break;
                case 1754475:
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        str = "ۧ۠ۦ";
                    } else {
                        str = "ۢ۟۟";
                    }
                    iM643 = C0017.m657(str);
                    break;
                case 1755616:
                    p_0023.O_0001.O_0005();
                    str = "ۤۢۥ";
                    iM643 = C0017.m657(str);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۢۧۨ, reason: not valid java name and contains not printable characters */
    public static O_0008 m484(Object obj) {
        O_0008 o_0008;
        Object obj2;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        String str;
        int iM221 = C0014.m221("ۧۧۧ");
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = null;
        O_0008 o_0008O_0005 = null;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = null;
        while (true) {
            switch (iM221) {
                case 56325:
                    if (C0015.f6 * (C0015.f6 % 2204) <= 0) {
                        C0017.m696();
                        str = "ۨۡ۠";
                    } else {
                        str = "ۧۧۧ";
                    }
                    iM221 = C0013.m152(str);
                    break;
                case 1746972:
                    iM221 = C0016.m643("ۣ۠ۤ");
                    break;
                case 1747686:
                    break;
                case 1750567:
                case 1752617:
                    iM221 = (C0014.f3 / C0014.f3) ^ 1747687;
                    break;
                case 1750752:
                    o_0008 = null;
                    obj2 = "ۦۢۡ";
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0008;
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0008O_0005;
                    iM221 = C0013.m152(obj2);
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    o_0008O_0005 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
                    break;
                case 1751589:
                    if (C0017.f10 / (C0016.f9 ^ 7659) != 0) {
                        C0015.m553();
                        iM221 = C0014.m221("ۣۤۢ");
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = o_0008O_0005;
                    } else {
                        obj2 = "۠۠ۦ";
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0008O_0005;
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = o_0008O_0005;
                        iM221 = C0013.m152(obj2);
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                        o_0008O_0005 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
                    }
                    break;
                case 1752675:
                    iM221 = C0016.f9 - (C0016.f9 / (-7939)) <= 0 ? C0015.m552("۠۟ۧ") : C0015.m552("ۣۦۣ");
                    break;
                case 1753509:
                    if (C0017.m696() <= 0) {
                        iM221 = C0013.m152("ۧۧۧ");
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                    } else {
                        iM221 = (C0013.f2 | C0017.f10) + 1747109;
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                    }
                    break;
                case 1754631:
                    if (C0014.m223() >= 0) {
                        iM221 = C0014.m221("ۣۨۤ");
                    } else if (C0016.f9 - (C0016.f9 / (-7939)) <= 0) {
                    }
                    break;
                case 1755495:
                    o_0008O_0005 = O_0008.O_0005((Context) obj);
                    if (C0017.m696() <= 0) {
                        o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                        obj2 = "ۦۢۡ";
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0008;
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0008O_0005;
                        iM221 = C0013.m152(obj2);
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                        o_0008O_0005 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
                    } else {
                        iM221 = (C0015.f6 | C0013.f2) + 1751846;
                    }
                    break;
                default:
                    break;
            }
            return o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۦ۠, reason: not valid java name and contains not printable characters */
    public static p_0038.O_0001 m485(Object obj, boolean z) {
        String str;
        p_0038.O_0001 o_0001;
        p_0038.O_0001 o_0001O_0035;
        p_0038.O_0001 o_00012 = null;
        p_0038.O_0001 o_00013 = null;
        int iM152 = C0013.m152("ۤۢ۠");
        while (true) {
            switch (iM152) {
                case 56325:
                    break;
                case 56509:
                    iM152 = (C0017.f10 ^ C0017.f10) ^ 1747651;
                    break;
                case 1746968:
                    if (C0015.f6 / (C0014.f3 + 2569) != 0) {
                        C0017.m696();
                        o_00013 = o_00012;
                        iM152 = C0016.m643("ۣۦ۟");
                    } else {
                        o_0001 = o_00012;
                        iM152 = C0013.m152("۠ۥ");
                        o_00013 = o_0001;
                    }
                    break;
                case 1747651:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 87;
                        o_0001O_0035 = o_00012;
                        iM152 = C0015.m552("۟ۨۡ");
                        o_00012 = o_0001O_0035;
                    } else {
                        iM152 = C0017.m657("ۥۣۡ");
                    }
                    break;
                case 1749574:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 0;
                        str = "ۣۢ۟";
                    } else {
                        str = "ۣۢۡ";
                    }
                    iM152 = C0016.m643(str);
                    break;
                case 1749636:
                case 1754626:
                    iM152 = (C0013.f2 * C0017.f10) + 379799;
                    break;
                case 1750748:
                    o_0001O_0035 = ((p_0038.O_0001) obj).O_0035(z);
                    iM152 = C0015.m552("۟ۨۡ");
                    o_00012 = o_0001O_0035;
                    break;
                case 1751586:
                    if (C0017.m696() >= 0) {
                        iM152 = C0017.m657(C0017.m696() <= 0 ? "ۣۧۧ" : "ۣۦ۟");
                    } else {
                        iM152 = (C0017.f10 ^ C0017.f10) ^ 1747651;
                    }
                    break;
                case 1752519:
                    if ((C0014.f3 | (C0013.f2 - 2349)) >= 0) {
                        o_0001 = null;
                        iM152 = C0013.m152("۠ۥ");
                        o_00013 = o_0001;
                    } else {
                        o_00013 = null;
                        iM152 = (C0016.f9 / C0014.f3) ^ 1749574;
                    }
                    break;
                case 1754507:
                    iM152 = (C0013.f2 / C0015.f6) + 1751586;
                    break;
                default:
                    break;
            }
            return o_00013;
        }
    }

    /* JADX INFO: renamed from: ۟۠ۨ۟۠, reason: not valid java name and contains not printable characters */
    public static void m486(Object obj) {
        String str;
        int iM552 = C0015.m552("ۤ۟");
        while (true) {
            switch (iM552) {
                case 56443:
                    if (C0017.m696() >= 0) {
                        iM552 = C0015.f6 >= 0 ? C0014.m221("ۣۡ۠") : (C0016.f9 | C0016.f9) ^ 1748516;
                    }
                    break;
                case 1747835:
                    return;
                case 1748734:
                    if (C0015.f6 + (C0013.f2 % 1570) >= 0) {
                        C0015.f6 = 49;
                        str = "ۨ۟ۨ";
                    } else {
                        str = "ۨ۟۠";
                    }
                    iM552 = C0014.m221(str);
                    continue;
                case 1748894:
                    ((p_0023.O_0001) obj).O_0009();
                    if (C0017.m696() <= 0) {
                        iM552 = C0014.m221("ۨ۟۠");
                    } else {
                        iM552 = (C0016.f9 % C0017.f10) ^ 1747649;
                        continue;
                    }
                    break;
                case 1754655:
                case 1755337:
                    if (C0013.f2 % (C0014.f3 % 6587) >= 0) {
                        C0016.f9 = 70;
                        iM552 = C0016.m643("ۤۧ۟");
                    } else {
                        iM552 = C0013.m152("۠ۥ۠");
                        continue;
                    }
                    break;
                case 1755345:
                    break;
                case 1755462:
                    iM552 = C0017.m657((C0016.f9 ^ (C0015.f6 * 5001)) >= 0 ? "ۣۢۤ" : "ۤ۟");
                    continue;
                default:
                    continue;
            }
            iM552 = (C0014.f3 * C0013.f2) + 1970556;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x004a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡ۟۟ۨ, reason: not valid java name and contains not printable characters */
    public static HashMap m487() {
        String str;
        HashMap map;
        String str2;
        int iM643 = C0016.m643("ۡۨ۟");
        HashMap map2 = null;
        HashMap map3 = null;
        while (true) {
            switch (iM643) {
                case 56290:
                    if (C0013.f2 * (C0016.f9 % (-8499)) >= 0) {
                        C0017.m696();
                        iM643 = C0014.m221("ۣۤۡ");
                    } else {
                        iM643 = (C0016.f9 * C0014.f3) + 1500042;
                    }
                    break;
                case 1746877:
                    iM643 = C0017.f10 / (C0015.f6 / (-7)) <= 0 ? C0014.m221("ۣ۟۠") : (C0013.f2 - C0017.f10) + 1753949;
                    break;
                case 1747774:
                case 1752458:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        str2 = "ۥۦۣ";
                        iM643 = C0015.m552(str2);
                    } else {
                        iM643 = C0015.m552("ۥۨۢ");
                    }
                    break;
                case 1748707:
                    iM643 = (C0014.f3 / C0014.f3) ^ 1752459;
                    break;
                case 1748888:
                    if (C0014.m223() >= 0) {
                        if (C0016.m649() >= 0) {
                            C0014.f3 = 90;
                            iM643 = C0015.m552("ۨۥ۠");
                        } else {
                            str2 = "ۨۥ۠";
                            iM643 = C0015.m552(str2);
                        }
                    } else if (C0017.f10 / (C0015.f6 / (-7)) <= 0) {
                    }
                    break;
                case 1751563:
                    if (C0017.f10 / (C0016.f9 * 2137) != 0) {
                        C0017.m696();
                        iM643 = C0015.m552("۟ۡ");
                        map3 = null;
                    } else {
                        iM643 = (C0017.f10 + C0013.f2) ^ 1748808;
                        map3 = null;
                    }
                    break;
                case 1751684:
                    str = "ۥۨۢ";
                    map = map2;
                    map3 = map2;
                    iM643 = C0014.m221(str);
                    map2 = map;
                    break;
                case 1752734:
                    iM643 = C0015.m552(C0017.f10 <= 0 ? "ۡۨ۟" : "ۤۡۨ");
                    break;
                case 1752735:
                    break;
                case 1755523:
                    map = O_0005.f1601O_0001;
                    if ((C0017.f10 | (C0015.f6 + 2922)) <= 0) {
                        C0015.m553();
                        str = "ۤۡۨ";
                        iM643 = C0014.m221(str);
                        map2 = map;
                    } else {
                        iM643 = (C0016.f9 + C0017.f10) ^ 1752683;
                        map2 = map;
                    }
                    break;
                default:
                    break;
            }
            return map3;
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۡۡۡ, reason: not valid java name and contains not printable characters */
    public static void m488() {
        int iM643 = C0016.m643("ۧۧۦ");
        while (true) {
            switch (iM643) {
                case 1749725:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM643 = C0016.m643("ۦۢۧ");
                    } else {
                        iM643 = (C0017.f10 / C0016.f9) + 1753515;
                        continue;
                    }
                    break;
                case 1749853:
                    p_0023.O_0001.O_0012();
                    if (C0016.m649() >= 0) {
                        iM643 = C0016.m643("ۦۢۨ");
                    } else {
                        iM643 = (C0014.f3 | C0013.f2) ^ (-1752142);
                        continue;
                    }
                    break;
                case 1752517:
                    return;
                case 1753515:
                case 1753516:
                    if (C0013.f2 + (C0013.f2 % (-2699)) >= 0) {
                        iM643 = C0015.m552("ۣۤۡ");
                    } else {
                        iM643 = C0017.f10 + C0016.f9 + 1751254;
                        continue;
                    }
                    break;
                case 1753540:
                    if (C0016.f9 + (C0013.f2 / (-8917)) <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("ۧ۟ۦ");
                    } else {
                        iM643 = (C0015.f6 * C0015.f6) + 1154005;
                        continue;
                    }
                    break;
                case 1754630:
                    if (C0014.m223() <= 0) {
                        break;
                    } else if (C0013.f2 * (C0015.f6 % 6690) <= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۦۣۡ");
                    } else {
                        iM643 = (C0013.f2 | C0016.f9) + 1749855;
                    }
                    break;
                case 1755491:
                    break;
                default:
                    continue;
            }
            if (C0014.m223() <= 0) {
                C0014.m223();
                iM643 = C0014.m221("۠۠ۥ");
            } else {
                iM643 = (C0014.f3 + C0017.f10) ^ 1750965;
            }
        }
    }

    /* JADX INFO: renamed from: ۟ۡۧ۠ۡ, reason: not valid java name and contains not printable characters */
    public static void m489(Object obj, Object obj2) {
        String str;
        int iM657 = C0017.m657("ۧ۟ۤ");
        while (true) {
            switch (iM657) {
                case 56571:
                    O_0016.O_0002((File) obj, (String) obj2);
                    if (C0015.f6 - (C0015.f6 % 8948) != 0) {
                        C0016.m649();
                    }
                    iM657 = C0015.m552("ۣۢۥ");
                    continue;
                case 1746721:
                    iM657 = (C0017.f10 % C0017.f10) + 1754380;
                    continue;
                case 1746973:
                case 1751594:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        str = "۠ۡ۠";
                    } else {
                        str = "ۣۢۥ";
                    }
                    iM657 = C0014.m221(str);
                    continue;
                case 1749700:
                    return;
                case 1753414:
                    break;
                case 1754380:
                    if (C0017.m696() <= 0) {
                        break;
                    } else if (C0015.f6 + (C0014.f3 ^ (-5983)) >= 0) {
                        C0015.f6 = 42;
                        iM657 = C0015.m552("ۨ۠ۧ");
                    } else {
                        iM657 = (C0017.f10 % C0015.f6) + 56525;
                    }
                    break;
                case 1755375:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 45;
                        iM657 = C0015.m552("ۦ۟۟");
                    } else {
                        iM657 = (C0016.f9 % C0014.f3) + 1751152;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            iM657 = C0014.m221(C0016.m649() >= 0 ? "ۣۥۤ" : "ۨ۠ۧ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۧۦۡ, reason: not valid java name and contains not printable characters */
    public static Object m490(Object obj, Object obj2, Object obj3) {
        String str;
        Object obj4;
        Object obj5 = null;
        Object obj6 = null;
        int iM152 = C0013.m152("ۧ۠ۤ");
        while (true) {
            switch (iM152) {
                case 56417:
                    str = "ۣۤۢ";
                    obj4 = null;
                    obj6 = obj4;
                    iM152 = C0017.m657(str);
                    break;
                case 56446:
                    iM152 = (C0017.f10 / C0013.f2) + 1754413;
                    break;
                case 1747653:
                    iM152 = (C0015.f6 | C0014.f3) ^ (-56678);
                    break;
                case 1750664:
                case 1755554:
                    if ((C0014.f3 | (C0014.f3 ^ (-2606))) >= 0) {
                        C0015.f6 = 62;
                        iM152 = C0013.m152("ۣۡۧ");
                    } else {
                        iM152 = C0017.m657("ۥ۠۠");
                    }
                    break;
                case 1750689:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 33;
                        iM152 = C0015.m552("۠۟ۤ");
                    } else {
                        iM152 = C0016.m643("ۣۣۨ");
                    }
                    break;
                case 1750723:
                    if (C0016.f9 <= 0) {
                        str = "۟۠۠";
                        obj4 = obj6;
                        obj6 = obj4;
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0013.f2 / C0015.f6) + 1747653;
                    }
                    break;
                case 1752485:
                    break;
                case 1754411:
                    if (C0015.m553() < 0) {
                        iM152 = (C0015.f6 / C0014.f3) + 1755467;
                    } else if (C0016.f9 <= 0) {
                        str = "۟۠۠";
                        obj4 = obj6;
                        obj6 = obj4;
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0013.f2 / C0015.f6) + 1747653;
                    }
                    break;
                case 1754625:
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 24;
                        obj6 = obj5;
                        iM152 = C0013.m152("ۣۥۥ");
                    } else {
                        obj6 = obj5;
                        iM152 = (C0015.f6 % C0016.f9) + 1752818;
                    }
                    break;
                case 1755466:
                    Object objFromJson = ((Gson) obj).fromJson((String) obj2, (Type) obj3);
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 72;
                        obj5 = objFromJson;
                        iM152 = C0014.m221("ۣۣۨ");
                    } else {
                        obj5 = objFromJson;
                        iM152 = (C0015.f6 | C0016.f9) + 1755142;
                    }
                    break;
                default:
                    break;
            }
            return obj6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۧۨۥ, reason: not valid java name and contains not printable characters */
    public static String m491() {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM221 = C0014.m221("ۣ۟ۡ");
        while (true) {
            switch (iM221) {
                case 1746813:
                    if (C0017.m696() < 0) {
                        if (C0016.f9 - (C0013.f2 + 2720) >= 0) {
                            C0016.m649();
                            str3 = "ۣۤ۟";
                        } else {
                            str3 = "ۣۨۥ";
                        }
                        iM221 = C0014.m221(str3);
                    } else if (C0015.m553() >= 0) {
                        C0015.f6 = 40;
                        str2 = "۠ۦۧ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1747839:
                    str5 = str4;
                    iM221 = (C0017.f10 ^ C0013.f2) + 1754215;
                    break;
                case 1747843:
                    String str6 = p_0023.O_0001.f1342O_0022;
                    if (C0015.m553() >= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۦۢۦ");
                        str4 = str6;
                    } else {
                        iM221 = 1747839 + (C0014.f3 / C0015.f6);
                        str4 = str6;
                    }
                    break;
                case 1747873:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        str = "ۣۥۡ";
                    } else {
                        str = "ۣ۟ۡ";
                    }
                    iM221 = C0017.m657(str);
                    break;
                case 1750782:
                case 1754599:
                    iM221 = (C0017.f10 | C0013.f2) + 1753651;
                    break;
                case 1752708:
                    if (C0016.f9 - (C0013.f2 + 2720) >= 0) {
                        C0016.m649();
                        str3 = "ۣۤ۟";
                    } else {
                        str3 = "ۣۨۥ";
                    }
                    iM221 = C0014.m221(str3);
                    break;
                case 1753446:
                    iM221 = C0014.f3 * (C0013.f2 ^ 3147) >= 0 ? C0014.m221("۠ۥۨ") : (C0014.f3 % C0017.f10) ^ 1750221;
                    break;
                case 1753514:
                    break;
                case 1754477:
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        str5 = null;
                        iM221 = C0013.m152("ۣۧۢ");
                    } else {
                        str5 = null;
                        iM221 = (C0013.f2 ^ C0017.f10) + 1754147;
                    }
                    break;
                case 1755466:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 31;
                        iM221 = C0016.m643("ۣ۟ۡ");
                    } else {
                        str2 = "ۧۢۨ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢ۠ۧ, reason: not valid java name and contains not printable characters */
    public static void m492() {
        String str;
        int iM657 = C0017.m657("ۣۣ۠");
        while (true) {
            switch (iM657) {
                case 1746938:
                    iM657 = C0017.f10 % (C0015.f6 | 8951) <= 0 ? C0016.m643("ۣۡۡ") : (C0014.f3 ^ C0013.f2) + 1748731;
                    break;
                case 1747649:
                case 1749695:
                    iM657 = C0017.f10 <= 0 ? C0016.m643("۟۟۟") : (C0016.f9 - C0017.f10) + 1751934;
                    break;
                case 1747776:
                    if (C0015.m553() < 0) {
                        iM657 = C0013.f2 + (C0014.f3 * 2254) <= 0 ? C0017.m657("ۣۣ۠") : C0015.f6 + C0014.f3 + 1751031;
                    } else if ((C0015.f6 | C0015.f6 | (-8460)) >= 0) {
                        C0015.f6 = 67;
                        str = "ۢۢۧ";
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = (C0016.f9 ^ C0017.f10) ^ 1752906;
                    }
                    break;
                case 1750819:
                    p_0023.O_0001.O_0007();
                    str = "ۤۡ۠";
                    iM657 = C0015.m552(str);
                    break;
                case 1751531:
                    if ((C0015.f6 | C0015.f6 | (-8460)) >= 0) {
                        C0015.f6 = 67;
                        str = "ۢۢۧ";
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = (C0016.f9 ^ C0017.f10) ^ 1752906;
                    }
                    break;
                case 1751555:
                    break;
                case 1752517:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        iM657 = C0014.m221("ۣۨۨ");
                    } else {
                        iM657 = C0013.f2 + C0017.f10 + 1747222;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x006e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۡۨ۟, reason: not valid java name and contains not printable characters */
    public static String m493() {
        String str;
        String str2;
        String str3;
        String str4;
        int iM152 = C0013.m152("ۣ۟ۦ");
        String str5 = null;
        String str6 = null;
        while (true) {
            switch (iM152) {
                case 56573:
                    str6 = str5;
                    iM152 = C0013.m152("ۣۧۨ");
                    break;
                case 1747686:
                    if (C0016.m649() < 0) {
                        str3 = "ۨۧۡ";
                        str4 = str5;
                        iM152 = C0015.m552(str3);
                        str5 = str4;
                    } else {
                        C0013.f2 = 55;
                        iM152 = C0013.m152("ۣۧۨ");
                    }
                    break;
                case 1747842:
                    if (C0015.m553() >= 0) {
                        str3 = "ۣۢ";
                        str4 = str5;
                        iM152 = C0015.m552(str3);
                        str5 = str4;
                    } else {
                        iM152 = C0013.f2 + C0015.f6 + 1751707;
                    }
                    break;
                case 1749573:
                    str4 = p_0023.O_0001.f1327O_0003;
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 58;
                        iM152 = C0014.m221("ۢ۟ۢ");
                        str5 = str4;
                    } else {
                        str3 = "ۨۥ";
                        iM152 = C0015.m552(str3);
                        str5 = str4;
                    }
                    break;
                case 1749858:
                case 1754531:
                    iM152 = (C0015.f6 / C0017.f10) ^ 1754508;
                    break;
                case 1750538:
                    if (C0013.m114() > 0) {
                        if (C0013.f2 % (C0013.f2 - 2496) >= 0) {
                            C0017.f10 = 78;
                            iM152 = C0013.m152("ۤۨۥ");
                        } else {
                            iM152 = (C0017.f10 / C0014.f3) ^ 1749572;
                        }
                    } else if (C0014.f3 + (C0014.f3 / 6368) <= 0) {
                        str = "ۢۧ۟";
                        str2 = str6;
                        iM152 = C0016.m643(str);
                        str6 = str2;
                    } else {
                        iM152 = (C0016.f9 ^ C0014.f3) + 1746781;
                    }
                    break;
                case 1751777:
                    if (C0014.f3 + (C0014.f3 / 6368) <= 0) {
                        str = "ۢۧ۟";
                        str2 = str6;
                        iM152 = C0016.m643(str);
                        str6 = str2;
                    } else {
                        iM152 = (C0016.f9 ^ C0014.f3) + 1746781;
                    }
                    break;
                case 1752670:
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 28;
                        iM152 = C0015.m552("۠ۥۧ");
                    } else {
                        iM152 = (C0016.f9 / C0017.f10) + 1754531;
                    }
                    break;
                case 1754508:
                    break;
                case 1755586:
                    if ((C0013.f2 | C0013.f2 | 2177) >= 0) {
                        iM152 = C0015.m552("۠۠ۦ");
                        str6 = null;
                    } else {
                        str = "ۥۦ۟";
                        str2 = null;
                        iM152 = C0016.m643(str);
                        str6 = str2;
                    }
                    break;
                default:
                    break;
            }
            return str6;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢۢ۟, reason: not valid java name and contains not printable characters */
    public static String m494() {
        String str;
        String str2;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int iM552 = C0015.m552("ۤۢۦ");
        while (true) {
            switch (iM552) {
                case 1746813:
                    str5 = str4;
                    iM552 = (C0013.f2 - C0017.f10) + 1749861;
                    break;
                case 1746815:
                    if (C0013.f2 + (C0014.f3 - 6361) >= 0) {
                        str2 = "۠ۤۥ";
                        iM552 = C0017.m657(str2);
                    } else {
                        iM552 = C0016.m643("ۤۢۦ");
                    }
                    break;
                case 1746906:
                    String str6 = p_0023.O_0001.f1332O_0010;
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 45;
                        iM552 = C0014.m221("ۦۤ۟");
                        str4 = str6;
                    } else {
                        iM552 = C0013.m152("ۣ۟ۡ");
                        str4 = str6;
                    }
                    break;
                case 1747649:
                case 1748767:
                    if (C0016.f9 * (C0016.f9 | (-2547)) >= 0) {
                        iM552 = C0016.m643("ۦۨۡ");
                    } else {
                        str2 = "ۡ۠ۥ";
                        iM552 = C0017.m657(str2);
                    }
                    break;
                case 1748646:
                    break;
                case 1748772:
                    str = null;
                    iM552 = C0013.m152("ۣۨۢ");
                    str3 = str;
                    break;
                case 1751592:
                    iM552 = C0014.m223() >= 0 ? (C0016.f9 | C0013.f2) + 1746908 : (C0013.f2 - C0014.f3) ^ (-1748121);
                    break;
                case 1752456:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۣ۟");
                    } else {
                        iM552 = C0016.m643("ۡۤۢ");
                    }
                    break;
                case 1753569:
                    break;
                case 1755463:
                    if (C0017.f10 - (C0015.f6 ^ 8346) <= 0) {
                        C0015.m553();
                        str = str3;
                        str5 = str3;
                        iM552 = C0013.m152("ۣۨۢ");
                        str3 = str;
                    } else {
                        str5 = str3;
                        iM552 = C0013.m152("ۥ۟ۢ");
                    }
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX INFO: renamed from: ۟ۢۧۥۨ, reason: not valid java name and contains not printable characters */
    public static O_0002 m495(Object obj) {
        String str;
        String str2;
        String str3;
        O_0002 o_0002 = null;
        O_0002 o_00022 = null;
        int iM152 = C0013.m152("ۦۧۡ");
        while (true) {
            switch (iM152) {
                case 56352:
                    return o_00022;
                case 1747680:
                    if (C0016.m649() >= 0) {
                        o_00022 = null;
                        iM152 = C0013.m152("ۢۤۡ");
                    } else {
                        o_00022 = null;
                        iM152 = (C0016.f9 | C0017.f10) + 1746975;
                        continue;
                    }
                    break;
                case 1747750:
                    if (C0013.f2 >= 0) {
                        C0013.f2 = 4;
                        str3 = "ۡۦۨ";
                    } else {
                        str3 = "ۦۧۡ";
                    }
                    iM152 = C0017.m657(str3);
                    continue;
                case 1747804:
                    break;
                case 1747934:
                    if (C0013.f2 >= 0) {
                        iM152 = C0017.m657("ۧۥۢ");
                    } else {
                        iM152 = (C0014.f3 % C0013.f2) + 1749558;
                        continue;
                    }
                    break;
                case 1749727:
                case 1753546:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 11;
                        iM152 = C0014.m221("ۣۣۧ");
                    } else {
                        iM152 = (C0013.f2 + C0017.f10) ^ 56715;
                        continue;
                    }
                    break;
                case 1751625:
                    if (C0014.f3 % (C0017.f10 | (-8917)) <= 0) {
                        C0016.m649();
                        iM152 = C0014.m221("ۦۣۧ");
                    } else {
                        iM152 = (C0013.f2 + C0014.f3) ^ 1747529;
                        continue;
                    }
                    break;
                case 1753664:
                    if (C0014.m223() > 0) {
                        if (C0016.f9 + (C0015.f6 - 4297) >= 0) {
                            C0015.f6 = 75;
                            str2 = "ۣۤۨ";
                        } else {
                            str2 = "ۧۥۢ";
                        }
                        iM152 = C0014.m221(str2);
                    }
                    break;
                case 1754564:
                    O_0002 O_00022 = O_0002.O_0002((Context) obj);
                    iM152 = 1754008 + (C0016.f9 ^ C0017.f10);
                    o_0002 = O_00022;
                    continue;
                case 1754663:
                    o_00022 = o_0002;
                    iM152 = (C0013.f2 | C0013.f2) + 56746;
                    continue;
                default:
                    continue;
            }
            if (C0016.f9 - (C0017.f10 | 5229) >= 0) {
                C0013.m114();
                str = "ۣۤ۟";
            } else {
                str = "ۣۤۨ";
            }
            iM152 = C0015.m552(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡ۟ۢ, reason: not valid java name and contains not printable characters */
    public static void m496(Object obj, boolean z, Object obj2) {
        String str;
        String str2;
        int iM552 = C0015.m552("ۦۤۥ");
        while (true) {
            switch (iM552) {
                case 56514:
                    if (C0016.f9 - (C0015.f6 * 9673) <= 0) {
                        C0013.f2 = 57;
                        iM552 = C0015.m552("ۦۨ");
                    } else {
                        iM552 = (C0017.f10 + C0013.f2) ^ 1751105;
                    }
                    break;
                case 1746905:
                    break;
                case 1747866:
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        str = "ۤ۠۠";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = C0017.m657("ۦۤۥ");
                    }
                    break;
                case 1749725:
                case 1751530:
                    iM552 = (C0017.f10 ^ C0017.f10) + 1746905;
                    break;
                case 1752703:
                    ((O_0001) obj).O_0012(z, (View) obj2);
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 45;
                        str2 = "۠ۦ۠";
                    } else {
                        str2 = "۟ۦ۠";
                    }
                    iM552 = C0013.m152(str2);
                    break;
                case 1753575:
                    if (C0015.m553() > 0) {
                        iM552 = C0014.m223() <= 0 ? C0014.m221("ۣۨ۟") : C0015.f6 + C0013.f2 + 57683;
                    } else {
                        str = "ۥۧۡ";
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1754562:
                    if (C0014.m223() <= 0) {
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x001d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۡۢ, reason: not valid java name and contains not printable characters */
    public static ReentrantLock m497(Object obj) {
        String str;
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        ReentrantLock reentrantLock3;
        String str2;
        String str3;
        ReentrantLock reentrantLock4 = null;
        ReentrantLock reentrantLock5 = null;
        int iM552 = C0015.m552("ۣۢۧ");
        while (true) {
            switch (iM552) {
                case 56506:
                case 1755528:
                    iM552 = (C0014.f3 ^ C0016.f9) ^ 1746999;
                    break;
                case 1746880:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 68;
                    }
                    reentrantLock5 = reentrantLock4;
                    iM552 = C0016.m643("۠ۧۥ");
                    break;
                case 1747902:
                    break;
                case 1749665:
                    if ((C0016.f9 ^ (C0015.f6 / 8965)) <= 0) {
                        C0014.m223();
                        str = "ۣۧۢ";
                    } else {
                        str = "ۣۢۧ";
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1749702:
                    if (C0013.m114() < 0) {
                        if (C0014.f3 <= 0) {
                            str = "ۣۧۤ";
                            iM552 = C0017.m657(str);
                        } else {
                            C0015.f6 = 37;
                            str3 = "ۦۢۡ";
                            iM552 = C0015.m552(str3);
                        }
                    } else if ((C0015.f6 ^ (C0017.f10 / 2482)) < 0) {
                        reentrantLock2 = reentrantLock5;
                        str2 = "ۨۧۡ";
                        reentrantLock3 = reentrantLock2;
                        int iM221 = C0014.m221(str2);
                        reentrantLock5 = reentrantLock3;
                        iM552 = iM221;
                    } else {
                        C0015.f6 = 85;
                        reentrantLock = reentrantLock4;
                        reentrantLock4 = reentrantLock;
                        iM552 = C0016.m643("۟ۥۦ");
                    }
                    break;
                case 1749732:
                    if (C0014.f3 <= 0) {
                        str = "ۣۧۤ";
                        iM552 = C0017.m657(str);
                    } else {
                        C0015.f6 = 37;
                        str3 = "ۦۢۡ";
                        iM552 = C0015.m552(str3);
                    }
                    break;
                case 1751778:
                    if (C0017.f10 - (C0015.f6 + 8587) >= 0) {
                        C0016.m649();
                        reentrantLock2 = null;
                        str2 = "ۨۧۡ";
                        reentrantLock3 = reentrantLock2;
                    } else {
                        str2 = "ۧۤۤ";
                        reentrantLock3 = null;
                    }
                    int iM222 = C0014.m221(str2);
                    reentrantLock5 = reentrantLock3;
                    iM552 = iM222;
                    break;
                case 1754504:
                    str3 = "ۤۨۦ";
                    iM552 = C0015.m552(str3);
                    break;
                case 1754535:
                    if (C0017.f10 * C0015.f6 * 3038 >= 0) {
                        C0016.f9 = 76;
                        iM552 = C0017.m657("ۤۨۦ");
                    } else {
                        iM552 = (C0016.f9 ^ C0014.f3) + 55601;
                    }
                    break;
                case 1755586:
                    reentrantLock = ((O_0008) obj).f1381O_0001;
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 41;
                        reentrantLock4 = reentrantLock;
                        iM552 = C0015.m552("ۧۤۤ");
                    } else {
                        reentrantLock4 = reentrantLock;
                        iM552 = C0016.m643("۟ۥۦ");
                    }
                    break;
                default:
                    break;
            }
            return reentrantLock5;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤۦۤ, reason: not valid java name and contains not printable characters */
    public static HashMap m498() {
        String str;
        int iM643 = C0016.m643("ۨۤ۟");
        HashMap map = null;
        HashMap map2 = null;
        while (true) {
            switch (iM643) {
                case 56505:
                case 1752741:
                    iM643 = C0013.f2 >= 0 ? C0015.m552("ۣۡۨ") : C0013.m152("۠۟ۧ");
                    break;
                case 56568:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 9;
                    }
                    iM643 = C0013.m152("ۤۨۧ");
                    break;
                case 1746720:
                    map = p_0023.O_0005.f1377O_0002;
                    iM643 = C0015.m552("ۧۧۧ");
                    break;
                case 1747656:
                    break;
                case 1747934:
                    iM643 = (C0016.f9 ^ C0014.f3) ^ 57201;
                    break;
                case 1748704:
                    if (C0016.f9 - (C0013.f2 * (-3066)) >= 0) {
                        C0017.f10 = 68;
                        iM643 = C0014.m221("ۧۡۤ");
                    } else {
                        iM643 = (C0016.f9 | C0015.f6) + 1756008;
                    }
                    break;
                case 1751501:
                    iM643 = C0013.m152("ۦ۟");
                    break;
                case 1751779:
                    iM643 = C0015.f6 + C0017.f10 + 1751455;
                    map2 = null;
                    break;
                case 1754631:
                    str = "۠۟ۧ";
                    map2 = map;
                    iM643 = C0015.m552(str);
                    break;
                case 1755491:
                    if (C0014.m223() <= 0) {
                        iM643 = (C0016.f9 ^ C0014.f3) ^ 57201;
                    } else if (C0016.f9 * (C0013.f2 - 5107) >= 0) {
                        C0017.f10 = 18;
                        str = "ۨ۠";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0017.f10 / C0016.f9) + 1746719;
                    }
                    break;
                default:
                    break;
            }
            return map2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۥۣ, reason: not valid java name and contains not printable characters */
    public static void m499(Object obj) {
        String str;
        int iM657 = C0017.m657("ۤۤۤ");
        while (true) {
            switch (iM657) {
                case 56412:
                    ((p_0051.O_0001) obj).O_0010();
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM657 = C0017.m657("ۤۤۤ");
                    } else {
                        iM657 = C0014.m221("ۣۧۧ");
                    }
                    break;
                case 1746849:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 35;
                        iM657 = C0015.m552("ۨۢۧ");
                    } else {
                        iM657 = C0013.f2 + C0017.f10 + 1746477;
                    }
                    break;
                case 1746904:
                case 1753667:
                    if (C0015.f6 - (C0013.f2 ^ PlaybackException.ERROR_CODE_IO_NO_PERMISSION) <= 0) {
                        str = "ۤ۟۟";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0016.f9 / C0013.f2) ^ (-1754508);
                    }
                    break;
                case 1751652:
                    if (C0014.m223() >= 0) {
                        if (C0013.m114() <= 0) {
                            C0013.f2 = 35;
                            iM657 = C0013.m152("ۦۧۤ");
                        } else {
                            iM657 = (C0014.f3 / C0016.f9) ^ 56413;
                        }
                    } else if (C0015.f6 >= 0) {
                        iM657 = C0017.m657("ۡۡۦ");
                    } else {
                        str = "۟ۤۦ";
                        iM657 = C0016.m643(str);
                    }
                    break;
                case 1754507:
                    break;
                case 1755437:
                    iM657 = C0014.m221((C0015.f6 ^ (C0017.f10 + (-7749))) <= 0 ? "ۥ۠۟" : "ۤۤۤ");
                    break;
                case 1755531:
                    if (C0015.f6 >= 0) {
                        iM657 = C0017.m657("ۡۡۦ");
                    } else {
                        str = "۟ۤۦ";
                        iM657 = C0016.m643(str);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦۧۦ, reason: not valid java name and contains not printable characters */
    public static Context m500(Object obj) {
        String str;
        Context context;
        String str2;
        int iM552 = C0015.m552("ۣۤۧ");
        Context context2 = null;
        Context context3 = null;
        while (true) {
            switch (iM552) {
                case 1746689:
                    if ((C0016.f9 ^ (C0017.f10 - 7272)) >= 0) {
                        C0015.m553();
                        iM552 = C0014.m221("ۣۤۦ");
                    } else {
                        str2 = "ۦۥۣ";
                        context = context2;
                        iM552 = C0017.m657(str2);
                        context2 = context;
                    }
                    break;
                case 1747772:
                    if (C0013.f2 + (C0017.f10 | 5355) <= 0) {
                        C0016.m649();
                    }
                    iM552 = C0014.m221("ۥۧ۟");
                    context3 = null;
                    break;
                case 1749761:
                case 1754531:
                    if (C0017.f10 - (C0016.f9 + 2186) >= 0) {
                        C0014.f3 = 23;
                        str = "۟ۢ۟";
                    } else {
                        str = "ۣۨۨ";
                    }
                    iM552 = C0013.m152(str);
                    break;
                case 1750688:
                    if (C0013.f2 >= 0) {
                        iM552 = C0017.m657("ۧۤ۠");
                        context3 = context2;
                    } else {
                        str2 = "ۣۨۨ";
                        context = context2;
                        context3 = context2;
                        iM552 = C0017.m657(str2);
                        context2 = context;
                    }
                    break;
                case 1750819:
                    break;
                case 1751624:
                    if (C0017.m696() >= 0) {
                        if ((C0015.f6 | (C0014.f3 / (-5413))) >= 0) {
                            C0014.m223();
                            iM552 = C0017.m657("ۣۤۡ");
                        } else {
                            iM552 = (C0015.f6 | C0015.f6) + 1753329;
                        }
                    } else if ((C0016.f9 ^ (C0017.f10 - 7272)) >= 0) {
                        C0015.m553();
                        iM552 = C0014.m221("ۣۤۦ");
                    } else {
                        str2 = "ۦۥۣ";
                        context = context2;
                        iM552 = C0017.m657(str2);
                        context2 = context;
                    }
                    break;
                case 1752554:
                    context = ((O_0022) obj).f2881O_0002;
                    str2 = "ۣۤۡ";
                    iM552 = C0017.m657(str2);
                    context2 = context;
                    break;
                case 1752701:
                    iM552 = C0014.f3 / (C0016.f9 ^ 1885) != 0 ? C0014.m221("ۣۨۨ") : (C0014.f3 ^ C0017.f10) + 1749499;
                    break;
                case 1753546:
                    if (C0014.f3 + (C0016.f9 % (-1163)) <= 0) {
                        str2 = "ۦۣۢ";
                        context = context2;
                        iM552 = C0017.m657(str2);
                        context2 = context;
                    } else {
                        iM552 = (C0017.f10 * C0017.f10) + 1077583;
                    }
                    break;
                case 1753604:
                    if ((C0017.f10 ^ (C0015.f6 % (-2782))) >= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۥۢۧ");
                    } else {
                        iM552 = (C0017.f10 | C0014.f3) ^ 1746955;
                    }
                    break;
                default:
                    break;
            }
            return context3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۦ, reason: not valid java name and contains not printable characters */
    public static short[] m501() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۤۤ۠");
        short[] sArr = null;
        short[] sArr2 = null;
        while (true) {
            switch (iM643) {
                case 56290:
                    if (C0017.f10 > 0) {
                        str3 = "ۨۡۡ";
                        iM643 = C0015.m552(str3);
                    } else {
                        str = "ۣۧۢ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 56358:
                    str = "ۡۡۡ";
                    sArr2 = sArr;
                    iM643 = C0015.m552(str);
                    break;
                case 1746971:
                case 1755399:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 66;
                        str3 = "ۦۨۢ";
                    } else {
                        str3 = "ۡۡۡ";
                    }
                    iM643 = C0015.m552(str3);
                    break;
                case 1748673:
                    break;
                case 1748766:
                    sArr = f5short;
                    iM643 = (C0015.f6 / C0014.f3) + 56359;
                    break;
                case 1749822:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 78;
                        str2 = "ۨۡ۠";
                    } else {
                        str2 = "۟ۨۤ";
                    }
                    iM643 = C0013.m152(str2);
                    break;
                case 1750624:
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 85;
                        iM643 = C0016.m643("ۣ۟ۨ");
                    } else {
                        iM643 = (C0016.f9 % C0017.f10) + 1751206;
                    }
                    break;
                case 1751648:
                    if (C0017.m696() > 0) {
                        if (C0016.f9 - (C0014.f3 * (-325)) <= 0) {
                            C0014.f3 = 81;
                            iM643 = C0015.m552("۟ۨۤ");
                        } else {
                            iM643 = (C0016.f9 - C0017.f10) + 1749145;
                        }
                    } else if (C0017.f10 > 0) {
                        str = "ۣۧۢ";
                        iM643 = C0015.m552(str);
                    } else {
                        str3 = "ۨۡۡ";
                        iM643 = C0015.m552(str3);
                    }
                    break;
                case 1754659:
                    if (C0014.m223() <= 0) {
                        iM643 = C0013.m152("ۣۢ۟");
                        sArr2 = null;
                    } else {
                        str = "ۣۢۧ";
                        sArr2 = null;
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1755400:
                    if ((C0017.f10 | (C0017.f10 + 8663)) <= 0) {
                        C0013.f2 = 68;
                        iM643 = C0014.m221("۟ۡ");
                    } else {
                        str3 = "ۧۨۤ";
                        iM643 = C0015.m552(str3);
                    }
                    break;
                default:
                    break;
            }
            return sArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۧۨۢ, reason: not valid java name and contains not printable characters */
    public static void m502(Object obj) {
        String str;
        String str2;
        int iM643 = C0016.m643("ۨۨۨ");
        while (true) {
            switch (iM643) {
                case 1746789:
                    if (C0016.f9 - (C0013.f2 | (-3021)) <= 0) {
                        C0013.m114();
                        str2 = "ۦۦۧ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0015.m552("۟ۨۤ");
                    }
                    break;
                case 1746971:
                case 1753639:
                    str = "ۣۤۡ";
                    iM643 = C0013.m152(str);
                    break;
                case 1750539:
                    ((com.github.tvbox.osc.ui.dialog.O_0003) obj).show();
                    if (C0013.f2 / (C0013.f2 % (-8964)) <= 0) {
                        C0015.f6 = 17;
                        iM643 = C0013.m152("۟ۢۨ");
                    } else {
                        str2 = "ۣۤۡ";
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1750688:
                    break;
                case 1750748:
                    iM643 = C0017.f10 / (C0014.f3 + 9032) != 0 ? C0016.m643("ۦۢ") : (C0013.f2 / C0013.f2) + 1746788;
                    break;
                case 1753509:
                    str = C0016.f9 <= 0 ? "ۤۨۦ" : "ۨۨۨ";
                    iM643 = C0013.m152(str);
                    break;
                case 1755624:
                    if (C0013.m114() >= 0) {
                        if (C0013.m114() <= 0) {
                            C0013.m114();
                            iM643 = C0013.m152("ۦۢۡ");
                        } else {
                            iM643 = (C0015.f6 * C0017.f10) ^ (-1246074);
                        }
                    } else if (C0017.f10 / (C0014.f3 + 9032) != 0) {
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۡۥۨ, reason: not valid java name and contains not printable characters */
    public static String m503() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۣ۠");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM643) {
                case 56413:
                    if (C0015.m553() < 0) {
                        if (C0014.f3 - (C0015.f6 * 4512) <= 0) {
                            C0016.f9 = 46;
                            iM643 = C0017.m657("ۨۥۡ");
                        } else {
                            str2 = "ۨ۠";
                            iM643 = C0014.m221(str2);
                        }
                    } else if (C0017.f10 * (C0013.f2 % (-8813)) >= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("ۢۡۥ");
                    } else {
                        iM643 = C0014.m221("ۥۣۦ");
                    }
                    break;
                case 56568:
                    str4 = p_0023.O_0001.f1326O_0002;
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 75;
                        str2 = "ۥۤۥ";
                    } else {
                        str2 = "ۡۢۧ";
                    }
                    iM643 = C0014.m221(str2);
                    break;
                case 1747656:
                    if (C0017.f10 * (C0013.f2 % (-8813)) >= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("ۢۡۥ");
                    } else {
                        iM643 = C0014.m221("ۥۣۦ");
                    }
                    break;
                case 1747711:
                case 1749632:
                    iM643 = C0013.f2 * (C0013.f2 ^ 7854) <= 0 ? C0015.m552("ۣۤۡ") : (C0014.f3 % C0016.f9) ^ 1753727;
                    break;
                case 1748710:
                    if (C0014.f3 <= 0) {
                        iM643 = C0015.m552("ۨ۠");
                        str5 = str4;
                    } else {
                        iM643 = (C0015.f6 / C0017.f10) ^ 1753606;
                        str5 = str4;
                    }
                    break;
                case 1751648:
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        str = "۠۟ۦ";
                    } else {
                        str = "ۣ۠";
                    }
                    iM643 = C0015.m552(str);
                    break;
                case 1752584:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 14;
                        iM643 = C0013.m152("ۥۣۦ");
                    } else {
                        iM643 = C0015.m552("ۥۤۥ");
                    }
                    break;
                case 1752614:
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        str3 = "ۡۢۧ";
                    } else {
                        str3 = "ۨۥۡ";
                    }
                    iM643 = C0014.m221(str3);
                    str5 = null;
                    break;
                case 1753606:
                    break;
                case 1755524:
                    iM643 = (C0015.f6 % C0016.f9) ^ (-1747892);
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣ۠ۥ, reason: not valid java name and contains not printable characters */
    public static void m504(Object obj, Object obj2) {
        String str;
        String str2;
        int iM221 = C0014.m221("ۣ۟");
        while (true) {
            switch (iM221) {
                case 56412:
                    if (C0014.m223() < 0) {
                        iM221 = C0017.m657("ۥۡۨ");
                    } else {
                        str2 = "ۡۥۦ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1746873:
                case 1755561:
                    iM221 = (C0014.f3 | (C0016.f9 + (-2825))) >= 0 ? C0017.m657("ۤ۠ۥ") : C0017.m657("ۨۤ۟");
                    break;
                case 1748802:
                    ((LoginActivity) obj).requestPermissions((String[]) obj2, 7);
                    str = "ۨۤ۟";
                    iM221 = C0016.m643(str);
                    break;
                case 1748834:
                    iM221 = C0017.m657("ۥۡۨ");
                    break;
                case 1751525:
                    str2 = C0015.f6 * (C0013.f2 * 163) <= 0 ? "ۡۢۢ" : "ۣ۟";
                    iM221 = C0014.m221(str2);
                    break;
                case 1752524:
                    if ((C0017.f10 ^ (C0013.f2 ^ (-511))) <= 0) {
                        str = "ۤ۠ۡ";
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = (C0014.f3 / C0013.f2) + 1746874;
                    }
                    break;
                case 1755491:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۤ۠ۧ, reason: not valid java name and contains not printable characters */
    public static JsonObject m505() {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۢۧۡ");
        JsonObject jsonObject = null;
        JsonObject jsonObject2 = null;
        while (true) {
            switch (iM552) {
                case 56480:
                    str3 = "ۨۥ";
                    jsonObject2 = jsonObject;
                    iM552 = C0015.m552(str3);
                    break;
                case 56573:
                    break;
                case 1746757:
                    if (C0017.f10 - (C0015.f6 % (-3804)) <= 0) {
                        str = "ۦ۠ۤ";
                    } else {
                        str = "ۡۧۨ";
                    }
                    iM552 = C0015.m552(str);
                    break;
                case 1747683:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM552 = C0014.m221("ۥۥ");
                        jsonObject2 = null;
                    } else {
                        iM552 = (C0017.f10 - C0015.f6) + 1747299;
                        jsonObject2 = null;
                    }
                    break;
                case 1748866:
                    iM552 = C0017.m657("ۣ۠۠");
                    break;
                case 1748895:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 63;
                        iM552 = C0016.m643("ۢ۠ۨ");
                    } else {
                        str = "ۧۨ۟";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1749610:
                    if ((C0015.f6 ^ (C0015.f6 + 4499)) >= 0) {
                        C0014.f3 = 32;
                        str2 = "ۣۣۧ";
                    } else {
                        str2 = "ۢۧۡ";
                    }
                    iM552 = C0013.m152(str2);
                    break;
                case 1749820:
                    if (C0015.m553() > 0) {
                        if (C0017.f10 - (C0015.f6 % (-3804)) <= 0) {
                            str = "ۦ۠ۤ";
                        } else {
                            str = "ۡۧۨ";
                        }
                        iM552 = C0015.m552(str);
                    } else {
                        if ((C0014.f3 ^ (C0015.f6 - 970)) >= 0) {
                            C0013.f2 = 11;
                            str3 = "ۡۧۨ";
                        } else {
                            str3 = "ۦۢ۠";
                        }
                        iM552 = C0015.m552(str3);
                    }
                    break;
                case 1751711:
                case 1754654:
                    iM552 = (C0014.f3 % C0015.f6) + 56010;
                    break;
                case 1753508:
                    jsonObject = p_0023.O_0005.f1376O_0001;
                    if ((C0014.f3 | (C0017.f10 + 833)) <= 0) {
                        C0017.f10 = 74;
                        iM552 = C0016.m643("ۦۢ۠");
                    } else {
                        iM552 = (C0017.f10 | C0017.f10) ^ 57237;
                    }
                    break;
                default:
                    break;
            }
            return jsonObject2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۤۢۦ, reason: not valid java name and contains not printable characters */
    public static LruCache m506(Object obj) {
        String str;
        String str2;
        LruCache lruCache = null;
        LruCache lruCache2 = null;
        int iM643 = C0016.m643("ۢ۟ۨ");
        while (true) {
            switch (iM643) {
                case 56417:
                    lruCache2 = null;
                    iM643 = (C0017.f10 | C0016.f9) + 1747840;
                    break;
                case 1747902:
                    if (C0016.f9 % (C0014.f3 - 311) <= 0) {
                        C0015.f6 = 61;
                        str = "۟ۢۥ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0014.f3 ^ C0015.f6) + 1749889;
                    }
                    break;
                case 1747904:
                case 1754476:
                    str = "ۣۡۡ";
                    iM643 = C0014.m221(str);
                    break;
                case 1748799:
                    if (C0014.f3 % (C0017.f10 * 1525) <= 0) {
                        C0017.f10 = 89;
                        iM643 = C0014.m221("ۥۦۢ");
                    } else {
                        str2 = "۠ۧۧ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1749579:
                    if (C0014.m223() < 0) {
                        str = "ۤۢۥ";
                        iM643 = C0014.m221(str);
                    } else if (C0014.f3 - (C0015.f6 | (-2594)) <= 0) {
                        C0016.m649();
                        str2 = "ۣۤ";
                        iM643 = C0015.m552(str2);
                    } else {
                        iM643 = (C0015.f6 % C0015.f6) + 1750534;
                    }
                    break;
                case 1750534:
                    LruCache lruCache3 = ((O_0008) obj).f1382O_0002;
                    if ((C0013.f2 ^ (C0017.f10 % 248)) >= 0) {
                        C0017.m696();
                        iM643 = C0017.m657("ۣ۟ۢ");
                        lruCache = lruCache3;
                    } else {
                        iM643 = C0016.m643("ۣۨ۟");
                        lruCache = lruCache3;
                    }
                    break;
                case 1750595:
                    break;
                case 1750810:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 27;
                        lruCache2 = lruCache;
                        iM643 = C0017.m657("ۧۢۧ");
                    } else {
                        lruCache2 = lruCache;
                        iM643 = C0013.f2 + C0014.f3 + 1750426;
                    }
                    break;
                case 1751591:
                    if (C0017.f10 <= 0) {
                        iM643 = C0014.m221("ۤۢۥ");
                    } else {
                        str2 = "ۣۤ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1752673:
                    str = "ۤۢۥ";
                    iM643 = C0014.m221(str);
                    break;
                default:
                    break;
            }
            return lruCache2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۦ۟ۡ, reason: not valid java name and contains not printable characters */
    public static int m507() {
        String str;
        int iM552 = C0015.m552("ۣۤۡ");
        int i = 0;
        int i2 = 0;
        while (true) {
            switch (iM552) {
                case 56352:
                    iM552 = (C0013.f2 ^ C0017.f10) ^ (-1755029);
                    i2 = i;
                    break;
                case 1747680:
                    if (C0016.m649() >= 0) {
                        iM552 = C0015.m552("۠ۤۡ");
                        i2 = 0;
                    } else {
                        iM552 = (C0016.f9 / C0017.f10) + 1751594;
                        i2 = 0;
                    }
                    break;
                case 1747805:
                    if (C0013.f2 - (C0014.f3 % (-3521)) >= 0) {
                        C0016.f9 = 69;
                        iM552 = C0015.m552("ۥۡۥ");
                    } else {
                        iM552 = (C0013.f2 - C0015.f6) + 1751365;
                    }
                    break;
                case 1748703:
                    i = p_0023.O_0022.f1439O_0009;
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        str = "۠۠۠";
                    } else {
                        str = "ۡۡ";
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1749668:
                case 1751588:
                    iM552 = (C0013.f2 * C0015.f6) + 1449058;
                    break;
                case 1751557:
                    iM552 = C0016.f9 + C0015.f6 + 1751891;
                    break;
                case 1751558:
                    if (C0014.m223() > 0) {
                        iM552 = (C0014.f3 % C0015.f6) ^ 1748204;
                    } else if (C0013.f2 - (C0014.f3 % (-3521)) >= 0) {
                        C0016.f9 = 69;
                        iM552 = C0015.m552("ۥۡۥ");
                    } else {
                        iM552 = (C0013.f2 - C0015.f6) + 1751365;
                    }
                    break;
                case 1751594:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 60;
                        iM552 = C0016.m643("ۡۡ");
                    } else {
                        iM552 = (C0016.f9 + C0016.f9) ^ 1749456;
                    }
                    break;
                case 1751746:
                    if ((C0016.f9 ^ (C0016.f9 % 8103)) != 0) {
                        C0015.m553();
                        iM552 = C0014.m221("ۤۢۢ");
                    } else {
                        str = "۠۠۠";
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1754408:
                    break;
                default:
                    break;
            }
            return i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x005d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦ۟ۤۦ, reason: not valid java name and contains not printable characters */
    public static O_0017 m508() {
        O_0017 o_0017 = null;
        O_0017 o_00172 = null;
        int iM657 = C0017.m657("ۣۣ");
        while (true) {
            switch (iM657) {
                case 56416:
                    if (C0014.m223() >= 0) {
                        if (C0013.f2 + (C0013.f2 - 2362) >= 0) {
                            C0014.m223();
                            iM657 = C0016.m643("ۥۤ");
                        } else {
                            iM657 = (C0014.f3 % C0015.f6) + 1746218;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0013.f2 = 18;
                        iM657 = C0013.m152("ۢۥۢ");
                    } else {
                        iM657 = C0015.f6 + C0013.f2 + 1755766;
                    }
                    break;
                case 56479:
                    if (C0013.f2 * C0014.f3 * 811 >= 0) {
                        C0017.m696();
                        o_00172 = null;
                        iM657 = C0015.m552("ۣۣ");
                    } else {
                        o_00172 = null;
                        iM657 = (C0015.f6 * C0014.f3) + 2185032;
                    }
                    break;
                case 1746781:
                    O_0017 o_00173 = O_0017.f295O_0002;
                    if ((C0015.f6 | (C0016.f9 / (-3431))) >= 0) {
                    }
                    iM657 = C0015.m552("ۣ۟۟");
                    o_0017 = o_00173;
                    break;
                case 1747719:
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 18;
                        iM657 = C0013.m152("ۢۥۢ");
                    } else {
                        iM657 = C0015.f6 + C0013.f2 + 1755766;
                    }
                    break;
                case 1748707:
                    iM657 = (C0015.f6 - C0016.f9) + 1750855;
                    break;
                case 1749638:
                case 1755525:
                    iM657 = C0017.f10 - (C0016.f9 / (-7345)) <= 0 ? C0013.m152("ۥۣ۟") : C0016.f9 + C0015.f6 + 1751982;
                    break;
                case 1750531:
                    if (C0013.f2 % (C0016.f9 | (-426)) != 0) {
                        C0017.m696();
                        o_00172 = o_0017;
                        iM657 = C0014.m221("ۨۥۢ");
                    } else {
                        o_00172 = o_0017;
                        iM657 = (C0017.f10 / C0015.f6) + 1751650;
                    }
                    break;
                case 1750563:
                    iM657 = C0013.m152(C0013.f2 / (C0013.f2 + (-5253)) != 0 ? "۟ۢۢ" : "ۣۣ");
                    break;
                case 1751649:
                    break;
                case 1754597:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 92;
                        iM657 = C0017.m657("۟ۢ۠");
                    } else {
                        iM657 = C0016.m643("ۥۤ");
                    }
                    break;
                default:
                    break;
            }
            return o_00172;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧ۠ۥ۟, reason: not valid java name and contains not printable characters */
    public static void m509() {
        String str;
        int iM552 = C0015.m552("ۣۡۢ");
        while (true) {
            switch (iM552) {
                case 56327:
                case 1753542:
                    iM552 = C0015.f6 + C0016.f9 + 56903;
                    break;
                case 56570:
                    break;
                case 1748709:
                    p_0023.O_0001.O_0014();
                    str = "ۨۢ";
                    iM552 = C0016.m643(str);
                    break;
                case 1748736:
                    if (C0014.m223() < 0) {
                        iM552 = (C0014.f3 * C0017.f10) + 1292434;
                    } else if (C0016.m649() >= 0) {
                        C0015.f6 = 74;
                        str = "ۣۣۧ";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = (C0013.f2 % C0015.f6) ^ (-1748845);
                    }
                    break;
                case 1750663:
                    iM552 = (C0014.f3 * C0014.f3) + 1431767;
                    break;
                case 1752551:
                    iM552 = (C0014.f3 * C0017.f10) + 1292434;
                    break;
                case 1754657:
                    iM552 = C0013.f2 >= 0 ? C0015.m552("ۧۨۢ") : C0015.f6 + C0017.f10 + 56281;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۤ۟۠, reason: not valid java name and contains not printable characters */
    public static Point m510() {
        String str;
        String str2;
        String str3;
        String str4;
        Point point = null;
        Point point2 = null;
        int iM643 = C0016.m643("۟ۡۧ");
        while (true) {
            switch (iM643) {
                case 1746724:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        point2 = null;
                        iM643 = C0013.m152("ۧ۟۟");
                    } else {
                        str2 = "ۥۢۢ";
                        point2 = null;
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1746757:
                    if (C0013.m114() >= 0) {
                        if (C0017.f10 / (C0017.f10 * 2658) != 0) {
                            C0013.f2 = 63;
                            str = "ۦ۠ۧ";
                        } else {
                            str = "ۥۢ۟";
                        }
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0014.f3 / C0016.f9) ^ 1754374;
                    }
                    break;
                case 1747776:
                    if (C0015.f6 + (C0017.f10 * (-6148)) >= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۡۡۡ");
                    } else {
                        iM643 = C0017.m657("۟ۡۧ");
                    }
                    break;
                case 1752454:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str4 = "۟۠ۥ";
                    } else {
                        str4 = "ۦ۠ۧ";
                    }
                    point2 = point;
                    iM643 = C0017.m657(str4);
                    break;
                case 1752546:
                    Point point3 = p_0023.O_0022.f1434O_0001;
                    if (C0014.f3 * (C0013.f2 ^ (-5187)) <= 0) {
                        iM643 = C0017.m657("ۨ۠ۦ");
                        point = point3;
                    } else {
                        iM643 = 1752848 + (C0013.f2 % C0015.f6);
                        point = point3;
                    }
                    break;
                case 1752549:
                    iM643 = C0017.f10 % (C0013.f2 + 381) <= 0 ? C0016.m643("ۣۣ۠") : (C0013.f2 % C0017.f10) + 1754060;
                    break;
                case 1753453:
                    break;
                case 1753666:
                case 1755374:
                    str2 = C0013.f2 / (C0014.f3 % (-1463)) != 0 ? "ۣۢۨ" : "ۦ۠ۧ";
                    iM643 = C0015.m552(str2);
                    break;
                case 1754375:
                    if ((C0014.f3 ^ (C0016.f9 % (-8564))) <= 0) {
                        C0013.m114();
                        str3 = "ۧ۟ۤ";
                    } else {
                        str3 = "۟۠ۥ";
                    }
                    iM643 = C0013.m152(str3);
                    break;
                case 1754380:
                    iM643 = (C0014.f3 / C0016.f9) ^ 1754374;
                    break;
                default:
                    break;
            }
            return point2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۤۢ۠, reason: not valid java name and contains not printable characters */
    public static String m511() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۣۧ۟");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM643) {
                case 1746751:
                    str4 = p_0023.O_0001.f1329O_0005;
                    if ((C0013.f2 | (C0016.f9 % (-8152))) >= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۣۨ۠");
                    } else {
                        iM643 = (C0013.f2 * C0014.f3) + 1975330;
                    }
                    break;
                case 1746758:
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM643 = C0015.m552("ۣ۟ۤ");
                    } else {
                        iM643 = (C0015.f6 * C0014.f3) + 2190704;
                    }
                    break;
                case 1747904:
                    if (C0016.m649() >= 0) {
                        iM643 = C0014.m221("۠ۡۡ");
                    } else {
                        str3 = "ۤۦۢ";
                        iM643 = C0015.m552(str3);
                    }
                    break;
                case 1749725:
                    break;
                case 1749793:
                case 1750598:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str3 = "۠۟ۤ";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) + 1287502;
                    }
                    break;
                case 1751712:
                    if (C0013.f2 >= 0) {
                        str2 = "ۣۡۤ";
                        iM643 = C0016.m643(str2);
                    } else {
                        iM643 = C0017.f10 + C0017.f10 + 1753729;
                    }
                    break;
                case 1753508:
                    str2 = "ۢۤ۟";
                    str5 = str4;
                    iM643 = C0016.m643(str2);
                    break;
                case 1754379:
                    if (C0014.m223() > 0) {
                        str2 = "۟ۡۡ";
                        iM643 = C0016.m643(str2);
                    } else if (C0016.m649() >= 0) {
                        iM643 = C0014.m221("۠ۡۡ");
                    } else {
                        str3 = "ۤۦۢ";
                        iM643 = C0015.m552(str3);
                    }
                    break;
                case 1755371:
                    if (C0017.f10 / (C0013.f2 % (-1962)) >= 0) {
                        C0017.f10 = 9;
                        str = "۠ۧۧ";
                        str5 = null;
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = C0015.m552("ۨۢۤ");
                        str5 = null;
                    }
                    break;
                case 1755434:
                    if (C0017.f10 * (C0014.f3 | 4769) <= 0) {
                        C0017.f10 = 86;
                        iM643 = C0014.m221("ۢۤ۟");
                    } else {
                        str = "ۢۦۥ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۦۥۨ, reason: not valid java name and contains not printable characters */
    public static O_0015 m512(Object obj, Object obj2) {
        String str;
        O_0015 o_0015 = null;
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = null;
        int iM221 = C0014.m221("۠ۦۨ");
        while (true) {
            switch (iM221) {
                case 1746724:
                    iM221 = C0013.f2 >= 0 ? C0015.m552("ۨ۠ۦ") : (C0016.f9 * C0013.f2) ^ (-1577359);
                    break;
                case 1747715:
                    if (C0015.f6 + (C0013.f2 - 9297) >= 0) {
                        C0015.m553();
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = null;
                        iM221 = C0013.m152("ۤ۟ۨ");
                    } else {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = null;
                        iM221 = (C0013.f2 / C0016.f9) + 1746724;
                    }
                    break;
                case 1747806:
                    O_0015 o_0015O_0017 = ((O_0015) obj).O_0017((p_0038.O_0001) obj2);
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("ۥۥۣ");
                        o_0015 = o_0015O_0017;
                    } else {
                        iM221 = 1751020 + (C0017.f10 - C0015.f6);
                        o_0015 = o_0015O_0017;
                    }
                    break;
                case 1747841:
                    str = "ۤ۠ۨ";
                    iM221 = C0015.m552(str);
                    break;
                case 1747874:
                    if (C0013.m114() <= 0) {
                        str = "ۤ۠ۨ";
                        iM221 = C0015.m552(str);
                    } else if (C0014.m223() <= 0) {
                        C0014.f3 = 90;
                        iM221 = C0016.m643("۠ۡۤ");
                    } else {
                        iM221 = (C0013.f2 / C0017.f10) + 1747806;
                    }
                    break;
                case 1751501:
                case 1755374:
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 8;
                        iM221 = C0016.m643("ۢۧۡ");
                    } else {
                        iM221 = (C0014.f3 * C0016.f9) + 1505532;
                    }
                    break;
                case 1751532:
                    iM221 = C0016.m643("۠ۡۤ");
                    break;
                case 1752616:
                    if (C0014.f3 - (C0014.f3 * 1430) >= 0) {
                        C0017.m696();
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015;
                        iM221 = C0017.m657("۠ۥۦ");
                    } else {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015;
                        iM221 = (C0015.f6 * C0013.f2) + 1449028;
                    }
                    break;
                case 1752643:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        str = "ۣ۟۟";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = C0015.m552("۠ۦۨ");
                    }
                    break;
                case 1754378:
                    break;
                default:
                    break;
            }
            return o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۦۦۣ, reason: not valid java name and contains not printable characters */
    public static Iterator m513(Object obj) {
        String str;
        Iterator<JsonElement> it;
        Iterator<JsonElement> it2;
        String str2;
        int iM152 = C0013.m152("ۤۥ");
        Iterator<JsonElement> it3 = null;
        Iterator<JsonElement> it4 = null;
        while (true) {
            switch (iM152) {
                case 56449:
                    if (C0013.m114() > 0) {
                        if (C0017.f10 <= 0) {
                            it2 = it4;
                            str = "ۡۦۣ";
                            it = it2;
                            iM152 = C0017.m657(str);
                            it4 = it;
                        } else {
                            iM152 = (C0015.f6 - C0015.f6) + 56542;
                        }
                    } else if (C0015.f6 + (C0013.f2 * 2402) >= 0) {
                        C0013.f2 = 41;
                        str2 = "ۦۡۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) + 1755460;
                    }
                    break;
                case 56542:
                    it3 = ((JsonArray) obj).iterator();
                    iM152 = C0017.m696() <= 0 ? C0016.m643("ۣۨ۟") : C0017.m657("ۣۢۨ");
                    break;
                case 1747870:
                    str = "ۣۣۤ";
                    it = null;
                    iM152 = C0017.m657(str);
                    it4 = it;
                    break;
                case 1748830:
                    break;
                case 1748832:
                    iM152 = C0015.f6 + C0016.f9 + 56782;
                    break;
                case 1750570:
                case 1750688:
                    iM152 = C0015.f6 % (C0014.f3 + 9037) >= 0 ? C0013.m152("۠ۥۡ") : (C0016.f9 + C0014.f3) ^ 1748147;
                    break;
                case 1750633:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 61;
                        iM152 = C0017.m657("ۣ۠ۧ");
                        it4 = it3;
                    } else {
                        it2 = it3;
                        str = "ۡۦۣ";
                        it = it2;
                        iM152 = C0017.m657(str);
                        it4 = it;
                    }
                    break;
                case 1750660:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 40;
                        iM152 = C0013.m152("ۤۥ");
                    } else {
                        str2 = "ۣۤۡ";
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1754623:
                    if (C0015.f6 + (C0013.f2 * 2402) >= 0) {
                        C0013.f2 = 41;
                        str2 = "ۦۡۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) + 1755460;
                    }
                    break;
                case 1755460:
                    iM152 = (C0017.f10 ^ C0017.f10) + 1747870;
                    break;
                default:
                    break;
            }
            return it4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۡۡۢ, reason: not valid java name and contains not printable characters */
    public static String m514() {
        String str;
        String str2 = null;
        String str3 = null;
        int iM552 = C0015.m552("ۡۧۡ");
        while (true) {
            switch (iM552) {
                case 1746881:
                    String str4 = p_0023.O_0001.f1333O_0007;
                    if (C0016.f9 + C0014.f3 + 5395 <= 0) {
                        C0016.f9 = 89;
                        iM552 = C0014.m221("ۡۧۡ");
                        str2 = str4;
                    } else {
                        iM552 = 1754601 + (C0016.f9 / C0015.f6);
                        str2 = str4;
                    }
                    break;
                case 1748859:
                    if (C0014.m223() >= 0) {
                        iM552 = C0016.m643("۟ۥۧ");
                    } else {
                        iM552 = (C0014.f3 | (C0015.f6 / 5323)) <= 0 ? C0015.m552("ۦۧ۟") : (C0014.f3 * C0015.f6) + 2188038;
                    }
                    break;
                case 1749570:
                    if ((C0014.f3 | (C0015.f6 / 5323)) <= 0) {
                    }
                    break;
                case 1749730:
                    iM552 = C0016.m643((C0016.f9 | (C0017.f10 * 3176)) <= 0 ? "ۣۧۢ" : "ۡۧۡ");
                    break;
                case 1751713:
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 42;
                        str = "ۨۧۥ";
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = (C0015.f6 ^ C0014.f3) + 1752922;
                    }
                    break;
                case 1752612:
                    if ((C0017.f10 | (C0016.f9 / (-2675))) <= 0) {
                        C0013.f2 = 58;
                        str3 = null;
                        iM552 = C0015.m552("ۥۣۤ");
                    } else {
                        str = "ۧۦۧ";
                        str3 = null;
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1753421:
                    break;
                case 1754499:
                case 1755590:
                    iM552 = C0017.m657("ۦ۟ۦ");
                    break;
                case 1754600:
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        iM552 = C0016.m643("ۦ۟ۦ");
                    } else {
                        iM552 = C0014.m221("ۣۧ۟");
                    }
                    break;
                case 1754601:
                    if (C0016.f9 <= 0) {
                        str3 = str2;
                        iM552 = C0013.m152("ۤۦۣ");
                    } else {
                        str3 = str2;
                        iM552 = C0013.f2 + C0014.f3 + 1753252;
                    }
                    break;
                default:
                    break;
            }
            return str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۡۡ, reason: not valid java name and contains not printable characters */
    public static String m515() {
        int iM552 = C0015.m552("ۡۥۧ");
        String str = null;
        String str2 = null;
        while (true) {
            switch (iM552) {
                case 1746847:
                    if ((C0013.f2 ^ (C0015.f6 % 3082)) <= 0) {
                        C0013.f2 = 50;
                        str2 = null;
                        iM552 = C0013.m152("ۡ۟ۧ");
                    } else {
                        iM552 = 1749918 ^ (C0014.f3 - C0015.f6);
                        str2 = null;
                    }
                    break;
                case 1746907:
                    iM552 = C0015.m552("ۡۥۧ");
                    break;
                case 1746944:
                    iM552 = C0014.f3 <= 0 ? C0014.m221("ۣۣۤ") : (C0013.f2 | C0016.f9) + 1748798;
                    break;
                case 1747649:
                    str = p_0023.O_0001.f1334O_0012;
                    iM552 = C0017.f10 <= 0 ? C0014.m221("۠۟۠") : (C0017.f10 * C0017.f10) + 1080490;
                    break;
                case 1747686:
                case 1753569:
                    if (C0014.f3 - (C0013.f2 * 1862) <= 0) {
                        C0014.m223();
                        iM552 = C0015.m552("ۧۦۡ");
                    } else {
                        iM552 = (C0015.f6 ^ C0017.f10) ^ (-1748667);
                    }
                    break;
                case 1748617:
                    break;
                case 1748796:
                    if (C0017.f10 + (C0017.f10 * 8247) <= 0) {
                        C0016.f9 = 69;
                        iM552 = C0014.m221("۟ۦۢ");
                    } else {
                        iM552 = C0013.m152("۟ۤۤ");
                    }
                    break;
                case 1748803:
                    if (C0014.m223() >= 0) {
                        if (C0016.f9 <= 0) {
                            iM552 = C0017.m657("ۡۥ۠");
                        }
                    } else if (C0014.f3 <= 0) {
                    }
                    break;
                case 1750692:
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        iM552 = C0016.m643("ۡۥۧ");
                    } else {
                        iM552 = (C0016.f9 | C0017.f10) + 1746727;
                    }
                    break;
                case 1754531:
                    str2 = str;
                    iM552 = C0013.m152("ۡ۟ۧ");
                    break;
                default:
                    break;
            }
            return str2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۤ۟, reason: not valid java name and contains not printable characters */
    public static void m516(Object obj) {
        int iM657 = C0017.m657("ۦۨ");
        while (true) {
            switch (iM657) {
                case 56505:
                    p_0047.O_0001.O_0014((Runnable) obj);
                    if (C0017.f10 + (C0016.f9 / 7410) <= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۢۢۥ");
                    }
                    break;
                case 56514:
                    if (C0015.m553() <= 0) {
                        iM657 = (C0016.f9 | (C0014.f3 | (-9944))) >= 0 ? C0017.m657("ۡۢۡ") : (C0015.f6 ^ C0015.f6) + 56505;
                    } else {
                        iM657 = (C0013.f2 * C0017.f10) + 2077886;
                    }
                    break;
                case 1747837:
                case 1751530:
                    iM657 = C0014.f3 + C0017.f10 + 1747320;
                    break;
                case 1748704:
                    break;
                case 1748707:
                    iM657 = (C0013.f2 * C0017.f10) + 2077886;
                    break;
                case 1749669:
                    iM657 = (C0014.f3 / C0014.f3) + 56513;
                    break;
                case 1754412:
                    iM657 = (C0015.f6 - C0016.f9) + 1749054;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x004f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۤۥۤ, reason: not valid java name and contains not printable characters */
    public static String m517(Object obj) {
        String str;
        String str2;
        String str3;
        String strO_0025 = null;
        String str4 = null;
        int iM221 = C0014.m221("ۢۤ۟");
        while (true) {
            switch (iM221) {
                case 1746842:
                    iM221 = (C0016.f9 * C0014.f3) + 1500879;
                    break;
                case 1748799:
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 15;
                        str = strO_0025;
                        iM221 = C0015.m552("ۦۣۤ");
                        str4 = str;
                    } else {
                        str4 = strO_0025;
                        iM221 = (C0015.f6 / C0017.f10) + 1754592;
                    }
                    break;
                case 1749725:
                    if (C0013.m114() >= 0) {
                        iM221 = C0013.f2 >= 0 ? C0016.m643("ۧۨۡ") : (C0013.f2 * C0016.f9) + 1924776;
                    } else {
                        iM221 = C0015.f6 - (C0013.f2 | 3900) >= 0 ? C0016.m643("ۧۥۦ") : C0013.f2 + C0014.f3 + 1754398;
                    }
                    break;
                case 1750602:
                case 1752460:
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        str2 = "۟ۡۡ";
                    } else {
                        str2 = "ۧۦ۟";
                    }
                    iM221 = C0016.m643(str2);
                    break;
                case 1750628:
                    strO_0025 = p_0047.O_0001.O_0025((String) obj);
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        str3 = "۟ۤ۟";
                    } else {
                        str3 = "ۡۥۣ";
                    }
                    iM221 = C0014.m221(str3);
                    break;
                case 1750726:
                    iM221 = C0016.m643("ۥ۟ۦ");
                    break;
                case 1753543:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        str4 = null;
                        iM221 = C0014.m221("ۣۡۨ");
                    } else {
                        str4 = null;
                        iM221 = (C0013.f2 | C0015.f6) + 1750983;
                    }
                    break;
                case 1754567:
                    str = str4;
                    iM221 = C0015.m552("ۦۣۤ");
                    str4 = str;
                    break;
                case 1754592:
                    break;
                case 1754656:
                    if (C0015.f6 - (C0013.f2 | 3900) >= 0) {
                    }
                    break;
                default:
                    break;
            }
            return str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x005f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۦ۟ۦ, reason: not valid java name and contains not printable characters */
    public static String m518() {
        String str;
        String str2;
        String str3 = null;
        String str4 = null;
        int iM643 = C0016.m643("ۥ۟ۥ");
        while (true) {
            switch (iM643) {
                case 1746784:
                    str4 = str3;
                    iM643 = (C0013.f2 / C0014.f3) ^ 1749571;
                    break;
                case 1748676:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 9;
                        str = "ۤۦۤ";
                    } else {
                        str = "ۥ۟ۥ";
                    }
                    iM643 = C0016.m643(str);
                    break;
                case 1748895:
                    iM643 = C0017.f10 - (C0016.f9 % 6218) <= 0 ? C0015.m552("ۦۥۦ") : C0014.m221("ۣ۟ۤ");
                    break;
                case 1749571:
                    break;
                case 1750536:
                    iM643 = (C0017.f10 - C0017.f10) ^ 1754569;
                    break;
                case 1750664:
                    if (C0017.f10 + (C0017.f10 | (-2751)) >= 0) {
                        C0017.f10 = 70;
                        iM643 = C0013.m152("ۣ۟ۤ");
                    } else {
                        str = "ۧۡۤ";
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1750693:
                case 1754442:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        str2 = "ۥۧۧ";
                        iM643 = C0014.m221(str2);
                    } else {
                        iM643 = (C0013.f2 % C0016.f9) ^ (-1749963);
                    }
                    break;
                case 1752459:
                    if (C0014.m223() >= 0) {
                        iM643 = (C0017.f10 ^ C0015.f6) + 1755423;
                    } else if (C0017.f10 - (C0016.f9 % 6218) <= 0) {
                    }
                    break;
                case 1754569:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 1;
                        str4 = null;
                        iM643 = C0013.m152("ۣۨ۠");
                    } else {
                        str2 = "ۣۣۨ";
                        str4 = null;
                        iM643 = C0014.m221(str2);
                    }
                    break;
                case 1755371:
                    String str5 = p_0023.O_0001.f1335O_0014;
                    if (C0014.f3 * (C0015.f6 / 6166) != 0) {
                        iM643 = C0014.m221("ۣۤۦ");
                        str3 = str5;
                    } else {
                        iM643 = C0013.m152("ۣ۟ۢ");
                        str3 = str5;
                    }
                    break;
                default:
                    break;
            }
            return str4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۨۨ, reason: not valid java name and contains not printable characters */
    public static String m519() {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM152 = C0013.m152("۠۟ۨ");
        while (true) {
            switch (iM152) {
                case 56387:
                    iM152 = (C0013.f2 % C0017.f10) ^ (-1747538);
                    break;
                case 1746788:
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        str5 = str4;
                        iM152 = C0016.m643("۟ۢۧ");
                    } else {
                        str2 = str4;
                        iM152 = C0013.m152("ۣۨۢ");
                        str5 = str2;
                    }
                    break;
                case 1746972:
                case 1748707:
                    if ((C0017.f10 ^ (C0015.f6 - 9389)) >= 0) {
                        C0015.m553();
                        iM152 = C0016.m643("۟ۢۤ");
                    } else {
                        iM152 = (C0017.f10 / C0017.f10) ^ 1755432;
                    }
                    break;
                case 1747657:
                    if (C0015.m553() < 0) {
                        iM152 = C0016.f9 * (C0016.f9 ^ 4254) <= 0 ? C0016.m643("۠ۦۡ") : (C0013.f2 / C0013.f2) + 1753639;
                    } else {
                        if (C0017.f10 - (C0014.f3 ^ (-223)) <= 0) {
                            C0015.f6 = 7;
                            str3 = "ۣۣ";
                        } else {
                            str3 = "ۢۥ";
                        }
                        iM152 = C0015.m552(str3);
                    }
                    break;
                case 1747867:
                    if (C0017.f10 - (C0014.f3 ^ (-223)) <= 0) {
                        C0015.f6 = 7;
                        str3 = "ۣۣ";
                    } else {
                        str3 = "ۢۥ";
                    }
                    iM152 = C0015.m552(str3);
                    break;
                case 1747928:
                    if (C0015.f6 + (C0017.f10 - 62) >= 0) {
                        C0017.m696();
                        str5 = null;
                        iM152 = C0013.m152("ۡۧۥ");
                    } else {
                        str5 = null;
                        iM152 = C0013.m152("ۢۧۢ");
                    }
                    break;
                case 1748863:
                    if (C0016.f9 / (C0015.f6 ^ 3988) != 0) {
                        str = "ۣۢۨ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0013.f2 - C0014.f3) + 1748614;
                    }
                    break;
                case 1749821:
                    if (C0016.m649() < 0) {
                        str = "۟ۨۥ";
                        iM152 = C0015.m552(str);
                    } else {
                        C0015.f6 = 5;
                        str2 = str5;
                        iM152 = C0013.m152("ۣۨۢ");
                        str5 = str2;
                    }
                    break;
                case 1753640:
                    str4 = p_0023.O_0001.f1328O_0006;
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 23;
                        iM152 = C0014.m221("۠۟ۨ");
                    } else {
                        iM152 = C0017.m657("۟ۢۧ");
                    }
                    break;
                case 1755433:
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00be A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡ۟ۢۡ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0002 m520() {
        String str;
        String str2;
        String str3;
        int iM221 = C0014.m221("ۡۧۡ");
        p_0023.O_0002 O_00022 = null;
        p_0023.O_0002 o_0002 = null;
        while (true) {
            switch (iM221) {
                case 1747935:
                    if (C0015.m553() >= 0) {
                        iM221 = C0015.m552("ۨۧۤ");
                    } else {
                        str2 = "ۥۦ۟";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1748859:
                    if (C0013.m114() >= 0) {
                        if (C0014.f3 / (C0013.f2 + 4907) != 0) {
                            iM221 = C0014.m221("ۣۢۢ");
                        } else {
                            str3 = "ۧۨ۠";
                            iM221 = C0016.m643(str3);
                        }
                    } else if (C0017.m696() <= 0) {
                        C0013.f2 = 59;
                        iM221 = C0014.m221("ۤ۟");
                    } else {
                        iM221 = (C0017.f10 / C0014.f3) + 1747934;
                    }
                    break;
                case 1749695:
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 59;
                        iM221 = C0014.m221("ۤ۟");
                    } else {
                        iM221 = (C0017.f10 / C0014.f3) + 1747934;
                    }
                    break;
                case 1749697:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۥۦ۟");
                        o_0002 = O_00022;
                    } else {
                        iM221 = (C0017.f10 * C0013.f2) + 2075932;
                        o_0002 = O_00022;
                    }
                    break;
                case 1752458:
                    break;
                case 1752670:
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 36;
                        iM221 = C0016.m643("ۧۨ۠");
                        o_0002 = null;
                    } else {
                        iM221 = C0015.m552("ۨۦۨ");
                        o_0002 = null;
                    }
                    break;
                case 1753639:
                    if (C0016.f9 / (C0014.f3 % (-6807)) != 0) {
                        C0014.m223();
                        str = "ۣۢۡ";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = (C0017.f10 * C0013.f2) + 2072333;
                    }
                    break;
                case 1754469:
                case 1755589:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 99;
                        iM221 = C0014.m221("ۡۥ");
                    } else {
                        str = "ۥ۟ۤ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1754655:
                    O_00022 = p_0023.O_0002.O_0002();
                    if (C0014.f3 <= 0) {
                        C0014.f3 = 79;
                        str3 = "۠ۨۧ";
                        iM221 = C0016.m643(str3);
                    } else {
                        iM221 = (C0016.f9 | C0013.f2) ^ (-1749697);
                    }
                    break;
                case 1755562:
                    if (C0015.f6 * (C0014.f3 | 9272) >= 0) {
                        str2 = "ۨۦۨ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0014.f3 + C0013.f2 + 1755420;
                    }
                    break;
                default:
                    break;
            }
            return o_0002;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡ۠۠ۤ, reason: not valid java name and contains not printable characters */
    public static String m521() {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM657 = C0017.m657("ۢ۠۟");
        while (true) {
            switch (iM657) {
                case 56513:
                    iM657 = C0015.f6 + C0017.f10 + 1749555;
                    break;
                case 1746755:
                    if (C0013.f2 * (C0016.f9 + 3042) >= 0) {
                        str = str4;
                        str5 = str4;
                        iM657 = C0016.m643("۟ۡۥ");
                        str4 = str;
                    } else {
                        str5 = str4;
                        iM657 = (C0014.f3 - C0015.f6) + 1748328;
                    }
                    break;
                case 1747774:
                case 1753478:
                    iM657 = C0015.f6 / (C0013.f2 ^ (-2298)) != 0 ? C0015.m552("ۡۧۢ") : (C0015.f6 * C0013.f2) + 1444316;
                    break;
                case 1748796:
                    if (C0016.f9 % (C0017.f10 ^ (-2924)) <= 0) {
                        C0014.m223();
                        str3 = "ۤ۠ۨ";
                        iM657 = C0014.m221(str3);
                    } else {
                        iM657 = (C0013.f2 ^ C0016.f9) + 1753500;
                    }
                    break;
                case 1749601:
                    if (C0015.m553() < 0) {
                        if (C0015.f6 - (C0016.f9 + 1635) >= 0) {
                            C0014.f3 = 54;
                            iM657 = C0015.m552("ۢۢۢ");
                        } else {
                            iM657 = (C0014.f3 % C0013.f2) ^ 1750635;
                        }
                    } else if (C0016.f9 % (C0017.f10 ^ (-2924)) <= 0) {
                        C0014.m223();
                        str3 = "ۤ۠ۨ";
                        iM657 = C0014.m221(str3);
                    } else {
                        iM657 = (C0013.f2 ^ C0016.f9) + 1753500;
                    }
                    break;
                case 1749666:
                    break;
                case 1750689:
                    str2 = "ۦۡۢ";
                    str5 = null;
                    iM657 = C0013.m152(str2);
                    break;
                case 1750722:
                    str = p_0023.O_0001.f1331O_0008;
                    iM657 = C0016.m643("۟ۡۥ");
                    str4 = str;
                    break;
                case 1753448:
                    if (C0013.f2 / (C0014.f3 ^ 2847) != 0) {
                        C0014.f3 = 48;
                        iM657 = C0017.m657("ۣ۠ۡ");
                    } else {
                        iM657 = (C0014.f3 | C0014.f3) + 1750126;
                    }
                    break;
                case 1753479:
                    if (C0015.f6 / (C0013.f2 % 8725) > 0) {
                        str3 = "ۣ۠ۡ";
                        iM657 = C0014.m221(str3);
                    } else {
                        C0015.m553();
                        str2 = "ۦۧ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۡۤ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0001 m522() {
        String str;
        String str2;
        String str3;
        p_0023.O_0001 o_0001 = null;
        p_0023.O_0001 o_00012 = null;
        int iM552 = C0015.m552("ۢۡ۟");
        while (true) {
            switch (iM552) {
                case 56539:
                    if (C0015.f6 * C0015.f6 * TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT <= 0) {
                        o_00012 = null;
                        iM552 = C0014.m221("ۨ۠ۨ");
                    } else {
                        o_00012 = null;
                        iM552 = 1754695 + (C0013.f2 - C0017.f10);
                    }
                    break;
                case 1746844:
                    if (C0014.f3 * (C0014.f3 / (-5668)) != 0) {
                        C0015.f6 = 65;
                        iM552 = C0013.m152("۠ۡۡ");
                    } else {
                        iM552 = C0016.f9 + C0015.f6 + 56872;
                    }
                    break;
                case 1747712:
                    iM552 = (C0016.f9 - C0017.f10) ^ (-1750011);
                    break;
                case 1747869:
                    if (C0013.f2 / (C0015.f6 ^ 7654) != 0) {
                        C0017.m696();
                        o_00012 = o_0001;
                        iM552 = C0014.m221("ۣۧ۟");
                    } else {
                        o_00012 = o_0001;
                        iM552 = 1755376 ^ (C0013.f2 / C0015.f6);
                    }
                    break;
                case 1749632:
                    if (C0015.m553() > 0) {
                        if ((C0015.f6 | (C0015.f6 - 2546)) >= 0) {
                            C0015.f6 = 33;
                            str = "ۣۦۤ";
                        } else {
                            str = "۟ۤۡ";
                        }
                        iM552 = C0014.m221(str);
                    } else if (C0016.m649() >= 0) {
                        C0017.m696();
                        iM552 = C0014.m221("ۢۡ۟");
                    } else {
                        iM552 = C0014.m221("ۣۧ۟");
                    }
                    break;
                case 1749824:
                case 1752459:
                    if ((C0015.f6 | (C0017.f10 - 9777)) >= 0) {
                        C0014.m223();
                        str2 = "ۨۨۧ";
                    } else {
                        str2 = "ۨ۠ۨ";
                    }
                    iM552 = C0017.m657(str2);
                    break;
                case 1753480:
                    iM552 = C0016.f9 - (C0017.f10 | 3541) >= 0 ? C0017.m657("ۧۢ") : (C0014.f3 ^ C0015.f6) ^ (-1752255);
                    break;
                case 1754379:
                    p_0023.O_0001 o_0001O_0006 = p_0023.O_0001.O_0006();
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 28;
                        str3 = "ۧ۟ۦ";
                    } else {
                        str3 = "۠ۦۣ";
                    }
                    iM552 = C0017.m657(str3);
                    o_0001 = o_0001O_0006;
                    break;
                case 1754382:
                    if ((C0015.f6 | (C0015.f6 - 2546)) >= 0) {
                        C0015.f6 = 33;
                        str = "ۣۦۤ";
                    } else {
                        str = "۟ۤۡ";
                    }
                    iM552 = C0014.m221(str);
                    break;
                case 1755376:
                    break;
                default:
                    break;
            }
            return o_00012;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۦۦۨ, reason: not valid java name and contains not printable characters */
    public static JsonArray m523(Object obj) {
        String str;
        String str2;
        String str3;
        JsonArray jsonArray;
        JsonArray asJsonArray = null;
        JsonArray jsonArray2 = null;
        int iM152 = C0013.m152("ۡۧۤ");
        while (true) {
            switch (iM152) {
                case 56354:
                    break;
                case 56448:
                case 1749573:
                    if (C0015.f6 - (C0014.f3 + 9006) >= 0) {
                        str3 = "ۡۢۥ";
                        iM152 = C0017.m657(str3);
                    } else {
                        iM152 = (C0014.f3 | C0013.f2) + 56747;
                    }
                    break;
                case 56452:
                    str2 = "ۥۣۧ";
                    iM152 = C0017.m657(str2);
                    break;
                case 1746815:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 26;
                        iM152 = C0017.m657("ۢ۟ۢ");
                    } else {
                        iM152 = (C0013.f2 - C0016.f9) + 57284;
                    }
                    break;
                case 1748862:
                    if (C0013.m114() >= 0) {
                        if (C0014.m223() <= 0) {
                            C0014.m223();
                            iM152 = C0014.m221("ۥۣۧ");
                        } else {
                            iM152 = (C0016.f9 | C0014.f3) ^ 1752358;
                        }
                    } else if (C0016.f9 + (C0014.f3 | (-1550)) >= 0) {
                        str = "ۡۦۦ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 ^ C0015.f6) + 57153;
                    }
                    break;
                case 1749602:
                    iM152 = (C0016.f9 * C0015.f6) ^ (-2069868);
                    break;
                case 1752705:
                    if (C0017.f10 > 0) {
                        str3 = "ۣۣ۟";
                        jsonArray2 = null;
                        iM152 = C0017.m657(str3);
                    } else {
                        C0013.m114();
                        jsonArray = null;
                        iM152 = C0016.m643("ۣۡ");
                        jsonArray2 = jsonArray;
                    }
                    break;
                case 1752733:
                    asJsonArray = ((JsonElement) obj).getAsJsonArray();
                    if (C0014.f3 > 0) {
                        str = "ۨۢ۟";
                        iM152 = C0014.m221(str);
                    } else {
                        str2 = "ۨۢ۟";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1755429:
                    jsonArray = asJsonArray;
                    iM152 = C0016.m643("ۣۡ");
                    jsonArray2 = jsonArray;
                    break;
                case 1755464:
                    if (C0016.f9 + (C0014.f3 | (-1550)) >= 0) {
                        str = "ۡۦۦ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 ^ C0015.f6) + 57153;
                    }
                    break;
                default:
                    break;
            }
            return jsonArray2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۨۦۧ, reason: not valid java name and contains not printable characters */
    public static void m524(int i) {
        String str;
        String str2;
        int iM221 = C0014.m221("۠ۥۢ");
        while (true) {
            switch (iM221) {
                case 1746688:
                    break;
                case 1746758:
                    iM221 = C0016.m643((C0016.f9 | (C0013.f2 + 5810)) <= 0 ? "ۤۦۨ" : "۠ۥۢ");
                    break;
                case 1747837:
                    if (C0015.m553() <= 0) {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1749584);
                    } else if (C0015.m553() < 0) {
                        C0016.m649();
                        str = "ۤۡۧ";
                        iM221 = C0016.m643(str);
                    } else {
                        str2 = "ۦۣۧ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1750751:
                    p_0023.O_0002.O_0001(i);
                    if (C0014.m223() <= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("۠ۥۢ");
                    } else {
                        str = "۟۟۠";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 1751526:
                    if (C0015.m553() < 0) {
                        str2 = "ۦۣۧ";
                        iM221 = C0016.m643(str2);
                    } else {
                        C0016.m649();
                        str = "ۤۡۧ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 1751563:
                case 1755621:
                    if (C0017.f10 <= 0) {
                        str2 = "ۢۨۡ";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = (C0013.f2 | C0013.f2) + 1747082;
                    }
                    break;
                case 1753666:
                    str2 = "ۨۨۥ";
                    iM221 = C0016.m643(str2);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: ۣۢ۠ۡ, reason: not valid java name and contains not printable characters */
    public static String m525(Object obj) {
        int iM643 = C0016.m643("ۣۡ۠");
        String asString = null;
        String str = null;
        while (true) {
            switch (iM643) {
                case 56387:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("۟ۢۧ");
                        str = null;
                    } else {
                        iM643 = C0016.m643("ۦ۟ۧ");
                        str = null;
                        continue;
                    }
                    break;
                case 1746788:
                case 1750601:
                    if (C0013.f2 + (C0014.f3 % (-8849)) <= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۥۤ");
                    } else {
                        iM643 = (C0015.f6 ^ C0014.f3) ^ (-1748971);
                        continue;
                    }
                    break;
                case 1747750:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 70;
                        iM643 = C0016.m643("ۧۧ۟");
                    } else {
                        iM643 = (C0014.f3 - C0016.f9) + 1748613;
                        continue;
                    }
                    break;
                case 1748703:
                    return str;
                case 1748710:
                    if (C0016.f9 % (C0013.f2 - 9686) <= 0) {
                        C0017.m696();
                    }
                    iM643 = C0015.m552("ۡۢ۠");
                    str = asString;
                    continue;
                case 1748734:
                    if (C0015.m553() >= 0) {
                        break;
                    } else if ((C0014.f3 | (C0015.f6 + 4399)) <= 0) {
                        C0016.f9 = 42;
                        iM643 = C0017.m657("ۧ۟ۥ");
                    } else {
                        iM643 = (C0017.f10 * C0014.f3) + 1289459;
                    }
                    break;
                case 1750686:
                    break;
                case 1751682:
                    asString = ((JsonElement) obj).getAsString();
                    if (C0015.f6 % (C0017.f10 % 1060) >= 0) {
                        iM643 = C0013.m152("۠ۢۨ");
                    } else {
                        iM643 = C0016.m643("ۡۢۧ");
                        continue;
                    }
                    break;
                case 1753422:
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM643 = C0014.m221("ۦ۟ۧ");
                    } else {
                        iM643 = (C0017.f10 - C0013.f2) ^ 1749750;
                        continue;
                    }
                    break;
                case 1754381:
                    if (C0014.f3 + (C0016.f9 | (-9665)) >= 0) {
                        iM643 = C0017.m657("ۤۥۣ");
                    } else {
                        iM643 = (C0015.f6 - C0014.f3) + 57725;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            if (C0014.f3 + (C0015.f6 | (-4836)) <= 0) {
                C0014.f3 = 64;
                iM643 = C0014.m221("ۦۥۢ");
            } else {
                iM643 = (C0017.f10 ^ C0016.f9) ^ 1755010;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۢۨ۠, reason: not valid java name and contains not printable characters */
    public static void m526(Object obj) {
        String str;
        int iM552 = C0015.m552("ۣۡ");
        while (true) {
            switch (iM552) {
                case 56354:
                    if (C0015.m553() >= 0) {
                        iM552 = C0014.f3 <= 0 ? C0017.m657("۠ۡۧ") : (C0014.f3 * C0015.f6) ^ (-1839749);
                    } else if ((C0016.f9 | C0013.f2 | 2367) >= 0) {
                        C0013.f2 = 35;
                        str = "ۣۣ۠";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) ^ 1663727;
                    }
                    break;
                case 56537:
                    break;
                case 1748705:
                    ((O_0002) obj).O_0001();
                    str = "ۧ۠";
                    iM552 = C0016.m643(str);
                    break;
                case 1749730:
                case 1755559:
                    if (C0015.f6 % (C0013.f2 + 5645) >= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۥۧۦ");
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) ^ (-56794);
                    }
                    break;
                case 1749851:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM552 = C0016.m643("۠ۥۨ");
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) + 56354;
                    }
                    break;
                case 1750656:
                    if (C0014.f3 <= 0) {
                    }
                    break;
                case 1751776:
                    iM552 = C0014.m221("ۢۤۤ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۧۤ۠, reason: not valid java name and contains not printable characters */
    public static String m527(Object obj) {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۡۤۦ");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM643) {
                case 56576:
                    if ((C0013.f2 ^ (C0014.f3 / 8261)) >= 0) {
                        C0013.m114();
                        str3 = "۠ۧۨ";
                    } else {
                        str3 = "ۢۧۧ";
                    }
                    iM643 = C0014.m221(str3);
                    break;
                case 1747652:
                case 1755466:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 49;
                        str = "ۣ۟";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0017.f10 - C0016.f9) + 1747278;
                    }
                    break;
                case 1747657:
                    break;
                case 1748771:
                    if (C0017.m696() <= 0) {
                        if ((C0013.f2 ^ (C0014.f3 / 8261)) >= 0) {
                            C0013.m114();
                            str3 = "۠ۧۨ";
                        } else {
                            str3 = "ۢۧۧ";
                        }
                        iM643 = C0014.m221(str3);
                    } else {
                        str = "ۣۢۥ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1749700:
                    str4 = ((p_0023.O_0001) obj).f1346O_0001;
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 67;
                        str2 = "ۣۢۥ";
                    } else {
                        str2 = "ۢۥۡ";
                    }
                    iM643 = C0017.m657(str2);
                    break;
                case 1749758:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 89;
                        iM643 = C0013.m152("ۣ۠۟");
                        str5 = str4;
                    } else {
                        str = "۠۟ۨ";
                        str5 = str4;
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1749826:
                    iM643 = (C0017.f10 - C0017.f10) ^ 1751532;
                    break;
                case 1751532:
                    iM643 = (C0013.f2 % C0015.f6) + 1754956;
                    str5 = null;
                    break;
                case 1753547:
                    iM643 = (C0014.f3 % C0013.f2) + 1748602;
                    break;
                case 1754562:
                    str = "ۣۨۥ";
                    iM643 = C0015.m552(str);
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00be A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۧۤ, reason: not valid java name and contains not printable characters */
    public static O_0002 m528(Object obj) {
        O_0002 o_0002;
        String str;
        O_0002 o_00022 = null;
        O_0002 o_00023 = null;
        int iM221 = C0014.m221("ۣۤۡ");
        while (true) {
            switch (iM221) {
                case 56443:
                    iM221 = C0014.f3 * (C0013.f2 % 8785) >= 0 ? C0014.m221("ۣۤۡ") : C0013.m152("ۣۤ۟");
                    break;
                case 56538:
                    iM221 = C0015.f6 >= 0 ? C0015.m552("ۥۦۣ") : (C0013.f2 - C0013.f2) + 1751494;
                    break;
                case 1749632:
                    break;
                case 1750688:
                    if (C0017.m696() <= 0) {
                        iM221 = (C0017.f10 | (C0017.f10 * 3044)) <= 0 ? C0016.m643("۠ۢۨ") : (C0015.f6 / C0013.f2) ^ 56539;
                    } else if (C0016.f9 / (C0014.f3 | 1430) == 0) {
                        str = "ۥۦۣ";
                        iM221 = C0016.m643(str);
                    } else {
                        C0017.m696();
                        o_0002 = o_00022;
                        iM221 = C0016.m643("ۦۢۢ");
                        o_00022 = o_0002;
                    }
                    break;
                case 1751494:
                    if (C0015.m553() >= 0) {
                        o_00023 = null;
                        iM221 = C0013.m152("ۤ۟ۡ");
                    } else {
                        o_00023 = null;
                        iM221 = (C0014.f3 / C0013.f2) ^ (-56444);
                    }
                    break;
                case 1751496:
                case 1753514:
                    if ((C0017.f10 ^ (C0013.f2 + TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS)) >= 0) {
                        C0015.m553();
                        str = "ۡۡۤ";
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = C0014.f3 + C0013.f2 + 1749463;
                    }
                    break;
                case 1752674:
                    o_0002 = ((O_0022) obj).f2880O_0001;
                    iM221 = C0016.m643("ۦۢۢ");
                    o_00022 = o_0002;
                    break;
                case 1753510:
                    o_00023 = o_00022;
                    iM221 = C0015.m552(C0013.m114() <= 0 ? "ۧۧ۠" : "ۢۡ۟");
                    break;
                case 1754624:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        iM221 = C0016.m643("ۣۢۦ");
                    } else {
                        iM221 = (C0015.f6 % C0017.f10) + 1751463;
                    }
                    break;
                case 1755401:
                    if ((C0017.f10 | (C0017.f10 * 3044)) <= 0) {
                    }
                    break;
                default:
                    break;
            }
            return o_00023;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x006b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۧۦۤ, reason: not valid java name and contains not printable characters */
    public static StringBuilder m529(Object obj, Object obj2) {
        String str;
        StringBuilder sb;
        String str2;
        StringBuilder sbO_0025 = null;
        StringBuilder sb2 = null;
        int iM552 = C0015.m552("۟ۧۢ");
        while (true) {
            switch (iM552) {
                case 1746755:
                    sb2 = sbO_0025;
                    iM552 = C0015.m552("۠ۤۤ");
                    break;
                case 1746938:
                    iM552 = C0017.m696() >= 0 ? C0015.f6 % (C0015.f6 + (-982)) >= 0 ? C0014.m221("ۧۢۨ") : C0014.m221("ۥۣۣ") : C0014.f3 <= 0 ? C0016.m643("ۦۥ") : (C0017.f10 ^ C0017.f10) ^ 1752577;
                    break;
                case 1747808:
                    break;
                case 1748648:
                    str = "ۣۡ۟";
                    sb = null;
                    sb2 = sb;
                    iM552 = C0017.m657(str);
                    break;
                case 1748733:
                    if (C0013.f2 < 0) {
                        iM552 = (C0013.f2 ^ C0017.f10) ^ (-1753880);
                    }
                    break;
                case 1752489:
                case 1753515:
                    if (C0016.f9 > 0) {
                        str2 = "۠ۤۤ";
                        iM552 = C0016.m643(str2);
                    } else {
                        C0016.f9 = 28;
                        str = "ۨۢۦ";
                        sb = sb2;
                        sb2 = sb;
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1752577:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 90;
                        iM552 = C0017.m657("ۥۣ۟");
                    } else {
                        iM552 = C0013.f2 + C0015.f6 + 1749817;
                    }
                    break;
                case 1752581:
                    sbO_0025 = p_0008.O_0001.O_0025((String) obj, (String) obj2);
                    iM552 = (C0017.f10 % C0014.f3) + 1746497;
                    break;
                case 1753576:
                    if (C0017.m696() <= 0) {
                        str2 = "ۣۡ۠";
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = (C0014.f3 - C0017.f10) + 1747196;
                    }
                    break;
                case 1754477:
                    if (C0014.f3 <= 0) {
                    }
                    break;
                default:
                    break;
            }
            return sb2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x005c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۨۤ, reason: not valid java name and contains not printable characters */
    public static O_0022 m530(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM552 = C0015.m552("ۢ۟ۨ");
        O_0022 o_0022O_0005 = null;
        O_0022 o_0022 = null;
        while (true) {
            switch (iM552) {
                case 56513:
                    if ((C0014.f3 | (C0017.f10 * (-9477))) >= 0) {
                        C0013.f2 = 43;
                    }
                    iM552 = C0017.m657("ۦۧۤ");
                    o_0022 = o_0022O_0005;
                    break;
                case 1746845:
                case 1752487:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 51;
                        str = "ۣۢۤ";
                    } else {
                        str = "ۦۧۤ";
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1747652:
                    if (C0013.f2 % (C0015.f6 % (-1021)) >= 0) {
                        C0015.m553();
                        iM552 = C0015.m552("ۦۧ");
                    } else {
                        str3 = "ۥ۠ۢ";
                        iM552 = C0014.m221(str3);
                    }
                    break;
                case 1747685:
                    if (C0015.m553() < 0) {
                        str = "ۢۦۡ";
                        iM552 = C0017.m657(str);
                    } else {
                        str2 = "۠۟";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1749579:
                    if (C0013.m114() >= 0) {
                        if (C0015.f6 / (C0013.f2 ^ (-6803)) != 0) {
                            C0017.m696();
                            iM552 = C0017.m657("ۤ۠۠");
                        } else {
                            str3 = "ۣۤۤ";
                            iM552 = C0014.m221(str3);
                        }
                    } else if (C0015.m553() < 0) {
                        str2 = "۠۟";
                        iM552 = C0015.m552(str2);
                    } else {
                        str = "ۢۦۡ";
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1749789:
                    if (C0017.f10 + (C0013.f2 % (-5125)) > 0) {
                        str2 = "ۤ۠۠";
                        iM552 = C0015.m552(str2);
                    } else {
                        C0014.f3 = 87;
                        str3 = "ۣۤۤ";
                        iM552 = C0014.m221(str3);
                    }
                    break;
                case 1749820:
                    if (C0017.f10 * (C0013.f2 | (-6900)) >= 0) {
                        C0017.m696();
                        str4 = "ۤۢۨ";
                    } else {
                        str4 = "ۢ۟ۨ";
                    }
                    iM552 = C0016.m643(str4);
                    break;
                case 1751524:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 92;
                        iM552 = C0017.m657("ۢۧۡ");
                        o_0022 = null;
                    } else {
                        iM552 = (C0013.f2 / C0015.f6) + 1747652;
                        o_0022 = null;
                    }
                    break;
                case 1751651:
                    o_0022O_0005 = O_0002.O_0005((Context) obj);
                    if (C0016.m649() >= 0) {
                        iM552 = C0013.m152("ۢۦۡ");
                    } else {
                        str3 = "ۦۧ";
                        iM552 = C0014.m221(str3);
                    }
                    break;
                case 1753667:
                    break;
                default:
                    break;
            }
            return o_0022;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۟ۡۨ, reason: not valid java name and contains not printable characters */
    public static String m531(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int iM643 = C0016.m643("ۢ۠ۢ");
        String strO_0015 = null;
        String str6 = null;
        while (true) {
            switch (iM643) {
                case 56570:
                case 1755430:
                    if (C0015.f6 * (C0013.f2 | (-7537)) <= 0) {
                        C0014.f3 = 46;
                        str5 = "ۢۧ۠";
                        iM643 = C0017.m657(str5);
                    } else {
                        iM643 = (C0013.f2 ^ C0013.f2) + 1746727;
                    }
                    break;
                case 1746727:
                    break;
                case 1746877:
                    strO_0015 = p_0008.O_0001.O_0015((StringBuilder) obj, (String) obj2, (String) obj3);
                    str = "ۥۣۥ";
                    iM643 = C0015.m552(str);
                    break;
                case 1747777:
                    if (C0017.m696() > 0) {
                        str2 = "ۢۤۦ";
                        str6 = null;
                        iM643 = C0016.m643(str2);
                    } else {
                        str3 = "ۦۣ۟";
                        str4 = null;
                        iM643 = C0017.m657(str3);
                        str6 = str4;
                    }
                    break;
                case 1749604:
                    if (C0013.m114() <= 0) {
                        iM643 = (C0015.f6 / C0017.f10) + 1753538;
                    } else if (C0016.f9 / (C0015.f6 % (-4727)) != 0) {
                        C0013.m114();
                        iM643 = C0017.m657("۟۠ۨ");
                    } else {
                        str = "۟ۥۣ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1749732:
                    if (C0014.f3 - (C0013.f2 ^ 6322) <= 0) {
                        C0016.m649();
                        iM643 = C0014.m221("ۥۣۥ");
                    } else {
                        str3 = "ۨۢ";
                        str4 = str6;
                        iM643 = C0017.m657(str3);
                        str6 = str4;
                    }
                    break;
                case 1752579:
                    iM643 = (C0015.f6 / C0017.f10) + 1753538;
                    break;
                case 1752583:
                    iM643 = (C0014.f3 % C0015.f6) ^ 1746196;
                    str6 = strO_0015;
                    break;
                case 1753538:
                    if (C0017.f10 / (C0015.f6 % (-9394)) < 0) {
                        str5 = "ۣ۠ۤ";
                        iM643 = C0017.m657(str5);
                    } else {
                        str2 = "ۢۤۦ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1755398:
                    if (C0014.m223() <= 0) {
                        str = "ۦۤۢ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0016.f9 ^ C0016.f9) + 1749604;
                    }
                    break;
                default:
                    break;
            }
            return str6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x002c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۟ۦۢ, reason: not valid java name and contains not printable characters */
    public static Object m532(Object obj, Object obj2) {
        Object obj3;
        String str;
        String str2;
        int iM643 = C0016.m643("ۦۥ۟");
        Object obj4 = null;
        Object obj5 = null;
        while (true) {
            switch (iM643) {
                case 56477:
                    if (C0016.f9 + (C0016.f9 * 4054) <= 0) {
                        C0014.m223();
                        str = "۠ۨۡ";
                        obj3 = obj4;
                        obj5 = obj4;
                        iM643 = C0017.m657(str);
                        obj4 = obj3;
                    } else {
                        iM643 = (C0014.f3 + C0013.f2) ^ 1747729;
                        obj5 = obj4;
                    }
                    break;
                case 56541:
                    if (C0016.f9 - (C0016.f9 ^ 3721) >= 0) {
                        C0017.f10 = 12;
                        str2 = "ۧ۠۟";
                    } else {
                        str2 = "ۦۥ۟";
                    }
                    iM643 = C0013.m152(str2);
                    break;
                case 56545:
                    if (C0017.f10 + (C0017.f10 % 1712) <= 0) {
                        C0014.m223();
                        iM643 = C0014.m221("ۧۤ");
                    } else {
                        iM643 = (C0014.f3 ^ C0014.f3) + 1746719;
                    }
                    break;
                case 1746719:
                    iM643 = (C0013.f2 / C0013.f2) ^ 1748769;
                    obj5 = null;
                    break;
                case 1747648:
                case 1750784:
                    if ((C0013.f2 ^ (C0016.f9 / 6965)) >= 0) {
                        C0014.m223();
                        iM643 = C0014.m221("ۦۤۦ");
                    } else {
                        iM643 = (C0014.f3 ^ C0015.f6) + 1748206;
                    }
                    break;
                case 1747842:
                    obj3 = Hawk.get((String) obj, obj2);
                    if (C0016.f9 / (C0013.f2 * 7291) != 0) {
                        C0014.m223();
                        iM643 = C0013.m152("ۣۡۤ");
                        obj4 = obj3;
                    } else {
                        str = "ۥۢ";
                        iM643 = C0017.m657(str);
                        obj4 = obj3;
                    }
                    break;
                case 1747896:
                    break;
                case 1747929:
                    if (C0013.f2 - (C0014.f3 / (-1976)) >= 0) {
                        C0016.m649();
                        iM643 = C0017.m657("۠ۥ۠");
                    } else {
                        iM643 = (C0013.f2 % C0016.f9) + 56939;
                    }
                    break;
                case 1748768:
                    iM643 = C0015.f6 % (C0015.f6 + (-9012)) >= 0 ? C0016.m643("ۦۥ۟") : C0014.m221("ۣۧۤ");
                    break;
                case 1753600:
                    if (C0014.m223() >= 0) {
                        iM643 = (C0015.f6 % C0017.f10) + 1748617;
                    } else if (C0013.f2 - (C0014.f3 / (-1976)) >= 0) {
                        C0016.m649();
                        iM643 = C0017.m657("۠ۥ۠");
                    } else {
                        iM643 = (C0013.f2 % C0016.f9) + 56939;
                    }
                    break;
                default:
                    break;
            }
            return obj5;
        }
    }

    /* JADX INFO: renamed from: ۤ۟ۦۧ, reason: not valid java name and contains not printable characters */
    public static void m533(Object obj, Object obj2, int i) {
        int iM657 = C0017.m657("ۦۨۦ");
        while (true) {
            switch (iM657) {
                case 1750718:
                case 1754660:
                    iM657 = (C0014.f3 % C0015.f6) + 1751891;
                    continue;
                case 1751772:
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM657 = C0013.m152("ۦۧ۟");
                    } else {
                        iM657 = (C0016.f9 | C0016.f9) + 1753258;
                        continue;
                    }
                    break;
                case 1752454:
                    return;
                case 1753700:
                    if (C0017.m696() >= 0) {
                        iM657 = C0013.m114() <= 0 ? C0014.m221("ۧۨۥ") : C0015.m552("ۨ۟ۢ");
                    }
                    break;
                case 1754380:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 70;
                        iM657 = C0014.m221("ۧ۟ۤ");
                    } else {
                        iM657 = (C0016.f9 % C0016.f9) ^ 1750718;
                        continue;
                    }
                    break;
                case 1754592:
                    break;
                case 1755339:
                    p_0008.O_0001.O_0026((Exception) obj, (StringBuilder) obj2, i);
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM657 = C0017.m657("ۤۨ۠");
                    } else {
                        iM657 = (C0016.f9 | C0015.f6) + 1752971;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            iM657 = C0016.f9 <= 0 ? C0017.m657("ۧۡۦ") : C0014.f3 + C0017.f10 + 1752996;
        }
    }

    /* JADX INFO: renamed from: ۥ۠۠, reason: contains not printable characters */
    public static void m534(Object obj) {
        int iM643 = C0016.m643("۠ۧۡ");
        while (true) {
            switch (iM643) {
                case 1746938:
                case 1750785:
                    if (C0013.f2 % (C0017.f10 * (-7145)) >= 0) {
                        C0014.f3 = 68;
                        iM643 = C0015.m552("ۥۡۡ");
                    } else {
                        iM643 = (C0013.f2 | C0017.f10) + 1751846;
                        continue;
                    }
                    break;
                case 1747898:
                    if (C0013.m114() < 0) {
                        break;
                    } else if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM643 = C0013.m152("ۡۥۣ");
                    } else {
                        iM643 = (C0017.f10 / C0016.f9) ^ 1752645;
                    }
                    break;
                case 1748799:
                    break;
                case 1750663:
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        iM643 = C0015.m552("ۣۣۧ");
                    } else {
                        iM643 = C0015.m552("ۣۧۥ");
                        continue;
                    }
                    break;
                case 1751709:
                    return;
                case 1751714:
                    iM643 = C0016.m643("۠ۧۡ");
                    continue;
                case 1752644:
                    O_0016.O_0001((File) obj);
                    if (C0013.f2 + (C0017.f10 * (-7282)) >= 0) {
                        iM643 = C0015.m552("۠ۧۡ");
                    } else {
                        iM643 = C0016.m643("ۤۦ۟");
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            iM643 = (C0015.f6 ^ (C0016.f9 % 4794)) >= 0 ? C0013.m152("ۤۦۢ") : (C0013.f2 | C0015.f6) + 1750920;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۥ۠ۢ۟, reason: contains not printable characters */
    public static ArrayList m535() {
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        String str4;
        int iM152 = C0013.m152("۟ۥۢ");
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            switch (iM152) {
                case 56420:
                    arrayList2 = p_0023.O_0001.f1339O_0015;
                    if (C0013.f2 + (C0013.f2 * (-8030)) <= 0) {
                        C0017.m696();
                        iM152 = C0016.m643("ۥۧۥ");
                    } else {
                        str = "ۦ۠ۧ";
                        iM152 = C0014.m221(str);
                    }
                    break;
                case 1746876:
                    if (C0017.m696() < 0) {
                        if (C0014.f3 / (C0015.f6 * 2643) != 0) {
                            C0014.f3 = 45;
                            str3 = "ۦۥۤ";
                        } else {
                            str3 = "ۨۧۡ";
                        }
                        iM152 = C0013.m152(str3);
                    } else if (C0013.f2 < 0) {
                        str = "ۣۧ";
                        iM152 = C0014.m221(str);
                    } else {
                        C0016.f9 = 19;
                        str2 = "۟ۥۢ";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1746966:
                    if (C0014.f3 / (C0015.f6 * 2643) != 0) {
                        C0014.f3 = 45;
                        str3 = "ۦۥۤ";
                    } else {
                        str3 = "ۨۧۡ";
                    }
                    iM152 = C0013.m152(str3);
                    break;
                case 1750625:
                case 1751777:
                    if (C0013.f2 % (C0014.f3 + 920) >= 0) {
                        C0015.m553();
                        iM152 = C0013.m152("ۨۥ۠");
                    } else {
                        iM152 = (C0014.f3 / C0017.f10) + 1752707;
                    }
                    break;
                case 1750753:
                    if ((C0016.f9 | (C0015.f6 * (-211))) <= 0) {
                        iM152 = C0014.m221("ۣۦۤ");
                        arrayList3 = null;
                    } else {
                        arrayList = null;
                        str4 = "ۦ۠ۤ";
                        arrayList3 = arrayList;
                        iM152 = C0013.m152(str4);
                    }
                    break;
                case 1752707:
                    break;
                case 1753450:
                    if (C0014.f3 / (C0015.f6 % (-2309)) != 0) {
                        C0015.f6 = 16;
                        iM152 = C0013.m152("ۤۨۥ");
                    } else {
                        str4 = "ۣۢ۠";
                        iM152 = C0013.m152(str4);
                    }
                    break;
                case 1753453:
                    if (C0014.m223() > 0) {
                        str2 = "ۥۧۥ";
                        arrayList3 = arrayList2;
                        iM152 = C0017.m657(str2);
                    } else {
                        arrayList = arrayList2;
                        str4 = "ۦ۠ۤ";
                        arrayList3 = arrayList;
                        iM152 = C0013.m152(str4);
                    }
                    break;
                case 1755586:
                    iM152 = (C0014.f3 * C0015.f6) ^ (-1842822);
                    break;
                case 1755617:
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        str = "ۤ۠ۧ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 ^ C0017.f10) ^ 1746227;
                    }
                    break;
                default:
                    break;
            }
            return arrayList3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۧۥۢ, reason: contains not printable characters */
    public static void m536() {
        int iM643 = C0016.m643("ۣۢۡ");
        while (true) {
            switch (iM643) {
                case 56542:
                case 1748704:
                    iM643 = (C0015.f6 ^ C0015.f6) ^ 1746757;
                    break;
                case 1746757:
                    break;
                case 1749696:
                    if (C0015.m553() <= 0) {
                        if (C0017.f10 % (C0014.f3 % 6967) <= 0) {
                            C0013.f2 = 2;
                        }
                        iM643 = C0017.m657("ۢۥۨ");
                    } else {
                        iM643 = C0015.f6 >= 0 ? C0017.m657("۠ۤ۠") : C0016.m643("ۧ۟۟");
                    }
                    break;
                case 1749765:
                    p_0023.O_0001.O_0013();
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 46;
                        iM643 = C0013.m152("ۣۢۡ");
                    } else {
                        iM643 = C0014.m221("۟ۡۧ");
                    }
                    break;
                case 1752679:
                    if (C0015.f6 >= 0) {
                    }
                    break;
                case 1753698:
                    iM643 = C0015.m552(C0016.f9 % (C0016.f9 ^ 2801) <= 0 ? "ۤۦۥ" : "ۣۢۡ");
                    break;
                case 1754375:
                    if (C0015.f6 % (C0013.f2 % (-6413)) >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۟ۡۧ");
                    } else {
                        iM643 = (C0016.f9 * C0017.f10) + 1385822;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00df A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦ۠ۨۢ, reason: contains not printable characters */
    public static p_0051.O_0001 m537() {
        String str;
        p_0051.O_0001 o_0001 = null;
        p_0051.O_0001 o_00012 = null;
        int iM657 = C0017.m657("ۢۦ۠");
        while (true) {
            switch (iM657) {
                case 56387:
                case 1754537:
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM657 = C0015.m552("ۥۤ۟");
                    } else {
                        iM657 = (C0017.f10 | C0013.f2) + 1747878;
                    }
                    break;
                case 56447:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 70;
                        str = "ۢۧۢ";
                        iM657 = C0014.m221(str);
                    } else {
                        iM657 = (C0016.f9 * C0014.f3) + 1500942;
                    }
                    break;
                case 1746757:
                    if (C0013.f2 * (C0017.f10 + 5656) >= 0) {
                        C0015.f6 = 31;
                    }
                    o_00012 = o_0001;
                    iM657 = C0013.m152("۠ۢ۟");
                    break;
                case 1747741:
                    break;
                case 1749670:
                    iM657 = C0015.f6 >= 0 ? C0015.m552("ۣ۠ۧ") : C0016.f9 + C0014.f3 + 1751607;
                    break;
                case 1749788:
                    if (C0014.m223() >= 0) {
                        if (C0013.m114() <= 0) {
                            iM657 = C0014.m221("ۢۧۦ");
                        } else {
                            str = "ۥۦۤ";
                            iM657 = C0014.m221(str);
                        }
                    } else if (C0015.f6 >= 0) {
                    }
                    break;
                case 1749825:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        o_00012 = null;
                        iM657 = C0016.m643("ۥۣۤ");
                    } else {
                        o_00012 = null;
                        iM657 = (C0014.f3 | C0014.f3) + 1752140;
                    }
                    break;
                case 1752612:
                    iM657 = C0016.m643(C0015.m553() >= 0 ? "ۥۦۤ" : "ۢۧۦ");
                    break;
                case 1752675:
                    p_0051.O_0001 o_0001O_0002 = p_0051.O_0001.O_0002();
                    if (C0015.f6 >= 0) {
                        iM657 = C0017.m657("ۣۤ");
                        o_0001 = o_0001O_0002;
                    } else {
                        iM657 = C0013.m152("۟ۡۧ");
                        o_0001 = o_0001O_0002;
                    }
                    break;
                case 1752703:
                    if (C0017.f10 % (C0016.f9 % (-9485)) <= 0) {
                        C0017.m696();
                        iM657 = C0015.m552("ۥۧۡ");
                    } else {
                        iM657 = (C0013.f2 / C0015.f6) ^ 56387;
                    }
                    break;
                default:
                    break;
            }
            return o_00012;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۡۧ۠, reason: contains not printable characters */
    public static O_0009 m538() {
        String str;
        O_0009 o_0009;
        String str2;
        String str3;
        String str4;
        int iM552 = C0015.m552("ۢۡ۟");
        O_0009 o_00092 = null;
        O_0009 o_00093 = null;
        while (true) {
            switch (iM552) {
                case 56450:
                    if (C0016.f9 % (C0016.f9 | 572) > 0) {
                        str = "ۦۤۨ";
                        o_0009 = o_00092;
                        o_00093 = o_00092;
                        iM552 = C0013.m152(str);
                        o_00092 = o_0009;
                    } else {
                        str4 = "ۥۦۤ";
                        o_00093 = o_00092;
                        iM552 = C0015.m552(str4);
                    }
                    break;
                case 1746812:
                    o_00092 = O_0022.f2879O_0014;
                    if (C0017.f10 / (C0016.f9 + 9339) != 0) {
                        C0017.f10 = 60;
                        iM552 = C0017.m657("ۢۡ۟");
                    } else {
                        str = "ۤۦ";
                        o_0009 = o_00092;
                        iM552 = C0013.m152(str);
                        o_00092 = o_0009;
                    }
                    break;
                case 1749632:
                    if (C0017.m696() > 0) {
                        if ((C0015.f6 ^ (C0017.f10 ^ (-4687))) <= 0) {
                            iM552 = C0013.m152("ۧۥ۟");
                        } else {
                            str2 = "ۣ۟۠";
                            iM552 = C0015.m552(str2);
                        }
                    } else if ((C0014.f3 | (C0013.f2 * 4070)) >= 0) {
                        C0017.m696();
                        str = "ۧۦ";
                        o_0009 = o_00092;
                        iM552 = C0013.m152(str);
                        o_00092 = o_0009;
                    } else {
                        iM552 = (C0015.f6 % C0014.f3) + 1754773;
                    }
                    break;
                case 1749697:
                case 1751716:
                    iM552 = (C0014.f3 % C0016.f9) + 1753457;
                    break;
                case 1749728:
                    if (C0017.f10 % (C0015.f6 - 6093) <= 0) {
                        C0017.f10 = 11;
                        str3 = "ۣۨۥ";
                    } else {
                        str3 = "ۢۡ۟";
                    }
                    iM552 = C0014.m221(str3);
                    break;
                case 1750538:
                    if (C0015.f6 + (C0017.f10 / (-6941)) < 0) {
                        str4 = "ۨۧۢ";
                        o_00093 = null;
                        iM552 = C0015.m552(str4);
                    } else {
                        C0013.m114();
                        str2 = "ۢۤۢ";
                        o_00093 = null;
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1752675:
                    if ((C0014.f3 | (C0013.f2 * 4070)) >= 0) {
                        C0017.m696();
                        str = "ۧۦ";
                        o_0009 = o_00092;
                        iM552 = C0013.m152(str);
                        o_00092 = o_0009;
                    } else {
                        iM552 = (C0015.f6 % C0014.f3) + 1754773;
                    }
                    break;
                case 1753578:
                    break;
                case 1754561:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                    }
                    iM552 = C0016.m643("ۣ۟ۦ");
                    break;
                case 1755587:
                    iM552 = (C0015.f6 * C0017.f10) ^ (-1247156);
                    break;
                default:
                    break;
            }
            return o_00093;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۣۧۧ, reason: contains not printable characters */
    public static String m539() {
        int iM657 = C0017.m657("ۧۦ۟");
        String str = null;
        String str2 = null;
        while (true) {
            switch (iM657) {
                case 56445:
                case 1755374:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 26;
                        iM657 = C0013.m152("ۣۧۢ");
                    } else {
                        iM657 = C0014.m221("ۤۦۢ");
                    }
                    break;
                case 1746694:
                    str = p_0023.O_0001.f1336O_0013;
                    iM657 = (C0016.f9 % C0015.f6) + 1746373;
                    break;
                case 1746815:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 23;
                        iM657 = C0014.m221("ۥۢۧ");
                        str2 = str;
                    } else {
                        str2 = str;
                        iM657 = C0017.m657("ۤۦۢ");
                    }
                    break;
                case 1747774:
                    if ((C0016.f9 ^ (C0013.f2 / 4708)) <= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۣۣۤ");
                    } else {
                        iM657 = C0016.f9 + C0016.f9 + 1751670;
                    }
                    break;
                case 1751712:
                    break;
                case 1752554:
                    iM657 = (C0017.f10 - C0016.f9) ^ 1755538;
                    break;
                case 1752613:
                    if (C0015.f6 + C0015.f6 + TypedValues.CycleType.TYPE_WAVE_PHASE >= 0) {
                        C0013.f2 = 23;
                        iM657 = C0017.m657("ۤۦۢ");
                    } else {
                        iM657 = (C0015.f6 % C0013.f2) + 56826;
                    }
                    break;
                case 1753574:
                    iM657 = C0013.m152("ۧۦ۟");
                    break;
                case 1754592:
                    if (C0014.m223() > 0) {
                        iM657 = C0014.m221("۟۟ۦ");
                    } else if ((C0016.f9 ^ (C0013.f2 / 4708)) <= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۣۣۤ");
                    } else {
                        iM657 = C0016.f9 + C0016.f9 + 1751670;
                    }
                    break;
                case 1755369:
                    if (C0014.m223() <= 0) {
                        iM657 = C0016.m643("ۨ۠ۦ");
                        str2 = null;
                    } else {
                        iM657 = 1926761 + (C0013.f2 * C0016.f9);
                        str2 = null;
                    }
                    break;
                default:
                    break;
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: ۦۤ۠ۡ, reason: contains not printable characters */
    public static void m540(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        int iM657 = C0017.m657("۠ۧۦ");
        while (true) {
            switch (iM657) {
                case 1746973:
                    return;
                case 1747841:
                    break;
                case 1747903:
                    if (C0014.m223() > 0) {
                        if (C0014.m223() <= 0) {
                            C0015.m553();
                            str2 = "ۤۧ۠";
                        } else {
                            str2 = "ۥۤ۠";
                        }
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1749604:
                    if (C0013.f2 % (C0014.f3 | (-1199)) >= 0) {
                        iM657 = C0016.m643("ۥۤ۠");
                    } else {
                        iM657 = (C0015.f6 % C0016.f9) + 1754031;
                        continue;
                    }
                    break;
                case 1750532:
                case 1753698:
                    iM657 = C0013.m152(C0015.f6 * (C0015.f6 % (-7893)) <= 0 ? "ۡۡۤ" : "۟ۨۦ");
                    continue;
                case 1751741:
                    iM657 = C0013.m152(C0013.f2 % (C0015.f6 + (-8735)) >= 0 ? "ۧۦۦ" : "۠ۧۦ");
                    continue;
                case 1752609:
                    ((O_0015) obj).O_0070((O_0010) obj2, (p_0038.O_0001) obj3);
                    if (C0014.m223() <= 0) {
                        C0015.m553();
                        str = "۠ۧۦ";
                    } else {
                        str = "۟ۨۦ";
                    }
                    iM657 = C0017.m657(str);
                    continue;
                default:
                    continue;
            }
            iM657 = (C0014.f3 / C0014.f3) + 1749603;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۣۤ۟, reason: contains not printable characters */
    public static JsonElement m541(Object obj, Object obj2) {
        String str;
        String str2;
        JsonElement jsonElement;
        String str3;
        int iM552 = C0015.m552("۟ۤۨ");
        JsonElement jsonElement2 = null;
        JsonElement jsonElement3 = null;
        while (true) {
            switch (iM552) {
                case 56450:
                    iM552 = (C0014.f3 / C0017.f10) ^ 1746851;
                    break;
                case 1746851:
                    if (C0017.m696() <= 0) {
                        iM552 = (C0015.f6 - C0017.f10) + 1752191;
                    } else if (C0016.f9 <= 0) {
                        iM552 = C0015.m552("ۣۢۨ");
                    } else {
                        str3 = "ۥۤ۠";
                        iM552 = C0014.m221(str3);
                    }
                    break;
                case 1748675:
                case 1751593:
                    if (C0015.f6 + (C0017.f10 - 2936) >= 0) {
                        C0014.m223();
                        str2 = "ۥۦۥ";
                        jsonElement = jsonElement3;
                        iM552 = C0013.m152(str2);
                        jsonElement3 = jsonElement;
                    } else {
                        iM552 = (C0014.f3 % C0017.f10) + 1749140;
                    }
                    break;
                case 1748739:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 30;
                        str3 = "ۣۨۢ";
                        iM552 = C0014.m221(str3);
                    } else {
                        iM552 = (C0013.f2 | C0017.f10) + 1748812;
                    }
                    break;
                case 1749703:
                    break;
                case 1750595:
                    iM552 = (C0016.f9 | C0014.f3) ^ 1750182;
                    break;
                case 1750750:
                    iM552 = (C0015.f6 - C0017.f10) + 1752191;
                    break;
                case 1750813:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۣۦۡ");
                        jsonElement3 = null;
                    } else {
                        str = "ۣۡۥ";
                        jsonElement3 = null;
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1752583:
                    str2 = "ۣۢۨ";
                    jsonElement = jsonElement2;
                    iM552 = C0013.m152(str2);
                    jsonElement3 = jsonElement;
                    break;
                case 1752609:
                    jsonElement2 = ((JsonObject) obj).get((String) obj2);
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        str = "ۣۡۡ";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = C0017.m657("ۥۣۥ");
                    }
                    break;
                default:
                    break;
            }
            return jsonElement3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x004c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۥۣۨ, reason: contains not printable characters */
    public static String m542() {
        String str;
        int iM152 = C0013.m152("ۣ۟۠");
        String str2 = null;
        String str3 = null;
        while (true) {
            switch (iM152) {
                case 56418:
                    iM152 = C0013.m152(C0013.f2 >= 0 ? "ۧۥۧ" : "ۦ۟ۢ");
                    str3 = null;
                    break;
                case 1747649:
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM152 = C0016.m643("ۥۦ۟");
                    } else {
                        iM152 = (C0016.f9 | C0015.f6) ^ (-1750017);
                    }
                    break;
                case 1747812:
                    str2 = p_0023.O_0001.f1345O_0019;
                    if (C0016.f9 - (C0013.f2 | 9240) <= 0) {
                        iM152 = C0017.m657("ۣ۠ۧ");
                    } else {
                        str = "ۣ۠ۧ";
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1748640:
                case 1754569:
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        iM152 = C0013.m152("ۨۢۨ");
                    } else {
                        iM152 = (C0015.f6 + C0017.f10) ^ 1750665;
                    }
                    break;
                case 1750532:
                    if (C0013.m114() > 0) {
                        iM152 = (C0013.f2 ^ (C0013.f2 * 5173)) <= 0 ? C0016.m643("ۣۥ") : (C0014.f3 ^ C0016.f9) + 1746907;
                    } else if (C0016.f9 <= 0) {
                        C0016.f9 = 45;
                        str = "ۤ۟ۦ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0015.f6 % C0017.f10) + 1755342;
                    }
                    break;
                case 1750570:
                    if (C0016.f9 % (C0013.f2 | (-1134)) <= 0) {
                        C0017.m696();
                        iM152 = C0013.m152("ۦ۟ۢ");
                        str3 = str2;
                    } else {
                        iM152 = (C0015.f6 | C0014.f3) + 1750956;
                        str3 = str2;
                    }
                    break;
                case 1750695:
                    break;
                case 1753417:
                    iM152 = (C0016.f9 % C0014.f3) + 1748198;
                    break;
                case 1753569:
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 45;
                        str = "ۤ۟ۦ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0015.f6 % C0017.f10) + 1755342;
                    }
                    break;
                case 1754567:
                    if ((C0013.f2 ^ (C0015.f6 % IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE)) <= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("۠۟۠");
                    }
                    break;
                default:
                    break;
            }
            return str3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۦ۠ۤ, reason: contains not printable characters */
    public static String m543() {
        String str;
        String str2;
        int iM152 = C0013.m152("ۢۡۡ");
        String str3 = null;
        String str4 = null;
        while (true) {
            switch (iM152) {
                case 1747648:
                    if (C0014.f3 % (C0015.f6 | (-5153)) != 0) {
                        C0014.f3 = 12;
                        iM152 = C0016.m643("ۣۡ۟");
                    } else {
                        iM152 = C0015.m552("ۣۦۨ");
                    }
                    break;
                case 1748706:
                    str2 = "۠۟۟";
                    iM152 = C0015.m552(str2);
                    break;
                case 1748733:
                    if ((C0014.f3 ^ (C0014.f3 % (-3856))) != 0) {
                        C0015.m553();
                        iM152 = C0014.m221("ۢۤۥ");
                        str4 = str3;
                    } else {
                        str2 = "ۧۧۤ";
                        str4 = str3;
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1749634:
                    if (C0017.m696() < 0) {
                        str2 = "۠۟۟";
                        iM152 = C0015.m552(str2);
                    } else if (C0014.f3 * (C0016.f9 + 2432) <= 0) {
                        C0016.m649();
                        iM152 = C0014.m221("ۦۧۡ");
                    } else {
                        str = "ۣۣ۠";
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1749731:
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 60;
                        str2 = "ۧۧ۟";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0016.f9 - C0017.f10) + 1750013;
                    }
                    break;
                case 1750656:
                    str3 = p_0023.O_0001.f1330O_0009;
                    iM152 = C0016.m643("ۣۡ۟");
                    break;
                case 1750757:
                    iM152 = (C0013.f2 ^ C0013.f2) ^ 1753664;
                    str4 = null;
                    break;
                case 1753511:
                case 1755555:
                    if ((C0015.f6 | (C0015.f6 / 9986)) >= 0) {
                        C0015.f6 = 39;
                        iM152 = C0017.m657("ۦۣۢ");
                    } else {
                        str2 = "ۧۧۤ";
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1753664:
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 88;
                        str = "ۢۡۡ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0013.f2 + C0016.f9) ^ 1753495;
                    }
                    break;
                case 1754628:
                    break;
                default:
                    break;
            }
            return str4;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۦۦ۟, reason: contains not printable characters */
    public static p_0038.O_0001 m544(Object obj, Object obj2) {
        String str;
        p_0038.O_0001 o_0001 = null;
        p_0038.O_0001 o_00012 = null;
        int iM552 = C0015.m552("ۣ۟ۦ");
        while (true) {
            switch (iM552) {
                case 56351:
                case 1747749:
                    iM552 = C0016.m649() >= 0 ? C0015.m552("۟۟ۥ") : C0014.m221("ۦ۠ۦ");
                    break;
                case 1747841:
                    o_00012 = o_0001;
                    iM552 = (C0013.f2 - C0017.f10) + 1754667;
                    break;
                case 1748797:
                    if ((C0017.f10 ^ (C0014.f3 | 5570)) <= 0) {
                        str = "ۢۤۢ";
                        iM552 = C0013.m152(str);
                    } else {
                        iM552 = (C0017.f10 | C0015.f6) + 1750541;
                    }
                    break;
                case 1750538:
                    if (C0013.m114() < 0) {
                        iM552 = (C0017.f10 | C0017.f10) + 1750859;
                    } else {
                        str = "ۥۡۧ";
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1751680:
                    if (C0014.f3 + C0014.f3 + 7847 <= 0) {
                    }
                    iM552 = C0013.m152("ۧ۠ۡ");
                    break;
                case 1752523:
                    p_0038.O_0001 o_0001O_0021 = ((p_0038.O_0001) obj).O_0021((O_0017) obj2);
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۡۥۡ");
                        o_0001 = o_0001O_0021;
                    } else {
                        iM552 = C0016.m643("۠ۥۦ");
                        o_0001 = o_0001O_0021;
                    }
                    break;
                case 1752583:
                    iM552 = (C0017.f10 | C0017.f10) + 1750859;
                    break;
                case 1753452:
                    break;
                case 1754408:
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                    }
                    o_00012 = null;
                    iM552 = C0014.m221("ۧ۠ۢ");
                    break;
                case 1754409:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۤۥۡ");
                    } else {
                        iM552 = (C0015.f6 + C0015.f6) ^ (-1748265);
                    }
                    break;
                default:
                    break;
            }
            return o_00012;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۧ۠۠ۤ, reason: not valid java name and contains not printable characters */
    public static Object m545(Object obj) {
        String str;
        String str2;
        Object obj2 = null;
        Object obj3 = null;
        int iM552 = C0015.m552("ۧ۟۠");
        while (true) {
            switch (iM552) {
                case 56443:
                    if ((C0014.f3 | (C0016.f9 / 7127)) <= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۦۤۡ");
                    } else {
                        iM552 = C0016.m643("ۣۤ۠");
                    }
                    break;
                case 1746718:
                case 1753609:
                    str = (C0015.f6 | (C0017.f10 / (-8197))) >= 0 ? "ۧۧۧ" : "ۣۢۦ";
                    iM552 = C0014.m221(str);
                    break;
                case 1749701:
                    break;
                case 1750687:
                    if (C0013.f2 % (C0016.f9 | 7285) >= 0) {
                        C0013.m114();
                        str2 = "ۥ۠ۥ";
                    } else {
                        str2 = "ۣۤ۠";
                    }
                    obj3 = null;
                    iM552 = C0017.m657(str2);
                    break;
                case 1751617:
                    iM552 = (C0013.f2 % C0017.f10) + 1747112;
                    break;
                case 1752490:
                    iM552 = C0015.f6 + C0014.f3 + 1754588;
                    break;
                case 1753571:
                    obj3 = obj2;
                    iM552 = C0017.m657("ۣۢۦ");
                    break;
                case 1754376:
                    if (C0017.m696() >= 0) {
                        iM552 = C0014.m221("ۨۢۨ");
                    } else if (C0016.m649() >= 0) {
                        iM552 = C0017.m657("ۧۥۢ");
                    } else {
                        str = "ۤ۟";
                        iM552 = C0014.m221(str);
                    }
                    break;
                case 1755438:
                    Object obj4 = ((p_0080.O_0010) obj).f2103O_0002;
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۤ۟");
                        obj2 = obj4;
                    } else {
                        iM552 = 1753571 ^ (C0014.f3 / C0017.f10);
                        obj2 = obj4;
                    }
                    break;
                case 1755617:
                    if (C0016.m649() >= 0) {
                        iM552 = C0017.m657("ۧۥۢ");
                    } else {
                        str = "ۤ۟";
                        iM552 = C0014.m221(str);
                    }
                    break;
                default:
                    break;
            }
            return obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧ۠ۢۧ, reason: not valid java name and contains not printable characters */
    public static O_0015 m546(Object obj, Object obj2) {
        int iM221 = C0014.m221("ۣۡ۠");
        O_0015 o_0015O_0051 = null;
        O_0015 o_0015 = null;
        while (true) {
            switch (iM221) {
                case 1746815:
                    iM221 = C0016.f9 * (C0014.f3 + 1446) <= 0 ? C0015.m552("ۨۨ۟") : (C0017.f10 * C0015.f6) + 2386813;
                    break;
                case 1747873:
                case 1748828:
                    iM221 = (C0017.f10 | C0015.f6) + 1751713;
                    break;
                case 1748644:
                    if (C0013.m114() > 0) {
                        if (C0017.f10 * (C0014.f3 - 3625) >= 0) {
                            C0017.f10 = 92;
                            iM221 = C0015.m552("ۣۡ۠");
                        } else {
                            iM221 = (C0014.f3 - C0013.f2) + 1750541;
                        }
                    } else if (C0015.m553() >= 0) {
                        C0013.m114();
                        iM221 = C0014.m221("ۡۨۡ");
                    } else {
                        iM221 = (C0014.f3 * C0014.f3) ^ 1995094;
                    }
                    break;
                case 1748733:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 76;
                        iM221 = C0017.m657("ۡۦۡ");
                    } else {
                        iM221 = (C0016.f9 / C0017.f10) ^ 1747873;
                    }
                    break;
                case 1750538:
                    iM221 = 1748807 ^ (C0016.f9 % C0017.f10);
                    o_0015 = null;
                    break;
                case 1750752:
                    if (C0017.f10 / (C0017.f10 | 2341) != 0) {
                        C0017.f10 = 1;
                        iM221 = C0017.m657("ۨۥ");
                    } else {
                        iM221 = C0014.m221("ۣۡ۠");
                    }
                    break;
                case 1751498:
                    o_0015O_0051 = ((O_0015) obj).O_0051(obj2);
                    break;
                case 1751710:
                    break;
                case 1754623:
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        iM221 = C0014.m221("ۡۨۡ");
                    } else {
                        iM221 = (C0014.f3 * C0014.f3) ^ 1995094;
                    }
                    break;
                case 1755615:
                    iM221 = 1751710 ^ (C0016.f9 / C0015.f6);
                    o_0015 = o_0015O_0051;
                    break;
                default:
                    break;
            }
            return o_0015;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۤۧۥ, reason: not valid java name and contains not printable characters */
    public static String[] m547() {
        int iM552 = C0015.m552("ۣۡۡ");
        String[] strArr = null;
        String[] strArr2 = null;
        while (true) {
            switch (iM552) {
                case 56512:
                case 1752707:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 62;
                        iM552 = C0015.m552("ۦۦ۟");
                    } else {
                        iM552 = C0014.m221("ۦۤۨ");
                    }
                    break;
                case 1746879:
                    strArr2 = null;
                    iM552 = C0014.m221("ۣۥ۟");
                    break;
                case 1748649:
                    strArr = p_0023.O_0001.f1338O_0011;
                    iM552 = (C0013.f2 - C0016.f9) + 1749728;
                    break;
                case 1748675:
                    if (C0014.m223() <= 0) {
                        iM552 = (C0014.f3 ^ C0015.f6) ^ (-1754258);
                    } else if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۡۡ");
                    } else {
                        iM552 = C0013.m152("ۡ۠ۨ");
                    }
                    break;
                case 1748892:
                    if (C0017.f10 * (C0014.f3 % 6412) <= 0) {
                        C0014.f3 = 70;
                        iM552 = C0017.m657("۟ۥۥ");
                        strArr2 = strArr;
                    } else {
                        iM552 = 1753577 + (C0015.f6 / C0013.f2);
                        strArr2 = strArr;
                    }
                    break;
                case 1749574:
                    iM552 = (C0014.f3 ^ C0015.f6) ^ (-1754258);
                    break;
                case 1750537:
                    if (C0013.f2 + (C0014.f3 | 6446) <= 0) {
                        C0014.m223();
                        iM552 = C0015.m552("ۤۢ۠");
                    } else {
                        iM552 = C0017.f10 + C0017.f10 + 1747033;
                    }
                    break;
                case 1750717:
                    if (C0014.f3 - (C0013.f2 % (-2327)) <= 0) {
                        C0014.m223();
                        iM552 = C0013.m152("ۡ۠ۨ");
                    } else {
                        iM552 = (C0016.f9 % C0013.f2) + 56464;
                    }
                    break;
                case 1753578:
                    break;
                case 1754532:
                    if (C0016.f9 * (C0014.f3 ^ 7368) <= 0) {
                        C0016.f9 = 8;
                        iM552 = C0014.m221("ۣۥ۟");
                    } else {
                        iM552 = (C0017.f10 / C0016.f9) + 1746878;
                    }
                    break;
                default:
                    break;
            }
            return strArr2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۦۣۣ, reason: not valid java name and contains not printable characters */
    public static p_0080.O_0010 m548() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۢۥۤ");
        p_0080.O_0010 o_0010 = null;
        p_0080.O_0010 o_00102 = null;
        while (true) {
            switch (iM643) {
                case 56420:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("ۨۡۨ");
                    } else {
                        str2 = "ۣۧۡ";
                        iM643 = C0014.m221(str2);
                    }
                    break;
                case 1746971:
                    iM643 = (C0013.f2 + C0015.f6) ^ (-1756606);
                    break;
                case 1749701:
                case 1750781:
                    if (C0013.f2 * (C0015.f6 + 1348) >= 0) {
                        C0014.m223();
                        str = "ۤۨۤ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0015.f6 / C0016.f9) + 1751497;
                    }
                    break;
                case 1749761:
                    if (C0015.m553() > 0) {
                        iM643 = (C0013.f2 + C0015.f6) ^ (-1756606);
                    } else if (C0013.f2 >= 0) {
                        C0017.f10 = 64;
                        str2 = "۟ۨۤ";
                        iM643 = C0014.m221(str2);
                    } else {
                        iM643 = C0016.m643("ۨۤ۟");
                    }
                    break;
                case 1749826:
                    iM643 = C0016.m643("ۢۥۤ");
                    break;
                case 1751492:
                    iM643 = (C0013.f2 + C0016.f9) ^ 56404;
                    o_00102 = null;
                    break;
                case 1751496:
                    break;
                case 1755407:
                    str = "ۣۤ۟";
                    o_00102 = o_0010;
                    iM643 = C0017.m657(str);
                    break;
                case 1755437:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 86;
                        str3 = "ۢۧۧ";
                    } else {
                        str3 = "ۤ۟۟";
                    }
                    iM643 = C0015.m552(str3);
                    break;
                case 1755491:
                    o_0010 = p_0080.O_0010.f2101O_0003;
                    iM643 = C0017.f10 <= 0 ? C0015.m552("ۨۤ۟") : (C0015.f6 % C0016.f9) ^ (-1755204);
                    break;
                default:
                    break;
            }
            return o_00102;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۨ۠, reason: not valid java name and contains not printable characters */
    public static SQLiteDatabase m549(Object obj) {
        String str;
        String str2;
        int iM552 = C0015.m552("ۣ۟ۦ");
        SQLiteDatabase writableDatabase = null;
        SQLiteDatabase sQLiteDatabase = null;
        while (true) {
            switch (iM552) {
                case 1746843:
                    iM552 = C0013.f2 * (C0014.f3 * (-8518)) <= 0 ? C0017.m657("ۧۨۧ") : (C0016.f9 / C0014.f3) + 1747812;
                    break;
                case 1746880:
                    if ((C0013.f2 | (C0014.f3 ^ 4709)) >= 0) {
                        C0013.f2 = 20;
                        str2 = "ۨ۠ۦ";
                        iM552 = C0013.m152(str2);
                    } else {
                        iM552 = (C0016.f9 * C0013.f2) ^ (-1580618);
                    }
                    break;
                case 1747680:
                    if (C0017.f10 % (C0015.f6 * (-8156)) <= 0) {
                        C0013.f2 = 72;
                        iM552 = C0013.m152("ۥ۟ۡ");
                        sQLiteDatabase = writableDatabase;
                    } else {
                        str2 = "ۧ۠ۡ";
                        sQLiteDatabase = writableDatabase;
                        iM552 = C0013.m152(str2);
                    }
                    break;
                case 1747812:
                    if ((C0016.f9 ^ (C0014.f3 ^ 7800)) <= 0) {
                        str = "ۣ۟ۦ";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = C0014.m221("ۥ۟ۡ");
                    }
                    break;
                case 1747838:
                    writableDatabase = ((O_0008) obj).getWritableDatabase();
                    if (C0017.f10 + (C0016.f9 / (-24)) <= 0) {
                        C0017.f10 = 59;
                        iM552 = C0015.m552("ۡۧۨ");
                    } else {
                        str = "۠۠۠";
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1748866:
                case 1750600:
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        iM552 = C0014.m221("۟ۦۡ");
                    } else {
                        iM552 = C0014.m221("ۧ۠ۡ");
                    }
                    break;
                case 1749641:
                    iM552 = (C0017.f10 ^ (C0015.f6 + (-928))) >= 0 ? C0017.m657("۠ۥۣ") : (C0016.f9 - C0014.f3) + 1750721;
                    break;
                case 1750538:
                    if (C0014.m223() > 0) {
                        if (C0013.m114() <= 0) {
                            C0017.m696();
                            iM552 = C0015.m552("۠۠۠");
                        } else {
                            iM552 = (C0016.f9 ^ C0014.f3) ^ 1747191;
                        }
                    } else if (C0013.f2 * (C0014.f3 * (-8518)) <= 0) {
                    }
                    break;
                case 1752455:
                    iM552 = (C0013.f2 - C0014.f3) + 1750598;
                    sQLiteDatabase = null;
                    break;
                case 1754408:
                    break;
                default:
                    break;
            }
            return sQLiteDatabase;
        }
    }

    @Override // com.github.tvbox.osc.base.O_0001
    public final int O_0010() {
        return R.layout.activity_login;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x007b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O_0014() {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        String[] strArr;
        String str5;
        String strM697 = null;
        String[] strArr2 = null;
        String strM239 = null;
        int i2 = 0;
        int iM657 = C0017.m657("ۣۢۤ");
        int i3 = 0;
        while (true) {
            switch (iM657) {
                case 56421:
                    iM657 = C0015.m553() >= 0 ? C0013.m152("ۢۢ۠") : (C0013.f2 / C0014.f3) ^ 1752581;
                    break;
                case 56541:
                    i2 = i3 + 1;
                    iM657 = C0015.m553() >= 0 ? C0015.m552("۠۟ۢ") : C0014.m221("ۣۡ۠");
                    break;
                case 1746695:
                    if (i3 >= 2) {
                        iM657 = (C0014.f3 ^ C0016.f9) + 1751617;
                    } else if (C0016.f9 <= 0) {
                        iM657 = C0015.m552("ۣۨ");
                    } else {
                        str3 = "ۢۦ۟";
                        i = i3;
                        iM657 = C0014.m221(str3);
                        i3 = i;
                    }
                    break;
                case 1747651:
                case 1755587:
                    if (C0016.f9 * (C0016.f9 - 5693) >= 0) {
                        C0016.m649();
                        str = "ۥۦۥ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = C0013.m152("۟۟ۧ");
                    }
                    break;
                case 1747901:
                    break;
                case 1748609:
                    strArr2[0] = strM697;
                    iM657 = (C0016.f9 - C0016.f9) ^ 1749664;
                    break;
                case 1749577:
                    m516(this);
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        str2 = "ۢۥۧ";
                        iM657 = C0016.m643(str2);
                    } else {
                        iM657 = (C0015.f6 | C0013.f2) + 1748158;
                    }
                    break;
                case 1749664:
                    strArr2[1] = strM239;
                    if (C0017.m696() <= 0) {
                        iM657 = C0013.m152("ۦۥۨ");
                    } else {
                        str2 = "ۦۣ۟";
                        iM657 = C0016.m643(str2);
                    }
                    break;
                case 1749699:
                    if (C0014.m200() < 23) {
                        str = "ۢ۟ۦ";
                        iM657 = C0016.m643(str);
                    } else if (C0017.f10 * (C0016.f9 + 8761) <= 0) {
                        C0014.f3 = 2;
                    } else {
                        iM657 = C0016.m643("ۦۥۨ");
                    }
                    break;
                case 1749764:
                case 1750816:
                case 1752581:
                    iM657 = (C0014.f3 * C0015.f6) + 2184226;
                    break;
                case 1749787:
                    if (C0013.m149(this, strArr2[i3]) == 0) {
                        iM657 = (C0016.f9 ^ (C0014.f3 | (-897))) >= 0 ? C0014.m221("ۨۤ۠") : (C0016.f9 - C0014.f3) ^ (-56486);
                    } else if (C0016.f9 * (C0013.f2 | (-782)) < 0) {
                        str4 = "ۦۥۧ";
                        strArr = strArr2;
                        strArr2 = strArr;
                        iM657 = C0015.m552(str4);
                    } else {
                        str5 = "ۢۦ۟";
                        iM657 = C0015.m552(str5);
                    }
                    break;
                case 1750594:
                    if (C0016.f9 + (C0017.f10 / (-7912)) <= 0) {
                        iM657 = C0015.m552("ۣۤۢ");
                        i3 = i2;
                    } else {
                        iM657 = (C0013.f2 * C0014.f3) + 1973446;
                        i3 = i2;
                    }
                    break;
                case 1750690:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 56;
                        str3 = "ۢ۟ۦ";
                        i = 0;
                        iM657 = C0014.m221(str3);
                        i3 = i;
                    } else {
                        iM657 = (C0016.f9 / C0016.f9) ^ 1746694;
                        i3 = 0;
                    }
                    break;
                case 1750724:
                    if ((C0016.f9 ^ (C0014.f3 | (-897))) >= 0) {
                    }
                    break;
                case 1751589:
                    iM657 = (C0014.f3 ^ C0016.f9) + 1751617;
                    break;
                case 1751591:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        iM657 = C0016.m643("ۥۢۧ");
                    } else {
                        iM657 = (C0013.f2 / C0015.f6) ^ 1750816;
                    }
                    break;
                case 1751624:
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM657 = C0014.m221("ۥۡۦ");
                    } else {
                        str3 = "ۨۧۢ";
                        i = i3;
                        iM657 = C0014.m221(str3);
                        i3 = i;
                    }
                    break;
                case 1752522:
                    m516(this);
                    str = "ۤۢۥ";
                    iM657 = C0016.m643(str);
                    break;
                case 1752554:
                    iM657 = (C0015.f6 ^ C0016.f9) + 1750400;
                    break;
                case 1753418:
                    str2 = "ۣۣۤ";
                    iM657 = C0016.m643(str2);
                    break;
                case 1753538:
                    str = "ۢ۟ۦ";
                    iM657 = C0016.m643(str);
                    break;
                case 1753541:
                    strM239 = C0014.m239(m501(), 72, 41, 546);
                    iM657 = C0014.m221("ۧ۠۟");
                    break;
                case 1753608:
                    m504(this, strArr2);
                    str5 = "ۣۨ";
                    iM657 = C0015.m552(str5);
                    break;
                case 1753609:
                    strM697 = C0017.m697(m501(), 32, 40, 2701);
                    iM657 = (C0017.f10 % C0013.f2) + 1753508;
                    break;
                case 1754406:
                    strArr = new String[2];
                    if (C0013.m114() <= 0) {
                        str4 = "ۣۥۦ";
                        strArr2 = strArr;
                        iM657 = C0015.m552(str4);
                    } else {
                        strArr2 = strArr;
                        iM657 = 1748608 + (C0016.f9 / C0016.f9);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        String str;
        String str2;
        int iM643 = C0016.m643("ۤۡۥ");
        while (true) {
            switch (iM643) {
                case 56357:
                    C0017.m690(C0016.m635(this), C0014.m273(this));
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 67;
                        str = "ۣۧۧ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0017.f10 + C0014.f3) ^ 1752054;
                    }
                    break;
                case 1746756:
                    iM643 = (C0013.f2 / C0013.f2) + 1751559;
                    break;
                case 1750540:
                    C0013.m154(this, 0, R.anim.activity_out_style);
                    str2 = "ۥۡۧ";
                    iM643 = C0013.m152(str2);
                    break;
                case 1751494:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 80;
                        iM643 = C0015.m552("ۥۤۨ");
                    } else {
                        iM643 = (C0015.f6 ^ C0017.f10) ^ (-1754673);
                    }
                    break;
                case 1751560:
                    if (C0013.m109(message) == 22) {
                        if (C0016.m649() >= 0) {
                            C0013.m114();
                            iM643 = C0016.m643("ۤ۟ۡ");
                        } else {
                            str = "ۡۦ";
                            iM643 = C0014.m221(str);
                        }
                    } else if (C0015.m553() >= 0) {
                        C0014.f3 = 80;
                        iM643 = C0015.m552("ۥۤۨ");
                    } else {
                        iM643 = (C0015.f6 ^ C0017.f10) ^ (-1754673);
                    }
                    break;
                case 1752523:
                    C0017.m677(this);
                    iM643 = (C0015.f6 % C0017.f10) + 1755402;
                    break;
                case 1752734:
                    C0017.m715(this, new Intent(this, (Class<?>) LivePlayActivity.class));
                    if ((C0017.f10 ^ (C0017.f10 * (-8988))) < 0) {
                        str = "ۣ۟ۨ";
                        iM643 = C0014.m221(str);
                    } else {
                        C0016.m649();
                        str2 = "ۤۡۥ";
                        iM643 = C0013.m152(str2);
                    }
                    break;
                case 1754627:
                    break;
                default:
                    break;
            }
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:310:0x070d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x07b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x0711 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0138  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x002e. Please report as an issue. */
    @Override // com.github.tvbox.osc.base.O_0001
    public final void init() {
        String strM239;
        String str;
        String str2;
        O_0015 o_0015;
        String strM615;
        Pattern patternM661;
        O_0022 o_0022M530;
        String str3;
        String str4;
        Point pointM510;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String strM633;
        String str12;
        String str13;
        String str14;
        String str15;
        Exception exc;
        String str16;
        String str17;
        String str18;
        int i;
        String str19;
        String str20 = null;
        Point point = null;
        int i2 = 0;
        int i3 = 0;
        StringBuilder sb = null;
        StringBuilder sb2 = null;
        Drawable drawableM618 = null;
        RelativeLayout relativeLayoutM204 = null;
        String strM627 = null;
        String str21 = null;
        boolean zM594 = false;
        String str22 = null;
        Pattern pattern = null;
        String str23 = null;
        String str24 = null;
        O_0022 o_0022 = null;
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = null;
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = null;
        O_0006 o_0006 = null;
        Exception exc2 = null;
        int iM152 = C0013.m152("ۣ۠ۧ");
        String strM592 = null;
        p_0080.O_0010 o_0010 = null;
        String str25 = null;
        while (true) {
            switch (iM152) {
                case 56320:
                    if (C0017.f10 <= 0) {
                        str10 = "ۣۣۥ";
                        iM152 = C0013.m152(str10);
                    } else {
                        iM152 = (C0014.f3 ^ C0015.f6) ^ (-1754935);
                    }
                    break;
                case 56506:
                    if (drawableM618 == null) {
                        str4 = "ۧ۟ۡ";
                        iM152 = C0016.m643(str4);
                    } else if (C0017.f10 / (C0013.f2 - 4759) != 0) {
                        iM152 = C0017.m657("۠۟ۤ");
                    } else {
                        str5 = "۠ۡۢ";
                        pointM510 = point;
                        point = pointM510;
                        iM152 = C0017.m657(str5);
                    }
                    break;
                case 56514:
                    strM633 = C0016.m633(C0013.m177());
                    if (C0016.m567(C0014.m240(pattern, strM633)) && !C0016.m584(strM633)) {
                        C0014.m217(C0014.m253(this), true);
                        if (C0014.f3 % (C0016.f9 - 2001) <= 0) {
                            C0014.f3 = 88;
                            str23 = strM633;
                            iM152 = C0015.m552("ۨ۟ۡ");
                        } else {
                            str23 = strM633;
                            iM152 = C0014.f3 + C0016.f9 + 1754586;
                        }
                    } else if (C0013.m114() <= 0) {
                        str11 = "۟ۥۦ";
                        str23 = strM633;
                        iM152 = C0014.m221(str11);
                    } else {
                        str23 = strM633;
                        iM152 = (C0016.f9 ^ C0016.f9) ^ 1748703;
                    }
                    break;
                case 56571:
                    str12 = "ۡۦۨ";
                    strM239 = str20;
                    str20 = strM239;
                    iM152 = C0013.m152(str12);
                    break;
                case 1746752:
                case 1746846:
                    if (C0013.m114() <= 0) {
                        str5 = "ۡۧۥ";
                        pointM510 = point;
                        point = pointM510;
                        iM152 = C0017.m657(str5);
                    } else {
                        iM152 = (C0016.f9 | C0013.f2) + 1748894;
                    }
                    break;
                case 1746906:
                    iM152 = (C0015.f6 ^ (C0014.f3 + 9629)) >= 0 ? C0016.m643("ۢۡۤ") : (C0014.f3 | C0014.f3) + 1754063;
                    break;
                case 1746912:
                    strM239 = str20;
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 94;
                        str12 = "۠ۢ۟";
                    } else {
                        str12 = "ۥۨۢ";
                    }
                    str20 = strM239;
                    iM152 = C0013.m152(str12);
                    break;
                case 1746966:
                    C0017.m716(sb2, str25);
                    if (C0014.f3 - (C0015.f6 / (-7796)) <= 0) {
                        C0014.m223();
                        iM152 = C0013.m152("ۧ۟ۥ");
                    } else {
                        iM152 = C0016.m643("ۦۨۤ");
                    }
                    break;
                case 1747649:
                case 1748865:
                    str11 = "ۦۨۥ";
                    strM633 = str23;
                    str23 = strM633;
                    iM152 = C0014.m221(str11);
                    break;
                case 1747651:
                    strM627 = C0016.m627(m501(), TbsListener.ErrorCode.STARTDOWNLOAD_API_LEVEL_BELOW_FROYO, 13, 910);
                    if (C0013.f2 * (C0014.f3 / (-6618)) != 0) {
                        str19 = "ۣۢۢ";
                        iM152 = C0017.m657(str19);
                    } else {
                        iM152 = (C0015.f6 * C0014.f3) ^ (-1841671);
                    }
                    break;
                case 1747653:
                    p_0023.O_0022.f1438O_0005 = i3;
                    p_0023.O_0022.f1437O_0006 = i3 / m507();
                    f3027O_0010 = C0013.m104(new SimpleDateFormat(C0014.m239(m501(), 118, 14, 2108), C0016.m593()), new Date());
                    this.f3032O_0009 = (RelativeLayout) C0013.m105(this, R.id.loginBackground);
                    if (C0013.m114() <= 0) {
                        iM152 = C0013.m152("۟ۦۧ");
                    } else {
                        str14 = "ۦ۠۠";
                        iM152 = C0016.m643(str14);
                    }
                    break;
                case 1747713:
                    C0017.m666(relativeLayoutM204, drawableM618);
                    iM152 = (C0016.f9 * C0017.f10) + 1387905;
                    break;
                case 1747743:
                case 1752585:
                    if ((C0013.f2 ^ (C0016.f9 / (-6259))) >= 0) {
                        C0013.m114();
                        iM152 = C0017.m657("ۣ۠");
                    } else {
                        str9 = "ۣۢۢ";
                        iM152 = C0015.m552(str9);
                    }
                    break;
                case 1747811:
                    iM152 = (C0014.f3 * C0013.f2) ^ (-1682230);
                    break;
                case 1747865:
                    if (C0016.f9 <= 0) {
                        str14 = "ۧۨۢ";
                        iM152 = C0016.m643(str14);
                    } else {
                        iM152 = (C0013.f2 - C0015.f6) ^ 1750654;
                    }
                    break;
                case 1747872:
                    Display displayM208 = C0014.m208(C0016.m588(this));
                    pointM510 = m510();
                    C0014.m224(displayM208, pointM510);
                    int iM122 = C0013.m122(pointM510);
                    if (C0017.f10 > 0) {
                        str5 = "ۡۡۢ";
                        i2 = iM122;
                        point = pointM510;
                        iM152 = C0017.m657(str5);
                    } else {
                        C0015.m553();
                        i2 = iM122;
                        str15 = "ۦ۠";
                        exc = exc2;
                        point = pointM510;
                        exc2 = exc;
                        iM152 = C0013.m152(str15);
                    }
                    break;
                case 1747902:
                    p_0080.O_0010.f2101O_0003 = o_0010;
                    str12 = "ۧۧۢ";
                    strM239 = str20;
                    str20 = strM239;
                    iM152 = C0013.m152(str12);
                    break;
                case 1748643:
                case 1751498:
                    str4 = "ۧ۟ۡ";
                    iM152 = C0016.m643(str4);
                    break;
                case 1748674:
                    int iM631 = C0016.m631(point);
                    p_0023.O_0022.f1436O_0003 = iM631;
                    p_0023.O_0022.f1435O_0002 = i2 / 55;
                    i = (int) (((double) iM631) * 0.9d);
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        i3 = i;
                        iM152 = C0015.m552("ۣۦۤ");
                    } else {
                        str18 = "۠۟ۤ";
                        i3 = i;
                        iM152 = C0015.m552(str18);
                    }
                    break;
                case 1748703:
                    C0013.m131(C0014.m211(this), str21);
                    if (!zM594) {
                        iM152 = (C0014.f3 * C0013.f2) ^ (-1682230);
                    } else {
                        C0013.m107(C0014.m211(this), 8);
                        C0013.m107(C0014.m253(this), 8);
                        str13 = "ۣۥۥ";
                        iM152 = C0017.m657(str13);
                    }
                    break;
                case 1748734:
                    if (C0016.f9 * C0017.f10 * 3395 > 0) {
                        str10 = "۠۟ۢ";
                        iM152 = C0013.m152(str10);
                    } else {
                        str9 = "ۦۧۦ";
                        iM152 = C0015.m552(str9);
                    }
                    break;
                case 1748770:
                case 1750815:
                case 1751687:
                    if ((C0014.f3 | (C0016.f9 % (-8053))) <= 0) {
                        C0014.m223();
                        iM152 = C0013.m152("ۦ۠ۥ");
                    } else {
                        iM152 = (C0014.f3 - C0015.f6) + 1752107;
                    }
                    break;
                case 1748835:
                    o_0022M530 = m530(this);
                    str16 = "ۥۤ۠";
                    str17 = str24;
                    o_0022 = o_0022M530;
                    str24 = str17;
                    iM152 = C0015.m552(str16);
                    break;
                case 1748892:
                    m487();
                    strM592 = C0016.m592(C0013.m177());
                    iM152 = C0016.f9 + C0013.f2 + 1749529;
                    break;
                case 1749575:
                    iM152 = (C0015.f6 % C0015.f6) + 1749763;
                    break;
                case 1749577:
                    String strM531 = m531(new StringBuilder(), m491(), str20);
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 87;
                        str24 = strM531;
                        iM152 = C0017.m657("ۨۧۦ");
                    } else {
                        str16 = "ۡۦۨ";
                        str17 = strM531;
                        str24 = str17;
                        iM152 = C0015.m552(str16);
                    }
                    break;
                case 1749602:
                    if (C0013.f2 + C0014.f3 + 2685 > 0) {
                        str = "ۣۢۢ";
                        str21 = strM627;
                        iM152 = C0015.m552(str);
                    } else {
                        C0016.m649();
                        str7 = "۟ۦۡ";
                        str21 = strM627;
                        iM152 = C0016.m643(str7);
                    }
                    break;
                case 1749668:
                    patternM661 = pattern;
                    strM615 = str22;
                    pattern = patternM661;
                    str22 = strM615;
                    iM152 = C0014.m221("ۦۨ");
                    break;
                case 1749697:
                    zM594 = C0016.m594(C0013.m177());
                    strM615 = C0016.m615(C0013.m177());
                    patternM661 = C0017.m661();
                    if (!C0016.m567(C0014.m240(patternM661, strM615))) {
                        pattern = patternM661;
                        str22 = strM615;
                        iM152 = C0014.m221("ۦۨ");
                    } else if (C0014.f3 <= 0) {
                        pattern = patternM661;
                        str22 = strM615;
                        iM152 = C0017.m657("ۦۨۥ");
                    } else {
                        pattern = patternM661;
                        str22 = strM615;
                        iM152 = (C0014.f3 - C0014.f3) + 1750753;
                    }
                    break;
                case 1749763:
                    if (C0015.f6 - (C0016.f9 + 5317) >= 0) {
                        C0016.f9 = 13;
                        iM152 = C0013.m152("ۢۢۤ");
                    } else {
                        iM152 = C0014.f3 + C0014.f3 + 1749689;
                    }
                    break;
                case 1749849:
                    if (relativeLayoutM204 == null) {
                        str4 = "ۧ۟ۡ";
                        iM152 = C0016.m643(str4);
                    } else if ((C0015.f6 ^ (C0017.f10 + 3958)) < 0) {
                        pointM510 = point;
                        str15 = "ۦ۠";
                        exc = exc2;
                        point = pointM510;
                        exc2 = exc;
                        iM152 = C0013.m152(str15);
                    } else {
                        C0014.f3 = 1;
                        str3 = "۠۠";
                        iM152 = C0017.m657(str3);
                    }
                    break;
                case 1750570:
                    strM239 = C0014.m239(m501(), 113, 5, 1518);
                    if (!C0014.m206(this)) {
                        C0017.m677(this);
                        if (C0014.f3 + (C0014.f3 ^ 5871) > 0) {
                            str = "ۧۢۦ";
                            str20 = strM239;
                            iM152 = C0015.m552(str);
                        } else {
                            str2 = "ۦ۠۟";
                            str20 = strM239;
                            o_0015 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
                            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015;
                            iM152 = C0017.m657(str2);
                        }
                    } else {
                        if (C0013.f2 >= 0) {
                            C0014.f3 = 94;
                            str12 = "۠ۢ۟";
                        } else {
                            str12 = "ۥۨۢ";
                        }
                        str20 = strM239;
                        iM152 = C0013.m152(str12);
                    }
                    break;
                case 1750629:
                    C0016.m579(C0014.m211(this), C0017.m723(str22));
                    if ((C0015.f6 ^ (C0013.f2 / (-3578))) >= 0) {
                        C0016.f9 = 2;
                        iM152 = C0013.m152("ۣۥۥ");
                    } else {
                        iM152 = (C0016.f9 * C0017.f10) ^ 349504;
                    }
                    break;
                case 1750723:
                    iM152 = (C0013.f2 / C0016.f9) + 1746846;
                    break;
                case 1750753:
                    if (C0016.m584(str22)) {
                        patternM661 = pattern;
                        strM615 = str22;
                        pattern = patternM661;
                        str22 = strM615;
                        iM152 = C0014.m221("ۦۨ");
                    } else {
                        iM152 = C0014.m221("ۣۢۤ");
                    }
                    break;
                case 1750787:
                    str19 = "ۤ۟ۥ";
                    iM152 = C0017.m657(str19);
                    break;
                case 1752551:
                    C0017.m716(sb, m491());
                    if (C0014.f3 > 0) {
                        iM152 = C0013.m152("ۧ۟ۥ");
                    } else {
                        C0014.f3 = 18;
                        str6 = "ۥۣۤ";
                        iM152 = C0015.m552(str6);
                    }
                    break;
                case 1752582:
                    this.f3030O_0006 = (ProgressBar) C0013.m105(this, R.id.loadingProgress);
                    if (C0013.f2 - (C0014.f3 / (-5719)) >= 0) {
                        C0014.f3 = 0;
                        iM152 = C0016.m643("ۥۢۤ");
                    } else {
                        str8 = "ۣۧۧ";
                        iM152 = C0017.m657(str8);
                    }
                    break;
                case 1752609:
                    C0013.m182(o_0022);
                    o_0015 = new O_0015(m528(o_0022), o_0022, Bitmap.class, m500(o_0022));
                    if (C0013.f2 % (C0015.f6 | 642) >= 0) {
                        C0015.f6 = 67;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015;
                        iM152 = C0016.m643("ۡۢ۠");
                    } else {
                        str2 = "ۦۥۧ";
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015;
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1752615:
                    if (C0016.f9 / (C0013.f2 ^ (-3945)) != 0) {
                        str4 = "ۥۥ۠";
                        iM152 = C0016.m643(str4);
                    } else {
                        iM152 = (C0014.f3 % C0017.f10) ^ 1750041;
                    }
                    break;
                case 1752646:
                    try {
                        relativeLayoutM204 = C0014.m204(this);
                        iM152 = (C0014.f3 * C0015.f6) + 2186174;
                    } catch (Exception e) {
                        m533(e, new StringBuilder(C0016.m627(m501(), 141, 9, 2634)), 2);
                        iM152 = C0016.f9 <= 0 ? C0017.m657("ۡۡۢ") : C0017.m657("ۡ۠ۢ");
                    }
                    break;
                case 1752735:
                    if (m548() == null) {
                        p_0080.O_0010 o_00102 = new p_0080.O_0010(7, false);
                        o_00102.f2103O_0002 = new MutableLiveData();
                        o_0010 = o_00102;
                        iM152 = (C0015.f6 + C0013.f2) ^ (-1748783);
                    } else if ((C0015.f6 ^ (C0014.f3 + 9629)) >= 0) {
                    }
                    break;
                case 1753445:
                case 1754475:
                    break;
                case 1753446:
                    this.f3029O_0003 = (TextView) C0013.m105(this, R.id.loadingText);
                    if (C0016.f9 / (C0015.f6 - 4047) != 0) {
                        C0014.m223();
                        str18 = "ۣۡ۠";
                        i = i3;
                        i3 = i;
                        iM152 = C0015.m552(str18);
                    } else {
                        iM152 = C0016.f9 + C0016.f9 + 1751698;
                    }
                    break;
                case 1753608:
                    O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = (O_0015) m544((O_0015) m485(m546(m512(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01, m538()), strM592), true), m508());
                    O_0006 o_00062 = new O_0006(str24);
                    if (C0016.f9 <= 0) {
                        o_0006 = o_00062;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03;
                        iM152 = C0014.m221("۠ۢۡ");
                    } else {
                        str7 = "ۨ۟ۦ";
                        o_0006 = o_00062;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03;
                        iM152 = C0016.m643(str7);
                    }
                    break;
                case 1753698:
                    C0017.m716(sb2, C0016.m627(m501(), TbsListener.ErrorCode.DOWNLOAD_CDN_URL_IS_NULL, 9, 3039));
                    drawableM618 = C0016.m618(C0014.m231(sb2));
                    iM152 = (C0016.f9 - C0016.f9) ^ 1752646;
                    break;
                case 1753699:
                    C0016.m597(exc2);
                    if (C0017.f10 > 0) {
                        str3 = "ۦ۠۟";
                        iM152 = C0017.m657(str3);
                    } else {
                        C0015.f6 = 59;
                        o_0022M530 = o_0022;
                        str16 = "ۥۤ۠";
                        str17 = str24;
                        o_0022 = o_0022M530;
                        str24 = str17;
                        iM152 = C0015.m552(str16);
                    }
                    break;
                case 1754377:
                    C0017.m680(this);
                    String strM590 = C0016.m590(C0013.m177());
                    if (C0016.m584(strM590)) {
                        if (C0016.f9 * C0017.f10 * 3395 > 0) {
                            str9 = "ۦۧۦ";
                            iM152 = C0015.m552(str9);
                        } else {
                            str10 = "۠۟ۢ";
                            iM152 = C0013.m152(str10);
                        }
                    } else if (C0013.f2 / (C0017.f10 ^ 9309) != 0) {
                        str21 = strM590;
                        iM152 = C0013.m152("ۢۥۦ");
                    } else {
                        str6 = "ۨۨۨ";
                        str21 = strM590;
                        iM152 = C0015.m552(str6);
                    }
                    break;
                case 1754381:
                    C0017.m716(sb, str20);
                    String strM231 = C0014.m231(sb);
                    StringBuilder sb3 = new StringBuilder();
                    if (C0015.m553() >= 0) {
                        str25 = strM231;
                        sb2 = sb3;
                        iM152 = C0016.m643("۠ۦۦ");
                    } else {
                        str25 = strM231;
                        sb2 = sb3;
                        iM152 = C0017.m657("۟ۨ۟");
                    }
                    break;
                case 1754626:
                    C0017.m714((MutableLiveData) m545(m548()), this, new Observer() { // from class: O_0060.O_0012
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            String str26 = LoginActivity.f3027O_0010;
                            LoginActivity loginActivity = LoginActivity.this;
                            loginActivity.getClass();
                            if (((Boolean) obj).booleanValue()) {
                                loginActivity.f3031O_0005.sendEmptyMessageDelayed(22, O_0018.O_0004().f1503O_0092);
                            }
                        }
                    });
                    O_0003 o_0003 = new O_0003(this, 2);
                    this.f3033O_0008 = o_0003;
                    C0016.m565(C0016.m635(this), o_0003, 20000L);
                    if ((C0013.f2 ^ (C0017.f10 / 6148)) >= 0) {
                        C0016.m649();
                        iM152 = C0017.m657("ۨۨۨ");
                    } else {
                        str19 = "۠ۦۦ";
                        iM152 = C0017.m657(str19);
                    }
                    break;
                case 1754627:
                    StringBuilder sb4 = new StringBuilder();
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 18;
                        sb = sb4;
                        iM152 = C0013.m152("ۥۣۧ");
                    } else {
                        sb = sb4;
                        iM152 = (C0014.f3 | C0013.f2) + 1752944;
                    }
                    break;
                case 1755338:
                    strM633 = str23;
                    if (C0013.m114() <= 0) {
                        str11 = "۟ۥۦ";
                        str23 = strM633;
                        iM152 = C0014.m221(str11);
                    } else {
                        str23 = strM633;
                        iM152 = (C0016.f9 ^ C0016.f9) ^ 1748703;
                    }
                    break;
                case 1755343:
                    try {
                        m540(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02, o_0006, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02);
                        iM152 = (C0017.f10 | (C0014.f3 % (-3278))) <= 0 ? C0013.m152("ۧ۟ۡ") : C0015.m552("ۢۥۦ");
                    } catch (Exception e2) {
                        if (C0013.m114() <= 0) {
                            C0017.f10 = 40;
                            
                            iM152 = C0015.m552("ۣۨۤ");
                        } else {
                            str15 = "ۡۧۧ";
                            exc = e2;
                            e2 = exc;
                            iM152 = C0013.m152(str15);
                        }
                    } catch (OutOfMemoryError e3) {
                        m526(m495(C0016.m573()));
                        C0016.m634();
                        iM152 = (C0013.f2 ^ C0017.f10) + 1749471;
                    }
                    break;
                case 1755460:
                    C0013.m107(C0014.m253(this), 0);
                    if ((C0015.f6 | (C0014.f3 ^ (-639))) >= 0) {
                        C0016.f9 = 70;
                        str13 = "۠ۡۢ";
                        iM152 = C0017.m657(str13);
                    } else {
                        iM152 = C0015.m552("ۣۡۨ");
                    }
                    break;
                case 1755464:
                    C0013.m107(C0014.m211(this), 0);
                    if ((C0017.f10 ^ (C0015.f6 ^ 1592)) < 0) {
                        str4 = "ۣۨ۟";
                        iM152 = C0016.m643(str4);
                    } else {
                        C0017.m696();
                        str = "۠۟۠";
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1755591:
                    C0014.m213(C0016.m646(C0014.m253(this)), C0017.m723(str23), C0017.m683());
                    if (C0013.f2 - (C0017.f10 / (-4771)) >= 0) {
                        C0017.f10 = 38;
                        str8 = "ۡۦۨ";
                        iM152 = C0017.m657(str8);
                    } else {
                        iM152 = (C0014.f3 / C0015.f6) + 1748703;
                    }
                    break;
                case 1755624:
                    iM152 = (C0015.f6 ^ C0015.f6) + 1752585;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String str;
        String str2;
        String str3;
        RelativeLayout relativeLayoutM204;
        RelativeLayout relativeLayout = null;
        Handler handlerM635 = null;
        int iM643 = C0016.m643("ۣ۟ۡ");
        while (true) {
            switch (iM643) {
                case 56413:
                    C0014.m190(handlerM635, 22);
                    if (C0014.f3 + (C0014.f3 % 7413) <= 0) {
                        C0013.f2 = 25;
                        iM643 = C0013.m152("۟ۤۧ");
                    } else {
                        iM643 = (C0013.f2 ^ C0017.f10) ^ (-1749478);
                    }
                    break;
                case 1746813:
                    super.onDestroy();
                    if (C0017.f10 % (C0014.f3 - 4144) <= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("ۣ۟ۡ");
                    } else {
                        iM643 = C0017.m657("ۧۡ۠");
                    }
                    break;
                case 1746850:
                    m526(m495(C0016.m573()));
                    iM643 = C0017.f10 + C0013.f2 + 1752245;
                    break;
                case 1748802:
                    C0017.m690(handlerM635, C0014.m273(this));
                    str = C0017.f10 <= 0 ? "ۢۨ۟" : "ۣ۠";
                    iM643 = C0014.m221(str);
                    break;
                case 1749849:
                    relativeLayoutM204 = C0014.m204(this);
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("ۣ۠ۦ");
                        relativeLayout = relativeLayoutM204;
                    } else {
                        str3 = "ۨۥۢ";
                        iM643 = C0017.m657(str3);
                        relativeLayout = relativeLayoutM204;
                    }
                    break;
                case 1750568:
                    if (C0013.f2 % (C0013.f2 % (-2939)) != 0) {
                        C0016.m649();
                        str2 = "ۨۦ۠";
                    } else {
                        str2 = "۟ۤۧ";
                    }
                    iM643 = C0014.m221(str2);
                    break;
                case 1750569:
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        str3 = "ۦۨۦ";
                        relativeLayoutM204 = relativeLayout;
                        iM643 = C0017.m657(str3);
                        relativeLayout = relativeLayoutM204;
                    } else {
                        iM643 = C0015.f6 + C0013.f2 + 1747982;
                    }
                    break;
                case 1752672:
                    break;
                case 1753577:
                    C0017.m666(relativeLayout, null);
                    if (C0015.f6 - (C0015.f6 % (-9346)) == 0) {
                        str = "۟ۤۧ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = C0017.m657("ۧۡ۠");
                    }
                    break;
                case 1754438:
                    handlerM635 = C0016.m635(this);
                    str2 = "ۡۥۦ";
                    iM643 = C0014.m221(str2);
                    break;
                case 1755525:
                    if (relativeLayout == null) {
                        if (C0013.f2 % (C0013.f2 % (-2939)) != 0) {
                            C0016.m649();
                            str2 = "ۨۦ۠";
                        } else {
                            str2 = "۟ۤۧ";
                        }
                        iM643 = C0014.m221(str2);
                    } else if (C0015.f6 % (C0017.f10 * 2768) >= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("ۣ۠");
                    } else {
                        iM643 = (C0013.f2 * C0016.f9) + 1927725;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        String str;
        String str2;
        String str3;
        TextView textView;
        TextView textView2;
        String str4;
        String str5;
        int iM657 = C0017.m657("ۦۣ۠");
        TextView textView3 = null;
        TextView textView4 = null;
        TextView textView5 = null;
        O_0020 o_0020 = null;
        int length = 0;
        int i2 = 0;
        while (true) {
            switch (iM657) {
                case 56450:
                case 1746878:
                    break;
                case 1746782:
                case 1747685:
                    if (C0016.m649() >= 0) {
                        str = "ۥۤۦ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0015.f6 / C0017.f10) + 1749601;
                    }
                    break;
                case 1746882:
                    if (C0016.f9 + (C0013.f2 ^ (-9232)) <= 0) {
                        C0013.m114();
                        iM657 = C0015.m552("ۦۣ۠");
                        i2 = 0;
                    } else {
                        str3 = "ۢ۠۟";
                        i2 = 0;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1747743:
                    C0017.m725(textView5, o_0020);
                    m502(o_0020);
                    iM657 = (C0013.f2 % C0017.f10) + 1747272;
                    break;
                case 1748860:
                    C0013.m131((TextView) C0014.m248(o_0020, R.id.mes), C0017.m697(m501(), 163, 14, 2743));
                    textView2 = (TextView) C0014.m248(o_0020, R.id.ok);
                    iM657 = C0016.m643("ۤ۠۠");
                    textView4 = textView2;
                    break;
                case 1749601:
                    if (i2 < length) {
                        if (iArr[i2] == -1) {
                            iM657 = (C0017.f10 | C0017.f10) ^ 1750352;
                        } else {
                            if (C0017.f10 % (C0016.f9 / (-82)) <= 0) {
                                C0016.f9 = 85;
                                str5 = "ۥۦۧ";
                            } else {
                                str5 = "ۧ۟۠";
                            }
                            iM657 = C0015.m552(str5);
                        }
                    } else if (C0014.f3 % (C0016.f9 - 8981) <= 0) {
                        C0016.f9 = 30;
                        str2 = "۟۠ۦ";
                        iM657 = C0013.m152(str2);
                    } else {
                        iM657 = (C0017.f10 * C0013.f2) + 2078106;
                    }
                    break;
                case 1750569:
                    if ((C0013.f2 ^ (C0015.f6 % 1645)) <= 0) {
                        iM657 = C0017.m657("ۨۧۤ");
                    } else {
                        str2 = "۠۠ۥ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1750599:
                    C0013.m131(textView4, C0016.m627(m501(), 185, 2, 560));
                    C0013.m131(textView5, C0016.m627(m501(), 187, 2, 2231));
                    str = "ۣۤۤ";
                    iM657 = C0016.m643(str);
                    break;
                case 1750629:
                    o_0020 = new O_0020(this, R.style.CustomDialogStyleDim);
                    C0014.m271(o_0020, R.layout.dialog_delete);
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        str4 = "ۣۤۤ";
                    } else {
                        str4 = "ۥۦۤ";
                    }
                    iM657 = C0016.m643(str4);
                    break;
                case 1751524:
                    textView = (TextView) C0014.m248(o_0020, R.id.cancel);
                    C0013.m131(textView3, C0016.m627(m501(), TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, 8, 596));
                    if (C0017.f10 % (C0013.f2 - 8772) > 0) {
                        iM657 = C0017.m657("ۣۡۥ");
                        textView5 = textView;
                    } else {
                        iM657 = C0016.m643("ۨۥۨ");
                        textView5 = textView;
                    }
                    break;
                case 1751651:
                    o_0020.f3125O_0002 = this;
                    C0017.m725(textView4, o_0020);
                    iM657 = C0013.f2 >= 0 ? C0013.m152("ۧۧۨ") : (C0015.f6 / C0017.f10) ^ 1747743;
                    break;
                case 1752675:
                    C0013.m103(o_0020, true);
                    TextView textView6 = (TextView) C0014.m248(o_0020, R.id.title);
                    if (C0015.m553() >= 0) {
                        iM657 = C0016.m643("ۧ۟۠");
                        textView3 = textView6;
                    } else {
                        iM657 = 1748418 + (C0016.f9 % C0017.f10);
                        textView3 = textView6;
                    }
                    break;
                case 1753445:
                    if (C0017.f10 % (C0016.f9 / (-82)) <= 0) {
                        C0016.f9 = 85;
                        str5 = "ۥۦۧ";
                    } else {
                        str5 = "ۧ۟۠";
                    }
                    iM657 = C0015.m552(str5);
                    break;
                case 1753449:
                    super.onRequestPermissionsResult(i, strArr, iArr);
                    length = iArr.length;
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        iM657 = C0014.m221("ۡۧۢ");
                    } else {
                        textView = textView5;
                        iM657 = C0016.m643("ۨۥۨ");
                        textView5 = textView;
                    }
                    break;
                case 1754376:
                    i2++;
                    iM657 = (C0017.f10 ^ C0016.f9) + 1749914;
                    break;
                case 1754477:
                    str3 = (C0016.f9 | (C0015.f6 / (-6847))) <= 0 ? "ۨ۠" : "ۦۣ۠";
                    iM657 = C0015.m552(str3);
                    break;
                case 1754632:
                    m516(this);
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 7;
                        textView2 = textView4;
                        iM657 = C0016.m643("ۤ۠۠");
                        textView4 = textView2;
                    } else {
                        iM657 = (C0014.f3 + C0013.f2) ^ 56363;
                    }
                    break;
                case 1755531:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 35;
                        iM657 = C0015.m552("ۧۢۨ");
                    } else {
                        str2 = "۟ۥۨ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1755589:
                    if (C0014.f3 % (C0016.f9 - 8981) <= 0) {
                        C0016.f9 = 30;
                        str2 = "۟۠ۦ";
                        iM657 = C0013.m152(str2);
                    } else {
                        iM657 = (C0017.f10 * C0013.f2) + 2078106;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    @Override // com.github.tvbox.osc.base.O_0001, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        int iM657 = C0017.m657("ۣۡ۟");
        while (true) {
            switch (iM657) {
                case 56539:
                    return;
                case 1748733:
                    super.onResume();
                    jkqj.show(this);
                    if (C0017.f10 <= 0) {
                    }
                    iM657 = C0014.m221("ۣۤۧ");
                    break;
                case 1751744:
                    m496(this, true, C0013.m129(C0013.m137(this)));
                    iM657 = C0017.f10 - (C0013.f2 + 6917) < 0 ? (C0015.f6 - C0014.f3) ^ (-55779) : C0013.m152("ۣۡ۟");
                    break;
                case 1755374:
                    if ((C0017.f10 ^ (C0017.f10 ^ (-2963))) >= 0) {
                        C0013.m114();
                        str = "ۣ۠ۤ";
                    } else {
                        str = "ۣۡ۟";
                    }
                    iM657 = C0013.m152(str);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:642:0x0dcf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0dc1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0cbb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0cb1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:0x0771 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x0e3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:0x0f01 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:0x0ef3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x077f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:0x0d8d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:0x095e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:0x08e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:0x08df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:0x095a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:821:0x0d87 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:823:0x0bf0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:824:0x0be3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:828:0x0e4c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            runImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void runImpl() throws Throwable {
        String str;
        String str2;
        String str3;
        File file;
        String strM531;
        String str4;
        String str5;
        String str6;
        String str7;
        JsonObject jsonObject;
        int i;
        String str8;
        File file2;
        String str9;
        File file3;
        String str10;
        int i2;
        String str11;
        String str12;
        SQLiteDatabase sQLiteDatabaseM549;
        int i3;
        Cursor cursorM133;
        String str13;
        GradientDrawable.Orientation orientationM580;
        String str14;
        String str15;
        String str16;
        String[] strArrM547;
        String str17;
        p_0080.O_0010 o_0010;
        String str18;
        String str19;
        String str20;
        String strM239;
        String str21;
        String strM527;
        String strM511;
        String strM521;
        String str22;
        String str23;
        String[] strArrM663;
        Object obj;
        String str24;
        String str25 = null;
        String str26 = null;
        String strM503 = null;
        String strM519 = null;
        String str27 = null;
        String strM543 = null;
        String str28 = null;
        String strM494 = null;
        String str29 = null;
        int i4 = 0;
        int i5 = 0;
        String str30 = null;
        File file4 = null;
        int i6 = 0;
        File file5 = null;
        IOException iOException = null;
        File file6 = null;
        String strM212 = null;
        String[] strArr = null;
        String[] strArr2 = null;
        String str31 = null;
        GradientDrawable.Orientation orientationM570 = null;
        GradientDrawable.Orientation orientation = null;
        Exception exc = null;
        Integer numM621 = null;
        p_0080.O_0010 o_00102 = null;
        O_0008 o_0008 = null;
        ReentrantLock reentrantLock = null;
        SQLiteDatabase sQLiteDatabase = null;
        SimpleDateFormat simpleDateFormat = null;
        Calendar calendarM692 = null;
        String strM104 = null;
        Cursor cursor = null;
        String str32 = null;
        Throwable th = null;
        JsonObject jsonObject2 = null;
        JsonObject jsonObject3 = null;
        String[] strArr3 = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        String[] strArr4 = null;
        int length = 0;
        String str33 = null;
        File file7 = null;
        int i10 = 0;
        int iM643 = C0016.m643("ۢۧ۟");
        String str34 = null;
        String str35 = null;
        Iterator it = null;
        String str36 = null;
        while (true) {
            switch (iM643) {
                case 56288:
                    C0017.m721(file4);
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 25;
                        iM643 = C0013.m152("ۣۢۢ");
                    } else {
                        iM643 = (C0013.f2 % C0015.f6) + 1747205;
                    }
                    break;
                case 56289:
                    C0013.m164(cursor);
                    if ((C0014.f3 ^ (C0015.f6 - 6028)) < 0) {
                        i2 = i9;
                        str15 = "ۦۢ";
                        i9 = i2;
                        iM643 = C0013.m152(str15);
                    } else {
                        C0016.f9 = 24;
                        iM643 = C0015.m552("ۢۧۡ");
                    }
                    break;
                case 56328:
                case 1750534:
                    iM643 = (C0016.f9 - C0016.f9) + 1750722;
                    break;
                case 56359:
                case 1749632:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        str2 = "ۥۣۧ";
                        iM643 = C0016.m643(str2);
                    } else {
                        iM643 = (C0016.f9 % C0016.f9) + 1752672;
                    }
                    break;
                case 56384:
                    C0017.m667((MutableLiveData) m545(m548()), C0014.m270());
                    O_0008 o_0008M484 = m484(this);
                    ReentrantLock reentrantLockM497 = m497(o_0008M484);
                    if ((C0015.f6 | (C0015.f6 + 3120)) >= 0) {
                        reentrantLock = reentrantLockM497;
                        o_0008 = o_0008M484;
                        iM643 = C0017.m657("ۤ۟۠");
                    } else {
                        reentrantLock = reentrantLockM497;
                        o_0008 = o_0008M484;
                        iM643 = (C0017.f10 - C0014.f3) + 1747677;
                    }
                    break;
                case 56390:
                    try {
                        if (C0013.m108(cursor)) {
                            String strM604 = C0016.m604(cursor, 0);
                            if ((C0016.f9 ^ (C0017.f10 + 9239)) <= 0) {
                                str32 = strM604;
                                iM643 = C0017.m657("ۢۧ۟");
                            } else {
                                str32 = strM604;
                                iM643 = (C0015.f6 / C0013.f2) + 56508;
                            }
                        } else if (C0014.f3 <= 0) {
                            C0015.f6 = 12;
                            iM643 = C0013.m152("ۢۥ۟");
                        } else {
                            iM643 = (C0014.f3 / C0013.f2) ^ (-56290);
                        }
                    } catch (Throwable th2) {
                        if (C0014.f3 + (C0017.f10 ^ 3251) <= 0) {
                            C0016.f9 = 73;
                            
                            iM643 = C0014.m221("۟ۥۡ");
                        } else {
                            th2 = th2;
                            iM643 = (C0014.f3 ^ C0013.f2) + 1749750;
                        }
                    }
                    break;
                case 56508:
                    C0014.m266(sQLiteDatabase, C0017.m697(m501(), 288, 8, 2786), C0016.m627(m501(), 296, 8, 747), new String[]{strM104});
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("ۧۨ۠");
                    } else {
                        iM643 = C0017.f10 + C0013.f2 + 1750235;
                    }
                    break;
                case 56509:
                    C0016.m606(m506(o_0008), str32);
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("ۣۧۢ");
                    } else {
                        iM643 = (C0017.f10 ^ C0016.f9) + 1754845;
                    }
                    break;
                case 56511:
                case 1748766:
                    str9 = "ۧۢۥ";
                    iM643 = C0015.m552(str9);
                    break;
                case 56545:
                    C0016.m575(file6);
                    iM643 = (C0017.f10 / C0014.f3) ^ 1752672;
                    break;
                case 56568:
                case 1747869:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۢۧۦ");
                    } else {
                        iM643 = C0014.m221("ۦۨۥ");
                    }
                    break;
                case 1746725:
                    C0013.m182(m520());
                    if (C0016.f9 > 0) {
                        str6 = "ۣ۠۟";
                        iM643 = C0014.m221(str6);
                    } else {
                        C0016.m649();
                        iM643 = C0017.m657("ۧۡۥ");
                    }
                    break;
                case 1746751:
                case 1752610:
                    iM643 = C0016.m643("ۣۧۦ");
                    break;
                case 1746755:
                    C0017.m668(reentrantLock);
                    if (C0016.f9 * (C0015.f6 % (-3306)) >= 0) {
                        C0016.f9 = 60;
                        iM643 = C0016.m643("ۣۦۣ");
                    } else {
                        str8 = "ۣ۟ۨ";
                        i = i10;
                        iM643 = C0015.m552(str8);
                        i10 = i;
                    }
                    break;
                case 1746783:
                case 1751648:
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 12;
                        iM643 = C0015.m552("۟ۥۥ");
                    } else {
                        str11 = "ۣۨۧ";
                        iM643 = C0016.m643(str11);
                    }
                    break;
                case 1746786:
                    if (C0017.f10 - (C0015.f6 - 6683) <= 0) {
                        C0015.f6 = 9;
                        str3 = "ۢ۟۠";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = (C0017.f10 - C0015.f6) + 1748222;
                    }
                    break;
                case 1746787:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 85;
                        str18 = "ۣۢ۟";
                        iM643 = C0013.m152(str18);
                    } else {
                        iM643 = (C0014.f3 | C0014.f3) ^ 1750161;
                    }
                    break;
                case 1746789:
                    str6 = "ۦۥ";
                    iM643 = C0014.m221(str6);
                    break;
                case 1746811:
                    i6++;
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 40;
                        iM643 = C0013.m152("۟ۢۦ");
                    } else {
                        iM643 = (C0016.f9 ^ C0014.f3) + 1749790;
                    }
                    break;
                case 1746844:
                    file = file7;
                    strM531 = str33;
                    if ((C0017.f10 | (C0016.f9 / (-2001))) <= 0) {
                        C0015.f6 = 68;
                        file7 = file;
                        str33 = strM531;
                        iM643 = C0015.m552("ۣۢ");
                    } else {
                        file7 = file;
                        str33 = strM531;
                        iM643 = (C0017.f10 * C0013.f2) ^ (-1983855);
                    }
                    break;
                case 1746851:
                    iM643 = (C0016.f9 * C0016.f9) ^ 1588847;
                    break;
                case 1746875:
                    if ((C0016.f9 | (C0015.f6 ^ 6700)) >= 0) {
                        C0014.m223();
                        str14 = "ۣۧۧ";
                        iM643 = C0013.m152(str14);
                    } else {
                        iM643 = (C0017.f10 ^ C0017.f10) + 1751682;
                    }
                    break;
                case 1746910:
                    if (C0013.m136(strM212, C0016.m627(m501(), TbsListener.ErrorCode.COPY_EXCEPTION, 1, 1037))) {
                        strArrM663 = C0017.m663(strM212, C0013.m171(m501(), TbsListener.ErrorCode.INCR_UPDATE_ERROR, 2, 2934));
                        if ((C0017.f10 | (C0014.f3 ^ 7991)) > 0) {
                            str4 = "ۦۣۤ";
                            strArr = strArrM663;
                            iM643 = C0015.m552(str4);
                        } else {
                            C0015.m553();
                            str17 = "ۦۨۡ";
                            o_0010 = o_00102;
                            strArr = strArrM663;
                            o_00102 = o_0010;
                            iM643 = C0014.m221(str17);
                        }
                    } else if (C0014.f3 % (C0016.f9 % (-8753)) <= 0) {
                        C0017.f10 = 39;
                        iM643 = C0016.m643("ۤ۟۟");
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) + 1287573;
                    }
                    break;
                case 1746911:
                    simpleDateFormat = new SimpleDateFormat(C0017.m697(m501(), TbsListener.ErrorCode.RENAME_FAIL, 10, 570));
                    calendarM692 = C0017.m692();
                    iM643 = (C0017.f10 + C0015.f6) ^ 1750734;
                    break;
                case 1746943:
                    try {
                        numM621 = C0016.m621(C0017.m701(C0013.m177()));
                        iM643 = (C0013.f2 ^ C0015.f6) + 1752015;
                    } catch (Exception e) {
                        if (C0014.m223() <= 0) {
                            C0015.m553();
                            
                            iM643 = C0014.m221("ۥۦۨ");
                        } else {
                            e = e;
                            iM643 = C0013.f2 + C0014.f3 + 1746797;
                        }
                    }
                    break;
                case 1746966:
                case 1751712:
                    if ((C0016.f9 | (C0016.f9 + 2413)) <= 0) {
                        C0016.f9 = 32;
                        iM643 = C0013.m152("ۧۢ۠");
                    } else {
                        iM643 = (C0013.f2 | C0014.f3) ^ (-1749997);
                    }
                    break;
                case 1746970:
                    throw th;
                case 1746975:
                case 1752701:
                    iM643 = C0017.f10 + C0017.f10 + 1753849;
                    break;
                case 1747680:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 15;
                        iM643 = C0015.m552("ۦۧۡ");
                    } else {
                        iM643 = (C0015.f6 - C0014.f3) + 1756709;
                    }
                    break;
                case 1747711:
                    m489(file7, str33);
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 25;
                        iM643 = C0017.m657("ۣۣۢ");
                    } else {
                        iM643 = C0017.m657("ۦ۠ۢ");
                    }
                    break;
                case 1747712:
                case 1755372:
                    if (C0017.f10 - (C0014.f3 / (-7754)) <= 0) {
                        C0013.f2 = 42;
                        iM643 = C0014.m221("ۧ۠");
                    } else {
                        iM643 = (C0017.f10 ^ C0015.f6) + 1752700;
                    }
                    break;
                case 1747713:
                case 1751744:
                    str24 = "ۢۤ۠";
                    iM643 = C0014.m221(str24);
                    break;
                case 1747745:
                    p_0080.O_0010.f2101O_0003 = o_00102;
                    if (C0017.f10 - (C0017.f10 / 6027) > 0) {
                        str18 = "ۢۢ";
                        iM643 = C0013.m152(str18);
                    } else {
                        C0013.f2 = 1;
                        file3 = file6;
                        file6 = file3;
                        iM643 = C0013.m152("ۤۢۦ");
                    }
                    break;
                case 1747927:
                case 1751747:
                    if (C0017.f10 > 0) {
                        str14 = "ۢۨ";
                        iM643 = C0013.m152(str14);
                    } else {
                        C0015.m553();
                        str13 = "ۤۡۢ";
                        orientationM580 = orientation;
                        orientation = orientationM580;
                        iM643 = C0016.m643(str13);
                    }
                    break;
                case 1747933:
                    if (C0014.f3 % (C0016.f9 % (-8753)) <= 0) {
                        C0017.f10 = 39;
                        iM643 = C0016.m643("ۤ۟۟");
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) + 1287573;
                    }
                    break;
                case 1747935:
                    C0013.m93(reentrantLock);
                    iM643 = C0017.m657("ۧۡۥ");
                    break;
                case 1748672:
                    str5 = "ۣ۠۟";
                    iM643 = C0015.m552(str5);
                    break;
                case 1748702:
                    if (C0013.m157(it)) {
                        JsonObject jsonObject4 = (JsonObject) ((JsonElement) C0014.m218(it));
                        String[] strArrM664 = C0017.m663(C0017.m722(m525(m541(jsonObject4, C0016.m627(m501(), TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 4, 1088)))), str25);
                        int length2 = strArrM664.length;
                        if (C0013.f2 + (C0017.f10 ^ (-130)) >= 0) {
                            iM643 = C0017.m657("ۥۦۢ");
                            jsonObject3 = jsonObject4;
                            strArr3 = strArrM664;
                            i7 = length2;
                            i8 = 0;
                        } else {
                            iM643 = (C0014.f3 | C0017.f10) + 1748877;
                            jsonObject3 = jsonObject4;
                            strArr3 = strArrM664;
                            i7 = length2;
                            i8 = 0;
                        }
                    } else {
                        iM643 = (C0017.f10 ^ (C0017.f10 + 3969)) <= 0 ? C0017.m657("ۦۤۧ") : (C0017.f10 | C0013.f2) + 1753771;
                    }
                    break;
                case 1748708:
                    if (C0016.m584(strM212)) {
                        if (C0016.f9 <= 0) {
                            str8 = "ۡۨۡ";
                            i = i10;
                            iM643 = C0015.m552(str8);
                            i10 = i;
                        } else {
                            iM643 = (C0013.f2 * C0015.f6) + 1441593;
                        }
                    } else if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM643 = C0016.m643("ۧۨ");
                    } else {
                        str7 = "۟ۦۥ";
                        iM643 = C0017.m657(str7);
                    }
                    break;
                case 1748739:
                    i = i10 + 1;
                    if (C0016.m649() < 0) {
                        str8 = "۟ۢۨ";
                        iM643 = C0015.m552(str8);
                        i10 = i;
                    } else {
                        jsonObject = jsonObject2;
                        str6 = "ۣۢ۟";
                        jsonObject2 = jsonObject;
                        i10 = i;
                        iM643 = C0014.m221(str6);
                    }
                    break;
                case 1748769:
                    if (C0015.m553() >= 0) {
                        str22 = "ۢۤ۠";
                        strM511 = str27;
                        strM521 = str28;
                        strM527 = str26;
                        str27 = strM511;
                        str28 = strM521;
                        str26 = strM527;
                        iM643 = C0013.m152(str22);
                    } else {
                        iM643 = (C0013.f2 ^ C0015.f6) + 1747058;
                    }
                    break;
                case 1748773:
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 63;
                        iM643 = C0017.m657("ۣۡۢ");
                    } else {
                        str23 = "ۥۧۦ";
                        iM643 = C0013.m152(str23);
                    }
                    break;
                case 1748795:
                case 1754534:
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 53;
                        str = "ۤۦۦ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = C0014.m221("۟ۡۥ");
                    }
                    break;
                case 1748894:
                case 1755371:
                    if ((C0017.f10 ^ (C0017.f10 + 3969)) <= 0) {
                    }
                    break;
                case 1749578:
                    file3 = new File(m542(), C0017.m697(m501(), 198, 17, 914));
                    if (C0014.m223() <= 0) {
                        file6 = file3;
                        iM643 = C0017.m657("ۡۡ۠");
                    } else {
                        file6 = file3;
                        iM643 = C0013.m152("ۤۢۦ");
                    }
                    break;
                case 1749601:
                    if (C0014.m223() <= 0) {
                        str19 = "ۣۣۥ";
                        iM643 = C0013.m152(str19);
                    } else {
                        iM643 = (C0017.f10 | C0014.f3) + 55561;
                    }
                    break;
                case 1749604:
                    m533(exc, new StringBuilder(C0016.m627(m501(), TbsListener.ErrorCode.UNLZMA_FAIURE, 9, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED)), 1);
                    str5 = "ۨۤ۟";
                    iM643 = C0015.m552(str5);
                    break;
                case 1749667:
                    strArrM547 = strArr4;
                    if ((C0016.f9 ^ (C0017.f10 / 4863)) <= 0) {
                        C0013.m114();
                        str21 = "ۨۡ۟";
                        strArr4 = strArrM547;
                        iM643 = C0014.m221(str21);
                    } else {
                        strArr4 = strArrM547;
                        iM643 = (C0016.f9 / C0013.f2) + 1751623;
                    }
                    break;
                case 1749694:
                    Iterator itM513 = m513(m523(m541(jsonObject2, C0013.m171(m501(), TypedValues.AttributesType.TYPE_EASING, 4, 3071))));
                    if (C0016.f9 / (C0013.f2 * 2209) != 0) {
                        C0015.f6 = 81;
                        it = itM513;
                        iM643 = C0016.m643("ۨ۠۠");
                    } else {
                        it = itM513;
                        iM643 = C0016.m643("ۡۢ۟");
                    }
                    break;
                case 1749695:
                    iM643 = (C0013.f2 ^ C0016.f9) ^ (-1750588);
                    break;
                case 1749696:
                case 1750536:
                    if (C0017.f10 + C0013.f2 + 3530 <= 0) {
                        C0017.f10 = 88;
                        str4 = "ۥۣۥ";
                        iM643 = C0015.m552(str4);
                    } else {
                        iM643 = (C0013.f2 + C0014.f3) ^ 1755435;
                    }
                    break;
                case 1749698:
                    p_0023.O_0002.f1367O_0019 = strArr2;
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 7;
                        iM643 = C0015.m552("۟ۡۡ");
                    } else {
                        str18 = "ۡۤۨ";
                        iM643 = C0013.m152(str18);
                    }
                    break;
                case 1749700:
                    iM643 = (C0017.f10 / C0014.f3) ^ 1750631;
                    i9 = i8;
                    break;
                case 1749726:
                    try {
                        file5 = new File(m521(), C0017.m697(m501(), 190, 8, 1331));
                        iM643 = (C0016.f9 | C0014.f3) + 1749671;
                    } catch (Exception e2) {
                        iM643 = (C0014.f3 / C0016.f9) + 1747711;
                    }
                    break;
                case 1749796:
                    p_0023.O_0002.f1367O_0019 = C0017.m663(strM212, str25);
                    if (C0014.f3 > 0) {
                        str20 = "۟ۧۧ";
                        iM643 = C0015.m552(str20);
                    } else {
                        C0015.m553();
                        str7 = "۟ۦۥ";
                        iM643 = C0017.m657(str7);
                    }
                    break;
                case 1749818:
                    strM239 = C0014.m239(m501(), PsExtractor.PRIVATE_STREAM_1, 1, 2729);
                    String strM493 = m493();
                    if (strM493 != null) {
                        File file8 = new File(strM493);
                        if (C0017.m733(file8) && C0013.m146(file8)) {
                            if (C0016.f9 + (C0014.f3 ^ 1948) <= 0) {
                                C0017.m696();
                                str25 = strM239;
                                iM643 = C0014.m221("ۤۦۢ");
                            } else {
                                str21 = "ۣۢ۠";
                                str25 = strM239;
                                iM643 = C0014.m221(str21);
                            }
                        }
                        break;
                    }
                    if ((C0013.f2 | (C0014.f3 / 7864)) >= 0) {
                        C0013.m114();
                        str20 = "۠ۥۤ";
                        str25 = strM239;
                        iM643 = C0015.m552(str20);
                    } else {
                        str25 = strM239;
                        iM643 = 1755443 + C0013.f2 + C0013.f2;
                    }
                    break;
                case 1749820:
                    iM643 = C0014.f3 <= 0 ? C0014.m221("ۣۤ۟") : (C0017.f10 | C0013.f2) ^ (-1749513);
                    break;
                case 1750531:
                    String strM517 = m517(C0017.m697(m501(), 304, 13, 1298));
                    if (!C0016.m572(strM517)) {
                        jsonObject = (JsonObject) m490(new Gson(), strM517, JsonObject.class);
                        p_0023.O_0005.f1376O_0001 = jsonObject;
                        if (C0017.f10 * (C0013.f2 - 5537) >= 0) {
                            C0013.m114();
                            jsonObject2 = jsonObject;
                            iM643 = C0013.m152("ۣۡۧ");
                        } else {
                            i = i10;
                            str6 = "ۣۢ۟";
                            jsonObject2 = jsonObject;
                            i10 = i;
                            iM643 = C0014.m221(str6);
                        }
                    } else if ((C0017.f10 ^ (C0017.f10 + 3969)) <= 0) {
                    }
                    break;
                case 1750562:
                    strM212 = C0014.m212(C0013.m177());
                    iM643 = (C0016.f9 * C0014.f3) + 1499862;
                    break;
                case 1750596:
                    if (C0013.f2 % (C0016.f9 % 2528) >= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۣ۠ۢ");
                    } else {
                        iM643 = C0013.m152("ۣۣۦ");
                    }
                    break;
                case 1750601:
                    if (C0013.f2 < 0) {
                        orientation = orientationM570;
                        iM643 = C0015.m552("ۢۧۡ");
                    } else {
                        C0016.f9 = 69;
                        orientation = orientationM570;
                        iM643 = C0017.m657("ۦ۠ۢ");
                    }
                    break;
                case 1750626:
                    if (!C0013.m111(file5)) {
                        iM643 = C0016.m643("ۣۧۦ");
                    } else if (C0013.f2 % (C0014.f3 + 9965) >= 0) {
                        C0014.f3 = 30;
                        iM643 = C0016.m643("ۢۡ۟");
                    } else {
                        strArrM663 = strArr;
                        str17 = "ۦۨۡ";
                        o_0010 = o_00102;
                        strArr = strArrM663;
                        o_00102 = o_0010;
                        iM643 = C0014.m221(str17);
                    }
                    break;
                case 1750628:
                case 1752515:
                    file = file7;
                    strM531 = str33;
                    file7 = file;
                    str33 = strM531;
                    iM643 = (C0014.f3 / C0013.f2) + 1748740;
                    break;
                case 1750630:
                    if (i9 < i7) {
                        C0016.m589(m498(), C0016.m602(strArr3[i9]), jsonObject3);
                        i2 = i9 + 1;
                        if (C0013.m114() <= 0) {
                            C0015.m553();
                            str15 = "ۦۢ";
                            i9 = i2;
                            iM643 = C0013.m152(str15);
                        } else {
                            iM643 = C0014.m221("ۤۥۡ");
                            i9 = i2;
                        }
                    } else if (C0015.f6 + (C0017.f10 / 7153) >= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("۟۠ۧ");
                    } else {
                        str4 = "ۡۢ۟";
                        iM643 = C0015.m552(str4);
                    }
                    break;
                case 1750662:
                    iM643 = (C0013.f2 / C0015.f6) + 1746783;
                    break;
                case 1750686:
                case 1750781:
                    iM643 = (C0013.f2 + C0016.f9) ^ 1754523;
                    break;
                case 1750690:
                    if (sQLiteDatabase == null) {
                        str3 = "ۣۨۧ";
                        iM643 = C0015.m552(str3);
                    } else if (C0014.f3 * (C0017.f10 % 1103) <= 0) {
                        C0017.f10 = 35;
                        iM643 = C0015.m552("ۣۡ");
                    } else {
                        str18 = "۟ۦۦ";
                        iM643 = C0013.m152(str18);
                    }
                    break;
                case 1750695:
                    if (C0017.f10 * (C0015.f6 - 3924) >= 0) {
                        C0017.f10 = 4;
                        iM643 = C0014.m221("ۣۧۤ");
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) ^ 1948433;
                    }
                    break;
                case 1750722:
                    return;
                case 1750752:
                    C0013.m147(calendarM692, 6, -6);
                    strM104 = C0013.m104(simpleDateFormat, C0014.m203(calendarM692));
                    iM643 = (C0016.f9 | C0015.f6) + 1753966;
                    break;
                case 1750755:
                    strM239 = str25;
                    if ((C0013.f2 | (C0014.f3 / 7864)) >= 0) {
                        C0013.m114();
                        str20 = "۠ۥۤ";
                        str25 = strM239;
                        iM643 = C0015.m552(str20);
                    } else {
                        str25 = strM239;
                        iM643 = 1755443 + C0013.f2 + C0013.f2;
                    }
                    break;
                case 1750779:
                    file2 = file4;
                    if (C0013.m114() <= 0) {
                        str5 = "ۣۤ۠";
                        file4 = file2;
                        iM643 = C0015.m552(str5);
                    } else {
                        file4 = file2;
                        iM643 = (C0013.f2 ^ C0014.f3) + 1747766;
                    }
                    break;
                case 1751493:
                    iM643 = C0017.f10 - (C0015.f6 ^ 831) <= 0 ? C0015.m552("ۡۨۢ") : (C0017.f10 - C0015.f6) ^ 1749109;
                    break;
                case 1751498:
                case 1753570:
                    iM643 = (C0017.f10 + C0015.f6) ^ 1750600;
                    break;
                case 1751559:
                    file2 = new File(str30);
                    if (C0013.m111(file2) || C0017.m676(file2)) {
                        if (C0013.m114() <= 0) {
                            str5 = "ۣۤ۠";
                            file4 = file2;
                            iM643 = C0015.m552(str5);
                        } else {
                            file4 = file2;
                            iM643 = (C0013.f2 ^ C0014.f3) + 1747766;
                        }
                    } else if (C0015.f6 + C0013.f2 + TsExtractor.TS_STREAM_TYPE_DTS_UHD >= 0) {
                        C0014.m223();
                        file4 = file2;
                        iM643 = C0016.m643("ۡۨۥ");
                    } else {
                        file4 = file2;
                        iM643 = (C0016.f9 / C0017.f10) + 56288;
                    }
                    break;
                case 1751587:
                    m486(m522());
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 93;
                        iM643 = C0016.m643("ۡۨ");
                    } else {
                        iM643 = (C0013.f2 / C0014.f3) ^ 1755522;
                    }
                    break;
                case 1751592:
                    iM643 = C0013.m111(file6) ? C0015.m553() >= 0 ? C0017.m657("ۣۧ۟") : C0015.m552("ۦۢ۟") : (C0017.f10 + C0017.f10) ^ 55947;
                    break;
                case 1751622:
                    length = strArr4.length;
                    iM643 = (C0017.f10 % C0016.f9) + 1755151;
                    break;
                case 1751655:
                    if (C0014.f3 * (C0017.f10 % 1103) <= 0) {
                        C0017.f10 = 35;
                        iM643 = C0015.m552("ۣۡ");
                    } else {
                        str18 = "۟ۦۦ";
                        iM643 = C0013.m152(str18);
                    }
                    break;
                case 1751680:
                    if (C0013.f2 * (C0013.f2 - 5315) <= 0) {
                        C0013.m114();
                        iM643 = C0017.m657("۠ۨۧ");
                    } else {
                        iM643 = (C0017.f10 % C0017.f10) + 1753570;
                    }
                    break;
                case 1751682:
                    try {
                        orientationM570 = C0016.m570(str31);
                        iM643 = (C0013.f2 / C0016.f9) + 1750601;
                    } catch (IllegalArgumentException e3) {
                        orientationM580 = C0016.m580();
                        if (C0016.m649() >= 0) {
                            orientation = orientationM580;
                            iM643 = C0017.m657("۟ۦۦ");
                        } else {
                            str13 = "ۡۨ";
                            orientation = orientationM580;
                            iM643 = C0016.m643(str13);
                        }
                    }
                    break;
                case 1752492:
                    if (C0015.f6 + (C0017.f10 / 7153) >= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("۟۠ۧ");
                    } else {
                        str4 = "ۡۢ۟";
                        iM643 = C0015.m552(str4);
                    }
                    break;
                case 1752643:
                    String strM514 = m514();
                    String strM515 = m515();
                    String strM542 = m542();
                    String strM518 = m518();
                    i4 = 0;
                    i5 = 0;
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        iM643 = C0017.m657("ۦۣۦ");
                        str34 = strM518;
                        str35 = strM514;
                        str36 = strM515;
                        str29 = strM542;
                    } else {
                        iM643 = (C0015.f6 * C0015.f6) + 1152982;
                        str34 = strM518;
                        str35 = strM514;
                        str36 = strM515;
                        str29 = strM542;
                    }
                    break;
                case 1752648:
                    C0016.m597(iOException);
                    iM643 = (C0013.f2 - C0017.f10) + 1753886;
                    break;
                case 1752670:
                    m524(C0014.m238((Integer) m532(C0014.m239(m501(), TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 4, 2415), numM621)));
                    str15 = "ۣۨۧ";
                    iM643 = C0013.m152(str15);
                    break;
                case 1752671:
                    C0013.m182(m522());
                    m483();
                    C0014.m196(C0013.m177());
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        str23 = "۠۠۠";
                        iM643 = C0013.m152(str23);
                    } else {
                        iM643 = C0014.m221("۟۠ۦ");
                    }
                    break;
                case 1752672:
                    p_0023.O_0002.f1368O_0020 = orientation;
                    iM643 = C0013.f2 % (C0016.f9 ^ 2040) >= 0 ? C0017.m657("ۣۤۥ") : (C0013.f2 ^ C0013.f2) ^ 1749698;
                    break;
                case 1752673:
                    if ((C0013.f2 | (C0016.f9 % 8694)) >= 0) {
                        C0015.f6 = 47;
                        iM643 = C0017.m657("ۡۤۨ");
                    } else {
                        str9 = "ۦۧۡ";
                        iM643 = C0015.m552(str9);
                    }
                    break;
                case 1752679:
                    iM643 = (C0014.f3 / C0016.f9) ^ 1749579;
                    break;
                case 1752708:
                case 1753545:
                    if (C0016.f9 <= 0) {
                        str8 = "ۡۨۡ";
                        i = i10;
                        iM643 = C0015.m552(str8);
                        i10 = i;
                    } else {
                        iM643 = (C0013.f2 * C0015.f6) + 1441593;
                    }
                    break;
                case 1753417:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۧۢ۟");
                    } else {
                        iM643 = (C0016.f9 | C0016.f9) + 1750089;
                    }
                    break;
                case 1753448:
                    m534(file7);
                    iM643 = C0017.m657("ۣۡۥ");
                    break;
                case 1753449:
                    cursorM133 = C0013.m133(sQLiteDatabase, C0016.m627(m501(), TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 47, 2962), new String[]{strM104});
                    if (C0013.f2 + (C0015.f6 - 6420) >= 0) {
                        C0015.f6 = 44;
                        cursor = cursorM133;
                        iM643 = C0014.m221("ۣۤۧ");
                    } else {
                        cursor = cursorM133;
                        iM643 = C0016.m643("ۢۨ");
                    }
                    break;
                case 1753507:
                    if (C0017.m676(file6)) {
                        if (C0016.m649() >= 0) {
                            C0016.m649();
                            iM643 = C0017.m657("ۨۥ۟");
                        } else {
                            sQLiteDatabaseM549 = sQLiteDatabase;
                            obj = "ۧۨ";
                            sQLiteDatabase = sQLiteDatabaseM549;
                            iM643 = C0014.m221(obj);
                        }
                    } else if (C0013.f2 >= 0) {
                        C0017.f10 = 24;
                        str11 = "ۢۥۤ";
                        iM643 = C0016.m643(str11);
                    } else {
                        iM643 = C0017.f10 + C0014.f3 + 1751287;
                    }
                    break;
                case 1753543:
                    String[] strArrM665 = C0017.m663(strArr[0], str25);
                    if (C0016.f9 - (C0013.f2 + 4731) >= 0) {
                        C0014.f3 = 78;
                        strArr2 = strArrM665;
                        iM643 = C0013.m152("ۥۧۦ");
                    } else {
                        strArr2 = strArrM665;
                        iM643 = (C0017.f10 | C0016.f9) + 1753482;
                    }
                    break;
                case 1753572:
                    iM643 = (C0017.f10 | C0014.f3) + 55505;
                    break;
                case 1753607:
                    if (C0014.f3 > 0) {
                        str = "ۧۤۨ";
                        i6 = i5;
                        iM643 = C0017.m657(str);
                    } else {
                        C0014.f3 = 57;
                        sQLiteDatabaseM549 = sQLiteDatabase;
                        i3 = i5;
                        obj = "ۣۣۤ";
                        i6 = i3;
                        sQLiteDatabase = sQLiteDatabaseM549;
                        iM643 = C0014.m221(obj);
                    }
                    break;
                case 1753634:
                    String strM522 = m521();
                    File file9 = new File(strM522);
                    m489(file9, strM522);
                    m534(file9);
                    strArrM547 = m547();
                    if (strArrM547 == null) {
                        strArr4 = strArrM547;
                        iM643 = (C0016.f9 - C0016.f9) + 1750722;
                    } else if (strArrM547.length == 0) {
                        if (C0015.f6 >= 0) {
                            C0015.f6 = 5;
                            str16 = "ۥۦۡ";
                            strArr4 = strArrM547;
                            iM643 = C0017.m657(str16);
                        } else {
                            strArr4 = strArrM547;
                            iM643 = C0015.f6 + C0016.f9 + 1753905;
                        }
                    } else if ((C0016.f9 ^ (C0017.f10 / 4863)) <= 0) {
                        C0013.m114();
                        str21 = "ۨۡ۟";
                        strArr4 = strArrM547;
                        iM643 = C0014.m221(str21);
                    } else {
                        strArr4 = strArrM547;
                        iM643 = (C0016.f9 / C0013.f2) + 1751623;
                    }
                    break;
                case 1753664:
                case 1755435:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 24;
                        str11 = "ۢۥۤ";
                        iM643 = C0016.m643(str11);
                    } else {
                        iM643 = C0017.f10 + C0014.f3 + 1751287;
                    }
                    break;
                case 1753695:
                    if (!C0017.m676(file5)) {
                        iM643 = (C0014.f3 / C0016.f9) ^ 1749579;
                    } else {
                        str16 = "ۨ۠۠";
                        strArrM547 = strArr4;
                        strArr4 = strArrM547;
                        iM643 = C0017.m657(str16);
                    }
                    break;
                case 1753699:
                    if (m505() != null) {
                        if (C0017.f10 % (C0015.f6 + 5937) <= 0) {
                            C0016.m649();
                            iM643 = C0015.m552("ۨ۠ۤ");
                        } else {
                            str7 = "۠۠۠";
                            iM643 = C0017.m657(str7);
                        }
                    } else if (C0017.f10 <= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۧۢ۟");
                    } else {
                        iM643 = (C0016.f9 | C0016.f9) + 1750089;
                    }
                    break;
                case 1754379:
                    str10 = str30;
                    if ((C0013.f2 ^ (C0016.f9 - 7629)) > 0) {
                        str3 = "ۤۡۤ";
                        str30 = str10;
                        iM643 = C0015.m552(str3);
                    } else {
                        C0016.f9 = 52;
                        str24 = "ۣۨ۠";
                        str30 = str10;
                        iM643 = C0014.m221(str24);
                    }
                    break;
                case 1754440:
                    if (m548() == null) {
                        p_0080.O_0010 o_00103 = new p_0080.O_0010(7, false);
                        o_00103.f2103O_0002 = new MutableLiveData();
                        if (C0013.m114() <= 0) {
                            C0014.m223();
                            o_00102 = o_00103;
                            iM643 = C0014.m221("ۨۤۨ");
                        } else {
                            str17 = "ۣ۠ۢ";
                            o_0010 = o_00103;
                            o_00102 = o_0010;
                            iM643 = C0014.m221(str17);
                        }
                    } else if (C0014.m223() <= 0) {
                        str19 = "ۣۣۥ";
                        iM643 = C0013.m152(str19);
                    } else {
                        iM643 = (C0017.f10 | C0014.f3) + 55561;
                    }
                    break;
                case 1754441:
                    str31 = strArr[1];
                    iM643 = C0016.m643("ۤۥۣ");
                    break;
                case 1754443:
                    sQLiteDatabaseM549 = m549(o_0008);
                    if ((C0015.f6 ^ (C0014.f3 ^ 2039)) >= 0) {
                        C0017.m696();
                        sQLiteDatabase = sQLiteDatabaseM549;
                        iM643 = C0014.m221("ۣۧۡ");
                    } else {
                        i3 = i6;
                        obj = "ۣۣۤ";
                        i6 = i3;
                        sQLiteDatabase = sQLiteDatabaseM549;
                        iM643 = C0014.m221(obj);
                    }
                    break;
                case 1754474:
                    if (i10 < length) {
                        strM531 = m531(m529(strArr4[i10], C0016.m627(m501(), TbsListener.ErrorCode.THROWABLE_INITX5CORE, 1, 803)), m539(), C0013.m171(m501(), TbsListener.ErrorCode.ERROR_CPU_NOT_SUPPORT, 5, 2304));
                        file = new File(strM531);
                        if (!C0013.m111(file)) {
                            file7 = file;
                            str33 = strM531;
                            iM643 = (C0014.f3 / C0013.f2) + 1748740;
                        } else if (C0017.m676(file)) {
                            if ((C0017.f10 | (C0016.f9 / (-2001))) <= 0) {
                                C0015.f6 = 68;
                                file7 = file;
                                str33 = strM531;
                                iM643 = C0015.m552("ۣۢ");
                            } else {
                                file7 = file;
                                str33 = strM531;
                                iM643 = (C0017.f10 * C0013.f2) ^ (-1983855);
                            }
                        } else if (C0015.f6 % (C0016.f9 + 5171) >= 0) {
                            C0016.m649();
                            file7 = file;
                            str33 = strM531;
                            iM643 = C0016.m643("ۨۦۡ");
                        } else {
                            file7 = file;
                            str33 = strM531;
                            iM643 = (C0015.f6 ^ C0017.f10) ^ (-1754550);
                        }
                    } else {
                        iM643 = (C0016.f9 - C0016.f9) + 1750722;
                    }
                    break;
                case 1754501:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 12;
                        iM643 = C0013.m152("ۢۥ۟");
                    } else {
                        iM643 = (C0014.f3 / C0013.f2) ^ (-56290);
                    }
                    break;
                case 1754502:
                    if (C0016.f9 <= 0) {
                        cursorM133 = cursor;
                        cursor = cursorM133;
                        iM643 = C0016.m643("ۢۨ");
                    } else {
                        iM643 = C0015.m552("ۥۡ۟");
                    }
                    break;
                case 1754506:
                    C0016.m575(file5);
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM643 = C0014.m221("ۤۤۧ");
                    } else {
                        iM643 = (C0015.f6 ^ C0015.f6) + 1749578;
                    }
                    break;
                case 1754538:
                    if (C0014.m223() > 0) {
                        str20 = "ۣۨۧ";
                        iM643 = C0015.m552(str20);
                    } else {
                        str9 = "ۨۨ۠";
                        iM643 = C0015.m552(str9);
                    }
                    break;
                case 1754539:
                    if (i6 < 11) {
                        str10 = new String[]{str26, strM503, strM519, str27, strM543, str28, strM494, str35, str36, str29, str34}[i6];
                        if (str10 == null) {
                            str30 = str10;
                            iM643 = C0015.m552("ۡۤۤ");
                        } else if ((C0013.f2 ^ (C0016.f9 - 7629)) > 0) {
                            C0016.f9 = 52;
                            str24 = "ۣۨ۠";
                            str30 = str10;
                            iM643 = C0014.m221(str24);
                        } else {
                            str3 = "ۤۡۤ";
                            str30 = str10;
                            iM643 = C0015.m552(str3);
                        }
                    } else {
                        str24 = "ۢۤ۠";
                        iM643 = C0014.m221(str24);
                    }
                    break;
                case 1754655:
                    p_0023.O_0001.f1327O_0003 = m491();
                    if (C0013.f2 * (C0015.f6 - 9832) <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۨۡۥ");
                    } else {
                        iM643 = (C0016.f9 % C0014.f3) + 1751145;
                    }
                    break;
                case 1755368:
                    iM643 = C0015.m552("۟ۡۡ");
                    break;
                case 1755404:
                    break;
                case 1755468:
                    C0017.m668(reentrantLock);
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 95;
                        iM643 = C0015.m552("۟ۢۨ");
                    } else {
                        str12 = "ۨۧۢ";
                        iM643 = C0017.m657(str12);
                    }
                    break;
                case 1755491:
                    C0013.m182(m522());
                    C0016.m623(m535());
                    m492();
                    m509();
                    m488();
                    m536();
                    m499(m537());
                    str2 = "ۧۡۢ";
                    iM643 = C0016.m643(str2);
                    break;
                case 1755500:
                    str15 = "۠ۨ۟";
                    iM643 = C0013.m152(str15);
                    break;
                case 1755522:
                    strM527 = m527(m522());
                    strM503 = m503();
                    strM519 = m519();
                    strM511 = m511();
                    strM543 = m543();
                    strM521 = m521();
                    strM494 = m494();
                    if (C0014.f3 - (C0014.f3 / (-4407)) <= 0) {
                        str27 = strM511;
                        str28 = strM521;
                        str26 = strM527;
                        iM643 = C0013.m152("ۣ۟ۨ");
                    } else {
                        str22 = "ۥۥۣ";
                        str27 = strM511;
                        str28 = strM521;
                        str26 = strM527;
                        iM643 = C0013.m152(str22);
                    }
                    break;
                case 1755530:
                    if ((C0016.f9 | (C0014.f3 % 430)) <= 0) {
                        C0016.m649();
                        iM643 = C0014.m221("ۧۡۢ");
                        i10 = i4;
                    } else {
                        iM643 = C0016.m643("ۧۢۥ");
                        i10 = i4;
                    }
                    break;
                case 1755555:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 9;
                        iM643 = C0017.m657("ۦ۠ۨ");
                    } else {
                        iM643 = (C0017.f10 ^ C0015.f6) ^ (-1752659);
                    }
                    break;
                case 1755587:
                    if ((C0014.f3 | (C0013.f2 / 7902)) <= 0) {
                        C0017.f10 = 83;
                        str12 = "ۣ۠۟";
                        iM643 = C0017.m657(str12);
                    } else {
                        iM643 = (C0015.f6 * C0017.f10) ^ (-1253104);
                    }
                    break;
                case 1755588:
                    if (C0014.f3 <= 0) {
                        iM643 = C0014.m221("ۨ۠");
                    } else {
                        str19 = "۟ۨۨ";
                        iM643 = C0013.m152(str19);
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
