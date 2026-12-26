package com.github.tvbox.osc.ui.activity;

import p_0010.O_0002;
import p_0012.O_0006;
import p_0004.O_0007;
import p_0015.O_0017;
import p_0033.O_0005;
import p_0063.O_0003;
import p_0060.O_0009;
import p_0060.O_0008;
import p_0060.O_0010;
import p_0060.O_0014;
import p_0037.O_0025;
import p_0037.O_0026;
import p_0037.O_0075;
import p_0037.O_0048;
import p_0023.O_0011;
import p_0023.O_0018;
import p_0023.O_0028;
import p_0023.O_0030;
import p_0023.O_0050;
import p_0023.O_0061;
import p_0056.O_0012;
import android.animation.ObjectAnimator;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.ui.CaptionStyleCompat;
import androidx.media3.ui.SubtitleView;
import com.android.cast.dlna.dmc.DLNACastService;
import com.android.cast.dlna.dmr.DLNARendererService;
import com.bumptech.glide.manager.O_0013;
import com.east.android.zlive.ZLives;
import com.forcetech.service.PxpUtil;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.base.O_0001;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.bean.Appoint;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.C0016;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.github.tvbox.osc.ui.dialog.O_0022;
import com.github.tvbox.osc.ui.dialog.O_0020;
import com.github.tvbox.osc.ui.dialog.O_0051;
import com.github.tvbox.osc.ui.dialog.O_0033;
import com.github.tvbox.osc.ui.dialog.O_0042;
import com.github.tvbox.osc.ui.dialog.O_0023;
import com.github.tvbox.osc.ui.dialog.O_0056;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.nagasoft.player.UrlChanged;
import com.nagasoft.player.VJPlayer;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsReaderView;
import com.warkiz.widget.IndicatorSeekBar;
import defpackage.spyp;
import defpackage.zy;
import fi.iki.elonen.O_0004;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.regex.Matcher;
import me.jessyan.autosize.utils.AutoSizeUtils;
import okhttp3.WebSocket;
import okhttp3.dnsoverhttps.DnsOverHttps;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.types.DeviceType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import xyz.doikki.videoplayer.controller.BaseVideoController;
import xyz.doikki.videoplayer.player.BaseVideoView;
import xyz.doikki.videoplayer.player.ProgressManager;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class LivePlayActivity extends O_0001 implements UrlChanged, O_0006, ServiceConnection {

    /* JADX INFO: renamed from: O_0094, reason: collision with root package name */
    public static String f2957O_0094 = "";

    /* JADX INFO: renamed from: O_0069, reason: collision with root package name */
    public static O_0015 f2958O_0069;
    public static O_0042 O_0082;

    /* JADX INFO: renamed from: O_0064, reason: collision with root package name */
    public static O_0033 f2959O_0064;

    /* JADX INFO: renamed from: O_0092, reason: collision with root package name */
    public static SubtitleView f2960O_0092;

    /* JADX INFO: renamed from: O_0077, reason: collision with root package name */
    public static HashSet f2961O_0077;

    /* JADX INFO: renamed from: O_0100, reason: collision with root package name */
    public static Bitmap f2962O_0100;

    /* JADX INFO: renamed from: O_0101, reason: collision with root package name */
    public static String f2963O_0101;

    /* JADX INFO: renamed from: O_0117, reason: collision with root package name */
    public static Drawable f2964O_0117;

    /* JADX INFO: renamed from: O_0126, reason: collision with root package name */
    public static ColorDrawable f2965O_0126;

    /* JADX INFO: renamed from: O_0113, reason: collision with root package name */
    public static int f2966O_0113;

    /* JADX INFO: renamed from: O_0046, reason: collision with root package name */
    public static int f2967O_0046;

    /* JADX INFO: renamed from: O_0074, reason: collision with root package name */
    public static int f2968O_0074;

    /* JADX INFO: renamed from: O_0105, reason: collision with root package name */
    public static boolean f2969O_0105;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static short[] f4short;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public VideoView f2970O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0003 f2971O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f2972O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f2973O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f2974O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public TextView f2975O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public O_0007 f2976O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f2977O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public LinearLayout f2978O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public LinearLayout f2979O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public ImageView f2980O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public TextView f2981O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public TextView f2982O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public TextView f2983O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public TextView f2984O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public TextView f2985O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public TextView f2986O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public TextView f2987O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public TextView f2988O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public TextView f2989O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public LinearLayout f2990O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public TextClock f2991O_0031;
    public LinearLayout O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public View f2992O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public TextView f2993O_0028;
    public TextView O_0029;

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public LinearLayout f2994O_0030;

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public View f2995O_0038;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public ProgressBar f2996O_0041;

    /* JADX INFO: renamed from: O_0055, reason: collision with root package name */
    public TextView f2997O_0055;

    /* JADX INFO: renamed from: O_0043, reason: collision with root package name */
    public TextView f2998O_0043;

    /* JADX INFO: renamed from: O_0032, reason: collision with root package name */
    public TextView f2999O_0032;

    /* JADX INFO: renamed from: O_0035, reason: collision with root package name */
    public TextView f3000O_0035;

    /* JADX INFO: renamed from: O_0053, reason: collision with root package name */
    public boolean f3001O_0053;

    /* JADX INFO: renamed from: O_0050, reason: collision with root package name */
    public DisplayMetrics f3002O_0050;

    /* JADX INFO: renamed from: O_0061, reason: collision with root package name */
    public TextView f3003O_0061;

    /* JADX INFO: renamed from: O_0083, reason: collision with root package name */
    public TextView f3004O_0083;

    /* JADX INFO: renamed from: O_0045, reason: collision with root package name */
    public O_0022 f3005O_0045;

    /* JADX INFO: renamed from: O_0086, reason: collision with root package name */
    public DLNARendererService f3006O_0086;

    /* JADX INFO: renamed from: O_0057, reason: collision with root package name */
    public O_0008 f3007O_0057;

    /* JADX INFO: renamed from: O_0070, reason: collision with root package name */
    public p_0015.O_0008 f3008O_0070;

    /* JADX INFO: renamed from: O_0084, reason: collision with root package name */
    public O_0010 f3009O_0084;

    /* JADX INFO: renamed from: O_0075, reason: collision with root package name */
    public ObjectAnimator f3010O_0075;

    /* JADX INFO: renamed from: O_0051, reason: collision with root package name */
    public long f3011O_0051;

    /* JADX INFO: renamed from: O_0071, reason: collision with root package name */
    public O_0010 f3012O_0071;

    /* JADX INFO: renamed from: O_0033, reason: collision with root package name */
    public boolean f3013O_0033;

    /* JADX INFO: renamed from: O_0073, reason: collision with root package name */
    public O_0010 f3014O_0073;

    /* JADX INFO: renamed from: O_0076, reason: collision with root package name */
    public O_0010 f3015O_0076;

    /* JADX INFO: renamed from: O_0063, reason: collision with root package name */
    public Map f3016O_0063;

    /* JADX INFO: renamed from: O_0039, reason: collision with root package name */
    public HashMap f3017O_0039;

    /* JADX INFO: renamed from: O_0042, reason: collision with root package name */
    public VJPlayer f3018O_0042;

    /* JADX INFO: renamed from: O_0047, reason: collision with root package name */
    public ZLives f3019O_0047;

    /* JADX INFO: renamed from: O_0060, reason: collision with root package name */
    public p_0023.O_0015 f3020O_0060;

    /* JADX INFO: renamed from: O_0037, reason: collision with root package name */
    public O_0010 f3021O_0037;

    /* JADX INFO: renamed from: O_0044, reason: collision with root package name */
    public O_0010 f3022O_0044;

    /* JADX INFO: renamed from: O_0023, reason: collision with root package name */
    public p_0060.O_0001 f3023O_0023;

    /* JADX INFO: renamed from: O_0056, reason: collision with root package name */
    public O_0009 f3024O_0056;

    /* JADX INFO: renamed from: O_0089, reason: collision with root package name */
    public O_0014 f3025O_0089;

    /* JADX INFO: renamed from: O_0091, reason: collision with root package name */
    public int f3026O_0091;

    static {
        String str;
        int iM152 = C0013.m152("۠ۥۣ");
        staticInitLoop: while (true) {
            switch (iM152) {
                case 1747838:
                    f4short = new short[]{1869, 1797, 1869, 720, 710, 709, 737, 748, 744, 749, 748, 763, 762, 954, 957, 929, 934, 2599, 2619, 2614, 2606, 2610, 2597, 2739, 2730, 2746, 2742, 2749, 2748, 548, 564, 566, 571, 562, 1197, 1198, 1199, 1189, 1184, 680, 693, 674, 687, 696, 683, 672, 702, 3074, 3103, 3097, 3086, 3083, 2166, 2166, 2166, 2166, 2082, 2114, 2114, 2082, 2155, 2155, 1030, 1043, 1028, 1052, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL, 1026, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL, 1035, 1030, 1052, 1037, 1046, 1039, 1039, 2708, 2690, 2699, 2690, 2692, 2707, 2791, 2733, 2740, 2728, 2729, 2712, 2723, 2726, 2739, 2726, 2791, 2689, 2709, 2696, 2698, 2791, 2722, 2743, 2720, 2712, 2723, 2726, 2739, 2726, 2791, 2704, 2703, 2690, 2709, 2690, 2791, 2724, 2735, 2726, 2729, 2729, 2722, 2731, 2712, 2732, 2722, 2750, 2791, 2810, 2791, 2808, 700, 697, 678, 693, 655, 693, 672, 695, 655, 700, 697, 675, 676, 1685, 1664, 1665, 3283, 3294, 3278, 3271, 2152, 2110, 2091, 2090, 326, 271, 274, 1434, 1496, 1501, 1480, 1497, 1409, 651, 668, 670, 292, 339, 3159, 3165, 3140, 3131, 3112, 3114, 3104, 3104, 700, 681, 678, 682, 674, 698, 2676, 2667, 2670, 2683, 2666, 2674, 3036, 2944, 2955, 3038, 3173, 3174, 3170, 3168, 529, 529, 529, 529, 549, 549, 524, 524, 1022, 930, 937, 928, 943, 943, 932, 941, 1020, 2166, 2167, 2145, 2161, 2724, 2734, 2722, 2723, 1863, 1878, 1841, 1846, 763, 1703, 1701, 1720, 1712, 1701, 1718, 1722, 28308, 28150, 27609, -30746, 18423, 26745, 2396, 2391, 2398, 2385, 2385, 2394, 2387, 2400, 2385, 2398, 2386, 2394, 769, 772, 785, 768, 260, 259, 278, 261, 259, 1981, 1974, 1980, 2051, 2078, 2051, 2075, 2066, 1283, 1302, 1281, 1337, 1282, 1287, 1298, 1287, 1151, 1130, 1128, 1086, 933, 943, 943, 970, 971, 962, 973, 961, 25723, 26393, 24886, -29431, 19736, 25238, 31637, 22594, -31319, 29125, 1479, 1499, 1473, 1478, 1495, 1489, 967, -28883, 23387, 23943, 27149, 1366, 1371, 1353, 1358, 1381, 1366, 1371, 1352, 1373, 1375, 1381, 1366, 1363, 1356, 1375, 1381, 1373, 1352, 1365, 1359, 1354, 1381, 1363, 1364, 1374, 1375, 1346, 1752, 1749, 1735, 1728, 1771, 1752, 1757, 1730, 1745, 1771, 1747, 1734, 1755, 1729, 1732, 1771, 1757, 1754, 1744, 1745, 1740, 2198, 2203, 2185, 2190, 2213, 2198, 2195, 2188, 2207, 2213, 2201, 2194, 2203, 2196, 2196, 2207, 2198, 2213, 2195, 2196, 2206, 2207, 2178, 897, 927, 897, 30144, -31088, 2852, 1294, 1283, 1297, 1302, 1341, 1294, 1291, 1300, 1287, 1341, 1285, 1296, 1293, 1303, 1298, 1341, 1291, 1292, 1286, 1287, 1306, 705, 716, 734, 729, 754, 705, 708, 731, 712, 754, 718, 709, 716, 707, 707, 712, 705, 754, 708, 707, 713, 712, 725, 3168, 3181, 3199, 3192, 3155, 3168, 3181, 3198, 3179, 3177, 3155, 3168, 3173, 3194, 3177, 3155, 3179, 3198, 3171, 3193, 3196, 3155, 3173, 3170, 3176, 3177, 3188, 2463, 2498, 2526, 2500, 2499, 2514, 2516, 1134, 1136, 1134, 30958, -29762, 2861, 22895, -26862, 18459, 26517, 28661, 23623, 22876, 28603, 28863, 23157, 24962, 22288, -26259, -25350, 22307, 2484, 2484, 2487, 2487, 2486, 2486, 2481, 2481, 2480, 2480, 2483, 2483, 2482, 2482, 2493, 2493, 2492, 2492, 2485, 2485, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25350, 22307, -25922, -30239, 24542, 25641, 21179, -25402, -26287, 21128, 3103, 3103, 3100, 3100, 3101, 3101, 3098, 3098, 3099, 3099, 3096, 3096, 3097, 3097, 3094, 3094, 3095, 3095, 3102, 3102, -26287, 21128, -26287, 21128, -26287, 21128, -26287, 21128, -26287, 21128, -26287, 21128, -26287, 21128, 1288, 1777, 1305, 1006, 995, 995, 976, 999, 1002, 1006, 1003, 1002, 1021, 1020, 976, 999, 1006, 1020, 999, 994, 1006, 1023, 1207, 1195, 1190, 1214, 1186, 1205, 1167, 1190, 1204, 1199, 1162, 1190, 1207, 1225, 1237, -29938, 31468, 26452, 24034, 549, 514, 542, 537, 1335, 1281, 1281, 1295, 1318, 1285, 1287, 1295, 1329, 1302, 1288, 21381, 24677, 27996, -29027, 30087, 26590, 1603, 1615, 1614, 1620, 1605, 1624, 1620, 27861, 29649, 30138, -25868, 2515, 2497, 2502, 2514, 2509, 2497, 2515, 2243, 2261, 2256, 2255, 2268, 3061, 3050, 3047, 3046, 3052, 1231, 1235, 1236, 1226, 822, 818, 815, 813, 1550, 1607, 1550, 1842, 1914, 1842, 1814, 1873, 1814, 695, 753, 695, 2623, 2682, 2623, 879, 811, 879, 1451, 1512, 1451, 698, 760, 698, 1082, 1064, 1071, 1083, 1060, 1064, 1082, 1143, 1122, 1122, 1125, 1085, 1070, 1143, 1122, 1122, 1073, 1056, 1058, 1071, 1060, 1057, 1064, 1143, 1122, 1122, 1124, 1138, 1125, 1061, 1081, 1081, 1085, 1123, 1127, 1124, 3103, 3133, 3112, 3131, 3134, 3134, 3123, 3197, 3175, 3196, 3170, 3186, 3194, 3077, 3131, 3132, 3126, 3133, 3109, 3105, 3186, 3100, 3078, 3186, 3171, 3170, 3196, 3170, 3177, 3186, 3077, 3131, 3132, 3172, 3174, 3177, 3186, 3114, 3172, 3174, 3195, 3186, 3091, 3106, 3106, 3134, 3127, 3077, 3127, 3120, 3097, 3131, 3110, 3197, 3175, 3169, 3173, 3196, 3169, 3172, 3186, 3194, 3097, 3098, 3078, 3103, 3102, 3198, 3186, 3134, 3131, 3129, 3127, 3186, 3093, 3127, 3121, 3129, 3133, 3195, 3186, 3089, 3130, 3104, 3133, 3135, 3127, 3197, 3171, 3169, 3169, 3196, 3170, 3196, 3170, 3196, 3170, 3186, 3073, 3123, 3124, 3123, 3104, 3131, 3197, 3175, 3169, 3173, 3196, 3169, 3172, 3134, 3132, 3121, 3130, 3135, 3126, 3177, 3196, 3196, 1935, 1965, 1976, 1963, 1966, 1966, 1955, 2029, 2039, 2028, 2034, 2018, 2026, 1934, 1963, 1964, 1975, 1978, 2041, 2018, 1923, 1964, 1958, 1968, 1965, 1963, 1958, 2018, 2035, 2038, 2041, 2018, 1938, 1963, 1978, 1959, 1966, 2018, 2037, 2027, 2018, 1923, 1970, 1970, 1966, 1959, 1941, 1959, 1952, 1929, 1963, 1974, 2029, 2039, 2033, 2037, 2028, 2033, 2036, 2018, 2026, 1929, 1930, 1942, 1935, 1934, 2030, 2018, 1966, 1963, 1961, 1959, 2018, 1925, 1959, 1953, 1961, 1965, 2027, 2018, 1921, 1962, 1968, 1965, 1967, 1959, 2029, 2035, 2032, 2034, 2028, 2034, 2028, 2034, 2028, 2034, 2018, 1935, 1965, 1952, 1963, 1966, 1959, 2018, 1937, 1955, 1956, 1955, 1968, 1963, 2029, 2039, 2033, 2037, 2028, 2033, 2036, 2952, 2990, 3000, 2991, 3056, 2972, 3002, 3000, 2995, 2985, 1557, 1560, 1564, 1561, 1560, 1551, 1550, 2315, 2327, 2330, 2306, 2334, 2313, 787, 801, 806, 786, 813, 801, 819, -26694, 24801, -30041, 25812, 23157, -29087, 868, 1723, 1791, 1761, 
                    1709, 1723, 1790, 1767, 1723, 443, 421, 489, 511, 416, 425, 511, 433, 501, 491, 423, 435, 500, 493, 497, 496, 433, 523, 533, 601, 589, 522, 531, 527, 526, 602, 591, 591, 1732, 1747, 1756, 18514, 25528, 26006, 1701, 1700, 18546, 18588, 25729, 1729, 1789, 1735, 1787, 1782, 1774, 1778, 1765, 28783, 22500, 1755, 1790, 1781, 1764, 18586, 24015, 20927, 27772, 28785, 2867, 2869, 2851, 2841, 2869, 2870, 2851, 2851, 2850, 2879, 2841, 2853, 2858, 2855, 2869, 2869, 2858, 2857, 2855, 2850, 2851, 2868, 2294, 2288, 2278, 2268, 2279, 2278, 2299, 2287, 2284, 2274, 2279, 2278, 2289, 2268, 2288, 2278, 2289, 2293, 2282, 2272, 2278, 2469, 2260, 2687, 2670, 2675, 2687, 2596, 2659, 2687, 2662, 2663, 964, 898, 901, 911, 910, 915, 965, 899, 927, 902, 903, 1269, 1193, 1198, 1187, 1206, 1215, 1268, 1209, 1193, 1193, 1713, 1696, 1725, 1713, 1770, 1702, 1718, 1718, 2125, 2071, 2059, 2124, 2049, 2065, 2065, 2595, 2662, 2685, 2681, 2665, 2686, 2677, 2594, 2662, 2687, 1917, 1900, 1900, 1904, 1909, 1919, 1917, 1896, 1909, 1907, 1906, 1843, 1892, 1841, 1910, 1917, 1898, 1917, 1903, 1919, 1902, 1909, 1900, 1896, 2672, 2604, 2620, 2605, 2614, 2607, 2603, 2673, 2613, 2604, 844, 773, 770, 789, 778, 768, 780, 781, 845, 778, 768, 780, 1388, 1384, 1380, 1378, 1376, 1322, 1405, 1320, 1388, 1382, 1386, 1387, 2959, 3024, 3026, 3017, 3027, 3021, 2958, 3018, 3027, 2860, 2931, 2929, 2922, 2928, 2926, 2908, 2921, 2914, 2933, 2914, 2928, 2912, 2929, 2922, 2931, 2935, 2861, 2921, 2928, 2776, 2695, 2693, 2718, 2692, 2714, 2728, 2691, 2712, 2714, 2712, 2693, 2693, 2712, 2688, 2777, 2708, 2692, 2692, 2443, 2516, 2518, 2509, 2519, 2505, 2555, 2506, 2513, 2505, 2502, 2497, 2518, 2519, 2442, 2510, 2519, 2413, 2354, 2352, 2347, 2353, 2351, 2333, 2350, 2347, 2348, 2343, 2333, 2348, 2359, 2351, 2336, 2343, 2352, 2353, 2412, 2337, 2353, 2353, 2899, 2847, 2835, 2840, 2841, 2851, 2836, 2837, 2843, 2836, 2832, 2837, 2843, 2836, 2824, 2898, 2838, 2831, 2232, 2212, 2212, 2208, 2282, 2303, 2303, 2571, 1913, 1875, 1874, 1856, 1803, 1822, 2674, 25536, 31940, 24584, -28662, 28098, 23281, -28441, -29167, 2586, 2571, 2571, 2580, 2578, 2581, 2575, 2582, 2590, 2581, 2575, 22399, -26485, -26476, 22894, 27842, 28879, 22746, 27230, 18263, 25206, -31101, 24457, -25479, -26281, 22701, 19134, 26048, 19375, 19125, -32428, 30084, -25885, -28013, 1954, 1971, 1971, 30123, 24783, -1799, 766, 766, 2836, -31631, 17896, 17883, 17541, 26197, -32565, 2836, 29343, 24700, -25536, 26571, 17505, 32310, 22740, 24152, 17668, 32310, -25846, 32207, 28566, 2997, 3001, 3000, 2978, 2995, 2990, 2978, 1506, 1476, 1491, 1474, 1490, 1475, 1496, 1491, 1492, 1475, 1425, 1477, 1502, 1425, 1476, 1503, 1475, 1492, 1494, 1496, 1474, 1477, 1492, 1475, 1425, 1478, 1488, 1474, 1425, 1503, 1502, 1477, 1425, 1475, 1492, 1494, 1496, 1474, 1477, 1492, 1475, 1492, 1493, 1425, 1491, 1492, 1495, 1502, 1475, 1492, 1419, 1425, 2584, 2575, 2605, 2571, 2584, 2583, 2570, 2569, 2582, 2571, 2573, 2618, 2582, 2583, 2573, 2571, 2582, 2581, 22700, 24402, 20653, 30261};
                    if (C0014.f3 + (C0015.f6 / (-4710)) <= 0) {
                    }
                    iM152 = C0015.m552("ۥۤۦ");
                    break;
                case 1748766:

                case 1751743:
                    if (C0013.f2 - (C0013.f2 | (-5461)) >= 0) {
                        C0013.m114();
                        str = "ۤ۟ۧ";
                    } else {
                        str = "۠ۥۣ";
                    }
                    iM152 = C0013.m152(str);
                    break;
                case 1752615:
                    f2961O_0077 = new HashSet();
                    iM152 = (C0015.f6 + C0015.f6) ^ (-1747220);
                    break staticInitLoop;
                default:
                    break staticInitLoop;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    public LivePlayActivity() {
        String str;
        String str2;
        String str3;
        String str4;
        int i = 20;
        int i2 = 2;
        int i3 = 0;
        int iM643 = C0016.m643("ۣۥۢ");
        while (true) {
            switch (iM643) {
                case 56328:
                    this.f2976O_0007 = new O_0007(i);
                    iM643 = C0015.f6 + C0016.f9 + 1755863;
                    break;
                case 56384:
                    return;
                case 1746849:
                    this.f3011O_0051 = 0L;
                    if (C0015.f6 / (C0016.f9 + 8176) == 0) {
                        iM643 = C0014.m221("۟ۨ۟");
                    } else {
                        C0015.m553();
                        iM643 = C0016.m643("ۡۤ۠");
                    }
                    break;
                case 1746966:
                    this.f3012O_0071 = new O_0010(this, 1);
                    iM643 = (C0013.f2 * C0016.f9) + 1922850;
                    break;
                case 1748648:
                    this.f3009O_0084 = new O_0010(this, i3);
                    if (C0016.f9 * (C0017.f10 % (-63)) > 0) {
                        str2 = "۟ۤۦ";
                        iM643 = C0015.m552(str2);
                    } else {
                        C0013.f2 = 87;
                        iM643 = C0013.m152("ۥۡۦ");
                    }
                    break;
                case 1748702:
                    this.f3014O_0073 = new O_0010(this, i2);
                    if (C0013.m114() <= 0) {
                        C0013.f2 = 20;
                        iM643 = C0015.m552("ۡۥۦ");
                    } else {
                        iM643 = C0017.f10 + C0015.f6 + 1754368;
                    }
                    break;
                case 1748765:
                    this.f3022O_0044 = new O_0010(this, 5);
                    if (C0013.f2 < 0) {
                        iM643 = C0013.m152("ۥۡۦ");
                    } else {
                        C0017.f10 = 91;
                        iM643 = C0014.m221("۟ۨ۟");
                    }
                    break;
                case 1748802:
                    if (C0013.f2 - (C0013.f2 * (-4237)) >= 0) {
                        C0015.m553();
                        str4 = "۠ۢۨ";
                        iM643 = C0016.m643(str4);
                    } else {
                        iM643 = C0017.m657("ۣۥۢ");
                    }
                    break;
                case 1749762:
                    this.f2974O_0008 = 0;
                    if (C0016.m649() >= 0) {
                        C0017.m696();
                        iM643 = C0014.m221("ۢۥۥ");
                    } else {
                        str3 = "۠ۨ";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1750720:
                    this.f2972O_0005 = new ArrayList();
                    if (C0017.f10 + (C0016.f9 - 6291) >= 0) {
                        C0014.f3 = 43;
                        iM643 = C0017.m657("ۨۢۥ");
                    } else {
                        str = "ۥۣۧ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1751532:
                    this.f3021O_0037 = new O_0010(this, 4);
                    iM643 = C0016.m643("ۡۤ۠");
                    break;
                case 1751619:
                    this.f3007O_0057 = new O_0008(this, i3);
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        str3 = "ۥۣۧ";
                        iM643 = C0017.m657(str3);
                    } else {
                        iM643 = (C0015.f6 - C0014.f3) + 1749986;
                    }
                    break;
                case 1752460:
                    this.f3024O_0056 = new O_0009(this);
                    if ((C0017.f10 ^ (C0016.f9 / (-2147))) <= 0) {
                        C0015.m553();
                        iM643 = C0016.m643("ۣۥۢ");
                    } else {
                        iM643 = C0013.m152("ۦۢۧ");
                    }
                    break;
                case 1752522:
                    this.f3023O_0023 = new p_0060.O_0001(this, i2);
                    if ((C0014.f3 | (C0015.f6 + 5586)) <= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("ۡۢ۟");
                    } else {
                        str2 = "ۥ۟ۦ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1752585:
                    this.f2973O_0009 = 0;
                    if (C0014.f3 <= 0) {
                        str2 = "ۥ۟ۦ";
                        iM643 = C0015.m552(str2);
                    } else {
                        iM643 = (C0013.f2 % C0014.f3) ^ (-1749644);
                    }
                    break;
                case 1753515:
                    this.f3026O_0091 = -1;
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 50;
                        str = "ۣۤۢ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = C0015.f6 + C0017.f10 + 56338;
                    }
                    break;
                case 1754414:
                    this.f3015O_0076 = new O_0010(this, 3);
                    if (C0013.f2 >= 0) {
                        iM643 = C0014.m221("ۦۢۧ");
                    } else {
                        str4 = "ۨۢۥ";
                        iM643 = C0016.m643(str4);
                    }
                    break;
                case 1755435:
                    this.f3017O_0039 = new HashMap();
                    if (C0013.f2 >= 0) {
                    }
                    iM643 = C0017.m657("ۤ۠ۨ");
                    break;
                case 1755530:
                    this.f2977O_0012 = 0;
                    str4 = "ۣۤۢ";
                    iM643 = C0016.m643(str4);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public static void O_0014(LivePlayActivity livePlayActivity) {
        String str;
        String str2;
        String strM350;
        String str3;
        String str4;
        int iM221 = C0014.m221("ۧۥۢ");
        TextView textView = null;
        String str5 = null;
        StringBuilder sb = null;
        while (true) {
            switch (iM221) {
                case 56412:
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۥۢ");
                    } else {
                        str = "ۣۢۢ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 56477:
                    if (C0017.m712(livePlayActivity)) {
                        C0013.m131(C0016.m591(livePlayActivity), m405(C0013.m101(livePlayActivity)));
                        if (C0016.f9 <= 0) {
                            C0016.m649();
                            iM221 = C0014.m221("ۦۨۢ");
                        } else {
                            iM221 = (C0017.f10 ^ C0013.f2) + 1749377;
                        }
                    } else if (C0013.f2 >= 0) {
                        iM221 = C0013.m152("ۣۨۤ");
                    } else {
                        str4 = "ۦۨۢ";
                        iM221 = C0017.m657(str4);
                    }
                    break;
                case 56539:
                    if (C0013.f2 >= 0) {
                        iM221 = C0013.m152("ۣۨۤ");
                    } else {
                        str4 = "ۦۨۢ";
                        iM221 = C0017.m657(str4);
                    }
                    break;
                case 1746815:
                    strM350 = str5;
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        str3 = "ۣ۠ۥ";
                        iM221 = C0016.m643(str3);
                        str5 = strM350;
                    } else {
                        iM221 = 1751746 + (C0016.f9 / C0016.f9);
                        str5 = strM350;
                    }
                    break;
                case 1746910:
                    if (m405(C0013.m101(livePlayActivity)) != null && m392() != 0) {
                        str2 = "ۥۢ";
                        iM221 = C0014.m221(str2);
                    } else if (C0013.f2 >= 0) {
                        iM221 = C0013.m152("ۣۨۤ");
                    } else {
                        str4 = "ۦۨۢ";
                        iM221 = C0017.m657(str4);
                    }
                    break;
                case 1746939:
                    return;
                case 1746970:
                    if (C0016.f9 * (C0014.f3 - 1583) >= 0) {
                        C0014.f3 = 89;
                        str = "ۥۧۢ";
                    } else {
                        str = "ۧۥۢ";
                    }
                    iM221 = C0016.m643(str);
                    break;
                case 1747712:
                    C0017.m716(sb, C0014.m239(m359(), 3, 3, 662));
                    C0013.m131(textView, C0014.m231(sb));
                    if (C0015.f6 * (C0017.f10 - 3079) <= 0) {
                        C0016.f9 = 65;
                        iM221 = C0017.m657("۠ۢۦ");
                    } else {
                        iM221 = (C0017.f10 ^ C0015.f6) + 1748945;
                    }
                    break;
                case 1747748:
                case 1752491:
                    str = "ۢۧۦ";
                    iM221 = C0016.m643(str);
                    break;
                case 1748676:
                    C0013.m107(C0016.m591(livePlayActivity), 0);
                    iM221 = (C0013.f2 | C0016.f9) ^ (-56414);
                    break;
                case 1748767:
                    str3 = "ۥۤۤ";
                    strM350 = str5;
                    iM221 = C0016.m643(str3);
                    str5 = strM350;
                    break;
                case 1748858:
                    if (C0017.m712(livePlayActivity)) {
                        TextView textViewM622 = C0016.m622(livePlayActivity);
                        iM221 = C0016.m643("ۥۣ۟");
                        textView = textViewM622;
                    } else {
                        str3 = "ۥۤۤ";
                        strM350 = str5;
                        iM221 = C0016.m643(str3);
                        str5 = strM350;
                    }
                    break;
                case 1748866:
                    if (!C0017.m712(livePlayActivity)) {
                        strM350 = str5;
                        if (C0016.f9 <= 0) {
                            C0016.m649();
                            str3 = "ۣ۠ۥ";
                            iM221 = C0016.m643(str3);
                            str5 = strM350;
                        } else {
                            iM221 = 1751746 + (C0016.f9 / C0016.f9);
                            str5 = strM350;
                        }
                    } else {
                        C0013.m131(C0016.m642(livePlayActivity), str5);
                        str2 = "ۣۣۨ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1748893:
                    C0013.m107(C0016.m622(livePlayActivity), 0);
                    if (C0014.f3 / (C0016.f9 * (-3982)) != 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۥۤۤ");
                    } else {
                        iM221 = (C0013.f2 ^ C0015.f6) + 1749882;
                    }
                    break;
                case 1749667:
                case 1752708:
                    iM221 = (C0014.f3 ^ C0016.f9) ^ 1746034;
                    break;
                case 1749825:
                    if (m356(C0013.m101(livePlayActivity)) == 0 || m392() == 0) {
                        str3 = "ۥۤۤ";
                        strM350 = str5;
                        iM221 = C0016.m643(str3);
                        str5 = strM350;
                    } else if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("ۥ۠ۦ");
                    } else {
                        iM221 = (C0016.f9 * C0015.f6) + 2091408;
                    }
                    break;
                case 1750537:
                    if ((C0015.f6 | C0014.f3 | 3797) >= 0) {
                        C0013.f2 = 48;
                        iM221 = C0017.m657("ۣۣ۟");
                    } else {
                        str2 = "ۤۧ۠";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1750664:
                    C0013.m107(C0016.m642(livePlayActivity), 0);
                    iM221 = (C0016.f9 | (C0016.f9 + (-4954))) >= 0 ? C0015.m552("ۧۥۢ") : (C0013.f2 | C0015.f6) ^ (-1753954);
                    break;
                case 1751741:
                case 1753605:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        str4 = "ۨۨ۠";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = (C0015.f6 | C0017.f10) + 1746913;
                    }
                    break;
                case 1751747:
                    C0013.m107(C0016.m642(livePlayActivity), 8);
                    if (C0017.f10 <= 0) {
                        C0017.f10 = 11;
                        str2 = "ۡۤۢ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0014.f3 * C0015.f6) + 2186150;
                    }
                    break;
                case 1752457:
                    StringBuilder sb2 = new StringBuilder();
                    C0013.m119(sb2, m356(C0013.m101(livePlayActivity)));
                    if ((C0016.f9 ^ (C0016.f9 / (-3555))) <= 0) {
                        C0013.m114();
                        iM221 = C0017.m657("ۤۧۦ");
                        sb = sb2;
                    } else {
                        iM221 = C0016.f9 + C0015.f6 + 1748045;
                        sb = sb2;
                    }
                    break;
                case 1752613:
                    C0013.m107(C0016.m622(livePlayActivity), 8);
                    iM221 = C0013.m114() <= 0 ? C0013.m152("ۥۣ۟") : C0013.m152("۟ۦۥ");
                    break;
                case 1753696:
                    C0013.m107(C0016.m591(livePlayActivity), 8);
                    iM221 = (C0013.f2 - C0017.f10) + 1748154;
                    break;
                case 1753697:
                    if (C0017.f10 - (C0017.f10 ^ (-6825)) > 0) {
                        str = "۠ۢۦ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 1754564:
                    strM350 = m350(C0013.m101(livePlayActivity));
                    if (C0014.m216(C0013.m171(m359(), 0, 3, 1917), strM350)) {
                        if (C0016.f9 <= 0) {
                            C0016.m649();
                            str3 = "ۣ۠ۥ";
                            iM221 = C0016.m643(str3);
                            str5 = strM350;
                        } else {
                            iM221 = 1751746 + (C0016.f9 / C0016.f9);
                            str5 = strM350;
                        }
                    } else if (C0014.f3 % (C0014.f3 - 3547) <= 0) {
                        iM221 = C0016.m643("ۣ۟ۧ");
                        str5 = strM350;
                    } else {
                        str = "ۡۧۨ";
                        str5 = strM350;
                        iM221 = C0016.m643(str);
                    }
                    break;
                default:
                    return;
            }
        }
    }

    public static void O_0013() {
        m301(C0016.m582());
    }

    /* JADX WARN: Code duplicated, block: B:130:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:262:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x054a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0471 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0517 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0271  */
    /* JADX WARN: Code duplicated, block: B:90:0x0281  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0035. Please report as an issue. */
    public static Integer[] O_0015(int i) {
        int i2;
        int i3;
        Object obj;
        int i4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i5;
        String str7;
        int i6;
        String str8;
        int i7;
        String str9;
        int i8;
        int i9;
        String str10;
        String str11;
        String str12;
        int iM158 = 0;
        int iM556 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int iM98 = 0;
        int i22 = 0;
        int iM99 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int iM910 = 0;
        int i28 = 0;
        int i29 = 0;
        boolean zM713 = false;
        int i30 = 0;
        int iM152 = C0013.m152("ۣۣۤ");
        while (true) {
            switch (iM152) {
                case 56294:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 56;
                        iM152 = C0014.m221("ۡۥۦ");
                    } else {
                        iM152 = C0017.f10 + C0017.f10 + 1747934;
                    }
                    break;
                case 56383:
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 13;
                        iM152 = C0017.m657("ۧۦۥ");
                        i24 = iM158;
                    } else {
                        str4 = "ۧۨۢ";
                        i24 = iM158;
                        iM152 = C0016.m643(str4);
                    }
                    break;
                case 56505:
                    iM98 = C0013.m98(m376(m476())) - 1;
                    if (C0014.f3 - (C0016.f9 | (-6207)) > 0) {
                        str11 = "ۦ۠۟";
                        iM152 = C0016.m643(str11);
                    } else {
                        iM152 = C0013.m152("ۧۧ۟");
                    }
                    break;
                case 1746876:
                    if (C0016.f9 + (C0016.f9 - 2753) >= 0) {
                        C0017.f10 = 37;
                        str10 = "ۢۥۣ";
                        iM152 = C0016.m643(str10);
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) + 56505;
                    }
                    break;
                case 1746935:
                case 1750779:
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        str4 = "۟۟";
                        iM152 = C0016.m643(str4);
                    } else {
                        iM152 = (C0017.f10 + C0013.f2) ^ 1752167;
                    }
                    break;
                case 1747714:
                    if (C0014.m223() <= 0) {
                        str5 = "ۢۦۡ";
                        i19 = i15;
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0013.f2 - C0015.f6) + 1748420;
                        i19 = i15;
                    }
                    break;
                case 1747775:
                    if (zM713) {
                        i3 = i21;
                        if (C0016.m649() >= 0) {
                            C0017.f10 = 38;
                            obj = "ۢ۠ۧ";
                            i4 = i3;
                            iM152 = C0017.m657(obj);
                            i22 = i4;
                        } else {
                            iM152 = 1499919 + (C0016.f9 * C0014.f3);
                            i22 = i3;
                        }
                    } else if (C0017.m696() <= 0) {
                        C0015.f6 = 19;
                        iM152 = C0013.m152("ۡۧۧ");
                        i22 = i21;
                    } else {
                        iM152 = (C0013.f2 * C0015.f6) + 1446241;
                        i22 = i21;
                    }
                    break;
                case 1747872:
                    i16 = iM158;
                    iM152 = C0016.m643("ۣۢۧ");
                    break;
                case 1748673:
                    if (i20 >= 0) {
                        if (C0015.f6 >= 0) {
                            C0016.m649();
                            str4 = "۟۟";
                            iM152 = C0016.m643(str4);
                        } else {
                            iM152 = (C0017.f10 + C0013.f2) ^ 1752167;
                        }
                    } else if (!C0016.m598(C0013.m177())) {
                        i27 = iM158;
                        i26 = iM556;
                        iM152 = (C0015.f6 * C0017.f10) + 2388892;
                    } else {
                        str3 = "ۧۦۥ";
                        i27 = iM158;
                        i26 = iM556;
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1748764:
                    i14 = 0;
                    iM152 = (C0013.f2 + C0013.f2) ^ (-1749362);
                    break;
                case 1748765:
                    iM99 = C0013.m98(m455(m476(), i22)) - 1;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 63;
                        iM152 = C0013.m152("ۧۨۦ");
                    } else {
                        iM152 = C0015.m552("ۥ۠ۦ");
                    }
                    break;
                case 1748769:
                    i7 = i16 + 1;
                    if (i7 >= C0013.m98(m376(m476()))) {
                        i12 = 0;
                        i13 = !zM713 ? 1 : 0;
                        if (C0014.f3 % (C0014.f3 ^ (-9997)) <= 0) {
                            i11 = i7;
                            iM152 = C0017.m657("ۢ۟ۥ");
                        } else {
                            i11 = i7;
                            iM152 = (C0014.f3 % C0014.f3) + 1751585;
                        }
                    } else {
                        if (C0015.f6 * C0015.f6 * (-6716) <= 0) {
                            C0017.f10 = 23;
                            str12 = "ۤۧۧ";
                        } else {
                            str12 = "ۡۤ۟";
                        }
                        i11 = i7;
                        iM152 = C0014.m221(str12);
                    }
                    break;
                case 1748798:
                    iM152 = (C0015.f6 * C0017.f10) + 2388892;
                    break;
                case 1748801:
                    iM910 = 0;
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 21;
                        iM152 = C0016.m643("ۦۨۢ");
                        i28 = i18;
                        i29 = i19;
                    } else {
                        i28 = i18;
                        i29 = i19;
                        str8 = "ۦۦۢ";
                        iM152 = C0017.m657(str8);
                    }
                    break;
                case 1748865:
                    if (C0017.f10 <= 0) {
                        C0013.f2 = 67;
                        iM152 = C0017.m657("ۦۤ۠");
                    } else {
                        iM152 = (C0016.f9 * C0013.f2) + 1921923;
                    }
                    break;
                case 1749576:
                    C0013.m182(C0013.m142());
                    if (C0016.m557(i23, iM99)) {
                        i24 = i23;
                        i25 = iM99;
                        if (C0014.f3 + (C0013.f2 | 4874) <= 0) {
                            C0017.f10 = 90;
                            str9 = "ۣ۠۟";
                            iM152 = C0013.m152(str9);
                        } else {
                            iM152 = (C0014.f3 / C0015.f6) ^ 1754657;
                        }
                    } else if (C0014.f3 % (C0014.f3 % 3642) == 0) {
                        str10 = "ۤ۟ۥ";
                        i24 = i23;
                        i25 = iM99;
                        iM152 = C0016.m643(str10);
                    } else {
                        i8 = i23;
                        i9 = iM99;
                        iM152 = C0015.m552("ۤۥۦ");
                        i24 = i8;
                        i25 = i9;
                    }
                    break;
                case 1749602:
                    if ((C0016.f9 ^ (C0013.f2 ^ 7629)) >= 0) {
                        C0014.m223();
                        str2 = "۟ۥ";
                        i15 = i11;
                        iM152 = C0016.m643(str2);
                    } else {
                        iM152 = (C0017.f10 | C0015.f6) + 1752586;
                        i15 = i11;
                    }
                    break;
                case 1749762:
                    if (i10 >= C0013.m98(C0013.m110(iM158, iM556))) {
                        iM152 = (C0013.f2 % C0016.f9) ^ (-1754090);
                        i28 = iM556;
                        i19 = iM158;
                        iM910 = i10;
                    } else {
                        i28 = iM556;
                        iM910 = i10;
                        if (C0015.f6 >= 0) {
                            C0016.m649();
                            str4 = "۟۟";
                            iM152 = C0016.m643(str4);
                        } else {
                            iM152 = (C0017.f10 + C0013.f2) ^ 1752167;
                        }
                    }
                    break;
                case 1749764:
                    if (C0016.f9 * (C0016.f9 - 5563) >= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("ۢۨۢ");
                    } else {
                        iM152 = C0015.m552("ۥۤۢ");
                    }
                    break;
                case 1749789:
                    i7 = i11;
                    if (C0015.f6 * C0015.f6 * (-6716) <= 0) {
                        C0017.f10 = 23;
                        str12 = "ۤۧۧ";
                    } else {
                        str12 = "ۡۤ۟";
                    }
                    i11 = i7;
                    iM152 = C0014.m221(str12);
                    break;
                case 1749822:
                    i14 = i17 + 1;
                    if (i14 >= C0013.m98(m455(m476(), i16))) {
                        iM152 = C0014.m221("ۡۤۤ");
                        i15 = i16;
                    } else {
                        i15 = i16;
                        iM152 = (C0015.f6 / C0015.f6) ^ 1752582;
                    }
                    break;
                case 1750536:
                case 1750664:
                    iM152 = (C0015.f6 / C0015.f6) ^ 1752582;
                    break;
                case 1750782:
                    if (C0014.f3 <= 0) {
                        i5 = i27;
                        str7 = "ۥۤۨ";
                        i27 = i5;
                        i6 = i15;
                        iM152 = C0014.m221(str7);
                        i15 = i6;
                    } else {
                        iM152 = (C0017.f10 | C0016.f9) + 1749705;
                    }
                    break;
                case 1751498:
                    iM152 = (C0013.f2 % C0013.f2) + 1753575;
                    i26 = iM99;
                    break;
                case 1751585:
                    if (C0017.f10 * (C0015.f6 ^ 7658) >= 0) {
                        iM152 = C0013.m152("ۧۨۢ");
                        i15 = i13;
                        i14 = i12;
                    } else {
                        str7 = "ۣۧۢ";
                        i6 = i13;
                        i14 = i12;
                        iM152 = C0014.m221(str7);
                        i15 = i6;
                    }
                    break;
                case 1751591:
                    if (i21 >= 1) {
                        i3 = i22;
                        if (C0016.m649() >= 0) {
                            C0017.f10 = 38;
                            obj = "ۢ۠ۧ";
                            i4 = i3;
                            iM152 = C0017.m657(obj);
                            i22 = i4;
                        } else {
                            iM152 = 1499919 + (C0016.f9 * C0014.f3);
                            i22 = i3;
                        }
                    } else if (C0014.f3 - (C0016.f9 * (-5172)) > 0) {
                        str = "ۦ۟";
                        iM152 = C0014.m221(str);
                    } else {
                        C0016.m649();
                        iM152 = C0016.m643("ۣۢۧ");
                    }
                    break;
                case 1751619:
                    if (C0014.f3 + (C0013.f2 | 4874) <= 0) {
                        C0017.f10 = 90;
                        str9 = "ۣ۠۟";
                        iM152 = C0013.m152(str9);
                    } else {
                        iM152 = (C0014.f3 / C0015.f6) ^ 1754657;
                    }
                    break;
                case 1751620:
                    iM158 = C0013.m158();
                    iM556 = C0016.m556();
                    int iM259 = C0014.m259();
                    zM713 = C0017.m713(C0013.m177());
                    i30 = iM259;
                    iM152 = (C0013.f2 * C0013.f2) + 1599394;
                    break;
                case 1751685:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                    }
                    str = "ۥۡۨ";
                    i29 = i27;
                    iM152 = C0014.m221(str);
                    break;
                case 1752491:
                    if (C0013.f2 - (C0013.f2 + 9616) >= 0) {
                        C0014.f3 = 28;
                        iM152 = C0015.m552("ۡۤ۟");
                        i23 = i22;
                    } else {
                        obj = "ۢ۟ۥ";
                        i4 = i22;
                        i23 = i22;
                        iM152 = C0017.m657(obj);
                        i22 = i4;
                    }
                    break;
                case 1752524:
                    return new Integer[]{C0016.m621(i28), C0016.m621(iM910), C0016.m621(i29)};
                case 1752583:
                    C0013.m182(C0013.m142());
                    if (C0016.m557(i15, i14)) {
                        i16 = i15;
                        i2 = i14;
                        iM152 = (C0015.f6 | C0013.f2) + 1750079;
                        i17 = i2;
                    } else if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM152 = C0017.m657("ۢۥۧ");
                        i16 = i15;
                        i17 = i14;
                    } else {
                        iM152 = (C0015.f6 + C0016.f9) ^ (-1752877);
                        i16 = i15;
                        i17 = i14;
                    }
                    break;
                case 1752611:
                    int i31 = i30 - 1;
                    if (C0017.m696() <= 0) {
                        i20 = i31;
                        iM152 = C0017.m657("ۦۥۣ");
                        i28 = iM556;
                        i29 = iM158;
                        iM910 = i31;
                    } else {
                        i20 = i31;
                        i28 = iM556;
                        i29 = iM158;
                        iM910 = i31;
                        iM152 = C0017.m657("ۡۡۡ");
                    }
                    break;
                case 1752616:
                    i3 = i22;
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 38;
                        obj = "ۢ۠ۧ";
                        i4 = i3;
                        iM152 = C0017.m657(obj);
                        i22 = i4;
                    } else {
                        iM152 = 1499919 + (C0016.f9 * C0014.f3);
                        i22 = i3;
                    }
                    break;
                case 1752617:
                    C0013.m182(C0013.m142());
                    iM910 = C0013.m98(C0013.m110(i27, i26)) - 1;
                    if (C0016.m649() >= 0) {
                        iM152 = C0016.m643("ۦ۟");
                        i28 = i26;
                    } else {
                        i8 = i24;
                        i9 = i25;
                        i28 = i26;
                        iM152 = C0015.m552("ۤۥۦ");
                        i24 = i8;
                        i25 = i9;
                    }
                    break;
                case 1752672:
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 31;
                        iM152 = C0015.m552("۟ۧ۟");
                        i18 = i14;
                    } else {
                        str5 = "ۣ۠ۡ";
                        i18 = i14;
                        iM152 = C0013.m152(str5);
                    }
                    break;
                case 1753445:
                    if (C0017.f10 / (C0014.f3 - 8884) != 0) {
                        C0015.f6 = 43;
                        iM152 = C0015.m552("ۦ۠ۢ");
                        i22 = iM98;
                    } else {
                        str9 = "ۡۤ۠";
                        i22 = iM98;
                        iM152 = C0013.m152(str9);
                    }
                    break;
                case 1753448:
                    i2 = i17;
                    iM152 = (C0015.f6 | C0013.f2) + 1750079;
                    i17 = i2;
                    break;
                case 1753575:
                    i5 = i23;
                    str7 = "ۥۤۨ";
                    i27 = i5;
                    i6 = i15;
                    iM152 = C0014.m221(str7);
                    i15 = i6;
                    break;
                case 1753604:
                    if (i21 >= 0) {
                        if (C0016.f9 <= 0) {
                            C0013.m114();
                            iM152 = C0015.m552("ۥ۠ۦ");
                        } else {
                            iM152 = (C0017.f10 ^ C0016.f9) ^ 1747376;
                        }
                    } else if (C0016.f9 + (C0016.f9 - 2753) >= 0) {
                        C0017.f10 = 37;
                        str10 = "ۢۥۣ";
                        iM152 = C0016.m643(str10);
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) + 56505;
                    }
                    break;
                case 1753634:
                    if (C0013.f2 < 0) {
                        str2 = "ۣۧ۟";
                        iM152 = C0016.m643(str2);
                    } else {
                        C0015.m553();
                        iM152 = C0017.m657("ۡۡۡ");
                    }
                    break;
                case 1753696:
                    if (C0016.m598(C0013.m177())) {
                        iM152 = C0015.m552(C0015.f6 / (C0015.f6 | (-3198)) <= 0 ? "ۥۣۥ" : "۠ۦۦ");
                        i17 = iM556;
                        i18 = iM556;
                    } else {
                        i18 = iM556;
                        if (C0015.f6 >= 0) {
                            C0015.m553();
                            str6 = "ۡۥۧ";
                        } else {
                            str6 = "ۡۥۥ";
                        }
                        iM152 = C0013.m152(str6);
                    }
                    break;
                case 1754598:
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 93;
                        i25 = iM556;
                        str8 = "ۦۦۢ";
                    } else {
                        str8 = "ۢۡ";
                        i25 = iM556;
                    }
                    iM152 = C0017.m657(str8);
                    break;
                case 1754601:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        str6 = "ۡۥۧ";
                    } else {
                        str6 = "ۡۥۥ";
                    }
                    iM152 = C0013.m152(str6);
                    break;
                case 1754623:
                    i21 = i24 - 1;
                    if (zM713) {
                        if (C0013.f2 >= 0) {
                            str11 = "ۣ۠ۢ";
                            iM152 = C0016.m643(str11);
                        } else {
                            iM152 = (C0014.f3 * C0016.f9) ^ 1641994;
                        }
                    } else if (C0017.f10 <= 0) {
                        C0013.f2 = 67;
                        iM152 = C0017.m657("ۦۤ۠");
                    } else {
                        iM152 = (C0016.f9 * C0013.f2) + 1921923;
                    }
                    break;
                case 1754630:
                    if (i > 0) {
                        i10 = i30 + 1;
                        C0013.m182(C0013.m142());
                        if (C0014.f3 + (C0014.f3 | 6310) <= 0) {
                            C0016.f9 = 38;
                        }
                        str3 = "ۢۥۥ";
                        i29 = iM158;
                        iM152 = C0016.m643(str3);
                    } else if (C0016.f9 * (C0016.f9 - 5563) >= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("ۢۨۢ");
                    } else {
                        iM152 = C0015.m552("ۥۤۢ");
                    }
                    break;
                case 1754657:
                    iM99 = i25 - 1;
                    if (iM99 >= 0) {
                        i23 = i24;
                        if (C0016.f9 <= 0) {
                            C0017.f10 = 56;
                            iM152 = C0014.m221("ۡۥۦ");
                        } else {
                            iM152 = C0017.f10 + C0017.f10 + 1747934;
                        }
                    } else if (C0014.m223() <= 0) {
                        C0017.f10 = 15;
                        iM152 = C0015.m552("ۣۧ۟");
                        i23 = i24;
                    } else {
                        i23 = i24;
                        iM152 = C0013.m152("ۧۧ۟");
                    }
                    break;
                case 1754661:
                    iM152 = C0013.f2 + C0014.f3 + 1751451;
                    break;
                default:
                    return new Integer[]{C0016.m621(i28), C0016.m621(iM910), C0016.m621(i29)};
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:232:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x04e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x04ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0507 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x026c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x043e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0154  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001f. Please report as an issue. */
    public static void O_0055(JSONObject jSONObject) {
        int i;
        String strM239;
        String strM2310;
        String strM697;
        String str;
        String str2;
        String strM171;
        String str3;
        String strM2311;
        String strM172;
        String str4;
        String str5;
        String str6;
        O_0005 o_0005M422;
        String str7;
        int i2;
        String str8;
        String str9;
        String strM2312;
        boolean zM688;
        O_0005 o_0005 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        boolean z = false;
        int i3 = 0;
        int iM706 = 0;
        int i4 = 0;
        int i5 = 0;
        String str13 = null;
        String str14 = null;
        int i6 = 0;
        int i7 = 0;
        String str15 = null;
        String str16 = null;
        String strM173 = null;
        int iM707 = 0;
        int iM643 = C0016.m643("ۧۤۡ");
        while (true) {
            switch (iM643) {
                case 56357:
                    iM643 = (C0013.f2 * C0017.f10) + 2078967;
                    break;
                case 56413:
                    strM2310 = C0014.m239(m359(), 6, 7, 649);
                    if (!C0017.m688(jSONObject, strM2310)) {
                        str8 = "ۣۨ۟";
                        str10 = strM2310;
                        iM643 = C0017.m657(str8);
                    } else if (C0016.f9 <= 0) {
                        str10 = strM2310;
                        iM643 = C0013.m152("ۧۧۡ");
                    } else {
                        str5 = "ۧۤۦ";
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    }
                    break;
                case 56419:
                    strM171 = C0013.m171(m359(), 29, 5, 599);
                    if (!C0017.m688(jSONObject, strM171)) {
                        str14 = strM171;
                        iM643 = 1753218 + (C0017.f10 - C0014.f3);
                    } else if ((C0013.f2 | (C0017.f10 * 6582)) >= 0) {
                        C0013.f2 = 28;
                        str14 = strM171;
                        iM643 = C0017.m657("ۣۢۤ");
                    } else {
                        str14 = strM171;
                        iM643 = 1753720 + (C0016.f9 ^ C0014.f3);
                    }
                    break;
                case 56445:
                    strM239 = str13;
                    i = i3;
                    if (C0017.f10 + (C0015.f6 * 6127) >= 0) {
                        iM643 = C0017.m657("ۡ۟ۥ");
                        str13 = strM239;
                        i3 = i;
                    } else {
                        iM643 = (C0016.f9 % C0017.f10) ^ 56793;
                        str13 = strM239;
                        i3 = i;
                    }
                    break;
                case 1746687:
                    if (C0017.m696() > 0) {
                        str2 = "ۢ۠۠";
                        iM643 = C0015.m552(str2);
                    } else {
                        C0013.m114();
                        str5 = "۠ۡۡ";
                        strM2310 = str10;
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    }
                    break;
                case 1746753:
                    i4 = -1;
                    iM643 = (C0013.f2 ^ C0016.f9) + 1748701;
                    break;
                case 1746842:
                    o_0005.f936O_0028 = C0014.m201(jSONObject, str11);
                    if (C0017.f10 * (C0013.f2 + 6757) > 0) {
                        str = "ۡۧۡ";
                        iM643 = C0014.m221(str);
                    } else {
                        strM2312 = str12;
                        zM688 = z;
                        iM643 = C0015.m552("ۣ۠ۥ");
                        str12 = strM2312;
                        z = zM688;
                    }
                    break;
                case 1746845:
                    o_0005.O_0029 = C0017.m706(jSONObject, str15);
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 90;
                        iM643 = C0014.m221("ۢ۠۠");
                    } else {
                        iM643 = C0015.m552("ۥ۠۠");
                    }
                    break;
                case 1746875:
                case 1755493:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        str4 = "۟ۥۤ";
                    } else {
                        str4 = "۟ۦ۟";
                    }
                    iM643 = C0013.m152(str4);
                    break;
                case 1746904:
                    o_0005.f934O_0031 = i5;
                    if (C0017.m706(jSONObject, str12) != 101) {
                        strM239 = str13;
                        i = i3;
                        if (C0017.f10 + (C0015.f6 * 6127) >= 0) {
                            iM643 = C0017.m657("ۡ۟ۥ");
                            str13 = strM239;
                            i3 = i;
                        } else {
                            iM643 = (C0016.f9 % C0017.f10) ^ 56793;
                            str13 = strM239;
                            i3 = i;
                        }
                    } else if (C0017.m696() <= 0) {
                        C0013.f2 = 7;
                        iM643 = C0016.m643("ۣ۟ۦ");
                    } else {
                        iM643 = (C0014.f3 % C0016.f9) ^ 1752510;
                    }
                    break;
                case 1746938:
                    strM2311 = str16;
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 94;
                        str16 = strM2311;
                        iM643 = C0016.m643("۠۠ۦ");
                    } else {
                        str16 = strM2311;
                        iM643 = (C0017.f10 * C0014.f3) + 1293397;
                    }
                    break;
                case 1746971:
                case 1753540:
                    return;
                case 1747648:
                    str9 = "ۣ۟ۡ";
                    strM172 = str11;
                    str11 = strM172;
                    iM643 = C0017.m657(str9);
                    break;
                case 1748649:
                    if (C0016.f9 <= 0) {
                        str3 = "ۤۦۨ";
                        strM2311 = str16;
                        i5 = i4;
                        str16 = strM2311;
                        iM643 = C0017.m657(str3);
                    } else {
                        iM643 = (C0013.f2 | C0014.f3) ^ (-1746513);
                        i5 = i4;
                    }
                    break;
                case 1748742:
                    if (C0013.f2 >= 0) {
                        str2 = "ۤ۠۠";
                        iM643 = C0015.m552(str2);
                    } else {
                        iM643 = (C0013.f2 - C0015.f6) ^ 1754329;
                    }
                    break;
                case 1748859:
                    strM2312 = C0014.m239(m359(), 17, 6, 2647);
                    zM688 = C0017.m688(jSONObject, strM2312);
                    iM643 = C0015.m552("ۣ۠ۥ");
                    str12 = strM2312;
                    z = zM688;
                    break;
                case 1748864:
                    if (C0013.m114() <= 0) {
                        iM643 = C0013.m152("ۥۧۨ");
                        i5 = iM706;
                    } else {
                        i5 = iM706;
                        iM643 = C0015.m552("ۢ۟ۨ");
                    }
                    break;
                case 1749579:
                    if (iM706 <= 4) {
                        if (C0017.f10 <= 0) {
                            C0017.m696();
                            str4 = "۟ۥۤ";
                        } else {
                            str4 = "۟ۦ۟";
                        }
                        iM643 = C0013.m152(str4);
                    } else if (C0014.f3 % (C0015.f6 * (-717)) <= 0) {
                        C0014.f3 = 68;
                        iM643 = C0015.m552("ۢ۟ۨ");
                    } else {
                        iM643 = C0013.f2 + C0017.f10 + 1749175;
                    }
                    break;
                case 1749602:
                    if (iM706 != 101) {
                        str9 = "ۣ۟ۡ";
                        strM172 = str11;
                        str11 = strM172;
                        iM643 = C0017.m657(str9);
                    } else if ((C0017.f10 ^ (C0015.f6 - 8110)) >= 0) {
                        C0015.f6 = 63;
                        iM643 = C0016.m643("ۧ۟۟");
                        i5 = iM706;
                    } else {
                        str7 = "ۡۦ";
                        i2 = iM706;
                        iM643 = C0013.m152(str7);
                        i5 = i2;
                    }
                    break;
                case 1749603:
                    iM706 = C0017.m706(jSONObject, str12);
                    if (iM706 >= 0) {
                        if (C0013.f2 >= 0) {
                            C0017.f10 = 68;
                            iM643 = C0014.m221("ۢۡۧ");
                        } else {
                            str6 = "ۡۧۦ";
                            iM643 = C0013.m152(str6);
                        }
                    } else if (C0017.m696() > 0) {
                        C0013.m114();
                        str5 = "۠ۡۡ";
                        strM2310 = str10;
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    } else {
                        str2 = "ۢ۠۠";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1749640:
                    o_0005.O_0040 = i7;
                    iM643 = C0014.f3 + (C0014.f3 | 7380) <= 0 ? C0015.m552("۠۟۟") : (C0016.f9 ^ C0014.f3) ^ 1753613;
                    break;
                case 1749729:
                    strM171 = str14;
                    str14 = strM171;
                    iM643 = 1753218 + (C0017.f10 - C0014.f3);
                    break;
                case 1749765:
                    o_0005.f937O_0030 = C0017.m706(jSONObject, strM173);
                    if (C0014.f3 / (C0014.f3 + 1983) != 0) {
                        C0016.f9 = 15;
                        iM643 = C0016.m643("ۦۨ۠");
                    } else {
                        iM643 = C0014.m221("۟ۨۤ");
                    }
                    break;
                case 1750538:
                    strM2310 = str10;
                    str8 = "ۣۨ۟";
                    str10 = strM2310;
                    iM643 = C0017.m657(str8);
                    break;
                case 1750568:
                    i = -1;
                    if (z) {
                        i3 = -1;
                        iM643 = (C0016.f9 / C0017.f10) + 1749603;
                    } else {
                        strM239 = str13;
                        if (C0017.f10 + (C0015.f6 * 6127) >= 0) {
                            iM643 = C0017.m657("ۡ۟ۥ");
                            str13 = strM239;
                            i3 = i;
                        } else {
                            iM643 = (C0016.f9 % C0017.f10) ^ 56793;
                            str13 = strM239;
                            i3 = i;
                        }
                    }
                    break;
                case 1750630:
                    if ((C0015.f6 ^ (C0015.f6 * 1789)) <= 0) {
                        iM643 = C0017.m657("ۨۨۤ");
                        i7 = i6;
                    } else {
                        iM643 = (C0014.f3 % C0017.f10) + 1749077;
                        i7 = i6;
                    }
                    break;
                case 1750695:
                    o_0005.f938O_0038 = C0017.m706(jSONObject, str16);
                    str4 = "ۨۨۤ";
                    iM643 = C0013.m152(str4);
                    break;
                case 1751622:
                    if (iM707 <= 5) {
                        if (C0015.m553() >= 0) {
                        }
                        iM643 = C0017.m657("ۣۢۥ");
                        i6 = iM707;
                    } else if ((C0013.f2 ^ (C0016.f9 % 3850)) < 0) {
                        str7 = "ۣۡ";
                        i2 = i5;
                        iM643 = C0013.m152(str7);
                        i5 = i2;
                    } else {
                        str5 = "ۢۡۧ";
                        strM2310 = str10;
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    }
                    break;
                case 1751718:
                    if ((C0017.f10 | C0016.f9 | 8324) <= 0) {
                        C0013.m114();
                        str = "ۢۤۦ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0017.f10 / C0017.f10) + 1746970;
                    }
                    break;
                case 1752485:
                    strM2311 = C0014.m239(m359(), 39, 8, 717);
                    if (C0017.m688(jSONObject, strM2311)) {
                        if (C0017.f10 <= 0) {
                            C0016.f9 = 67;
                            str16 = strM2311;
                            iM643 = C0014.m221("ۨۤۡ");
                        } else {
                            str3 = "ۣۤۨ";
                            str16 = strM2311;
                            iM643 = C0017.m657(str3);
                        }
                    } else if (C0014.m223() <= 0) {
                        C0017.f10 = 94;
                        str16 = strM2311;
                        iM643 = C0016.m643("۠۠ۦ");
                    } else {
                        str16 = strM2311;
                        iM643 = (C0017.f10 * C0014.f3) + 1293397;
                    }
                    break;
                case 1752519:
                    strM239 = C0014.m239(m359(), 23, 6, 2777);
                    if (!C0017.m688(jSONObject, strM239)) {
                        i = i3;
                        if (C0017.f10 + (C0015.f6 * 6127) >= 0) {
                            iM643 = C0017.m657("ۡ۟ۥ");
                            str13 = strM239;
                            i3 = i;
                        } else {
                            iM643 = (C0016.f9 % C0017.f10) ^ 56793;
                            str13 = strM239;
                            i3 = i;
                        }
                    } else if (C0017.m696() <= 0) {
                        str13 = strM239;
                        iM643 = C0017.m657("۟۟۟");
                    } else {
                        str13 = strM239;
                        iM643 = C0016.m643("ۧۤۨ");
                    }
                    break;
                case 1752710:
                    if (iM707 >= 0) {
                        if (C0013.f2 % (C0013.f2 % 6078) != 0) {
                            iM643 = C0017.m657("ۡۧۡ");
                            i7 = i3;
                        } else {
                            str2 = "ۣۤۥ";
                            i7 = i3;
                            iM643 = C0015.m552(str2);
                        }
                    } else if ((C0013.f2 ^ (C0016.f9 % 3850)) < 0) {
                        str7 = "ۣۡ";
                        i2 = i5;
                        iM643 = C0013.m152(str7);
                        i5 = i2;
                    } else {
                        str5 = "ۢۡۧ";
                        strM2310 = str10;
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    }
                    break;
                case 1753447:
                    strM172 = str11;
                    if (C0016.f9 % (C0015.f6 % (-9233)) > 0) {
                        str2 = "ۡۧۡ";
                        str11 = strM172;
                        iM643 = C0015.m552(str2);
                    } else {
                        C0013.f2 = 44;
                        str9 = "ۧۥ۠";
                        str11 = strM172;
                        iM643 = C0017.m657(str9);
                    }
                    break;
                case 1753476:
                    strM697 = C0017.m697(m359(), 34, 5, 1220);
                    if (C0017.m688(jSONObject, strM697)) {
                        str15 = strM697;
                        iM643 = (C0013.f2 * C0015.f6) + 1441495;
                    } else if (C0017.f10 + C0016.f9 + 95 <= 0) {
                        C0015.m553();
                        str6 = "ۦۥۥ";
                        str15 = strM697;
                        iM643 = C0013.m152(str6);
                    } else {
                        str15 = strM697;
                        iM643 = (C0015.f6 ^ C0017.f10) + 1752537;
                    }
                    break;
                case 1753694:
                    if ((C0013.f2 ^ (C0016.f9 % 3850)) < 0) {
                        str5 = "ۢۡۧ";
                        strM2310 = str10;
                        str10 = strM2310;
                        iM643 = C0013.m152(str5);
                    } else {
                        str7 = "ۣۡ";
                        i2 = i5;
                        iM643 = C0013.m152(str7);
                        i5 = i2;
                    }
                    break;
                case 1754375:
                    o_0005M422 = o_0005;
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 21;
                        str8 = "ۢ۟ۡ";
                        o_0005 = o_0005M422;
                        iM643 = C0017.m657(str8);
                    } else {
                        o_0005 = o_0005M422;
                        iM643 = C0016.m643("ۣ۠");
                    }
                    break;
                case 1754445:
                    strM697 = str15;
                    if (C0017.f10 + C0016.f9 + 95 <= 0) {
                        C0015.m553();
                        str6 = "ۦۥۥ";
                        str15 = strM697;
                        iM643 = C0013.m152(str6);
                    } else {
                        str15 = strM697;
                        iM643 = (C0015.f6 ^ C0017.f10) + 1752537;
                    }
                    break;
                case 1754532:
                    o_0005M422 = m422(C0014.m260(C0013.m142()));
                    if (o_0005M422 == null) {
                        if (C0017.f10 % (C0017.f10 + 3475) <= 0) {
                            C0016.m649();
                            o_0005 = o_0005M422;
                            iM643 = C0014.m221("۟ۥۡ");
                        } else {
                            o_0005 = o_0005M422;
                            iM643 = C0014.m221("ۦۣۡ");
                        }
                    } else if (C0015.m553() >= 0) {
                        C0017.f10 = 21;
                        str8 = "ۢ۟ۡ";
                        o_0005 = o_0005M422;
                        iM643 = C0017.m657(str8);
                    } else {
                        o_0005 = o_0005M422;
                        iM643 = C0016.m643("ۣ۠");
                    }
                    break;
                case 1754537:
                    o_0005.f935O_0026 = C0014.m201(jSONObject, str10);
                    break;
                case 1754539:
                    m409(C0014.m201(jSONObject, str13));
                    if (C0016.f9 % (C0017.f10 * 7855) <= 0) {
                        o_0005M422 = o_0005;
                        o_0005 = o_0005M422;
                        iM643 = C0014.m221("ۦۣۡ");
                    } else {
                        iM643 = (C0015.f6 % C0016.f9) + 56752;
                    }
                    break;
                case 1754625:
                    iM707 = C0017.m706(jSONObject, str14);
                    iM643 = (C0015.f6 - C0017.f10) ^ (-1751230);
                    i7 = i3;
                    break;
                case 1755340:
                    strM172 = C0013.m171(m359(), 13, 4, 978);
                    if (C0017.m688(jSONObject, strM172)) {
                        str11 = strM172;
                        iM643 = (-2071952) ^ (C0015.f6 * C0016.f9);
                    } else if (C0016.f9 % (C0015.f6 % (-9233)) > 0) {
                        C0013.f2 = 44;
                        str9 = "ۧۥ۠";
                        str11 = strM172;
                        iM643 = C0017.m657(str9);
                    } else {
                        str2 = "ۡۧۡ";
                        str11 = strM172;
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1755620:
                    strM173 = C0013.m171(m359(), 47, 5, 3183);
                    if (C0017.m688(jSONObject, strM173)) {
                        iM643 = C0017.m696() > 0 ? (C0013.f2 % C0013.f2) + 1749765 : C0016.m643("ۣۨ۟");
                    } else if ((C0017.f10 | C0016.f9 | 8324) <= 0) {
                        C0013.m114();
                        str = "ۢۤۦ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0017.f10 / C0017.f10) + 1746970;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: renamed from: ۣ۟۟۟۟, reason: not valid java name and contains not printable characters */
    public static void m275(Object obj, float f) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((IndicatorSeekBar) obj).setMin(f);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟۟۠ۦ, reason: not valid java name and contains not printable characters */
    public static ZLives m276() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ZLives.get();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۟۠ۥ, reason: not valid java name and contains not printable characters */
    public static int m277(Object obj) {
        String str;
        int i = 0;
        int iM643 = C0016.m643("ۧۢۤ");
        int i2 = 0;
        while (true) {
            switch (iM643) {
                case 56355:
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 91;
                        iM643 = C0014.m221("ۡۨۤ");
                        i2 = 0;
                    } else {
                        iM643 = (C0016.f9 | C0013.f2) ^ (-1746845);
                        i2 = 0;
                    }
                    break;
                case 1746845:
                    str = "ۤۢۦ";
                    iM643 = C0017.m657(str);
                    break;
                case 1748893:
                    iM643 = (C0016.f9 - C0016.f9) + 1754473;
                    break;
                case 1749695:
                    if (C0013.m114() <= 0) {
                        iM643 = C0016.m643("ۦۦۣ");
                        i2 = i;
                    } else {
                        iM643 = (C0014.f3 - C0013.f2) ^ 1755746;
                        i2 = i;
                    }
                    break;
                case 1751592:
                case 1753635:
                    if (C0015.m553() >= 0) {
                        str = "ۡۢۨ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0014.f3 % C0013.f2) + 1755446;
                    }
                    break;
                case 1752586:
                    iM643 = (C0014.f3 + C0017.f10) ^ 55627;
                    break;
                case 1754441:
                    int i3 = ((O_0025) obj).f1148O_0006;
                    if (C0016.f9 <= 0) {
                    }
                    iM643 = C0017.m657("ۣۢ۠");
                    i = i3;
                    break;
                case 1754473:
                    if (C0014.m223() <= 0) {
                        iM643 = (C0014.f3 + C0016.f9) ^ 1752551;
                    } else {
                        str = "ۣۧۡ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1755341:
                    iM643 = (C0014.f3 + C0016.f9) ^ 1752551;
                    break;
                case 1755615:
                    return i2;
                default:
                    return i2;
            }
        }
    }

    /* JADX INFO: renamed from: ۟۟۠ۥۤ, reason: not valid java name and contains not printable characters */
    public static String m278(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0042.O_0005.O_0007((Context) obj);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۡۢ۠, reason: not valid java name and contains not printable characters */
    public static App m279() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0042.O_0001.f1053O_0006;
    }

    /* JADX INFO: renamed from: ۟۟ۢ۠ۦ, reason: not valid java name and contains not printable characters */
    public static void m280(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((SubtitleView) obj).setUserDefaultTextSize();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۤ۟ۥ, reason: not valid java name and contains not printable characters */
    public static O_0002 m281() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0002.f52O_0001;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۥۤۧ, reason: not valid java name and contains not printable characters */
    public static boolean m282(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((AddressItem) obj).isSelected();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m283(Object obj) {
        String str;
        String str2;
        int iM221 = C0014.m221("ۧ۟ۤ");
        boolean z = false;
        boolean z2 = false;
        while (true) {
            switch (iM221) {
                case 1746780:
                    if (C0017.f10 <= 0) {
                        str2 = "ۤۢۢ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0014.m221("ۥ۠ۧ");
                    }
                    break;
                case 1747834:
                    if (C0015.f6 + (C0013.f2 - 8619) >= 0) {
                        C0014.m223();
                        iM221 = C0015.m552("ۢۥۥ");
                        z2 = z;
                    } else {
                        iM221 = C0013.f2 + C0015.f6 + 1750776;
                        z2 = z;
                    }
                    break;
                case 1749607:
                    return z2;
                case 1749760:
                    z = ((O_0014) obj).f1097O_0003;
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 63;
                        str = "ۢ۠ۥ";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = (C0017.f10 + C0013.f2) ^ 1747665;
                    }
                    break;
                case 1749762:
                case 1753570:
                    iM221 = (C0017.f10 % C0017.f10) ^ 1749607;
                    break;
                case 1751748:
                    str = "ۦۤ۠";
                    iM221 = C0014.m221(str);
                    break;
                case 1752492:
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۧۨۢ");
                    } else {
                        str = "ۧۨۢ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1754380:
                    if (C0015.m553() < 0) {
                        iM221 = C0016.f9 + C0017.f10 + 1748497;
                    } else if (C0017.f10 <= 0) {
                        str2 = "ۤۢۢ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0014.m221("ۥ۠ۧ");
                    }
                    break;
                case 1754530:
                    iM221 = C0015.m552("ۧ۟ۤ");
                    break;
                case 1754657:
                    str2 = "ۤۧۧ";
                    z2 = false;
                    iM221 = C0013.m152(str2);
                    break;
                default:
                    return z2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۦۢ۟, reason: not valid java name and contains not printable characters */
    public static int m284(Object obj) {
        int i;
        String str;
        String str2 = null;
        int i2 = 0;
        int iM552 = C0015.m552("ۤ۟ۦ");
        int i3 = 0;
        while (true) {
            switch (iM552) {
                case 1747712:
                    iM552 = C0017.m696() <= 0 ? C0013.m152("ۧ۟ۧ") : (C0014.f3 - C0015.f6) + 1752109;
                    break;
                case 1747743:
                    return i3;
                case 1750783:
                    if (C0014.f3 - (C0015.f6 ^ (-8972)) >= 0) {
                        C0015.f6 = 49;
                        i = 0;
                        iM552 = C0013.m152("۠ۢۡ");
                        i3 = i;
                    } else {
                        iM552 = (C0015.f6 | C0015.f6) + 1748487;
                        i3 = 0;
                    }
                    break;
                case 1751499:
                    if (C0017.m696() <= 0) {
                        if (C0013.f2 - (C0013.f2 - 2269) <= 0) {
                            C0015.m553();
                            str2 = "ۥۢ۠";
                        } else {
                            iM552 = (C0013.f2 / C0014.f3) + 1752741;
                        }
                    } else if (C0016.f9 + (C0014.f3 * 6590) <= 0) {
                        C0017.f10 = 20;
                        iM552 = C0013.m152("ۣۣۧ");
                    } else {
                        str2 = "ۦۦۧ";
                    }
                    iM552 = C0014.m221(str2);
                    break;
                case 1751531:
                case 1753447:
                    if (C0013.f2 + (C0016.f9 * (-41)) >= 0) {
                        C0016.m649();
                        iM552 = C0014.m221("ۧ۠ۢ");
                    } else {
                        iM552 = (C0015.f6 * C0017.f10) + 2384018;
                    }
                    break;
                case 1752741:
                    iM552 = C0013.m152("ۣۣۧ");
                    break;
                case 1753539:
                    if (C0013.f2 - (C0013.f2 - 2269) <= 0) {
                        C0015.m553();
                        str2 = "ۥۢ۠";
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0013.f2 / C0014.f3) + 1752741;
                    }
                    break;
                case 1753639:
                    i2 = ((p_0033.O_0009) obj).f940O_0002;
                    if (C0016.f9 * (C0017.f10 % 1446) <= 0) {
                        C0015.f6 = 15;
                        iM552 = C0015.m552("ۦۣ۠");
                    } else {
                        str = "ۨۢۤ";
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1754383:
                    str = C0015.m553() >= 0 ? "ۣۢۥ" : "ۤ۟ۦ";
                    iM552 = C0016.m643(str);
                    break;
                case 1755434:
                    i = i2;
                    iM552 = C0013.m152("۠ۢۡ");
                    i3 = i;
                    break;
                default:
                    return i3;
            }
        }
    }

    /* JADX INFO: renamed from: ۣ۟۟ۧۤ, reason: not valid java name and contains not printable characters */
    public static void m285() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0023.O_0001.O_0012();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۨۦۦ, reason: not valid java name and contains not printable characters */
    public static HashMap m286(Object obj) {
        String str;
        String str2;
        HashMap map = null;
        HashMap map2 = null;
        int iM552 = C0015.m552("ۤ۠ۦ");
        while (true) {
            switch (iM552) {
                case 1748704:
                case 1754500:
                    str2 = "ۣۧۡ";
                    iM552 = C0013.m152(str2);
                    break;
                case 1750534:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        str2 = "ۦۧ۟";
                        iM552 = C0013.m152(str2);
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) ^ 1751530;
                    }
                    break;
                case 1750655:
                    HashMap map3 = ((p_0033.O_0009) obj).f950O_0013;
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                    }
                    iM552 = C0013.m152("ۥۨۨ");
                    map = map3;
                    break;
                case 1751530:
                    if (C0017.m696() <= 0) {
                        iM552 = (C0014.f3 ^ C0013.f2) ^ (-1751546);
                    } else if (C0017.f10 - (C0016.f9 % (-1196)) <= 0) {
                        C0015.f6 = 59;
                        iM552 = C0014.m221("ۨۢ۠");
                    } else {
                        iM552 = (C0015.f6 % C0013.f2) + 1751036;
                    }
                    break;
                case 1751619:
                    if (C0016.f9 / (C0014.f3 | (-3403)) != 0) {
                        str = "ۡۢۡ";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = (C0015.f6 / C0016.f9) ^ (-1755431);
                    }
                    break;
                case 1752741:
                    if (C0016.f9 - (C0015.f6 + 4724) >= 0) {
                        C0013.m114();
                        map2 = map;
                        iM552 = C0016.m643("ۣۤۢ");
                    } else {
                        map2 = map;
                        iM552 = C0016.m643("ۣۧۡ");
                    }
                    break;
                case 1753477:
                    iM552 = (C0014.f3 ^ C0013.f2) ^ (-1751546);
                    break;
                case 1754501:
                    return map2;
                case 1754592:
                    iM552 = (C0016.f9 ^ C0015.f6) + 1755201;
                    break;
                case 1755430:
                    if (C0013.f2 % (C0014.f3 * 1585) >= 0) {
                        C0015.m553();
                        map2 = null;
                        iM552 = C0017.m657("ۤ۠ۦ");
                    } else {
                        str = "ۧۦ۟";
                        map2 = null;
                        iM552 = C0017.m657(str);
                    }
                    break;
                default:
                    return map2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠۟ۡۢ, reason: not valid java name and contains not printable characters */
    public static String m287(Object obj) {
        String str;
        String str2;
        String str3;
        int iM152 = C0013.m152("ۨۡ۟");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM152) {
                case 56449:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 13;
                        iM152 = C0015.m552("ۥۤۤ");
                    } else {
                        iM152 = (C0014.f3 ^ C0016.f9) + 1753751;
                    }
                    break;
                case 56536:
                    if (C0015.f6 - (C0016.f9 ^ 1382) >= 0) {
                        str = "ۢۨۢ";
                        str5 = null;
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0016.f9 * C0015.f6) ^ (-386709);
                        str5 = null;
                    }
                    break;
                case 1746908:
                    return str5;
                case 1747872:
                    str4 = ((p_0033.O_0003) obj).f900O_0009;
                    if ((C0014.f3 ^ (C0014.f3 + 4381)) <= 0) {
                        C0017.f10 = 91;
                        iM152 = C0016.m643("ۧ۟");
                    } else {
                        iM152 = C0017.m657("ۧۢۢ");
                    }
                    break;
                case 1748765:
                    iM152 = (C0013.f2 | C0017.f10) ^ (-56401);
                    break;
                case 1749852:
                    if (C0016.f9 * (C0015.f6 + TbsReaderView.ReaderCallback.READER_PLUGIN_COMMAND_TEXT_FIND_CLEAR) <= 0) {
                        C0015.f6 = 96;
                        str3 = "ۣۢۨ";
                    } else {
                        str3 = "ۡۤ۠";
                    }
                    iM152 = C0016.m643(str3);
                    break;
                case 1752613:
                    if ((C0015.f6 | (C0013.f2 ^ 700)) >= 0) {
                        C0015.f6 = 39;
                        str2 = "ۣۡۦ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = C0015.m552("ۨۡ۟");
                    }
                    break;
                case 1753453:
                case 1754656:
                    if ((C0016.f9 | (C0013.f2 + 1687)) <= 0) {
                        C0017.m696();
                        iM152 = C0016.m643("ۣ۟ۡ");
                    } else {
                        str2 = "۟ۦۣ";
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1754471:
                    str = "۟ۦۣ";
                    str5 = str4;
                    iM152 = C0017.m657(str);
                    break;
                case 1755398:
                    if (C0014.m223() < 0) {
                        if (C0016.f9 * (C0015.f6 + TbsReaderView.ReaderCallback.READER_PLUGIN_COMMAND_TEXT_FIND_CLEAR) <= 0) {
                            C0015.f6 = 96;
                            str3 = "ۣۢۨ";
                        } else {
                            str3 = "ۡۤ۠";
                        }
                        iM152 = C0016.m643(str3);
                    } else if (C0017.f10 % (C0013.f2 ^ (-7409)) > 0) {
                        str = "۠ۦۦ";
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = C0017.m657("ۧۢۢ");
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠۟ۥۢ, reason: not valid java name and contains not printable characters */
    public static int m288(Object obj, float f) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return AutoSizeUtils.mm2px((Context) obj, f);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۠۠ۥ, reason: not valid java name and contains not printable characters */
    public static void m289(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).setProgressKey((String) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۡ۠ۦ, reason: not valid java name and contains not printable characters */
    public static p_0007.O_0009 m290(Object obj) {
        String str;
        String str2;
        int iM221 = C0014.m221("ۣۤۤ");
        p_0007.O_0009 o_0009 = null;
        p_0007.O_0009 o_00092 = null;
        while (true) {
            switch (iM221) {
                case 1746905:
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        str2 = "۟ۨۤ";
                    } else {
                        str2 = "ۢ۠۠";
                    }
                    iM221 = C0013.m152(str2);
                    break;
                case 1746966:
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 55;
                        iM221 = C0017.m657("ۥۥۦ");
                        o_00092 = o_0009;
                    } else {
                        iM221 = C0016.f9 + C0016.f9 + 1746087;
                        o_00092 = o_0009;
                    }
                    break;
                case 1746971:
                    return o_00092;
                case 1747774:
                    iM221 = (C0013.f2 % C0014.f3) + 1753908;
                    break;
                case 1748702:
                case 1749602:
                    iM221 = (C0015.f6 / C0017.f10) + 1746971;
                    break;
                case 1748733:
                    iM221 = (C0016.f9 ^ C0014.f3) + 1746000;
                    o_00092 = null;
                    break;
                case 1751651:
                    if (C0014.m223() < 0) {
                        iM221 = (C0013.f2 % C0014.f3) + 1753908;
                    } else if (C0015.f6 + (C0015.f6 * (-3280)) <= 0) {
                        str = "ۣۡ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0013.f2 / C0016.f9) ^ 1752646;
                    }
                    break;
                case 1751709:
                    iM221 = (C0016.f9 | C0015.f6) + 1752168;
                    break;
                case 1752646:
                    o_0009 = ((O_0030) obj).f1543O_0003;
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        iM221 = C0014.m221("ۡۢ۟");
                    } else {
                        str = "۟ۨ۟";
                        iM221 = C0017.m657(str);
                    }
                    break;
                case 1753514:
                    str = "ۣۡ۟";
                    iM221 = C0017.m657(str);
                    break;
                default:
                    return o_00092;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x004c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۡۥۢ, reason: not valid java name and contains not printable characters */
    public static Resources m291(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((O_0001) obj).getResources();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۡۧ, reason: not valid java name and contains not printable characters */
    public static Object m292(Object obj) {
        String str;
        int iM643 = C0016.m643("ۥۣۡ");
        Object obj2 = null;
        Object obj3 = null;
        while (true) {
            switch (iM643) {
                case 1747834:
                    return obj3;
                case 1748891:
                    iM643 = C0017.m696() <= 0 ? C0016.m643("ۥ۠ۡ") : (C0015.f6 ^ C0014.f3) + 1755714;
                    break;
                case 1748897:
                    iM643 = C0013.m114() <= 0 ? C0014.m221("ۡۧۥ") : (C0015.f6 ^ C0016.f9) + 1753280;
                    break;
                case 1749699:
                case 1755404:
                    iM643 = (C0014.f3 / C0016.f9) + 1747833;
                    break;
                case 1750536:
                    str = "ۤۥ۟";
                    iM643 = C0016.m643(str);
                    break;
                case 1751678:
                    iM643 = (C0017.f10 | C0017.f10) + 1748070;
                    obj3 = null;
                    break;
                case 1752486:
                    obj2 = ((p_0015.O_0008) obj).f233O_0003;
                    iM643 = (C0017.f10 * C0014.f3) + 1292161;
                    break;
                case 1752579:
                    if (C0014.m223() < 0) {
                        iM643 = C0015.m553() >= 0 ? C0017.m657("ۡ۟۟") : (C0016.f9 | C0015.f6) + 1751053;
                    } else if (C0015.f6 >= 0) {
                        C0014.f3 = 71;
                        iM643 = C0013.m152("ۧۤ۠");
                    }
                    break;
                case 1754384:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 17;
                        str = "ۤۥ۟";
                        obj3 = obj2;
                        iM643 = C0016.m643(str);
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) ^ 1943285;
                        obj3 = obj2;
                    }
                    break;
                case 1754531:
                    if (C0015.m553() >= 0) {
                    }
                    break;
                default:
                    return obj3;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۡۧۥ, reason: not valid java name and contains not printable characters */
    public static String m293(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((AddressItem) obj).getHeaders();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۢۢ۠, reason: not valid java name and contains not printable characters */
    public static EncodeHintType m294() {
        String str;
        EncodeHintType encodeHintType;
        EncodeHintType encodeHintType2 = null;
        EncodeHintType encodeHintType3 = null;
        int iM152 = C0013.m152("ۨۨ۠");
        while (true) {
            switch (iM152) {
                case 1746780:
                    return encodeHintType3;
                case 1746848:
                    if ((C0017.f10 ^ (C0014.f3 % (-5946))) <= 0) {
                        C0017.m696();
                        encodeHintType3 = null;
                        iM152 = C0014.m221("ۨ۟ۦ");
                    } else {
                        str = "ۥۣۤ";
                        encodeHintType3 = null;
                        iM152 = C0017.m657(str);
                    }
                    break;
                case 1747865:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 22;
                        encodeHintType = encodeHintType2;
                        encodeHintType3 = encodeHintType2;
                        iM152 = C0014.m221("۠ۦ۟");
                        encodeHintType2 = encodeHintType;
                    } else {
                        encodeHintType3 = encodeHintType2;
                        iM152 = C0017.m657("۟ۢ۟");
                    }
                    break;
                case 1748617:
                    iM152 = C0015.f6 >= 0 ? C0013.m152("ۨۤۦ") : C0016.m643("۟ۤۥ");
                    break;
                case 1748675:
                case 1755465:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str = "ۧۥۨ";
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = C0017.m657("۟ۢ۟");
                    }
                    break;
                case 1752582:
                    iM152 = C0013.m152("ۣۨۤ");
                    break;
                case 1753513:
                    iM152 = (C0013.f2 / C0013.f2) + 1748616;
                    break;
                case 1755343:
                    encodeHintType = EncodeHintType.CHARACTER_SET;
                    if (C0015.f6 * (C0013.f2 / 8810) != 0) {
                        C0015.m553();
                        iM152 = C0017.m657("ۦۢۥ");
                        encodeHintType2 = encodeHintType;
                    } else {
                        iM152 = C0014.m221("۠ۦ۟");
                        encodeHintType2 = encodeHintType;
                    }
                    break;
                case 1755498:
                    if ((C0017.f10 | (C0017.f10 - 4058)) >= 0) {
                        C0013.m114();
                        iM152 = C0017.m657("ۧۥ");
                    } else {
                        iM152 = (C0017.f10 - C0015.f6) + 1754020;
                    }
                    break;
                case 1755616:
                    if (C0015.m553() > 0) {
                        iM152 = (C0013.f2 / C0013.f2) + 1748616;
                    } else if (C0014.f3 <= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("۟ۤۥ");
                    } else {
                        iM152 = (C0015.f6 % C0015.f6) + 1755343;
                    }
                    break;
                default:
                    return encodeHintType3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x004e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۢۧۡ, reason: not valid java name and contains not printable characters */
    public static String m295(Object obj) {
        String str;
        int iM552 = C0015.m552("ۣ۠ۡ");
        String str2 = null;
        String str3 = null;
        while (true) {
            switch (iM552) {
                case 1746692:
                    str2 = ((p_0033.O_0003) obj).f897O_0003;
                    if (C0014.f3 <= 0) {
                        C0014.f3 = 60;
                        iM552 = C0016.m643("ۨۡۨ");
                    } else {
                        iM552 = C0014.f3 + C0014.f3 + 1747613;
                    }
                    break;
                case 1746694:
                    if (C0016.f9 % (C0017.f10 + 7084) <= 0) {
                        C0014.f3 = 27;
                        str = "۟ۡ";
                    } else {
                        str = "ۣ۠ۡ";
                    }
                    iM552 = C0013.m152(str);
                    break;
                case 1746875:
                case 1753449:
                    str = "ۢ۟ۥ";
                    iM552 = C0013.m152(str);
                    break;
                case 1746913:
                    if (C0016.f9 * (C0015.f6 % 8360) >= 0) {
                        C0016.f9 = 80;
                        iM552 = C0015.m552("ۧ۟۠");
                    } else {
                        iM552 = C0014.f3 + C0014.f3 + 1752385;
                    }
                    break;
                case 1748739:
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        iM552 = C0015.m552("ۦۨ۠");
                        str3 = str2;
                    } else {
                        str = "ۢ۟ۥ";
                        str3 = str2;
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1749576:
                    return str3;
                case 1750564:
                    if (C0015.m553() <= 0) {
                        iM552 = (C0015.f6 % C0014.f3) ^ (-1746904);
                    } else if (C0016.f9 * (C0015.f6 % 8360) >= 0) {
                        C0016.f9 = 80;
                        iM552 = C0015.m552("ۧ۟۠");
                    } else {
                        iM552 = C0014.f3 + C0014.f3 + 1752385;
                    }
                    break;
                case 1753511:
                    if (C0013.f2 * (C0015.f6 + 8735) >= 0) {
                        C0017.m696();
                        iM552 = C0015.m552("۟۟ۦ");
                    } else {
                        iM552 = C0016.m643("ۨۡۨ");
                    }
                    break;
                case 1753694:
                    iM552 = (C0014.f3 | C0017.f10) + 1746052;
                    break;
                case 1755407:
                    if (C0016.f9 / (C0014.f3 ^ (-5534)) != 0) {
                        C0013.f2 = 72;
                        iM552 = C0013.m152("ۢ۟ۥ");
                        str3 = null;
                    } else {
                        iM552 = (C0015.f6 / C0013.f2) + 1753693;
                        str3 = null;
                    }
                    break;
                default:
                    return str3;
            }
        }
    }

    /* JADX INFO: renamed from: ۣ۟۠ۦ۠, reason: not valid java name and contains not printable characters */
    public static void m296(Object obj, float f) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((IndicatorSeekBar) obj).setMax(f);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۠ۧ, reason: not valid java name and contains not printable characters */
    public static String m297(Object obj) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM643 = C0016.m643("ۨۨۦ");
        while (true) {
            switch (iM643) {
                case 1747682:
                    iM643 = (C0016.f9 - C0017.f10) + 1755872;
                    break;
                case 1747778:
                    str = C0013.f2 >= 0 ? "ۡۤ" : "ۨۨۦ";
                    iM643 = C0014.m221(str);
                    break;
                case 1747871:
                    str4 = ((O_0005) obj).f936O_0028;
                    iM643 = (C0014.f3 ^ C0013.f2) + 1749728;
                    break;
                case 1748613:
                    str3 = "ۡۢ۟";
                    iM643 = C0017.m657(str3);
                    break;
                case 1748702:
                    str = "ۣۦۨ";
                    iM643 = C0014.m221(str);
                    break;
                case 1748773:
                    str2 = str4;
                    iM643 = C0014.m221("ۥۣۤ");
                    str5 = str2;
                    break;
                case 1750757:
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        str2 = null;
                        iM643 = C0014.m221("ۥۣۤ");
                        str5 = str2;
                    } else {
                        str5 = null;
                        iM643 = C0013.f2 + C0014.f3 + 1747513;
                    }
                    break;
                case 1752582:
                    return str5;
                case 1753635:
                case 1755493:
                    if (C0013.f2 * (C0013.f2 ^ 7565) <= 0) {
                        C0014.f3 = 61;
                        str3 = "ۤۢۦ";
                        iM643 = C0017.m657(str3);
                    } else {
                        iM643 = (C0014.f3 - C0013.f2) + 1751625;
                    }
                    break;
                case 1755622:
                    if (C0014.m223() >= 0) {
                        iM643 = C0014.f3 <= 0 ? C0017.m657("ۡۤۨ") : (C0013.f2 ^ C0016.f9) ^ (-1747885);
                    } else {
                        str3 = "ۡۢ۟";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۤۥ۟, reason: not valid java name and contains not printable characters */
    public static p_0038.O_0001 m298(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0038.O_0001) obj).O_0020();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۤۦ, reason: not valid java name and contains not printable characters */
    public static void m299(Object obj, Object obj2, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0056.O_0005.O_0003((p_0033.O_0009) obj, (ImageView) obj2, z);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۥۡۢ, reason: not valid java name and contains not printable characters */
    public static String m300(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0033.O_0009) obj).O_0002();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۥۧۡ, reason: not valid java name and contains not printable characters */
    public static void m301(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0033) obj).O_0005();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۧۧ, reason: not valid java name and contains not printable characters */
    public static com.bumptech.glide.O_0022 m302(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((O_0013) obj).O_0003((FragmentActivity) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۨۢ۟, reason: not valid java name and contains not printable characters */
    public static void m303(Object obj, boolean z, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0001) obj).O_0012(z, (View) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۨۢۨ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0009 m304() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0009.O_0002();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x004f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۨۤۧ, reason: not valid java name and contains not printable characters */
    public static void m305(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0033) obj).O_0009();
    }

    /* JADX INFO: renamed from: ۟ۡ۟ۨۡ, reason: not valid java name and contains not printable characters */
    public static void m306(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0063.O_0001) obj).setGestureEnabled(z);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡ۠ۤ, reason: not valid java name and contains not printable characters */
    public static void m307() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0023.O_0001.O_0007();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۡۧۥ, reason: not valid java name and contains not printable characters */
    public static p_0037.O_0010 m308(Object obj) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۣۥۧ");
        p_0037.O_0010 o_0010 = null;
        p_0037.O_0010 o_00102 = null;
        while (true) {
            switch (iM657) {
                case 56576:
                    return o_00102;
                case 1746787:
                case 1747744:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 90;
                        str = "ۤۤۨ";
                        iM657 = C0014.m221(str);
                    } else {
                        iM657 = (C0014.f3 - C0014.f3) + 56576;
                    }
                    break;
                case 1747932:
                    iM657 = C0016.f9 + C0014.f3 + 1745782;
                    break;
                case 1748642:
                    str = "ۡۤ۠";
                    iM657 = C0014.m221(str);
                    break;
                case 1748765:
                    iM657 = (C0015.f6 % C0015.f6) + 1747932;
                    o_00102 = null;
                    break;
                case 1749698:
                    iM657 = (C0014.f3 / C0015.f6) + 1750725;
                    break;
                case 1750626:
                    str2 = "ۨۨ";
                    o_00102 = o_0010;
                    iM657 = C0015.m552(str2);
                    break;
                case 1750725:
                    if (C0015.m553() >= 0) {
                        if (C0016.m649() >= 0) {
                            C0014.m223();
                            str2 = "ۡۥۧ";
                        } else {
                            str2 = "ۡ۠ۡ";
                        }
                        iM657 = C0015.m552(str2);
                    } else if (C0015.f6 - (C0015.f6 ^ (-4815)) >= 0) {
                        C0014.f3 = 50;
                        iM657 = C0015.m552("ۡۤ۠");
                    } else {
                        iM657 = C0014.f3 + C0017.f10 + 1751100;
                    }
                    break;
                case 1750815:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        str2 = "ۡۥۧ";
                    } else {
                        str2 = "ۡ۠ۡ";
                    }
                    iM657 = C0015.m552(str2);
                    break;
                case 1752484:
                    o_0010 = ((O_0022) obj).f3114O_0001;
                    iM657 = (C0015.f6 ^ C0013.f2) + 1749971;
                    break;
                default:
                    return o_00102;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡ۠ۢ, reason: not valid java name and contains not printable characters */
    public static String m309(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((AddressItem) obj).getRequestUrl();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x004a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡۡ, reason: not valid java name and contains not printable characters */
    public static HashMap m310() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0023.O_0015.f1424O_0006;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۤ۠ۦ, reason: not valid java name and contains not printable characters */
    public static String[] m311(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0005.O_0002((String) obj);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۤۨۥ, reason: not valid java name and contains not printable characters */
    public static O_0017 m312() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0017.f295O_0002;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۦۡۡ, reason: not valid java name and contains not printable characters */
    public static void m313(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((LivePlayActivity) obj).enterPictureInPictureMode();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x002f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۧ۟ۤ, reason: not valid java name and contains not printable characters */
    public static String m314(Object obj) {
        String str;
        String str2;
        String str3;
        Object obj2;
        String str4;
        int iM643 = C0016.m643("ۦۨۢ");
        String str5 = null;
        String str6 = null;
        while (true) {
            switch (iM643) {
                case 56289:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 51;
                        str2 = "ۣۦ";
                    } else {
                        str2 = "ۦۨۢ";
                    }
                    iM643 = C0014.m221(str2);
                    break;
                case 56514:
                    iM643 = (C0014.f3 / C0016.f9) + 1750565;
                    break;
                case 1746719:
                    iM643 = (C0015.f6 - C0016.f9) ^ (-55299);
                    str6 = null;
                    break;
                case 1747811:
                    if (C0016.f9 / (C0014.f3 ^ 4045) == 0) {
                        str2 = "ۣۥ۟";
                        str6 = str5;
                        iM643 = C0014.m221(str2);
                    } else {
                        C0015.m553();
                        str3 = str5;
                        obj2 = "ۣۨۤ";
                        str4 = str3;
                        iM643 = C0014.m221(obj2);
                        str6 = str4;
                    }
                    break;
                case 1747841:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 7;
                        iM643 = C0017.m657("ۨۡۧ");
                    } else {
                        obj2 = "۟۠۠";
                        str4 = str6;
                        iM643 = C0014.m221(obj2);
                        str6 = str4;
                    }
                    break;
                case 1748860:
                case 1750566:
                    if (C0017.f10 * C0015.f6 * 5533 > 0) {
                        str2 = "ۣۥ۟";
                        iM643 = C0014.m221(str2);
                    } else {
                        str = "ۣۧۥ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1750717:
                    return str6;
                case 1750815:
                    str5 = ((p_0033.O_0009) obj).f942O_0006;
                    if (C0017.f10 / (C0015.f6 | (-7419)) >= 0) {
                        C0017.m696();
                        iM643 = C0016.m643("ۦۨ");
                    } else {
                        str = "۠ۤۧ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1753696:
                    if (C0013.m114() > 0) {
                        if (C0016.f9 <= 0) {
                            C0013.m114();
                            iM643 = C0014.m221("۠ۥۦ");
                        } else {
                            str3 = str6;
                            obj2 = "ۣۨۤ";
                            str4 = str3;
                            iM643 = C0014.m221(obj2);
                            str6 = str4;
                        }
                    } else if (C0013.f2 % (C0015.f6 % 1776) >= 0) {
                        C0017.m696();
                        iM643 = C0013.m152("ۧ۟ۤ");
                    } else {
                        iM643 = (C0015.f6 * C0013.f2) + 1442491;
                    }
                    break;
                case 1755406:
                    if (C0013.f2 % (C0015.f6 % 1776) >= 0) {
                        C0017.m696();
                        iM643 = C0013.m152("ۧ۟ۤ");
                    } else {
                        iM643 = (C0015.f6 * C0013.f2) + 1442491;
                    }
                    break;
                default:
                    return str6;
            }
        }
    }

    /* JADX INFO: renamed from: ۟ۡۧۧ۟, reason: not valid java name and contains not printable characters */
    public static void m315(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((com.android.cast.dlna.dmr.service.O_0002) obj).O_0003((O_0006) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x006a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡۨۢ, reason: not valid java name and contains not printable characters */
    public static String m316(Object obj) {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۢۧۡ");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM643) {
                case 1746786:
                case 1748892:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 70;
                        str3 = "ۦۨۨ";
                    } else {
                        str3 = "ۦۡۨ";
                    }
                    iM643 = C0014.m221(str3);
                    break;
                case 1747684:
                    str4 = ((O_0005) obj).f935O_0026;
                    str2 = "ۣۣ۟";
                    iM643 = C0013.m152(str2);
                    break;
                case 1747749:
                    iM643 = C0016.m649() >= 0 ? C0014.m221("ۣۡۨ") : C0016.f9 + C0017.f10 + 1745523;
                    break;
                case 1747870:
                    if (C0013.f2 / (C0014.f3 | (-4541)) != 0) {
                        C0016.f9 = 92;
                        str2 = "۟ۢۥ";
                        str5 = null;
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = (C0015.f6 / C0016.f9) + 1747750;
                        str5 = null;
                    }
                    break;
                case 1749794:
                    if (C0014.m223() <= 0) {
                        str = "ۢۦۦ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = C0013.m152("۠ۦۤ");
                    }
                    break;
                case 1749820:
                    if (C0015.m553() <= 0) {
                        iM643 = C0015.f6 - (C0015.f6 ^ (-3626)) >= 0 ? C0013.m152("ۣۣ۟") : (C0015.f6 ^ C0016.f9) + 1748385;
                    } else {
                        iM643 = C0015.m553() >= 0 ? C0015.m552("ۤ۟ۧ") : (C0016.f9 / C0015.f6) + 1749794;
                    }
                    break;
                case 1750535:
                    if (C0015.f6 % (C0017.f10 * (-605)) >= 0) {
                        C0013.f2 = 33;
                        iM643 = C0017.m657("ۣۧۡ");
                        str5 = str4;
                    } else {
                        str = "ۦۡۨ";
                        str5 = str4;
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1752549:
                    iM643 = C0016.m643("ۢۧۡ");
                    break;
                case 1753485:
                    return str5;
                case 1754441:
                    if (C0015.m553() >= 0) {
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX INFO: renamed from: ۟ۢ۟ۤۨ, reason: not valid java name and contains not printable characters */
    public static void m317(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((SubtitleView) obj).setApplyEmbeddedStyles(z);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢ۠ۦ۠, reason: not valid java name and contains not printable characters */
    public static void m318(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0063.O_0001) obj).setEnableInNormal(z);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۢ۠, reason: not valid java name and contains not printable characters */
    public static void m319(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).pause();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x006d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۢۢۥ, reason: not valid java name and contains not printable characters */
    public static void m320(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((VJPlayer) obj)._release();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢ۠, reason: not valid java name and contains not printable characters */
    public static HashMap m321() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0048.f1306O_0005;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۧۢ, reason: not valid java name and contains not printable characters */
    public static void m322(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        kotlin.jvm.internal.O_0007.O_0010((String) obj);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۧۤۥ, reason: not valid java name and contains not printable characters */
    public static void m323(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((com.bumptech.glide.O_0015) obj).O_0084((ImageView) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۨ۟ۡ, reason: not valid java name and contains not printable characters */
    public static boolean m324(Object obj, int i, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((WebSocket) obj).close(i, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۟ۥۣ, reason: not valid java name and contains not printable characters */
    public static void m325(Object obj, int i, boolean z, boolean z2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0075) obj).O_0001(i, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۠ۢ۠, reason: not valid java name and contains not printable characters */
    public static int m326(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((O_0001) obj).O_0007();
    }

    /* JADX INFO: renamed from: ۣ۟۠ۢۡ, reason: not valid java name and contains not printable characters */
    public static IndicatorSeekBar m327(Object obj) {
        String str;
        IndicatorSeekBar indicatorSeekBar = null;
        IndicatorSeekBar indicatorSeekBar2 = null;
        int iM152 = C0013.m152("ۣۨۨ");
        while (true) {
            switch (iM152) {
                case 56296:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        str = "ۣۨۨ";
                    } else {
                        str = "ۣ۠۠";
                    }
                    iM152 = C0013.m152(str);
                    continue;
                case 56358:
                    if (C0017.f10 % (C0013.f2 | 5734) <= 0) {
                    }
                    indicatorSeekBar2 = indicatorSeekBar;
                    iM152 = C0015.m552("ۣۡۦ");
                    continue;
                case 1746753:
                    IndicatorSeekBar indicatorSeekBar3 = ((O_0033) obj).f3255O_0007;
                    if (C0013.m114() <= 0) {
                        C0013.f2 = 62;
                    }
                    iM152 = C0013.m152("ۡۧ");
                    indicatorSeekBar = indicatorSeekBar3;
                    continue;
                case 1747773:
                case 1751495:
                    iM152 = (C0014.f3 * C0013.f2) + 1970562;
                    continue;
                case 1747808:
                    break;
                case 1748740:
                    return indicatorSeekBar2;
                case 1750531:
                    iM152 = (C0014.f3 - C0016.f9) + 1750698;
                    continue;
                case 1750661:
                    iM152 = (C0015.f6 ^ C0013.f2) + 1752954;
                    continue;
                case 1750819:
                    if (C0017.m696() >= 0) {
                        iM152 = C0014.f3 <= 0 ? C0015.m552("ۣ۠۠") : (C0014.f3 * C0015.f6) + 2183078;
                    }
                    break;
                case 1753609:
                    if (C0015.f6 / (C0014.f3 ^ 4768) != 0) {
                    }
                    indicatorSeekBar2 = null;
                    iM152 = C0015.m552("۟ۧ");
                    continue;
                default:
                    continue;
            }
            iM152 = C0017.f10 * (C0014.f3 / (-612)) != 0 ? C0016.m643("ۣۤ۠") : C0017.m657("ۣۣۥ");
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۣ۟ۡ, reason: not valid java name and contains not printable characters */
    public static void m328(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((VJPlayer) obj).stop();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢ۠۠, reason: not valid java name and contains not printable characters */
    public static StringBuilder m329(Object obj, Object obj2, Object obj3) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0031((String) obj, (String) obj2, (String) obj3);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۥۧ, reason: not valid java name and contains not printable characters */
    public static p_0080.O_0006 m330() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0080.O_0006.O_0002();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۧۧ, reason: not valid java name and contains not printable characters */
    public static void m331() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0023.O_0001.O_0014();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤۧۧ, reason: not valid java name and contains not printable characters */
    public static void m332(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0051.O_0001) obj).O_0010();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۥ۠ۥ, reason: not valid java name and contains not printable characters */
    public static String m333(Object obj) {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۥ۠ۧ");
        String str4 = null;
        String str5 = null;
        while (true) {
            switch (iM552) {
                case 1747653:
                    str3 = "۠ۨۤ";
                    str5 = null;
                    iM552 = C0014.m221(str3);
                    break;
                case 1747932:
                    str = "ۢۡۨ";
                    iM552 = C0013.m152(str);
                    break;
                case 1748833:
                    iM552 = (C0016.f9 * C0013.f2) + 1925889;
                    break;
                case 1749641:
                case 1754446:
                    iM552 = C0016.m649() >= 0 ? C0015.m552("ۤ۠ۦ") : (C0015.f6 | C0013.f2) + 1752960;
                    break;
                case 1750626:
                    iM552 = (C0017.f10 | C0016.f9) + 1751744;
                    str5 = str4;
                    break;
                case 1750753:
                    str4 = ((p_0033.O_0003) obj).f899O_0005;
                    if (C0015.f6 - (C0013.f2 + 3507) >= 0) {
                        str2 = "۠ۨۤ";
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0013.f2 * C0015.f6) ^ 1973924;
                    }
                    break;
                case 1751741:
                    iM552 = (C0015.f6 % C0015.f6) + 1747653;
                    break;
                case 1752492:
                    if (C0013.m114() <= 0) {
                        iM552 = (C0016.f9 * C0013.f2) + 1925889;
                    } else if ((C0013.f2 | (C0013.f2 ^ 6553)) < 0) {
                        str2 = "ۣۦۤ";
                        iM552 = C0014.m221(str2);
                    } else {
                        C0014.m223();
                        str3 = "ۨۡۥ";
                        iM552 = C0014.m221(str3);
                    }
                    break;
                case 1752703:
                    return str5;
                case 1755404:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str = "ۡۨۡ";
                        iM552 = C0013.m152(str);
                    } else {
                        iM552 = C0013.f2 + C0016.f9 + 1752444;
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x006a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦ۟۠, reason: not valid java name and contains not printable characters */
    public static void m334(Object obj, Object obj2, Object obj3) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).setUrl((String) obj2, (Map) obj3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦ۟ۨ, reason: not valid java name and contains not printable characters */
    public static p_0038.O_0001 m335(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0038.O_0001) obj).O_0021((O_0017) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦۣ۠, reason: not valid java name and contains not printable characters */
    public static void m336(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((SubtitleView) obj).setApplyEmbeddedFontSizes(z);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x003c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦۦۤ, reason: not valid java name and contains not printable characters */
    public static void m337(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((ZLives) obj).stop();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۦۨۤ, reason: not valid java name and contains not printable characters */
    public static Object m338(Object obj) {
        String str;
        Object obj2 = null;
        Object obj3 = null;
        int iM643 = C0016.m643("ۧۥۧ");
        while (true) {
            switch (iM643) {
                case 56385:
                    iM643 = C0013.f2 % (C0014.f3 | 7245) >= 0 ? C0013.m152("ۧۥۢ") : (C0014.f3 / C0016.f9) + 1749789;
                    break;
                case 1747713:
                    obj3 = obj2;
                    iM643 = (C0015.f6 % C0014.f3) ^ (-1755547);
                    break;
                case 1747779:
                    if (C0015.f6 >= 0) {
                    }
                    obj3 = null;
                    iM643 = C0013.m152("ۣۢ");
                    break;
                case 1749573:
                    if ((C0014.f3 ^ (C0017.f10 ^ (-5438))) >= 0) {
                        C0015.m553();
                    }
                    iM643 = C0014.m221("ۣ۠ۦ");
                    break;
                case 1749790:
                case 1752670:
                    if (C0016.f9 <= 0) {
                        iM643 = C0016.m643("ۣۤۡ");
                    } else {
                        str = "ۣۨۤ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1753603:
                    Object obj4 = ((p_0007.O_0009) obj).f83O_0003;
                    if ((C0014.f3 | (C0013.f2 / 1392)) <= 0) {
                        iM643 = C0014.m221("ۢۦۢ");
                        obj2 = obj4;
                    } else {
                        iM643 = 2383988 + (C0017.f10 * C0015.f6);
                        obj2 = obj4;
                    }
                    break;
                case 1754564:
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        iM643 = C0014.m221("ۧۢۨ");
                    } else {
                        iM643 = (C0014.f3 * C0016.f9) + 1500727;
                    }
                    break;
                case 1754566:
                    if (C0016.f9 % (C0014.f3 * 8707) <= 0) {
                        str = "ۧۨۦ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = C0014.m221("ۧۥۧ");
                    }
                    break;
                case 1754569:
                    if (C0014.m223() > 0) {
                        if (C0013.f2 - (C0015.f6 * 2598) <= 0) {
                        }
                        iM643 = C0016.m643("ۦۥۢ");
                    } else if (C0016.m649() >= 0) {
                        C0015.m553();
                        iM643 = C0014.m221("ۧۢۨ");
                    } else {
                        iM643 = (C0014.f3 * C0016.f9) + 1500727;
                    }
                    break;
                case 1755465:
                    return obj3;
                default:
                    return obj3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۧ۟, reason: not valid java name and contains not printable characters */
    public static long m339(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((BaseVideoView) obj).getDuration();
    }

    /* JADX INFO: renamed from: ۣ۟ۧۤ۠, reason: not valid java name and contains not printable characters */
    public static void m340(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).onTrackList((List) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۧۧ۟, reason: not valid java name and contains not printable characters */
    public static void m341(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).saveProgress();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۨۢۦ, reason: not valid java name and contains not printable characters */
    public static void m342(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0047.O_0001.O_0041((VideoView) obj, (JSONObject) obj2, (String) obj3, (O_0005) obj4, z);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤ۟ۡۨ, reason: not valid java name and contains not printable characters */
    public static String m343(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((AddressItem) obj).getFormat();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤ۟ۢ, reason: not valid java name and contains not printable characters */
    public static O_0001 m344(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM643 = C0016.m643("ۣۤۢ");
        O_0001 o_0001 = null;
        O_0001 o_00012 = null;
        while (true) {
            switch (iM643) {
                case 56475:
                    o_0001 = ((O_0001) obj).f2955O_0001;
                    if (C0015.m553() >= 0) {
                        str4 = "ۤۨۦ";
                        iM643 = C0015.m552(str4);
                    } else {
                        iM643 = (C0017.f10 * C0014.f3) + 1286481;
                    }
                    break;
                case 1747657:
                    str2 = "ۤۨۦ";
                    iM643 = C0016.m643(str2);
                    break;
                case 1748679:
                    if (C0017.f10 - (C0017.f10 + 3011) >= 0) {
                        str3 = "ۧۡۡ";
                        iM643 = C0016.m643(str3);
                    } else {
                        iM643 = C0017.m657("ۣۤۢ");
                    }
                    break;
                case 1748704:
                    if (C0015.f6 / (C0015.f6 * (-3031)) != 0) {
                        iM643 = C0014.m221("ۡۤۧ");
                        o_00012 = o_0001;
                    } else {
                        o_00012 = o_0001;
                        str = "ۦۦۧ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1748772:
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 82;
                        iM643 = C0016.m643("ۦۨۥ");
                    } else {
                        str2 = "ۤۧۦ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1751619:
                    if (C0015.m553() < 0) {
                        iM643 = (C0016.f9 ^ C0013.f2) + 56527;
                    } else {
                        str2 = "ۤۨۦ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1751747:
                case 1752583:
                    if ((C0013.f2 ^ (C0016.f9 - 9594)) > 0) {
                        str3 = "ۦۦۧ";
                        iM643 = C0016.m643(str3);
                    } else {
                        str2 = "ۣۨۥ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1751778:
                    if (C0013.m114() <= 0) {
                        C0013.f2 = 27;
                        str = "ۦۦۧ";
                    } else {
                        str = "ۦۨۥ";
                    }
                    iM643 = C0015.m552(str);
                    break;
                case 1753639:
                    return o_00012;
                case 1753699:
                    if (C0015.f6 % (C0016.f9 ^ 3859) >= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("ۡۡۧ");
                        o_00012 = null;
                    } else {
                        str4 = "ۡۤۧ";
                        o_00012 = null;
                        iM643 = C0015.m552(str4);
                    }
                    break;
                default:
                    return o_00012;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤ۟ۦۥ, reason: not valid java name and contains not printable characters */
    public static boolean m345(Object obj, int i, int i2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((BitMatrix) obj).get(i, i2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤ۠ۦۢ, reason: not valid java name and contains not printable characters */
    public static DnsOverHttps m346() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0056.O_0008.f1602O_0001;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۦۦ, reason: not valid java name and contains not printable characters */
    public static void m347(Object obj, Object obj2, Object obj3, Object obj4) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0023.O_0008) obj).O_0008((String) obj2, (String) obj3, (String) obj4);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۡۡۥ, reason: not valid java name and contains not printable characters */
    public static String m348(int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return PlayerUtils.stringForTimeVod(i);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۡۦۣ, reason: not valid java name and contains not printable characters */
    public static ExecutorService m349() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0047.O_0001.f1074O_0006;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۤۧۨ, reason: not valid java name and contains not printable characters */
    public static String m350(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((BaseVideoView) obj).getVideoSizeString();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۤۥ۟ۡ, reason: not valid java name and contains not printable characters */
    public static O_0002 m351(Object obj) {
        String str;
        String str2;
        int iM552 = C0015.m552("ۦۡۧ");
        O_0002 o_0002 = null;
        O_0002 o_00022 = null;
        while (true) {
            switch (iM552) {
                case 56325:
                    return o_00022;
                case 1746880:
                    str2 = "ۢۧۥ";
                    iM552 = C0016.m643(str2);
                    break;
                case 1747932:
                    if (C0017.f10 + (C0015.f6 ^ 3927) >= 0) {
                        C0014.f3 = 19;
                        iM552 = C0016.m643("ۢۡۧ");
                        o_00022 = null;
                    } else {
                        str = "ۢۡۧ";
                        o_00022 = null;
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1748645:
                    iM552 = (C0017.f10 | C0014.f3) ^ 57138;
                    o_00022 = o_0002;
                    break;
                case 1749640:
                    iM552 = C0013.f2 >= 0 ? C0013.m152("ۤ۠ۨ") : (C0014.f3 % C0015.f6) ^ 1750230;
                    break;
                case 1749824:
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 26;
                        iM552 = C0016.m643("ۢۧۧ");
                    } else {
                        iM552 = (C0014.f3 - C0013.f2) ^ 1747041;
                    }
                    break;
                case 1749826:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        str = "۟ۤۦ";
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = (C0015.f6 / C0013.f2) + 1753483;
                    }
                    break;
                case 1750757:
                case 1751532:
                    if (C0014.m223() > 0) {
                        str = "۠ۥ";
                        iM552 = C0015.m552(str);
                    } else {
                        str2 = "ۣ۟ۧ";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1753484:
                    if (C0015.m553() < 0) {
                        iM552 = C0016.m643("ۣۣۧ");
                    } else {
                        str2 = "ۢۧۥ";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1754503:
                    o_0002 = ((O_0022) obj).f3117O_0006;
                    str = "ۡ۠ۤ";
                    iM552 = C0015.m552(str);
                    break;
                default:
                    return o_00022;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤۨ۠, reason: not valid java name and contains not printable characters */
    public static com.bumptech.glide.O_0015 m352(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((com.bumptech.glide.O_0015) obj).O_0051(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤۨۧ, reason: not valid java name and contains not printable characters */
    public static p_0038.O_0001 m353(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0038.O_0001) obj).O_0030();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥ۟ۡۨ, reason: not valid java name and contains not printable characters */
    public static HashMap m354(Object obj) {
        String str;
        HashMap map;
        String str2;
        String str3;
        HashMap map2;
        String str4;
        int iM552 = C0015.m552("ۣ۠۠");
        HashMap map3 = null;
        HashMap map4 = null;
        while (true) {
            switch (iM552) {
                case 1747773:
                    if (C0017.m696() <= 0) {
                        if (C0015.f6 * (C0013.f2 - 1840) <= 0) {
                            str4 = "ۢۢۧ";
                        } else {
                            str4 = "ۨۧۧ";
                        }
                        iM552 = C0017.m657(str4);
                    } else if ((C0014.f3 ^ (C0014.f3 | (-5386))) >= 0) {
                        map = map4;
                        str3 = "ۤۥ۠";
                        map2 = map;
                        iM552 = C0016.m643(str3);
                        map4 = map2;
                    } else {
                        iM552 = (C0013.f2 / C0015.f6) + 1754443;
                    }
                    break;
                case 1747865:
                    if (C0015.f6 >= 0) {
                        iM552 = C0013.m152("ۧۡۥ");
                    } else {
                        str = "ۤ۠ۢ";
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1749670:
                    if ((C0014.f3 | (C0014.f3 % (-5133))) <= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۤۢۥ");
                        map4 = null;
                    } else {
                        str3 = "۠ۦ۟";
                        map2 = null;
                        iM552 = C0016.m643(str3);
                        map4 = map2;
                    }
                    break;
                case 1751526:
                case 1751591:
                    iM552 = C0015.m552("ۤۥ۠");
                    break;
                case 1751679:
                    return map4;
                case 1751709:
                    if (C0017.m696() <= 0) {
                        iM552 = C0016.m643("ۤ۠ۢ");
                        map4 = map3;
                    } else {
                        map = map3;
                        str3 = "ۤۥ۠";
                        map2 = map;
                        iM552 = C0016.m643(str3);
                        map4 = map2;
                    }
                    break;
                case 1754443:
                    map3 = ((p_0080.O_0006) obj).f2080O_0002;
                    if (C0013.m114() <= 0) {
                        str = "ۢۢۦ";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = (C0013.f2 % C0014.f3) + 1752103;
                    }
                    break;
                case 1754593:
                    if ((C0015.f6 ^ (C0014.f3 + 9420)) >= 0) {
                        str2 = "ۣۢۢ";
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0015.f6 * C0015.f6) ^ 1278220;
                    }
                    break;
                case 1754625:
                    if (C0015.f6 * (C0013.f2 - 1840) <= 0) {
                        str4 = "ۢۢۧ";
                    } else {
                        str4 = "ۨۧۧ";
                    }
                    iM552 = C0017.m657(str4);
                    break;
                case 1755592:
                    if (C0013.f2 % (C0015.f6 * (-7445)) >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("۠ۦ۟");
                    } else {
                        str2 = "ۢۢۦ";
                        iM552 = C0014.m221(str2);
                    }
                    break;
                default:
                    return map4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥ۟ۢۢ, reason: not valid java name and contains not printable characters */
    public static App m355(Object obj) {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("۠۟ۤ");
        App app = null;
        App app2 = null;
        while (true) {
            switch (iM552) {
                case 1746850:
                    if (C0017.f10 <= 0) {
                        str3 = "ۢۨۦ";
                        iM552 = C0013.m152(str3);
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1753938;
                    }
                    break;
                case 1746943:
                case 1748703:
                    str2 = "ۣ۟ۦ";
                    iM552 = C0015.m552(str2);
                    break;
                case 1746968:
                    app = ((p_0042.O_0005) obj).f1063O_0007;
                    str3 = "ۦۦۡ";
                    iM552 = C0013.m152(str3);
                    break;
                case 1747653:
                    if (C0015.m553() <= 0) {
                        if (C0016.m649() >= 0) {
                            iM552 = C0016.m643("ۢۦ۠");
                        } else {
                            str = "۟ۨۡ";
                            iM552 = C0016.m643(str);
                        }
                    } else if (C0017.f10 <= 0) {
                        str3 = "ۢۨۦ";
                        iM552 = C0013.m152(str3);
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1753938;
                    }
                    break;
                case 1747780:
                    iM552 = (C0014.f3 / C0015.f6) + 1746943;
                    break;
                case 1747868:
                    if (C0015.f6 >= 0) {
                        C0015.f6 = 20;
                        iM552 = C0013.m152("۠۟ۤ");
                        app2 = null;
                    } else {
                        str2 = "ۣ۠ۧ";
                        app2 = null;
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1749788:
                    if (C0014.f3 + (C0016.f9 / 6768) <= 0) {
                        C0016.f9 = 82;
                        str2 = "ۥۣ۠";
                    } else {
                        str2 = "۠۟ۤ";
                    }
                    iM552 = C0015.m552(str2);
                    break;
                case 1750538:
                    return app2;
                case 1753421:
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        str = "ۦ۟ۦ";
                    } else {
                        str = "۠ۦۢ";
                    }
                    iM552 = C0016.m643(str);
                    break;
                case 1753633:
                    iM552 = (C0015.f6 - C0013.f2) + 1750919;
                    app2 = app;
                    break;
                default:
                    return app2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣ۟۠, reason: not valid java name and contains not printable characters */
    public static int m356(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((BaseVideoView) obj).getVideoFps();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥ۠ۥۥ, reason: not valid java name and contains not printable characters */
    public static boolean m357() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0026.f1153O_0008;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x002c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥ۠ۦۢ, reason: not valid java name and contains not printable characters */
    public static String m358(Object obj) {
        String str;
        String str2 = null;
        String str3 = null;
        int iM221 = C0014.m221("ۡۥۧ");
        while (true) {
            switch (iM221) {
                case 56383:
                    String str4 = ((p_0033.O_0003) obj).f898O_0006;
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 67;
                        iM221 = C0016.m643("ۧ۠ۧ");
                        str2 = str4;
                    } else {
                        iM221 = 1756178 + C0015.f6 + C0015.f6;
                        str2 = str4;
                    }
                    break;
                case 1747841:
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        iM221 = C0013.m152("ۧۧۤ");
                    } else {
                        str = "ۧ۟ۧ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1748803:
                    if (C0013.m114() > 0) {
                        if (C0014.f3 - (C0013.f2 + 9016) >= 0) {
                            C0017.f10 = 26;
                            iM221 = C0015.m552("ۨ۟ۢ");
                        } else {
                            iM221 = (C0015.f6 % C0013.f2) + 56764;
                        }
                    } else if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۨۥۢ");
                    } else {
                        iM221 = (C0014.f3 * C0017.f10) ^ 1948460;
                    }
                    break;
                case 1750691:
                    iM221 = C0015.m552("ۨ۟ۢ");
                    break;
                case 1750788:
                    return str3;
                case 1752462:
                    if (C0015.f6 * (C0014.f3 | (-6928)) <= 0) {
                        C0015.f6 = 97;
                        iM221 = C0015.m552("ۥۦۥ");
                    } else {
                        iM221 = (C0016.f9 * C0014.f3) + 1499957;
                    }
                    break;
                case 1752517:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۨۥۢ");
                    } else {
                        iM221 = (C0014.f3 * C0017.f10) ^ 1948460;
                    }
                    break;
                case 1754383:
                case 1754414:
                    if (C0017.f10 <= 0) {
                        str = "۠ۡۦ";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = (C0016.f9 / C0017.f10) ^ 1750788;
                    }
                    break;
                case 1754628:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        str3 = str2;
                        iM221 = C0016.m643("ۣۤۤ");
                    } else {
                        str3 = str2;
                        iM221 = (C0016.f9 - C0016.f9) ^ 1750788;
                    }
                    break;
                case 1755339:
                    if ((C0015.f6 ^ (C0013.f2 / 3873)) >= 0) {
                        str3 = null;
                        iM221 = C0014.m221("ۥۡۡ");
                    } else {
                        str3 = null;
                        iM221 = (C0017.f10 - C0013.f2) + 1746626;
                    }
                    break;
                default:
                    return str3;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۡۡۨ, reason: not valid java name and contains not printable characters */
    public static short[] m359() {
        // Encrypted-string table getter. The decompiled state
        // machine could return null (observed: App.onCreate NPE
        // in emulator smoke test), so return the table directly.
        return f4short;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۡۤ, reason: not valid java name and contains not printable characters */
    public static O_0012 m360() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0012.f1605O_0003;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x006d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۡۨۤ, reason: not valid java name and contains not printable characters */
    public static void m361(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        kotlin.jvm.internal.O_0007.O_0005(obj, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۢ۠ۤ, reason: not valid java name and contains not printable characters */
    public static void m362(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((com.github.tvbox.osc.ui.dialog.O_0003) obj).show();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۥۤ, reason: not valid java name and contains not printable characters */
    public static String m363(Object obj) {
        Object obj2;
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM221 = C0014.m221("ۡ۟۟");
        while (true) {
            switch (iM221) {
                case 56449:
                    str3 = "ۢۢۧ";
                    iM221 = C0015.m552(str3);
                    break;
                case 1748609:
                    if (C0015.m553() <= 0) {
                        iM221 = (C0015.f6 | C0016.f9) ^ (-1752135);
                    } else {
                        str3 = "ۢۢۧ";
                        iM221 = C0015.m552(str3);
                    }
                    break;
                case 1748646:
                    return str5;
                case 1749671:
                    iM221 = C0016.m643("ۥ۟۠");
                    break;
                case 1749821:
                    str2 = str4;
                    str5 = str4;
                    obj2 = "ۡ۠ۥ";
                    str = str2;
                    str4 = str;
                    iM221 = C0014.m221(obj2);
                    break;
                case 1751496:
                case 1755369:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("ۦ۟ۨ");
                    } else {
                        iM221 = (C0016.f9 / C0013.f2) + 1748647;
                    }
                    break;
                case 1751748:
                    if (C0015.f6 * (C0017.f10 / 7121) != 0) {
                        C0013.f2 = 62;
                        iM221 = C0014.m221("ۧ۟ۢ");
                    } else {
                        obj2 = "ۣۤ۟";
                        str = str4;
                        str4 = str;
                        iM221 = C0014.m221(obj2);
                    }
                    break;
                case 1752454:
                    if (C0017.f10 + (C0017.f10 * 5821) <= 0) {
                        str5 = null;
                        iM221 = C0013.m152("ۢۧۢ");
                    } else {
                        obj2 = "ۤۧۧ";
                        str = str4;
                        str5 = null;
                        str4 = str;
                        iM221 = C0014.m221(obj2);
                    }
                    break;
                case 1752642:
                    str2 = ((O_0005) obj).f920O_0012;
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        obj2 = "ۡ۠ۥ";
                        str = str2;
                        str4 = str;
                        iM221 = C0014.m221(obj2);
                    } else {
                        iM221 = (-1749824) ^ (C0017.f10 | C0015.f6);
                        str4 = str2;
                    }
                    break;
                case 1754378:
                    if (C0013.m114() <= 0) {
                        str3 = "ۣۨۢ";
                        iM221 = C0015.m552(str3);
                    } else {
                        iM221 = (C0015.f6 ^ C0015.f6) + 1748609;
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۥۧ, reason: not valid java name and contains not printable characters */
    public static boolean m364() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return QbSdk.isTbsCoreInited();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۦۨۢ, reason: not valid java name and contains not printable characters */
    public static void m365(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).start();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۧۧ, reason: not valid java name and contains not printable characters */
    public static void m366(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((com.bumptech.glide.O_0002) obj).O_0001();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۧۨ, reason: not valid java name and contains not printable characters */
    public static ExecutorService m367() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0047.O_0001.f1073O_0003;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۧۨ, reason: not valid java name and contains not printable characters */
    public static void m368(Object obj, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0063.O_0001) obj).setPlayerState(i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۨۡۢ, reason: not valid java name and contains not printable characters */
    public static Device m369(Object obj) {
        String str;
        String str2;
        int iM221 = C0014.m221("۟ۡ");
        Device device = null;
        Device device2 = null;
        while (true) {
            switch (iM221) {
                case 56290:
                    if (C0014.m223() < 0) {
                        iM221 = (C0014.f3 + C0014.f3) ^ 1750766;
                    } else if ((C0014.f3 ^ (C0015.f6 ^ 6081)) >= 0) {
                        C0016.f9 = 63;
                        iM221 = C0015.m552("۟ۥۥ");
                    } else {
                        iM221 = C0015.f6 + C0017.f10 + 1748726;
                    }
                    break;
                case 56475:
                case 1748863:
                    if (C0015.f6 / (C0017.f10 % (-1544)) != 0) {
                        C0016.f9 = 83;
                        iM221 = C0013.m152("ۦۨ۠");
                    } else {
                        iM221 = (C0013.f2 * C0013.f2) + 1593593;
                    }
                    break;
                case 1746879:
                    iM221 = (C0014.f3 * C0017.f10) ^ 513645;
                    break;
                case 1747649:
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 52;
                        str = "ۥ۠";
                        device2 = null;
                        iM221 = C0013.m152(str);
                    } else {
                        iM221 = C0014.f3 + C0016.f9 + 1748603;
                        device2 = null;
                    }
                    break;
                case 1748772:
                    device = ((O_0022) obj).f3118O_0005;
                    iM221 = (C0013.f2 % C0013.f2) + 1751686;
                    break;
                case 1748829:
                    return device2;
                case 1749608:
                    str2 = "ۡۧۥ";
                    iM221 = C0017.m657(str2);
                    break;
                case 1749640:
                    str = "۠۟۠";
                    iM221 = C0013.m152(str);
                    break;
                case 1751686:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str2 = "ۡۤۧ";
                        device2 = device;
                        iM221 = C0017.m657(str2);
                    } else {
                        iM221 = C0013.f2 + C0015.f6 + 1749998;
                        device2 = device;
                    }
                    break;
                case 1754415:
                    iM221 = (C0014.f3 + C0014.f3) ^ 1750766;
                    break;
                default:
                    return device2;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦ۟ۥۥ, reason: not valid java name and contains not printable characters */
    public static boolean m370(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return Hawk.put((String) obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۣۢۤ, reason: not valid java name and contains not printable characters */
    public static long m371(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((Appoint) obj).getTime();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۤۢۢ, reason: not valid java name and contains not printable characters */
    public static String m372(long j) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return O_0011.O_0005(j);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۦۤ۟, reason: not valid java name and contains not printable characters */
    public static int m373(Object obj) {
        String str = null;
        int iM152 = C0013.m152("ۢۤۡ");
        int i = 0;
        int i2 = 0;
        while (true) {
            switch (iM152) {
                case 56320:
                    if (C0017.f10 <= 0) {
                        iM152 = C0017.m657("ۣ۟۟");
                        i2 = i;
                    } else {
                        iM152 = (C0013.f2 / C0013.f2) + 1748863;
                        i2 = i;
                    }
                    break;
                case 56449:
                    i = ((p_0033.O_0009) obj).f941O_0003;
                    iM152 = C0017.f10 <= 0 ? C0013.m152("ۡۧۧ") : C0013.m152("۠۠");
                    break;
                case 1746690:
                case 1754506:
                    iM152 = (C0013.f2 * C0015.f6) ^ 1967942;
                    break;
                case 1746691:
                    iM152 = (C0014.f3 | C0013.f2) ^ (-1754246);
                    break;
                case 1748864:
                    return i2;
                case 1748865:
                    if (C0017.f10 / (C0016.f9 * 5116) != 0) {
                        C0014.f3 = 26;
                        str = "ۦۣۣ";
                    } else {
                        str = "ۢۤۡ";
                    }
                    iM152 = C0013.m152(str);
                    break;
                case 1749727:
                    if (C0017.m696() >= 0) {
                        iM152 = C0015.m552(C0013.f2 + (C0014.f3 + (-5782)) >= 0 ? "ۧۤ۟" : "ۤۥ");
                    } else {
                        iM152 = (C0014.f3 | C0013.f2) ^ (-1754246);
                    }
                    break;
                case 1754381:
                    iM152 = C0016.m643(str);
                    break;
                case 1754413:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 59;
                        iM152 = C0013.m152("ۧ۟ۥ");
                        i2 = 0;
                    } else {
                        iM152 = C0013.m152("ۧۤ۟");
                        i2 = 0;
                    }
                    break;
                case 1754530:
                    String str2 = C0014.f3 <= 0 ? "ۧ۠ۦ" : "ۣۧۦ";
                    iM152 = C0016.m643(str2);
                    break;
                default:
                    return i2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x002f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۦۣۧ, reason: not valid java name and contains not printable characters */
    public static void m374(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0002) obj).unregisterListener((p_0010.O_0009) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۧۧۥ, reason: not valid java name and contains not printable characters */
    public static O_0007 m375(Object obj) {
        String str;
        String str2;
        String str3;
        int iM657 = C0017.m657("ۦۨ۠");
        O_0007 o_0007 = null;
        O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = null;
        O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = null;
        while (true) {
            switch (iM657) {
                case 56446:
                    return o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2;
                case 1747928:
                    if (C0014.f3 % (C0014.f3 % 6276) != 0) {
                        C0016.m649();
                        iM657 = C0016.m643("ۧۨۥ");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                    } else {
                        str3 = "ۤۢ";
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                        iM657 = C0017.m657(str3);
                    }
                    break;
                case 1749603:
                    iM657 = C0015.m553() >= 0 ? C0017.m657("ۦۨ۠") : (C0017.f10 * C0013.f2) ^ (-1989946);
                    break;
                case 1749672:
                case 1754660:
                    iM657 = (C0013.f2 / C0013.f2) + 56445;
                    break;
                case 1750624:
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = ((p_0080.O_0006) obj).f2094O_0016;
                    iM657 = (C0013.f2 | (C0013.f2 + 6302)) >= 0 ? C0017.m657("ۣۢ۟") : (C0015.f6 + C0017.f10) ^ 1747958;
                    break;
                case 1752555:
                    o_0007 = null;
                    iM657 = C0017.m657("ۦۣۢ");
                    break;
                case 1753511:
                    if ((C0014.f3 | (C0013.f2 - 2244)) >= 0) {
                        C0016.m649();
                        str3 = "ۨۥۤ";
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = o_0007;
                        iM657 = C0017.m657(str3);
                    } else {
                        iM657 = (C0014.f3 | C0014.f3) ^ 1749072;
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2 = o_0007;
                    }
                    break;
                case 1753670:
                    if (C0013.f2 / (C0016.f9 + 8133) != 0) {
                        str = "ۣۤۤ";
                    } else {
                        str = "ۥۢۨ";
                    }
                    iM657 = C0016.m643(str);
                    break;
                case 1753694:
                    if (C0014.m223() < 0) {
                        if (C0013.f2 / (C0016.f9 + 8133) != 0) {
                            str = "ۣۤۤ";
                        } else {
                            str = "ۥۢۨ";
                        }
                        iM657 = C0016.m643(str);
                    } else if (C0014.f3 <= 0) {
                        iM657 = C0017.m657("ۦۣۢ");
                    }
                    break;
                case 1755527:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        str2 = "ۡۧۧ";
                    } else {
                        str2 = "ۦۨ۠";
                    }
                    iM657 = C0017.m657(str2);
                    break;
                default:
                    return o000000ooO00OO0OoOO0OO0o00000oo000oo0oO2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۨۡۦ, reason: not valid java name and contains not printable characters */
    public static ArrayList m376(Object obj) {
        String str;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        int iM552 = C0015.m552("ۥۦ۟");
        while (true) {
            switch (iM552) {
                case 56506:
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                    } else {
                        iM552 = (C0017.f10 * C0016.f9) + 1383808;
                    }
                    break;
                case 1746690:
                case 1747683:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 88;
                        iM552 = C0016.m643("۟ۢۨ");
                    } else {
                        iM552 = (C0017.f10 * C0014.f3) ^ 1952777;
                    }
                    break;
                case 1749570:
                    iM552 = C0016.f9 <= 0 ? C0017.m657("ۢ۟۟") : C0013.m152("ۦۢۧ");
                    break;
                case 1750691:
                    ArrayList arrayList3 = ((p_0051.O_0001) obj).f880O_0001;
                    iM552 = 1754812 + (C0014.f3 % C0015.f6);
                    arrayList = arrayList3;
                    break;
                case 1752547:
                    iM552 = (C0017.f10 * C0015.f6) + 2388945;
                    break;
                case 1752648:
                    if (C0016.f9 <= 0) {
                        str = "ۨۤۤ";
                        iM552 = C0013.m152(str);
                    } else {
                        iM552 = (C0013.f2 ^ C0013.f2) + 1749570;
                    }
                    break;
                case 1752670:
                    if (C0015.m553() < 0) {
                        if (C0013.m114() <= 0) {
                            C0016.m649();
                            iM552 = C0015.m552("ۣ۠۠");
                        } else {
                            str = "ۣۤۤ";
                            iM552 = C0013.m152(str);
                        }
                    } else if (C0016.f9 <= 0) {
                        str = "ۨۤۤ";
                        iM552 = C0013.m152(str);
                    } else {
                        iM552 = (C0013.f2 ^ C0013.f2) + 1749570;
                    }
                    break;
                case 1753478:
                    return arrayList2;
                case 1753515:
                    arrayList2 = null;
                    iM552 = (C0016.f9 * C0016.f9) ^ 141214;
                    break;
                case 1755375:
                    arrayList2 = arrayList;
                    iM552 = C0017.m657("ۦۡۡ");
                    break;
                default:
                    return arrayList2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۨۦۣ, reason: not valid java name and contains not printable characters */
    public static String m377(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((ZLives) obj).fetch((String) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۧ۠, reason: not valid java name and contains not printable characters */
    public static void m378(Object obj, Object obj2) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۤۢۦ");
        while (true) {
            switch (iM657) {
                case 1746719:
                    return;
                case 1747811:
                case 1749607:
                    if (C0013.f2 - (C0013.f2 | 2624) == 0) {
                        str = "۟۠۠";
                        iM657 = C0013.m152(str);
                    } else {
                        C0016.f9 = 61;
                        str2 = "ۦ۟";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1748892:
                    if (C0017.f10 * (C0013.f2 | (-2399)) >= 0) {
                        C0013.f2 = 57;
                        iM657 = C0016.m643("۟۠۠");
                    } else {
                        iM657 = (C0015.f6 | C0016.f9) + 1750124;
                    }
                    break;
                case 1751592:
                    if (C0013.m114() <= 0) {
                        str2 = "ۣۡۨ";
                        iM657 = C0013.m152(str2);
                    } else if (C0013.f2 % (C0013.f2 | 6926) >= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("۠ۤۧ");
                    } else {
                        str2 = "ۨۨ۟";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1753480:
                    if (C0017.f10 + C0014.f3 + 9130 <= 0) {
                        C0017.f10 = 3;
                        str = "ۣ۟ۤ";
                    } else {
                        str = "ۤۢۦ";
                    }
                    iM657 = C0013.m152(str);
                    break;
                case 1755591:
                    str2 = "ۣۡۨ";
                    iM657 = C0013.m152(str2);
                    break;
                case 1755615:
                    try { p_0023.O_0009.O_0001((ArrayList) obj, (Date) obj2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    iM657 = (C0017.f10 * C0014.f3) + 1284496;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static WebSocket m379(Object obj) {
        String str;
        int iM657 = C0017.m657("ۣ۠۟");
        WebSocket webSocket = null;
        WebSocket webSocket2 = null;
        while (true) {
            switch (iM657) {
                case 56324:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 59;
                        str = "۟ۤۦ";
                        webSocket2 = null;
                    } else {
                        str = "ۤ۟ۤ";
                        webSocket2 = null;
                    }
                    iM657 = C0016.m643(str);
                    break;
                case 56476:
                    if (C0015.f6 + C0014.f3 + 5603 <= 0) {
                        C0016.m649();
                        iM657 = C0013.m152("ۣۢۦ");
                    } else {
                        iM657 = (C0017.f10 ^ C0017.f10) ^ 1747772;
                    }
                    break;
                case 1746849:
                    if (C0014.f3 / (C0014.f3 % (-1580)) <= 0) {
                        C0013.f2 = 98;
                        iM657 = C0016.m643("ۡۡۡ");
                    } else {
                        str = "۠ۤ";
                        iM657 = C0016.m643(str);
                    }
                    break;
                case 1747772:
                    iM657 = C0013.m114() > 0 ? (C0017.f10 ^ C0013.f2) ^ (-1748353) : (C0017.f10 + C0014.f3) ^ 1745609;
                    break;
                case 1748673:
                    return webSocket2;
                case 1748796:
                    webSocket = ((O_0028) obj).f1534O_0001;
                    iM657 = C0013.m152(C0015.f6 >= 0 ? "ۡۥ۠" : "ۣۢۡ");
                    break;
                case 1749636:
                    if (C0014.f3 - (C0015.f6 - 5283) <= 0) {
                        C0016.m649();
                        iM657 = C0015.m552("ۨۨۥ");
                        webSocket2 = webSocket;
                    } else {
                        iM657 = (C0014.f3 | C0014.f3) + 1748110;
                        webSocket2 = webSocket;
                    }
                    break;
                case 1750664:
                    return webSocket2;
                case 1751497:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM657 = C0016.m643("ۣۢۡ");
                    } else {
                        iM657 = (C0017.f10 ^ C0015.f6) ^ (-1752576);
                    }
                    break;
                case 1752524:
                case 1755621:
                    if ((C0014.f3 | C0013.f2 | 4047) >= 0) {
                        C0016.f9 = 63;
                        iM657 = C0016.m643("ۤۢۤ");
                    } else {
                        iM657 = C0016.f9 + C0015.f6 + 1749006;
                    }
                    break;
                default:
                    return webSocket2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x000e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۧۦ, reason: not valid java name and contains not printable characters */
    public static void m380(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).setProgressManager((ProgressManager) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۥۣ۠, reason: not valid java name and contains not printable characters */
    public static void m381(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0026) obj).O_0009();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۥۦۨ, reason: not valid java name and contains not printable characters */
    public static com.android.cast.dlna.dmr.service.O_0002 m382(Object obj) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۥۣۥ");
        com.android.cast.dlna.dmr.service.O_0002 o_0002 = null;
        com.android.cast.dlna.dmr.service.O_0002 o_00022 = null;
        while (true) {
            switch (iM657) {
                case 1746688:
                    o_0002 = ((DLNARendererService) obj).f2807O_0003;
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 21;
                    }
                    iM657 = C0013.m152("ۨ۟ۤ");
                    break;
                case 1748859:
                case 1749606:
                    if (C0015.f6 - (C0017.f10 ^ 4514) >= 0) {
                        C0014.f3 = 30;
                        iM657 = C0017.m657("ۥۦ۟");
                    } else {
                        iM657 = (C0017.f10 % C0013.f2) + 1753542;
                    }
                    break;
                case 1749633:
                    iM657 = (C0014.f3 ^ (C0016.f9 | 7144)) <= 0 ? C0013.m152("ۧۦۤ") : (C0016.f9 / C0013.f2) + 1748860;
                    break;
                case 1749638:
                    if (C0015.f6 * (C0016.f9 | 695) >= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۥۣۥ");
                        o_00022 = null;
                    } else {
                        iM657 = C0017.m657("ۢۡ۠");
                        o_00022 = null;
                    }
                    break;
                case 1750656:
                    if ((C0013.f2 ^ (C0016.f9 / 4406)) >= 0) {
                        C0016.f9 = 43;
                        str2 = "ۡۧۤ";
                    } else {
                        str2 = "ۨۤ۠";
                    }
                    iM657 = C0014.m221(str2);
                    break;
                case 1752583:
                    if (C0013.m114() < 0) {
                        if ((C0013.f2 ^ (C0016.f9 / 4406)) >= 0) {
                            C0016.f9 = 43;
                            str2 = "ۡۧۤ";
                        } else {
                            str2 = "ۨۤ۠";
                        }
                        iM657 = C0014.m221(str2);
                    } else {
                        str = "۟۟۠";
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1753575:
                    return o_00022;
                case 1754597:
                    iM657 = (C0013.f2 - C0017.f10) + 1753798;
                    break;
                case 1755341:
                    str2 = "ۦۤۥ";
                    o_00022 = o_0002;
                    iM657 = C0014.m221(str2);
                    break;
                case 1755492:
                    if (C0017.f10 * (C0013.f2 % 1080) >= 0) {
                        str = "ۢ۠ۤ";
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = C0013.f2 + C0014.f3 + 1749469;
                    }
                    break;
                default:
                    return o_00022;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۧ۠ۤ, reason: not valid java name and contains not printable characters */
    public static int m383(Object obj) {
        int i;
        int i2 = 0;
        int iM552 = C0015.m552("۠ۡ");
        int i3 = 0;
        while (true) {
            switch (iM552) {
                case 56321:
                    iM552 = C0015.m553() <= 0 ? C0017.m657("۠۠ۨ") : (C0017.f10 | C0014.f3) + 1749901;
                    break;
                case 1746695:
                    if (C0015.f6 >= 0) {
                        C0015.f6 = 66;
                        iM552 = C0017.m657("ۥۡۧ");
                    } else {
                        iM552 = (C0014.f3 - C0016.f9) ^ 56440;
                    }
                    break;
                case 1746754:
                    if ((C0016.f9 | (C0013.f2 % 3501)) >= 0) {
                        iM552 = C0015.m552("ۣۦۣ");
                        i3 = i2;
                    } else {
                        i = i2;
                        iM552 = C0013.m152("ۧۨۦ");
                        i3 = i;
                    }
                    break;
                case 1747688:
                    i2 = ((p_0033.O_0009) obj).f946O_0010;
                    iM552 = C0016.f9 * (C0015.f6 % 488) >= 0 ? C0014.m221("۠۠ۨ") : (C0016.f9 / C0014.f3) ^ 1746754;
                    break;
                case 1748736:
                case 1750752:
                    if (C0015.f6 + (C0013.f2 % (-1213)) >= 0) {
                        C0014.m223();
                        iM552 = C0017.m657("۟ۡۧ");
                    } else {
                        iM552 = (C0016.f9 | C0014.f3) + 1753706;
                    }
                    break;
                case 1750691:
                    iM552 = (C0016.f9 * C0016.f9) + 1553372;
                    break;
                case 1750724:
                    if (C0013.f2 - (C0013.f2 % 5076) != 0) {
                        C0014.m223();
                    }
                    iM552 = C0013.m152("ۤ۠ۤ");
                    break;
                case 1751528:
                    if (C0013.m114() <= 0) {
                        i = 0;
                        iM552 = C0013.m152("ۧۨۦ");
                        i3 = i;
                    } else {
                        iM552 = C0016.m643("ۣۤۤ");
                        i3 = 0;
                    }
                    break;
                case 1752586:
                    return i3;
                case 1754661:
                    return i3;
                default:
                    return i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۨ۟۟, reason: not valid java name and contains not printable characters */
    public static int m384(Object obj) {
        Object obj2;
        int i;
        String str;
        int i2;
        String str2;
        int iM221 = C0014.m221("ۥ۠ۨ");
        int i3 = 0;
        int i4 = 0;
        while (true) {
            switch (iM221) {
                case 56482:
                    return i4;
                case 1746814:
                case 1755401:
                    iM221 = (C0015.f6 / C0013.f2) + 56481;
                    break;
                case 1746820:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 30;
                        str2 = "ۡ۟ۥ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = (C0014.f3 + C0017.f10) ^ 1751237;
                    }
                    break;
                case 1746970:
                    str = "ۤۥ۠";
                    i4 = 0;
                    iM221 = C0017.m657(str);
                    break;
                case 1747685:
                    if ((C0017.f10 ^ (C0017.f10 + 6684)) <= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("۠۟ۦ");
                    } else {
                        str2 = "ۦۥۢ";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1749858:
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 8;
                        iM221 = C0016.m643("۠۠ۥ");
                        i4 = i3;
                    } else {
                        i2 = i3;
                        obj2 = "ۥۧ";
                        i = i2;
                        iM221 = C0015.m552(obj2);
                        i4 = i;
                    }
                    break;
                case 1750756:
                    i3 = ((p_0033.O_0009) obj).f945O_0008;
                    if (C0017.f10 * (C0016.f9 + 4178) > 0) {
                        obj2 = "ۢۨۨ";
                        i = i4;
                        iM221 = C0015.m552(obj2);
                        i4 = i;
                    } else {
                        C0014.m223();
                        str = "ۤۥ۠";
                        iM221 = C0017.m657(str);
                    }
                    break;
                case 1751679:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۢۨۨ");
                    } else {
                        str2 = "ۣ۟ۢ";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1752493:
                    if (C0017.m696() > 0) {
                        if (C0016.f9 % (C0014.f3 * 3944) <= 0) {
                            C0013.f2 = 78;
                            iM221 = C0014.m221("ۨۡۢ");
                        } else {
                            iM221 = C0014.m221("ۣۦۧ");
                        }
                    } else if ((C0017.f10 ^ (C0017.f10 + 6684)) <= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("۠۟ۦ");
                    } else {
                        str2 = "ۦۥۢ";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1753603:
                    if (C0017.m696() <= 0) {
                        i2 = i4;
                        obj2 = "ۥۧ";
                        i = i2;
                        iM221 = C0015.m552(obj2);
                        i4 = i;
                    } else {
                        iM221 = (C0016.f9 % C0015.f6) + 1746528;
                    }
                    break;
                default:
                    return i4;
            }
        }
    }

    /* JADX INFO: renamed from: ۟ۨۦۣ, reason: not valid java name and contains not printable characters */
    public static void m385() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0023.O_0001.O_0013();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠۟ۥۥ, reason: not valid java name and contains not printable characters */
    public static p_0042.O_0001 m386() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0042.O_0001.O_0003();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۠۠۠۠, reason: not valid java name and contains not printable characters */
    public static void m387(Object obj, int i, int i2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).onInfo(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠۠ۤۢ, reason: not valid java name and contains not printable characters */
    public static p_0010.O_0001 m388() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0002.f61O_0012;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠۠ۦۨ, reason: not valid java name and contains not printable characters */
    public static ExecutorService m389() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0047.O_0001.f1072O_0002;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۢۥۨ, reason: not valid java name and contains not printable characters */
    public static BitMatrix m390(Object obj, Object obj2, Object obj3, int i, int i2, Object obj4) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((QRCodeWriter) obj).encode((String) obj2, (BarcodeFormat) obj3, i, i2, (Map) obj4);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۥۤ, reason: not valid java name and contains not printable characters */
    public static void m391(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        O_0002.O_0002((DeviceType) obj);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0013 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۥۧ, reason: not valid java name and contains not printable characters */
    public static int m392() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0007.f190O_0002;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۨ, reason: not valid java name and contains not printable characters */
    public static com.bumptech.glide.O_0015 m393(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((com.bumptech.glide.O_0015) obj).O_0017((p_0038.O_0001) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۤۢۤ, reason: not valid java name and contains not printable characters */
    public static String m394(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return PxpUtil.scheme((String) obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۥۦ, reason: not valid java name and contains not printable characters */
    public static LivePlayActivity m395(Object obj) {
        String str;
        String str2;
        LivePlayActivity livePlayActivity;
        String str3;
        String str4;
        int iM152 = C0013.m152("ۧۦۦ");
        LivePlayActivity livePlayActivity2 = null;
        LivePlayActivity livePlayActivity3 = null;
        while (true) {
            switch (iM152) {
                case 56537:
                case 1746881:
                    if ((C0013.f2 ^ (C0016.f9 / (-7265))) >= 0) {
                        C0016.m649();
                        iM152 = C0017.m657("ۣۨۧ");
                    } else {
                        iM152 = (C0016.f9 / C0017.f10) ^ 1746693;
                    }
                    break;
                case 56543:
                    livePlayActivity = ((p_0023.O_0015) obj).f1425O_0001;
                    if (C0014.f3 <= 0) {
                        str2 = "۟۟ۥ";
                        iM152 = C0013.m152(str2);
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM152 = (C0017.f10 % C0014.f3) + 1747616;
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1746693:
                    return livePlayActivity3;
                case 1747874:
                    if ((C0017.f10 ^ (C0013.f2 ^ (-9921))) <= 0) {
                        C0013.f2 = 74;
                        iM152 = C0016.m643("ۣ۟ۤ");
                        livePlayActivity3 = livePlayActivity2;
                    } else {
                        str2 = "۟۟ۥ";
                        livePlayActivity = livePlayActivity2;
                        livePlayActivity3 = livePlayActivity2;
                        iM152 = C0013.m152(str2);
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1749605:
                    if (C0016.f9 + (C0016.f9 - 4898) < 0) {
                        str4 = "ۣ۟ۦ";
                        livePlayActivity3 = null;
                        iM152 = C0014.m221(str4);
                    } else {
                        C0013.m114();
                        str = "ۧۦۥ";
                        livePlayActivity3 = null;
                        iM152 = C0014.m221(str);
                    }
                    break;
                case 1750536:
                    str3 = "ۧۦۥ";
                    iM152 = C0013.m152(str3);
                    break;
                case 1750538:
                    iM152 = C0014.m223() <= 0 ? C0016.m643("ۧ۠ۥ") : (C0016.f9 ^ C0013.f2) + 1746933;
                    break;
                case 1754412:
                    if (C0016.f9 % (C0015.f6 | 9855) <= 0) {
                        C0015.m553();
                        str3 = "ۨ۠ۧ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0014.f3 % C0013.f2) ^ 1754446;
                    }
                    break;
                case 1754598:
                    if (C0013.f2 + C0017.f10 + 3763 <= 0) {
                        str4 = "ۧ۠";
                        iM152 = C0014.m221(str4);
                    } else {
                        iM152 = (C0014.f3 % C0015.f6) + 1749042;
                    }
                    break;
                case 1754599:
                    if (C0015.m553() >= 0) {
                        str3 = "ۧۦۥ";
                        iM152 = C0013.m152(str3);
                    } else if (C0017.m696() <= 0) {
                        C0014.f3 = 50;
                        iM152 = C0016.m643("۠ۦۨ");
                    } else {
                        str = "ۧۦ";
                        iM152 = C0014.m221(str);
                    }
                    break;
                default:
                    return livePlayActivity3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۥۨۤ, reason: not valid java name and contains not printable characters */
    public static int m396() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0056.O_0001.f1595O_0001;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۨۨۦ, reason: not valid java name and contains not printable characters */
    public static void m397(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0047.O_0001.O_0031((ExecutorService) obj);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۡ۟۟, reason: not valid java name and contains not printable characters */
    public static String m398(Object obj, Object obj2, Object obj3) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0015((StringBuilder) obj, (String) obj2, (String) obj3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۡ۠ۤ, reason: not valid java name and contains not printable characters */
    public static Object m399(Object obj) {
        String str;
        Object obj2;
        String str2;
        int iM152 = C0013.m152("۟۟ۦ");
        Object obj3 = null;
        Object obj4 = null;
        while (true) {
            switch (iM152) {
                case 56350:
                    return obj4;
                case 1746694:
                    if (C0014.m223() < 0) {
                        iM152 = (C0013.f2 % C0016.f9) + 1752884;
                    } else {
                        str2 = "ۦۦۢ";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1746720:
                    iM152 = C0014.m221("۟۟ۦ");
                    break;
                case 1748769:
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        str2 = "ۢۢۥ";
                        obj4 = null;
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = (C0014.f3 ^ C0015.f6) + 1755743;
                        obj4 = null;
                    }
                    break;
                case 1749570:
                    iM152 = (C0013.f2 % C0016.f9) + 1752884;
                    break;
                case 1749640:
                case 1753697:
                    iM152 = C0016.m643("ۡ۟");
                    break;
                case 1749669:
                    str = "ۡ۟";
                    obj2 = obj3;
                    obj4 = obj3;
                    iM152 = C0015.m552(str);
                    obj3 = obj2;
                    break;
                case 1752490:
                    iM152 = (C0016.f9 - C0014.f3) ^ (-1748826);
                    break;
                case 1753634:
                    obj2 = ((p_0042.O_0001) obj).f1055O_0002;
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 79;
                        str = "ۡ۟";
                        iM152 = C0015.m552(str);
                        obj3 = obj2;
                    } else {
                        iM152 = (C0016.f9 / C0014.f3) + 1749669;
                        obj3 = obj2;
                    }
                    break;
                case 1755433:
                    if ((C0015.f6 | (C0015.f6 ^ 1906)) >= 0) {
                        C0013.m114();
                        iM152 = C0013.m152("ۦۣۨ");
                    } else {
                        iM152 = C0017.f10 + C0013.f2 + 1749213;
                    }
                    break;
                default:
                    return obj4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۢۢۨ, reason: not valid java name and contains not printable characters */
    public static String m400(Object obj) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM152 = C0013.m152("ۣ۠ۡ");
        while (true) {
            switch (iM152) {
                case 1746850:
                case 1751585:
                    iM152 = C0014.m221("۠ۦۡ");
                    break;
                case 1746873:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 54;
                        str = "ۦ۠ۤ";
                    } else {
                        str = "ۣ۠ۡ";
                    }
                    iM152 = C0017.m657(str);
                    break;
                case 1746972:
                    iM152 = C0014.m221((C0013.f2 ^ (C0015.f6 / 4012)) >= 0 ? "ۤۢ۟" : "ۣۤۥ");
                    break;
                case 1747714:
                    if (C0015.m553() <= 0) {
                        str2 = "ۣۦ۟";
                        iM152 = C0014.m221(str2);
                    } else if (C0014.f3 * (C0015.f6 ^ (-1299)) <= 0) {
                        str3 = "ۣۧ۟";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0016.f9 % C0015.f6) + 1746530;
                    }
                    break;
                case 1747867:
                    return str5;
                case 1749760:
                    iM152 = C0016.f9 <= 0 ? C0013.m152("۟ۥ۟") : C0014.m221("۟ۤۧ");
                    break;
                case 1749827:
                    if (C0016.f9 + (C0014.f3 / 3645) <= 0) {
                        str5 = str4;
                        iM152 = C0017.m657("ۢۧۨ");
                    } else {
                        str5 = str4;
                        iM152 = (C0016.f9 - C0016.f9) + 1747867;
                    }
                    break;
                case 1750748:
                    String str6 = ((O_0005) obj).f922O_0013;
                    iM152 = 1633575 ^ (C0013.f2 * C0013.f2);
                    str4 = str6;
                    break;
                case 1751622:
                    if (C0015.f6 * (C0017.f10 / 1266) == 0) {
                        str3 = "ۢۥۣ";
                        str5 = null;
                        iM152 = C0013.m152(str3);
                    } else {
                        str2 = "۟ۤۧ";
                        str5 = null;
                        iM152 = C0014.m221(str2);
                    }
                    break;
                case 1752674:
                    if (C0014.f3 * (C0015.f6 ^ (-1299)) <= 0) {
                        str3 = "ۣۧ۟";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0016.f9 % C0015.f6) + 1746530;
                    }
                    break;
                default:
                    return str5;
            }
        }
    }

    /* JADX INFO: renamed from: ۣۡۦۧ, reason: not valid java name and contains not printable characters */
    public static void m401(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).releaseRenderView();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۤۨۦ, reason: not valid java name and contains not printable characters */
    public static int m402(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return O_0026.O_0006((ArrayList) obj);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۥۥۨ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0001 m403() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0001.O_0006();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۦ۠ۡ, reason: not valid java name and contains not printable characters */
    public static boolean m404(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0033.O_0009) obj).O_0001();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۦۣۤ, reason: not valid java name and contains not printable characters */
    public static String m405(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((BaseVideoView) obj).getAudioTrack();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۧۨۡ, reason: not valid java name and contains not printable characters */
    public static ConcurrentHashMap m406(Object obj) {
        String str;
        ConcurrentHashMap concurrentHashMap = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        int iM221 = C0014.m221("ۥۤۥ");
        while (true) {
            switch (iM221) {
                case 56510:
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 54;
                        str = "ۡ۠۠";
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = (C0016.f9 * C0017.f10) + 1389732;
                    }
                    break;
                case 1747808:
                    iM221 = (C0015.f6 * C0016.f9) ^ (-2064535);
                    break;
                case 1748677:
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        concurrentHashMap2 = concurrentHashMap;
                        iM221 = C0013.m152("ۡۡۥ");
                    } else {
                        concurrentHashMap2 = concurrentHashMap;
                        iM221 = C0015.m552("ۢۧۥ");
                    }
                    break;
                case 1748707:
                    str = "ۣۤۧ";
                    iM221 = C0016.m643(str);
                    break;
                case 1748735:
                    if (C0014.m223() <= 0) {
                        C0015.m553();
                        concurrentHashMap2 = null;
                        iM221 = C0015.m552("ۣۤۧ");
                    } else {
                        concurrentHashMap2 = null;
                        iM221 = C0015.m552("۠ۤۤ");
                    }
                    break;
                case 1749824:
                    return concurrentHashMap2;
                case 1751494:
                    ConcurrentHashMap concurrentHashMap3 = ((O_0030) obj).f1541O_0001;
                    if (C0016.f9 - (C0014.f3 | 6511) >= 0) {
                        C0014.f3 = 62;
                        iM221 = C0017.m657("ۦ۟ۥ");
                        concurrentHashMap = concurrentHashMap3;
                    } else {
                        iM221 = (-1748090) ^ (C0016.f9 ^ C0015.f6);
                        concurrentHashMap = concurrentHashMap3;
                    }
                    break;
                case 1751624:
                    iM221 = C0013.m152("ۣۡۡ");
                    break;
                case 1751683:
                case 1753420:
                    if (C0015.f6 * (C0014.f3 | (-658)) <= 0) {
                        C0014.f3 = 92;
                        iM221 = C0015.m552("ۣۧ۠");
                    } else {
                        iM221 = (C0017.f10 % C0017.f10) ^ 1749824;
                    }
                    break;
                case 1752614:
                    if (C0013.m114() >= 0) {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1750589;
                    } else {
                        str = "ۣۤۧ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                default:
                    return concurrentHashMap2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x004d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۨۨ۟, reason: not valid java name and contains not printable characters */
    public static void m407(Object obj, Object obj2, int i, Object obj3) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((LivePlayActivity) obj).O_0030((ArrayList) obj2, i, (p_0033.O_0009) obj3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۢ۟۟ۡ, reason: not valid java name and contains not printable characters */
    public static String m408(Object obj) {
        String str;
        String str2;
        String str3 = null;
        String str4 = null;
        int iM643 = C0016.m643("ۡ۠");
        while (true) {
            switch (iM643) {
                case 56351:
                    if (C0014.m223() > 0) {
                        iM643 = C0013.m152("ۦۢ۠");
                    } else {
                        str2 = "ۢۤۦ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1746696:
                    str4 = null;
                    iM643 = C0014.f3 + C0013.f2 + 1746585;
                    break;
                case 1746754:
                    str = "ۧۢ۠";
                    iM643 = C0016.m643(str);
                    break;
                case 1747655:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        str4 = str3;
                        iM643 = C0016.m643("ۡ۠");
                    } else {
                        str4 = str3;
                        iM643 = (C0013.f2 % C0015.f6) + 1750096;
                    }
                    break;
                case 1748833:
                case 1754469:
                    if (C0017.f10 - (C0017.f10 % (-1035)) == 0) {
                        str = "ۣۢۧ";
                        iM643 = C0016.m643(str);
                    } else {
                        C0013.f2 = 75;
                        str2 = "ۣۨۤ";
                        iM643 = C0016.m643(str2);
                    }
                    break;
                case 1748893:
                    str = C0013.f2 >= 0 ? "۠ۤ۟" : "ۡ۠";
                    iM643 = C0016.m643(str);
                    break;
                case 1749702:
                    return str4;
                case 1749732:
                    iM643 = C0013.f2 + C0015.f6 + 1747865;
                    break;
                case 1753508:
                    String str5 = ((O_0005) obj).f921O_0014;
                    if (C0016.f9 + (C0015.f6 * (-4754)) <= 0) {
                        C0016.f9 = 99;
                        iM643 = C0016.m643("ۡۦۦ");
                        str3 = str5;
                    } else {
                        iM643 = 1747792 + (C0017.f10 | C0013.f2);
                        str3 = str5;
                    }
                    break;
                case 1754384:
                    str2 = "ۢۤۦ";
                    iM643 = C0016.m643(str2);
                    break;
                default:
                    return str4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x003f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۢ۠۠, reason: not valid java name and contains not printable characters */
    public static void m409(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0076.O_0015.setJsCode((String) obj);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x001d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۡۤۡ, reason: not valid java name and contains not printable characters */
    public static GradientDrawable m410() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0023.O_0002.f1356O_0012;
    }

    /* JADX INFO: renamed from: ۢۡۨ۟, reason: not valid java name and contains not printable characters */
    public static void m411(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0063.O_0001) obj).setDoubleTapTogglePlayEnabled(z);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۢۧ۠, reason: not valid java name and contains not printable characters */
    public static String m412(int i, Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0005(i, (String) obj);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۢ۠, reason: not valid java name and contains not printable characters */
    public static void m413(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).release();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۤۦۨ, reason: not valid java name and contains not printable characters */
    public static com.bumptech.glide.O_0002 m414(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return com.bumptech.glide.O_0002.O_0002((Context) obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۤۨۥ, reason: not valid java name and contains not printable characters */
    public static void m415(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0042.O_0005) obj).O_0014();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x007a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۥۣۥ, reason: not valid java name and contains not printable characters */
    public static StringBuilder m416(int i, Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0017(i, (String) obj, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۥۧۢ, reason: not valid java name and contains not printable characters */
    public static ArrayList m417(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj2;
        String str;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        int iM152 = C0013.m152("۠۠ۢ");
        while (true) {
            switch (iM152) {
                case 56511:
                    return arrayList4;
                case 1746908:
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 80;
                        arrayList = arrayList3;
                        obj2 = "ۣ۟۠";
                        arrayList2 = arrayList;
                    } else {
                        obj2 = "ۨ۟ۤ";
                        arrayList2 = arrayList3;
                    }
                    arrayList3 = arrayList2;
                    iM152 = C0013.m152(obj2);
                    break;
                case 1747679:
                    if ((C0015.f6 ^ (C0013.f2 % (-8987))) <= 0) {
                        C0014.m223();
                        str = "ۢۦۦ";
                    } else {
                        str = "۟ۦۣ";
                    }
                    iM152 = C0015.m552(str);
                    break;
                case 1747682:
                    if (C0013.m114() >= 0) {
                        iM152 = C0014.m221("ۣۧۨ");
                    } else {
                        if ((C0015.f6 ^ (C0013.f2 % (-8987))) <= 0) {
                            C0014.m223();
                            str = "ۢۦۦ";
                        } else {
                            str = "۟ۦۣ";
                        }
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1750532:
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        arrayList4 = arrayList3;
                        iM152 = C0014.m221("۠۠ۢ");
                    } else {
                        arrayList4 = arrayList3;
                        iM152 = (C0013.f2 ^ C0014.f3) ^ (-57094);
                    }
                    break;
                case 1752608:
                case 1754596:
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM152 = C0015.m552("ۣۧ۠");
                    } else {
                        iM152 = (C0017.f10 * C0017.f10) - 617530;
                    }
                    break;
                case 1752648:
                    iM152 = (C0017.f10 / C0013.f2) + 1747684;
                    break;
                case 1754508:
                    arrayList = ((p_0037.O_0010) obj).f1112O_0001;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM152 = C0014.m221("ۨ۟ۤ");
                        arrayList3 = arrayList;
                    } else {
                        obj2 = "ۣ۟۠";
                        arrayList2 = arrayList;
                        arrayList3 = arrayList2;
                        iM152 = C0013.m152(obj2);
                    }
                    break;
                case 1754570:
                    iM152 = (C0013.f2 / C0016.f9) + 1754596;
                    break;
                case 1755341:
                    if (C0013.m114() <= 0) {
                        arrayList4 = null;
                        iM152 = C0014.m221("۟ۦۣ");
                    } else {
                        arrayList4 = null;
                        iM152 = (C0013.f2 * C0017.f10) + 2078044;
                    }
                    break;
                default:
                    return arrayList4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۦ۟ۡ, reason: not valid java name and contains not printable characters */
    public static void m418(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).resume();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۦۣ۟, reason: not valid java name and contains not printable characters */
    public static void m419(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0003) obj).setListener((p_0063.O_0002) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۦۤۢ, reason: not valid java name and contains not printable characters */
    public static void m420(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        O_0002.O_0001((Device) obj);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x004c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۢۨۨ۠, reason: not valid java name and contains not printable characters */
    public static TextView m421(Object obj) {
        String str;
        String str2;
        TextView textView = null;
        TextView textView2 = null;
        int iM552 = C0015.m552("ۦۢۥ");
        while (true) {
            switch (iM552) {
                case 56540:
                    TextView textView3 = ((O_0033) obj).f3254O_0010;
                    iM552 = 1746464 + (C0017.f10 ^ C0014.f3);
                    textView = textView3;
                    break;
                case 1746726:
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 72;
                        str2 = "ۨۢۦ";
                    } else {
                        str2 = "ۧۢ۟";
                    }
                    textView2 = textView;
                    iM552 = C0016.m643(str2);
                    break;
                case 1747809:
                    if (C0017.f10 * C0015.f6 * (-2464) <= 0) {
                        C0014.m223();
                        str = "ۦۢۥ";
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = C0015.f6 + C0015.f6 + 1756986;
                    }
                    break;
                case 1749856:
                    iM552 = C0016.m643(C0016.f9 <= 0 ? "ۣۧۦ" : "ۦۢۥ");
                    break;
                case 1751741:
                case 1755438:
                    iM552 = (C0015.f6 | C0014.f3) ^ (-1754209);
                    break;
                case 1752732:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 59;
                        iM552 = C0017.m657("ۨۢۨ");
                    } else {
                        iM552 = (C0014.f3 / C0013.f2) + 1751742;
                    }
                    break;
                case 1753513:
                    if (C0017.m696() >= 0) {
                        iM552 = C0013.m152("ۣۧ");
                    } else if (C0016.f9 <= 0) {
                        C0017.f10 = 49;
                        iM552 = C0013.m152("ۡ۠ۡ");
                    } else {
                        iM552 = (C0014.f3 % C0015.f6) + 1747246;
                    }
                    break;
                case 1754468:
                    return textView2;
                case 1754504:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 49;
                        iM552 = C0013.m152("ۡ۠ۡ");
                    } else {
                        iM552 = (C0014.f3 % C0015.f6) + 1747246;
                    }
                    break;
                case 1755436:
                    if (C0016.f9 <= 0) {
                        textView2 = null;
                        iM552 = C0017.m657("۠ۤۥ");
                    } else {
                        str = "ۥۨ۟";
                        textView2 = null;
                        iM552 = C0015.m552(str);
                    }
                    break;
                default:
                    return textView2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠ۢ۟, reason: not valid java name and contains not printable characters */
    public static O_0005 m422(Object obj) {
        String str;
        String str2;
        O_0005 o_0005 = null;
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        int iM657 = C0017.m657("ۣۢۥ");
        while (true) {
            switch (iM657) {
                case 56357:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                    iM657 = C0013.m152("ۧۧۤ");
                    break;
                case 1746721:
                case 1747719:
                    if (C0016.f9 * C0013.f2 * (-7599) <= 0) {
                        C0015.m553();
                        iM657 = C0017.m657("ۦ۟۠");
                    } else {
                        iM657 = C0017.f10 + C0015.f6 + 1754582;
                    }
                    break;
                case 1746937:
                    if ((C0015.f6 | (C0017.f10 / (-5670))) >= 0) {
                        C0013.f2 = 72;
                        str2 = "ۥۢ۟";
                    } else {
                        str2 = "ۣۡۢ";
                    }
                    iM657 = C0013.m152(str2);
                    break;
                case 1747807:
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        str = "ۣۡۦ";
                    } else {
                        str = "ۣۢۥ";
                    }
                    iM657 = C0017.m657(str);
                    break;
                case 1750596:
                    iM657 = C0014.f3 <= 0 ? C0016.m643("ۣۢۥ") : C0016.m643("ۧۢ۟");
                    break;
                case 1750630:
                    if (C0014.m223() < 0) {
                        if ((C0015.f6 | (C0017.f10 / (-5670))) >= 0) {
                            C0013.f2 = 72;
                            str2 = "ۥۢ۟";
                        } else {
                            str2 = "ۣۡۢ";
                        }
                        iM657 = C0013.m152(str2);
                    } else if (C0017.f10 - (C0014.f3 / (-4971)) <= 0) {
                        C0013.m114();
                        iM657 = C0017.m657("ۣ۠ۤ");
                    } else {
                        iM657 = C0014.f3 + C0017.f10 + 1754045;
                    }
                    break;
                case 1754468:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
                    iM657 = (C0016.f9 % C0013.f2) + 1755511;
                    break;
                case 1754628:
                    return o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                case 1755429:
                    O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = ((p_0033.O_0009) obj).f954O_0016;
                    if ((C0015.f6 ^ (C0015.f6 / 7465)) >= 0) {
                        C0016.m649();
                        iM657 = C0017.m657("ۧۧۤ");
                        o_0005 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                    } else {
                        iM657 = 56735 ^ (C0016.f9 % C0014.f3);
                        o_0005 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                    }
                    break;
                case 1755559:
                    str = "۠ۡۨ";
                    iM657 = C0017.m657(str);
                    break;
                default:
                    return o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
            }
        }
    }

    /* JADX INFO: renamed from: ۣۡۤۦ, reason: not valid java name and contains not printable characters */
    public static void m423(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        QbSdk.initTbsSettings((Map) obj);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۢ۟, reason: not valid java name and contains not printable characters */
    public static Object m424(Object obj) {
        String str;
        Object obj2 = null;
        Object obj3 = null;
        int iM643 = C0016.m643("۠۠ۡ");
        while (true) {
            switch (iM643) {
                case 1746850:
                    return obj3;
                case 1746971:
                case 1748860:
                    iM643 = C0016.m643((C0016.f9 | (C0014.f3 % 5898)) <= 0 ? "ۨ۟ۧ" : "۟ۤۧ");
                    break;
                case 1747681:
                    if (C0015.m553() >= 0) {
                        iM643 = C0013.f2 + (C0014.f3 | (-2662)) >= 0 ? C0017.m657("ۦۣۢ") : C0013.f2 + C0015.f6 + 1751888;
                    } else if (C0013.f2 >= 0) {
                        C0013.f2 = 40;
                        iM643 = C0017.m657("ۣۥۡ");
                    } else {
                        iM643 = C0014.f3 + C0013.f2 + 1752565;
                    }
                    break;
                case 1748679:
                    if ((C0014.f3 | (C0014.f3 * 1057)) <= 0) {
                        C0014.m223();
                        obj3 = null;
                        iM643 = C0013.m152("ۡۧۢ");
                    } else {
                        obj3 = null;
                        iM643 = (C0015.f6 * C0015.f6) + 1154807;
                    }
                    break;
                case 1748706:
                    str = C0014.m223() <= 0 ? "ۤ۠۟" : "۠۠ۡ";
                    iM643 = C0017.m657(str);
                    break;
                case 1748857:
                    obj3 = obj2;
                    iM643 = (C0013.f2 % C0016.f9) ^ (-1746476);
                    break;
                case 1750719:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 23;
                        iM643 = C0017.m657("ۡۡۧ");
                    } else {
                        str = "ۡۡۧ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1750810:
                    if (C0013.f2 + (C0014.f3 | (-2662)) >= 0) {
                    }
                    break;
                case 1752734:
                    Object obj4 = ((p_0007.O_0009) obj).f82O_0002;
                    iM643 = (-1574715) ^ (C0013.f2 * C0016.f9);
                    obj2 = obj4;
                    break;
                case 1755432:
                    iM643 = (C0014.f3 * C0017.f10) ^ 1942932;
                    break;
                default:
                    return obj3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۥۣۣ, reason: not valid java name and contains not printable characters */
    public static com.bumptech.glide.O_0002 m425(Object obj) {
        String str;
        String str2;
        int iM552 = C0015.m552("ۤۢ");
        com.bumptech.glide.O_0002 o_0002 = null;
        com.bumptech.glide.O_0002 o_00022 = null;
        while (true) {
            switch (iM552) {
                case 56387:
                    o_0002 = ((com.bumptech.glide.O_0022) obj).f2880O_0001;
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 56;
                        iM552 = C0015.m552("ۣۨ۟");
                    } else {
                        iM552 = (C0016.f9 - C0017.f10) + 1751906;
                    }
                    break;
                case 56446:
                    if (C0013.m114() > 0) {
                        if (C0017.m696() <= 0) {
                            C0013.m114();
                            iM552 = C0017.m657("ۢۧۦ");
                        } else {
                            str2 = "ۢۥ";
                            iM552 = C0017.m657(str2);
                        }
                    } else if (C0013.f2 >= 0) {
                        str = "۟ۦ۟";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = C0016.f9 + C0014.f3 + 1750582;
                    }
                    break;
                case 56509:
                    return o_00022;
                case 56573:
                    if ((C0013.f2 ^ (C0017.f10 - 2172)) <= 0) {
                        C0013.f2 = 55;
                        iM552 = C0015.m552("ۡۨۤ");
                        o_00022 = null;
                    } else {
                        iM552 = (C0017.f10 / C0017.f10) + 1749824;
                        o_00022 = null;
                    }
                    break;
                case 1748893:
                case 1755460:
                    iM552 = C0013.m114() <= 0 ? C0015.m552("ۡ۟۟") : (C0016.f9 | C0015.f6) ^ (-57018);
                    break;
                case 1749825:
                    if ((C0014.f3 | (C0014.f3 ^ 6964)) <= 0) {
                        C0017.m696();
                        str2 = "ۧۥۢ";
                        iM552 = C0017.m657(str2);
                    } else {
                        iM552 = (C0017.f10 / C0014.f3) + 1755459;
                    }
                    break;
                case 1751527:
                    str = "ۦۣ";
                    o_00022 = o_0002;
                    iM552 = C0016.m643(str);
                    break;
                case 1751559:
                    iM552 = (C0014.f3 | C0015.f6) + 56707;
                    break;
                case 1751587:
                    iM552 = C0014.m223() <= 0 ? C0013.m152("ۤۢۡ") : C0015.m552("ۨۥ");
                    break;
                case 1754564:
                    if (C0013.f2 >= 0) {
                        str = "۟ۦ۟";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = C0016.f9 + C0014.f3 + 1750582;
                    }
                    break;
                default:
                    return o_00022;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۦۨ, reason: not valid java name and contains not printable characters */
    public static Context m426(Object obj) {
        String str;
        String str2;
        int iM552 = C0015.m552("ۣۨۡ");
        Context context = null;
        Context context2 = null;
        while (true) {
            switch (iM552) {
                case 56571:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                    }
                    iM552 = C0014.m221("ۥۡۧ");
                    context2 = context;
                    break;
                case 1746912:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        iM552 = C0013.m152("۟ۦۧ");
                    } else {
                        iM552 = (C0017.f10 ^ C0015.f6) + 1749878;
                    }
                    break;
                case 1748770:
                case 1754501:
                    str = "ۥۡۧ";
                    iM552 = C0013.m152(str);
                    break;
                case 1749826:
                    iM552 = (C0015.f6 % C0017.f10) ^ (-1750438);
                    context2 = null;
                    break;
                case 1750533:
                    context = ((com.bumptech.glide.O_0022) obj).f2881O_0002;
                    if ((C0015.f6 ^ (C0016.f9 - 9380)) <= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۣۧۡ");
                    } else {
                        str2 = "ۣۨ";
                        iM552 = C0013.m152(str2);
                    }
                    break;
                case 1750691:
                    iM552 = (C0015.f6 / C0016.f9) ^ (-1754502);
                    break;
                case 1750812:
                    if (C0017.m696() >= 0) {
                        if (C0017.m696() <= 0) {
                        }
                        str2 = "ۣ۟ۡ";
                        iM552 = C0013.m152(str2);
                    } else if (C0017.m696() <= 0) {
                        C0016.f9 = 77;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    } else {
                        str = "۟ۦۧ";
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1752522:
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 77;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    } else {
                        str = "۟ۦۧ";
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1752523:
                    return context2;
                case 1755497:
                    if ((C0013.f2 ^ (C0016.f9 - 6329)) <= 0) {
                        C0014.m223();
                        str = "ۧ۠ۧ";
                        iM552 = C0013.m152(str);
                    } else {
                        iM552 = (C0017.f10 ^ C0015.f6) + 1750864;
                    }
                    break;
                default:
                    return context2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x003d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۧۡۧ, reason: not valid java name and contains not printable characters */
    public static String m427(Object obj) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        String str5 = null;
        int iM152 = C0013.m152("ۣۤۢ");
        while (true) {
            switch (iM152) {
                case 56513:
                    str3 = "ۤۢۤ";
                    iM152 = C0017.m657(str3);
                    break;
                case 1747656:
                case 1751590:
                    if (C0017.f10 * (C0017.f10 + 4306) <= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۦۢ۟");
                    } else {
                        iM152 = (C0015.f6 - C0016.f9) + 1756713;
                    }
                    break;
                case 1747810:
                    iM152 = C0013.m152("ۣۤۢ");
                    break;
                case 1748641:
                    if ((C0016.f9 ^ (C0017.f10 % (-6965))) <= 0) {
                        C0015.m553();
                        str = "ۣۤۢ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0015.f6 * C0016.f9) + 2097149;
                    }
                    break;
                case 1750689:
                    if (C0015.m553() > 0) {
                        if (C0013.f2 >= 0) {
                            C0014.m223();
                            str3 = "ۦۣ۟";
                            iM152 = C0017.m657(str3);
                        } else {
                            iM152 = C0015.f6 + C0013.f2 + 1749810;
                        }
                    } else if (C0014.f3 - (C0015.f6 + 1979) < 0) {
                        str = "ۤۧۡ";
                        iM152 = C0015.m552(str);
                    } else {
                        C0014.f3 = 2;
                        str2 = str5;
                        iM152 = C0014.m221("ۨۤۤ");
                        str5 = str2;
                    }
                    break;
                case 1751742:
                    str4 = ((O_0005) obj).f924O_0011;
                    str = "ۧۤۡ";
                    iM152 = C0015.m552(str);
                    break;
                case 1752610:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str3 = "ۦۣ۟";
                        iM152 = C0017.m657(str3);
                    } else {
                        iM152 = C0015.f6 + C0013.f2 + 1749810;
                    }
                    break;
                case 1754532:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 87;
                        str5 = str4;
                        iM152 = C0016.m643("۠ۤۦ");
                    } else {
                        str2 = str4;
                        iM152 = C0014.m221("ۨۤۤ");
                        str5 = str2;
                    }
                    break;
                case 1754599:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 24;
                        str5 = null;
                        iM152 = C0015.m552("ۡ۠۠");
                    } else {
                        str5 = null;
                        iM152 = (C0014.f3 ^ C0015.f6) + 56823;
                    }
                    break;
                case 1755496:
                    return str5;
                default:
                    return str5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۨۧۨ, reason: not valid java name and contains not printable characters */
    public static O_0030 m428() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return O_0030.O_0002();
    }

    /* JADX INFO: renamed from: ۤ۟ۥۤ, reason: not valid java name and contains not printable characters */
    public static HashMap m429() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0050.f1579O_0007;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۠۟ۧ, reason: not valid java name and contains not printable characters */
    public static void m430(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0047.O_0001.O_0007((Runnable) obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۠۠ۦ, reason: not valid java name and contains not printable characters */
    public static String m431(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0008.O_0006((String) obj, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۠ۡ۟, reason: not valid java name and contains not printable characters */
    public static SimpleDateFormat m432() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return O_0061.f1580O_0001;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۢ۠ۤ, reason: not valid java name and contains not printable characters */
    public static void m433(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((VJPlayer) obj).setURL((String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x007a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۢۢۦ, reason: not valid java name and contains not printable characters */
    public static Object m434(Object obj) {
        String str;
        String str2;
        String str3 = null;
        int iM552 = C0015.m552("ۥۨۢ");
        Object obj2 = null;
        Object obj3 = null;
        while (true) {
            switch (iM552) {
                case 1746937:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 70;
                        str = "ۨۧۢ";
                    } else {
                        str = "ۥۨۢ";
                    }
                    iM552 = C0016.m643(str);
                    break;
                case 1746970:
                    if (C0015.f6 + (C0016.f9 % 8282) >= 0) {
                        iM552 = C0013.m152("۠۟ۡ");
                    } else {
                        str3 = "ۥۣۡ";
                        iM552 = C0016.m643(str3);
                    }
                    break;
                case 1747650:
                case 1752519:
                    iM552 = (C0013.f2 % C0016.f9) + 1749133;
                    break;
                case 1748678:
                    if ((C0017.f10 | (C0014.f3 * (-3213))) >= 0) {
                        C0013.f2 = 2;
                        iM552 = C0013.m152("ۡۡۦ");
                    } else {
                        iM552 = C0013.f2 + C0016.f9 + 1750553;
                    }
                    break;
                case 1748739:
                    return obj3;
                case 1750601:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۣۡۥ");
                        obj3 = null;
                    } else {
                        str2 = "ۣ۟ۨ";
                        obj3 = null;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1751523:
                    iM552 = (C0013.f2 * C0013.f2) ^ 1634663;
                    obj3 = obj2;
                    break;
                case 1752518:
                    if (C0013.f2 * (C0017.f10 % (-5214)) >= 0) {
                        str3 = "ۣۨۤ";
                        iM552 = C0016.m643(str3);
                    } else {
                        iM552 = (C0014.f3 | C0016.f9) + 1747723;
                    }
                    break;
                case 1752735:
                    if (C0015.m553() <= 0) {
                        str3 = "ۦۥۤ";
                    } else if (C0013.f2 * (C0017.f10 % (-5214)) >= 0) {
                        str3 = "ۣۨۤ";
                    } else {
                        iM552 = (C0014.f3 | C0016.f9) + 1747723;
                    }
                    iM552 = C0016.m643(str3);
                    break;
                case 1753605:
                    obj2 = ((p_0015.O_0008) obj).f234O_0006;
                    if ((C0013.f2 ^ (C0015.f6 / 6402)) < 0) {
                        str = "ۤ۠۟";
                        iM552 = C0016.m643(str);
                    } else {
                        str2 = "ۥۣۡ";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                default:
                    return obj3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۦۤۢ, reason: not valid java name and contains not printable characters */
    public static void m435(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0037.O_0010) obj).setOnSelectListener((p_0037.O_0008) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۧۤ۠, reason: not valid java name and contains not printable characters */
    public static Date m436(Object obj) {
        Date date;
        Object obj2;
        Date date2;
        String str;
        int iM643 = C0016.m643("ۥۦ۟");
        Date date3 = null;
        Date date4 = null;
        Date date5 = null;
        while (true) {
            switch (iM643) {
                case 56320:
                case 1752489:
                    iM643 = C0015.m553() >= 0 ? C0013.m152("ۢۨۤ") : (C0015.f6 % C0013.f2) ^ (-56733);
                    break;
                case 56544:
                    return date5;
                case 1747717:
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 64;
                        str = "۠ۨۢ";
                    } else {
                        str = "ۥۦ۟";
                    }
                    iM643 = C0014.m221(str);
                    break;
                case 1749827:
                    if ((C0013.f2 ^ (C0015.f6 * (-6755))) >= 0) {
                        C0015.f6 = 10;
                        iM643 = C0016.m643("ۦۢۢ");
                    } else {
                        iM643 = (C0016.f9 ^ C0014.f3) + 55415;
                    }
                    break;
                case 1750594:
                    date4 = ((p_0033.O_0008) obj).f959O_0006;
                    if (C0015.f6 * (C0014.f3 % 7877) >= 0) {
                        C0015.m553();
                        iM643 = C0017.m657("ۢۧۨ");
                    } else {
                        obj2 = "ۧۢۢ";
                        date2 = date3;
                        iM643 = C0014.m221(obj2);
                        date3 = date2;
                    }
                    break;
                case 1751625:
                    date = null;
                    obj2 = "ۧۨۤ";
                    date2 = date;
                    iM643 = C0014.m221(obj2);
                    date3 = date2;
                    break;
                case 1752670:
                    if (C0013.m114() <= 0) {
                        iM643 = C0017.f10 / (C0016.f9 + (-4456)) != 0 ? C0017.m657("ۣ۟ۦ") : C0014.m221("ۣۤۨ");
                    } else if (C0015.f6 >= 0) {
                        C0013.f2 = 62;
                        date = date3;
                        obj2 = "ۧۨۤ";
                        date2 = date;
                        iM643 = C0014.m221(obj2);
                        date3 = date2;
                    } else {
                        iM643 = (C0017.f10 % C0014.f3) + 1750336;
                    }
                    break;
                case 1753510:
                    if (C0017.f10 / (C0016.f9 + (-4456)) != 0) {
                    }
                    break;
                case 1754471:
                    iM643 = (C0016.f9 + C0014.f3) ^ 57101;
                    date5 = date4;
                    break;
                case 1754659:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        iM643 = C0014.m221("ۥ۠ۤ");
                        date5 = date3;
                    } else {
                        iM643 = (C0016.f9 ^ C0013.f2) + 1749879;
                        date5 = date3;
                    }
                    break;
                default:
                    return date5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x006f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۧۥ۟, reason: not valid java name and contains not printable characters */
    public static void m437(boolean z, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        IjkMediaPlayer.setDotPort(z, i);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۨ۟ۤ, reason: not valid java name and contains not printable characters */
    public static void m438(Object obj) throws IOException {
        String str;
        int iM552 = C0015.m552("ۥۦۥ");
        while (true) {
            switch (iM552) {
                case 56412:
                case 1748768:
                    if (C0014.f3 * (C0015.f6 % (-675)) >= 0) {
                        C0013.f2 = 42;
                        iM552 = C0017.m657("ۦۣۤ");
                    } else {
                        iM552 = (C0013.f2 ^ C0017.f10) + 57180;
                    }
                    break;
                case 56479:
                    return;
                case 1747650:
                    if ((C0017.f10 ^ (C0013.f2 ^ 1636)) >= 0) {
                        C0016.f9 = 58;
                        iM552 = C0017.m657("۟ۡ");
                    } else {
                        iM552 = C0016.f9 + C0017.f10 + 1752245;
                    }
                    break;
                case 1752676:
                    if (C0015.m553() <= 0) {
                        iM552 = C0015.m552("ۨۤۧ");
                    } else if ((C0017.f10 ^ (C0013.f2 ^ 1636)) >= 0) {
                        C0016.f9 = 58;
                        iM552 = C0017.m657("۟ۡ");
                    } else {
                        iM552 = C0016.f9 + C0017.f10 + 1752245;
                    }
                    break;
                case 1753508:
                    if (C0016.f9 / (C0016.f9 % 8096) <= 0) {
                        C0017.m696();
                        iM552 = C0015.m552("ۨۤۧ");
                    } else {
                        iM552 = (C0016.f9 * C0013.f2) ^ (-1574756);
                    }
                    break;
                case 1755499:
                    ((O_0004) obj).O_0005();
                    iM552 = C0014.f3 + C0016.f9 + 55474;
                    break;
                case 1755593:
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        str = "ۧۧۧ";
                    } else {
                        str = "ۥۦۥ";
                    }
                    iM552 = C0016.m643(str);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۨۤ۠, reason: not valid java name and contains not printable characters */
    public static ArrayList m439(Object obj) {
        String str;
        String str2;
        Object obj2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int iM643 = C0016.m643("ۤ۠ۢ");
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        while (true) {
            switch (iM643) {
                case 56387:
                    if (C0017.f10 + (C0013.f2 - 7271) >= 0) {
                        iM643 = C0015.m552("۠ۢۤ");
                        arrayList4 = arrayList3;
                    } else {
                        arrayList2 = arrayList3;
                        obj2 = "ۣۢۨ";
                        arrayList = arrayList2;
                        iM643 = C0015.m552(obj2);
                        arrayList4 = arrayList;
                    }
                    break;
                case 1746913:
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 45;
                        arrayList2 = arrayList4;
                        obj2 = "ۣۢۨ";
                        arrayList = arrayList2;
                    } else {
                        obj2 = "ۦۦۨ";
                        arrayList = arrayList4;
                    }
                    iM643 = C0015.m552(obj2);
                    arrayList4 = arrayList;
                    break;
                case 1747746:
                case 1753640:
                    iM643 = C0016.f9 / (C0017.f10 % (-7985)) != 0 ? C0017.m657("ۦۡ") : C0013.f2 + C0013.f2 + 1751421;
                    break;
                case 1748645:
                    str2 = "۟ۦۨ";
                    arrayList4 = null;
                    iM643 = C0015.m552(str2);
                    break;
                case 1750633:
                    return arrayList4;
                case 1750725:
                    arrayList3 = ((p_0037.O_0030) obj).f1163O_0001;
                    iM643 = (C0017.f10 ^ C0017.f10) + 56387;
                    break;
                case 1751526:
                    if (C0015.m553() <= 0) {
                        iM643 = C0017.m696() <= 0 ? C0015.m552("ۧۤۦ") : (C0017.f10 - C0015.f6) + 1749129;
                    } else if ((C0016.f9 | (C0015.f6 / (-9520))) <= 0) {
                        C0014.m223();
                        str = "۟ۢۧ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = C0017.m657("ۥۦۢ");
                    }
                    break;
                case 1752457:
                    if ((C0017.f10 | (C0013.f2 + 9249)) <= 0) {
                        C0015.m553();
                        str2 = "ۣۢۢ";
                    } else {
                        str2 = "ۤ۠ۢ";
                    }
                    iM643 = C0015.m552(str2);
                    break;
                case 1752673:
                    if (C0017.f10 / (C0015.f6 + 5838) != 0) {
                        iM643 = C0014.m221("ۥۦۢ");
                    } else {
                        str = "ۡ۠ۤ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1754537:
                    if ((C0016.f9 | (C0015.f6 / (-9520))) <= 0) {
                        C0014.m223();
                        str = "۟ۢۧ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = C0017.m657("ۥۦۢ");
                    }
                    break;
                default:
                    return arrayList4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۣ۟ۧ, reason: contains not printable characters */
    public static String m440(Object obj, Object obj2, Object obj3, Object obj4) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0009.O_0003((ArrayList) obj, (String) obj2, (Date) obj3, (String) obj4);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۥ۠ۦۤ, reason: contains not printable characters */
    public static O_0013 m441(Object obj) {
        String str;
        String str2;
        O_0013 o_0013 = null;
        O_0013 o_00132 = null;
        int iM152 = C0013.m152("ۣۥۣ");
        while (true) {
            switch (iM152) {
                case 56443:
                    o_00132 = o_0013;
                    iM152 = (C0014.f3 % C0015.f6) + 1752080;
                    break;
                case 1746750:
                case 1747718:
                    str2 = "ۥۥۣ";
                    iM152 = C0016.m643(str2);
                    break;
                case 1748643:
                    O_0013 o_00133 = ((com.bumptech.glide.O_0002) obj).f2836O_0005;
                    iM152 = C0014.m221("ۤ۟");
                    o_0013 = o_00133;
                    break;
                case 1750721:
                    if (C0014.m223() > 0) {
                        if (C0013.f2 >= 0) {
                            C0017.f10 = 30;
                            iM152 = C0013.m152("ۤ۟");
                        } else {
                            iM152 = (C0014.f3 + C0016.f9) ^ 1748302;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0015.f6 = 78;
                        iM152 = C0013.m152("۠ۥۨ");
                    } else {
                        iM152 = (C0014.f3 / C0017.f10) + 1753451;
                    }
                    break;
                case 1751589:
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 78;
                        iM152 = C0013.m152("۠ۥۨ");
                    } else {
                        iM152 = (C0014.f3 / C0017.f10) + 1753451;
                    }
                    break;
                case 1752461:
                    if (C0013.f2 + (C0016.f9 / (-9655)) >= 0) {
                        str = "ۨۥۡ";
                        o_00132 = null;
                    } else {
                        str = "ۣۧۥ";
                        o_00132 = null;
                    }
                    iM152 = C0016.m643(str);
                    break;
                case 1752643:
                    return o_00132;
                case 1753451:
                    str = "ۥ۟ۧ";
                    iM152 = C0016.m643(str);
                    break;
                case 1754505:
                    if (C0013.f2 * (C0017.f10 / (-5600)) != 0) {
                        C0014.f3 = 23;
                        iM152 = C0015.m552("ۡ۠ۢ");
                    } else {
                        iM152 = (C0014.f3 | C0017.f10) + 1746895;
                    }
                    break;
                case 1755524:
                    if (C0016.f9 - (C0016.f9 | 8154) >= 0) {
                        C0013.f2 = 83;
                        str2 = "ۦۤۥ";
                        iM152 = C0016.m643(str2);
                    } else {
                        iM152 = (C0013.f2 * C0016.f9) ^ (-1580675);
                    }
                    break;
                default:
                    return o_00132;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x006e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۣ۠ۧ, reason: contains not printable characters */
    public static void m442(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((p_0063.O_0001) obj).setCanChangePosition(z);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x006e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۣۤۦ, reason: contains not printable characters */
    public static void m443(Object obj, Object obj2, Object obj3) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0007) obj).O_0017((Level) obj2, (String) obj3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۤۥۦ, reason: contains not printable characters */
    public static EncodeHintType m444() {
        EncodeHintType encodeHintType;
        String str;
        EncodeHintType encodeHintType2;
        int iM657 = C0017.m657("ۣۦۢ");
        EncodeHintType encodeHintType3 = null;
        EncodeHintType encodeHintType4 = null;
        while (true) {
            switch (iM657) {
                case 56512:
                    if (C0017.f10 * C0014.f3 * 2618 <= 0) {
                        C0015.f6 = 55;
                        iM657 = C0016.m643("ۣۤ۟");
                        encodeHintType4 = null;
                    } else {
                        iM657 = 1747803 ^ (C0016.f9 - C0016.f9);
                        encodeHintType4 = null;
                    }
                    break;
                case 1747803:
                    iM657 = C0016.m643("ۧۧۢ");
                    break;
                case 1747927:
                    return encodeHintType4;
                case 1750751:
                    iM657 = C0014.m223() >= 0 ? C0016.f9 <= 0 ? C0015.m552("ۧۧۢ") : C0013.m152("ۥۧ۠") : (C0017.f10 - C0013.f2) + 1750401;
                    break;
                case 1751616:
                    if ((C0016.f9 ^ (C0013.f2 % (-7291))) < 0) {
                        iM657 = C0017.m657("ۦۦ");
                    }
                    break;
                case 1752578:
                    if (C0017.f10 * (C0017.f10 + 1204) > 0) {
                        str = "۠ۨ۟";
                        encodeHintType = encodeHintType3;
                        encodeHintType2 = encodeHintType3;
                        iM657 = C0016.m643(str);
                        encodeHintType3 = encodeHintType;
                        encodeHintType4 = encodeHintType2;
                    } else {
                        C0015.f6 = 93;
                        encodeHintType4 = encodeHintType3;
                        iM657 = C0017.m657("ۦۦ");
                    }
                    break;
                case 1752702:
                    encodeHintType = EncodeHintType.MARGIN;
                    if (C0015.m553() >= 0) {
                        iM657 = C0017.m657("ۥۣ۠");
                        encodeHintType3 = encodeHintType;
                    } else {
                        str = "ۥۣ۠";
                        encodeHintType2 = encodeHintType4;
                        iM657 = C0016.m643(str);
                        encodeHintType3 = encodeHintType;
                        encodeHintType4 = encodeHintType2;
                    }
                    break;
                case 1754377:
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 69;
                        iM657 = C0015.m552("ۦۣۥ");
                    } else {
                        iM657 = C0016.m643("ۣۦۢ");
                    }
                    break;
                case 1754593:
                    return encodeHintType4;
                case 1754626:
                case 1755345:
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 38;
                        str = "ۣۦ";
                        encodeHintType = encodeHintType3;
                        encodeHintType2 = encodeHintType4;
                        iM657 = C0016.m643(str);
                        encodeHintType3 = encodeHintType;
                        encodeHintType4 = encodeHintType2;
                    } else {
                        iM657 = (C0016.f9 - C0017.f10) + 1748306;
                    }
                    break;
                default:
                    return encodeHintType4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x007c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۦۡۦ, reason: contains not printable characters */
    public static HashMap m445() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0023.O_0009.f1379O_0002;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۦۨۡ, reason: contains not printable characters */
    public static String m446(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0047.O_0001.O_0016((String) obj, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۧۢۤ, reason: contains not printable characters */
    public static com.github.tvbox.osc.ui.dialog.O_0003 m447(Object obj) {
        String str;
        String str2;
        com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = null;
        com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = null;
        int iM152 = C0013.m152("ۦۧۨ");
        while (true) {
            switch (iM152) {
                case 1746845:
                case 1750625:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        iM152 = C0013.m152("ۦۦۤ");
                    } else {
                        iM152 = C0016.f9 + C0014.f3 + 1751730;
                    }
                    break;
                case 1751558:
                    o_00032 = o_0003;
                    iM152 = C0013.m152("ۥۨۢ");
                    break;
                case 1752524:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 25;
                        str2 = "ۢۨۦ";
                    } else {
                        str2 = "ۨۨۨ";
                    }
                    iM152 = C0015.m552(str2);
                    break;
                case 1752584:
                    if (C0014.f3 / (C0015.f6 % 6029) != 0) {
                        C0014.f3 = 41;
                        iM152 = C0013.m152("ۡ۠ۢ");
                    } else {
                        iM152 = (C0014.f3 ^ C0017.f10) + 1753409;
                    }
                    break;
                case 1752735:
                    return o_00032;
                case 1753512:
                    com.github.tvbox.osc.ui.dialog.O_0003 o_00033 = ((p_0080.O_0015) obj).f2125O_0001;
                    if (C0013.f2 >= 0) {
                        iM152 = C0016.m643("ۥۨۢ");
                        o_0003 = o_00033;
                    } else {
                        iM152 = 1993775 ^ (C0014.f3 * C0014.f3);
                        o_0003 = o_00033;
                    }
                    break;
                case 1753671:
                    if (C0015.m553() >= 0) {
                        if (C0013.f2 >= 0) {
                            C0016.f9 = 25;
                            str2 = "ۢۨۦ";
                        } else {
                            str2 = "ۨۨۨ";
                        }
                        iM152 = C0015.m552(str2);
                    } else if (C0015.f6 * (C0017.f10 + 6030) >= 0) {
                        C0017.f10 = 34;
                        str = "ۨۧۥ";
                        iM152 = C0015.m552(str);
                    } else {
                        iM152 = (C0013.f2 ^ C0017.f10) + 1754213;
                    }
                    break;
                case 1755527:
                    if (C0013.f2 + (C0014.f3 / (-8266)) >= 0) {
                        C0015.f6 = 64;
                        o_00032 = null;
                        iM152 = C0016.m643("ۨۨۨ");
                    } else {
                        str = "ۨۧۥ";
                        o_00032 = null;
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1755590:
                    iM152 = (C0017.f10 | C0013.f2) ^ (-1746710);
                    break;
                case 1755624:
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 56;
                        iM152 = C0017.m657("ۣۢ۠");
                    } else {
                        iM152 = C0017.f10 + C0017.f10 + 1753885;
                    }
                    break;
                default:
                    return o_00032;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00df A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۨۤ۟, reason: contains not printable characters */
    public static boolean m448(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((LivePlayActivity) obj).isInPictureInPictureMode();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۦ۟ۦۥ, reason: contains not printable characters */
    public static void m449(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((BaseVideoView) obj).setVideoController((BaseVideoController) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦ۠ۢ۠, reason: contains not printable characters */
    public static HashMap m450(Object obj) {
        String str;
        String str2;
        String str3;
        int iM152 = C0013.m152("ۡ۟ۦ");
        HashMap map = null;
        HashMap map2 = null;
        while (true) {
            switch (iM152) {
                case 1746879:
                case 1754659:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        str2 = "ۨۧۡ";
                        iM152 = C0016.m643(str2);
                    } else {
                        iM152 = C0013.m152("ۧۥۡ");
                    }
                    break;
                case 1748616:
                    if (C0014.m223() > 0) {
                        iM152 = C0016.m643("ۨۢۦ");
                    } else {
                        str2 = "ۨۦ۠";
                        iM152 = C0016.m643(str2);
                    }
                    break;
                case 1749699:
                    if (C0017.f10 % (C0013.f2 * 9703) <= 0) {
                        C0015.f6 = 89;
                        str3 = "ۦ۟ۧ";
                    } else {
                        str3 = "ۧۨۤ";
                    }
                    iM152 = C0013.m152(str3);
                    break;
                case 1750570:
                    str2 = "ۨۦ۠";
                    iM152 = C0016.m643(str2);
                    break;
                case 1753422:
                    iM152 = C0016.m643("ۣۢۤ");
                    map2 = null;
                    break;
                case 1753578:
                    iM152 = (C0016.f9 * C0016.f9) + 1553252;
                    break;
                case 1754563:
                    return map2;
                case 1755436:
                    map = ((p_0080.O_0006) obj).f2079O_0001;
                    str = C0016.m649() >= 0 ? "ۣ۠ۧ" : "ۨۤۡ";
                    iM152 = C0017.m657(str);
                    break;
                case 1755493:
                    str2 = "ۧۥۡ";
                    map2 = map;
                    iM152 = C0016.m643(str2);
                    break;
                case 1755554:
                    str = "ۦ۟ۧ";
                    iM152 = C0017.m657(str);
                    break;
                default:
                    return map2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x003a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۡۧۨ, reason: contains not printable characters */
    public static p_0023.O_0008 m451(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0023.O_0008.O_0005((Context) obj);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۢ۟ۢ, reason: contains not printable characters */
    public static ImageView m452(Object obj) {
        String str;
        String str2;
        ImageView imageView;
        String str3;
        String str4;
        String str5;
        int iM552 = C0015.m552("۟ۡۤ");
        ImageView imageView2 = null;
        ImageView imageView3 = null;
        while (true) {
            switch (iM552) {
                case 56352:
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        str5 = "۟ۡۤ";
                    } else {
                        str5 = "ۦۥۤ";
                    }
                    iM552 = C0013.m152(str5);
                    break;
                case 56452:
                case 1750626:
                    if ((C0013.f2 ^ (C0014.f3 / 8516)) >= 0) {
                        C0013.f2 = 34;
                        str4 = "۠ۥۦ";
                        iM552 = C0014.m221(str4);
                    } else {
                        iM552 = C0017.f10 + C0013.f2 + 56115;
                    }
                    break;
                case 56542:
                    return imageView3;
                case 1746754:
                    if (C0014.m223() >= 0) {
                        str3 = "۟ۤۢ";
                        iM552 = C0016.m643(str3);
                    } else if ((C0016.f9 | (C0015.f6 % 4791)) >= 0) {
                        str4 = "ۡۡ";
                        iM552 = C0014.m221(str4);
                    } else {
                        C0017.m696();
                        str2 = "ۥۥۣ";
                        imageView = imageView2;
                        iM552 = C0014.m221(str2);
                        imageView2 = imageView;
                    }
                    break;
                case 1746845:
                    str2 = "۟ۥۥ";
                    imageView = ((O_0022) obj).f3119O_0009;
                    iM552 = C0014.m221(str2);
                    imageView2 = imageView;
                    break;
                case 1746879:
                    if ((C0015.f6 ^ (C0015.f6 / (-7636))) < 0) {
                        str2 = "ۧۥ";
                        imageView = imageView2;
                        imageView3 = imageView2;
                        iM552 = C0014.m221(str2);
                        imageView2 = imageView;
                    } else {
                        str3 = "ۣۢۥ";
                        imageView3 = imageView2;
                        iM552 = C0016.m643(str3);
                    }
                    break;
                case 1749700:
                    if ((C0016.f9 | (C0015.f6 % 4791)) >= 0) {
                        str4 = "ۡۡ";
                        iM552 = C0014.m221(str4);
                    } else {
                        C0017.m696();
                        str2 = "ۥۥۣ";
                        imageView = imageView2;
                        iM552 = C0014.m221(str2);
                        imageView2 = imageView;
                    }
                    break;
                case 1753605:
                    iM552 = (C0017.f10 + C0016.f9) ^ 1756615;
                    imageView3 = null;
                    break;
                case 1755342:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 71;
                        str = "ۦۧۤ";
                    } else {
                        str = "۟ۡۤ";
                    }
                    iM552 = C0014.m221(str);
                    break;
                case 1755432:
                    str = "ۤۨ";
                    iM552 = C0014.m221(str);
                    break;
                default:
                    return imageView3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x001f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۢۢۤ, reason: contains not printable characters */
    public static void m453(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        QbSdk.initX5Environment((Context) obj, (QbSdk.PreInitCallback) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x004c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۢۢۨ, reason: contains not printable characters */
    public static void m454(Object obj, Object obj2, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0008.O_0001.O_0026((Exception) obj, (StringBuilder) obj2, i);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۣ۟۟, reason: contains not printable characters */
    public static ArrayList m455(Object obj, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0051.O_0001) obj).O_0006(i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۣۡ۠, reason: contains not printable characters */
    public static void m456(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0002) obj).registerDeviceListener((p_0010.O_0009) obj2);
    }

    /* JADX INFO: renamed from: ۦۣۥۢ, reason: contains not printable characters */
    public static Object m457(Object obj) {
        int iM152 = C0013.m152("ۧۨۤ");
        Object obj2 = null;
        Object obj3 = null;
        while (true) {
            switch (iM152) {
                case 56480:
                    if (C0013.m114() <= 0) {
                        iM152 = C0015.m552("ۨۤۥ");
                        obj3 = obj2;
                    } else {
                        iM152 = 1751983 + C0016.f9 + C0015.f6;
                        obj3 = obj2;
                        continue;
                    }
                    break;
                case 1749788:
                case 1753574:
                    if ((C0016.f9 | (C0013.f2 + 990)) <= 0) {
                        C0015.m553();
                        iM152 = C0013.m152("ۨۢۥ");
                    } else {
                        iM152 = C0014.m221("ۤۤۢ");
                        continue;
                    }
                    break;
                case 1750753:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 79;
                        iM152 = C0016.m643("ۣۦۤ");
                    } else {
                        iM152 = (C0013.f2 % C0017.f10) + 1750182;
                        continue;
                    }
                    break;
                case 1751560:
                    obj2 = ((p_0015.O_0008) obj).f232O_0002;
                    if (C0016.f9 + (C0015.f6 | (-388)) <= 0) {
                        C0015.f6 = 36;
                        iM152 = C0015.m552("ۧۨۤ");
                    } else {
                        iM152 = (C0014.f3 % C0015.f6) + 55917;
                        continue;
                    }
                    break;
                case 1751650:
                    return obj3;
                case 1753665:
                    break;
                case 1753693:
                    if (C0014.f3 <= 0) {
                        iM152 = C0013.m152("ۧۥ۠");
                        obj3 = null;
                    } else {
                        iM152 = (-1749229) ^ (C0015.f6 + C0015.f6);
                        obj3 = null;
                        continue;
                    }
                    break;
                case 1754562:
                    iM152 = (C0015.f6 ^ C0013.f2) + 1754004;
                    continue;
                case 1754659:
                    if (C0017.m696() > 0) {
                        iM152 = (C0015.f6 / C0017.f10) + 1751560;
                    }
                    break;
                case 1755497:
                    if (C0016.f9 * (C0016.f9 - 5252) >= 0) {
                        C0017.f10 = 14;
                        iM152 = C0017.m657("ۦۧۢ");
                    } else {
                        iM152 = (C0016.f9 - C0014.f3) + 1753814;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            if (C0013.f2 + C0013.f2 + 4874 <= 0) {
                C0017.m696();
                iM152 = C0017.m657("ۥۣۢ");
            } else {
                iM152 = (C0016.f9 / C0017.f10) + 1755497;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۣۧۥ, reason: contains not printable characters */
    public static void m458(Object obj, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((O_0003) obj).setFiveScreen(i);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۤۧۥ, reason: contains not printable characters */
    public static PopupWindow m459(Object obj) {
        PopupWindow popupWindow;
        String str;
        String str2;
        String str3;
        PopupWindow popupWindow2 = null;
        PopupWindow popupWindow3 = null;
        int iM643 = C0016.m643("ۤۡۧ");
        while (true) {
            switch (iM643) {
                case 56539:
                    if ((C0014.f3 ^ (C0014.f3 | 1986)) <= 0) {
                        C0013.f2 = 59;
                        popupWindow3 = popupWindow2;
                    } else {
                        popupWindow3 = popupWindow2;
                        iM643 = (C0017.f10 / C0014.f3) + 1755401;
                    }
                    break;
                case 1748672:
                    popupWindow = ((O_0033) obj).f3252O_0009;
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۥۣۡ");
                        popupWindow2 = popupWindow;
                    } else {
                        iM643 = C0013.m152("ۧۢ");
                        popupWindow2 = popupWindow;
                    }
                    break;
                case 1750599:
                case 1752519:
                    iM643 = (C0013.f2 / C0015.f6) + 1755402;
                    break;
                case 1750810:
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 28;
                        str = "ۥۣۦ";
                    } else {
                        str = "ۣۡۥ";
                    }
                    iM643 = C0015.m552(str);
                    break;
                case 1751562:
                    if (C0013.m114() < 0) {
                        if (C0015.f6 >= 0) {
                            C0013.m114();
                            str3 = "ۣۣۧ";
                        } else {
                            str3 = "ۧۡۤ";
                        }
                        iM643 = C0016.m643(str3);
                    } else if (C0016.f9 % (C0014.f3 * (-4859)) > 0) {
                        str2 = "ۡۡ۠";
                        iM643 = C0013.m152(str2);
                    } else {
                        C0013.f2 = 62;
                        popupWindow = popupWindow2;
                        iM643 = C0013.m152("ۧۢ");
                        popupWindow2 = popupWindow;
                    }
                    break;
                case 1751742:
                    if (C0015.m553() >= 0) {
                        C0015.m553();
                        popupWindow3 = null;
                        iM643 = C0015.m552("ۡۡ۠");
                    } else {
                        str2 = "ۣۨ۟";
                        popupWindow3 = null;
                        iM643 = C0013.m152(str2);
                    }
                    break;
                case 1752584:
                    if ((C0013.f2 ^ (C0016.f9 / (-4368))) >= 0) {
                        str2 = "ۤۢۥ";
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = (C0013.f2 | C0016.f9) + 1751564;
                    }
                    break;
                case 1753570:
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        str3 = "ۣۣۧ";
                    } else {
                        str3 = "ۧۡۤ";
                    }
                    iM643 = C0016.m643(str3);
                    break;
                case 1754442:
                    iM643 = C0016.m649() >= 0 ? C0017.m657("ۧۡۤ") : C0017.m657("ۤۧۡ");
                    break;
                case 1755402:
                    return popupWindow3;
                default:
                    return popupWindow3;
            }
        }
    }

    /* JADX INFO: renamed from: ۦۥۢۥ, reason: contains not printable characters */
    public static Object m460(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return Hawk.get((String) obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۥۨۨ, reason: contains not printable characters */
    public static LruCache m461(Object obj) {
        String str;
        String str2;
        int iM152 = C0013.m152("۠ۢ۠");
        LruCache lruCache = null;
        LruCache lruCache2 = null;
        while (true) {
            switch (iM152) {
                case 56387:
                    if (C0017.f10 * (C0016.f9 | 4087) <= 0) {
                        iM152 = C0013.m152("۟ۤۢ");
                    } else {
                        str = "ۢۧۥ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 56505:
                    iM152 = C0013.f2 * (C0013.f2 ^ (-5884)) >= 0 ? C0015.m552("ۥۥۥ") : (C0016.f9 % C0014.f3) ^ 1747458;
                    break;
                case 56509:
                    if (C0015.f6 / (C0013.f2 * (-8854)) != 0) {
                        C0014.f3 = 4;
                        str = "ۤۧ۟";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = (C0016.f9 - C0013.f2) + 1746906;
                    }
                    break;
                case 1747742:
                    if (C0015.m553() <= 0) {
                        if (C0015.f6 - (C0015.f6 + 5399) >= 0) {
                            C0015.f6 = 96;
                            iM152 = C0013.m152("ۦۢۦ");
                        } else {
                            iM152 = (C0017.f10 | C0016.f9) ^ 1752634;
                        }
                    } else if (C0017.f10 * (C0016.f9 | 4087) <= 0) {
                        iM152 = C0013.m152("۟ۤۢ");
                    } else {
                        str = "ۢۧۥ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1747896:
                case 1749633:
                    if ((C0015.f6 ^ (C0016.f9 | 374)) >= 0) {
                        C0017.f10 = 60;
                        iM152 = C0016.m643("۠ۨۡ");
                    } else {
                        str = "ۦۢۦ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1749824:
                    if (C0015.f6 >= 0) {
                        str2 = "ۦ۟";
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = C0014.m221("ۣۦ۠");
                    }
                    break;
                case 1750749:
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 20;
                        iM152 = C0014.m221("ۣۦ۠");
                        lruCache2 = null;
                    } else {
                        lruCache2 = null;
                        str2 = "ۦ۟";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1752453:
                    lruCache = ((p_0023.O_0008) obj).f1382O_0002;
                    iM152 = C0013.f2 >= 0 ? C0014.m221("ۢۥ") : (C0013.f2 ^ C0016.f9) + 1752697;
                    break;
                case 1752645:
                    str2 = "ۦۢۦ";
                    lruCache2 = lruCache;
                    iM152 = C0017.m657(str2);
                    break;
                case 1753514:
                    return lruCache2;
                default:
                    return lruCache2;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۦۢۤ, reason: contains not printable characters */
    public static String m462(Object obj, Object obj2, int i) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0011((StringBuilder) obj, (String) obj2, i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۧۨۤ, reason: contains not printable characters */
    public static boolean m463(Object obj) {
        String str;
        boolean z = false;
        boolean z2 = false;
        int iM657 = C0017.m657("ۣۣۧ");
        while (true) {
            switch (iM657) {
                case 56293:
                    z2 = false;
                    iM657 = (C0014.f3 * C0016.f9) + 1501842;
                    break;
                case 56324:
                    z2 = z;
                    iM657 = (C0015.f6 ^ C0013.f2) ^ 1749455;
                    break;
                case 56350:
                case 1748741:
                    if (C0017.f10 * (C0013.f2 ^ (-4421)) <= 0) {
                        C0013.f2 = 42;
                        str = "ۦ۟ۤ";
                        iM657 = C0017.m657(str);
                    } else {
                        iM657 = (C0016.f9 / C0013.f2) ^ (-1749825);
                    }
                    break;
                case 1749824:
                    return z2;
                case 1750688:
                    iM657 = C0016.m643(C0014.m223() <= 0 ? "ۣۣۧ" : "ۡ۟");
                    break;
                case 1751525:
                    if ((C0017.f10 ^ (C0017.f10 * (-8527))) >= 0) {
                        C0013.f2 = 74;
                        iM657 = C0013.m152("ۢۧۥ");
                    } else {
                        iM657 = (C0014.f3 * C0016.f9) - 192553;
                    }
                    break;
                case 1754503:
                    if (C0015.m553() >= 0) {
                        str = "ۤ۠ۡ";
                        iM657 = C0017.m657(str);
                    } else if (C0014.f3 <= 0) {
                        C0015.f6 = 25;
                        iM657 = C0016.m643("ۧۤۤ");
                    } else {
                        str = "ۧۧ۟";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1754535:
                    str = "ۤ۠ۡ";
                    iM657 = C0017.m657(str);
                    break;
                case 1754623:
                    boolean z3 = ((p_0042.O_0005) obj).f1064O_0012;
                    if (C0016.f9 % (C0016.f9 % (-7975)) != 0) {
                        C0015.f6 = 70;
                        iM657 = C0017.m657("۟ۤ");
                        z = z3;
                    } else {
                        iM657 = 56324 ^ (C0015.f6 - C0015.f6);
                        z = z3;
                    }
                    break;
                case 1755438:
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM657 = C0015.m552("۠ۡۤ");
                    } else {
                        iM657 = (C0017.f10 / C0013.f2) ^ (-1754503);
                    }
                    break;
                default:
                    return z2;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۧ۟ۡ۠, reason: not valid java name and contains not printable characters */
    public static void m464(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((DnsOverHttps) obj).resethostMap();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x008f A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧ۠ۦۨ, reason: not valid java name and contains not printable characters */
    public static int m465(Object obj, boolean z) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return PlayerUtils.getScreenWidth((Context) obj, z);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۢۧۧ, reason: not valid java name and contains not printable characters */
    public static ReentrantLock m466(Object obj) {
        ReentrantLock reentrantLock;
        String str;
        Object obj2;
        ReentrantLock reentrantLock2;
        ReentrantLock reentrantLock3 = null;
        ReentrantLock reentrantLock4 = null;
        int iM221 = C0014.m221("ۦۣۡ");
        while (true) {
            switch (iM221) {
                case 56450:
                    if ((C0017.f10 | (C0015.f6 * 5687)) >= 0) {
                        C0013.f2 = 67;
                        iM221 = C0013.m152("ۣۣۨ");
                    } else {
                        iM221 = (C0014.f3 - C0014.f3) + 1753480;
                    }
                    break;
                case 56511:
                    reentrantLock4 = reentrantLock3;
                    iM221 = C0017.m657("ۧۨۡ");
                    break;
                case 1747933:
                case 1754663:
                    if ((C0017.f10 ^ (C0016.f9 / (-2911))) <= 0) {
                        str = "۟ۨۡ";
                        iM221 = C0013.m152(str);
                    } else {
                        iM221 = (C0016.f9 - C0013.f2) + 1753820;
                    }
                    break;
                case 1749610:
                    str = "ۣۤ۟";
                    iM221 = C0013.m152(str);
                    break;
                case 1750686:
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        iM221 = C0017.m657("ۢ۠ۨ");
                    } else {
                        obj2 = "ۥۨ۠";
                        reentrantLock2 = reentrantLock3;
                        reentrantLock3 = reentrantLock2;
                        iM221 = C0014.m221(obj2);
                    }
                    break;
                case 1752733:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        reentrantLock4 = null;
                        iM221 = C0013.m152("ۧۨۨ");
                    } else {
                        reentrantLock = reentrantLock3;
                        reentrantLock4 = null;
                        obj2 = "ۨ۠ۧ";
                        reentrantLock2 = reentrantLock;
                        reentrantLock3 = reentrantLock2;
                        iM221 = C0014.m221(obj2);
                    }
                    break;
                case 1753480:
                    if (C0014.m223() < 0) {
                        str = "ۣۤ۟";
                        iM221 = C0013.m152(str);
                    } else if (C0014.f3 / (C0014.f3 - 5293) != 0) {
                        C0013.m114();
                        iM221 = C0015.m552("ۥۨ۠");
                    } else {
                        iM221 = (C0014.f3 | C0013.f2) ^ (-1755271);
                    }
                    break;
                case 1754656:
                    return reentrantLock4;
                case 1755375:
                    if (C0013.f2 * (C0014.f3 / 8082) != 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۧۨۡ");
                    } else {
                        obj2 = "۠ۨۥ";
                        reentrantLock2 = reentrantLock3;
                        reentrantLock3 = reentrantLock2;
                        iM221 = C0014.m221(obj2);
                    }
                    break;
                case 1755406:
                    reentrantLock = ((p_0023.O_0008) obj).f1381O_0001;
                    if ((C0015.f6 ^ (C0016.f9 / (-9642))) >= 0) {
                        C0016.m649();
                        obj2 = "ۨ۠ۧ";
                        reentrantLock2 = reentrantLock;
                        reentrantLock3 = reentrantLock2;
                        iM221 = C0014.m221(obj2);
                    } else {
                        iM221 = 57347 + (C0013.f2 - C0016.f9);
                        reentrantLock3 = reentrantLock;
                    }
                    break;
                default:
                    return reentrantLock4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۧ۟, reason: not valid java name and contains not printable characters */
    public static void m467(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((SubtitleView) obj).setStyle((CaptionStyleCompat) obj2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۧۧۢ, reason: not valid java name and contains not printable characters */
    public static HashMap m468() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return com.github.tvbox.osc.ui.dialog.O_0075.f3217O_0003;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۤ۠ۧ, reason: not valid java name and contains not printable characters */
    public static int m469() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0023.O_0022.f1435O_0002;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۤۧۡ, reason: not valid java name and contains not printable characters */
    public static SQLiteDatabase m470(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((p_0023.O_0008) obj).getReadableDatabase();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۦ۟۟, reason: not valid java name and contains not printable characters */
    public static ExecutorService m471() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0047.O_0001.f1071O_0001;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x005b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۧۤۡ, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0017 m472() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0023.O_0017.f1431O_0003;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۨۡۨ, reason: not valid java name and contains not printable characters */
    public static String m473(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0056.O_0001.O_0001((ContextWrapper) obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۨ۠۟۟, reason: not valid java name and contains not printable characters */
    public static StringBuilder m474(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0008.O_0001.O_0025((String) obj, (String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۨ۠ۦۨ, reason: not valid java name and contains not printable characters */
    public static void m475(Object obj, Object obj2) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        ((AddressItem) obj).setFormat((String) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۨ۠ۧ۟, reason: not valid java name and contains not printable characters */
    public static p_0051.O_0001 m476() {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return p_0051.O_0001.O_0002();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x002c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۨۡۢ, reason: not valid java name and contains not printable characters */
    public static void m477(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        p_0047.O_0001.O_0014((Runnable) obj);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x001a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000c. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۨۢۧ, reason: not valid java name and contains not printable characters */
    public static int m478() {
        // Field getter; decompiled state machine could spin
        // forever or return null (see LoginActivity.m491 ANR).
        return p_0042.O_0005.f1062O_0017;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۨۤۧ, reason: not valid java name and contains not printable characters */
    public static void m479(int i, Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        O_0011.O_0016(i, obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۨۥۦۣ, reason: not valid java name and contains not printable characters */
    public static boolean m480(Object obj) {
        // Delegating wrapper; decompiled state machine could
        // spin forever (see LoginActivity.m516 ANR).
        return ((VJPlayer) obj).start();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۨۦ۠ۥ, reason: not valid java name and contains not printable characters */
    public static BarcodeFormat m481() {
        String str = null;
        String str2;
        int iM152 = C0013.m152("ۡۤۡ");
        BarcodeFormat barcodeFormat = null;
        BarcodeFormat barcodeFormat2 = null;
        while (true) {
            switch (iM152) {
                case 1746817:
                    barcodeFormat = BarcodeFormat.QR_CODE;
                    if (C0015.f6 + (C0014.f3 - 5270) >= 0) {
                        str2 = "ۡۤۡ";
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = (C0014.f3 | C0015.f6) + 1751908;
                    }
                    break;
                case 1747781:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM152 = C0016.m643("ۣۦۤ");
                        barcodeFormat2 = null;
                    } else {
                        iM152 = (C0015.f6 % C0013.f2) ^ (-1755359);
                        barcodeFormat2 = null;
                    }
                    break;
                case 1748766:
                    if (C0013.m114() >= 0) {
                        str = "ۣ۟ۥ";
                    } else if (C0015.m553() >= 0) {
                        C0017.m696();
                        str = "ۨۤۤ";
                    } else {
                        iM152 = (C0015.f6 - C0014.f3) + 1756960;
                    }
                    iM152 = C0014.m221(str);
                    break;
                case 1750753:
                case 1751586:
                    iM152 = (C0017.f10 - C0015.f6) + 1752069;
                    break;
                case 1751647:
                    iM152 = (C0016.f9 | C0013.f2) + 1753667;
                    barcodeFormat2 = barcodeFormat;
                    break;
                case 1751678:
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        str = "ۨۤۤ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0015.f6 - C0014.f3) + 1756960;
                    }
                    break;
                case 1753665:
                    return barcodeFormat2;
                case 1755554:
                    if ((C0016.f9 ^ (C0016.f9 | 9634)) <= 0) {
                        iM152 = C0015.m552("ۣ۟ۥ");
                    } else {
                        str = "ۤۢ۠";
                        iM152 = C0014.m221(str);
                    }
                    break;
                case 1755586:
                    iM152 = C0016.m643("ۡۤۡ");
                    break;
                case 1755622:
                    if (C0016.f9 % (C0017.f10 ^ (-1461)) <= 0) {
                        C0017.f10 = 54;
                        iM152 = C0016.m643("ۤۥ۟");
                    } else {
                        str2 = "ۣ۠ۨ";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                default:
                    return barcodeFormat2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۨۧ۠۟, reason: not valid java name and contains not printable characters */
    public static DLNARendererService m482(Object obj) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۥۢۢ");
        DLNARendererService dLNARendererService = null;
        DLNARendererService dLNARendererService2 = null;
        while (true) {
            switch (iM657) {
                case 56351:
                    iM657 = (C0016.f9 ^ C0013.f2) ^ (-1746981);
                    break;
                case 1746818:
                    if (C0015.f6 % (C0017.f10 + 9619) >= 0) {
                        C0017.m696();
                        iM657 = C0014.m221("ۡۤۦ");
                    } else {
                        iM657 = (C0015.f6 / C0017.f10) ^ 1753670;
                    }
                    break;
                case 1746967:
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 28;
                        iM657 = C0015.m552("ۨۤۦ");
                        dLNARendererService2 = null;
                    } else {
                        str = "ۣ۟ۦ";
                        dLNARendererService2 = null;
                        iM657 = C0016.m643(str);
                    }
                    break;
                case 1747680:
                    if (C0016.f9 <= 0) {
                        iM657 = C0017.m657("ۦۧۧ");
                        dLNARendererService2 = dLNARendererService;
                    } else {
                        str2 = "ۦۣۧ";
                        dLNARendererService2 = dLNARendererService;
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1748771:
                    if ((C0013.f2 | (C0013.f2 / 2701)) >= 0) {
                        C0013.m114();
                        iM657 = C0013.m152("ۡۥۤ");
                    } else {
                        iM657 = (C0017.f10 * C0017.f10) + 1078508;
                    }
                    break;
                case 1751742:
                    if (C0015.f6 + (C0013.f2 / (-4569)) >= 0) {
                        str2 = "ۡۤۥ";
                        iM657 = C0013.m152(str2);
                    } else {
                        iM657 = (C0017.f10 ^ C0016.f9) ^ 56976;
                    }
                    break;
                case 1752549:
                    if (C0014.m223() >= 0) {
                        iM657 = C0016.f9 / (C0015.f6 + 2240) != 0 ? C0014.m221("ۥۢۢ") : C0015.m552("ۨۤۦ");
                    } else if (C0015.f6 + (C0013.f2 / (-4569)) >= 0) {
                        str2 = "ۡۤۥ";
                        iM657 = C0013.m152(str2);
                    } else {
                        iM657 = (C0017.f10 ^ C0016.f9) ^ 56976;
                    }
                    break;
                case 1752734:
                case 1753670:
                    if (C0015.f6 + (C0017.f10 ^ (-6708)) >= 0) {
                        str = "ۧ۠۟";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0015.f6 ^ C0017.f10) + 1753718;
                    }
                    break;
                case 1753666:
                    return dLNARendererService2;
                case 1755498:
                    dLNARendererService = ((p_0012.O_0002) obj).f100O_0001;
                    iM657 = C0015.m552("۠۠۠");
                    break;
                default:
                    return dLNARendererService2;
            }
        }
    }

    @Override // com.github.tvbox.osc.base.O_0001
    public final int O_0010() {
        return R.layout.activity_live_play;
    }

    public final void O_0004() {
        int iM152 = C0013.m152("ۣ۟");
        while (true) {
            switch (iM152) {
                case 56292:
                    C0013.m107(C0017.m729(), 8);
                    if (C0017.f10 - (C0015.f6 + 5895) >= 0) {
                        C0016.f9 = 71;
                    }
                    iM152 = C0014.m221("ۡۧ۠");
                    break;
                case 56479:
                    C0016.m574(m321());
                    iM152 = (C0015.f6 / C0016.f9) + 1754657;
                    break;
                case 56482:
                    return;
                case 1748858:
                    C0016.m574(m468());
                    if (C0013.m114() > 0) {
                        iM152 = (C0013.f2 * C0014.f3) + 278301;
                    } else {
                        C0016.f9 = 71;
                        iM152 = C0014.m221("ۣ۟");
                    }
                    break;
                case 1752456:
                    iM152 = (C0015.f6 - C0016.f9) + 57509;
                    break;
                case 1754656:
                    m340(C0013.m101(this), new ArrayList());
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 40;
                    }
                    iM152 = C0013.m152("ۥۧ");
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0322  */
    /* JADX WARN: Code duplicated, block: B:123:0x0409  */
    /* JADX WARN: Code duplicated, block: B:125:0x044a  */
    /* JADX WARN: Code duplicated, block: B:12:0x005c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0492 A[Catch: JSONException -> 0x04f3, LOOP:2: B:130:0x048c->B:132:0x0492, LOOP_END, TRY_LEAVE, TryCatch #10 {JSONException -> 0x04f3, blocks: (B:127:0x0454, B:129:0x046c, B:130:0x048c, B:132:0x0492, B:194:0x0619), top: B:237:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:193:0x0615  */
    /* JADX WARN: Code duplicated, block: B:196:0x063d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0654  */
    /* JADX WARN: Code duplicated, block: B:202:0x065a  */
    /* JADX WARN: Code duplicated, block: B:204:0x066e  */
    /* JADX WARN: Code duplicated, block: B:205:0x067c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0691  */
    /* JADX WARN: Code duplicated, block: B:217:0x0695  */
    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:247:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x00f2 A[EDGE_INSN: B:250:0x00f2->B:36:0x00f2 BREAK  A[LOOP:1: B:82:0x0211->B:251:0x0211], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0211 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x010c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0148  */
    /* JADX WARN: Code duplicated, block: B:47:0x017d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0180  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x020c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0217  */
    /* JADX WARN: Code duplicated, block: B:86:0x0245  */
    /* JADX WARN: Code duplicated, block: B:88:0x0258  */
    /* JADX WARN: Code duplicated, block: B:90:0x026b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    public final void O_0011(p_0033.O_0009 o_0009, int i, Date date) {
        Date date2;
        Date date3 = null;
        String strM104;
        ArrayList arrayList;
        ArrayList arrayList2;
        String strM314;
        String[] strArrM311;
        String str;
        p_0023.O_0008 o_0008M451;
        String strM431;
        String strM604;
        String strM239;
        Cursor cursor;
        Cursor cursorM133;
        boolean z;
        ArrayList arrayList3;
        Iterator itM669;
        AddressItem addressItem;
        String strM309;
        boolean zM584;
        String strM627;
        byte b;
        String strM440 = null;
        Calendar calendarM692;
        Calendar calendarM693;
        JSONArray jSONArray;
        Iterator itM6610;
        String str2;
        String strM201;
        String str3;
        HashMap mapM445;
        int i2;
        String strM704;
        String strM628;
        String strM640;
        int iM170 = C0013.m170();
        if (i != 1 || iM170 < 0) {
            if (i == 3) {
                date3 = date;
            } else {
                date2 = new Date();
            }
            Locale localeM593 = C0016.m593();
            String strM697 = C0017.m697(m359(), 52, 10, 2063);
            strM104 = C0013.m104(new SimpleDateFormat(strM697, localeM593), date3);
            if (m286(o_0009) == null) {
                o_0009.f950O_0013 = new HashMap();
            }
            arrayList = (ArrayList) C0017.m655(m286(o_0009), strM104);
            if (arrayList == null) {
                arrayList2 = new ArrayList();
            } else {
                arrayList2 = arrayList;
            }
            if (!C0014.m254(arrayList2)) {
                m407(this, arrayList2, i, o_0009);
                return;
            }
            strM314 = m314(o_0009);
            strArrM311 = m311(strM314);
            if (strArrM311 != null || C0016.m572(strArrM311[1])) {
                str = strM314;
            } else {
                str = strArrM311[1];
            }
            o_0008M451 = m451(C0016.m573());
            C0013.m182(o_0008M451);
            strM431 = m431(str, strM104);
            if (C0016.m584(strM431)) {
                strM604 = null;
            } else {
                LruCache lruCacheM461 = m461(o_0008M451);
                strM604 = (String) C0013.m138(lruCacheM461, strM431);
                strM239 = C0014.m239(m359(), 62, 14, 1091);
                if (strM604 != null && C0013.m138(lruCacheM461, strM431) == null) {
                    ReentrantLock reentrantLockM466 = m466(o_0008M451);
                    C0013.m93(reentrantLockM466);
                    try {
                        SQLiteDatabase sQLiteDatabaseM470 = m470(o_0008M451);
                        if (sQLiteDatabaseM470 == null || !C0014.m227(sQLiteDatabaseM470)) {
                            C0017.m668(reentrantLockM466);
                            strM604 = null;
                        } else {
                            cursorM133 = C0013.m133(sQLiteDatabaseM470, C0016.m627(m359(), 76, 52, 2759), new String[]{strM431});
                            try {
                                try {
                                    strM604 = C0017.m699(cursorM133) ? C0016.m604(cursorM133, 0) : null;
                                    if (strM604 != null) {
                                        strM239 = strM604;
                                    }
                                    C0017.m727(lruCacheM461, strM431, strM239);
                                    C0013.m164(cursorM133);
                                    C0017.m668(reentrantLockM466);
                                } catch (Throwable th) {
                                    cursor = cursorM133;
                                    if (cursor != null) {
                                        C0013.m164(cursor);
                                    }
                                    C0017.m668(reentrantLockM466);
                                    throw th;
                                }
                            } catch (Exception e) {
                                
                                C0016.m597(e);
                                if (cursorM133 != null) {
                                    C0013.m164(cursorM133);
                                }
                                C0017.m668(reentrantLockM466);
                                strM604 = null;
                                if (!C0016.m584(strM604)) {
                                    C0013.m182(m304());
                                    m440(arrayList2, strM604, date3, strM314);
                                }
                                if (C0014.m254(arrayList2)) {
                                    C0013.m182(m304());
                                    C0013.m182(C0013.m177());
                                    arrayList3 = (ArrayList) m460(C0017.m697(m359(), 128, 13, 720), new ArrayList());
                                    if (!C0014.m254(arrayList3)) {
                                        itM669 = C0017.m669(arrayList3);
                                        String str4 = str;
                                        while (C0013.m157(itM669)) {
                                            addressItem = (AddressItem) C0014.m218(itM669);
                                            strM309 = m309(addressItem);
                                            zM584 = C0016.m584(m343(addressItem));
                                            strM627 = C0016.m627(m359(), 141, 3, 1741);
                                            String strM698 = C0017.m697(m359(), IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 4, 3223);
                                            if (zM584) {
                                                if (C0013.m136(strM309, C0017.m697(m359(), 148, 4, 2118))) {
                                                    str3 = strM627;
                                                } else {
                                                    str3 = strM627;
                                                }
                                                m475(addressItem, str3);
                                            }
                                            if (C0016.m584(strM309)) {
                                            }
                                        }
                                    }
                                    if (C0014.m254(arrayList2)) {
                                        C0016.m623(arrayList2);
                                        mapM445 = m445();
                                        if (C0017.m695(mapM445, strM104)) {
                                            C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                                            z = true;
                                        } else {
                                            i2 = 0;
                                            while (i2 < 24) {
                                                Integer numM621 = C0016.m621(i2);
                                                String strM171 = C0013.m171(m359(), 274, 4, 1114);
                                                String strM705 = C0017.m704(strM171, new Object[]{numM621});
                                                int i3 = i2 + 1;
                                                strM704 = C0017.m704(strM171, new Object[]{C0016.m621(i3)});
                                                strM628 = C0016.m627(m359(), 278, 3, 927);
                                                if (i2 == 23) {
                                                    strM640 = C0016.m627(m359(), 281, 5, 1016);
                                                } else {
                                                    strM640 = C0016.m640(strM704, strM628);
                                                }
                                                C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM705, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                                                i2 = i3;
                                            }
                                            z = true;
                                            C0016.m589(mapM445, strM104, arrayList2);
                                        }
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                m407(this, arrayList2, i, o_0009);
                                if (z) {
                                }
                                if (m286(o_0009) == null) {
                                    o_0009.f950O_0013 = new HashMap();
                                }
                                C0016.m589(m286(o_0009), strM104, arrayList2);
                            }
                        }
                    } catch (Exception e2) {
                        cursorM133 = null;
                    } catch (Throwable th2) {
                        
                        cursor = null;
                        if (cursor != null) {
                            C0013.m164(cursor);
                        }
                        C0017.m668(reentrantLockM466);
                        throw th2;
                    }
                } else if (C0014.m216(strM239, strM604)) {
                    strM604 = null;
                }
            }
            if (!C0016.m584(strM604)) {
                C0013.m182(m304());
                m440(arrayList2, strM604, date3, strM314);
            }
            if (C0014.m254(arrayList2)) {
                C0013.m182(m304());
                C0013.m182(C0013.m177());
                arrayList3 = (ArrayList) m460(C0017.m697(m359(), 128, 13, 720), new ArrayList());
                if (!C0014.m254(arrayList3)) {
                    itM669 = C0017.m669(arrayList3);
                    String str5 = str;
                    while (C0013.m157(itM669)) {
                        addressItem = (AddressItem) C0014.m218(itM669);
                        strM309 = m309(addressItem);
                        zM584 = C0016.m584(m343(addressItem));
                        strM627 = C0016.m627(m359(), 141, 3, 1741);
                        String strM699 = C0017.m697(m359(), IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 4, 3223);
                        if (zM584) {
                            if (C0013.m136(strM309, C0017.m697(m359(), 148, 4, 2118)) || C0014.m194(strM309, C0017.m697(m359(), TbsListener.ErrorCode.NEEDDOWNLOAD_TMPCORE_PREPARING, 3, 360))) {
                                str3 = strM627;
                            } else {
                                str3 = strM699;
                            }
                            m475(addressItem, str3);
                        }
                        if (C0016.m584(strM309) && !C0014.m216(strM627, m343(addressItem)) && m282(addressItem)) {
                            boolean zM216 = C0014.m216(strM699, m343(addressItem));
                            String strM6910 = C0017.m697(m359(), TbsListener.ErrorCode.NO_NEED_STARTDOWNLOAD, 6, 1468);
                            String strM2310 = C0014.m239(m359(), 161, 3, 686);
                            String strM172 = C0013.m171(m359(), 164, 2, 376);
                            String strM6911 = C0017.m697(m359(), 166, 8, 3088);
                            if (zM216) {
                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strM697);
                                C0017.m659(simpleDateFormat, C0016.m614(strM6911));
                                String strM2311 = C0014.m239(m359(), 174, 6, 711);
                                if (C0013.m136(strM309, strM2311)) {
                                    String strM2312 = C0014.m239(m359(), 180, 6, 2575);
                                    if (C0013.m136(strM309, strM2312)) {
                                        strM309 = C0014.m232(C0014.m232(strM309, strM2311, C0017.m720(str5)), strM2312, C0013.m104(simpleDateFormat, date3));
                                    } else {
                                        StringBuilder sbM474 = m474(strM309, C0016.m627(m359(), 186, 4, 3043));
                                        C0017.m716(sbM474, C0014.m232(C0017.m720(str5), strM172, strM2310));
                                        C0017.m716(sbM474, strM6910);
                                        C0017.m716(sbM474, C0013.m104(simpleDateFormat, date3));
                                        strM309 = C0014.m231(sbM474);
                                    }
                                } else {
                                    StringBuilder sbM475 = m474(strM309, C0016.m627(m359(), 186, 4, 3043));
                                    C0017.m716(sbM475, C0014.m232(C0017.m720(str5), strM172, strM2310));
                                    C0017.m716(sbM475, strM6910);
                                    C0017.m716(sbM475, C0013.m104(simpleDateFormat, date3));
                                    strM309 = C0014.m231(sbM475);
                                }
                                b = 0;
                            } else if (C0014.m216(C0013.m171(m359(), 190, 4, 3126), m343(addressItem))) {
                                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(C0014.m239(m359(), 194, 8, 616));
                                C0017.m659(simpleDateFormat2, C0016.m614(strM6911));
                                StringBuilder sb = new StringBuilder();
                                C0017.m716(sb, strM309);
                                C0017.m716(sb, C0014.m239(m359(), TbsListener.ErrorCode.APK_PATH_ERROR, 9, 961));
                                C0017.m716(sb, C0014.m232(C0017.m720(str5), strM172, strM2310));
                                C0017.m716(sb, strM6910);
                                C0017.m716(sb, C0013.m104(simpleDateFormat2, date3));
                                strM309 = C0014.m231(sb);
                                b = 1;
                            } else {
                                b = -1;
                            }
                            String strM293 = m293(addressItem);
                            if (strM309 != null) {
                                String strM105 = C0013.m104(new SimpleDateFormat(strM697, C0016.m593()), date3);
                                String strM446 = m446(strM309, strM293);
                                boolean zM585 = C0016.m584(strM446);
                                String strM173 = C0013.m171(m359(), TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 4, 2066);
                                String strM174 = C0013.m171(m359(), TbsListener.ErrorCode.COPY_EXCEPTION, 4, 2765);
                                String strM246 = C0014.m246();
                                if (zM585) {
                                    strM440 = strM246;
                                } else if (b == 0) {
                                    strM440 = m440(arrayList2, strM446, date3, strM314);
                                } else if (b == 1) {
                                    String strM629 = C0016.m627(m359(), TbsListener.ErrorCode.RENAME_EXCEPTION, 2, 1826);
                                    String strM6912 = C0017.m697(m359(), TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 2, 1858);
                                    String strM6210 = C0016.m627(m359(), TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 1, 655);
                                    String strM2313 = C0014.m239(m359(), 224, 7, 1751);
                                    try {
                                        JSONObject jSONObject = new JSONObject(C0017.m722(strM446));
                                        JSONObject jSONObjectM578 = C0016.m578(jSONObject, (String) C0014.m218(C0013.m169(jSONObject)));
                                        if (C0017.m688(jSONObject, strM174)) {
                                            try {
                                                strM201 = C0014.m201(jSONObject, strM174);
                                                try {
                                                    try {
                                                        C0016.m589(m429(), C0016.m602(str5), strM201);
                                                        strM440 = strM201;
                                                    } catch (Exception e3) {
                                                        str2 = strM201;
                                                        strM440 = str2;
                                                        if (!C0014.m254(arrayList2)) {
                                                            calendarM692 = C0017.m692();
                                                            C0016.m636(calendarM692, 11, 0);
                                                            C0016.m636(calendarM692, 12, 0);
                                                            C0016.m636(calendarM692, 13, 0);
                                                            C0016.m636(calendarM692, 14, 0);
                                                            calendarM693 = C0017.m692();
                                                            C0013.m185(calendarM693, date3);
                                                            C0016.m636(calendarM693, 11, 0);
                                                            C0016.m636(calendarM693, 12, 0);
                                                            C0016.m636(calendarM693, 13, 0);
                                                            C0016.m636(calendarM693, 14, 0);
                                                            if (C0017.m691(calendarM693, calendarM692) <= 0) {
                                                                try {
                                                                    JSONObject jSONObject2 = new JSONObject();
                                                                    C0016.m616(jSONObject2, C0014.m239(m359(), TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 12, 2367), str5);
                                                                    if (strM440 != null) {
                                                                        strM246 = strM440;
                                                                    }
                                                                    C0016.m616(jSONObject2, strM174, strM246);
                                                                    C0016.m616(jSONObject2, C0016.m627(m359(), 249, 4, 869), strM105);
                                                                    jSONArray = new JSONArray();
                                                                    itM6610 = C0017.m669(arrayList2);
                                                                    while (C0013.m157(itM6610)) {
                                                                        p_0033.O_0003 o_0003 = (p_0033.O_0003) C0014.m218(itM6610);
                                                                        JSONObject jSONObject3 = new JSONObject();
                                                                        C0016.m616(jSONObject3, C0013.m171(m359(), 253, 5, 375), m358(o_0003));
                                                                        C0016.m616(jSONObject3, C0016.m627(m359(), 258, 3, 2008), m333(o_0003));
                                                                        C0016.m616(jSONObject3, C0016.m627(m359(), 261, 5, 2167), m295(o_0003));
                                                                        C0016.m616(jSONObject3, strM173, m287(o_0003));
                                                                        C0013.m123(jSONArray, jSONObject3);
                                                                    }
                                                                    C0016.m616(jSONObject2, C0013.m171(m359(), 266, 8, 1382), jSONArray);
                                                                    m347(m451(C0016.m573()), str5, strM105, C0014.m264(jSONObject2));
                                                                } catch (Exception e4) {
                                                                }
                                                            }
                                                        }
                                                        if (!C0014.m254(arrayList2)) {
                                                            break;
                                                        }
                                                            if (C0014.m254(arrayList2)) {
                                                                C0016.m623(arrayList2);
                                                                mapM445 = m445();
                                                                if (C0017.m695(mapM445, strM104)) {
                                                                    i2 = 0;
                                                                    while (i2 < 24) {
                                                                        Integer numM622 = C0016.m621(i2);
                                                                        String strM175 = C0013.m171(m359(), 274, 4, 1114);
                                                                        String strM706 = C0017.m704(strM175, new Object[]{numM622});
                                                                        int i4 = i2 + 1;
                                                                        strM704 = C0017.m704(strM175, new Object[]{C0016.m621(i4)});
                                                                        strM628 = C0016.m627(m359(), 278, 3, 927);
                                                                        if (i2 == 23) {
                                                                            strM640 = C0016.m627(m359(), 281, 5, 1016);
                                                                        } else {
                                                                            strM640 = C0016.m640(strM704, strM628);
                                                                        }
                                                                        C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM706, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                                                                        i2 = i4;
                                                                    }
                                                                    z = true;
                                                                    C0016.m589(mapM445, strM104, arrayList2);
                                                                } else {
                                                                    C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                                                                    z = true;
                                                                }
                                                            } else {
                                                                z = false;
                                                            }
                                                            m407(this, arrayList2, i, o_0009);
                                                            if (z) {
                                                                if (m286(o_0009) == null) {
                                                                    o_0009.f950O_0013 = new HashMap();
                                                                }
                                                                C0016.m589(m286(o_0009), strM104, arrayList2);
                                                            }
                                                    }
                                                } catch (Exception e5) {
                                                }
                                            } catch (Exception e6) {
                                                strM201 = null;
                                            }
                                        } else {
                                            strM440 = null;
                                        }
                                        try {
                                            if (C0017.m688(jSONObjectM578, strM2313)) {
                                                JSONArray jSONArrayM561 = C0016.m561(jSONObjectM578, strM2313);
                                                for (int i5 = 0; i5 < C0017.m679(jSONArrayM561); i5++) {
                                                    JSONObject jSONObjectM600 = C0016.m600(jSONArrayM561, i5);
                                                    if (jSONObjectM600 != null && C0017.m688(jSONObjectM600, strM6210) && C0017.m688(jSONObjectM600, strM6912) && C0017.m688(jSONObjectM600, strM629)) {
                                                        try {
                                                            String strM605 = C0016.m605(jSONObjectM600, strM6210, null);
                                                            try {
                                                                String strM372 = m372(C0014.m236(jSONObjectM600, strM6912, -1L));
                                                                String strM373 = m372(C0014.m236(jSONObjectM600, strM629, -1L));
                                                                String strM606 = C0016.m605(jSONObjectM600, strM173, null);
                                                                if (C0016.m584(strM606)) {
                                                                    try {
                                                                        strM606 = C0016.m627(m359(), TbsListener.ErrorCode.RENAME_FAIL, 6, 2070);
                                                                    } catch (Exception e7) {
                                                                        str2 = strM440;
                                                                        strM440 = str2;
                                                                        if (!C0014.m254(arrayList2)) {
                                                                            calendarM692 = C0017.m692();
                                                                            C0016.m636(calendarM692, 11, 0);
                                                                            C0016.m636(calendarM692, 12, 0);
                                                                            C0016.m636(calendarM692, 13, 0);
                                                                            C0016.m636(calendarM692, 14, 0);
                                                                            calendarM693 = C0017.m692();
                                                                            C0013.m185(calendarM693, date3);
                                                                            C0016.m636(calendarM693, 11, 0);
                                                                            C0016.m636(calendarM693, 12, 0);
                                                                            C0016.m636(calendarM693, 13, 0);
                                                                            C0016.m636(calendarM693, 14, 0);
                                                                            if (C0017.m691(calendarM693, calendarM692) <= 0) {
                                                                                JSONObject jSONObject4 = new JSONObject();
                                                                                C0016.m616(jSONObject4, C0014.m239(m359(), TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 12, 2367), str5);
                                                                                if (strM440 != null) {
                                                                                    strM246 = strM440;
                                                                                }
                                                                                C0016.m616(jSONObject4, strM174, strM246);
                                                                                C0016.m616(jSONObject4, C0016.m627(m359(), 249, 4, 869), strM105);
                                                                                jSONArray = new JSONArray();
                                                                                itM6610 = C0017.m669(arrayList2);
                                                                                while (C0013.m157(itM6610)) {
                                                                                    p_0033.O_0003 o_00032 = (p_0033.O_0003) C0014.m218(itM6610);
                                                                                    JSONObject jSONObject5 = new JSONObject();
                                                                                    C0016.m616(jSONObject5, C0013.m171(m359(), 253, 5, 375), m358(o_00032));
                                                                                    C0016.m616(jSONObject5, C0016.m627(m359(), 258, 3, 2008), m333(o_00032));
                                                                                    C0016.m616(jSONObject5, C0016.m627(m359(), 261, 5, 2167), m295(o_00032));
                                                                                    C0016.m616(jSONObject5, strM173, m287(o_00032));
                                                                                    C0013.m123(jSONArray, jSONObject5);
                                                                                }
                                                                                C0016.m616(jSONObject4, C0013.m171(m359(), 266, 8, 1382), jSONArray);
                                                                                m347(m451(C0016.m573()), str5, strM105, C0014.m264(jSONObject4));
                                                                            }
                                                                        }
                                                                        if (!C0014.m254(arrayList2)) {
                                                                            break;
                                                                        }
                                                                            if (C0014.m254(arrayList2)) {
                                                                                C0016.m623(arrayList2);
                                                                                mapM445 = m445();
                                                                                if (C0017.m695(mapM445, strM104)) {
                                                                                    i2 = 0;
                                                                                    while (i2 < 24) {
                                                                                        Integer numM623 = C0016.m621(i2);
                                                                                        String strM176 = C0013.m171(m359(), 274, 4, 1114);
                                                                                        String strM707 = C0017.m704(strM176, new Object[]{numM623});
                                                                                        int i6 = i2 + 1;
                                                                                        strM704 = C0017.m704(strM176, new Object[]{C0016.m621(i6)});
                                                                                        strM628 = C0016.m627(m359(), 278, 3, 927);
                                                                                        if (i2 == 23) {
                                                                                            strM640 = C0016.m627(m359(), 281, 5, 1016);
                                                                                        } else {
                                                                                            strM640 = C0016.m640(strM704, strM628);
                                                                                        }
                                                                                        C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM707, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                                                                                        i2 = i6;
                                                                                    }
                                                                                    z = true;
                                                                                    C0016.m589(mapM445, strM104, arrayList2);
                                                                                } else {
                                                                                    C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                                                                                    z = true;
                                                                                }
                                                                            } else {
                                                                                z = false;
                                                                            }
                                                                            m407(this, arrayList2, i, o_0009);
                                                                            if (z) {
                                                                                if (m286(o_0009) == null) {
                                                                                    o_0009.f950O_0013 = new HashMap();
                                                                                }
                                                                                C0016.m589(m286(o_0009), strM104, arrayList2);
                                                                            }
                                                                    }
                                                                }
                                                                if (!C0016.m584(strM605) && !C0016.m584(strM372) && !C0016.m584(strM373)) {
                                                                    try {
                                                                        C0017.m693(arrayList2, new p_0033.O_0003(date3, strM605, strM372, strM373, strM606));
                                                                    } catch (Exception e8) {
                                                                        str2 = strM440;
                                                                        str5 = str5;
                                                                        strM173 = strM173;
                                                                        strM174 = strM174;
                                                                        strM440 = str2;
                                                                        if (!C0014.m254(arrayList2)) {
                                                                            calendarM692 = C0017.m692();
                                                                            C0016.m636(calendarM692, 11, 0);
                                                                            C0016.m636(calendarM692, 12, 0);
                                                                            C0016.m636(calendarM692, 13, 0);
                                                                            C0016.m636(calendarM692, 14, 0);
                                                                            calendarM693 = C0017.m692();
                                                                            C0013.m185(calendarM693, date3);
                                                                            C0016.m636(calendarM693, 11, 0);
                                                                            C0016.m636(calendarM693, 12, 0);
                                                                            C0016.m636(calendarM693, 13, 0);
                                                                            C0016.m636(calendarM693, 14, 0);
                                                                            if (C0017.m691(calendarM693, calendarM692) <= 0) {
                                                                                JSONObject jSONObject6 = new JSONObject();
                                                                                C0016.m616(jSONObject6, C0014.m239(m359(), TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 12, 2367), str5);
                                                                                if (strM440 != null) {
                                                                                    strM246 = strM440;
                                                                                }
                                                                                C0016.m616(jSONObject6, strM174, strM246);
                                                                                C0016.m616(jSONObject6, C0016.m627(m359(), 249, 4, 869), strM105);
                                                                                jSONArray = new JSONArray();
                                                                                itM6610 = C0017.m669(arrayList2);
                                                                                while (C0013.m157(itM6610)) {
                                                                                    p_0033.O_0003 o_00033 = (p_0033.O_0003) C0014.m218(itM6610);
                                                                                    JSONObject jSONObject7 = new JSONObject();
                                                                                    C0016.m616(jSONObject7, C0013.m171(m359(), 253, 5, 375), m358(o_00033));
                                                                                    C0016.m616(jSONObject7, C0016.m627(m359(), 258, 3, 2008), m333(o_00033));
                                                                                    C0016.m616(jSONObject7, C0016.m627(m359(), 261, 5, 2167), m295(o_00033));
                                                                                    C0016.m616(jSONObject7, strM173, m287(o_00033));
                                                                                    C0013.m123(jSONArray, jSONObject7);
                                                                                }
                                                                                C0016.m616(jSONObject6, C0013.m171(m359(), 266, 8, 1382), jSONArray);
                                                                                m347(m451(C0016.m573()), str5, strM105, C0014.m264(jSONObject6));
                                                                            }
                                                                        }
                                                                        if (!C0014.m254(arrayList2)) {
                                                                            break;
                                                                        }
                                                                            if (C0014.m254(arrayList2)) {
                                                                                C0016.m623(arrayList2);
                                                                                mapM445 = m445();
                                                                                if (C0017.m695(mapM445, strM104)) {
                                                                                    i2 = 0;
                                                                                    while (i2 < 24) {
                                                                                        Integer numM624 = C0016.m621(i2);
                                                                                        String strM177 = C0013.m171(m359(), 274, 4, 1114);
                                                                                        String strM708 = C0017.m704(strM177, new Object[]{numM624});
                                                                                        int i7 = i2 + 1;
                                                                                        strM704 = C0017.m704(strM177, new Object[]{C0016.m621(i7)});
                                                                                        strM628 = C0016.m627(m359(), 278, 3, 927);
                                                                                        if (i2 == 23) {
                                                                                            strM640 = C0016.m627(m359(), 281, 5, 1016);
                                                                                        } else {
                                                                                            strM640 = C0016.m640(strM704, strM628);
                                                                                        }
                                                                                        C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM708, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                                                                                        i2 = i7;
                                                                                    }
                                                                                    z = true;
                                                                                    C0016.m589(mapM445, strM104, arrayList2);
                                                                                } else {
                                                                                    C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                                                                                    z = true;
                                                                                }
                                                                            } else {
                                                                                z = false;
                                                                            }
                                                                            m407(this, arrayList2, i, o_0009);
                                                                            if (z) {
                                                                                if (m286(o_0009) == null) {
                                                                                    o_0009.f950O_0013 = new HashMap();
                                                                                }
                                                                                C0016.m589(m286(o_0009), strM104, arrayList2);
                                                                            }
                                                                    }
                                                                }
                                                            } catch (Exception e9) {
                                                            }
                                                        } catch (Exception e10) {
                                                        }
                                                    }
                                                }
                                            }
                                            m378(arrayList2, date3);
                                        } catch (Exception e11) {
                                        }
                                    } catch (JSONException e12) {
                                        str2 = null;
                                    }
                                } else {
                                    strM440 = strM246;
                                }
                                if (!C0014.m254(arrayList2)) {
                                    calendarM692 = C0017.m692();
                                    C0016.m636(calendarM692, 11, 0);
                                    C0016.m636(calendarM692, 12, 0);
                                    C0016.m636(calendarM692, 13, 0);
                                    C0016.m636(calendarM692, 14, 0);
                                    calendarM693 = C0017.m692();
                                    C0013.m185(calendarM693, date3);
                                    C0016.m636(calendarM693, 11, 0);
                                    C0016.m636(calendarM693, 12, 0);
                                    C0016.m636(calendarM693, 13, 0);
                                    C0016.m636(calendarM693, 14, 0);
                                    if (C0017.m691(calendarM693, calendarM692) <= 0 && C0016.m613(C0013.m177()) != 0) {
                                        JSONObject jSONObject8 = new JSONObject();
                                        C0016.m616(jSONObject8, C0014.m239(m359(), TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 12, 2367), str5);
                                        if (strM440 != null) {
                                            strM246 = strM440;
                                        }
                                        C0016.m616(jSONObject8, strM174, strM246);
                                        C0016.m616(jSONObject8, C0016.m627(m359(), 249, 4, 869), strM105);
                                        jSONArray = new JSONArray();
                                        itM6610 = C0017.m669(arrayList2);
                                        while (C0013.m157(itM6610)) {
                                            p_0033.O_0003 o_00034 = (p_0033.O_0003) C0014.m218(itM6610);
                                            JSONObject jSONObject9 = new JSONObject();
                                            C0016.m616(jSONObject9, C0013.m171(m359(), 253, 5, 375), m358(o_00034));
                                            C0016.m616(jSONObject9, C0016.m627(m359(), 258, 3, 2008), m333(o_00034));
                                            C0016.m616(jSONObject9, C0016.m627(m359(), 261, 5, 2167), m295(o_00034));
                                            C0016.m616(jSONObject9, strM173, m287(o_00034));
                                            C0013.m123(jSONArray, jSONObject9);
                                        }
                                        C0016.m616(jSONObject8, C0013.m171(m359(), 266, 8, 1382), jSONArray);
                                        m347(m451(C0016.m573()), str5, strM105, C0014.m264(jSONObject8));
                                    }
                                }
                            }
                            if (!C0014.m254(arrayList2)) {
                                break;
                            }
                        }
                    }
                }
                if (C0014.m254(arrayList2)) {
                    C0016.m623(arrayList2);
                    mapM445 = m445();
                    if (C0017.m695(mapM445, strM104)) {
                        i2 = 0;
                        while (i2 < 24) {
                            Integer numM625 = C0016.m621(i2);
                            String strM178 = C0013.m171(m359(), 274, 4, 1114);
                            String strM709 = C0017.m704(strM178, new Object[]{numM625});
                            int i8 = i2 + 1;
                            strM704 = C0017.m704(strM178, new Object[]{C0016.m621(i8)});
                            strM628 = C0016.m627(m359(), 278, 3, 927);
                            if (i2 == 23) {
                                strM640 = C0016.m627(m359(), 281, 5, 1016);
                            } else {
                                strM640 = C0016.m640(strM704, strM628);
                            }
                            C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM709, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                            i2 = i8;
                        }
                        z = true;
                        C0016.m589(mapM445, strM104, arrayList2);
                    } else {
                        C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            m407(this, arrayList2, i, o_0009);
            if (z) {
                if (m286(o_0009) == null) {
                    o_0009.f950O_0013 = new HashMap();
                }
                C0016.m589(m286(o_0009), strM104, arrayList2);
            }
        }
        date2 = m436((p_0033.O_0008) C0017.m665(m439(C0016.m641(C0013.m142())), iM170));
        date3 = date2;
        Locale localeM594 = C0016.m593();
        String strM6913 = C0017.m697(m359(), 52, 10, 2063);
        strM104 = C0013.m104(new SimpleDateFormat(strM6913, localeM594), date3);
        if (m286(o_0009) == null) {
            o_0009.f950O_0013 = new HashMap();
        }
        arrayList = (ArrayList) C0017.m655(m286(o_0009), strM104);
        if (arrayList == null) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = arrayList;
        }
        if (!C0014.m254(arrayList2)) {
            m407(this, arrayList2, i, o_0009);
            return;
        }
        strM314 = m314(o_0009);
        strArrM311 = m311(strM314);
        if (strArrM311 != null) {
            str = strM314;
        } else {
            str = strM314;
        }
        o_0008M451 = m451(C0016.m573());
        C0013.m182(o_0008M451);
        strM431 = m431(str, strM104);
        if (C0016.m584(strM431)) {
            strM604 = null;
        } else {
            LruCache lruCacheM462 = m461(o_0008M451);
            strM604 = (String) C0013.m138(lruCacheM462, strM431);
            strM239 = C0014.m239(m359(), 62, 14, 1091);
            if (strM604 != null) {
                if (C0014.m216(strM239, strM604)) {
                    strM604 = null;
                }
            } else if (C0014.m216(strM239, strM604)) {
                strM604 = null;
            }
        }
        if (!C0016.m584(strM604)) {
            C0013.m182(m304());
            m440(arrayList2, strM604, date3, strM314);
        }
        if (C0014.m254(arrayList2)) {
            C0013.m182(m304());
            C0013.m182(C0013.m177());
            arrayList3 = (ArrayList) m460(C0017.m697(m359(), 128, 13, 720), new ArrayList());
            if (!C0014.m254(arrayList3)) {
                itM669 = C0017.m669(arrayList3);
                String str6 = str;
                while (C0013.m157(itM669)) {
                    addressItem = (AddressItem) C0014.m218(itM669);
                    strM309 = m309(addressItem);
                    zM584 = C0016.m584(m343(addressItem));
                    strM627 = C0016.m627(m359(), 141, 3, 1741);
                    String strM6914 = C0017.m697(m359(), IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 4, 3223);
                    if (zM584) {
                        if (C0013.m136(strM309, C0017.m697(m359(), 148, 4, 2118))) {
                            str3 = strM627;
                        } else {
                            str3 = strM627;
                        }
                        m475(addressItem, str3);
                    }
                    if (C0016.m584(strM309)) {
                    }
                }
            }
            if (C0014.m254(arrayList2)) {
                C0016.m623(arrayList2);
                mapM445 = m445();
                if (C0017.m695(mapM445, strM104)) {
                    i2 = 0;
                    while (i2 < 24) {
                        Integer numM626 = C0016.m621(i2);
                        String strM179 = C0013.m171(m359(), 274, 4, 1114);
                        String strM7010 = C0017.m704(strM179, new Object[]{numM626});
                        int i9 = i2 + 1;
                        strM704 = C0017.m704(strM179, new Object[]{C0016.m621(i9)});
                        strM628 = C0016.m627(m359(), 278, 3, 927);
                        if (i2 == 23) {
                            strM640 = C0016.m627(m359(), 281, 5, 1016);
                        } else {
                            strM640 = C0016.m640(strM704, strM628);
                        }
                        C0017.m693(arrayList2, new p_0033.O_0003(date3, C0017.m697(m359(), 292, 4, 1835), C0016.m640(strM7010, strM628), strM640, C0013.m171(m359(), 286, 6, 761)));
                        i2 = i9;
                    }
                    z = true;
                    C0016.m589(mapM445, strM104, arrayList2);
                } else {
                    C0016.m563(arrayList2, (Collection) C0017.m655(mapM445, strM104));
                    z = true;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        m407(this, arrayList2, i, o_0009);
        if (z) {
            if (m286(o_0009) == null) {
                o_0009.f950O_0013 = new HashMap();
            }
            C0016.m589(m286(o_0009), strM104, arrayList2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    public final void O_0016(boolean z) {
        String str;
        String str2;
        int iM643 = C0016.m643("ۢۢۨ");
        while (true) {
            switch (iM643) {
                case 1749579:
                    if (C0014.f3 > 0) {
                        str = "ۣۧۧ";
                        iM643 = C0017.m657(str);
                    } else {
                        C0014.m223();
                    }
                    break;
                case 1749672:
                    if (z) {
                        iM643 = C0017.m696() <= 0 ? C0015.m552("ۣۣۡ") : C0014.m221("ۣۤۤ");
                    } else {
                        str2 = "ۧۧ۠";
                        iM643 = C0014.m221(str2);
                    }
                    break;
                case 1750597:
                    str2 = "ۧۧ۠";
                    iM643 = C0014.m221(str2);
                    break;
                case 1750691:
                    m332(m476());
                    iM643 = C0017.f10 <= 0 ? C0016.m643("ۨ۟ۡ") : (C0014.f3 / C0016.f9) + 1749578;
                    break;
                case 1750787:
                case 1754600:
                    if (C0015.f6 + (C0015.f6 - 1260) >= 0) {
                        str = "ۣ۟ۨ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0016.f9 - C0015.f6) + 1753379;
                    }
                    break;
                case 1752459:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 15;
                        str2 = "۟ۦۡ";
                        iM643 = C0014.m221(str2);
                    } else {
                        iM643 = (C0015.f6 / C0014.f3) ^ (-1749673);
                    }
                    break;
                case 1752740:
                case 1755338:
                    return;
                case 1754596:
                    C0013.m145(this, new p_0060.O_0001(this, 3));
                    if ((C0014.f3 | (C0016.f9 - 2015)) >= 0) {
                        C0013.f2 = 82;
                        iM643 = C0014.m221("ۧۦۧ");
                    } else {
                        iM643 = (C0017.f10 % C0015.f6) + 1752694;
                    }
                    break;
                case 1754624:
                    if (C0014.m254(m376(m476()))) {
                        if (C0016.f9 <= 0) {
                            C0015.m553();
                            iM643 = C0017.m657("ۥ۟ۥ");
                        } else {
                            iM643 = (C0015.f6 / C0014.f3) + 1755339;
                        }
                    } else if (C0015.f6 + (C0015.f6 - 1260) >= 0) {
                        str = "ۣ۟ۨ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0016.f9 - C0015.f6) + 1753379;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public final boolean O_0017() {
        String str;
        String str2;
        String str3;
        boolean z = false;
        boolean z2 = false;
        int iM643 = C0016.m643("ۢۧۧ");
        while (true) {
            switch (iM643) {
                case 1747712:
                    if (C0016.f9 % (C0017.f10 | 5370) <= 0) {
                        C0016.f9 = 23;
                        z2 = false;
                        iM643 = C0013.m152("ۢۤۡ");
                    } else {
                        z2 = false;
                        iM643 = (C0016.f9 - C0016.f9) ^ 1750723;
                    }
                    break;
                case 1747865:
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM643 = C0016.m643("۠ۦ۟");
                    } else {
                        str3 = "۠ۡۡ";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1748738:
                    iM643 = C0014.m223() <= 0 ? C0013.m152("ۤۡۥ") : (C0016.f9 * C0015.f6) ^ (-2066776);
                    break;
                case 1749727:
                case 1749756:
                    iM643 = C0016.f9 - (C0017.f10 ^ (-8549)) <= 0 ? C0013.m152("۠ۨ") : C0017.f10 + C0017.f10 + 1749081;
                    break;
                case 1749826:
                    if (C0013.m161(C0017.m731(m291(this))) == 2) {
                        if (C0017.m696() <= 0) {
                            C0013.m114();
                        }
                        iM643 = C0015.m552("ۣۧۥ");
                    } else {
                        if (C0013.f2 * (C0016.f9 ^ (-7985)) <= 0) {
                            str3 = "ۣۨ۠";
                        } else {
                            str3 = "۠ۦ۟";
                        }
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1750723:
                    return z2;
                case 1750785:
                    if ((C0014.f3 | C0015.f6 | 6961) >= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("ۣۡۤ");
                        z = true;
                    } else {
                        iM643 = 1752678 + (C0016.f9 - C0013.f2);
                        z = true;
                    }
                    break;
                case 1753514:
                    if (C0013.f2 + (C0015.f6 / 7370) >= 0) {
                        C0013.f2 = 98;
                        str2 = "ۢۧۧ";
                    } else {
                        str2 = "ۨۡۤ";
                    }
                    z2 = z;
                    iM643 = C0016.m643(str2);
                    break;
                case 1753573:
                    if (C0013.f2 * (C0016.f9 ^ (-7985)) <= 0) {
                        str3 = "ۣۨ۠";
                    } else {
                        str3 = "۠ۦ۟";
                    }
                    iM643 = C0017.m657(str3);
                    break;
                case 1755403:
                    if (C0017.f10 % (C0013.f2 + 9900) <= 0) {
                        C0016.m649();
                        str = "۠ۡۡ";
                    } else {
                        str = "ۢۤۡ";
                    }
                    iM643 = C0013.m152(str);
                    break;
                default:
                    return z2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    public final void O_0022(int i, String str) {
        PopupWindow popupWindowM674;
        String str2;
        String str3;
        String str4;
        FragmentTransaction fragmentTransactionM555 = null;
        O_0014 o_0014 = null;
        PopupWindow popupWindow = null;
        int iM221 = C0014.m221("ۨ۠ۦ");
        while (true) {
            switch (iM221) {
                case 56386:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        str3 = "ۣۢۧ";
                    } else {
                        str3 = "۠ۢۦ";
                    }
                    iM221 = C0013.m152(str3);
                    break;
                case 1746751:
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        str4 = "ۤۦۦ";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = (C0015.f6 ^ C0016.f9) + 1756075;
                    }
                    break;
                case 1746878:
                    fragmentTransactionM555 = C0016.m555(C0017.m672(this));
                    if (C0013.m114() > 0) {
                        str4 = "ۤۥۡ";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = C0013.m152("ۨۤ۠");
                    }
                    break;
                case 1746905:
                    if (popupWindow != null) {
                        if ((C0016.f9 | (C0016.f9 * (-3479))) >= 0) {
                            C0015.m553();
                            str2 = "ۧۨۤ";
                            popupWindowM674 = popupWindow;
                            iM221 = C0014.m221(str2);
                            popupWindow = popupWindowM674;
                        } else {
                            str3 = "ۣۨۢ";
                        }
                        break;
                    } else if (C0017.m696() <= 0) {
                        C0015.m553();
                        str3 = "ۣۢۧ";
                    } else {
                        str3 = "۠ۢۦ";
                    }
                    iM221 = C0013.m152(str3);
                    break;
                case 1747748:
                    return;
                case 1747808:
                    C0013.m139(fragmentTransactionM555);
                    if ((C0014.f3 ^ (C0013.f2 / 4246)) <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۤۥۡ");
                    } else {
                        str2 = "ۧۨۤ";
                        popupWindowM674 = popupWindow;
                        iM221 = C0014.m221(str2);
                        popupWindow = popupWindowM674;
                    }
                    break;
                case 1749759:
                    C0017.m675(C0017.m674(C0014.m219()));
                    if ((C0017.f10 ^ (C0013.f2 ^ (-2524))) > 0) {
                        str3 = "۠ۢۦ";
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1751680:
                    C0013.m175(fragmentTransactionM555, R.id.live_root, C0017.m673(this));
                    str3 = "ۥ۠ۢ";
                    iM221 = C0013.m152(str3);
                    break;
                case 1752487:
                    C0016.m568(fragmentTransactionM555, null);
                    str4 = "۠ۤۤ";
                    iM221 = C0017.m657(str4);
                    break;
                case 1753448:
                    o_0014.f1096O_0002 = str;
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۣۨۢ");
                    } else {
                        iM221 = C0013.m152("ۨۤ۠");
                    }
                    break;
                case 1754659:
                    popupWindowM674 = C0017.m674(C0014.m219());
                    if (C0016.f9 % (C0014.f3 * 2018) <= 0) {
                        iM221 = C0016.m643("۟ۥۤ");
                        popupWindow = popupWindowM674;
                    } else {
                        str2 = "۟ۦ۠";
                        iM221 = C0014.m221(str2);
                        popupWindow = popupWindowM674;
                    }
                    break;
                case 1755337:
                    o_0014 = new O_0014();
                    iM221 = C0015.f6 * (C0017.f10 + (-6787)) <= 0 ? C0015.m552("۠ۤۤ") : C0017.m657("ۦ۠ۢ");
                    break;
                case 1755374:
                    this.f3026O_0091 = i;
                    if (C0017.f10 * (C0015.f6 ^ 4379) >= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("۟ۦ۠");
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) ^ (-1859758);
                    }
                    break;
                case 1755433:
                    if (C0013.m143(popupWindow)) {
                        iM221 = C0013.f2 / (C0013.f2 + 8451) != 0 ? C0015.m552("۠ۢۦ") : C0015.m552("ۢۥۢ");
                    } else {
                        if (C0017.m696() <= 0) {
                            C0015.m553();
                            str3 = "ۣۢۧ";
                        } else {
                            str3 = "۠ۢۦ";
                        }
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1755492:
                    this.f3025O_0089 = o_0014;
                    if ((C0017.f10 ^ (C0014.f3 / (-9347))) <= 0) {
                        iM221 = C0016.m643("ۢۥۢ");
                    } else {
                        str2 = "۟ۥۤ";
                        popupWindowM674 = popupWindow;
                        iM221 = C0014.m221(str2);
                        popupWindow = popupWindowM674;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:306:0x0541 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x08de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x02de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x06c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x06bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x08d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x002d. Please report as an issue. */
    public final void O_0018(int i, int i2, int i3, boolean z, boolean z2) {
        String str;
        Integer numM621;
        String str2;
        String str3;
        O_0008 o_0008M671;
        O_0018 o_0018M177;
        String str4;
        String strM171;
        String strM239;
        String str5;
        TextView textViewM596;
        String str6;
        O_0005 o_0005M422;
        String str7;
        String str8;
        String str9;
        p_0033.O_0009 o_0009M260;
        String str10;
        String str11;
        TextView textView;
        StringBuilder sb;
        VideoView videoViewM101;
        String str12;
        StringBuilder sb2;
        String str13;
        ArrayList arrayListM110;
        String str14;
        String str15;
        O_0010 o_0010M97;
        String str16;
        int iM277;
        String str17;
        String str18;
        VideoView videoView = null;
        O_0008 o_0008 = null;
        O_0018 o_0018 = null;
        String str19 = null;
        String str20 = null;
        ArrayList arrayList = null;
        StringBuilder sb3 = null;
        String str21 = null;
        Integer num = null;
        p_0033.O_0009 o_0009 = null;
        O_0005 o_0005 = null;
        O_0018 o_00182 = null;
        Integer num2 = null;
        O_0010 o_0010 = null;
        TextView textView2 = null;
        TextView textView3 = null;
        StringBuilder sb4 = null;
        int i4 = 0;
        int iM552 = C0015.m552("ۥۦۣ");
        StringBuilder sb5 = null;
        O_0025 o_0025 = null;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            switch (iM552) {
                case 56291:
                    C0016.m648(o_0025, i5);
                    str9 = "ۤ۠۠";
                    iM552 = C0015.m552(str9);
                    break;
                case 56481:
                    C0016.m648(o_0025, i4);
                    if ((C0017.f10 | (C0015.f6 % (-4802))) >= 0) {
                        C0016.f9 = 38;
                        iM552 = C0017.m657("۟ۢ");
                    } else {
                        str18 = "۠ۨ۠";
                        iM552 = C0016.m643(str18);
                    }
                    break;
                case 56540:
                case 1748764:
                case 1755529:
                    if (C0014.f3 <= 0) {
                        str7 = "۠ۢ۟";
                        num = num;
                        iM552 = C0016.m643(str7);
                    } else {
                        str18 = "۠ۤ";
                        iM552 = C0016.m643(str18);
                    }
                    break;
                case 1746754:
                    if (C0013.f2 % (C0016.f9 * 4700) >= 0) {
                        str15 = "ۧ۠۠";
                        o_0010M97 = o_0010;
                        o_0010 = o_0010M97;
                        iM552 = C0015.m552(str15);
                    } else {
                        iM552 = C0015.m552("ۥۦۣ");
                    }
                    break;
                case 1746758:
                    if (C0014.m254(arrayList)) {
                        if (C0015.m553() >= 0) {
                            C0013.f2 = 65;
                            str16 = "ۣۢ";
                            iM552 = C0013.m152(str16);
                        } else {
                            iM552 = (C0014.f3 - C0015.f6) ^ 1750590;
                        }
                    } else if (C0013.m98(arrayList) <= i3) {
                        if (C0014.m223() <= 0) {
                            C0017.f10 = 32;
                            str10 = "ۣ۠ۤ";
                            o_0009M260 = o_0009;
                            o_0009 = o_0009M260;
                            iM552 = C0014.m221(str10);
                        } else {
                            iM552 = (C0016.f9 * C0017.f10) ^ 2041568;
                        }
                    } else if (C0017.f10 > 0) {
                        C0017.m696();
                        str7 = "ۥۥۡ";
                        num = num;
                        iM552 = C0016.m643(str7);
                    } else {
                        str15 = "ۢۡۢ";
                        o_0010M97 = o_0010;
                        o_0010 = o_0010M97;
                        iM552 = C0015.m552(str15);
                    }
                    break;
                case 1746786:
                    iM552 = (C0017.f10 / C0015.f6) ^ (-1748765);
                    break;
                case 1746811:
                case 1747898:
                case 1749759:
                case 1749764:
                case 1752671:
                case 1753423:
                    return;
                case 1746843:
                    str14 = "ۣ۟ۦ";
                    iM552 = C0016.m643(str14);
                    break;
                case 1746850:
                    C0017.m716(sb3, str20);
                    C0017.m716(sb3, m314(C0014.m260(C0013.m142())));
                    String strM231 = C0014.m231(sb3);
                    if (C0013.m125((Boolean) m460(C0013.m171(m359(), 303, 4, 1181), C0016.m577(C0016.m601(C0013.m177()))))) {
                        str = strM231;
                        str21 = str;
                        iM552 = (C0015.f6 / C0015.f6) + 1751739;
                    } else {
                        C0014.m260(C0013.m142()).f945O_0008 = 0;
                        if (C0015.f6 >= 0) {
                            C0017.f10 = 23;
                            str8 = "۟ۧۢ";
                        } else {
                            str8 = "۟ۢۥ";
                        }
                        str21 = strM231;
                        iM552 = C0013.m152(str8);
                    }
                    break;
                case 1746938:
                case 1755586:
                    iM552 = (C0017.f10 / C0016.f9) + 1747873;
                    break;
                case 1746942:
                    C0013.m131(textView3, C0014.m231(sb4));
                    str10 = "۠ۦۨ";
                    o_0009M260 = o_0009;
                    o_0009 = o_0009M260;
                    iM552 = C0014.m221(str10);
                    break;
                case 1746968:
                    C0017.m716(sb5, str20);
                    C0013.m119(sb5, C0014.m259());
                    C0017.m716(sb5, str20);
                    C0017.m716(sb5, m314(C0014.m260(C0013.m142())));
                    C0016.m589(C0014.m256(this), C0014.m231(sb5), C0016.m621(m384(C0014.m260(C0013.m142()))));
                    if (C0014.f3 + (C0016.f9 - 2759) >= 0) {
                        strM239 = str20;
                        strM171 = str19;
                        str20 = strM239;
                        str19 = strM171;
                        iM552 = C0016.m643("ۣۧۢ");
                    } else {
                        iM552 = C0016.f9 + C0014.f3 + 1752602;
                    }
                    break;
                case 1747657:
                    TextView textViewM710 = C0017.m710(this);
                    sb = new StringBuilder(C0013.m171(m359(), 381, 2, 2943));
                    C0013.m119(sb, m384(C0014.m260(C0013.m142())) + 1);
                    C0017.m716(sb, C0013.m171(m359(), 383, 1, 2827));
                    C0013.m119(sb, m383(C0014.m260(C0013.m142())));
                    if (C0013.f2 * (C0013.f2 % 3535) <= 0) {
                        C0017.f10 = 55;
                        textView3 = textViewM710;
                        sb4 = sb;
                        iM552 = C0013.m152("ۢۥۧ");
                    } else {
                        textView = textViewM710;
                        str11 = "۟ۧۦ";
                        textView3 = textView;
                        sb4 = sb;
                        iM552 = C0015.m552(str11);
                    }
                    break;
                case 1747710:
                case 1755437:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 65;
                        str16 = "ۣۢ";
                        iM552 = C0013.m152(str16);
                    } else {
                        iM552 = (C0014.f3 - C0015.f6) ^ 1750590;
                    }
                    break;
                case 1747741:
                    if (C0013.m158() >= C0013.m98(m376(m476()))) {
                        if (C0017.m696() <= 0) {
                            str12 = "ۤۧ۟";
                            sb2 = sb3;
                            sb3 = sb2;
                            iM552 = C0016.m643(str12);
                        } else {
                            iM552 = (C0016.f9 ^ C0017.f10) ^ 1752272;
                        }
                    } else if (C0013.m114() <= 0) {
                        C0016.f9 = 15;
                        str17 = "ۤۤۦ";
                        iM277 = i4;
                        i4 = iM277;
                        iM552 = C0016.m643(str17);
                    } else {
                        iM552 = (C0016.f9 % C0013.f2) ^ 1751609;
                    }
                    break;
                case 1747874:
                    if (C0016.m650(C0013.m142()) != null && C0013.m158() == C0014.m261() && C0016.m556() == C0016.m585()) {
                        O_0025 o_0025M148 = C0013.m148(C0013.m142());
                        int iM259 = C0014.m259();
                        o_0025 = o_0025M148;
                        i5 = iM259 - 1;
                        i6 = iM259;
                        iM552 = (C0017.f10 | C0014.f3) + 1754644;
                    } else if (C0016.f9 / (C0013.f2 | 8057) >= 0) {
                        str14 = "ۦۢۤ";
                        iM552 = C0016.m643(str14);
                    } else {
                        iM552 = (C0013.f2 * C0013.f2) + 1595419;
                    }
                    break;
                case 1747897:
                    o_0009M260 = o_0009;
                    if (C0015.m553() >= 0) {
                        str11 = "ۢۨۧ";
                        textView = textView3;
                        sb = sb4;
                        o_0009 = o_0009M260;
                        textView3 = textView;
                        sb4 = sb;
                        iM552 = C0015.m552(str11);
                    } else {
                        o_0009 = o_0009M260;
                        iM552 = (C0016.f9 | C0016.f9) + 1750125;
                    }
                    break;
                case 1747928:
                    o_0025.f1148O_0006 = i6;
                    if (i6 != -1) {
                        iM552 = (C0015.f6 % C0017.f10) ^ (-1751496);
                    } else if (C0016.f9 / (C0013.f2 | 8057) >= 0) {
                        str14 = "ۦۢۤ";
                        iM552 = C0016.m643(str14);
                    } else {
                        iM552 = (C0013.f2 * C0013.f2) + 1595419;
                    }
                    break;
                case 1747931:
                    m413(videoView);
                    this.f3001O_0053 = false;
                    O_0010 o_0010M702 = C0017.m702(this);
                    o_0008M671 = C0017.m671(this);
                    C0017.m690(o_0008M671, o_0010M702);
                    o_0018M177 = C0013.m177();
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        o_0018 = o_0018M177;
                        o_0008 = o_0008M671;
                        iM552 = C0015.m552("ۤۤ۠");
                    } else {
                        str4 = "ۣۥۨ";
                        o_0018 = o_0018M177;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                case 1747936:
                    C0014.m260(C0013.m142()).f945O_0008 = C0014.m238(num);
                    iM552 = C0017.m696() <= 0 ? C0017.m657("ۣۡۡ") : C0014.f3 + C0013.f2 + 1752349;
                    break;
                case 1748674:
                    m325(C0016.m564(C0014.m219()), m384(C0014.m260(C0013.m142())), true, true);
                    iM552 = (C0017.f10 ^ (C0015.f6 / (-5786))) <= 0 ? C0015.m552("ۣۧ") : (C0015.f6 | C0015.f6) + 1750599;
                    break;
                case 1748740:
                    o_0005.f938O_0038 = -1;
                    o_0005.f937O_0030 = -1;
                    O_0018 o_0018M178 = C0013.m177();
                    Integer numM622 = C0016.m621(C0013.m158());
                    C0013.m182(o_0018M178);
                    m370(C0017.m697(m359(), 307, 27, 1338), numM622);
                    if (C0014.f3 <= 0) {
                        iM552 = C0016.m643("۟ۧۦ");
                    } else {
                        str7 = "ۣۡۡ";
                        num = num;
                        iM552 = C0016.m643(str7);
                    }
                    break;
                case 1748834:
                    iM552 = C0017.f10 + C0014.f3 + 1746326;
                    break;
                case 1748897:
                    iM277 = i4;
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        i4 = iM277;
                        iM552 = C0016.m643("ۢۨۡ");
                    } else {
                        i4 = iM277;
                        iM552 = (C0013.f2 - C0016.f9) + 1748764;
                    }
                    break;
                case 1749635:
                    C0013.m142().f3097O_0043 = (p_0033.O_0009) C0017.m665(arrayList, i3);
                    if (C0014.m260(C0013.m142()) == null) {
                        iM552 = (C0016.f9 ^ C0015.f6) ^ (-1749060);
                    } else {
                        str7 = "ۤۡۥ";
                        num = num;
                        iM552 = C0016.m643(str7);
                    }
                    break;
                case 1749728:
                    if (C0016.f9 / (C0013.f2 | 8057) >= 0) {
                        str14 = "ۦۢۤ";
                        iM552 = C0016.m643(str14);
                    } else {
                        iM552 = (C0013.f2 * C0013.f2) + 1595419;
                    }
                    break;
                case 1749730:
                    C0013.m182(o_00182);
                    m370(C0013.m171(m359(), 355, 23, 2298), num2);
                    StringBuilder sb6 = new StringBuilder();
                    C0013.m119(sb6, C0013.m158());
                    C0017.m716(sb6, str20);
                    C0013.m119(sb6, C0016.m556());
                    sb5 = sb6;
                    iM552 = (C0016.f9 * C0017.f10) + 1384086;
                    break;
                case 1749824:
                    if (!C0014.m210(C0013.m177())) {
                        str14 = "ۣ۟ۦ";
                        iM552 = C0016.m643(str14);
                    } else if (C0014.m223() <= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۥۦ۠");
                    } else {
                        iM552 = (C0017.f10 - C0016.f9) ^ 1752856;
                    }
                    break;
                case 1750538:
                    if (z2) {
                        iM552 = C0015.f6 >= 0 ? C0016.m643("ۤۥ") : (C0013.f2 % C0016.f9) ^ (-1746675);
                    } else if (C0013.f2 - (C0016.f9 + 7440) >= 0) {
                        str9 = "ۤۡۥ";
                        iM552 = C0015.m552(str9);
                    } else {
                        iM552 = (C0013.f2 % C0016.f9) ^ (-1750679);
                    }
                    break;
                case 1750567:
                    o_0005M422 = m422(o_0009);
                    o_0005M422.f934O_0031 = -1;
                    o_0005M422.O_0040 = -1;
                    o_0005M422.f935O_0026 = null;
                    o_0005M422.f936O_0028 = null;
                    o_0005M422.O_0029 = -1;
                    if (C0013.f2 - (C0014.f3 + 2247) >= 0) {
                        C0013.f2 = 8;
                        o_0005 = o_0005M422;
                        iM552 = C0015.m552("۟ۡۤ");
                    } else {
                        str6 = "ۣۡۦ";
                        o_0005 = o_0005M422;
                        iM552 = C0015.m552(str6);
                    }
                    break;
                case 1750595:
                    O_0018 o_0018M179 = C0013.m177();
                    Integer numM623 = C0016.m621(C0016.m556());
                    C0013.m182(o_0018M179);
                    m370(C0017.m697(m359(), 334, 21, 1716), numM623);
                    O_0018 o_0018M1710 = C0013.m177();
                    numM621 = C0016.m621(C0014.m259());
                    str2 = "ۢۤۤ";
                    o_00182 = o_0018M1710;
                    num2 = numM621;
                    iM552 = C0017.m657(str2);
                    break;
                case 1750655:
                    PopupWindow popupWindowM674 = C0017.m674(C0014.m219());
                    if (popupWindowM674 != null && C0013.m143(popupWindowM674) && C0014.m193() == 0) {
                        if ((C0015.f6 ^ (C0016.f9 % 956)) >= 0) {
                            str6 = "۠ۨۨ";
                            o_0005M422 = o_0005;
                            o_0005 = o_0005M422;
                            iM552 = C0015.m552(str6);
                        } else {
                            iM552 = (C0014.f3 - C0016.f9) + 1748553;
                        }
                    } else if (C0015.f6 < 0) {
                        str4 = "ۣۨۢ";
                        o_0018M177 = o_0018;
                        o_0008M671 = o_0008;
                        o_0018 = o_0018M177;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str4);
                    } else {
                        str15 = "ۢۧۥ";
                        o_0010M97 = o_0010;
                        o_0010 = o_0010M97;
                        iM552 = C0015.m552(str15);
                    }
                    break;
                case 1750695:
                    if (C0015.f6 + (C0016.f9 * (-66)) >= 0) {
                        C0017.m696();
                        str13 = "ۨۨۨ";
                        arrayListM110 = arrayList;
                        arrayList = arrayListM110;
                        iM552 = C0016.m643(str13);
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) + 1752479;
                    }
                    break;
                case 1750726:
                    HashMap map = new HashMap();
                    C0013.m182(o_0018);
                    strM171 = C0013.m171(m359(), 296, 6, 1460);
                    this.f3017O_0039 = (HashMap) m460(strM171, map);
                    strM239 = C0014.m239(m359(), 302, 1, 1002);
                    if (z) {
                        str20 = strM239;
                        str19 = strM171;
                        if (C0014.f3 <= 0) {
                            str18 = "۠ۤ";
                            iM552 = C0016.m643(str18);
                        } else {
                            str7 = "۠ۢ۟";
                            num = num;
                            iM552 = C0016.m643(str7);
                        }
                    } else if (C0013.m114() <= 0) {
                        C0014.f3 = 72;
                        str20 = strM239;
                        str19 = strM171;
                        iM552 = C0017.m657("ۡۦۧ");
                    } else {
                        str20 = strM239;
                        str19 = strM171;
                        iM552 = C0016.m643("ۣۧۢ");
                    }
                    break;
                case 1750815:
                    C0013.m145(this, new p_0060.O_0003(0, this, m300(C0014.m260(C0013.m142()))));
                    if (C0013.m114() > 0) {
                        textView = textView3;
                        sb = sb4;
                        str11 = "ۣ۟۟";
                        textView3 = textView;
                        sb4 = sb;
                        iM552 = C0015.m552(str11);
                    } else {
                        C0017.m696();
                        str2 = "ۣۣ۟";
                        numM621 = num2;
                        num2 = numM621;
                        iM552 = C0017.m657(str2);
                    }
                    break;
                case 1751524:
                    iM277 = m277(o_0025);
                    if (iM277 != -1) {
                        str17 = "ۥۦ";
                        i4 = iM277;
                        iM552 = C0016.m643(str17);
                    } else if (C0014.f3 <= 0) {
                        C0015.m553();
                        i4 = iM277;
                        iM552 = C0016.m643("ۢۨۡ");
                    } else {
                        i4 = iM277;
                        iM552 = (C0013.f2 - C0016.f9) + 1748764;
                    }
                    break;
                case 1751560:
                    sb2 = new StringBuilder();
                    C0013.m119(sb2, i);
                    C0017.m716(sb2, str20);
                    C0013.m119(sb2, i2);
                    C0017.m716(sb2, str20);
                    C0013.m119(sb2, i3);
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 92;
                        sb3 = sb2;
                        iM552 = C0013.m152("ۢۤۢ");
                    } else {
                        str12 = "۟ۤۧ";
                        sb3 = sb2;
                        iM552 = C0016.m643(str12);
                    }
                    break;
                case 1751561:
                    o_0009M260 = C0014.m260(C0013.m142());
                    if (o_0009M260 == null) {
                        if (C0015.m553() >= 0) {
                            C0013.m114();
                            o_0009 = o_0009M260;
                            iM552 = C0016.m643("ۥ۟ۦ");
                        } else {
                            str10 = "۠ۧۡ";
                            o_0009 = o_0009M260;
                            iM552 = C0014.m221(str10);
                        }
                    } else if (C0015.m553() >= 0) {
                        str11 = "ۢۨۧ";
                        textView = textView3;
                        sb = sb4;
                        o_0009 = o_0009M260;
                        textView3 = textView;
                        sb4 = sb;
                        iM552 = C0015.m552(str11);
                    } else {
                        o_0009 = o_0009M260;
                        iM552 = (C0016.f9 | C0016.f9) + 1750125;
                    }
                    break;
                case 1751623:
                    C0017.m705(o_0008, o_0010);
                    O_0010 o_0010M625 = C0016.m625(this);
                    C0017.m690(o_0008, o_0010M625);
                    C0017.m705(o_0008, o_0010M625);
                    C0013.m131(C0016.m587(this), m314(C0014.m260(C0013.m142())));
                    textViewM596 = C0016.m596(this);
                    str5 = "ۦۣۢ";
                    textView2 = textViewM596;
                    iM552 = C0015.m552(str5);
                    break;
                case 1751648:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 15;
                        str17 = "ۤۤۦ";
                        iM277 = i4;
                        i4 = iM277;
                        iM552 = C0016.m643(str17);
                    } else {
                        iM552 = (C0016.f9 % C0013.f2) ^ 1751609;
                    }
                    break;
                case 1751715:
                    iM552 = (C0013.f2 / C0014.f3) + 1755586;
                    break;
                case 1751740:
                    HashMap mapM256 = C0014.m256(this);
                    if (mapM256 != null && C0017.m695(mapM256, str21)) {
                        Integer num3 = (Integer) C0017.m655(C0014.m256(this), str21);
                        if (num3 == null || C0014.m238(num3) == -1) {
                            num = num3;
                        } else if (C0017.f10 + (C0014.f3 | (-1293)) >= 0) {
                            num = num3;
                            iM552 = C0014.m221("ۣۨۤ");
                        } else {
                            num = num3;
                            iM552 = C0015.m552("۠ۨۨ");
                        }
                        break;
                    }
                    if (C0014.f3 <= 0) {
                        str7 = "۠ۢ۟";
                        num = num;
                        iM552 = C0016.m643(str7);
                    } else {
                        str18 = "۠ۤ";
                        iM552 = C0016.m643(str18);
                    }
                    break;
                case 1751745:
                    C0016.m648(o_0025, i6);
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 37;
                        str5 = "۠ۢ۟";
                        textViewM596 = textView2;
                        textView2 = textViewM596;
                        iM552 = C0015.m552(str5);
                    } else {
                        iM552 = (C0015.f6 | C0014.f3) + 1750916;
                    }
                    break;
                case 1752453:
                    str7 = "ۤۡۥ";
                    num = num;
                    iM552 = C0016.m643(str7);
                    break;
                case 1752460:
                    if (C0017.f10 > 0) {
                        str15 = "ۢۡۢ";
                        o_0010M97 = o_0010;
                        o_0010 = o_0010M97;
                        iM552 = C0015.m552(str15);
                    } else {
                        C0017.m696();
                        str7 = "ۥۥۡ";
                        num = num;
                        iM552 = C0016.m643(str7);
                    }
                    break;
                case 1752518:
                    iM552 = (C0013.f2 - C0017.f10) + 1756744;
                    break;
                case 1752674:
                    C0017.m728(this);
                    videoViewM101 = C0013.m101(this);
                    if (videoViewM101 != null) {
                        videoView = videoViewM101;
                        iM552 = (C0015.f6 - C0017.f10) + 1749527;
                    } else if (C0013.m114() <= 0) {
                        videoView = videoViewM101;
                        iM552 = C0016.m643("ۡۨۨ");
                    } else {
                        videoView = videoViewM101;
                        iM552 = C0016.m643("ۦ۟ۨ");
                    }
                    break;
                case 1752675:
                    m299(C0014.m260(C0013.m142()), C0017.m719(this), true);
                    iM552 = C0014.m221(C0015.f6 * (C0014.f3 | (-852)) <= 0 ? "۠ۧۡ" : "ۣ۟ۦ");
                    break;
                case 1753421:
                    if (C0013.f2 % (C0014.f3 % 2918) < 0) {
                        str16 = "۠۟ۨ";
                        iM552 = C0013.m152(str16);
                    } else {
                        C0014.m223();
                        str3 = "ۦۢۧ";
                        iM552 = C0015.m552(str3);
                    }
                    break;
                case 1753511:
                    int iM373 = m373(C0014.m260(C0013.m142()));
                    StringBuilder sb7 = new StringBuilder();
                    C0013.m119(sb7, iM373);
                    C0013.m131(textView2, C0014.m231(sb7));
                    if (m383(C0014.m260(C0013.m142())) <= 0) {
                        C0013.m131(C0017.m710(this), C0017.m697(m359(), 378, 3, 944));
                        if (C0015.f6 / (C0014.f3 ^ 6016) != 0) {
                            C0014.f3 = 25;
                            iM552 = C0017.m657("ۢۡۢ");
                        } else {
                            str3 = "ۤۦۥ";
                            iM552 = C0015.m552(str3);
                        }
                    } else if (C0013.f2 % (C0014.f3 % 2918) < 0) {
                        C0014.m223();
                        str3 = "ۦۢۧ";
                        iM552 = C0015.m552(str3);
                    } else {
                        str16 = "۠۟ۨ";
                        iM552 = C0013.m152(str16);
                    }
                    break;
                case 1753607:
                    O_0018 o_0018M1711 = C0013.m177();
                    HashMap mapM257 = C0014.m256(this);
                    C0013.m182(o_0018M1711);
                    m370(str19, mapM257);
                    o_0010M97 = C0013.m97(this);
                    C0017.m690(o_0008, o_0010M97);
                    str15 = "ۣۤۦ";
                    o_0010 = o_0010M97;
                    iM552 = C0015.m552(str15);
                    break;
                case 1753668:
                    str = str21;
                    str21 = str;
                    iM552 = (C0015.f6 / C0015.f6) + 1751739;
                    break;
                case 1754412:
                    if (C0015.f6 >= 0) {
                    }
                    break;
                case 1754473:
                    videoViewM101 = videoView;
                    videoView = videoViewM101;
                    iM552 = (C0015.f6 - C0017.f10) + 1749527;
                    break;
                case 1754502:
                    this.f2977O_0012 = 0;
                    O_0015.f3052O_0039 = i;
                    O_0015.f3053O_0042 = i2;
                    O_0015.f3054O_0047 = i3;
                    C0013.m182(C0013.m142());
                    arrayListM110 = C0013.m110(i, i2);
                    if ((C0014.f3 | (C0017.f10 ^ (-6306))) >= 0) {
                        C0013.m114();
                        arrayList = arrayListM110;
                        iM552 = C0016.m643("ۨۧۡ");
                    } else {
                        str13 = "۟ۡۨ";
                        arrayList = arrayListM110;
                        iM552 = C0016.m643(str13);
                    }
                    break;
                case 1755467:
                    if (i5 != -1) {
                        if (C0015.f6 + (C0015.f6 | (-7719)) >= 0) {
                            C0014.m223();
                            iM552 = C0013.m152("ۥ۟۟");
                        } else {
                            iM552 = C0017.m657("۟ۢ");
                        }
                    } else if (C0015.f6 + (C0016.f9 * (-66)) >= 0) {
                        C0017.m696();
                        str13 = "ۨۨۨ";
                        arrayListM110 = arrayList;
                        arrayList = arrayListM110;
                        iM552 = C0016.m643(str13);
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) + 1752479;
                    }
                    break;
                case 1755553:
                    if (C0015.f6 < 0) {
                        str15 = "ۢۧۥ";
                        o_0010M97 = o_0010;
                        o_0010 = o_0010M97;
                        iM552 = C0015.m552(str15);
                    } else {
                        str4 = "ۣۨۢ";
                        o_0018M177 = o_0018;
                        o_0008M671 = o_0008;
                        o_0018 = o_0018M177;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    public final void O_0021(int i, int i2, int i3, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM152 = C0013.m152("ۢ۠ۢ");
        while (true) {
            switch (iM152) {
                case 56444:
                    C0013.m141(this, i, i2, i3, z, false);
                    if (C0013.f2 * (C0014.f3 | (-376)) <= 0) {
                        C0016.f9 = 53;
                        iM152 = C0015.m552("ۧۨۦ");
                    } else {
                        iM152 = (C0014.f3 | C0015.f6) + 1748966;
                    }
                    break;
                case 1746944:
                    O_0015.f3063O_0069 = false;
                    if ((C0014.f3 ^ (C0013.f2 * (-3038))) <= 0) {
                        iM152 = C0016.m643("ۤۥۧ");
                    } else {
                        str2 = "ۤ۠";
                        iM152 = C0013.m152(str2);
                    }
                    break;
                case 1747841:
                    if (C0017.m686()) {
                        if (C0014.m223() <= 0) {
                            C0017.m696();
                            iM152 = C0016.m643("ۧۢۥ");
                        } else {
                            iM152 = (C0017.f10 ^ C0016.f9) + 1746289;
                        }
                    } else if ((C0016.f9 | (C0014.f3 * (-412))) >= 0) {
                        iM152 = C0016.m643("ۤ۠");
                    } else {
                        str3 = "ۤۢۢ";
                        iM152 = C0015.m552(str3);
                    }
                    break;
                case 1748705:
                case 1751588:
                    return;
                case 1749604:
                    iM152 = i == C0013.m158() ? (C0013.f2 / C0013.f2) ^ 1750783 : C0014.f3 + (C0017.f10 ^ (-6887)) >= 0 ? C0016.m643("ۢۦ۟") : (C0015.f6 % C0015.f6) + 1750562;
                    break;
                case 1749635:
                    if (C0017.f10 / (C0013.f2 | (-6227)) >= 0) {
                        C0014.f3 = 97;
                        iM152 = C0015.m552("ۧۨ۠");
                    } else {
                        str3 = "۠ۥۦ";
                        iM152 = C0015.m552(str3);
                    }
                    break;
                case 1749764:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0016.m643("ۧۢۥ");
                    } else {
                        iM152 = (C0017.f10 ^ C0016.f9) + 1746289;
                    }
                    break;
                case 1750562:
                    if (z) {
                        str = "ۨ۠ۥ";
                        iM152 = C0013.m152(str);
                    } else if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0016.m643("ۧۢۥ");
                    } else {
                        iM152 = (C0017.f10 ^ C0016.f9) + 1746289;
                    }
                    break;
                case 1750718:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 44;
                        str3 = "ۤ۟ۢ";
                    } else {
                        str3 = "ۢ۠ۢ";
                    }
                    iM152 = C0015.m552(str3);
                    break;
                case 1750782:
                    if (i2 == C0016.m556()) {
                        if (C0014.f3 % (C0014.f3 * 8654) > 0) {
                            str4 = "ۨۡۡ";
                            iM152 = C0015.m552(str4);
                        } else {
                            C0015.m553();
                            str2 = "ۨ۠ۥ";
                            iM152 = C0013.m152(str2);
                        }
                    }
                    break;
                case 1751686:
                    if (z) {
                        iM152 = C0016.f9 + C0014.f3 + 1749557;
                    } else if (C0017.f10 / (C0013.f2 | (-6227)) >= 0) {
                        C0014.f3 = 97;
                        iM152 = C0015.m552("ۧۨ۠");
                    } else {
                        str3 = "۠ۥۦ";
                        iM152 = C0015.m552(str3);
                    }
                    break;
                case 1754661:
                    if (C0014.f3 + (C0017.f10 ^ (-6887)) >= 0) {
                    }
                    break;
                case 1755373:
                    if (m383(C0014.m260(C0013.m142())) == 1) {
                        if (C0016.f9 <= 0) {
                            C0017.f10 = 70;
                            str = "ۢ۠ۢ";
                            iM152 = C0013.m152(str);
                        } else {
                            iM152 = C0014.m221("۠ۥۦ");
                        }
                    } else if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0016.m643("ۧۢۥ");
                    } else {
                        iM152 = (C0017.f10 ^ C0016.f9) + 1746289;
                    }
                    break;
                case 1755400:
                    if (i3 == C0014.m259()) {
                        if (C0015.m553() >= 0) {
                            C0015.m553();
                            str4 = "ۨۡۡ";
                        } else {
                            str4 = "ۤۥۧ";
                        }
                        iM152 = C0015.m552(str4);
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public final void O_0019() {
        Integer[] numArrM215 = null;
        int iM643 = C0016.m643("ۤۢۦ");
        while (true) {
            switch (iM643) {
                case 56328:
                    m381(C0014.m205(C0013.m142()));
                    iM643 = (C0015.f6 ^ C0015.f6) + 56479;
                    break;
                case 56479:
                    return;
                case 1746813:
                    iM643 = (C0013.f2 * C0015.f6) ^ 291929;
                    break;
                case 1747681:
                    C0017.m726(this, C0014.m238(numArrM215[2]), C0014.m238(numArrM215[0]), C0014.m238(numArrM215[1]), false);
                    iM643 = (C0013.f2 | (C0015.f6 * (-4378))) >= 0 ? C0017.m657("ۦۤۢ") : (C0014.f3 / C0016.f9) + 56327;
                    break;
                case 1749639:
                    iM643 = C0013.f2 * (C0013.f2 % 1814) <= 0 ? C0013.m152("ۢۤۡ") : (C0013.f2 % C0016.f9) + 1751986;
                    break;
                case 1751592:
                    if (C0014.m260(C0013.m142()) == null) {
                        iM643 = (C0013.f2 * C0015.f6) ^ 291929;
                    }
                    break;
                case 1753572:
                    numArrM215 = C0014.m215(1);
                    iM643 = C0013.f2 + C0015.f6 + 1748850;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public final void O_0020() {
        String str;
        String str2;
        String str3;
        int iM221 = C0014.m221("۟۠ۥ");
        p_0033.O_0009 o_0009 = null;
        int i = 0;
        while (true) {
            switch (iM221) {
                case 1746724:
                    if (C0013.m101(this) == null) {
                        iM221 = (C0016.f9 - C0013.f2) + 1754601;
                    } else if (C0015.f6 % (C0014.f3 ^ (-3420)) >= 0) {
                        C0017.f10 = 7;
                        iM221 = C0016.m643("ۤۢ۟");
                    } else {
                        iM221 = (C0015.f6 ^ C0013.f2) ^ 1750255;
                    }
                    break;
                case 1747654:
                    if (i == m383(o_0009)) {
                        iM221 = (C0017.f10 * C0015.f6) + 2384087;
                    } else {
                        if (C0013.m114() <= 0) {
                            C0015.m553();
                            str3 = "ۨۢۨ";
                        } else {
                            str3 = "ۡۧۧ";
                        }
                        iM221 = C0015.m552(str3);
                    }
                    break;
                case 1747812:
                    o_0009.f945O_0008 = 0;
                    iM221 = C0013.f2 + (C0015.f6 ^ (-2990)) <= 0 ? C0014.m221("ۧۢ۟") : (C0016.f9 % C0014.f3) ^ 1748539;
                    break;
                case 1748830:
                    if (C0015.f6 % (C0014.f3 ^ (-3420)) >= 0) {
                        C0017.f10 = 7;
                        iM221 = C0016.m643("ۤۢ۟");
                    } else {
                        iM221 = (C0015.f6 ^ C0013.f2) ^ 1750255;
                    }
                    break;
                case 1748865:
                    C0017.m726(this, C0013.m158(), C0016.m556(), C0014.m259(), true);
                    if (C0015.m553() >= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("ۦۤۢ");
                    } else {
                        iM221 = (C0014.f3 % C0013.f2) + 1752379;
                    }
                    break;
                case 1750571:
                    o_0009.f945O_0008 = i;
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                    }
                    str = "۠۟ۥ";
                    iM221 = C0013.m152(str);
                    break;
                case 1750624:
                    p_0033.O_0009 o_0009M260 = C0014.m260(C0013.m142());
                    if (C0017.f10 - (C0015.f6 / (-8057)) <= 0) {
                        C0014.f3 = 83;
                        iM221 = C0015.m552("ۥۣۢ");
                        o_0009 = o_0009M260;
                    } else {
                        iM221 = C0017.m657("ۦۤۢ");
                        o_0009 = o_0009M260;
                    }
                    break;
                case 1752487:
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        str2 = "ۦۣۡ";
                    } else {
                        str2 = "ۥۡ۟";
                    }
                    iM221 = C0016.m643(str2);
                    break;
                case 1752515:
                case 1755437:
                    return;
                case 1752548:
                    m381(C0014.m205(C0013.m142()));
                    if (C0013.m114() <= 0) {
                        iM221 = C0013.m152("۟۠ۥ");
                    } else {
                        str2 = "ۥۡ۟";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1752580:
                    int iM384 = m384(o_0009) + 1;
                    if ((C0016.f9 ^ (C0016.f9 / 6856)) <= 0) {
                        C0014.m223();
                        iM221 = C0015.m552("ۣۢ۟");
                        i = iM384;
                    } else {
                        iM221 = C0015.m552("ۣ۠ۨ");
                        i = iM384;
                    }
                    break;
                case 1753572:
                    if (o_0009 == null) {
                        if (C0013.m114() <= 0) {
                            C0014.m223();
                            str2 = "ۦۣۡ";
                        } else {
                            str2 = "ۥۡ۟";
                        }
                        iM221 = C0016.m643(str2);
                    } else if (C0016.f9 <= 0) {
                        C0014.f3 = 54;
                        iM221 = C0016.m643("۠ۤۨ");
                    } else {
                        str = "ۥۣۢ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                case 1754413:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        str3 = "ۨۢۨ";
                    } else {
                        str3 = "ۡۧۧ";
                    }
                    iM221 = C0015.m552(str3);
                    break;
                case 1754468:
                    iM221 = (C0015.f6 | C0014.f3) + 1746985;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x005c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public final void O_0025() {
        String str;
        String str2;
        p_0033.O_0009 o_0009M260 = null;
        int iM552 = C0015.m552("۟۟ۨ");
        int iM384 = 0;
        while (true) {
            switch (iM552) {
                case 56476:
                    o_0009M260.f945O_0008 = iM384;
                    if (C0014.f3 - (C0016.f9 / 9735) <= 0) {
                        C0016.m649();
                        iM552 = C0013.m152("ۥۨۦ");
                    } else {
                        iM552 = C0015.m552("ۣ۠ۥ");
                    }
                    break;
                case 1746696:
                    o_0009M260 = C0014.m260(C0013.m142());
                    if (C0013.f2 * C0014.f3 * 7560 >= 0) {
                        iM552 = C0015.m552("ۣ۠ۥ");
                    }
                    break;
                case 1746875:
                    iM384 = m384(o_0009M260) - 1;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        str2 = "ۢ۟ۡ";
                    } else {
                        str2 = "ۥۡ";
                    }
                    iM552 = C0013.m152(str2);
                    break;
                case 1746970:
                    return;
                case 1749572:
                    C0017.m726(this, C0013.m158(), C0016.m556(), C0014.m259(), true);
                    iM552 = (C0017.f10 * C0016.f9) ^ 2044807;
                    break;
                case 1750568:
                    if (iM384 < 0) {
                        str = "ۤۡۥ";
                        iM552 = C0017.m657(str);
                    } else if (C0013.f2 >= 0) {
                        C0014.f3 = 56;
                        iM552 = C0017.m657("ۣۡۡ");
                    } else {
                        iM552 = (C0016.f9 % C0017.f10) + 1749130;
                    }
                    break;
                case 1751493:
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 56;
                        iM552 = C0017.m657("ۣۡۡ");
                    } else {
                        iM552 = (C0016.f9 % C0017.f10) + 1749130;
                    }
                    break;
                case 1751557:
                    m381(C0014.m205(C0013.m142()));
                    str = "ۣ۟ۨ";
                    iM552 = C0017.m657(str);
                    break;
                case 1751560:
                    o_0009M260.f945O_0008 = m383(o_0009M260) - 1;
                    iM552 = C0016.f9 <= 0 ? C0013.m152("ۦۨۢ") : C0015.m552("ۢ۟ۡ");
                    break;
                case 1752739:
                    iM552 = C0015.m553() >= 0 ? C0016.m643("ۥۣۧ") : (C0015.f6 + C0015.f6) ^ (-1745158);
                    break;
                case 1753696:
                    if (o_0009M260 == null) {
                        iM552 = C0016.f9 * (C0013.f2 + 62) >= 0 ? C0016.m643("ۨۤۧ") : C0014.f3 + C0016.f9 + 1745965;
                    } else {
                        if (C0013.f2 % (C0017.f10 - 4013) >= 0) {
                            C0013.f2 = 80;
                            str = "ۨۤۥ";
                        } else {
                            str = "۟ۥۡ";
                        }
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1755497:
                    if (C0016.f9 * (C0013.f2 + 62) >= 0) {
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    public final void O_0031() {
        String str;
        String str2 = null;
        Integer[] numArrM215 = null;
        int iM657 = C0017.m657("ۥۢۢ");
        while (true) {
            switch (iM657) {
                case 1747869:
                    numArrM215 = C0014.m215(-1);
                    if (C0014.f3 * (C0013.f2 - 8472) < 0) {
                        iM657 = C0016.m643("ۨۥۡ");
                    } else {
                        str = "ۥۢۢ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1748832:
                    iM657 = (C0013.f2 ^ (C0016.f9 ^ 621)) >= 0 ? C0013.m152("ۣۧۧ") : (C0013.f2 ^ C0017.f10) + 1753250;
                    break;
                case 1748890:
                    m381(C0014.m205(C0013.m142()));
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۨۥۡ");
                    } else {
                        iM657 = C0014.m221("ۨۥۢ");
                    }
                    break;
                case 1752549:
                    if (C0014.m260(C0013.m142()) != null) {
                        str2 = "۠ۦۣ";
                    } else if (C0017.m696() <= 0) {
                        C0013.f2 = 20;
                        str2 = "ۡ۠۟";
                    } else {
                        iM657 = C0015.m552("ۨۥۢ");
                    }
                    iM657 = C0016.m643(str2);
                    break;
                case 1755524:
                    C0017.m726(this, C0014.m238(numArrM215[2]), C0014.m238(numArrM215[0]), C0014.m238(numArrM215[1]), false);
                    if ((C0016.f9 ^ (C0015.f6 | (-7516))) >= 0) {
                        iM657 = C0016.m643("۠ۦۣ");
                    } else {
                        str = "ۡۨۡ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1755525:
                    return;
                case 1755592:
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 20;
                        str2 = "ۡ۠۟";
                        iM657 = C0016.m643(str2);
                    } else {
                        iM657 = C0015.m552("ۨۥۢ");
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    public final void O_0040() {
        String str;
        String str2;
        int iM552 = C0015.m552("ۦۤۦ");
        while (true) {
            switch (iM552) {
                case 1748644:
                    C0014.m244(C0014.m229());
                    iM552 = C0016.f9 + C0014.f3 + 1750677;
                    break;
                case 1749796:
                    C0014.m268(0);
                    str2 = "ۣۡ۠";
                    iM552 = C0017.m657(str2);
                    break;
                case 1751682:
                    return;
                case 1753419:
                    if (C0016.f9 - (C0016.f9 - 5828) <= 0) {
                        C0015.f6 = 93;
                        iM552 = C0016.m643("ۨۤۨ");
                    } else {
                        iM552 = C0016.m643("ۦۤۦ");
                    }
                    break;
                case 1753576:
                    C0017.m715(this, new Intent(this, (Class<?>) LoginActivity.class));
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 53;
                        str = "ۢۦۨ";
                    } else {
                        str = "ۣۧۢ";
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1754502:
                    C0013.m154(this, 0, R.anim.activity_out_style);
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 90;
                        str2 = "ۣۡ۠";
                    } else {
                        str2 = "ۢۦۨ";
                    }
                    iM552 = C0017.m657(str2);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0551 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0028. Please report as an issue. */
    public final void O_0026() {
        VideoView videoViewM101;
        String str;
        StringBuilder sb;
        TextView textViewM596;
        int iM556;
        int iM158;
        String str2;
        Object obj;
        int i;
        StringBuilder sb2;
        String str3;
        O_0010 o_0010M625;
        int iM259;
        VideoView videoView = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        ArrayList arrayList = null;
        Integer num = null;
        O_0018 o_0018 = null;
        Integer numM621 = null;
        O_0018 o_00182 = null;
        StringBuilder sb3 = null;
        String strM627 = null;
        O_0010 o_0010 = null;
        TextView textView = null;
        StringBuilder sb4 = null;
        TextView textView2 = null;
        StringBuilder sb5 = null;
        int iM657 = C0017.m657("۠ۦۤ");
        O_0018 o_00183 = null;
        O_0005 o_0005 = null;
        O_0010 o_00102 = null;
        O_0008 o_0008 = null;
        while (true) {
            switch (iM657) {
                case 56450:
                    TextView textViewM710 = C0017.m710(this);
                    StringBuilder sb6 = new StringBuilder(C0016.m627(m359(), 465, 2, 1617));
                    C0013.m119(sb6, m384(C0014.m260(C0013.m142())) + 1);
                    if (C0013.f2 + (C0015.f6 - 7046) >= 0) {
                        C0015.f6 = 69;
                        sb5 = sb6;
                        textView2 = textViewM710;
                        iM657 = C0015.m552("ۦۥۡ");
                    } else {
                        sb5 = sb6;
                        textView2 = textViewM710;
                        iM657 = (C0013.f2 ^ C0016.f9) + 1754645;
                    }
                    break;
                case 56478:
                    C0013.m131(textView2, C0014.m231(sb5));
                    if (C0014.f3 * (C0014.f3 | 2092) <= 0) {
                        C0015.m553();
                        iM657 = C0017.m657("ۣ۠ۤ");
                    } else {
                        obj = "ۣۢۧ";
                        i = i4;
                        i4 = i;
                        iM657 = C0013.m152(obj);
                    }
                    break;
                case 1746693:
                    C0013.m131(textView, C0014.m231(sb4));
                    if (m383(C0014.m260(C0013.m142())) <= 0) {
                        C0013.m131(C0017.m710(this), C0017.m697(m359(), 462, 3, 1119));
                        if (C0014.f3 / (C0015.f6 % (-6526)) != 0) {
                            C0016.f9 = 17;
                            iM657 = C0016.m643("ۨۢۨ");
                        } else {
                            iM657 = (C0017.f10 / C0014.f3) + 1754563;
                        }
                    } else {
                        str2 = "ۤۦ";
                        iM657 = C0017.m657(str2);
                    }
                    break;
                case 1746786:
                case 1748797:
                case 1752707:
                    return;
                case 1746905:
                    o_0005.O_0029 = -1;
                    o_0005.f938O_0038 = -1;
                    o_0005.f937O_0030 = -1;
                    iM657 = (C0014.f3 ^ C0016.f9) + 1753758;
                    break;
                case 1746975:
                    if (C0015.f6 + (C0016.f9 - 6057) >= 0) {
                        C0015.m553();
                        str3 = "ۣۥۤ";
                        iM657 = C0015.m552(str3);
                    } else {
                        iM657 = (C0016.f9 % C0015.f6) + 1748235;
                    }
                    break;
                case 1747651:
                    StringBuilder sb7 = new StringBuilder();
                    C0013.m119(sb7, i2);
                    strM627 = C0016.m627(m359(), 455, 1, 2482);
                    if (C0016.f9 + (C0016.f9 / (-350)) <= 0) {
                        sb2 = sb7;
                        sb3 = sb2;
                        obj = "ۥۧۤ";
                        i = i4;
                        i4 = i;
                        iM657 = C0013.m152(obj);
                    } else {
                        sb3 = sb7;
                        iM657 = (C0015.f6 * C0016.f9) + 2098108;
                    }
                    break;
                case 1747777:
                    o_0005.O_0040 = -1;
                    o_0005.f935O_0026 = null;
                    o_0005.f936O_0028 = null;
                    iM657 = C0017.f10 / (C0017.f10 | (-3125)) != 0 ? C0016.m643("۠ۥۤ") : C0016.f9 + C0017.f10 + 1745642;
                    break;
                case 1747837:
                    if ((C0016.f9 ^ (C0016.f9 / 6350)) <= 0) {
                        str2 = "ۥۡ۠";
                        iM657 = C0017.m657(str2);
                    } else {
                        iM657 = (C0013.f2 - C0016.f9) + 1754471;
                    }
                    break;
                case 1747839:
                    C0016.m589(C0014.m256(this), C0014.m231(sb3), C0016.m621(m384(C0014.m260(C0013.m142()))));
                    O_0018 o_0018M177 = C0013.m177();
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        o_00183 = o_0018M177;
                        iM657 = C0014.m221("ۣۢۡ");
                    } else {
                        o_00183 = o_0018M177;
                        iM657 = C0016.f9 + C0015.f6 + 1755827;
                    }
                    break;
                case 1747843:
                    m370(C0014.m239(m359(), 384, 21, 1378), num);
                    O_0018 o_0018M178 = C0013.m177();
                    numM621 = C0016.m621(i4);
                    o_0018 = o_0018M178;
                    iM657 = (C0017.f10 * C0015.f6) + 2391773;
                    break;
                case 1747870:
                    C0017.m728(this);
                    videoViewM101 = C0013.m101(this);
                    if (videoViewM101 == null) {
                        videoView = videoViewM101;
                        iM657 = C0016.m643("۟ۢۥ");
                    } else {
                        videoView = videoViewM101;
                        iM657 = C0014.m221("ۨۢۨ");
                    }
                    break;
                case 1747899:
                    C0017.m705(o_0008, o_0010);
                    C0013.m131(C0016.m587(this), m314(C0014.m260(C0013.m142())));
                    textViewM596 = C0016.m596(this);
                    if ((C0013.f2 ^ (C0016.f9 + 3238)) >= 0) {
                        C0014.m223();
                        iM556 = i3;
                        iM158 = i2;
                        textView = textViewM596;
                        i3 = iM556;
                        i2 = iM158;
                        iM657 = C0013.m152("ۣۣۤ");
                    } else {
                        textView = textViewM596;
                        iM657 = (C0016.f9 / C0017.f10) + 1752643;
                    }
                    break;
                case 1748616:
                    C0013.m119(sb3, i4);
                    C0017.m716(sb3, strM627);
                    C0017.m716(sb3, m314(C0014.m260(C0013.m142())));
                    if (C0013.f2 / (C0017.f10 / 692) >= 0) {
                        videoViewM101 = videoView;
                        videoView = videoViewM101;
                        iM657 = C0016.m643("۟ۢۥ");
                    }
                    break;
                case 1748646:
                    str2 = "ۦۥۥ";
                    iM657 = C0017.m657(str2);
                    break;
                case 1748677:
                    C0013.m142().f3097O_0043 = (p_0033.O_0009) C0017.m665(arrayList, i4);
                    if (C0014.m260(C0013.m142()) == null) {
                        if (C0017.m696() <= 0) {
                            C0016.m649();
                            str = "ۡۥۡ";
                            sb = sb4;
                            sb4 = sb;
                            iM657 = C0015.m552(str);
                        } else {
                            iM657 = (C0015.f6 - C0015.f6) + 1752707;
                        }
                    } else if ((C0016.f9 ^ (C0016.f9 / 6350)) <= 0) {
                        str2 = "ۥۡ۠";
                        iM657 = C0017.m657(str2);
                    } else {
                        iM657 = (C0013.f2 - C0016.f9) + 1754471;
                    }
                    break;
                case 1748678:
                case 1753606:
                case 1755531:
                    iM657 = (C0017.f10 - C0013.f2) + 1747582;
                    break;
                case 1749821:
                    C0013.m182(C0013.m142());
                    ArrayList arrayListM110 = C0013.m110(i2, i3);
                    if (i4 >= C0013.m98(arrayListM110)) {
                        arrayList = arrayListM110;
                        iM657 = (C0017.f10 - C0013.f2) + 1747582;
                    } else if (C0016.f9 % (C0013.f2 + 9165) <= 0) {
                        arrayList = arrayListM110;
                        iM657 = C0015.m552("۠ۥۨ");
                    } else {
                        sb2 = sb3;
                        arrayList = arrayListM110;
                        sb3 = sb2;
                        obj = "ۥۧۤ";
                        i = i4;
                        i4 = i;
                        iM657 = C0013.m152(obj);
                    }
                    break;
                case 1749822:
                    C0013.m145(this, new p_0060.O_0003(0, this, m300(C0014.m260(C0013.m142()))));
                    if ((C0016.f9 | (C0013.f2 / 8160)) > 0) {
                        str = "ۡۥۡ";
                        sb = sb4;
                        sb4 = sb;
                        iM657 = C0015.m552(str);
                    } else {
                        C0017.f10 = 94;
                        o_0010M625 = o_0010;
                        o_0010 = o_0010M625;
                        iM657 = C0015.m552("۠ۧۢ");
                    }
                    break;
                case 1750625:
                    iM657 = C0013.f2 < 0 ? (C0014.f3 / C0017.f10) + 1755531 : C0014.m221("ۥۣ");
                    break;
                case 1750626:
                    m381(C0014.m205(C0013.m142()));
                    O_0005 o_0005M422 = m422(C0014.m260(C0013.m142()));
                    o_0005M422.f934O_0031 = -1;
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 61;
                        o_0005 = o_0005M422;
                        iM657 = C0015.m552("ۨۥۨ");
                    } else {
                        o_0005 = o_0005M422;
                        iM657 = C0016.m643("ۣ۠ۤ");
                    }
                    break;
                case 1750690:
                    iM259 = C0014.m259();
                    if (i3 == -1) {
                        i4 = iM259;
                        iM657 = (C0017.f10 - C0013.f2) + 1747582;
                    } else if (iM259 != -1) {
                        i4 = iM259;
                        iM657 = C0013.m152("ۢۧۢ");
                    } else if (C0015.f6 >= 0) {
                        C0015.f6 = 52;
                        i4 = iM259;
                        iM657 = C0017.m657("۟ۦ۠");
                    } else {
                        obj = "ۡ۠ۥ";
                        i = iM259;
                        i4 = i;
                        iM657 = C0013.m152(obj);
                    }
                    break;
                case 1752554:
                    iM259 = i4;
                    i4 = iM259;
                    iM657 = C0013.m152("ۢۧۢ");
                    break;
                case 1752643:
                    int iM373 = m373(C0014.m260(C0013.m142()));
                    sb = new StringBuilder();
                    C0013.m119(sb, iM373);
                    str = "۟۟ۥ";
                    sb4 = sb;
                    iM657 = C0015.m552(str);
                    break;
                case 1752670:
                    videoViewM101 = videoView;
                    videoView = videoViewM101;
                    iM657 = C0014.m221("ۨۢۨ");
                    break;
                case 1752677:
                    str2 = "ۤۦ";
                    iM657 = C0017.m657(str2);
                    break;
                case 1752704:
                    iM657 = (C0017.f10 - C0014.f3) + 1747612;
                    break;
                case 1752706:
                    if (C0014.m254(arrayList)) {
                        iM657 = (C0015.f6 ^ C0014.f3) ^ (-1750869);
                    } else if (C0015.f6 + (C0016.f9 - 6057) >= 0) {
                        C0015.m553();
                        str3 = "ۣۥۤ";
                        iM657 = C0015.m552(str3);
                    } else {
                        iM657 = (C0016.f9 % C0015.f6) + 1748235;
                    }
                    break;
                case 1753602:
                case 1755398:
                    str2 = "ۣۢۧ";
                    iM657 = C0017.m657(str2);
                    break;
                case 1753635:
                    O_0018 o_0018M179 = C0013.m177();
                    Integer numM622 = C0016.m621(i3);
                    C0013.m182(o_0018M179);
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 71;
                        num = numM622;
                        iM657 = C0017.m657("ۥۧۥ");
                    } else {
                        num = numM622;
                        iM657 = (C0015.f6 + C0015.f6) ^ (-1748367);
                    }
                    break;
                case 1754444:
                    Integer numM623 = C0016.m621(i2);
                    C0013.m182(o_00182);
                    m370(C0017.m697(m359(), 428, 27, 3084), numM623);
                    str3 = "۠۟ۢ";
                    iM657 = C0015.m552(str3);
                    break;
                case 1754564:
                    if ((C0016.f9 | (C0014.f3 ^ (-8814))) >= 0) {
                        C0017.m696();
                        iM657 = C0015.m552("ۢۧۢ");
                    } else {
                        str = "ۦۥۡ";
                        sb = sb4;
                        sb4 = sb;
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1754593:
                    C0017.m716(sb5, C0016.m627(m359(), 467, 1, 2818));
                    C0013.m119(sb5, m383(C0014.m260(C0013.m142())));
                    break;
                case 1754663:
                    O_0008 o_0008M671 = C0017.m671(this);
                    O_0010 o_0010M97 = C0013.m97(this);
                    C0017.m690(o_0008M671, o_0010M97);
                    o_00102 = o_0010M97;
                    o_0008 = o_0008M671;
                    iM657 = C0016.m643("ۣۨۧ");
                    break;
                case 1755438:
                    m413(videoView);
                    iM158 = C0013.m158();
                    iM556 = C0016.m556();
                    if ((C0016.f9 | (C0016.f9 * 455)) <= 0) {
                        i3 = iM556;
                        i2 = iM158;
                        iM657 = C0016.m643("۠ۥۢ");
                    } else {
                        textViewM596 = textView;
                        textView = textViewM596;
                        i3 = iM556;
                        i2 = iM158;
                        iM657 = C0013.m152("ۣۣۤ");
                    }
                    break;
                case 1755494:
                    HashMap mapM256 = C0014.m256(this);
                    C0013.m182(o_00183);
                    m370(C0016.m627(m359(), 456, 6, 2481), mapM256);
                    if (C0016.f9 * (C0015.f6 | (-7542)) >= 0) {
                        C0013.f2 = 0;
                        iM657 = C0014.m221("ۣۢۧ");
                    } else {
                        str = "ۣۢۡ";
                        sb = sb4;
                        sb4 = sb;
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1755498:
                    C0013.m182(o_0018);
                    m370(C0017.m697(m359(), TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, 23, 685), numM621);
                    O_0018 o_0018M1710 = C0013.m177();
                    if ((C0013.f2 ^ (C0014.f3 * (-1892))) <= 0) {
                        C0015.f6 = 17;
                        o_00182 = o_0018M1710;
                        iM657 = C0016.m643("ۥۦۦ");
                    } else {
                        o_00182 = o_0018M1710;
                        iM657 = (C0013.f2 - C0017.f10) + 1755659;
                    }
                    break;
                case 1755558:
                    C0017.m716(sb3, strM627);
                    C0013.m119(sb3, i3);
                    C0017.m716(sb3, strM627);
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM657 = C0014.m221("ۡۡۦ");
                    } else {
                        iM657 = (C0016.f9 % C0016.f9) + 1748616;
                    }
                    break;
                case 1755588:
                    C0017.m705(o_0008, o_00102);
                    o_0010M625 = C0016.m625(this);
                    C0017.m690(o_0008, o_0010M625);
                    o_0010 = o_0010M625;
                    iM657 = C0015.m552("۠ۧۢ");
                    break;
                default:
                    return;
            }
        }
    }

    public final void O_0028(String str) {
        String str2 = null;
        int iM657 = C0017.m657("ۨۢۡ");
        while (true) {
            switch (iM657) {
                case 1751529:
                    if (C0016.f9 <= 0) {
                        str2 = "ۦۨۧ";
                    } else {
                        iM657 = C0016.m643("ۨۢۡ");
                    }
                    break;
                case 1754443:
                    return;
                case 1755431:
                    C0013.m145(this, new p_0060.O_0003(1, this, str));
                    str2 = "ۧۡۥ";
                    break;
                default:
                    continue;
            }
            iM657 = C0013.m152(str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x023a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0243  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O_0029() {
        String str;
        int i;
        String str2;
        ViewGroup.LayoutParams layoutParamsM225;
        String str3;
        String str4;
        int iM469;
        String str5;
        ViewGroup.LayoutParams layoutParams = null;
        boolean zM210 = false;
        int i2 = 0;
        int i3 = 0;
        int iM4610 = 0;
        int iM643 = C0016.m643("ۣۨۨ");
        int i4 = 0;
        while (true) {
            switch (iM643) {
                case 56452:
                    iM643 = (C0017.f10 / C0014.f3) + 1755467;
                    break;
                case 1746691:
                    C0014.m258(C0017.m719(this), 8);
                    if (C0017.f10 + (C0014.f3 | 4548) <= 0) {
                        C0015.m553();
                        iM643 = C0014.m221("ۤۡۢ");
                    } else {
                        iM643 = (C0017.f10 + C0017.f10) ^ 1757097;
                    }
                    break;
                case 1746751:
                    iM4610 = (int) (((double) (m469() + i2)) * 0.65d);
                    iM643 = C0017.f10 % (C0014.f3 % (-7265)) <= 0 ? C0014.m221("ۧۦۣ") : (C0013.f2 - C0013.f2) + 1753415;
                    break;
                case 1746842:
                    if (C0016.m560(this) != null) {
                        if (C0015.m553() >= 0) {
                            C0014.f3 = 68;
                            str2 = "ۣ۟";
                            layoutParamsM225 = layoutParams;
                        } else {
                            str2 = "ۦۢۤ";
                            layoutParamsM225 = layoutParams;
                        }
                        layoutParams = layoutParamsM225;
                        iM643 = C0017.m657(str2);
                    } else if ((C0014.f3 ^ (C0014.f3 - 8274)) >= 0) {
                        iM643 = C0016.m643("ۣ۟۟");
                    } else {
                        str3 = "ۦ۟ۧ";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1747655:
                    if (C0017.m712(this)) {
                        iM469 = m469() + i2;
                        if (C0017.m696() <= 0) {
                            str5 = "ۢۦ۟";
                            i3 = iM469;
                            iM643 = C0015.m552(str5);
                        } else {
                            i3 = iM469;
                            iM643 = C0017.f10 + C0014.f3 + 1752158;
                        }
                    } else {
                        if (C0016.f9 - (C0013.f2 + 6069) >= 0) {
                            str4 = "ۣۧ۠";
                        } else {
                            str4 = "۟ۡۡ";
                        }
                        iM643 = C0016.m643(str4);
                    }
                    break;
                case 1748708:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        iM643 = C0014.m221("ۥ۟ۤ");
                    } else {
                        str4 = "ۤۡۢ";
                        iM643 = C0016.m643(str4);
                    }
                    break;
                case 1748770:
                    str5 = "ۣۦ۠";
                    iM469 = i3;
                    i3 = iM469;
                    iM643 = C0015.m552(str5);
                    break;
                case 1749787:
                    C0014.m267(C0016.m560(this), 0, i4);
                    iM643 = zM210 ? C0016.f9 * (C0015.f6 / (-1825)) != 0 ? C0014.m221("ۣۡۤ") : (C0016.f9 / C0017.f10) ^ 1754468 : (C0015.f6 ^ (C0015.f6 / (-8262))) >= 0 ? C0016.m643("ۥۥ۠") : (C0016.f9 % C0014.f3) + 1746249;
                    break;
                case 1750598:
                    if (C0016.f9 - (C0013.f2 + 6069) >= 0) {
                        str4 = "ۣۧ۠";
                    } else {
                        str4 = "۟ۡۡ";
                    }
                    iM643 = C0016.m643(str4);
                    break;
                case 1750749:
                case 1751685:
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 0;
                        iM643 = C0013.m152("ۧۢۨ");
                    } else {
                        str2 = "ۢۦ۟";
                        layoutParamsM225 = layoutParams;
                        layoutParams = layoutParamsM225;
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1751557:
                    C0014.m258(C0017.m719(this), 0);
                    layoutParams.width = (int) C0016.m628(C0016.m617(C0016.m560(this)), C0016.m627(m359(), 475, 48, 2437));
                    if ((C0013.f2 ^ (C0016.f9 / (-3729))) >= 0) {
                        C0013.f2 = 7;
                        iM643 = C0014.m221("ۥ۠۟");
                    } else {
                        iM643 = C0013.m152("ۤۨ");
                    }
                    break;
                case 1751780:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 68;
                        str2 = "ۣ۟";
                        layoutParamsM225 = layoutParams;
                    } else {
                        str2 = "ۦۢۤ";
                        layoutParamsM225 = layoutParams;
                    }
                    layoutParams = layoutParamsM225;
                    iM643 = C0017.m657(str2);
                    break;
                case 1752460:
                case 1755491:
                    if ((C0015.f6 ^ (C0015.f6 / (-8262))) >= 0) {
                    }
                    break;
                case 1752484:
                    C0013.m144(C0014.m250(this), layoutParams);
                    C0016.m644(C0014.m250(this));
                    str2 = "ۥۨ۠";
                    layoutParamsM225 = layoutParams;
                    layoutParams = layoutParamsM225;
                    iM643 = C0017.m657(str2);
                    break;
                case 1752733:
                    return;
                case 1753415:
                    if (C0017.f10 > 0) {
                        str = "ۢۦ۟";
                        i = iM4610;
                        iM643 = C0015.m552(str);
                        i4 = i;
                    } else {
                        i4 = iM4610;
                        iM643 = C0013.m152("ۤۨ");
                    }
                    break;
                case 1753422:
                    this.f3003O_0061 = new TextView(this);
                    iM643 = (C0017.f10 % C0016.f9) + 1753133;
                    break;
                case 1753512:
                    int iM238 = C0014.m238((Integer) m460(C0014.m239(m359(), 468, 7, 2042), C0016.m621(C0013.m150(C0013.m177()))));
                    if (C0016.m649() >= 0) {
                        C0017.m696();
                        i2 = iM238;
                        iM643 = C0016.m643("ۥۨ۠");
                    } else {
                        i2 = iM238;
                        iM643 = C0015.f6 + C0014.f3 + 1747867;
                    }
                    break;
                case 1753542:
                    iM643 = (C0014.f3 - C0017.f10) ^ (-1748516);
                    i4 = i3;
                    break;
                case 1753696:
                    if ((C0014.f3 ^ (C0013.f2 % (-6842))) >= 0) {
                        C0013.f2 = 76;
                        iM643 = C0013.m152("۟ۡۡ");
                    } else {
                        str = "ۥ۟ۦ";
                        i = i4;
                        iM643 = C0015.m552(str);
                        i4 = i;
                    }
                    break;
                case 1754468:
                    if (C0017.m712(this)) {
                        if (C0015.f6 >= 0) {
                            C0015.m553();
                            iM643 = C0014.m221("ۥ۟ۤ");
                        } else {
                            str4 = "ۤۡۢ";
                            iM643 = C0016.m643(str4);
                        }
                    } else if (C0013.f2 >= 0) {
                        str3 = "ۨ۟ۤ";
                        iM643 = C0017.m657(str3);
                    } else {
                        iM643 = (C0017.f10 - C0013.f2) ^ 1754847;
                    }
                    break;
                case 1754596:
                case 1755468:
                    if ((C0016.f9 | (C0017.f10 * 6092)) <= 0) {
                        C0014.f3 = 93;
                        str = "ۣۤ۠";
                        i = i4;
                        iM643 = C0015.m552(str);
                        i4 = i;
                    } else {
                        iM643 = (C0016.f9 * C0013.f2) ^ (-1578472);
                    }
                    break;
                case 1755341:
                    iM643 = (C0016.f9 | C0014.f3) + 1754664;
                    break;
                case 1755587:
                    layoutParams.width = (int) C0016.m628(C0016.m617(C0016.m560(this)), C0016.m627(m359(), 523, 42, 3118));
                    str2 = "ۥ۠۟";
                    layoutParamsM225 = layoutParams;
                    layoutParams = layoutParamsM225;
                    iM643 = C0017.m657(str2);
                    break;
                case 1755619:
                    zM210 = C0014.m210(C0013.m177());
                    layoutParamsM225 = C0014.m225(C0014.m250(this));
                    str2 = "۟ۤ۟";
                    layoutParams = layoutParamsM225;
                    iM643 = C0017.m657(str2);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x040c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0127  */
    /* JADX WARN: Code duplicated, block: B:42:0x012e  */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0267  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0019. Please report as an issue. */
    public final void O_0030(ArrayList arrayList, int i, p_0033.O_0009 o_0009) {
        String str;
        String str2;
        String str3;
        StringBuilder sb;
        String str4;
        String str5;
        int i2;
        StringBuilder sbM416;
        p_0033.O_0003 o_0003;
        String strM627;
        String str6;
        int iM402;
        String str7;
        O_0026 o_0026M205;
        String str8;
        String strM398;
        Object obj;
        int i3;
        Object obj2;
        int i4;
        O_0026 o_0026 = null;
        int i5 = 0;
        String str9 = null;
        p_0033.O_0003 o_00032 = null;
        String str10 = null;
        StringBuilder sb2 = null;
        String strM231 = null;
        String str11 = null;
        int iM284 = 0;
        StringBuilder sb3 = null;
        String str12 = null;
        String str13 = null;
        O_0008 o_0008 = null;
        int iM152 = C0013.m152("ۧ۠۠");
        while (true) {
            switch (iM152) {
                case 56289:
                    C0014.m186(o_0008, C0016.m619(o_0008, 48, i5, 0, arrayList));
                    if (C0017.f10 + (C0013.f2 * 6730) >= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۤۥۣ");
                    } else {
                        str7 = "ۢۥۢ";
                        iM152 = C0016.m643(str7);
                    }
                    break;
                case 56292:
                    strM231 = C0014.m231(sb2);
                    if (C0017.m696() <= 0) {
                        str7 = "ۥۦۦ";
                        iM152 = C0016.m643(str7);
                    } else {
                        iM152 = (C0016.f9 / C0013.f2) ^ (-1752551);
                    }
                    break;
                case 56296:
                    iM402 = i5;
                    if (C0014.f3 - (C0013.f2 / (-7834)) <= 0) {
                        obj2 = "ۥۦۦ";
                        i4 = iM402;
                        i5 = i4;
                        iM152 = C0016.m643(obj2);
                    } else {
                        obj = "ۤۥۤ";
                        i3 = iM402;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 56327:
                    if (C0016.f9 / (C0015.f6 ^ 6683) != 0) {
                        C0014.f3 = 98;
                        iM152 = C0014.m221("۠۟ۤ");
                    } else {
                        str4 = "ۣ۟۠";
                        sb = sb3;
                        sb3 = sb;
                        iM152 = C0014.m221(str4);
                    }
                    break;
                case 56417:
                    C0013.m182(o_0026);
                    if (C0017.f10 / (C0013.f2 + 8173) == 0) {
                        obj = "ۥ۟ۢ";
                        i3 = i5;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    } else {
                        str4 = "ۣۤۢ";
                        sb = sb3;
                        sb3 = sb;
                        iM152 = C0014.m221(str4);
                    }
                    break;
                case 56479:
                    C0017.m716(sb2, m333(o_00032));
                    C0017.m716(sb2, str10);
                    C0017.m716(sb2, m295(o_00032));
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 58;
                        iM152 = C0014.m221("ۦ۠ۤ");
                    } else {
                        iM152 = C0014.m221("ۣ۟");
                    }
                    break;
                case 1746724:
                    C0017.m716(sb3, str13);
                    strM398 = m398(sb3, m314(o_0009), str11);
                    if (iM284 == -1) {
                        str12 = strM398;
                        if (C0015.f6 >= 0) {
                            iM152 = C0014.m221("ۥۥ");
                        } else {
                            obj = "ۢۥۢ";
                            i3 = i5;
                            i5 = i3;
                            iM152 = C0013.m152(obj);
                        }
                    } else {
                        str8 = "ۣۢۤ";
                        str12 = strM398;
                        iM152 = C0017.m657(str8);
                    }
                    break;
                case 1746751:
                    if (C0017.f10 * C0015.f6 * 8840 >= 0) {
                        C0013.m114();
                        obj2 = "ۨۧۥ";
                        i4 = i5;
                    } else {
                        obj2 = "ۤۥ۟";
                        i4 = i5;
                    }
                    i5 = i4;
                    iM152 = C0016.m643(obj2);
                    break;
                case 1747653:
                    iM152 = (C0015.f6 - C0014.f3) + 1755745;
                    break;
                case 1747687:
                    if (!C0014.m254(arrayList)) {
                        if (C0013.m170() != 6) {
                            if (C0017.f10 * C0015.f6 * 8840 >= 0) {
                                C0013.m114();
                                obj2 = "ۨۧۥ";
                                i4 = i5;
                            } else {
                                obj2 = "ۤۥ۟";
                                i4 = i5;
                            }
                            i5 = i4;
                            iM152 = C0016.m643(obj2);
                        } else {
                            o_0026M205 = C0014.m205(C0013.m142());
                            o_0026 = o_0026M205;
                            iM152 = C0016.m643("ۣۤ");
                        }
                    } else if (C0015.f6 >= 0) {
                        iM152 = C0014.m221("ۥۥ");
                    } else {
                        obj = "ۢۥۢ";
                        i3 = i5;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 1747743:
                    o_0003 = (p_0033.O_0003) C0017.m665(arrayList, i5);
                    o_0009.f949O_0014 = m295(o_0003);
                    strM627 = C0016.m627(m359(), 566, 1, 1745);
                    if (C0013.f2 < 0) {
                        str6 = "ۡۢۥ";
                        o_00032 = o_0003;
                        str10 = strM627;
                        iM152 = C0015.m552(str6);
                    } else {
                        sbM416 = sb2;
                        iM152 = C0016.m643("ۥۤ");
                        o_00032 = o_0003;
                        str10 = strM627;
                        sb2 = sbM416;
                    }
                    break;
                case 1747866:
                    if ((C0014.f3 ^ (C0017.f10 ^ 6427)) <= 0) {
                        C0016.f9 = 95;
                        iM152 = C0014.m221("ۣ۟");
                    } else {
                        iM152 = C0016.m643("ۦۣ۟");
                    }
                    break;
                case 1747901:
                    iM284 = m284(o_0009);
                    sb = new StringBuilder();
                    C0013.m119(sb, m373(o_0009));
                    if (C0013.f2 - (C0016.f9 | (-7129)) > 0) {
                        str4 = "۟۠ۥ";
                        sb3 = sb;
                        iM152 = C0014.m221(str4);
                    } else {
                        C0015.m553();
                        str5 = "۠ۦ۠";
                        sb3 = sb;
                        i2 = i5;
                        i5 = i2;
                        iM152 = C0016.m643(str5);
                    }
                    break;
                case 1747905:
                case 1747936:
                case 1749787:
                case 1750532:
                case 1752555:
                case 1753538:
                    if (C0015.f6 >= 0) {
                        iM152 = C0014.m221("ۥۥ");
                    } else {
                        obj = "ۢۥۢ";
                        i3 = i5;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 1748706:
                    str8 = "۠ۧۤ";
                    strM398 = str12;
                    str12 = strM398;
                    iM152 = C0017.m657(str8);
                    break;
                case 1748708:
                    sbM416 = m416(i5, str13, str10);
                    C0017.m716(sbM416, m358(o_00032));
                    C0017.m716(sbM416, C0016.m627(m359(), 567, 1, 1332));
                    if ((C0013.f2 ^ (C0016.f9 / 8534)) >= 0) {
                        C0016.m649();
                        sb2 = sbM416;
                        iM152 = C0016.m643("ۥۣۢ");
                    } else {
                        o_0003 = o_00032;
                        strM627 = str10;
                        iM152 = C0016.m643("ۥۤ");
                        o_00032 = o_0003;
                        str10 = strM627;
                        sb2 = sbM416;
                    }
                    break;
                case 1748741:
                    final int iM284Final = iM284;
                    C0013.m145(this, new Runnable() { // from class: O_0060.O_0002
                        @Override // java.lang.Runnable
                        public final void run() {
                            LivePlayActivity.f2958O_0069.f3094O_0038.notifyItemChanged(iM284Final, 0);
                        }
                    });
                    iM152 = (C0017.f10 ^ C0013.f2) + 1750404;
                    break;
                case 1749608:
                    o_0009.f948O_0012 = arrayList;
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM152 = C0014.m221("ۣۢۨ");
                    } else {
                        iM152 = (C0017.f10 / C0013.f2) ^ (-1751684);
                    }
                    break;
                case 1749703:
                    iM152 = C0013.m114() <= 0 ? C0017.m657("ۣۢۤ") : (C0016.f9 / C0013.f2) + 1747906;
                    break;
                case 1749759:
                    return;
                case 1750537:
                    iM152 = (C0016.f9 * C0016.f9) ^ 1593540;
                    break;
                case 1750629:
                    HashSet hashSetM595 = C0016.m595();
                    if (!C0016.m586(hashSetM595, str12)) {
                        C0014.m237(hashSetM595, str12);
                        if ((C0015.f6 | (C0014.f3 - 4680)) < 0) {
                            str7 = "ۣۡۧ";
                            iM152 = C0016.m643(str7);
                        } else {
                            C0015.f6 = 90;
                            o_0026M205 = o_0026;
                            o_0026 = o_0026M205;
                            iM152 = C0016.m643("ۣۤ");
                        }
                    } else if (C0015.f6 >= 0) {
                        iM152 = C0014.m221("ۥۥ");
                    } else {
                        obj = "ۢۥۢ";
                        i3 = i5;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 1751619:
                    if (i == 3) {
                        if (C0016.m649() >= 0) {
                            C0015.m553();
                            str8 = "ۡ۟ۥ";
                            strM398 = str12;
                        } else {
                            str8 = "ۢ۠ۦ";
                            strM398 = str12;
                        }
                        str12 = strM398;
                        iM152 = C0017.m657(str8);
                    } else if (C0015.f6 / (C0013.f2 ^ 3402) != 0) {
                        C0015.m553();
                        iM152 = C0017.m657("۟ۡۡ");
                    } else {
                        iM152 = (C0014.f3 | C0013.f2) ^ (-56720);
                    }
                    break;
                case 1751655:
                    str8 = "۠۠ۧ";
                    strM398 = str12;
                    str12 = strM398;
                    iM152 = C0017.m657(str8);
                    break;
                case 1751678:
                    C0013.m145(this, new p_0007.O_0003(arrayList, 1));
                    iM152 = (C0015.f6 ^ (C0017.f10 / 2106)) >= 0 ? C0017.m657("ۥۨۧ") : C0015.f6 + C0014.f3 + 1748078;
                    break;
                case 1751682:
                    if (C0015.f6 + (C0013.f2 % 5290) >= 0) {
                        C0016.m649();
                        str3 = "۠ۨۨ";
                    } else {
                        str3 = "ۥۢۨ";
                    }
                    iM152 = C0015.m552(str3);
                    break;
                case 1751713:
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        str8 = "ۡ۟ۥ";
                        strM398 = str12;
                    } else {
                        str8 = "ۢ۠ۦ";
                        strM398 = str12;
                    }
                    str12 = strM398;
                    iM152 = C0017.m657(str8);
                    break;
                case 1752456:
                    o_0026.f1157O_0006 = m402(arrayList);
                    iM152 = C0013.f2 + C0015.f6 + 1752847;
                    break;
                case 1752550:
                    if (C0013.f2 < 0) {
                        str3 = "۠ۧۤ";
                        str11 = strM231;
                        iM152 = C0015.m552(str3);
                    } else {
                        C0013.f2 = 75;
                        str = "ۧ۠۠";
                        str2 = strM231;
                        str11 = str2;
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1752677:
                    O_0008 o_0008M671 = C0017.m671(this);
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 99;
                        o_0008 = o_0008M671;
                        iM152 = C0014.m221("۠۠ۧ");
                    } else {
                        o_0008 = o_0008M671;
                        iM152 = (C0013.f2 | C0017.f10) + 56426;
                    }
                    break;
                case 1752740:
                    C0013.m182(C0014.m205(C0013.m142()));
                    iM402 = m402(arrayList);
                    if (i == 0) {
                        str5 = "ۨۧ۠";
                        i2 = iM402;
                        i5 = i2;
                        iM152 = C0016.m643(str5);
                    } else if (C0014.f3 - (C0013.f2 / (-7834)) <= 0) {
                        obj2 = "ۥۦۦ";
                        i4 = iM402;
                        i5 = i4;
                        iM152 = C0016.m643(obj2);
                    } else {
                        obj = "ۤۥۤ";
                        i3 = iM402;
                        i5 = i3;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 1753446:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 6;
                        str6 = "ۨۧۧ";
                        o_0003 = o_00032;
                        strM627 = str10;
                        o_00032 = o_0003;
                        str10 = strM627;
                        iM152 = C0015.m552(str6);
                    } else {
                        iM152 = C0017.f10 + C0015.f6 + 1755451;
                    }
                    break;
                case 1753450:
                    iM152 = C0016.m643("ۥۨۧ");
                    break;
                case 1753511:
                    if (i5 != -1) {
                        if (C0013.m98(arrayList) > i5) {
                            str = "۠ۢۡ";
                            str2 = str9;
                            str11 = str2;
                            iM152 = C0013.m152(str);
                        } else {
                            str11 = str9;
                        }
                        break;
                    }
                    str8 = "۠ۧۤ";
                    strM398 = str12;
                    str12 = strM398;
                    iM152 = C0017.m657(str8);
                    break;
                case 1754407:
                    if (i != 0) {
                        if (i == 1) {
                            str8 = "۠۠ۧ";
                            strM398 = str12;
                            str12 = strM398;
                            iM152 = C0017.m657(str8);
                            break;
                        } else if (i != 2) {
                            str4 = "ۣۤۢ";
                            sb = sb3;
                            sb3 = sb;
                            iM152 = C0014.m221(str4);
                            break;
                        }
                    }
                    iM152 = C0016.m643("ۥۨۧ");
                    break;
                case 1755497:
                    String strM697 = C0017.m697(m359(), 565, 1, 1367);
                    String strM412 = m412(i5, strM697);
                    str13 = strM697;
                    str9 = strM412;
                    str11 = strM412;
                    iM152 = 1753904 + (C0014.f3 | C0013.f2);
                    break;
                case 1755585:
                    if (C0014.m254(arrayList)) {
                        if (C0013.f2 >= 0) {
                            C0013.m114();
                            iM152 = C0013.m152("ۤۦۣ");
                        } else {
                            iM152 = (C0016.f9 - C0013.f2) + 1749701;
                        }
                    } else if (C0013.f2 >= 0) {
                        C0015.f6 = 6;
                        str6 = "ۨۧۧ";
                        o_0003 = o_00032;
                        strM627 = str10;
                        o_00032 = o_0003;
                        str10 = strM627;
                        iM152 = C0015.m552(str6);
                    } else {
                        iM152 = C0017.f10 + C0015.f6 + 1755451;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:382:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x07f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x0900 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x08f6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0042. Please report as an issue. */
    public final void O_0038(String str) {
        String str2;
        Map map;
        String str3;
        Integer numM621;
        String str4;
        String strM697;
        String str5;
        O_0018 o_0018M177;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str6;
        Object obj;
        String strM427;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        O_0018 o_0018M178;
        HashMap map2;
        Iterator itM169;
        String str12;
        JSONObject jSONObject3;
        String str13;
        String str14;
        String str15;
        O_0005 o_0005M422;
        String str16;
        String str17;
        String str18;
        HashMap map3;
        O_0005 o_0005 = null;
        O_0018 o_0018 = null;
        String strM171 = null;
        Map map4 = null;
        String strM316 = null;
        String strM400 = null;
        String str19 = null;
        HashMap map5 = null;
        JSONObject jSONObject4 = null;
        Iterator it = null;
        String str20 = null;
        Map map6 = null;
        JSONException jSONException = null;
        Map map7 = null;
        Map map8 = null;
        Map map9 = null;
        String str21 = null;
        String str22 = null;
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        String str23 = null;
        O_0018 o_00182 = null;
        HashMap map10 = null;
        HashMap map11 = null;
        boolean z = false;
        JSONObject jSONObject5 = null;
        String strM698 = null;
        Integer num = null;
        JSONObject jSONObject6 = null;
        JSONObject jSONObject7 = null;
        JSONException jSONException2 = null;
        int iM221 = C0014.m221("۠ۨۨ");
        VideoView videoView = null;
        HashMap map12 = null;
        String str24 = null;
        while (true) {
            switch (iM221) {
                case 56296:
                    try {
                        map3 = new HashMap();
                        str18 = "۠۠";
                        map5 = map3;
                        iM221 = C0014.m221(str18);
                    } catch (Exception e) {
                        if ((C0013.f2 | (C0016.f9 + 3204)) >= 0) {
                            C0016.f9 = 49;
                            
                            map6 = map4;
                            iM221 = C0014.m221("ۣۦۨ");
                        } else {
                            e = e;
                            map6 = map4;
                            iM221 = C0015.m552("ۢۧ۠");
                        }
                    }
                    break;
                case 56320:
                    try { jSONObject = new JSONObject(str19); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    jSONObject2 = jSONObject6;
                    str15 = "ۧۥۨ";
                    jSONObject4 = jSONObject;
                    jSONObject6 = jSONObject2;
                    iM221 = C0017.m657(str15);
                    break;
                case 56479:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 20;
                        str7 = "ۥۤ";
                        strM427 = str21;
                        str22 = str21;
                        str21 = strM427;
                        iM221 = C0014.m221(str7);
                    } else {
                        str22 = str21;
                        iM221 = (C0015.f6 / C0013.f2) + 1748641;
                    }
                    break;
                case 56575:
                    C0016.m589(map12, C0014.m239(m359(), 610, 11, 1380), str);
                    iM221 = (C0014.f3 | (C0017.f10 % 4614)) <= 0 ? C0015.m552("۠ۨۨ") : C0015.m552("ۥۤۡ");
                    break;
                case 1746750:
                    iM221 = (C0014.f3 ^ C0016.f9) + 1749664;
                    break;
                case 1746811:
                    o_0018M177 = C0013.m177();
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        obj = "ۨۧ";
                        o_0018 = o_0018M177;
                        iM221 = C0014.m221(obj);
                    } else {
                        o_0018 = o_0018M177;
                        iM221 = (C0014.f3 - C0017.f10) + 1747103;
                    }
                    break;
                case 1746843:
                    if (C0014.f3 / (C0014.f3 * 2670) != 0) {
                        C0015.f6 = 52;
                        iM221 = C0017.m657("ۦۥۨ");
                    } else {
                        str4 = "۠ۡۥ";
                        strM697 = str23;
                        str23 = strM697;
                        iM221 = C0015.m552(str4);
                    }
                    break;
                case 1746845:
                    strM171 = C0013.m171(m359(), 568, 19, 911);
                    iM221 = (C0016.f9 | C0015.f6) ^ (-1755917);
                    break;
                case 1746846:
                    C0016.m589(map5, str20, C0014.m201(jSONObject4, str20));
                    if (C0017.f10 / (C0017.f10 * (-4845)) != 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۡۢۡ");
                    } else {
                        numM621 = num;
                        num = numM621;
                        iM221 = C0017.m657("ۣۣۨ");
                    }
                    break;
                case 1746904:
                case 1750751:
                    iM221 = C0017.f10 / (C0015.f6 ^ (-3968)) != 0 ? C0015.m552("ۦۣ۠") : (C0016.f9 * C0014.f3) + 1499924;
                    break;
                case 1747685:
                    if (C0016.f9 * (C0017.f10 + 7012) <= 0) {
                        str2 = "ۥۧۥ";
                        map = map9;
                        map9 = map;
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = (C0014.f3 - C0016.f9) ^ 56441;
                    }
                    break;
                case 1747710:
                    numM621 = C0016.m621(C0013.m183(C0013.m177()));
                    if (C0013.f2 / (C0013.f2 | 4838) > 0) {
                        str8 = "ۦ۟ۡ";
                        num = numM621;
                        iM221 = C0017.m657(str8);
                    } else {
                        num = numM621;
                        iM221 = C0017.m657("ۣۣۨ");
                    }
                    break;
                case 1747715:
                    C0013.m182(C0013.m177());
                    if (C0017.f10 % (C0017.f10 | 5851) <= 0) {
                        C0017.f10 = 12;
                        iM221 = C0016.m643("ۡۥۤ");
                    } else {
                        iM221 = (C0016.f9 + C0017.f10) ^ 1749644;
                    }
                    break;
                case 1747716:
                case 1754468:
                    iM221 = C0015.f6 - (C0016.f9 + (-6046)) <= 0 ? C0014.m221("ۣۥۨ") : (C0016.f9 + C0013.f2) ^ 1748626;
                    break;
                case 1747744:
                    C0016.m597(jSONException2);
                    if (C0014.f3 - (C0013.f2 / 4613) <= 0) {
                        C0013.f2 = 57;
                        iM221 = C0014.m221("ۡۤۥ");
                    } else {
                        str3 = "ۥ۟ۡ";
                        iM221 = C0017.m657(str3);
                    }
                    break;
                case 1747781:
                    if (C0014.f3 > 0) {
                        str13 = "ۣۡۡ";
                        iM221 = C0017.m657(str13);
                    } else {
                        C0016.f9 = 84;
                        iM221 = C0014.m221("ۤ۠۠");
                    }
                    break;
                case 1747805:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۥۣۥ");
                    } else {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1747542);
                    }
                    break;
                case 1747897:
                    strM316 = m316(o_0005);
                    iM221 = (C0013.f2 % C0014.f3) + 1752852;
                    break;
                case 1747930:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        str18 = "ۤۦۨ";
                        map3 = map5;
                        map5 = map3;
                        iM221 = C0014.m221(str18);
                    } else {
                        iM221 = C0016.m643("ۢۤۥ");
                    }
                    break;
                case 1747936:
                    o_0005M422 = m422(C0014.m260(C0013.m142()));
                    if (o_0005M422 == null) {
                        o_0005 = o_0005M422;
                        iM221 = (C0014.f3 % C0015.f6) ^ 1750130;
                    } else if (C0013.f2 >= 0) {
                        C0017.m696();
                        str13 = "ۤۧۦ";
                        o_0005 = o_0005M422;
                        iM221 = C0017.m657(str13);
                    } else {
                        o_0005 = o_0005M422;
                        iM221 = (C0017.f10 * C0014.f3) + 1287445;
                    }
                    break;
                case 1748642:
                    m477(new p_0007.O_0012(this, 3, str, o_0005));
                    VideoView videoViewM101 = C0013.m101(this);
                    String strM300 = m300(C0014.m260(C0013.m142()));
                    O_0005 o_0005M423 = m422(C0014.m260(C0013.m142()));
                    if (C0014.f3 / (C0015.f6 ^ (-8206)) != 0) {
                        C0013.m114();
                        iM221 = C0017.m657("۟ۤ۠");
                        videoView = videoViewM101;
                        str24 = strM300;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005M423;
                    } else {
                        iM221 = (C0014.f3 * C0014.f3) + 1437660;
                        videoView = videoViewM101;
                        str24 = strM300;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005M423;
                    }
                    break;
                case 1748677:
                    o_0018M178 = C0013.m177();
                    map2 = new HashMap();
                    str11 = "ۥۡ۟";
                    o_00182 = o_0018M178;
                    map10 = map2;
                    iM221 = C0014.m221(str11);
                    break;
                case 1748704:
                case 1751774:
                    str2 = "ۣۧۤ";
                    map = map9;
                    map9 = map;
                    iM221 = C0013.m152(str2);
                    break;
                case 1748708:
                case 1750593:
                    return;
                case 1748709:
                    o_0005M422 = o_0005;
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        str13 = "ۤۧۦ";
                        o_0005 = o_0005M422;
                        iM221 = C0017.m657(str13);
                    } else {
                        o_0005 = o_0005M422;
                        iM221 = (C0017.f10 * C0014.f3) + 1287445;
                    }
                    break;
                case 1748764:
                    Map map13 = (Map) m460(strM171, null);
                    if (C0014.f3 % (C0017.f10 + 5537) <= 0) {
                        C0014.m223();
                        map4 = map13;
                        iM221 = C0013.m152("ۥ۟ۤ");
                    } else {
                        map4 = map13;
                        iM221 = (C0017.f10 | C0013.f2) + 1748034;
                    }
                    break;
                case 1748770:
                    try {
                        C0016.m589(map11, str24, jSONObject7);
                        if (C0015.f6 / (C0016.f9 - 8894) != 0) {
                            C0013.m114();
                            iM221 = C0017.m657("ۢۤۥ");
                        } else {
                            str15 = "۠ۡۤ";
                            iM221 = C0017.m657(str15);
                        }
                    } catch (Exception e2) {
                        if (C0015.m553() >= 0) {
                            
                            iM221 = C0014.m221("ۧۤۤ");
                        } else {
                            e2 = e2;
                            iM221 = (C0013.f2 / C0016.f9) + 1753543;
                        }
                    }
                    break;
                case 1748795:
                    if ((C0013.f2 | C0016.f9 | (-3047)) >= 0) {
                        iM221 = C0016.m643("ۡۡۢ");
                    } else {
                        str8 = "۠ۧ۠";
                        iM221 = C0017.m657(str8);
                    }
                    break;
                case 1748800:
                    if ((C0017.f10 ^ (C0014.f3 ^ (-8673))) < 0) {
                        str2 = "ۣۣۨ";
                        map = map9;
                        map9 = map;
                        iM221 = C0013.m152(str2);
                    } else {
                        str6 = "ۤ۠ۦ";
                        iM221 = C0014.m221(str6);
                    }
                    break;
                case 1748803:
                    try {
                        if (C0013.m157(it)) {
                            str14 = "ۣ۟ۤ";
                            str20 = (String) C0014.m218(it);
                            iM221 = C0015.m552(str14);
                        } else if (C0017.m696() <= 0) {
                            C0016.m649();
                            str18 = "ۤۦۨ";
                            map3 = map5;
                            map5 = map3;
                            iM221 = C0014.m221(str18);
                        } else {
                            iM221 = C0016.m643("ۢۤۥ");
                        }
                        break;
                    } catch (Exception e3) {
                        if (C0014.f3 - (C0013.f2 % (-7071)) <= 0) {
                            C0013.f2 = 47;
                            
                            map6 = map5;
                            iM221 = C0014.m221("ۡۧۨ");
                        } else {
                            e3 = e3;
                            map6 = map5;
                            iM221 = (C0013.f2 | C0013.f2) + 1754002;
                        }
                    }
                    break;
                case 1748866:
                case 1750569:
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        str16 = "ۡۨ۟";
                        iM221 = C0017.m657(str16);
                    } else {
                        iM221 = (C0015.f6 - C0014.f3) + 1755719;
                    }
                    break;
                case 1748894:
                    boolean zM187 = C0014.m187(C0013.m177());
                    jSONObject5 = new JSONObject();
                    z = zM187;
                    iM221 = 1751419 ^ (C0014.f3 | C0016.f9);
                    break;
                case 1749572:
                case 1750595:
                    if (C0015.f6 % (C0013.f2 + 3902) < 0) {
                        str10 = "ۥ۟ۡ";
                        iM221 = C0015.m552(str10);
                    } else {
                        C0014.f3 = 8;
                        str11 = "ۣ۟ۢ";
                        o_0018M178 = o_00182;
                        map2 = map10;
                        o_00182 = o_0018M178;
                        map10 = map2;
                        iM221 = C0014.m221(str11);
                    }
                    break;
                case 1749668:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۥۦۧ");
                    } else {
                        iM221 = C0016.m643("ۣ۟۟");
                    }
                    break;
                case 1749731:
                    map8 = map7;
                    iM221 = C0014.f3 + C0016.f9 + 1751577;
                    break;
                case 1749732:
                    if (z) {
                        jSONObject7 = jSONObject5;
                        iM221 = (C0015.f6 % C0014.f3) ^ (-1753368);
                    } else if (C0017.f10 / (C0015.f6 ^ (-3968)) != 0) {
                    }
                    break;
                case 1749760:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        str19 = strM400;
                    } else {
                        str19 = strM400;
                        iM221 = (C0014.f3 - C0017.f10) + 1754639;
                    }
                    break;
                case 1749819:
                case 1753608:
                case 1754535:
                    if (C0013.f2 * (C0014.f3 ^ 2405) >= 0) {
                        C0016.f9 = 13;
                        str14 = "ۥۣۤ";
                        iM221 = C0015.m552(str14);
                    } else {
                        iM221 = (C0016.f9 | C0015.f6) + 1751119;
                    }
                    break;
                case 1749850:
                    if (C0013.f2 / (C0015.f6 % 9086) != 0) {
                        str8 = "ۡۨ";
                        iM221 = C0017.m657(str8);
                    } else {
                        iM221 = (C0013.f2 + C0014.f3) ^ 1746898;
                    }
                    break;
                case 1750599:
                    this.f3016O_0063 = map9;
                    String strM297 = m297(o_0005);
                    if (strM297 == null) {
                        iM221 = (C0015.f6 / C0017.f10) + 1752485;
                    } else if (C0013.f2 < 0) {
                        obj = "۟ۤ۠";
                        str22 = strM297;
                        iM221 = C0014.m221(obj);
                    } else {
                        C0013.m114();
                        itM169 = it;
                        str22 = strM297;
                        it = itM169;
                        iM221 = C0013.m152("ۣۧۤ");
                    }
                    break;
                case 1750602:
                    C0016.m597(jSONException);
                    if (C0017.m696() > 0) {
                        str5 = "ۦۣۢ";
                        iM221 = C0013.m152(str5);
                    } else {
                        C0014.f3 = 15;
                        str17 = "ۥۣۤ";
                        iM221 = C0013.m152(str17);
                    }
                    break;
                case 1750627:
                    m370(str23, map11);
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۣۦۢ");
                    } else {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1749622);
                    }
                    break;
                case 1750718:
                    iM221 = (C0015.f6 / C0017.f10) + 1752485;
                    break;
                case 1750757:
                    m342(videoView, jSONObject7, str, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, z);
                    iM221 = C0013.m114() <= 0 ? C0014.m221("ۨۦۦ") : (C0017.f10 ^ C0017.f10) + 1747781;
                    break;
                case 1750784:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 10;
                        map7 = map5;
                        iM221 = C0017.m657("ۨۢۢ");
                    } else {
                        map7 = map5;
                        iM221 = C0013.m152("ۡۥۧ");
                    }
                    break;
                case 1750814:
                    if (C0013.f2 - (C0016.f9 + 7395) >= 0) {
                        C0017.f10 = 56;
                        iM221 = C0013.m152("۠ۨۢ");
                    } else {
                        iM221 = C0015.m552("ۤۨۢ");
                    }
                    break;
                case 1750815:
                    strM400 = m400(o_0005);
                    str7 = "ۢۥۣ";
                    strM427 = str21;
                    str21 = strM427;
                    iM221 = C0014.m221(str7);
                    break;
                case 1751524:
                    if (str19 == null) {
                        iM221 = (C0016.f9 - C0017.f10) ^ (-1750846);
                    } else if ((C0016.f9 ^ (C0014.f3 / (-7270))) <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("۠ۢۢ");
                    } else {
                        str16 = "۟ۧ";
                        iM221 = C0017.m657(str16);
                    }
                    break;
                case 1751744:
                    strM698 = C0017.m697(m359(), 600, 2, 1209);
                    iM221 = (C0013.f2 ^ C0016.f9) + 1747762;
                    break;
                case 1751749:
                    if (m357()) {
                        o_0018M177 = o_0018;
                        obj = "ۨۧ";
                        o_0018 = o_0018M177;
                        iM221 = C0014.m221(obj);
                    } else if (C0016.f9 * (C0016.f9 + 4457) <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("۠ۥۧ");
                    } else {
                        str6 = "ۥۤۡ";
                        iM221 = C0014.m221(str6);
                    }
                    break;
                case 1752455:
                    m334(C0013.m101(this), str, map9);
                    m289(C0013.m101(this), m300(C0014.m260(C0013.m142())));
                    HashMap mapM468 = m468();
                    C0016.m589(mapM468, C0017.m697(m359(), TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, 4, 621), str22);
                    if (C0014.f3 * (C0017.f10 - 9248) >= 0) {
                        map12 = mapM468;
                        iM221 = C0015.m552("۠۠");
                    } else {
                        map12 = mapM468;
                        iM221 = C0017.m657("ۤۧۨ");
                    }
                    break;
                case 1752458:
                    if (strM316 == null) {
                        if (C0016.m649() >= 0) {
                            C0013.m114();
                            str12 = "ۢۦۤ";
                            jSONObject3 = jSONObject7;
                            jSONObject7 = jSONObject3;
                            iM221 = C0016.m643(str12);
                        } else {
                            iM221 = (C0013.f2 ^ C0014.f3) + 1751770;
                        }
                    } else if (C0016.f9 > 0) {
                        str9 = strM316;
                        str3 = "۟ۡ۠";
                        str19 = str9;
                        iM221 = C0017.m657(str3);
                    } else {
                        C0017.f10 = 69;
                        str19 = strM316;
                    }
                    break;
                case 1752485:
                    strM427 = m427(o_0005);
                    str7 = "ۥۤ";
                    str21 = strM427;
                    iM221 = C0014.m221(str7);
                    break;
                case 1752490:
                    strM697 = C0017.m697(m359(), 587, 13, 1223);
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 27;
                        str4 = "ۥۢ۟";
                        str23 = strM697;
                        iM221 = C0015.m552(str4);
                    } else {
                        str23 = strM697;
                        iM221 = (C0013.f2 * C0016.f9) ^ (-1574535);
                    }
                    break;
                case 1752515:
                    C0013.m182(o_00182);
                    HashMap map14 = (HashMap) m460(str23, map10);
                    if (C0016.f9 * (C0013.f2 / (-4290)) != 0) {
                        C0017.m696();
                        map11 = map14;
                        iM221 = C0015.m552("ۤۨۢ");
                    } else {
                        str17 = "ۡۨۥ";
                        map11 = map14;
                        iM221 = C0013.m152(str17);
                    }
                    break;
                case 1752518:
                case 1753543:
                    if ((C0017.f10 ^ (C0016.f9 | 5692)) <= 0) {
                        C0015.f6 = 24;
                        str5 = "ۨۨۡ";
                        iM221 = C0013.m152(str5);
                    } else {
                        iM221 = (C0015.f6 / C0015.f6) + 1747743;
                    }
                    break;
                case 1752546:
                    if (C0016.f9 * (C0016.f9 + 4457) <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("۠ۥۧ");
                    } else {
                        str6 = "ۥۤۡ";
                        iM221 = C0014.m221(str6);
                    }
                    break;
                case 1752582:
                    if (C0014.f3 * (C0013.f2 / (-7922)) != 0) {
                        C0017.f10 = 47;
                        map9 = map8;
                        iM221 = C0013.m152("ۣ۟ۤ");
                    } else {
                        str2 = "ۣۡۥ";
                        map = map8;
                        map9 = map;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1752610:
                    f2969O_0105 = false;
                    if ((C0014.f3 ^ (C0014.f3 / 9214)) <= 0) {
                        C0013.f2 = 7;
                        str9 = str19;
                        str3 = "۟ۡ۠";
                        str19 = str9;
                        iM221 = C0017.m657(str3);
                    } else {
                        iM221 = (C0014.f3 * C0017.f10) + 1286485;
                    }
                    break;
                case 1752678:
                    jSONObject7 = jSONObject6;
                    iM221 = (C0016.f9 / C0017.f10) + 1754568;
                    break;
                case 1752732:
                    iM221 = (C0016.f9 - C0017.f10) ^ (-1750846);
                    break;
                case 1753416:
                    C0017.m730(jSONObject5, strM698, C0014.m238((Integer) m460(C0014.m239(m359(), TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE, 4, 749), num)));
                    if (C0013.f2 - (C0016.f9 / 4672) < 0) {
                        str12 = "ۢۤۦ";
                        jSONObject3 = jSONObject5;
                        jSONObject7 = jSONObject3;
                        iM221 = C0016.m643(str12);
                    } else {
                        C0013.f2 = 84;
                        jSONObject7 = jSONObject5;
                        iM221 = C0016.m643("ۣ۟۟");
                    }
                    break;
                case 1753540:
                    if (C0017.m695(map11, str24)) {
                        JSONObject jSONObject8 = (JSONObject) C0017.m655(map11, str24);
                        if ((C0017.f10 ^ (C0014.f3 / 3840)) <= 0) {
                            C0014.f3 = 19;
                            jSONObject = jSONObject4;
                            jSONObject2 = jSONObject8;
                            str15 = "ۧۥۨ";
                            jSONObject4 = jSONObject;
                            jSONObject6 = jSONObject2;
                            iM221 = C0017.m657(str15);
                        } else {
                            jSONObject6 = jSONObject8;
                            iM221 = (C0015.f6 ^ C0017.f10) ^ (-1752662);
                        }
                    } else if (C0017.f10 / (C0015.f6 ^ (-3968)) != 0) {
                    }
                    break;
                case 1753541:
                    if (C0015.f6 >= 0) {
                        map7 = map6;
                        iM221 = C0013.m152("ۥۡ۟");
                    } else {
                        map7 = map6;
                        iM221 = (C0017.f10 + C0014.f3) ^ 1750923;
                    }
                    break;
                case 1753609:
                    if (C0016.m649() >= 0) {
                        str10 = "ۧ۟۠";
                        iM221 = C0015.m552(str10);
                    } else {
                        iM221 = (C0013.f2 + C0016.f9) ^ 1747920;
                    }
                    break;
                case 1754381:
                    if ((C0016.f9 ^ (C0013.f2 / 8030)) <= 0) {
                        C0015.f6 = 89;
                        map9 = map4;
                        iM221 = C0017.m657("ۣۥ۠");
                    } else {
                        map9 = map4;
                        iM221 = C0014.m221("ۤ۠۠");
                    }
                    break;
                case 1754568:
                    iM221 = C0015.f6 >= 0 ? C0014.m221("ۧۥۦ") : (C0017.f10 | C0015.f6) + 1750754;
                    break;
                case 1754570:
                    itM169 = C0013.m169(jSONObject4);
                    if (C0015.f6 * (C0013.f2 / 5861) != 0) {
                        C0014.m223();
                        it = itM169;
                        iM221 = C0014.m221("ۢ۟ۡ");
                    } else {
                        it = itM169;
                        iM221 = C0013.m152("ۣۧۤ");
                    }
                    break;
                case 1754629:
                    C0013.m182(C0017.m660(this));
                    iM221 = C0017.f10 <= 0 ? C0014.m221("ۢۨ۠") : C0014.m221("ۥ۠ۥ");
                    break;
                case 1755400:
                    try {
                        C0013.m182(o_0018);
                        str13 = "ۡۤ۟";
                        iM221 = C0017.m657(str13);
                    } catch (Exception e4) {
                        map6 = null;
                        if (C0014.f3 / (C0017.f10 + 2919) != 0) {
                            C0013.m114();
                            
                            iM221 = C0013.m152("ۣۡۨ");
                        } else {
                            e4 = e4;
                            iM221 = (C0016.f9 * C0015.f6) + 2097085;
                        }
                    }
                    break;
                case 1755432:
                    str13 = "ۣ۠ۨ";
                    iM221 = C0017.m657(str13);
                    break;
                case 1755560:
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                        str12 = "ۢۦۤ";
                        jSONObject3 = jSONObject7;
                        jSONObject7 = jSONObject3;
                        iM221 = C0016.m643(str12);
                    } else {
                        iM221 = (C0013.f2 ^ C0014.f3) + 1751770;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x006b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O_0041() {
        p_0033.O_0009 o_0009M260;
        String str;
        String str2;
        TextView textViewM576;
        Boolean boolM577;
        String str3;
        String str4;
        String str5;
        int iM552 = C0015.m552("ۣ۠ۧ");
        p_0033.O_0009 o_0009 = null;
        Boolean bool = null;
        TextView textView = null;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            switch (iM552) {
                case 56358:
                    if (C0013.m125((Boolean) m460(C0013.m171(m359(), 621, 4, 1371), bool))) {
                        if (C0016.f9 <= 0) {
                            C0016.f9 = 89;
                            iM552 = C0013.m152("ۣۥۥ");
                        } else {
                            iM552 = (C0013.f2 - C0017.f10) + 1754819;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        str3 = "ۥۢۨ";
                        boolM577 = bool;
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        iM552 = (C0017.f10 + C0014.f3) ^ 1752206;
                    }
                    break;
                case 56413:
                    iM552 = (C0014.f3 ^ C0014.f3) + 1749664;
                    i2 = i;
                    break;
                case 56508:
                    if ((C0015.f6 | (C0016.f9 / 7227)) >= 0) {
                        C0014.f3 = 88;
                        str5 = "ۦۤ۟";
                        iM552 = C0016.m643(str5);
                    } else {
                        iM552 = (C0016.f9 * C0017.f10) + 1389702;
                    }
                    break;
                case 1746755:
                    C0013.m131(C0016.m576(this), C0014.m214());
                    iM552 = (C0013.f2 / C0014.f3) + 1746789;
                    break;
                case 1746789:
                    return;
                case 1746911:
                    if (m404(o_0009)) {
                        str5 = "ۢۨۢ";
                        iM552 = C0016.m643(str5);
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        str3 = "ۥۢۨ";
                        boolM577 = bool;
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        iM552 = (C0017.f10 + C0014.f3) ^ 1752206;
                    }
                    break;
                case 1746940:
                case 1750595:
                    str5 = "ۢۢ۠";
                    iM552 = C0016.m643(str5);
                    break;
                case 1747688:
                    if ((C0016.f9 ^ (C0014.f3 % (-2642))) <= 0) {
                        C0013.m114();
                        iM552 = C0015.m552("۠۠ۨ");
                        i2 = 0;
                    } else {
                        iM552 = (C0017.f10 - C0013.f2) + 1748643;
                        i2 = 0;
                    }
                    break;
                case 1747900:
                    o_0009M260 = C0014.m260(C0013.m142());
                    if ((C0015.f6 ^ (C0014.f3 | 1937)) >= 0) {
                        iM552 = C0017.m657("۟ۦۦ");
                        o_0009 = o_0009M260;
                    } else {
                        str = "ۤۧۧ";
                        o_0009 = o_0009M260;
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1748617:
                    boolM577 = bool;
                    z2 = z;
                    iM552 = C0016.m643("ۥۢ۟");
                    bool = boolM577;
                    break;
                case 1749664:
                    C0013.m107(textView, i2);
                    if (C0014.m223() <= 0) {
                        str2 = "ۤ۠ۢ";
                        textViewM576 = textView;
                        iM552 = C0014.m221(str2);
                        textView = textViewM576;
                    } else {
                        iM552 = (C0015.f6 - C0015.f6) ^ 1746755;
                    }
                    break;
                case 1749734:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        str3 = "ۥۢۨ";
                        boolM577 = bool;
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        iM552 = (C0017.f10 + C0014.f3) ^ 1752206;
                    }
                    break;
                case 1749852:
                    boolM577 = C0016.m577(C0017.m687(C0013.m177()));
                    if (C0014.f3 % (C0017.f10 ^ (-5233)) > 0) {
                        str3 = "ۡۧ";
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        C0013.m114();
                        iM552 = C0016.m643("ۥۢ۟");
                        bool = boolM577;
                    }
                    break;
                case 1749858:
                    iM552 = (C0017.f10 ^ C0013.f2) + 1751296;
                    break;
                case 1750625:
                    str5 = "ۥۥۧ";
                    z2 = false;
                    iM552 = C0016.m643(str5);
                    break;
                case 1750658:
                    if (!m357()) {
                        o_0009M260 = o_0009;
                        iM552 = C0017.m657("۟ۦۦ");
                        o_0009 = o_0009M260;
                    } else {
                        iM552 = (C0016.f9 - C0013.f2) + 1749016;
                    }
                    break;
                case 1750723:
                case 1753635:
                    iM552 = C0014.m221("ۥۥۧ");
                    break;
                case 1751525:
                    z = true;
                    if (C0017.f10 / (C0016.f9 * (-8290)) != 0) {
                        C0013.m114();
                        str = "ۥۥۧ";
                    } else {
                        str = "ۡ۟ۧ";
                    }
                    iM552 = C0016.m643(str);
                    break;
                case 1751526:
                    if (C0017.f10 / (C0014.f3 * 3255) != 0) {
                        C0015.f6 = 28;
                        iM552 = C0014.m221("ۨۥۨ");
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) ^ 1669743;
                    }
                    break;
                case 1751682:
                    if (o_0009 != null) {
                        if (C0014.f3 / (C0015.f6 - 1949) != 0) {
                            C0013.m114();
                            iM552 = C0017.m657("ۣۢ۠");
                        } else {
                            iM552 = (C0014.f3 + C0013.f2) ^ 1750571;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        str3 = "ۥۢۨ";
                        boolM577 = bool;
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        iM552 = (C0017.f10 + C0014.f3) ^ 1752206;
                    }
                    break;
                case 1751748:
                    str2 = "ۤۥۣ";
                    textViewM576 = textView;
                    iM552 = C0014.m221(str2);
                    textView = textViewM576;
                    break;
                case 1752546:
                    str4 = C0014.f3 <= 0 ? "ۡ۟ۧ" : "ۣۥۥ";
                    iM552 = C0014.m221(str4);
                    break;
                case 1752581:
                    iM552 = (C0016.f9 - C0013.f2) + 1749016;
                    break;
                case 1752584:
                    if (C0017.f10 / (C0015.f6 * 1105) != 0) {
                        C0015.m553();
                        iM552 = C0017.m657("۟ۢۨ");
                        i = 8;
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) + 57368;
                        i = 8;
                    }
                    break;
                case 1752647:
                    textViewM576 = C0016.m576(this);
                    if (C0017.f10 <= 0) {
                        iM552 = C0014.m221("ۣۡۡ");
                        textView = textViewM576;
                    } else {
                        str2 = "ۨۥۨ";
                        iM552 = C0014.m221(str2);
                        textView = textViewM576;
                    }
                    break;
                case 1753604:
                    if (!C0013.m136(C0014.m214(), C0017.m697(m359(), 625, 2, 883))) {
                        str4 = "ۤ۠ۡ";
                        iM552 = C0014.m221(str4);
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        str3 = "ۥۢۨ";
                        boolM577 = bool;
                        iM552 = C0015.m552(str3);
                        bool = boolM577;
                    } else {
                        iM552 = (C0017.f10 + C0014.f3) ^ 1752206;
                    }
                    break;
                case 1755429:
                    iM552 = (C0017.f10 * C0017.f10) + 1073859;
                    break;
                case 1755531:
                    if (z2) {
                        iM552 = C0014.f3 <= 0 ? C0013.m152("۟ۧۤ") : (C0013.f2 | C0014.f3) + 1748081;
                    } else if ((C0015.f6 | (C0016.f9 / 7227)) >= 0) {
                        C0014.f3 = 88;
                        str5 = "ۦۤ۟";
                        iM552 = C0016.m643(str5);
                    } else {
                        iM552 = (C0016.f9 * C0017.f10) + 1389702;
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:163:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x02d0  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public final void O_0043() {
        String str;
        String str2;
        p_0037.O_0010 o_0010M308;
        ImageView imageViewM452;
        ImageView imageView;
        String str3;
        O_0002 o_0002M351;
        CustomRecyclerView customRecyclerView;
        Object obj;
        p_0037.O_0010 o_0010;
        String str4;
        String str5;
        O_0022 o_0022M197;
        Device deviceM369;
        O_0022 o_0022;
        O_0022 o_00222 = null;
        O_0022 o_00223 = null;
        CustomRecyclerView customRecyclerView2 = null;
        ImageView imageView2 = null;
        p_0037.O_0010 o_00102 = null;
        p_0037.O_0010 o_00103 = null;
        Device device = null;
        O_0002 o_0002 = null;
        ImageView imageView3 = null;
        O_0002 o_00022 = null;
        App app = null;
        int iM221 = C0014.m221("ۡۡۥ");
        while (true) {
            switch (iM221) {
                case 56327:
                    o_0022 = new O_0022(this);
                    C0014.m271(o_0022, R.layout.dialog_device_cast);
                    if (C0017.m696() > 0) {
                        deviceM369 = device;
                        o_0002M351 = o_0002;
                        iM221 = C0017.m657("ۦۤۧ");
                        device = deviceM369;
                        o_0002 = o_0002M351;
                        o_00223 = o_0022;
                    } else {
                        C0016.f9 = 57;
                        o_00223 = o_0022;
                        iM221 = C0016.m643("ۣ۟ۥ");
                    }
                    break;
                case 56511:
                    if (C0016.f9 + (C0014.f3 | 1371) <= 0) {
                        str = "ۣۢۦ";
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = (C0015.f6 ^ C0016.f9) + 1751520;
                    }
                    break;
                case 1747715:
                    m456(o_00022, o_00223);
                    C0017.m725(imageView2, o_00223);
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 35;
                        iM221 = C0016.m643("ۦۤۤ");
                    } else {
                        str5 = "۠ۧۦ";
                        o_0010M308 = o_00103;
                        o_00103 = o_0010M308;
                        iM221 = C0015.m552(str5);
                    }
                    break;
                case 1747903:
                    this.f3005O_0045 = o_00223;
                    iM221 = (C0014.f3 % C0017.f10) ^ 1750253;
                    break;
                case 1747905:
                    O_0002 o_0002M281 = m281();
                    o_00223.f3117O_0006 = o_0002M281;
                    o_00022 = o_0002M281;
                    iM221 = C0016.m643("ۦۤۤ");
                    break;
                case 1747932:
                    o_0022M197 = o_00222;
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 20;
                        o_00222 = o_0022M197;
                        iM221 = C0017.m657("۠ۡۨ");
                    } else {
                        o_00222 = o_0022M197;
                        iM221 = (C0013.f2 % C0015.f6) + 1755951;
                    }
                    break;
                case 1748643:
                    m391(null);
                    iM221 = C0014.m221("ۣۧ۟");
                    break;
                case 1748677:
                    o_0022M197 = C0014.m197(this);
                    if (o_0022M197 == null) {
                        o_00222 = o_0022M197;
                        iM221 = (C0013.f2 / C0015.f6) ^ 56327;
                    } else if (C0016.m649() >= 0) {
                        C0017.f10 = 20;
                        o_00222 = o_0022M197;
                        iM221 = C0017.m657("۠ۡۨ");
                    } else {
                        o_00222 = o_0022M197;
                        iM221 = (C0013.f2 % C0015.f6) + 1755951;
                    }
                    break;
                case 1748679:
                    C0014.m272(customRecyclerView2, new p_0044.O_0008(8));
                    o_00223.f3116O_0003 = this;
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۡۥۦ");
                    } else {
                        str2 = "ۣۨۥ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1748736:
                    C0016.m571(imageView3);
                    if ((C0016.f9 ^ (C0013.f2 - 9533)) >= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("ۥۤۢ");
                    } else {
                        iM221 = (C0015.f6 % C0014.f3) + 1751031;
                    }
                    break;
                case 1748802:
                    C0016.m558(customRecyclerView2, o_00102);
                    m435(o_00102, o_00223);
                    if ((C0013.f2 | (C0016.f9 - 9318)) >= 0) {
                        iM221 = C0013.m152("ۣۥ۟");
                    } else {
                        str4 = "۠ۧۨ";
                        iM221 = C0013.m152(str4);
                    }
                    break;
                case 1749603:
                case 1753453:
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        iM221 = C0014.m221("ۥۧۦ");
                    } else {
                        iM221 = (C0013.f2 + C0015.f6) ^ (-1753364);
                    }
                    break;
                case 1750537:
                    C0013.m182(o_0002);
                    if (C0013.f2 < 0) {
                        str = "ۡ۠ۢ";
                        iM221 = C0016.m643(str);
                    } else {
                        str2 = "ۨۦۣ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1750717:
                    m420(device);
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۡ۠ۢ");
                    } else {
                        iM221 = C0016.m643("ۣ۟ۥ");
                    }
                    break;
                case 1750718:
                    if (device != null) {
                        C0013.m182(o_0002);
                        if (C0017.m696() <= 0) {
                            C0017.f10 = 36;
                            iM221 = C0017.m657("ۣۥ۠");
                        } else {
                            iM221 = (C0013.f2 % C0013.f2) ^ 1750717;
                        }
                    } else {
                        if (C0015.m553() >= 0) {
                            C0016.f9 = 39;
                            str3 = "ۣۢۡ";
                        } else {
                            str3 = "ۣ۟ۥ";
                        }
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1750750:
                    if ((C0015.f6 ^ (C0014.f3 * 5871)) >= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۨ۟ۧ");
                    } else {
                        str4 = "ۦ۠ۧ";
                        iM221 = C0013.m152(str4);
                    }
                    break;
                case 1750819:
                    return;
                case 1751679:
                    if (imageView3 != null) {
                        if ((C0016.f9 | (C0016.f9 - 7805)) >= 0) {
                            C0015.m553();
                            iM221 = C0014.m221("ۣۨۨ");
                        } else {
                            iM221 = C0016.m643("ۣۡۢ");
                        }
                    } else if (C0016.f9 + (C0014.f3 | 1371) <= 0) {
                        str = "ۣۢۦ";
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = (C0015.f6 ^ C0016.f9) + 1751520;
                    }
                    break;
                case 1752488:
                    deviceM369 = m369(o_00222);
                    o_0002M351 = m351(o_00222);
                    if (C0016.m649() < 0) {
                        device = deviceM369;
                        customRecyclerView = customRecyclerView2;
                        obj = "ۣۥ۠";
                        o_0002 = o_0002M351;
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0013.m152(obj);
                    } else {
                        C0015.m553();
                        o_0022 = o_00223;
                        iM221 = C0017.m657("ۦۤۧ");
                        device = deviceM369;
                        o_0002 = o_0002M351;
                        o_00223 = o_0022;
                    }
                    break;
                case 1752611:
                    C0016.m623(m417(o_00103));
                    if (C0015.m553() < 0) {
                        o_0010 = o_00102;
                        o_00102 = o_0010;
                        iM221 = C0015.m552("ۥۣ۠");
                    } else {
                        C0013.f2 = 19;
                        iM221 = C0016.m643("ۣۡۢ");
                    }
                    break;
                case 1752672:
                    imageView = (ImageView) C0014.m248(o_00223, R.id.reButton);
                    o_00223.f3119O_0009 = imageView;
                    if ((C0013.f2 | (C0015.f6 ^ 4441)) >= 0) {
                        C0017.m696();
                        imageViewM452 = imageView3;
                        str4 = "ۤۥ۠";
                        imageView2 = imageView;
                        imageView3 = imageViewM452;
                        iM221 = C0013.m152(str4);
                    } else {
                        imageView2 = imageView;
                        iM221 = (C0016.f9 / C0015.f6) + 1748679;
                    }
                    break;
                case 1753574:
                    App appM573 = C0016.m573();
                    m361(appM573, C0016.m627(m359(), 627, 7, 1568));
                    app = appM573;
                    iM221 = C0016.m643(C0015.m553() >= 0 ? "ۦۥ" : "ۨ۠ۤ");
                    break;
                case 1753577:
                    C0013.m103(o_00223, true);
                    CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) C0014.m248(o_00223, R.id.cast_GridView);
                    if ((C0016.f9 | C0015.f6 | (-6847)) >= 0) {
                        C0016.f9 = 18;
                        o_0002M351 = o_0002;
                        customRecyclerView = customRecyclerView3;
                        obj = "ۡۡۥ";
                        o_0002 = o_0002M351;
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0013.m152(obj);
                    } else {
                        customRecyclerView2 = customRecyclerView3;
                        iM221 = C0017.m657("ۥۦۡ");
                    }
                    break;
                case 1753608:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 39;
                        str3 = "ۣۢۡ";
                    } else {
                        str3 = "ۣ۟ۥ";
                    }
                    iM221 = C0013.m152(str3);
                    break;
                case 1754499:
                    m362(C0014.m197(this));
                    imageViewM452 = m452(C0014.m197(this));
                    imageView = imageView2;
                    str4 = "ۤۥ۠";
                    imageView2 = imageView;
                    imageView3 = imageViewM452;
                    iM221 = C0013.m152(str4);
                    break;
                case 1755344:
                    o_0010M308 = o_00103;
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        str5 = "ۢۥۣ";
                        o_00103 = o_0010M308;
                        iM221 = C0015.m552(str5);
                    } else {
                        o_00103 = o_0010M308;
                        iM221 = C0015.m552("ۥۣ۠");
                    }
                    break;
                case 1755372:
                    C0014.m265(app);
                    C0017.m653(app, new Intent(app, (Class<?>) DLNACastService.class), m388(), 1);
                    iM221 = C0016.m649() >= 0 ? C0013.m152("ۦ۠ۧ") : (C0015.f6 ^ C0016.f9) + 1748416;
                    break;
                case 1755466:
                    o_0010 = new p_0037.O_0010();
                    o_00223.f3114O_0001 = o_0010;
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        o_00102 = o_0010;
                        iM221 = C0015.m552("ۥۣ۠");
                    } else {
                        o_00102 = o_0010;
                        iM221 = (C0015.f6 % C0013.f2) ^ (-1748543);
                    }
                    break;
                case 1755498:
                    iM221 = C0017.m657("ۡۡۥ");
                    break;
                case 1755557:
                    o_0010M308 = m308(o_00222);
                    if (o_0010M308 != null) {
                        if (C0013.f2 * (C0016.f9 ^ 4846) >= 0) {
                            C0014.m223();
                            o_00103 = o_0010M308;
                            iM221 = C0015.m552("ۦۥۧ");
                        } else {
                            o_00103 = o_0010M308;
                            iM221 = (-1578593) ^ (C0016.f9 * C0013.f2);
                        }
                    } else if (C0017.m696() <= 0) {
                        C0015.m553();
                        str5 = "ۢۥۣ";
                        o_00103 = o_0010M308;
                        iM221 = C0015.m552(str5);
                    } else {
                        o_00103 = o_0010M308;
                        iM221 = C0015.m552("ۥۣ۠");
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public final void O_0032() {
        String str;
        Boolean boolM577;
        boolean zM125;
        String str2;
        O_0008 o_0008M671;
        String str3;
        O_0009 o_0009M178;
        O_0008 o_0008 = null;
        O_0009 o_0009 = null;
        Boolean bool = null;
        boolean z = false;
        int iM643 = C0016.m643("ۣۤ۟");
        while (true) {
            switch (iM643) {
                case 1746689:
                    C0017.m705(o_0008, o_0009);
                    str2 = "ۤۢۡ";
                    zM125 = z;
                    z = zM125;
                    iM643 = C0017.m657(str2);
                    break;
                case 1746783:
                    C0017.m690(o_0008, o_0009);
                    str = "ۣۡ۟";
                    boolM577 = bool;
                    bool = boolM577;
                    iM643 = C0014.m221(str);
                    break;
                case 1748704:
                    if (!z) {
                        iM643 = C0014.f3 * (C0015.f6 + (-898)) >= 0 ? C0014.m221("۠ۡۡ") : C0013.f2 + C0017.f10 + 1752987;
                    } else if (C0016.f9 <= 0) {
                        C0016.f9 = 98;
                        iM643 = C0016.m643("ۨ۠ۡ");
                    } else {
                        iM643 = (C0015.f6 / C0014.f3) + 1754500;
                    }
                    break;
                case 1748733:
                    return;
                case 1749764:
                    o_0009M178 = C0013.m178(this);
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        o_0009 = o_0009M178;
                        iM643 = C0016.m643("ۣۧ۟");
                    } else {
                        str3 = "ۨۧۥ";
                        o_0009 = o_0009M178;
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1750536:
                case 1755436:
                    iM643 = (C0013.f2 % C0016.f9) ^ (-1748853);
                    break;
                case 1751587:
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM643 = C0014.m221("ۤۢۤ");
                    } else {
                        iM643 = C0016.f9 + C0017.f10 + 1749273;
                    }
                    break;
                case 1751590:
                    zM125 = C0013.m125((Boolean) m460(C0017.m697(m359(), 634, 4, 2795), bool));
                    if ((C0017.f10 ^ (C0014.f3 - 9550)) >= 0) {
                        C0014.f3 = 4;
                        z = zM125;
                        iM643 = C0016.m643("ۨ۠ۧ");
                    } else {
                        str2 = "ۢۥۧ";
                        z = zM125;
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1751616:
                    boolM577 = C0016.m577(C0013.m140(C0013.m177()));
                    if (C0013.f2 + (C0014.f3 * 6071) <= 0) {
                        C0014.f3 = 4;
                        bool = boolM577;
                        iM643 = C0013.m152("ۤۢۡ");
                    } else {
                        str = "ۤۢۤ";
                        bool = boolM577;
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1752492:
                    if ((C0017.f10 ^ (C0015.f6 | (-7646))) >= 0) {
                        C0013.m114();
                        str2 = "ۨۧ";
                        zM125 = z;
                        z = zM125;
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0015.m552("ۣۤ۟");
                    }
                    break;
                case 1753414:
                    C0013.m107(C0016.m554(this), 8);
                    if (C0015.f6 < 0) {
                        o_0008M671 = o_0008;
                        o_0008 = o_0008M671;
                        iM643 = C0015.m552("۟ۢۢ");
                    } else {
                        C0014.m223();
                        str3 = "ۢۥۧ";
                        o_0009M178 = o_0009;
                        o_0009 = o_0009M178;
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1754499:
                    C0013.m107(C0016.m554(this), 0);
                    iM643 = C0016.m643("ۨ۠ۡ");
                    break;
                case 1755369:
                    C0017.m690(o_0008, o_0009);
                    if (C0015.f6 - (C0016.f9 | 6534) >= 0) {
                        C0015.m553();
                        str = "ۣۡ۟";
                        boolM577 = bool;
                    } else {
                        str = "۟۟ۡ";
                        boolM577 = bool;
                    }
                    bool = boolM577;
                    iM643 = C0014.m221(str);
                    break;
                case 1755375:
                    if (C0014.f3 * (C0015.f6 + (-898)) >= 0) {
                    }
                    break;
                case 1755590:
                    o_0008M671 = C0017.m671(this);
                    if (C0016.f9 <= 0) {
                        o_0008 = o_0008M671;
                        iM643 = C0015.m552("۟ۢۢ");
                    } else {
                        o_0008 = o_0008M671;
                        iM643 = 1749405 + (C0016.f9 ^ C0015.f6);
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x001b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x025b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public final void O_0035() {
        int i;
        View viewM647;
        LinearLayout linearLayoutM116;
        String str;
        String str2;
        String str3;
        LinearLayout linearLayoutM127;
        String str4;
        int i2;
        PopupWindow popupWindowM650;
        String str5;
        String str6;
        String str7;
        int iM552 = C0015.m552("ۢۧ۟");
        LinearLayout linearLayout = null;
        View view = null;
        PopupWindow popupWindow = null;
        LinearLayout linearLayout2 = null;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            switch (iM552) {
                case 56319:
                case 1755434:
                    if (C0014.f3 > 0) {
                        str6 = "ۨۤۤ";
                        iM552 = C0014.m221(str6);
                    } else {
                        C0017.m696();
                        str3 = "ۧۤ۠";
                        viewM647 = view;
                        iM552 = C0013.m152(str3);
                        view = viewM647;
                    }
                    break;
                case 56324:
                    if (C0016.f9 + (C0017.f10 | (-5058)) >= 0) {
                        i3 = 8;
                        iM552 = C0017.m657("۟ۤۥ");
                    } else {
                        str5 = "ۡۧۡ";
                        linearLayoutM116 = linearLayout;
                        i3 = 8;
                        iM552 = C0017.m657(str5);
                        linearLayout = linearLayoutM116;
                    }
                    break;
                case 56359:
                    return;
                case 56386:
                    linearLayoutM127 = C0013.m127(this);
                    if (linearLayoutM127 == null) {
                        linearLayout2 = linearLayoutM127;
                        iM552 = C0017.f10 <= 0 ? C0014.m221("ۦۤۢ") : C0015.f6 + C0017.f10 + 1754519;
                    } else if (C0017.f10 <= 0) {
                        str4 = "ۢۨۧ";
                        iM552 = C0014.m221(str4);
                        linearLayout2 = linearLayoutM127;
                    } else {
                        iM552 = (C0017.f10 ^ C0014.f3) ^ 1754177;
                        linearLayout2 = linearLayoutM127;
                    }
                    break;
                case 1746820:
                    viewM647 = C0016.m647(this);
                    if (C0013.m173(C0017.m652(this)) == 0) {
                        iM552 = (C0013.f2 | C0014.f3) ^ (-1754057);
                        view = viewM647;
                    } else {
                        str3 = "۠ۤ";
                        iM552 = C0013.m152(str3);
                        view = viewM647;
                    }
                    break;
                case 1746848:
                    if ((C0017.f10 ^ (C0015.f6 - 3126)) >= 0) {
                        C0015.m553();
                        str5 = "ۨۥۤ";
                        linearLayoutM116 = linearLayout;
                        iM552 = C0017.m657(str5);
                        linearLayout = linearLayoutM116;
                    } else {
                        iM552 = C0017.m657("ۣۨۤ");
                    }
                    break;
                case 1746936:
                    C0013.m107(C0017.m652(this), 0);
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM552 = C0016.m643("ۢۤۨ");
                    } else {
                        str4 = "ۦۣ۟";
                        linearLayoutM127 = linearLayout2;
                        iM552 = C0014.m221(str4);
                        linearLayout2 = linearLayoutM127;
                    }
                    break;
                case 1747654:
                    if (C0017.f10 <= 0) {
                    }
                    break;
                case 1747713:
                case 1747718:
                    if (C0015.f6 * (C0014.f3 + 9878) >= 0) {
                        C0015.f6 = 97;
                        iM552 = C0014.m221("ۨۦۢ");
                    } else {
                        iM552 = C0015.f6 + C0015.f6 + 1749452;
                    }
                    break;
                case 1747749:
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 11;
                        str6 = "ۣۦۦ";
                        iM552 = C0014.m221(str6);
                    } else {
                        iM552 = (C0017.f10 % C0017.f10) ^ 1749818;
                    }
                    break;
                case 1747807:
                    if (C0013.m143(popupWindow)) {
                        iM552 = C0016.m649() >= 0 ? C0017.m657("ۧ۟ۧ") : C0017.m657("۟ۧ۠");
                    }
                    break;
                case 1747902:
                    C0013.m107(view, i5);
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        i = i6;
                        iM552 = C0017.m657("ۣۨۤ");
                        i6 = i;
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) ^ 1754565;
                    }
                    break;
                case 1747932:
                case 1749857:
                case 1751617:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str7 = "ۦۦۧ";
                    } else {
                        str7 = "ۢۤ";
                    }
                    iM552 = C0015.m552(str7);
                    break;
                case 1748734:
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM552 = C0013.m152("۠ۨۤ");
                    } else {
                        str2 = "ۢۥۣ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1748859:
                    if (C0016.f9 * (C0015.f6 | 5613) >= 0) {
                        C0015.f6 = 53;
                        iM552 = C0015.m552("ۨۤۤ");
                        i5 = i3;
                    } else {
                        iM552 = (C0017.f10 | C0017.f10) ^ 1747083;
                        i5 = i3;
                    }
                    break;
                case 1748896:
                    linearLayoutM116 = linearLayout;
                    if ((C0014.f3 ^ (C0015.f6 % 3026)) >= 0) {
                        C0017.m696();
                        str = "ۢۡۥ";
                        linearLayout = linearLayoutM116;
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = 1748079 + (C0017.f10 ^ C0016.f9);
                        linearLayout = linearLayoutM116;
                    }
                    break;
                case 1749607:
                    if (z) {
                        C0013.m107(C0017.m652(this), 0);
                        if (C0013.m114() <= 0) {
                            C0013.m114();
                            iM552 = C0014.m221("ۧۡۡ");
                        } else {
                            iM552 = (C0015.f6 * C0016.f9) + 2097886;
                        }
                    } else {
                        iM552 = (C0015.f6 ^ C0016.f9) + 1754240;
                    }
                    break;
                case 1749734:
                    viewM647 = view;
                    str3 = "۠ۤ";
                    iM552 = C0013.m152(str3);
                    view = viewM647;
                    break;
                case 1749760:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM552 = C0015.m552("ۣ۟ۨ");
                        i6 = 0;
                    } else {
                        i = 0;
                        iM552 = C0017.m657("ۣۨۤ");
                        i6 = i;
                    }
                    break;
                case 1749818:
                    boolean zM708 = C0017.m708(C0013.m177());
                    if (C0015.f6 * (C0017.f10 / 2373) != 0) {
                        iM552 = C0015.m552("ۨۢۤ");
                        z = zM708;
                        i4 = 8;
                    } else {
                        iM552 = (C0013.f2 ^ C0015.f6) + 1748952;
                        z = zM708;
                        i4 = 8;
                    }
                    break;
                case 1750599:
                    iM552 = (C0015.f6 ^ C0016.f9) + 1754240;
                    break;
                case 1750788:
                    iM552 = (C0016.f9 ^ C0013.f2) + 1747770;
                    break;
                case 1752490:
                    if (C0013.m173(C0016.m596(this)) == 0) {
                        popupWindowM650 = popupWindow;
                        iM552 = C0017.m657("ۣۡ۠");
                        popupWindow = popupWindowM650;
                    } else if ((C0017.f10 ^ (C0015.f6 - 3126)) >= 0) {
                        C0015.m553();
                        str5 = "ۨۥۤ";
                        linearLayoutM116 = linearLayout;
                        iM552 = C0017.m657(str5);
                        linearLayout = linearLayoutM116;
                    } else {
                        iM552 = C0017.m657("ۣۨۤ");
                    }
                    break;
                case 1752640:
                    iM552 = (C0014.f3 % C0014.f3) + 56319;
                    break;
                case 1753418:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM552 = C0013.m152("ۦۣ۟");
                    } else {
                        iM552 = (C0014.f3 / C0015.f6) + 1751617;
                    }
                    break;
                case 1753421:
                    if (C0016.m649() >= 0) {
                    }
                    break;
                case 1753539:
                    popupWindowM650 = C0016.m650(C0013.m142());
                    if (popupWindowM650 == null) {
                        popupWindow = popupWindowM650;
                        if (C0014.f3 > 0) {
                            C0017.m696();
                            str3 = "ۧۤ۠";
                            viewM647 = view;
                            iM552 = C0013.m152(str3);
                            view = viewM647;
                        } else {
                            str6 = "ۨۤۤ";
                            iM552 = C0014.m221(str6);
                        }
                    } else if (C0013.f2 >= 0) {
                        C0014.m223();
                        iM552 = C0017.m657("ۣۡ۠");
                        popupWindow = popupWindowM650;
                    } else {
                        iM552 = (C0014.f3 * C0015.f6) + 2184132;
                        popupWindow = popupWindowM650;
                    }
                    break;
                case 1753664:
                    if (C0013.f2 >= 0) {
                        iM552 = C0014.m221("ۢۥۣ");
                        i5 = 0;
                    } else {
                        i2 = 0;
                        str2 = "ۣۧۨ";
                        i5 = i2;
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1754439:
                    if (C0013.m173(linearLayout2) == 0) {
                        C0013.m107(C0016.m596(this), 0);
                        iM552 = C0014.f3 * (C0016.f9 ^ (-6732)) < 0 ? (C0014.f3 / C0017.f10) + 1746820 : C0016.m643("ۥۥ۠");
                    } else if (C0017.f10 <= 0) {
                    }
                    break;
                case 1754565:
                    linearLayoutM116 = C0013.m116(this);
                    if (C0013.m173(C0017.m652(this)) != 0) {
                        if ((C0013.f2 ^ (C0015.f6 | 4111)) <= 0) {
                            C0016.m649();
                            iM552 = C0016.m643("۠ۤ");
                            linearLayout = linearLayoutM116;
                        } else {
                            str5 = "ۣۨ۠";
                            iM552 = C0017.m657(str5);
                            linearLayout = linearLayoutM116;
                        }
                    } else if ((C0014.f3 ^ (C0015.f6 % 3026)) >= 0) {
                        C0017.m696();
                        str = "ۢۡۥ";
                        linearLayout = linearLayoutM116;
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = 1748079 + (C0017.f10 ^ C0016.f9);
                        linearLayout = linearLayoutM116;
                    }
                    break;
                case 1755336:
                    if (C0014.f3 <= 0) {
                        i2 = i5;
                        str2 = "ۣۧۨ";
                        i5 = i2;
                    } else {
                        str2 = "۠ۨۤ";
                    }
                    iM552 = C0015.m552(str2);
                    break;
                case 1755371:
                    if (C0016.m649() < 0) {
                        str = "ۥ۠ۥ";
                        i6 = i4;
                        iM552 = C0015.m552(str);
                    } else {
                        C0014.m223();
                        i6 = i4;
                    }
                    break;
                case 1755495:
                    C0013.m107(linearLayout, i6);
                    iM552 = C0017.f10 + (C0013.f2 * 2751) >= 0 ? C0017.m657("ۢۤ") : C0017.m657("ۡۨ");
                    break;
                case 1755496:
                    C0013.m107(C0017.m652(this), 8);
                    str3 = "ۢۤ";
                    viewM647 = view;
                    iM552 = C0013.m152(str3);
                    view = viewM647;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public final void O_0053(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int iM152 = C0013.m152("ۡۦۣ");
        p_0023.O_0001 o_0001 = null;
        while (true) {
            switch (iM152) {
                case 56297:
                    if (C0016.f9 - (C0015.f6 * 9255) <= 0) {
                        C0015.f6 = 14;
                        iM152 = C0015.m552("ۦۣۥ");
                    } else {
                        iM152 = (C0017.f10 | C0017.f10) + 55661;
                    }
                    break;
                case 56327:
                case 1751492:
                case 1751525:
                case 1752580:
                case 1753482:
                    if (C0014.f3 + (C0013.f2 | (-4744)) <= 0) {
                        str3 = "ۢۨ۟";
                        iM152 = C0017.m657(str3);
                    } else {
                        iM152 = (C0017.f10 ^ C0014.f3) + 1755294;
                    }
                    break;
                case 56482:
                    C0013.m182(o_0001);
                    if (C0017.f10 - (C0013.f2 * 5047) > 0) {
                        str5 = "۟ۧۧ";
                        iM152 = C0017.m657(str5);
                    } else {
                        C0014.m223();
                        str4 = "ۡۡۥ";
                        iM152 = C0017.m657(str4);
                    }
                    break;
                case 1746754:
                    if (i != 4) {
                        if (C0015.f6 >= 0) {
                            C0013.m114();
                            iM152 = C0016.m643("ۦۧۦ");
                        } else {
                            iM152 = C0015.f6 + C0016.f9 + 1754716;
                        }
                    } else if (C0016.f9 - (C0015.f6 * 9255) <= 0) {
                        C0015.f6 = 14;
                        iM152 = C0015.m552("ۦۣۥ");
                    } else {
                        iM152 = (C0017.f10 | C0017.f10) + 55661;
                    }
                    break;
                case 1746843:
                    C0013.m182(o_0001);
                    if (C0017.f10 * (C0014.f3 / 9782) != 0) {
                        C0016.m649();
                        iM152 = C0017.m657("ۧ۠ۨ");
                    } else {
                        iM152 = (C0016.f9 ^ C0014.f3) + 1750715;
                    }
                    break;
                case 1746943:
                    m385();
                    if (C0017.f10 + (C0016.f9 % (-3932)) <= 0) {
                        C0015.f6 = 90;
                        str2 = "ۦۡۥ";
                        iM152 = C0014.m221(str2);
                    } else {
                        iM152 = (C0014.f3 ^ C0017.f10) + 1751420;
                    }
                    break;
                case 1747711:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("ۤۦۥ");
                    } else {
                        iM152 = (C0013.f2 | C0017.f10) + 1751629;
                    }
                    break;
                case 1747806:
                    return;
                case 1748677:
                    if (C0014.f3 + (C0014.f3 | (-1799)) >= 0) {
                        C0015.f6 = 39;
                        str5 = "ۦۨۡ";
                    } else {
                        str5 = "ۥ۟ۥ";
                    }
                    iM152 = C0017.m657(str5);
                    break;
                case 1748830:
                    p_0023.O_0001 o_0001M403 = m403();
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 61;
                        iM152 = C0013.m152("ۨۥۦ");
                        o_0001 = o_0001M403;
                    } else {
                        iM152 = (-1750520) ^ (C0013.f2 + C0013.f2);
                        o_0001 = o_0001M403;
                    }
                    break;
                case 1750567:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 96;
                        iM152 = C0013.m152("ۨۦۧ");
                    } else {
                        iM152 = C0015.m552("ۥۣۢ");
                    }
                    break;
                case 1750756:
                    if (i == 0) {
                        iM152 = C0013.f2 >= 0 ? C0013.m152("ۣۧ۠") : (C0014.f3 % C0013.f2) + 1746674;
                    } else if (C0017.f10 % (C0015.f6 + 339) <= 0) {
                        C0013.f2 = 42;
                        iM152 = C0017.m657("ۡۦۣ");
                    } else {
                        iM152 = (C0015.f6 * C0016.f9) + 2098111;
                    }
                    break;
                case 1751620:
                    m307();
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 54;
                        iM152 = C0015.m552("ۤۥۣ");
                    } else {
                        str2 = "ۨۦۢ";
                        iM152 = C0014.m221(str2);
                    }
                    break;
                case 1751682:
                    iM152 = (C0017.f10 - C0015.f6) + 1749929;
                    break;
                case 1751712:
                    m331();
                    if ((C0014.f3 | (C0014.f3 * (-7657))) < 0) {
                        iM152 = C0017.m657("ۧ۠ۨ");
                    } else {
                        C0015.f6 = 74;
                        str = "۟ۤ۠";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1751715:
                    iM152 = (C0016.f9 % C0016.f9) ^ 1748830;
                    break;
                case 1752459:
                    C0013.m182(o_0001);
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM152 = C0014.m221("ۨۦۢ");
                    } else {
                        str3 = "ۤۦۢ";
                        iM152 = C0017.m657(str3);
                    }
                    break;
                case 1753669:
                    if (i != 3) {
                        iM152 = (C0014.f3 ^ (C0016.f9 + 1717)) <= 0 ? C0015.m552("ۣۧۡ") : C0013.f2 + C0014.f3 + 1746585;
                    } else {
                        if (C0014.f3 + (C0014.f3 | (-1799)) >= 0) {
                            C0015.f6 = 39;
                            str5 = "ۦۨۡ";
                        } else {
                            str5 = "ۥ۟ۥ";
                        }
                        iM152 = C0017.m657(str5);
                    }
                    break;
                case 1754383:
                    C0013.m182(o_0001);
                    iM152 = (C0016.f9 % C0014.f3) + 1747269;
                    break;
                case 1754415:
                    iM152 = C0017.m657("۠ۧ");
                    break;
                case 1754441:
                    if (C0013.f2 >= 0) {
                    }
                    break;
                case 1754625:
                    m285();
                    iM152 = (C0017.f10 | (C0016.f9 + 3716)) <= 0 ? C0017.m657("ۤۦۢ") : C0017.m657("ۣ۠ۤ");
                    break;
                case 1754660:
                    iM152 = C0013.f2 >= 0 ? C0016.m643("ۡ۠ۢ") : (C0017.f10 - C0013.f2) + 1754314;
                    break;
                case 1755529:
                    C0013.m182(o_0001);
                    if (C0017.f10 + C0014.f3 + 5438 <= 0) {
                        iM152 = C0014.m221("ۥۧ");
                    } else {
                        str = "ۧۧۡ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1755556:
                    C0017.m664(this, true);
                    iM152 = (C0013.f2 / C0014.f3) ^ 1747806;
                    break;
                case 1755561:
                    if (i != 1) {
                        if ((C0015.f6 | (C0013.f2 * (-8666))) >= 0) {
                            C0017.m696();
                            iM152 = C0016.m643("۠ۡ۠");
                        } else {
                            str4 = "ۦۧۦ";
                            iM152 = C0017.m657(str4);
                        }
                    } else if (C0013.f2 >= 0) {
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:1007:0x06ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1012:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1017:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1019:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1026:0x1480 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1027:0x1477 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1031:0x14fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1038:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1039:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1042:0x0411 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1044:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1046:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1048:0x0636 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1059:0x1086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1064:0x0bcd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1065:0x0bbf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1068:0x0d7d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1069:0x0d75 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1070:0x107f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1071:0x11aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1077:0x0755 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1079:0x1282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1090:0x0674 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1093:0x06e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1096:0x073d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1098:0x0733 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1099:0x127b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1105:0x1465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1109:0x118b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1116:0x0928 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1120:0x14b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1121:0x14ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1127:0x099d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1130:0x099a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1147:0x0b3a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1148:0x0b2d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1168:0x0d9f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1169:0x0d95 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1170:0x145e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1171:0x15b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1172:0x15a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1173:0x1027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1191:0x1199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1194:0x1370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1196:0x1362 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x1441  */
    /* JADX WARN: Code duplicated, block: B:664:0x144c  */
    /* JADX WARN: Code duplicated, block: B:906:0x11ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:932:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:934:0x102f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:940:0x0682 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:948:0x075d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:950:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:951:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:956:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:957:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:962:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:964:0x14f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:965:0x091a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:967:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:968:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:972:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:990:0x1109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:991:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:993:0x1102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:998:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:176:0x0521. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0038. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:450:0x0d8e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v128 */
    /* JADX WARN: Type inference failed for: r4v901 */
    /* JADX WARN: Type inference failed for: r4v907 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void O_0050(String str) {
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strM632;
        Object r4 = null;
        String str10;
        VideoView videoView;
        String str11;
        ConcurrentHashMap concurrentHashMapM406;
        String str12;
        String str13;
        String str14;
        O_0010 o_0010M702;
        O_0008 o_0008M671;
        String str15;
        String str16;
        String str17;
        String str18;
        p_0023.O_0015 o_0015M159;
        String str19;
        String str20;
        Exception e;
        String str21;
        VJPlayer vJPlayer;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        p_0023.O_0017 o_0017M472;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        HashMap map;
        String str40;
        String str41;
        int iM166;
        String str42;
        String str43;
        Iterator itM662;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51 = null;
        p_0023.O_0017 o_0017 = null;
        ConcurrentHashMap concurrentHashMap = null;
        Iterator it = null;
        VideoView videoViewM101 = null;
        String strM394 = null;
        O_0010 o_0010 = null;
        O_0008 o_0008 = null;
        boolean z2 = false;
        var r8 = 0;
        int i = 0;
        String str52 = null;
        String str53 = null;
        JSONObject jSONObject = null;
        String strM239 = null;
        String strM627 = null;
        String str54 = null;
        Exception exc = null;
        HashMap map2 = null;
        String str55 = null;
        String str56 = null;
        String str57 = null;
        p_0023.O_0015 o_0015 = null;
        VJPlayer vJPlayer2 = null;
        p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = null;
        int iM552 = C0015.m552("ۨۤ");
        VJPlayer vJPlayerM724 = null;
        LivePlayActivity livePlayActivityM395 = null;
        Matcher matcher = null;
        while (true) {
            switch (iM552) {
                case 56296:
                    if (C0014.m216(strM394, C0017.m697(m359(), 672, 3, 711))) {
                        if (C0016.f9 - (C0013.f2 * 8346) <= 0) {
                            C0017.m696();
                            iM552 = C0013.m152("ۦۨ۟");
                        } else {
                            iM552 = (C0013.f2 / C0014.f3) + 1749664;
                        }
                    } else if (C0013.m114() <= 0) {
                        iM552 = C0017.m657("ۡ۟۟");
                    } else {
                        str43 = "ۣۤۦ";
                        itM662 = it;
                        it = itM662;
                        iM552 = C0013.m152(str43);
                    }
                    break;
                case 56322:
                case 56413:
                case 56483:
                case 56544:
                case 1747930:
                case 1750571:
                case 1750593:
                case 1750726:
                case 1753514:
                case 1753601:
                case 1754504:
                case 1754531:
                case 1754533:
                case 1755492:
                    iM552 = C0013.f2 >= 0 ? C0016.m643("ۡۢ") : C0013.m152("ۤ۟");
                    break;
                case 56324:
                case 1746756:
                case 1746819:
                case 1746876:
                case 1747935:
                case 1750532:
                case 1750540:
                case 1750690:
                case 1752548:
                case 1754445:
                case 1755469:
                    str19 = "ۨۦۨ";
                    iM552 = C0017.m657(str19);
                    break;
                case 56356:
                    if ((C0016.f9 ^ (C0013.f2 ^ (-2642))) <= 0) {
                        C0014.f3 = 8;
                        str4 = "ۣۣۡ";
                        iM552 = C0015.m552(str4);
                    } else {
                        iM552 = C0013.f2 + C0016.f9 + 1751663;
                    }
                    break;
                case 56357:
                    f2969O_0105 = true;
                    if (C0015.f6 % (C0016.f9 * (-4056)) >= 0) {
                        C0017.f10 = 79;
                        iM552 = C0014.m221("ۧۧۧ");
                    } else {
                        iM552 = C0017.m657("۟۠۠");
                    }
                    break;
                case 56389:
                    C0016.m565(o_0008, o_0010, (((long) C0017.m651(C0013.m177())) * 5000) + 5000);
                    p_0023.O_0015 o_0015M1510 = C0013.m159(this);
                    C0013.m182(o_0015M1510);
                    m477(new p_0005.O_0001(o_0015M1510, str, 6));
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 41;
                        iM552 = C0016.m643("ۣ۟۠");
                    } else {
                        iM552 = (C0016.f9 / C0015.f6) + 56418;
                    }
                    break;
                case 56415:
                case 1754410:
                    str29 = "ۨۥۢ";
                    iM552 = C0014.m221(str29);
                    break;
                case 56418:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 71;
                        iM552 = C0015.m552("ۣۧۡ");
                    } else {
                        str47 = "۠ۤ";
                        iM552 = C0016.m643(str47);
                    }
                    break;
                case 56420:
                    itM662 = C0017.m662(C0016.m637(concurrentHashMap));
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        it = itM662;
                        iM552 = C0017.m657("۟ۡۦ");
                    } else {
                        str43 = "ۣۧۥ";
                        it = itM662;
                        iM552 = C0013.m152(str43);
                    }
                    break;
                case 56443:
                    r8 = -1;
                    r8 = -1;
                    if (C0017.f10 <= 0) {
                        C0013.f2 = 5;
                        iM552 = C0016.m643("ۦۦۣ");
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) + 1498899;
                    }
                    break;
                case 56475:
                    if (!C0014.m216(strM394, C0014.m239(m359(), 638, 7, 2468))) {
                        iM552 = (C0017.f10 + C0016.f9) ^ 1756649;
                    } else if (C0017.f10 - (C0014.f3 / 9438) <= 0) {
                        str37 = "ۨۦۦ";
                        iM552 = C0017.m657(str37);
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) + 1753483;
                    }
                    break;
                case 56479:
                    iM552 = C0016.f9 / (C0014.f3 + (-4392)) != 0 ? C0016.m643("ۦۦۡ") : (C0017.f10 + C0016.f9) ^ 1753506;
                    break;
                case 56481:
                    videoView = videoViewM101;
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 40;
                        str10 = "۟ۨۨ";
                        videoViewM101 = videoView;
                        iM552 = C0014.m221(str10);
                    } else {
                        videoViewM101 = videoView;
                        iM552 = 1751609 + (C0017.f10 % C0015.f6);
                    }
                    break;
                case 56506:
                case 1746784:
                case 1746789:
                case 1746967:
                case 1747841:
                case 1748616:
                case 1748671:
                case 1749578:
                case 1750595:
                case 1751715:
                case 1753633:
                case 1755375:
                case 1755592:
                case 1755623:
                    if (C0017.f10 - (C0015.f6 / (-6816)) > 0) {
                        str10 = "ۨ۠۟";
                        videoView = videoViewM101;
                        videoViewM101 = videoView;
                        iM552 = C0014.m221(str10);
                    } else {
                        C0015.f6 = 45;
                        str31 = "ۦۡۧ";
                        iM552 = C0014.m221(str31);
                    }
                    break;
                case 56509:
                    r8 = 10;
                    r8 = 10;
                    if (C0014.f3 * (C0016.f9 % 8089) <= 0) {
                        C0013.f2 = 92;
                        iM552 = C0013.m152("ۨۢۤ");
                    } else {
                        iM552 = (C0013.f2 / C0013.f2) ^ 1755432;
                    }
                    break;
                case 56511:
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 94;
                        iM552 = C0016.m643("ۤۧۤ");
                    } else {
                        iM552 = (C0014.f3 | C0014.f3) + 1746132;
                    }
                    break;
                case 56568:
                case 1746695:
                    if ((C0016.f9 ^ (C0015.f6 + 2362)) <= 0) {
                        C0017.f10 = 21;
                        iM552 = C0013.m152("ۣۨۨ");
                    } else {
                        str14 = "ۣ۠ۢ";
                        o_0010M702 = o_0010;
                        o_0008M671 = o_0008;
                        o_0010 = o_0010M702;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str14);
                    }
                    break;
                case 56572:
                    this.f2973O_0009 = C0013.m166(this) + 1;
                    str51 = null;
                    if (!C0017.m718()) {
                        p_0023.O_0015 o_0015M1511 = C0013.m159(this);
                        o_0015M1511.f1426O_0002 = null;
                        o_0015M1511.f1427O_0003 = false;
                        o_0017M472 = m472();
                        C0013.m162(o_0017M472);
                        if (C0017.f10 <= 0) {
                            o_0017 = o_0017M472;
                            iM552 = C0017.m657("ۥۤ");
                        } else {
                            str32 = "ۧۨۨ";
                            o_0017 = o_0017M472;
                            iM552 = C0017.m657(str32);
                        }
                    } else if ((C0017.f10 ^ (C0015.f6 + 1175)) <= 0) {
                        C0016.m649();
                        str50 = "ۣۧ۠";
                        iM552 = C0017.m657(str50);
                    } else {
                        iM552 = C0017.m657("ۢۧۧ");
                    }
                    break;
                case 56574:
                case 1751622:
                    if (C0014.f3 <= 0) {
                        str28 = "ۣ۠";
                        iM552 = C0013.m152(str28);
                    } else {
                        iM552 = (C0014.f3 % C0014.f3) + 1755370;
                    }
                    break;
                case 1746689:
                    if ((C0014.f3 | (C0017.f10 + 9399)) > 0) {
                        str6 = "ۣ۟ۢ";
                        iM552 = C0014.m221(str6);
                    } else {
                        C0015.m553();
                        iM552 = C0016.m643("ۣۧۨ");
                    }
                    break;
                case 1746719:
                    C0016.m612(jSONObject);
                    r8 = r8;
                    iM552 = C0013.m152("ۨۢۤ");
                    break;
                case 1746721:
                    str4 = "۠ۦۡ";
                    iM552 = C0015.m552(str4);
                    break;
                case 1746816:
                    strM632 = C0016.m632(matcher, 1);
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 11;
                        str52 = strM632;
                        iM552 = C0017.m657("۟ۥۢ");
                    } else {
                        str9 = "ۤۢ۟";
                        str52 = strM632;
                        iM552 = C0015.m552(str9);
                    }
                    break;
                case 1746845:
                    if (C0014.m216(strM394, C0014.m239(m359(), TbsListener.ErrorCode.STATIC_TBS_INSTALL_CORE_SHARE_DIR_NULL, 5, 2947))) {
                        if (C0016.m649() < 0) {
                            C0015.f6 = 5;
                            str39 = "ۡۨۡ";
                            iM552 = C0017.m657(str39);
                        } else {
                            str24 = "ۦۣ";
                            iM552 = C0013.m152(str24);
                        }
                    } else if (C0017.f10 + C0017.f10 + 1761 <= 0) {
                        C0017.f10 = 84;
                        iM552 = C0013.m152("ۤۨۦ");
                    } else {
                        str45 = "ۥۤۦ";
                        iM552 = C0014.m221(str45);
                    }
                    break;
                case 1746873:
                    if (C0017.f10 / (C0013.f2 | 4440) >= 0) {
                        str27 = "۠ۧۤ";
                        iM552 = C0014.m221(str27);
                    } else {
                        iM552 = C0015.f6 + C0016.f9 + 56905;
                    }
                    break;
                case 1746875:
                    if (!C0017.m718()) {
                        m387(C0013.m101(this), 701, 0);
                        C0016.m565(o_0008, o_0010, (((long) C0017.m651(C0013.m177())) * 5000) + 5000);
                        livePlayActivityM395 = m395(C0013.m159(this));
                        iM552 = (C0015.f6 | C0015.f6) + 1750474;
                    } else if (C0015.f6 < 0) {
                        C0014.f3 = 5;
                        iM552 = C0015.m552("ۧۦ۠");
                    } else {
                        iM552 = (C0016.f9 + C0015.f6) ^ (-1755208);
                    }
                    break;
                case 1746877:
                    if (vJPlayerM724 == null) {
                        if (C0013.f2 >= 0) {
                            C0016.m649();
                            str43 = "ۣۦۨ";
                            itM662 = it;
                            it = itM662;
                            iM552 = C0013.m152(str43);
                        } else {
                            iM552 = (C0017.f10 ^ C0013.f2) + 1751487;
                        }
                    } else if (C0013.m114() > 0) {
                        str39 = "ۢۨۢ";
                        iM552 = C0017.m657(str39);
                    } else {
                        str45 = "ۣۨ۠";
                        iM552 = C0014.m221(str45);
                    }
                    break;
                case 1746907:
                    if (C0014.m216(strM394, C0016.m627(m359(), 675, 3, 2639))) {
                        str24 = "ۣۥۧ";
                        iM552 = C0013.m152(str24);
                    } else {
                        iM552 = (C0014.f3 / C0015.f6) + 1749574;
                    }
                    break;
                case 1746908:
                    if (C0014.f3 - (C0015.f6 - 402) <= 0) {
                        C0017.f10 = 36;
                        iM552 = C0013.m152("ۥ۠");
                    } else {
                        str5 = "ۣۨۨ";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1746911:
                    if (C0015.m553() >= 0) {
                        str36 = "ۣۨۢ";
                        iM552 = C0017.m657(str36);
                    } else {
                        iM552 = (C0014.f3 | C0013.f2) + 1750933;
                    }
                    break;
                case 1746935:
                    r8 = 8;
                    r8 = 8;
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        iM552 = C0017.m657("ۣۧ");
                    } else {
                        str15 = "ۦۨۢ";
                        iM552 = C0015.m552(str15);
                    }
                    break;
                case 1746937:
                    iM552 = C0017.f10 - (C0016.f9 + 3434) < 0 ? C0014.m221("۠ۤۢ") : (C0014.f3 / C0016.f9) ^ 1746971;
                    break;
                case 1746966:
                    if (C0016.f9 % (C0016.f9 ^ 7362) <= 0) {
                        C0013.m114();
                        str14 = "ۣۢ";
                        o_0010M702 = o_0010;
                        o_0008M671 = o_0008;
                    } else {
                        str14 = "ۥ۠";
                        o_0010M702 = o_0010;
                        o_0008M671 = o_0008;
                    }
                    o_0010 = o_0010M702;
                    o_0008 = o_0008M671;
                    iM552 = C0013.m152(str14);
                    break;
                case 1746970:
                    iM552 = !C0014.m216(strM394, C0014.m239(m359(), 684, 3, 714)) ? C0017.m657("ۦۤ۠") : (C0013.f2 * C0013.f2) + 1594343;
                    break;
                case 1747649:
                    if (C0015.f6 < 0) {
                        str41 = "ۢۢۡ";
                        iM552 = C0017.m657(str41);
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) + 1754440;
                    }
                    break;
                case 1747653:
                    if (C0014.f3 / (C0014.f3 * (-6692)) != 0) {
                        C0017.f10 = 88;
                        iM552 = C0015.m552("ۣ۠ۧ");
                    } else {
                        str13 = "ۧۤ۠";
                        iM552 = C0015.m552(str13);
                    }
                    break;
                case 1747679:
                    str57 = str55;
                    iM552 = (C0016.f9 / C0017.f10) + 1755370;
                    break;
                case 1747685:
                    if ((C0017.f10 ^ (C0015.f6 / (-2638))) > 0) {
                        str46 = "ۨۥۤ";
                        iM552 = C0013.m152(str46);
                    } else {
                        iM552 = C0014.m221("ۡۨۥ");
                    }
                    break;
                case 1747688:
                case 1755499:
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM552 = C0014.m221("ۦۦۥ");
                    } else {
                        iM552 = (C0015.f6 ^ C0014.f3) + 56699;
                    }
                    break;
                case 1747710:
                    iM552 = C0014.f3 % (C0016.f9 % 4607) <= 0 ? C0016.m643("ۧۤۢ") : (C0017.f10 * C0014.f3) + 1289399;
                    break;
                case 1747713:
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 66;
                        str44 = "۟ۥ۠";
                        iM552 = C0015.m552(str44);
                    } else {
                        iM552 = (C0015.f6 | C0015.f6) ^ (-1755664);
                    }
                    break;
                case 1747745:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        iM552 = C0014.m221("۟ۨ۠");
                    } else {
                        str2 = "ۨۨۧ";
                        z = z2;
                        z2 = z;
                        iM552 = C0014.m221(str2);
                    }
                    break;
                case 1747750:
                    if ((C0015.f6 ^ (C0013.f2 / (-8764))) >= 0) {
                        C0017.m696();
                        str30 = "ۢۤۢ";
                        iM552 = C0017.m657(str30);
                    } else {
                        iM552 = (C0015.f6 - C0017.f10) ^ (-1753125);
                    }
                    break;
                case 1747777:
                    if (C0014.m216(str52, C0014.m239(m359(), 834, 9, 3155))) {
                        strM627 = C0016.m627(m359(), 843, 117, 1986);
                        iM552 = (C0016.f9 - C0014.f3) + 1749698;
                    } else {
                        str29 = "ۨۥۢ";
                        iM552 = C0014.m221(str29);
                    }
                    break;
                case 1747781:
                    C0013.m117(this, str);
                    m365(C0013.m101(this));
                    if (C0014.f3 / (C0013.f2 + 764) <= 0) {
                        C0014.f3 = 75;
                        iM552 = C0013.m152("ۡۦ");
                    } else {
                        iM552 = (C0014.f3 * C0015.f6) ^ (-1840642);
                    }
                    break;
                case 1747837:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 64;
                        str48 = "ۢۡۦ";
                        r8 = r8;
                        iM552 = C0015.m552(str48);
                    } else {
                        iM552 = (C0017.f10 * C0013.f2) + 2074040;
                    }
                    break;
                case 1747867:
                    if (C0013.f2 - (C0017.f10 ^ (-696)) >= 0) {
                        C0016.m649();
                        str13 = "ۦۨۢ";
                        iM552 = C0015.m552(str13);
                    } else {
                        iM552 = (C0013.f2 * C0016.f9) + 1926696;
                    }
                    break;
                case 1747900:
                    str38 = "ۦۥ";
                    iM552 = C0014.m221(str38);
                    break;
                case 1747927:
                    if (C0014.f3 <= 0) {
                        str38 = "ۧۤۧ";
                        iM552 = C0014.m221(str38);
                    } else {
                        iM552 = (C0013.f2 - C0015.f6) + 1753037;
                    }
                    break;
                case 1747931:
                    str28 = "ۣ۟۠";
                    iM552 = C0013.m152(str28);
                    break;
                case 1748609:
                    return;
                case 1748612:
                    iM552 = (C0014.f3 | C0016.f9) + 1752525;
                    break;
                case 1748617:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 85;
                        str2 = "۟ۡۤ";
                        z = z2;
                        z2 = z;
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0016.f9 * C0017.f10) + 1389603;
                    }
                    break;
                case 1748640:
                    str39 = "ۤۨۤ";
                    iM552 = C0017.m657(str39);
                    break;
                case 1748642:
                    C0016.m589(map2, C0017.m697(m359(), 960, 10, 3037), str54);
                    if (C0014.m223() > 0) {
                        str20 = "ۦۣۧ";
                        e = exc;
                        exc = e;
                        iM552 = C0016.m643(str20);
                    } else {
                        str21 = "ۣۥۧ";
                        vJPlayer = vJPlayer2;
                        vJPlayer2 = vJPlayer;
                        iM552 = C0014.m221(str21);
                    }
                    break;
                case 1748643:
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        str9 = "ۤ۠۟";
                        strM632 = str52;
                        str52 = strM632;
                        iM552 = C0015.m552(str9);
                    } else {
                        iM552 = (C0015.f6 * C0017.f10) + 2391767;
                    }
                    break;
                case 1748674:
                    iM552 = (C0016.f9 | C0013.f2) ^ (-1749580);
                    break;
                case 1748675:
                    if (C0015.f6 >= 0) {
                        C0015.f6 = 50;
                        iM552 = C0013.m152("۟۟ۧ");
                    } else {
                        str11 = "ۦۢۦ";
                        concurrentHashMapM406 = concurrentHashMap;
                        concurrentHashMap = concurrentHashMapM406;
                        iM552 = C0013.m152(str11);
                    }
                    break;
                case 1748766:
                    switch (C0016.m581(strM394)) {
                        case 109294:
                            if (C0017.f10 - (C0016.f9 + 3434) < 0) {
                            }
                            break;
                        case 109325:
                            if ((C0015.f6 | C0015.f6 | (-5951)) >= 0) {
                                str38 = "ۤۥۧ";
                                iM552 = C0014.m221(str38);
                            } else {
                                C0015.f6 = 93;
                                str6 = "ۡۥۣ";
                                iM552 = C0014.m221(str6);
                            }
                            break;
                        case 109356:
                            if (C0014.f3 > 0) {
                                str27 = "ۡۥ۟";
                                iM552 = C0014.m221(str27);
                            } else {
                                iM552 = C0017.m657("ۧۤۤ");
                            }
                            break;
                        case 109387:
                            if (C0016.m649() < 0) {
                                str50 = "۟ۦۢ";
                                iM552 = C0017.m657(str50);
                            } else {
                                C0014.m223();
                                iM552 = C0015.m552("ۦ۠۠");
                            }
                            break;
                        case 109418:
                            str2 = "۟ۧ";
                            z = z2;
                            z2 = z;
                            iM552 = C0014.m221(str2);
                            break;
                        case 109449:
                            if (C0014.m223() > 0) {
                                iM552 = (C0015.f6 | C0017.f10) + 1755466;
                            } else {
                                C0017.m696();
                                str23 = "ۢۥ۠";
                                iM552 = C0016.m643(str23);
                            }
                            break;
                        case 109480:
                            iM552 = (C0014.f3 | C0016.f9) + 1752525;
                            break;
                        case 109511:
                            iM552 = (C0017.f10 * C0016.f9) + 1386750;
                            break;
                        case 3351838:
                            if (C0015.f6 < 0) {
                                iM552 = (C0013.f2 ^ C0014.f3) + 1754440;
                            } else {
                                str41 = "ۢۢۡ";
                                iM552 = C0017.m657(str41);
                            }
                            break;
                        case 3620698:
                            iM552 = C0015.m552("ۨ۠ۤ");
                            break;
                        case 112202875:
                            if (C0016.f9 > 0) {
                                iM552 = (C0013.f2 + C0017.f10) ^ 1746486;
                            } else {
                                C0014.m223();
                                iM552 = C0017.m657("ۣۡۧ");
                            }
                            break;
                        case 115991654:
                            if (C0015.m553() < 0) {
                                iM552 = (C0016.f9 % C0014.f3) + 1754897;
                            } else {
                                C0014.f3 = 94;
                                str24 = "ۨۥۥ";
                                iM552 = C0013.m152(str24);
                            }
                            break;
                        case 1224424441:
                            if (C0016.f9 % (C0016.f9 ^ 7362) <= 0) {
                                C0013.m114();
                                str14 = "ۣۢ";
                                o_0010M702 = o_0010;
                                o_0008M671 = o_0008;
                            } else {
                                str14 = "ۥ۠";
                                o_0010M702 = o_0010;
                                o_0008M671 = o_0008;
                            }
                            o_0010 = o_0010M702;
                            o_0008 = o_0008M671;
                            iM552 = C0013.m152(str14);
                            break;
                        default:
                            if (C0017.f10 > 0) {
                            }
                            break;
                    }
                    break;
                case 1748773:
                    if (C0016.m649() < 0) {
                        C0014.m223();
                        iM552 = C0015.m552("ۦ۠۠");
                    } else {
                        str50 = "۟ۦۢ";
                        iM552 = C0017.m657(str50);
                    }
                    break;
                case 1748795:
                    if (C0014.m216(strM394, C0016.m627(m359(), 678, 3, 799))) {
                        str39 = "ۤۨۤ";
                        iM552 = C0017.m657(str39);
                    } else if ((C0013.f2 ^ (C0016.f9 ^ (-4306))) <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۡۤۨ");
                    } else {
                        str8 = "ۢۨۡ";
                        iM552 = C0013.m152(str8);
                    }
                    break;
                case 1748803:
                    r8 = 9;
                    iM552 = C0016.f9 + C0014.f3 + 1750744;
                    break;
                case 1748861:
                    m480(C0017.m724(this));
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 6;
                        iM552 = C0014.m221("ۡۡ۟");
                    } else {
                        iM552 = (C0016.f9 / C0014.f3) + 1752586;
                    }
                    break;
                case 1748889:
                    r8 = 6;
                    r8 = 6;
                    iM552 = C0013.f2 >= 0 ? C0015.m552("۠۟ۤ") : C0013.m152("ۥۢۨ");
                    break;
                case 1748894:
                    m387(C0013.m101(this), 701, 0);
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new p_0015.O_0008(this);
                    this.f3008O_0070 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    str10 = "ۥۥۣ";
                    videoView = videoViewM101;
                    videoViewM101 = videoView;
                    iM552 = C0014.m221(str10);
                    break;
                case 1749571:
                    if (C0013.f2 < 0) {
                        C0015.m553();
                        str47 = "ۤۢ";
                        iM552 = C0016.m643(str47);
                    } else {
                        iM552 = (C0017.f10 - C0016.f9) + 1746496;
                    }
                    break;
                case 1749574:
                    iM552 = (C0013.f2 / C0017.f10) + 1750571;
                    break;
                case 1749577:
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        str54 = strM627;
                        iM552 = C0016.m643("ۥ۟۠");
                    } else {
                        str23 = "ۥۥۧ";
                        str54 = strM627;
                        iM552 = C0016.m643(str23);
                    }
                    break;
                case 1749579:
                    z = false;
                    if (C0014.f3 * C0014.f3 * (-5431) >= 0) {
                        z2 = false;
                        iM552 = C0013.m152("ۣ۟ۧ");
                    } else {
                        str2 = "ۢۦۧ";
                        z2 = z;
                        iM552 = C0014.m221(str2);
                    }
                    break;
                case 1749602:
                    str2 = "۟ۧ";
                    z = z2;
                    z2 = z;
                    iM552 = C0014.m221(str2);
                    break;
                case 1749610:
                    if (C0017.f10 - (C0014.f3 | (-3648)) <= 0) {
                        C0017.f10 = 10;
                        iM552 = C0013.m152("ۨۦۨ");
                    } else {
                        iM552 = C0015.m552("ۤ۟");
                    }
                    break;
                case 1749632:
                    if (!C0014.m216(strM394, C0017.m697(m359(), 663, 3, 1662))) {
                        iM552 = C0016.f9 <= 0 ? C0013.m152("۠ۦۡ") : C0014.m221("ۥ۟ۨ");
                    } else if (C0014.f3 <= 0) {
                        str38 = "ۧۤۧ";
                        iM552 = C0014.m221(str38);
                    } else {
                        iM552 = (C0013.f2 - C0015.f6) + 1753037;
                    }
                    break;
                case 1749636:
                    str24 = "ۣۥۧ";
                    iM552 = C0013.m152(str24);
                    break;
                case 1749637:
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 88;
                        iM552 = C0013.m152("ۣۢۡ");
                    } else {
                        str30 = "ۥۨ۟";
                        iM552 = C0017.m657(str30);
                    }
                    break;
                case 1749638:
                    this.f3019O_0047 = m276();
                    iM552 = C0015.f6 + C0016.f9 + 1750899;
                    break;
                case 1749664:
                    r8 = 4;
                    iM552 = (C0016.f9 - C0013.f2) + 1749733;
                    break;
                case 1749699:
                    iM166 = C0013.m166(livePlayActivityM395);
                    if (C0016.f9 + (C0016.f9 / 107) <= 0) {
                        C0015.f6 = 60;
                        i = iM166;
                        iM552 = C0015.m552("ۤ۟ۥ");
                    } else {
                        str42 = "ۧۨ۠";
                        i = iM166;
                        iM552 = C0016.m643(str42);
                    }
                    break;
                case 1749701:
                    if (C0015.f6 >= 0) {
                        str19 = "۠ۥۨ";
                        iM552 = C0017.m657(str19);
                    } else {
                        iM552 = C0016.m643("ۥۣۨ");
                    }
                    break;
                case 1749729:
                    o_0015.f1427O_0003 = true;
                    if ((C0014.f3 ^ (C0014.f3 | 4653)) > 0) {
                        str34 = "ۢۧ";
                        iM552 = C0013.m152(str34);
                    } else {
                        r4 = r8;
                        iM552 = C0013.m152("ۡۡۢ");
                        r8 = (int) (r4);
                    }
                    break;
                case 1749731:
                    iM552 = (C0017.f10 ^ C0016.f9) + 1754875;
                    break;
                case 1749795:
                    str25 = "ۨ۠۟";
                    r8 = z2 ? 1 : 0;
                    iM552 = C0013.m152(str25);
                    break;
                case 1749826:
                    m464(m346());
                    videoViewM101 = C0013.m101(this);
                    if (videoViewM101 != null) {
                        videoView = videoViewM101;
                        if (C0013.f2 >= 0) {
                            C0015.f6 = 40;
                            str10 = "۟ۨۨ";
                            videoViewM101 = videoView;
                            iM552 = C0014.m221(str10);
                        } else {
                            videoViewM101 = videoView;
                            iM552 = 1751609 + (C0017.f10 % C0015.f6);
                        }
                    } else if (C0014.f3 <= 0) {
                        C0016.f9 = 83;
                        iM552 = C0013.m152("ۦۡ۠");
                    } else {
                        str42 = "ۨۦۥ";
                        iM166 = i;
                        i = iM166;
                        iM552 = C0016.m643(str42);
                    }
                    break;
                case 1749851:
                    iM552 = (C0014.f3 ^ C0016.f9) ^ 1750351;
                    break;
                case 1749852:
                    try {
                        m328(vJPlayerM724);
                        str49 = "ۣۧۤ";
                        iM552 = C0016.m643(str49);
                    } catch (UnsatisfiedLinkError e2) {
                        C0016.m597(e2);
                        if (C0013.m114() <= 0) {
                            C0014.f3 = 28;
                            iM552 = C0017.m657("ۡ۠۟");
                        } else {
                            str24 = "ۨۤۦ";
                            iM552 = C0013.m152(str24);
                        }
                    }
                    break;
                case 1749858:
                    if ((C0017.f10 ^ (C0015.f6 + 1175)) <= 0) {
                        C0016.m649();
                        str50 = "ۣۧ۠";
                        iM552 = C0017.m657(str50);
                    } else {
                        iM552 = C0017.m657("ۢۧۧ");
                    }
                    break;
                case 1750565:
                    O_0005 o_0005M422 = m422(C0014.m260(C0013.m142()));
                    if (o_0005M422 != null) {
                        String strM363 = m363(o_0005M422);
                        String strM408 = m408(o_0005M422);
                        if ((C0013.f2 ^ (C0017.f10 + 2228)) >= 0) {
                            C0016.f9 = 92;
                            str56 = strM363;
                            str57 = strM408;
                            iM552 = C0015.m552("ۤۥۢ");
                        } else {
                            str56 = strM363;
                            str57 = strM408;
                            iM552 = (C0013.f2 * C0013.f2) + 1592474;
                        }
                    } else {
                        iM552 = (C0017.f10 ^ C0016.f9) + 1754875;
                    }
                    break;
                case 1750566:
                    C0013.m106(this, m377(C0013.m115(this), str));
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 38;
                        iM552 = C0016.m643("ۨۤ۟");
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) ^ (-56736);
                    }
                    break;
                case 1750569:
                    iM552 = C0013.f2 + C0016.f9 + 1753585;
                    break;
                case 1750599:
                    this.f3018O_0042 = vJPlayer2;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 48;
                        iM552 = C0016.m643("ۣ۠ۨ");
                    } else {
                        iM552 = (C0014.f3 ^ C0016.f9) + 1753726;
                    }
                    break;
                case 1750624:
                    strM239 = C0014.m239(m359(), 723, 111, 3154);
                    if (C0013.f2 + (C0017.f10 - 8603) >= 0) {
                        C0013.f2 = 40;
                        str34 = "ۥۣۥ";
                        iM552 = C0013.m152(str34);
                    } else {
                        iM552 = (C0015.f6 * C0013.f2) ^ 1993381;
                    }
                    break;
                case 1750630:
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 29;
                        iM552 = C0015.m552("ۨۤۨ");
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) ^ 1750811;
                    }
                    break;
                case 1750632:
                    if (C0016.m649() >= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۨۧ۟");
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) + 1747073;
                    }
                    break;
                case 1750725:
                    r8 = 3;
                    str7 = "۟۟ۡ";
                    iM552 = C0016.m643(str7);
                    break;
                case 1750751:
                    iM552 = C0017.f10 > 0 ? C0017.m657("ۣۨ") : (C0015.f6 % C0014.f3) ^ (-1749690);
                    break;
                case 1750784:
                    m320(C0017.m724(this));
                    if (C0013.f2 - (C0014.f3 / (-5816)) >= 0) {
                        C0016.f9 = 48;
                        iM552 = C0015.m552("ۤۢ۟");
                    } else {
                        iM552 = C0016.m643("ۣۧۨ");
                    }
                    break;
                case 1750785:
                    if (C0013.m157(it)) {
                        O_0028 o_0028 = (O_0028) C0017.m682(concurrentHashMap, (String) C0014.m218(it));
                        C0013.m162(o_0028);
                        m324(m379(o_0028), 1000, C0014.m246());
                        iM552 = (C0015.f6 % C0013.f2) ^ (-1750010);
                    } else if ((C0017.f10 ^ (C0015.f6 + 1175)) <= 0) {
                        C0016.m649();
                        str50 = "ۣۧ۠";
                        iM552 = C0017.m657(str50);
                    } else {
                        iM552 = C0017.m657("ۢۧۧ");
                    }
                    break;
                case 1750786:
                    strM394 = m394(str);
                    C0013.m182(strM394);
                    o_0010M702 = C0017.m702(this);
                    o_0008M671 = C0017.m671(this);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        o_0010 = o_0010M702;
                        o_0008 = o_0008M671;
                        iM552 = C0014.m221("ۨ۟ۢ");
                    } else {
                        str14 = "ۡۤۡ";
                        o_0010 = o_0010M702;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str14);
                    }
                    break;
                case 1750811:
                    if (str57 != null) {
                        o_0015M159 = C0013.m159(this);
                        o_0015M159.f1426O_0002 = str57;
                        o_0015 = o_0015M159;
                        iM552 = C0016.m643("ۣۢۤ");
                    } else if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM552 = C0014.m221("ۦۦۥ");
                    } else {
                        iM552 = (C0015.f6 ^ C0014.f3) + 56699;
                    }
                    break;
                case 1751498:
                    r8 = 1;
                    iM552 = (C0013.f2 / C0016.f9) + 1755371;
                    break;
                case 1751499:
                    if (C0014.f3 > 0) {
                        iM552 = C0017.m657("ۧۤۤ");
                    } else {
                        str27 = "ۡۥ۟";
                        iM552 = C0014.m221(str27);
                    }
                    break;
                case 1751523:
                case 1752644:
                    str23 = "ۤۨۦ";
                    iM552 = C0016.m643(str23);
                    break;
                case 1751531:
                    m387(C0013.m101(this), 701, 0);
                    if (C0013.m115(this) == null) {
                        if (C0015.m553() >= 0) {
                            iM552 = C0013.m152("ۦ۠");
                        } else {
                            str33 = "ۢۡۥ";
                            iM552 = C0016.m643(str33);
                        }
                    } else if (C0015.f6 >= 0) {
                        C0017.f10 = 64;
                        str48 = "ۢۡۦ";
                        r8 = r8;
                        iM552 = C0015.m552(str48);
                    } else {
                        iM552 = (C0017.f10 * C0013.f2) + 2074040;
                    }
                    break;
                case 1751585:
                    String strM633 = C0016.m632(matcher, 2);
                    JSONObject jSONObject2 = new JSONObject();
                    if (C0017.f10 - (C0017.f10 % (-9531)) != 0) {
                        C0013.f2 = 52;
                        jSONObject = jSONObject2;
                        str53 = strM633;
                        iM552 = C0013.m152("ۥۦ");
                    } else {
                        jSONObject = jSONObject2;
                        str53 = strM633;
                        iM552 = (C0016.f9 % C0015.f6) ^ 1751002;
                    }
                    break;
                case 1751589:
                    iM552 = (C0017.f10 * C0016.f9) + 1386750;
                    break;
                case 1751616:
                    if (str57 == null) {
                        str41 = "ۣ۠ۨ";
                        iM552 = C0017.m657(str41);
                    } else if (C0013.f2 % (C0015.f6 ^ 3431) >= 0) {
                        C0016.f9 = 1;
                        str5 = "۟ۧ";
                        iM552 = C0017.m657(str5);
                    } else {
                        iM552 = (C0014.f3 * C0014.f3) + 1435614;
                    }
                    break;
                case 1751623:
                    if ((C0015.f6 | C0015.f6 | 1009) < 0) {
                        str17 = "ۣۧۤ";
                        str18 = str54;
                        str54 = str18;
                        iM552 = C0014.m221(str17);
                    } else {
                        C0015.f6 = 61;
                        str16 = "ۧۢۧ";
                        iM552 = C0014.m221(str16);
                    }
                    break;
                case 1751625:
                    iM552 = C0015.m552("ۨ۠ۤ");
                    break;
                case 1751651:
                    iM552 = (C0015.f6 | C0015.f6) + 1749446;
                    break;
                case 1751655:
                    m413(videoViewM101);
                    vJPlayerM724 = C0017.m724(this);
                    iM552 = C0014.f3 + C0016.f9 + 1745872;
                    break;
                case 1751656:
                    str37 = "۟ۧ۟";
                    iM552 = C0017.m657(str37);
                    break;
                case 1751681:
                    if (C0015.f6 - (C0013.f2 ^ (-8660)) >= 0) {
                        C0014.f3 = 48;
                        str49 = "ۦۥۨ";
                        iM552 = C0016.m643(str49);
                    } else {
                        iM552 = (C0014.f3 / C0013.f2) + 1749853;
                    }
                    break;
                case 1751686:
                    if (C0014.m216(strM394, C0014.m239(m359(), 681, 3, 1499))) {
                        if ((C0015.f6 | (C0014.f3 - 2013)) >= 0) {
                            iM552 = C0017.m657("ۥۢۧ");
                        } else {
                            str38 = "ۤ۟ۥ";
                            iM552 = C0014.m221(str38);
                        }
                    } else if (C0015.f6 >= 0) {
                        C0015.f6 = 62;
                        iM552 = C0016.m643("ۣۢۥ");
                    } else {
                        str31 = "۠۟ۤ";
                        iM552 = C0014.m221(str31);
                    }
                    break;
                case 1751711:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        str8 = "ۤ۟";
                        iM552 = C0013.m152(str8);
                    } else {
                        iM552 = (C0014.f3 | C0017.f10) ^ 1752818;
                    }
                    break;
                case 1751745:
                    if (C0016.f9 > 0) {
                        C0014.m223();
                        iM552 = C0017.m657("ۣۡۧ");
                    } else {
                        iM552 = (C0013.f2 + C0017.f10) ^ 1746486;
                    }
                    break;
                case 1751749:
                    if (C0014.f3 - (C0014.f3 * (-1884)) <= 0) {
                        iM552 = C0017.m657("۟ۦۢ");
                    } else {
                        str3 = "۠ۥۦ";
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1751776:
                    r8 = 2;
                    r8 = 2;
                    iM552 = C0014.f3 / (C0014.f3 + (-9003)) != 0 ? C0015.m552("ۢۨۡ") : (C0015.f6 ^ C0013.f2) + 1752984;
                    break;
                case 1751778:
                    m454(exc, new StringBuilder(C0017.m697(m359(), 983, 14, 836)), 1);
                    str35 = "۟ۦۣ";
                    iM552 = C0017.m657(str35);
                    break;
                case 1752454:
                    try {
                        m387(C0013.m101(this), 701, 0);
                        vJPlayer = new VJPlayer(this);
                        str21 = "ۣۡۥ";
                        vJPlayer2 = vJPlayer;
                        iM552 = C0014.m221(str21);
                    } catch (UnsatisfiedLinkError e3) {
                        m479(1, C0013.m171(m359(), AnalyticsListener.EVENT_RENDERER_READY_CHANGED, 28, 1687));
                        if (C0013.f2 >= 0) {
                            C0017.m696();
                            iM552 = C0017.m657("ۢۦۧ");
                        } else {
                            str44 = "۠ۨۧ";
                            iM552 = C0015.m552(str44);
                        }
                    }
                    break;
                case 1752456:
                    if ((C0017.f10 ^ (C0015.f6 ^ (-2507))) <= 0) {
                        C0017.m696();
                        str35 = "۠ۨ۠";
                        iM552 = C0017.m657(str35);
                    } else {
                        iM552 = C0013.m152("ۥۣۥ");
                    }
                    break;
                case 1752462:
                    if (C0015.f6 % (C0016.f9 ^ (-5668)) >= 0) {
                        C0014.m223();
                        iM552 = C0014.m221("ۧ۟ۧ");
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) ^ 1753601;
                    }
                    break;
                case 1752484:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 40;
                        iM552 = C0015.m552("۟۟ۡ");
                    } else {
                        iM552 = (C0017.f10 | C0015.f6) + 1748619;
                    }
                    break;
                case 1752485:
                    r8 = 5;
                    r8 = 5;
                    if ((C0015.f6 | (C0015.f6 % 696)) >= 0) {
                        str22 = "ۡۨۥ";
                        concurrentHashMapM406 = concurrentHashMap;
                        concurrentHashMap = concurrentHashMapM406;
                        iM552 = C0014.m221(str22);
                    } else {
                        iM552 = (C0015.f6 | C0014.f3) + 1754762;
                    }
                    break;
                case 1752517:
                case 1755498:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        str43 = "ۣۦۨ";
                        itM662 = it;
                        it = itM662;
                        iM552 = C0013.m152(str43);
                    } else {
                        iM552 = (C0017.f10 ^ C0013.f2) + 1751487;
                    }
                    break;
                case 1752555:
                    iM552 = C0014.m221("ۣۡۡ");
                    break;
                case 1752583:
                    if (C0017.m718()) {
                        str41 = "ۣ۠ۨ";
                        iM552 = C0017.m657(str41);
                    } else {
                        m387(C0013.m101(this), 701, 0);
                        if (str56 != null) {
                            p_0023.O_0015 o_0015M1512 = C0013.m159(this);
                            o_0015M1512.f1426O_0002 = str56;
                            o_0015M1512.f1427O_0003 = false;
                            iM552 = C0016.m643("ۦۦۤ");
                        } else if (C0013.m114() <= 0) {
                            C0014.f3 = 29;
                            iM552 = C0015.m552("ۨۤۨ");
                        } else {
                            iM552 = (C0014.f3 / C0017.f10) ^ 1750811;
                        }
                    }
                    break;
                case 1752584:
                    str35 = "ۧۧ";
                    iM552 = C0017.m657(str35);
                    break;
                case 1752586:
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 63;
                        iM552 = C0015.m552("ۨۤ");
                    } else {
                        iM552 = (C0017.f10 / C0016.f9) ^ 1746757;
                    }
                    break;
                case 1752611:
                case 1752732:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۥۣۨ");
                    } else {
                        iM552 = (C0013.f2 % C0013.f2) ^ 1750785;
                    }
                    break;
                case 1752615:
                    if (C0017.f10 - (C0014.f3 * (-624)) <= 0) {
                        C0014.m223();
                        str12 = "ۢۧ";
                        iM552 = C0016.m643(str12);
                    } else {
                        iM552 = (C0017.f10 * C0015.f6) + 692688;
                    }
                    break;
                case 1752643:
                    m477(new p_0005.O_0001(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, str, 3));
                    if ((C0013.f2 | (C0017.f10 % 5331)) >= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۢۡۤ");
                    } else {
                        str16 = "ۨۦۨ";
                        iM552 = C0014.m221(str16);
                    }
                    break;
                case 1752647:
                    if (C0016.m649() >= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۣۨۡ");
                    } else {
                        iM552 = C0015.f6 + C0015.f6 + 57965;
                    }
                    break;
                case 1752677:
                    str26 = "۟ۥۢ";
                    iM552 = C0015.m552(str26);
                    break;
                case 1753418:
                    r4 = 7;
                    if ((C0013.f2 | (C0016.f9 ^ 6044)) >= 0) {
                        C0016.f9 = 29;
                        iM552 = C0013.m152("ۦۡۦ");
                        r8 = 7;
                    } else {
                        iM552 = C0013.m152("ۡۡۢ");
                        r8 = (int) (r4);
                    }
                    break;
                case 1753477:
                    if ((C0015.f6 | C0015.f6 | (-5951)) >= 0) {
                        str38 = "ۤۥۧ";
                        iM552 = C0014.m221(str38);
                    } else {
                        C0015.f6 = 93;
                        str6 = "ۡۥۣ";
                        iM552 = C0014.m221(str6);
                    }
                    break;
                case 1753480:
                    if (C0014.m216(strM394, C0014.m239(m359(), 666, 3, 1858))) {
                        iM552 = (C0016.f9 | C0017.f10) + 1747930;
                    } else if (C0014.f3 <= 0) {
                        C0015.m553();
                        iM552 = C0015.m552("ۥۥۧ");
                    } else {
                        str32 = "ۣۨ۟";
                        o_0017M472 = o_0017;
                        o_0017 = o_0017M472;
                        iM552 = C0017.m657(str32);
                    }
                    break;
                case 1753482:
                    iM552 = (C0016.f9 | C0017.f10) + 1747930;
                    break;
                case 1753483:
                    r8 = 12;
                    iM552 = C0016.m643("ۥ۠۟");
                    break;
                case 1753485:
                    if (C0014.m216(strM394, C0016.m627(m359(), 659, 4, 859))) {
                        str37 = "۟ۧ۟";
                        iM552 = C0017.m657(str37);
                    } else if (C0016.f9 % (C0014.f3 | (-4321)) > 0) {
                        str25 = "ۣۡۡ";
                        r8 = r8;
                        iM552 = C0013.m152(str25);
                    } else {
                        C0014.m223();
                        iM552 = C0017.m657("ۣ۠ۨ");
                    }
                    break;
                case 1753515:
                    try {
                        C0017.m730(jSONObject, C0014.m239(m359(), 977, 6, 2427), 101);
                        str46 = "ۧۡ۟";
                        iM552 = C0013.m152(str46);
                    } catch (Exception e4) {
                        str20 = "ۥۥۤ";
                        
                        iM552 = C0016.m643(str20);
                    }
                    break;
                case 1753570:
                    if (C0017.f10 <= 0) {
                        str26 = "ۣ۠ۢ";
                        iM552 = C0015.m552(str26);
                    } else {
                        iM552 = (C0017.f10 % C0017.f10) ^ 1747930;
                    }
                    break;
                case 1753607:
                    if (C0014.m223() > 0) {
                        C0016.f9 = 75;
                        iM552 = C0017.m657("ۢۧۥ");
                    } else {
                        iM552 = (C0017.f10 ^ C0013.f2) + 1752232;
                    }
                    break;
                case 1753635:
                    if (C0017.f10 - (C0014.f3 / 9438) <= 0) {
                        str37 = "ۨۦۦ";
                        iM552 = C0017.m657(str37);
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) + 1753483;
                    }
                    break;
                case 1753636:
                    iM552 = C0014.f3 <= 0 ? C0017.m657("۠ۢ") : (C0016.f9 - C0017.f10) + 1748067;
                    break;
                case 1753639:
                    if (C0013.f2 + (C0014.f3 - 856) < 0) {
                        str33 = "۟ۨ۠";
                        iM552 = C0016.m643(str33);
                    } else {
                        C0013.f2 = 87;
                        str32 = "ۣۨ۟";
                        o_0017M472 = o_0017;
                        o_0017 = o_0017M472;
                        iM552 = C0017.m657(str32);
                    }
                    break;
                case 1753666:
                    C0016.m616(jSONObject, C0017.m697(m359(), 970, 7, 1661), C0013.m94(map2));
                    if (C0015.f6 % (C0015.f6 | 2095) >= 0) {
                        C0013.f2 = 63;
                        iM552 = C0015.m552("ۢۨۢ");
                    } else {
                        iM552 = (C0013.f2 - C0016.f9) + 1754351;
                    }
                    break;
                case 1753696:
                    iM552 = C0014.m223() <= 0 ? C0013.m152("ۦۨۥ") : (C0015.f6 ^ C0017.f10) + 1751767;
                    break;
                case 1753699:
                    if (C0016.f9 * C0016.f9 * (-8687) < 0) {
                        str40 = "ۧۨۤ";
                        map = map2;
                        str54 = strM239;
                        map2 = map;
                        iM552 = C0013.m152(str40);
                    } else {
                        C0016.m649();
                        str17 = "ۦۦۧ";
                        str18 = strM239;
                        str54 = str18;
                        iM552 = C0014.m221(str17);
                    }
                    break;
                case 1754383:
                    str41 = "ۣ۠ۨ";
                    iM552 = C0017.m657(str41);
                    break;
                case 1754437:
                    if (i < C0013.m166(livePlayActivityM395)) {
                        if (C0017.m696() <= 0) {
                            C0014.f3 = 64;
                            iM552 = C0017.m657("ۦۡۥ");
                        } else {
                            iM552 = (C0016.f9 - C0016.f9) ^ 1746911;
                        }
                    } else if (C0016.f9 * (C0015.f6 % (-1347)) >= 0) {
                        str3 = "۠۠ۡ";
                        iM552 = C0017.m657(str3);
                    } else {
                        iM552 = (C0016.f9 ^ C0017.f10) + 55702;
                    }
                    break;
                case 1754476:
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        str29 = "۠ۥ۠";
                        iM552 = C0014.m221(str29);
                    } else {
                        iM552 = (C0017.f10 - C0015.f6) ^ 1747327;
                    }
                    break;
                case 1754501:
                    if (C0013.f2 >= 0) {
                        iM552 = C0016.m643("ۦۢۧ");
                    } else {
                        str36 = "۟ۢۨ";
                        iM552 = C0017.m657(str36);
                    }
                    break;
                case 1754508:
                    this.f3018O_0042 = null;
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 84;
                        r8 = r8;
                        iM552 = C0016.m643("ۥ۠۟");
                    } else {
                        iM552 = (C0013.f2 - C0013.f2) + 1751711;
                    }
                    break;
                case 1754629:
                    if (C0015.f6 < 0) {
                        C0014.f3 = 5;
                        iM552 = C0015.m552("ۧۦ۠");
                    } else {
                        iM552 = (C0016.f9 + C0015.f6) ^ (-1755208);
                    }
                    break;
                case 1754631:
                    m433(vJPlayer2, str);
                    if (C0016.m649() >= 0) {
                        str7 = "۟۠ۢ";
                        r8 = r8;
                        iM552 = C0016.m643(str7);
                    } else {
                        iM552 = (C0016.f9 | C0014.f3) + 1747906;
                    }
                    break;
                case 1754655:
                    Matcher matcherM240 = C0014.m240(C0014.m191(C0016.m627(m359(), 687, 36, 1101)), str);
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 62;
                        matcher = matcherM240;
                        iM552 = C0013.m152("ۣ۠ۢ");
                    } else {
                        matcher = matcherM240;
                        iM552 = C0015.m552("ۨۤۢ");
                    }
                    break;
                case 1754659:
                    if (str52 != null) {
                        str54 = strM239;
                        iM552 = (C0014.f3 * C0015.f6) + 2184102;
                    } else {
                        str29 = "ۨۥۢ";
                        iM552 = C0014.m221(str29);
                    }
                    break;
                case 1754663:
                    m477(new p_0007.O_0003(o_0017, 5));
                    O_0030 o_0030M428 = m428();
                    p_0007.O_0009 o_0009M290 = m290(o_0030M428);
                    C0014.m202((Handler) m424(o_0009M290), null);
                    C0016.m574((HashMap) m338(o_0009M290));
                    concurrentHashMapM406 = m406(o_0030M428);
                    if (C0014.f3 * (C0016.f9 % 5478) > 0) {
                        str22 = "ۣۧ";
                        r8 = r8;
                        concurrentHashMap = concurrentHashMapM406;
                        iM552 = C0014.m221(str22);
                    } else {
                        C0016.f9 = 13;
                        str11 = "ۣۤۦ";
                        concurrentHashMap = concurrentHashMapM406;
                        iM552 = C0013.m152(str11);
                    }
                    break;
                case 1755338:
                    if (C0015.f6 - (C0015.f6 * (-5207)) >= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۣۨ۠");
                    } else {
                        iM552 = (C0017.f10 - C0014.f3) + 56064;
                    }
                    break;
                case 1755339:
                    if (!C0014.m216(strM394, C0013.m171(m359(), 645, 5, 2233))) {
                        iM552 = (C0016.f9 + C0016.f9) ^ 1748439;
                    } else if (C0016.f9 <= 0) {
                        C0014.f3 = 66;
                        str44 = "۟ۥ۠";
                        iM552 = C0015.m552(str44);
                    } else {
                        iM552 = (C0015.f6 | C0015.f6) ^ (-1755664);
                    }
                    break;
                case 1755340:
                    iM552 = (C0016.f9 ^ (C0014.f3 / (-3808))) <= 0 ? C0013.m152("ۤۤۧ") : C0016.f9 + C0017.f10 + 1749330;
                    break;
                case 1755367:
                    switch (r8) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            if ((C0017.f10 ^ (C0015.f6 / (-2638))) > 0) {
                                iM552 = C0014.m221("ۡۨۥ");
                            } else {
                                str46 = "ۨۥۤ";
                                iM552 = C0013.m152(str46);
                            }
                            break;
                        case 9:
                            if (C0017.f10 / (C0017.f10 | (-187)) < 0) {
                                iM552 = (C0016.f9 | C0013.f2) + 1752456;
                            } else {
                                C0013.f2 = 21;
                                str25 = "ۥۡۢ";
                                r8 = r8;
                                iM552 = C0013.m152(str25);
                            }
                            break;
                        case 10:
                            if (C0015.f6 < 0) {
                                iM552 = (C0016.f9 + C0015.f6) ^ (-1755208);
                            } else {
                                C0014.f3 = 5;
                                iM552 = C0015.m552("ۧۦ۠");
                            }
                            break;
                        case 11:
                            if (C0014.m223() > 0) {
                                iM552 = (C0017.f10 ^ C0013.f2) + 1752232;
                            } else {
                                C0016.f9 = 75;
                                iM552 = C0017.m657("ۢۧۥ");
                            }
                            break;
                        case 12:
                            if (C0013.f2 < 0) {
                                iM552 = (C0017.f10 - C0016.f9) + 1746496;
                            } else {
                                C0015.m553();
                                str47 = "ۤۢ";
                                iM552 = C0016.m643(str47);
                            }
                            break;
                        default:
                            str38 = "ۦۥ";
                            iM552 = C0014.m221(str38);
                            break;
                    }
                    break;
                case 1755368:
                    if (C0014.m223() > 0) {
                        C0017.m696();
                        str23 = "ۢۥ۠";
                        iM552 = C0016.m643(str23);
                    } else {
                        iM552 = (C0015.f6 | C0017.f10) + 1755466;
                    }
                    break;
                case 1755370:
                    m310();
                    if (C0013.m136(str, C0013.m171(m359(), 997, 8, 1684)) || C0013.m136(str, C0016.m627(m359(), AnalyticsListener.EVENT_UPSTREAM_DISCARDED, 7, 464)) || C0013.m136(str, C0013.m171(m359(), 1012, 10, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED)) || C0013.m153(str, C0014.m239(m359(), AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 11, TypedValues.MotionType.TYPE_DRAW_PATH)) || str56 != null) {
                        if ((C0017.f10 ^ (C0015.f6 ^ (-2507))) <= 0) {
                            C0017.m696();
                            str35 = "۠ۨ۠";
                            iM552 = C0017.m657(str35);
                        } else {
                            iM552 = C0013.m152("ۥۣۥ");
                        }
                    } else if ((C0014.f3 ^ (C0015.f6 + 6937)) > 0) {
                        str43 = "ۣۤ۟";
                        itM662 = it;
                        it = itM662;
                        iM552 = C0013.m152(str43);
                    } else {
                        C0015.f6 = 33;
                        str20 = "ۣ۠ۨ";
                        e = exc;
                        exc = e;
                        iM552 = C0016.m643(str20);
                    }
                    break;
                case 1755371:
                    iM552 = (C0014.f3 | (C0015.f6 + 7981)) <= 0 ? C0015.m552("ۧۨۤ") : (C0014.f3 / C0017.f10) + 56506;
                    break;
                case 1755372:
                    if (C0014.m216(strM394, C0013.m171(m359(), 655, 4, 1209))) {
                        if (C0017.f10 <= 0) {
                            C0015.m553();
                            str29 = "۠ۥ۠";
                            iM552 = C0014.m221(str29);
                        } else {
                            iM552 = (C0017.f10 - C0015.f6) ^ 1747327;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0013.f2 = 8;
                        iM552 = C0017.m657("۟ۨ۟");
                    } else {
                        str12 = "ۨ۟ۡ";
                        iM552 = C0016.m643(str12);
                    }
                    break;
                case 1755398:
                    if (C0015.f6 / (C0016.f9 | (-4419)) != 0) {
                        C0015.f6 = 4;
                        iM552 = C0017.m657("ۣۡۡ");
                    } else {
                        iM552 = C0013.m152("ۧۤۢ");
                    }
                    break;
                case 1755401:
                    r8 = 11;
                    r8 = 11;
                    if ((C0015.f6 | (C0013.f2 + 22)) >= 0) {
                        iM552 = C0015.m552("ۣۦۢ");
                    } else {
                        str48 = "ۣۤۤ";
                        iM552 = C0015.m552(str48);
                    }
                    break;
                case 1755402:
                    iM552 = (C0014.f3 | C0017.f10) + 1745996;
                    break;
                case 1755403:
                    if (!C0017.m718()) {
                        m387(C0013.m101(this), 701, 0);
                        C0016.m565(o_0008, o_0010, (((long) C0017.m651(C0013.m177())) * 5000) + 5000);
                        p_0023.O_0015 o_0015M1513 = C0013.m159(this);
                        C0013.m182(o_0015M1513);
                        f2969O_0105 = true;
                        C0013.m106(m395(o_0015M1513), str);
                        if (C0014.f3 > 0) {
                            iM552 = C0017.m657("ۣۨۡ");
                        } else {
                            C0013.m114();
                            str15 = "ۨۧۧ";
                            r8 = r8;
                            iM552 = C0015.m552(str15);
                        }
                    } else if ((C0016.f9 ^ (C0015.f6 + 2362)) <= 0) {
                        C0017.f10 = 21;
                        iM552 = C0013.m152("ۣۨۨ");
                    } else {
                        str14 = "ۣ۠ۢ";
                        o_0010M702 = o_0010;
                        o_0008M671 = o_0008;
                        o_0010 = o_0010M702;
                        o_0008 = o_0008M671;
                        iM552 = C0013.m152(str14);
                    }
                    break;
                case 1755404:
                    if (C0016.m649() < 0) {
                        str24 = "ۦۣ";
                        iM552 = C0013.m152(str24);
                    } else {
                        C0015.f6 = 5;
                        str39 = "ۡۨۡ";
                        iM552 = C0017.m657(str39);
                    }
                    break;
                case 1755433:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        o_0015M159 = o_0015;
                        o_0015 = o_0015M159;
                        iM552 = C0016.m643("ۣۢۤ");
                    } else {
                        iM552 = (C0013.f2 / C0015.f6) + 1755375;
                    }
                    break;
                case 1755434:
                    C0013.m106(livePlayActivityM395, str53);
                    if (C0013.f2 / (C0013.f2 ^ 547) != 0) {
                        C0016.m649();
                        str33 = "ۢۡۥ";
                        iM552 = C0016.m643(str33);
                    } else {
                        iM552 = (C0014.f3 / C0014.f3) ^ 1747866;
                    }
                    break;
                case 1755460:
                    if (C0016.f9 - (C0013.f2 * 8346) <= 0) {
                        C0017.m696();
                        iM552 = C0013.m152("ۦۨ۟");
                    } else {
                        iM552 = (C0013.f2 / C0014.f3) + 1749664;
                    }
                    break;
                case 1755461:
                    if (C0016.f9 * (C0015.f6 % (-1347)) >= 0) {
                        str3 = "۠۠ۡ";
                        iM552 = C0017.m657(str3);
                    } else {
                        iM552 = (C0016.f9 ^ C0017.f10) + 55702;
                    }
                    break;
                case 1755463:
                    if (!C0014.m216(strM394, C0016.m627(m359(), 669, 3, 1894))) {
                        iM552 = (C0014.f3 - C0013.f2) + 1751627;
                    } else if (C0015.m553() >= 0) {
                        C0013.f2 = 85;
                        str2 = "۟ۡۤ";
                        z = z2;
                        z2 = z;
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0016.f9 * C0017.f10) + 1389603;
                    }
                    break;
                case 1755491:
                    if (C0017.f10 / (C0017.f10 | (-187)) < 0) {
                        C0013.f2 = 21;
                        str25 = "ۥۡۢ";
                        r8 = r8;
                        iM552 = C0013.m152(str25);
                    } else {
                        iM552 = (C0016.f9 | C0013.f2) + 1752456;
                    }
                    break;
                case 1755494:
                    if (!C0017.m700(matcher)) {
                        iM552 = C0017.m657("ۣ۠ۨ");
                    } else if (C0016.m649() >= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۨۧ۟");
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) + 1747073;
                    }
                    break;
                case 1755525:
                    map = new HashMap();
                    if (C0016.f9 - (C0013.f2 + 7468) >= 0) {
                        C0015.m553();
                        str40 = "ۤۥۧ";
                        map2 = map;
                        iM552 = C0013.m152(str40);
                    } else {
                        map2 = map;
                        iM552 = (C0013.f2 % C0017.f10) ^ (-1748780);
                    }
                    break;
                case 1755530:
                    if (C0016.f9 % (C0013.f2 - 5468) <= 0) {
                        str55 = null;
                        str56 = str51;
                        iM552 = C0014.m221("ۡۤۡ");
                    } else {
                        str55 = null;
                        str56 = str51;
                        iM552 = (C0016.f9 / C0014.f3) ^ 1747679;
                    }
                    break;
                case 1755553:
                    if (C0015.m553() < 0) {
                        C0014.f3 = 94;
                        str24 = "ۨۥۥ";
                        iM552 = C0013.m152(str24);
                    } else {
                        iM552 = (C0016.f9 % C0014.f3) + 1754897;
                    }
                    break;
                case 1755559:
                case 1755562:
                    return;
                case 1755589:
                    if ((C0015.f6 | (C0014.f3 - 2013)) >= 0) {
                        iM552 = C0017.m657("ۥۢۧ");
                    } else {
                        str38 = "ۤ۟ۥ";
                        iM552 = C0014.m221(str38);
                    }
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:294:0x0787  */
    /* JADX WARN: Code duplicated, block: B:472:0x09be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x09b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x07e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x083c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:513:0x08f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:0x08ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x07ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x0873 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x086a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x079b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x0891 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0888 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x077b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x076f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0794 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x05f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x05c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0838 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0040. Please report as an issue. */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        LinearLayout linearLayoutM118;
        String str6;
        String str7;
        String strM697;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        int iM639 = 0;
        long jM339 = 0;
        String str18 = null;
        int i = 0;
        String strM189 = null;
        LinearLayout linearLayout = null;
        int iM643 = C0016.m643("ۦۣ۠");
        int i2 = 0;
        while (true) {
            switch (iM643) {
                case 56319:
                    if (C0016.f9 + (C0013.f2 * 5374) >= 0) {
                        C0014.f3 = 40;
                        str11 = "ۥ۠ۧ";
                    } else {
                        str11 = "ۧۡ۠";
                    }
                    iM643 = C0014.m221(str11);
                    break;
                case 56352:
                    if (iM639 >= 144 && iM639 <= 153) {
                        int i3 = iM639 - 144;
                        if ((C0015.f6 ^ (C0014.f3 % 969)) >= 0) {
                            C0016.m649();
                            iM643 = C0013.m152("۟ۢۢ");
                            i2 = i3;
                        } else {
                            iM643 = (C0014.f3 * C0016.f9) ^ 1669675;
                            i2 = i3;
                        }
                    } else if (C0017.f10 - (C0014.f3 - 1512) <= 0) {
                        str15 = "ۦ۠۟";
                        iM643 = C0016.m643(str15);
                    } else {
                        iM643 = (C0017.f10 % C0016.f9) + 1750252;
                    }
                    break;
                case 56353:
                    O_0014 o_0014M673 = C0017.m673(this);
                    if (o_0014M673 == null || !m283(o_0014M673)) {
                        iM643 = C0015.m552("ۣۤۧ");
                    } else if (C0015.f6 - (C0016.f9 + 6696) >= 0) {
                        C0014.f3 = 44;
                        iM643 = C0015.m552("ۣۢ");
                    } else {
                        iM643 = C0016.m643("ۧۥۦ");
                    }
                    break;
                case 56415:
                    if ((C0013.f2 ^ (C0016.f9 ^ (-714))) <= 0) {
                        C0013.f2 = 57;
                        iM643 = C0017.m657("ۦۤ۟");
                    } else {
                        iM643 = C0015.m552("ۤۨ");
                    }
                    break;
                case 56417:
                    linearLayoutM118 = linearLayout;
                    iM643 = 1746727 + (C0017.f10 / C0015.f6);
                    linearLayout = linearLayoutM118;
                    break;
                case 56420:
                    iM643 = (C0016.f9 ^ C0017.f10) + 1753725;
                    break;
                case 56445:
                    O_0014 o_0014M674 = C0017.m673(this);
                    if (o_0014M674 != null && m283(o_0014M674)) {
                        iM643 = C0016.f9 <= 0 ? C0014.m221("ۦۣۧ") : (C0017.f10 | C0014.f3) + 55597;
                    } else if ((C0016.f9 ^ (C0013.f2 | 2429)) < 0) {
                        str9 = "۠۠ۦ";
                        iM643 = C0016.m643(str9);
                    } else {
                        str10 = "۠ۤۥ";
                        iM643 = C0016.m643(str10);
                    }
                    break;
                case 56446:
                case 1746692:
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("۟ۡ");
                    } else {
                        iM643 = (C0013.f2 + C0014.f3) ^ 1750613;
                    }
                    break;
                case 56448:
                    if (C0016.f9 - (C0015.f6 * (-8985)) >= 0) {
                        C0016.f9 = 48;
                        iM643 = C0016.m643("ۧۦۧ");
                    } else {
                        iM643 = C0014.m221("ۣ۟ۤ");
                    }
                    break;
                case 56451:
                case 1755562:
                    if (C0013.f2 - (C0014.f3 * (-8914)) <= 0) {
                        C0015.m553();
                        str14 = "ۢۤۦ";
                        iM643 = C0015.m552(str14);
                    } else {
                        iM643 = C0015.m552("ۥۢۧ");
                    }
                    break;
                case 56452:
                case 56538:
                case 1746783:
                case 1746816:
                case 1747685:
                case 1748826:
                case 1748827:
                case 1748833:
                case 1749605:
                case 1749664:
                case 1749670:
                case 1749671:
                case 1750661:
                case 1750756:
                case 1751496:
                case 1751498:
                case 1751654:
                case 1752578:
                case 1752706:
                case 1754380:
                case 1755432:
                    if (C0017.f10 - (C0014.f3 - 1512) <= 0) {
                        str15 = "ۦ۠۟";
                        iM643 = C0016.m643(str15);
                    } else {
                        iM643 = (C0017.f10 % C0016.f9) + 1750252;
                    }
                    break;
                case 56507:
                    O_0014 o_0014M675 = C0017.m673(this);
                    if (o_0014M675 == null || !m283(o_0014M675)) {
                        str16 = "۠ۤۤ";
                        iM643 = C0014.m221(str16);
                    } else if (C0016.m649() >= 0) {
                        iM643 = C0015.m552("ۣۧۤ");
                    } else {
                        str2 = "ۡۤۥ";
                        iM643 = C0014.m221(str2);
                    }
                    break;
                case 56571:
                    O_0014 o_0014M676 = C0017.m673(this);
                    if (o_0014M676 == null || !m283(o_0014M676)) {
                        iM643 = (C0015.f6 | C0013.f2) + 1749091;
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 37;
                        str8 = "ۨۨۨ";
                        iM643 = C0013.m152(str8);
                    } else {
                        iM643 = (C0015.f6 - C0015.f6) ^ 56415;
                    }
                    break;
                case 1746718:
                    iM643 = (C0013.f2 / C0016.f9) + 1752706;
                    break;
                case 1746726:
                    O_0015.f3051O_0063 = 1;
                    O_0015 o_0015M142 = C0013.m142();
                    C0014.m198(o_0015M142);
                    C0017.m678(o_0015M142, C0013.m158(), C0016.m556(), C0014.m259());
                    C0013.m168(C0013.m142());
                    iM643 = C0016.f9 + C0017.f10 + 1745487;
                    break;
                case 1746727:
                    iM643 = (C0017.f10 ^ (C0017.f10 / (-2288))) <= 0 ? C0017.m657("ۧ۟ۤ") : (C0014.f3 + C0014.f3) ^ 1756494;
                    break;
                case 1746750:
                    str8 = "۠۠ۥ";
                    iM643 = C0013.m152(str8);
                    break;
                case 1746755:
                    C0017.m694(keyEvent);
                    iM643 = (C0013.f2 / C0013.f2) + 1750630;
                    break;
                case 1746786:
                    iM643 = (C0013.f2 / C0013.f2) + 1749636;
                    break;
                case 1746851:
                    C0016.m583(this);
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        iM643 = C0017.m657("ۥۣۣ");
                    } else {
                        iM643 = (C0015.f6 + C0017.f10) ^ 1752586;
                    }
                    break;
                case 1746908:
                    iM643 = C0016.f9 + C0016.f9 + 1746981;
                    break;
                case 1746909:
                    if ((C0015.f6 ^ (C0015.f6 ^ 1955)) > 0) {
                        C0014.m223();
                        str16 = "ۨ۠ۡ";
                        iM643 = C0014.m221(str16);
                    } else {
                        iM643 = (C0016.f9 % C0017.f10) + 1748325;
                    }
                    break;
                case 1747648:
                    if (C0014.f3 % (C0016.f9 | 2518) <= 0) {
                        C0016.f9 = 54;
                        iM643 = C0015.m552("۟۟ۤ");
                    } else {
                        iM643 = (C0013.f2 * C0015.f6) + 1447228;
                    }
                    break;
                case 1747650:
                    iM643 = C0015.m552("ۣۤۧ");
                    break;
                case 1747712:
                    if (jM339 <= 0 || C0014.m216(str18, C0014.m214())) {
                        iM643 = (C0013.f2 / C0013.f2) + 1749636;
                    } else {
                        m275(m327(C0016.m582()), 0.0f);
                        m296(m327(C0016.m582()), jM339);
                        C0013.m131(m421(C0016.m582()), m348((int) (1000 * jM339)));
                        m305(C0016.m582());
                        iM643 = (C0013.f2 - C0014.f3) + 1752641;
                    }
                    break;
                case 1747808:
                    if (!m357()) {
                        p_0033.O_0009 o_0009M260 = C0014.m260(C0013.m142());
                        if (o_0009M260 != null && m404(o_0009M260) && C0017.m732(C0013.m177())) {
                            iM643 = C0013.f2 + (C0014.f3 % 6155) <= 0 ? C0014.m221("ۢۢۦ") : (C0016.f9 * C0013.f2) + 1923784;
                        } else if ((C0016.f9 ^ (C0013.f2 - 8516)) >= 0) {
                            C0015.f6 = 77;
                            str5 = "ۢۧۤ";
                            iM643 = C0015.m552(str5);
                        } else {
                            iM643 = C0016.m643("ۦۤۨ");
                        }
                    } else if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("۟ۡ");
                    } else {
                        iM643 = (C0013.f2 + C0014.f3) ^ 1750613;
                    }
                    break;
                case 1747809:
                    if (!m357()) {
                        p_0033.O_0009 o_0009M261 = C0014.m260(C0013.m142());
                        if (o_0009M261 == null || !m404(o_0009M261) || !C0017.m732(C0013.m177())) {
                            iM643 = (C0013.f2 | C0015.f6) ^ (-1747457);
                        } else if ((C0013.f2 | (C0015.f6 % 4520)) >= 0) {
                            iM643 = C0015.m552("ۣۢۧ");
                        } else {
                            str15 = "ۣۣۨ";
                            iM643 = C0016.m643(str15);
                        }
                    } else if (C0013.f2 - (C0014.f3 * (-8914)) <= 0) {
                        C0015.m553();
                        str14 = "ۢۤۦ";
                        iM643 = C0015.m552(str14);
                    } else {
                        iM643 = C0015.m552("ۥۢۧ");
                    }
                    break;
                case 1747841:
                    C0013.m131(C0014.m241(this), C0013.m179(C0013.m95(this)));
                    C0013.m107(C0014.m241(this), 0);
                    O_0008 o_0008M671 = C0017.m671(this);
                    O_0010 o_0010M130 = C0013.m130(this);
                    C0017.m690(o_0008M671, o_0010M130);
                    C0016.m565(o_0008M671, o_0010M130, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("۟ۤۨ");
                    } else {
                        str = "ۨۨۨ";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1747865:
                    if (C0017.m712(this)) {
                        iM643 = (C0016.f9 % C0017.f10) + 1750121;
                    } else {
                        m305(C0016.m582());
                        C0017.m681();
                        iM643 = (C0017.f10 ^ (C0014.f3 | 7654)) <= 0 ? C0016.m643("۠۠ۥ") : C0017.m657("۟۠۟");
                    }
                    break;
                case 1747898:
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 49;
                        str = "۠۟";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = C0014.m221("ۣۣۥ");
                    }
                    break;
                case 1748643:
                    iM643 = (C0013.f2 | C0015.f6) ^ (-1747457);
                    break;
                case 1748734:
                    C0017.m681();
                    if (C0014.f3 > 0) {
                        str7 = "ۣۡۢ";
                        iM643 = C0013.m152(str7);
                    } else {
                        C0014.m223();
                        iM643 = C0016.m643("ۧۥۦ");
                    }
                    break;
                case 1748767:
                    if (iM639 < 7 || iM639 > 16) {
                        iM643 = C0016.f9 * (C0015.f6 ^ (-6297)) <= 0 ? C0016.m643("ۦ۠ۥ") : (C0017.f10 - C0014.f3) + 56094;
                    } else {
                        i = iM639 - 7;
                        iM643 = (C0016.f9 - C0015.f6) + 1748605;
                    }
                    break;
                case 1748770:
                    iM643 = C0016.f9 * (C0013.f2 | 8850) >= 0 ? C0013.m152("۟ۦۣ") : C0014.m221("ۣۢ۠");
                    break;
                case 1748801:
                    if ((C0016.f9 ^ (C0013.f2 | 2429)) < 0) {
                        str10 = "۠ۤۥ";
                        iM643 = C0016.m643(str10);
                    } else {
                        str9 = "۠۠ۦ";
                        iM643 = C0016.m643(str9);
                    }
                    break;
                case 1748834:
                    if (C0013.m113(C0013.m177())) {
                        C0014.m234(this);
                        iM643 = (C0015.f6 / C0015.f6) + 1746726;
                    } else if (C0014.m223() <= 0) {
                        C0015.f6 = 55;
                        iM643 = C0015.m552("ۦۦۦ");
                    } else {
                        iM643 = (C0013.f2 | C0017.f10) + 1746988;
                    }
                    break;
                case 1748857:
                    linearLayoutM118 = C0013.m118(C0013.m142());
                    if (linearLayoutM118 == null) {
                        iM643 = 1746727 + (C0017.f10 / C0015.f6);
                        linearLayout = linearLayoutM118;
                    } else if ((C0016.f9 ^ (C0017.f10 / (-1892))) <= 0) {
                        C0017.f10 = 39;
                        iM643 = C0016.m643("ۣۧۨ");
                        linearLayout = linearLayoutM118;
                    } else {
                        str6 = "ۦۡۥ";
                        iM643 = C0014.m221(str6);
                        linearLayout = linearLayoutM118;
                    }
                    break;
                case 1749636:
                    if (C0016.f9 > 0) {
                        iM643 = (C0014.f3 ^ C0016.f9) + 55541;
                    }
                    break;
                case 1749637:
                    C0014.m209(this);
                    if (C0013.m143(m459(C0016.m582()))) {
                        C0017.m675(m459(C0016.m582()));
                        if ((C0015.f6 ^ (C0017.f10 + 5718)) >= 0) {
                            iM643 = C0016.m643("ۣۤ۟");
                        } else {
                            str3 = "ۧۨۤ";
                            iM643 = C0014.m221(str3);
                        }
                    } else if (C0017.f10 - (C0014.f3 - 1512) <= 0) {
                        str15 = "ۦ۠۟";
                        iM643 = C0016.m643(str15);
                    } else {
                        iM643 = (C0017.f10 % C0016.f9) + 1750252;
                    }
                    break;
                case 1749668:
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 56;
                        iM643 = C0014.m221("ۦۡۥ");
                    } else {
                        iM643 = (C0013.f2 | C0013.f2) + 56932;
                    }
                    break;
                case 1749700:
                case 1751712:
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        str10 = "ۣۢۤ";
                        iM643 = C0016.m643(str10);
                    } else {
                        iM643 = (C0014.f3 ^ C0015.f6) + 1753941;
                    }
                    break;
                case 1749701:
                    C0016.m569(this);
                    if (C0013.m143(m459(C0016.m582()))) {
                        C0017.m675(m459(C0016.m582()));
                        if (C0015.f6 - (C0017.f10 * 7514) >= 0) {
                            C0016.f9 = 21;
                            iM643 = C0017.m657("۠ۦ۟");
                        } else {
                            iM643 = (C0015.f6 % C0017.f10) + 1750536;
                        }
                    } else if (C0017.f10 - (C0014.f3 - 1512) <= 0) {
                        str15 = "ۦ۠۟";
                        iM643 = C0016.m643(str15);
                    } else {
                        iM643 = (C0017.f10 % C0016.f9) + 1750252;
                    }
                    break;
                case 1749761:
                    if (C0017.f10 / (C0013.f2 + 7177) != 0) {
                        C0014.f3 = 44;
                        iM643 = C0014.m221("ۤۨ");
                    } else {
                        iM643 = (C0014.f3 % C0013.f2) + 1749502;
                    }
                    break;
                case 1749822:
                    iM643 = (C0014.f3 * C0013.f2) ^ (-1691834);
                    break;
                case 1749851:
                    str9 = "ۣۢۦ";
                    iM643 = C0016.m643(str9);
                    break;
                case 1750535:
                    if (iM639 != 167) {
                        strM697 = C0017.m697(m359(), 1061, 2, 2442);
                        if (C0016.m649() >= 0) {
                            C0017.f10 = 24;
                            iM643 = C0017.m657("ۦۨۦ");
                            str18 = strM697;
                        } else {
                            iM643 = (-1755559) ^ (C0017.f10 | C0015.f6);
                            str18 = strM697;
                        }
                    } else if (C0017.f10 > 0) {
                        str2 = "ۡۡۨ";
                        iM643 = C0014.m221(str2);
                    } else {
                        iM643 = (C0015.f6 - C0017.f10) + 58167;
                    }
                    break;
                case 1750563:
                    O_0014 o_0014M677 = C0017.m673(this);
                    if (o_0014M677 == null || !m283(o_0014M677)) {
                        if (C0015.f6 < 0) {
                            C0016.f9 = 16;
                            str17 = "ۥ۠ۨ";
                            iM643 = C0017.m657(str17);
                        } else {
                            str16 = "ۡۧ۟";
                            iM643 = C0014.m221(str16);
                        }
                    } else if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("ۣۢۦ");
                    } else {
                        iM643 = C0016.f9 + C0017.f10 + 1748405;
                    }
                    break;
                case 1750565:
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        iM643 = C0015.m552("ۧۨۤ");
                        i = i2;
                    } else {
                        iM643 = (C0015.f6 | C0016.f9) ^ (-1753116);
                        i = i2;
                    }
                    break;
                case 1750569:
                    iM643 = C0015.m552("ۦۣ۠");
                    break;
                case 1750596:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 9;
                        iM643 = C0014.m221("ۣۤۥ");
                    } else {
                        str11 = "ۡۦۦ";
                        iM643 = C0014.m221(str11);
                    }
                    break;
                case 1750631:
                    return super.dispatchKeyEvent(keyEvent);
                case 1750663:
                    if (C0017.m712(this)) {
                        if (C0016.f9 % (C0013.f2 * (-9459)) <= 0) {
                            str3 = "۟ۡۧ";
                            iM643 = C0014.m221(str3);
                        } else {
                            iM643 = (C0016.f9 % C0013.f2) + 56305;
                        }
                    } else if ((C0014.f3 | (C0013.f2 ^ 9829)) >= 0) {
                        C0013.f2 = 83;
                        iM643 = C0013.m152("ۣۤ");
                    } else {
                        str4 = "ۣۧۤ";
                        iM643 = C0013.m152(str4);
                    }
                    break;
                case 1750664:
                    if ((C0014.f3 ^ (C0016.f9 ^ 5936)) <= 0) {
                        C0016.m649();
                        iM643 = C0014.m221("۠ۤۤ");
                    } else {
                        iM643 = (C0014.f3 % C0016.f9) + 56330;
                    }
                    break;
                case 1750687:
                    C0014.m234(this);
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("ۧۢۤ");
                    } else {
                        strM697 = str18;
                        iM643 = C0017.m657("ۦۨۦ");
                        str18 = strM697;
                    }
                    break;
                case 1750780:
                    m305(C0016.m582());
                    C0017.m681();
                    iM643 = (C0014.f3 | C0016.f9) ^ 1753593;
                    break;
                case 1751622:
                    if (C0016.f9 % (C0013.f2 * (-9459)) <= 0) {
                        str3 = "۟ۡۧ";
                        iM643 = C0014.m221(str3);
                    } else {
                        iM643 = (C0016.f9 % C0013.f2) + 56305;
                    }
                    break;
                case 1751684:
                    C0017.m681();
                    str13 = "ۤۤ";
                    iM643 = C0016.m643(str13);
                    break;
                case 1751744:
                    C0014.m252(C0014.m219(), 1);
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        iM643 = C0017.m657("ۣۣۥ");
                    } else {
                        iM643 = (C0016.f9 % C0016.f9) ^ 1752581;
                    }
                    break;
                case 1751772:
                    iM643 = (C0013.f2 - C0015.f6) + 1750375;
                    break;
                case 1752520:
                    if (C0015.f6 < 0) {
                        str16 = "ۡۧ۟";
                        iM643 = C0014.m221(str16);
                    } else {
                        C0016.f9 = 16;
                        str17 = "ۥ۠ۨ";
                        iM643 = C0017.m657(str17);
                    }
                    break;
                case 1752550:
                    if (C0017.f10 <= 0) {
                        iM643 = C0015.m552("ۥ۠");
                    } else {
                        str16 = "۟ۡۥ";
                        iM643 = C0014.m221(str16);
                    }
                    break;
                case 1752554:
                    m305(C0016.m582());
                    C0017.m681();
                    str13 = "ۤۨ۠";
                    iM643 = C0016.m643(str13);
                    break;
                case 1752581:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 58;
                        str7 = "ۤۨ۠";
                        iM643 = C0013.m152(str7);
                    } else {
                        iM643 = (C0015.f6 - C0014.f3) ^ (-1747556);
                    }
                    break;
                case 1752612:
                    if ((C0016.f9 ^ (C0013.f2 / 907)) <= 0) {
                        C0016.f9 = 73;
                        iM643 = C0017.m657("ۤۡ");
                    } else {
                        iM643 = (C0016.f9 / C0016.f9) + 1748826;
                    }
                    break;
                case 1753418:
                    O_0014 o_0014M678 = C0017.m673(this);
                    if (o_0014M678 == null || !m283(o_0014M678)) {
                        if (C0016.f9 + (C0013.f2 * 5374) >= 0) {
                            C0014.f3 = 40;
                            str11 = "ۥ۠ۧ";
                        } else {
                            str11 = "ۧۡ۠";
                        }
                        iM643 = C0014.m221(str11);
                    } else if (C0013.f2 + C0016.f9 + 1921 <= 0) {
                        C0017.m696();
                        iM643 = C0016.m643("ۣ۠ۦ");
                    } else {
                        iM643 = (C0013.f2 / C0015.f6) + 1747898;
                    }
                    break;
                case 1753419:
                    if (C0016.f9 * (C0015.f6 ^ (-6297)) <= 0) {
                    }
                    break;
                case 1753479:
                    if (C0016.f9 <= 0) {
                        str12 = "ۦۢۤ";
                        iM643 = C0014.m221(str12);
                    } else {
                        iM643 = (C0016.f9 ^ C0017.f10) ^ 1747214;
                    }
                    break;
                case 1753482:
                    C0016.m609(linearLayout, 393216);
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        iM643 = C0017.m657("ۣۡۢ");
                    } else {
                        iM643 = (C0016.f9 | C0013.f2) + 1746728;
                    }
                    break;
                case 1753539:
                    iM639 = C0016.m639(keyEvent);
                    if (C0017.m694(keyEvent) == 0) {
                        jM339 = m339(C0013.m101(this)) / 1000;
                        if (iM639 == 66) {
                            iM643 = C0016.f9 + C0016.f9 + 1746981;
                        } else if (iM639 != 82) {
                            if (iM639 != 166) {
                                iM643 = (C0017.f10 | (C0015.f6 + (-401))) >= 0 ? C0017.m657("ۣۢۦ") : C0017.m657("ۣۣ۟");
                            } else if (C0015.f6 / (C0013.f2 ^ (-4111)) == 0) {
                                C0016.f9 = 99;
                                str4 = "ۣۧ";
                                iM643 = C0013.m152(str4);
                            } else {
                                iM643 = (C0014.f3 ^ C0013.f2) + 1754373;
                            }
                        } else if (C0014.f3 % (C0015.f6 | (-3689)) <= 0) {
                            iM643 = C0013.m152("۠ۦۥ");
                        } else {
                            str12 = "ۣۣۧ";
                            iM643 = C0014.m221(str12);
                        }
                    } else if (C0017.f10 <= 0) {
                        iM643 = C0015.m552("ۥ۠");
                    } else {
                        str16 = "۟ۡۥ";
                        iM643 = C0014.m221(str16);
                    }
                    break;
                case 1753541:
                    if (C0015.f6 / (C0013.f2 ^ (-4111)) == 0) {
                        C0016.f9 = 99;
                        str4 = "ۣۧ";
                        iM643 = C0013.m152(str4);
                    } else {
                        iM643 = (C0014.f3 ^ C0013.f2) + 1754373;
                    }
                    break;
                case 1753569:
                    iM643 = C0015.m552("ۤۡ");
                    break;
                case 1753578:
                    if (jM339 > 0 && !C0014.m216(str18, C0014.m214())) {
                        m275(m327(C0016.m582()), 0.0f);
                        m296(m327(C0016.m582()), jM339);
                        C0013.m131(m421(C0016.m582()), m348((int) (1000 * jM339)));
                        m305(C0016.m582());
                        iM643 = C0013.m152("ۣۡ۠");
                    } else {
                        str9 = "ۣۢۦ";
                        iM643 = C0016.m643(str9);
                    }
                    break;
                case 1753631:
                    this.f2974O_0008 = (C0013.m95(this) * 10) + i;
                    strM189 = C0014.m189(C0013.m177());
                    if (!C0016.m584(strM189) && C0016.m567(C0014.m240(C0017.m661(), strM189))) {
                        str5 = "ۣۧۨ";
                        iM643 = C0015.m552(str5);
                    } else if (C0016.f9 <= 0) {
                        str12 = "ۦۢۤ";
                        iM643 = C0014.m221(str12);
                    } else {
                        iM643 = (C0016.f9 ^ C0017.f10) ^ 1747214;
                    }
                    break;
                case 1753666:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        iM643 = C0017.m657("ۡۦۧ");
                    } else {
                        iM643 = (C0017.f10 * C0015.f6) + 2387929;
                    }
                    break;
                case 1753697:
                    if (C0014.f3 % (C0015.f6 | (-3689)) <= 0) {
                        iM643 = C0013.m152("۠ۦۥ");
                    } else {
                        str12 = "ۣۣۧ";
                        iM643 = C0014.m221(str12);
                    }
                    break;
                case 1753700:
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 90;
                        str6 = "ۡۡ";
                        linearLayoutM118 = linearLayout;
                        iM643 = C0014.m221(str6);
                        linearLayout = linearLayoutM118;
                    } else {
                        iM643 = C0013.m152("ۢۢ۠");
                    }
                    break;
                case 1754438:
                    if (C0013.m113(C0013.m177())) {
                        C0016.m583(this);
                        if (C0017.f10 <= 0) {
                            C0014.m223();
                            iM643 = C0015.m552("ۦ۟ۤ");
                        } else {
                            iM643 = (C0016.f9 + C0016.f9) ^ 1747380;
                        }
                    } else {
                        iM643 = (C0015.f6 * C0015.f6) + 1150062;
                    }
                    break;
                case 1754473:
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 55;
                        iM643 = C0015.m552("ۦۦۦ");
                    } else {
                        iM643 = (C0013.f2 | C0017.f10) + 1746988;
                    }
                    break;
                case 1754504:
                    str17 = "ۤ۟ۥ";
                    iM643 = C0017.m657(str17);
                    break;
                case 1754508:
                    C0016.m579(C0014.m241(this), C0017.m723(strM189));
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM643 = C0016.m643("ۨۢۡ");
                    } else {
                        iM643 = (C0017.f10 % C0016.f9) + 1747462;
                    }
                    break;
                case 1754561:
                    iM643 = (C0015.f6 * C0015.f6) + 1150062;
                    break;
                case 1754564:
                    iM643 = (C0015.f6 | C0013.f2) + 1749091;
                    break;
                case 1754568:
                    if ((C0017.f10 ^ (C0017.f10 / (-6097))) <= 0) {
                        C0014.f3 = 81;
                        str13 = "ۤۤ";
                        iM643 = C0016.m643(str13);
                    } else {
                        iM643 = (C0015.f6 * C0015.f6) ^ 1284247;
                    }
                    break;
                case 1754600:
                    if ((C0016.f9 ^ (C0013.f2 - 8516)) >= 0) {
                        C0015.f6 = 77;
                        str5 = "ۢۧۤ";
                        iM643 = C0015.m552(str5);
                    } else {
                        iM643 = C0016.m643("ۦۤۨ");
                    }
                    break;
                case 1754658:
                    if (C0017.f10 > 0) {
                        str2 = "ۡۡۨ";
                        iM643 = C0014.m221(str2);
                    } else {
                        iM643 = (C0015.f6 - C0017.f10) + 58167;
                    }
                    break;
                case 1754659:
                    if (C0017.f10 + (C0013.f2 % (-130)) > 0) {
                        str14 = "۟ۢۢ";
                        iM643 = C0015.m552(str14);
                    } else {
                        C0014.f3 = 2;
                        iM643 = C0013.m152("ۣۡ۠");
                    }
                    break;
                case 1755431:
                    str9 = "ۦۡ";
                    iM643 = C0016.m643(str9);
                    break;
                case 1755494:
                    str16 = "۠ۤۤ";
                    iM643 = C0014.m221(str16);
                    break;
                case 1755556:
                    switch (iM639) {
                        case 19:
                            if (C0015.f6 / (C0013.f2 ^ (-4111)) == 0) {
                                iM643 = (C0014.f3 ^ C0013.f2) + 1754373;
                            } else {
                                C0016.f9 = 99;
                                str4 = "ۣۧ";
                                iM643 = C0013.m152(str4);
                            }
                            break;
                        case 20:
                            if (C0017.f10 > 0) {
                                iM643 = (C0015.f6 - C0017.f10) + 58167;
                            } else {
                                str2 = "ۡۡۨ";
                                iM643 = C0014.m221(str2);
                            }
                            break;
                        case 21:
                            str9 = "ۦۡ";
                            iM643 = C0016.m643(str9);
                            break;
                        case 22:
                            iM643 = C0015.m552("ۤۡ");
                            break;
                        case 23:
                            iM643 = C0016.f9 + C0016.f9 + 1746981;
                            break;
                        default:
                            if ((C0015.f6 ^ (C0015.f6 ^ 1955)) > 0) {
                                iM643 = (C0016.f9 % C0017.f10) + 1748325;
                            } else {
                                C0014.m223();
                                str16 = "ۨ۠ۡ";
                                iM643 = C0014.m221(str16);
                            }
                            break;
                    }
                    break;
                case 1755589:
                    iM643 = (C0016.f9 % C0017.f10) + 1750121;
                    break;
                case 1755624:
                    return true;
                default:
                    break;
            }
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int iM643 = C0016.m643("ۤۦۦ");
        while (true) {
            switch (iM643) {
                case 1747775:
                    return;
                case 1750690:
                    super.finish();
                    if (C0016.m649() >= 0) {
                    }
                    iM643 = C0017.m657("ۣ۠ۢ");
                    break;
                case 1751587:
                    if ((C0015.f6 ^ (C0017.f10 / TbsReaderView.ReaderCallback.READER_PDF_LIST)) < 0) {
                        iM643 = (C0015.f6 ^ C0016.f9) + 1752417;
                    } else {
                        C0014.f3 = 9;
                        iM643 = C0013.m152("ۣۣۧ");
                    }
                    break;
                case 1751716:
                    m341(C0013.m101(this));
                    if (C0016.f9 > 0) {
                        iM643 = C0014.f3 + C0017.f10 + 1749306;
                    } else {
                        C0017.m696();
                        iM643 = C0017.m657("ۤۦۦ");
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:104:0x0467. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x036b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:86:0x041f. Please report as an issue. */
    @Override // com.github.tvbox.osc.base.O_0001
    public final void init() {
        boolean z = false;
        Bitmap bitmapM124 = null;
        int i = 0;
        O_0001 o_0001M344 = m344(this);
        O_0012 o_0012M360 = m360();
        int i2 = 1616;
        loopI2: while (true) {
            i2 ^= 1633;
            switch (i2) {
                case 14:
                    break loopI2;
                case 49:
                    i2 = o_0012M360 == null ? 1709 : 1678;
                    break;
                case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                    synchronized (O_0012.class) {
                        try {
                            O_0012 o_0012M361 = m360();
                            int i3 = 1740;
                            loopI3: while (true) {
                                i3 ^= 1757;
                                switch (i3) {
                                    case 17:
                                        i3 = o_0012M361 == null ? 1833 : 1802;
                                        break;
                                    case 54:
                                        break loopI3;
                                    case 471:
                                        break loopI3;
                                    case TbsListener.ErrorCode.INFO_CODE_MINIQB /* 500 */:
                                        O_0012 o_0012 = new O_0012();
                                        o_0012.f1606O_0001 = o_0001M344;
                                        boolean zM364 = m364();
                                        int i4 = 1864;
                                        loopI4: while (true) {
                                            i4 ^= 1881;
                                            switch (i4) {
                                                case 17:
                                                    i4 = zM364 ? 48736 : 48705;
                                                    break;
                                                case 47384:
                                                    HashMap map = new HashMap();
                                                    Boolean boolM270 = C0014.m270();
                                                    C0016.m589(map, C0016.m627(m359(), 1063, 22, 2886), boolM270);
                                                    C0016.m589(map, C0014.m239(m359(), 1085, 21, 2179), boolM270);
                                                    m423(map);
                                                    m453(o_0001M344, new p_0056.O_0007());
                                                    break loopI4;
                                                case 47417:
                                                    int i5 = 48767;
                                                    loopI5: while (true) {
                                                        i5 ^= 48784;
                                                        switch (i5) {
                                                            case 14:
                                                                break loopI5;
                                                            case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                                                                i5 = 48798;
                                                                continue;
                                                            default:
                                                                continue;
                                                        }
                                                    }

                                                case 47483:
                                                    break loopI4;
                                                default:
                                                    break loopI4;
                                            }
                                        }

                                        int i6 = 48891;
                                        loopI6: while (true) {
                                            i6 ^= 48908;
                                            switch (i6) {
                                                case 22:
                                                    break loopI6;
                                                case 503:
                                                    i6 = 48922;
                                                    continue;
                                                default:
                                                    continue;
                                            }
                                        }
                                        break loopI3;
                                    default:
                                        break loopI3;
                                }
                            }

                        } catch (Throwable th) {
                            int i7 = 49666;
                            while (true) {
                                i7 ^= 49683;
                                switch (i7) {
                                    case 17:
                                        i7 = 49697;
                                        break;
                                    case 50:
                                        throw th;
                                }
                            }
                        }
                    }

                    int i8 = 49790;
                    loopI8: while (true) {
                        i8 ^= 49807;
                        switch (i8) {
                            case 18:
                                break loopI8;
                            case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                                i8 = 49821;
                                continue;
                            default:
                                continue;
                        }
                    }
                    break loopI2;
                case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                    break loopI2;
                default:
                    break loopI2;
            }
        }

        m303(this, true, C0013.m129(C0013.m137(this)));
        f2964O_0117 = C0013.m181(this, R.drawable.shape_channel_group_recycleview_item_selected);
        f2965O_0126 = new ColorDrawable(0);
        f2966O_0113 = C0014.m249(m291(this), R.color.color_FFFFFF_80);
        f2967O_0046 = m326(this);
        f2968O_0074 = -1;
        this.f3002O_0050 = C0014.m199(m291(this));
        O_0056 o_0056 = new O_0056(this);
        o_0056.f3320O_0002 = false;
        o_0056.f3332O_0011 = new p_0015.O_0001(o_0056, 18);
        o_0056.f3333O_0015 = new O_0008(o_0056, 2);
        C0014.m271(o_0056, R.layout.dialog_update_app);
        o_0056.f3319O_0001 = this;
        C0014.m245(o_0056, false);
        StringBuilder sb = new StringBuilder();
        C0013.m174(sb, C0014.m222(this, C0014.m243()));
        C0017.m716(sb, C0014.m239(m359(), 1106, 1, 2442));
        O_0056.f3316O_0016 = C0014.m231(sb);
        m477(new O_0023(o_0056, 0));
        p_0042.O_0001 o_0001M386 = m386();
        p_0042.O_0005 o_0005 = (p_0042.O_0005) m399(o_0001M386);
        int i9 = 49914;
        loopI9: while (true) {
            i9 ^= 49931;
            switch (i9) {
                case 497:
                    i9 = o_0005 != null ? 50658 : 50627;
                    break;
                case 1711:
                    break loopI9;
                case 1736:
                    while (true) {
                        int iM478 = m478();
                        App appM279 = m279();
                        p_0042.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new p_0042.O_0005(iM478);
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1064O_0012 = false;
                        ArrayList arrayList = new ArrayList();
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1066O_0013 = arrayList;
                        ArrayList arrayList2 = new ArrayList();
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1067O_0004 = arrayList2;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1068O_0011 = null;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1070O_0016 = null;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1063O_0007 = appM279;
                        String strM697 = C0017.m697(m359(), 1107, 1, 2299);
                        String strM171 = C0013.m171(m359(), 1108, 9, 2571);
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, strM697, R.raw.index, strM171));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0017.m697(m359(), 1117, 11, 1003), R.raw.index, strM171));
                        String strM239 = C0014.m239(m359(), 1128, 10, 1242);
                        String strM2310 = C0014.m239(m359(), 1138, 8, 1733);
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, strM239, R.raw.style, strM2310));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0016.m627(m359(), 1146, 7, 2146), R.raw.ui, strM2310));
                        String strM698 = C0017.m697(m359(), 1153, 10, 2572);
                        String strM627 = C0016.m627(m359(), 1163, 24, 1820);
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, strM698, R.raw.jquery, strM627));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0013.m171(m359(), 1187, 10, 2655), R.raw.script, strM627));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0013.m171(m359(), 1197, 12, 867), R.mipmap.app_icon, C0017.m697(m359(), 1209, 12, 1285)));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0013.m171(m359(), 1221, 9, 2976), R.raw.prism, strM627));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0017.m697(m359(), 1230, 20, 2819), R.raw.prism_javascript, strM627));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0014.m239(m359(), 1250, 19, 2807), R.raw.prism_tomorrow, strM2310));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0016.m627(m359(), 1269, 17, 2468), R.raw.prism_numbers, strM627));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0017.m697(m359(), 1286, 23, 2370), R.raw.prism_line_numbers, strM2310));
                        C0017.m693(arrayList, new p_0042.O_0003(appM279, C0016.m627(m359(), 1309, 18, 2940), R.raw.code_highlight, strM627));
                        p_0042.O_0002 o_0002 = new p_0042.O_0002();
                        o_0002.f1056O_0001 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        C0017.m693(arrayList2, o_0002);
                        o_0001M386.f1055O_0002 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1065O_0014 = new O_0007(21);
                        try {
                            m438(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                            int iM629 = C0016.m629(C0013.m177());
                            int i10 = 50813;
                            loopI10: while (true) {
                                i10 ^= 50830;
                                switch (i10) {
                                    case 18:
                                        break loopI10;
                                    case 53:
                                        z = false;
                                        break loopI10;
                                    case 243:
                                        i10 = iM629 > 0 ? 51557 : 50875;
                                        break;
                                    case 4075:
                                        z = true;
                                        int i11 = 51588;
                                        while (true) {
                                            i11 ^= 51605;
                                            switch (i11) {
                                                case 17:
                                                    i11 = 51619;
                                                    break;
                                                case 54:
                                                    break;
                                                default:
                                                    break;
                                            }
                                            break;
                                        }
                                        break loopI10;
                                    default:
                                        break loopI10;
                                }
                            }
                            m437(z, m478());
                            int i12 = 51712;
                            loopI12: while (true) {
                                i12 ^= 51729;
                                switch (i12) {
                                    case 14:
                                        break loopI12;
                                    case 15:
                                    case 16:
                                    default:
                                        continue;
                                    case 17:
                                        i12 = 51743;
                                        continue;
                                }
                            }
                        } catch (IOException e) {
                            p_0042.O_0005.f1062O_0017 = m478() + 1;
                            m415((p_0042.O_0005) m399(o_0001M386));
                            int iM479 = m478();
                            int i13 = 51836;
                            loopI13: while (true) {
                                i13 ^= 51853;
                                switch (i13) {
                                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                                        i13 = iM479 >= 9999 ? 52580 : 52549;
                                        break;
                                    case 1963:
                                        break loopI13;
                                    case 1992:
                                        int i14 = 1509425;
                                        loopI14: while (true) {
                                            i14 ^= 1509442;
                                            switch (i14) {
                                                case 18:
                                                    break loopI14;
                                                case 115:
                                                    i14 = 1509456;
                                                    break;
                                            }
                                        }
                                        break loopI13;
                                    case 2025:
                                        break loopI13;
                                    default:
                                        break loopI13;
                                }
                            }
                        }
                            break;
                    }
                    break loopI9;
                case 1769:
                    int i15 = 50689;
                    loopI15: while (true) {
                        i15 ^= 50706;
                        switch (i15) {
                            case 19:
                                i15 = 50720;
                                continue;
                            case 50:
                                break loopI15;
                            default:
                                continue;
                        }
                    }
                    break loopI9;
                default:
                    break loopI9;
            }
        }
        String strM462 = m462(m329(C0014.m239(m359(), 1327, 7, 2256), m278(m355((p_0042.O_0005) m399(m386()))), C0013.m171(m359(), 1334, 1, 2609)), C0013.m171(m359(), 1335, 1, 1878), m478());
        f2963O_0101 = strM462;
        int iM288 = m288(this, 300.0f);
        int iM289 = m288(this, 300.0f);
        QRCodeWriter qRCodeWriter = new QRCodeWriter();
        HashMap map2 = new HashMap();
        C0016.m589(map2, m294(), C0014.m239(m359(), 1336, 5, 1830));
        C0016.m589(map2, m444(), C0013.m171(m359(), 1341, 1, 2626));
        try {
            BitMatrix bitMatrixM390 = m390(qRCodeWriter, strM462, m481(), iM288, iM289, map2);
            int[] iArr = new int[iM288 * iM289];
            for (int i16 = 0; i16 < iM289; i16++) {
                for (int i18 = 0; i18 < iM288; i18++) {
                    iArr[(i16 * iM288) + i18] = m345(bitMatrixM390, i18, i16) ? 0 : -1;
                }
            }
                    bitmapM124 = C0013.m124(iArr, 0, iM288, iM288, iM289, C0014.m188());
                    int i24 = 55432;
                    while (true) {
                        i24 ^= 55449;
                        switch (i24) {
                            case 17:
                                i24 = 55463;
                                continue;
                            case 62:
                                break;
                            default:
                                continue;
                        }
                        f2962O_0100 = bitmapM124;
                        this.f2970O_0003 = (VideoView) C0013.m105(this, R.id.mVideoView);
                        this.f2975O_0010 = (TextView) C0013.m105(this, R.id.tv_selected_channel);
                        LinearLayout linearLayout = (LinearLayout) C0013.m105(this, R.id.tvTimeGroupLayout);
                        this.f2990O_0025 = linearLayout;
                        C0013.m126(this, linearLayout);
                        this.O_0040 = (LinearLayout) C0013.m105(this, R.id.tvTimeGroup);
                        this.f2991O_0031 = (TextClock) C0013.m105(this, R.id.tvTime);
                        String strM559 = C0016.m559(C0013.m177());
                        try {
                            C0017.m670(C0014.m192(this), strM559);
                            C0013.m135(C0014.m192(this), strM559);
                            int i25 = 55556;
                            while (true) {
                                i25 ^= 55573;
                                switch (i25) {
                                    case 17:
                                        i25 = 55587;
                                        continue;
                                    case 54:
                                        break;
                                    default:
                                        continue;
                                }
                                this.f2993O_0028 = (TextView) C0013.m105(this, R.id.tvChannelnum);
                                this.f2992O_0026 = C0013.m105(this, R.id.tvTimeDivider);
                                TextView textView = (TextView) C0013.m105(this, R.id.tvNetSpeed);
                                this.O_0029 = textView;
                                C0013.m126(this, textView);
                                f2960O_0092 = (SubtitleView) C0013.m105(this, R.id.mSubtitleView);
                                TextView textView2 = (TextView) C0013.m105(this, R.id.mTvSeekBack);
                                this.f2981O_0011 = textView2;
                                C0013.m107(textView2, 8);
                                SubtitleView subtitleViewM729 = C0017.m729();
                                int i26 = 55680;
                                loopI26: while (true) {
                                    i26 ^= 55697;
                                    switch (i26) {
                                        case 17:
                                            i26 = subtitleViewM729 == null ? 56424 : 56393;
                                            break;
                                        case 1467:
                                            break loopI26;
                                        case 1496:
                                            m280(subtitleViewM729);
                                            m336(C0017.m729(), false);
                                            m317(C0017.m729(), false);
                                            m467(C0017.m729(), new CaptionStyleCompat(-1, 0, 0, 2, -16777216, null));
                                            break loopI26;
                                        case 1529:
                                            int i27 = 56455;
                                            loopI27: while (true) {
                                                i27 ^= 56472;
                                                switch (i27) {
                                                    case 31:
                                                        i27 = 56486;
                                                        continue;
                                                    case 62:
                                                        break loopI27;
                                                    default:
                                                        continue;
                                                }
                                            }
                                            break loopI26;
                                        default:
                                            break loopI26;
                                    }
                                }
                                this.f2978O_0014 = (LinearLayout) C0013.m105(this, R.id.tvBottomLayout);
                                LinearLayout linearLayout2 = (LinearLayout) C0013.m105(this, R.id.BottomGroup);
                                this.f2979O_0013 = linearLayout2;
                                C0017.m666(linearLayout2, m410());
                                this.f2984O_0017 = (TextView) C0013.m105(this, R.id.tv_channel_name);
                                this.f2980O_0004 = (ImageView) C0013.m105(this, R.id.tv_logo);
                                this.f2986O_0018 = (TextView) C0013.m105(this, R.id.tv_current_program_time);
                                this.f2985O_0022 = (TextView) C0013.m105(this, R.id.tv_current_program_name);
                                this.f2989O_0020 = (TextView) C0013.m105(this, R.id.tv_next_program_time);
                                this.f2987O_0021 = (TextView) C0013.m105(this, R.id.tv_next_program_name);
                                this.f2988O_0019 = (TextView) C0013.m105(this, R.id.Program_length);
                                this.f2982O_0015 = (TextView) C0013.m105(this, R.id.tv_size);
                                this.f2983O_0016 = (TextView) C0013.m105(this, R.id.tv_source);
                                this.f2998O_0043 = (TextView) C0013.m105(this, R.id.tv_fps);
                                this.f2997O_0055 = (TextView) C0013.m105(this, R.id.tv_audio_track);
                                TextView textView3 = (TextView) C0013.m105(this, R.id.tv_can_shiyi);
                                this.f2999O_0032 = textView3;
                                C0013.m107(textView3, 8);
                                this.f3000O_0035 = (TextView) C0013.m105(this, R.id.tv_is_ipv6);
                                this.f2994O_0030 = (LinearLayout) C0013.m105(this, R.id.ll_line2);
                                this.f2995O_0038 = C0013.m105(this, R.id.bottom_buffer_drawable);
                                this.f2996O_0041 = (ProgressBar) C0013.m105(this, R.id.time_progressbar);
                                TextView textView4 = (TextView) C0013.m105(this, R.id.tv_desc);
                                this.f3004O_0083 = textView4;
                                boolean zM167 = C0013.m167(C0013.m177());
                                int i28 = 56579;
                                loopI28: while (true) {
                                    i28 ^= 56596;
                                    switch (i28) {
                                        case 23:
                                            if (zM167) {
                                                i28 = 1507472;
                                                continue;
                                            }
                                            break;
                                        case 54:
                                            break;
                                        case 85:
                                            i = 8;
                                            break loopI28;
                                        case 1564036:
                                            i = 0;
                                            int i29 = 1507503;
                                            loopI29: while (true) {
                                                i29 ^= 1507520;
                                                switch (i29) {
                                                    case 14:
                                                        break loopI29;
                                                    case 111:
                                                        i29 = 1507534;
                                                        break;
                                                }
                                            }
                                            break loopI28;
                                        default:
                                            continue;
                                    }
                                    i28 = 56641;
                                }
                                C0013.m107(textView4, i);
                                C0013.m121(this);
                                f2958O_0069 = new O_0015(this);
                                O_0082 = new O_0042(this);
                                f2959O_0064 = new O_0033(this);
                                C0014.m219().f3294O_0016 = new O_0051(this);
                                O_0003 o_0003 = new O_0003(this);
                                o_0003.f1040O_0018 = 100;
                                o_0003.f1041O_0021 = 10;
                                o_0003.f1043O_0020 = null;
                                o_0003.f1044O_0025 = false;
                                o_0003.f1042O_0019 = m465(C0013.m112(o_0003), true) / 2;
                                this.f2971O_0006 = o_0003;
                                m419(o_0003, new p_0042.O_0001(this, 8));
                                m442(C0013.m172(this), false);
                                m318(C0013.m172(this), true);
                                m306(C0013.m172(this), true);
                                m411(C0013.m172(this), false);
                                m449(C0013.m101(this), C0013.m172(this));
                                m368(C0013.m172(this), 10);
                                m380(C0013.m101(this), new p_0060.O_0007(this));
                                C0017.m664(this, false);
                                O_0018 o_0018M177 = C0013.m177();
                                Appoint appoint = new Appoint();
                                C0013.m182(o_0018M177);
                                Appoint appoint2 = (Appoint) m460(C0016.m627(m359(), 1350, 11, 2683), appoint);
                                int i30 = 1507627;
                                loopI30: while (true) {
                                    i30 ^= 1507644;
                                    switch (i30) {
                                        case 23:
                                            i30 = appoint2 != null ? 1507720 : 1507689;
                                            break;
                                        case 85:
                                            break loopI30;
                                        case 118:
                                            break loopI30;
                                        case 180:
                                            long jM645 = C0016.m645() / 1000;
                                            long jM371 = m371(appoint2);
                                            int i31 = 1507751;
                                            loopI31: while (true) {
                                                i31 ^= 1507768;
                                                switch (i31) {
                                                    case 31:
                                                        i31 = jM371 == -1 ? 1508495 : 1508464;
                                                        break;
                                                    case 1335:
                                                        int i32 = 1508526;
                                                        loopI32: while (true) {
                                                            i32 ^= 1508543;
                                                            switch (i32) {
                                                                case 17:
                                                                    i32 = 1508557;
                                                                    continue;
                                                                case 114:
                                                                    break loopI32;
                                                                default:
                                                                    continue;
                                                            }
                                                        }
                                                        break loopI31;
                                                    case 1480:
                                                        int i33 = 1508650;
                                                        loopI33: while (true) {
                                                            i33 ^= 1508667;
                                                            switch (i33) {
                                                                case 17:
                                                                    i33 = jM371 > jM645 ? 1509394 : 1508712;
                                                                    break;
                                                                case 83:
                                                                    break loopI33;
                                                                case 114:
                                                                    break loopI33;
                                                                case 3369:
                                                                    C0013.m134(C0017.m671(this), 26248, (jM371 - jM645) * 1000);
                                                                    break loopI33;
                                                                default:
                                                                    break loopI33;
                                                            }
                                                        }
                                                        break loopI31;
                                                    case 1513:
                                                        break loopI31;
                                                    default:
                                                        break loopI31;
                                                }
                                            }
                                            break loopI30;
                                        default:
                                            break loopI30;
                                    }
                                }
                                m430(new p_0060.O_0001(this, 0));
                                m432();
                                m430(new p_0060.O_0001(this, 4));
                                C0017.m653(this, new Intent(this, (Class<?>) DLNARendererService.class), this, 1);
                                com.android.cast.dlna.dmr.service.O_0005.f2828O_0001 = new p_0060.O_0006(this);
                                return;
                            }
                        } catch (IllegalArgumentException e2) {
                            m479(1, C0013.m171(m359(), 1342, 8, 1534));
                        }
                    }
        } catch (Exception e3) {
            int i34 = 53758;
            loopI34: while (true) {
                i34 ^= 53775;
                switch (i34) {
                    case 1009:
                        i34 = 54440;
                        continue;
                    case 1703:
                        C0016.m597(e3);
                        bitmapM124 = null;
                        break loopI34;
                    default:
                        continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:225:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0630 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0626 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x051b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001e. Please report as an issue. */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        String str;
        O_0020 o_0020;
        String str2;
        ImageView imageView;
        TextView textView;
        LinearLayout linearLayout;
        String str3;
        String strM246;
        String str4;
        String str5;
        PackageManager packageManagerM247;
        String str6;
        String strM262;
        boolean zM125;
        String str7;
        boolean z = false;
        O_0020 o_00202 = null;
        TextView textView2 = null;
        TextView textView3 = null;
        ImageView imageView2 = null;
        LinearLayout linearLayout2 = null;
        PackageManager packageManager = null;
        String strM638 = null;
        String str8 = null;
        String str9 = null;
        p_0038.O_0009 o_0009 = null;
        int iM221 = C0014.m221("ۥۧ۠");
        TextView textView4 = null;
        com.bumptech.glide.O_0022 o_0022 = null;
        StringBuilder sb = null;
        String str10 = null;
        while (true) {
            switch (iM221) {
                case 56354:
                    if (m357()) {
                        iM221 = C0014.f3 - (C0013.f2 + (-3967)) <= 0 ? C0016.m643("ۣۧۦ") : (C0017.f10 / C0017.f10) ^ 1747929;
                    } else if (!C0014.m216(C0016.m627(m359(), 1365, 2, 2356), C0014.m214())) {
                        iM221 = (C0016.f9 ^ C0014.f3) + 1749696;
                    } else if (C0017.f10 <= 0) {
                        C0017.f10 = 23;
                        iM221 = C0017.m657("ۤ۠");
                    } else {
                        str7 = "ۣ۠";
                        iM221 = C0017.m657(str7);
                    }
                    break;
                case 56358:
                    textView = (TextView) C0014.m248(o_00202, R.id.information);
                    imageView = (ImageView) C0014.m248(o_00202, R.id.logo);
                    linearLayout = (LinearLayout) C0014.m248(o_00202, R.id.exitLinearLayout);
                    if ((C0016.f9 ^ (C0017.f10 / TbsReaderView.ReaderCallback.READER_PLUGIN_RES_ROTATESCREEN_PRESS)) <= 0) {
                        C0017.m696();
                        imageView2 = imageView;
                        textView3 = textView;
                        linearLayout2 = linearLayout;
                        iM221 = C0016.m643("ۣۧۢ");
                    } else {
                        str6 = "ۥ۟ۥ";
                        imageView2 = imageView;
                        textView3 = textView;
                        linearLayout2 = linearLayout;
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 56413:
                    str2 = "ۢۥۤ";
                    iM221 = C0017.m657(str2);
                    break;
                case 56444:
                case 1749761:
                    if (C0014.f3 - (C0013.f2 + (-3967)) <= 0) {
                    }
                    break;
                case 56571:
                case 1749579:
                case 1750599:
                case 1750691:
                case 1754600:
                    iM221 = (C0014.f3 ^ C0015.f6) ^ (-1747499);
                    break;
                case 56576:
                    iM221 = (C0016.f9 ^ C0015.f6) + 1751392;
                    break;
                case 1746721:
                    zM125 = z;
                    if (C0014.m223() > 0) {
                        str2 = "ۣۡ";
                        z = zM125;
                        iM221 = C0017.m657(str2);
                    } else {
                        str7 = "ۣۡ۠";
                        z = zM125;
                        iM221 = C0017.m657(str7);
                    }
                    break;
                case 1746757:
                    C0017.m716(sb, str8);
                    C0017.m716(sb, C0017.m697(m359(), 1392, 19, 2846));
                    C0013.m131(textView3, C0014.m231(sb));
                    iM221 = C0017.m657("ۧۢۢ");
                    break;
                case 1746811:
                    this.f3011O_0051 = C0016.m645();
                    m479(2, C0016.m627(m359(), 1367, 9, 2391));
                    if (C0015.f6 + (C0016.f9 - 7762) >= 0) {
                        C0014.f3 = 48;
                        iM221 = C0014.m221("ۦۢۧ");
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) + 1754093;
                    }
                    break;
                case 1746879:
                    packageManagerM247 = C0014.m247(this);
                    packageManager = packageManagerM247;
                    iM221 = C0017.m657("ۨۡۦ");
                    break;
                case 1746941:
                    iM221 = (C0014.f3 | C0016.f9) + 1754450;
                    break;
                case 1747715:
                    iM221 = C0014.f3 % (C0016.f9 + (-3174)) <= 0 ? C0013.m152("ۤۥۧ") : (C0017.f10 % C0013.f2) ^ 1749610;
                    break;
                case 1747743:
                    return;
                case 1747928:
                    f2957O_0094 = C0013.m171(m359(), 1411, 2, 2875);
                    iM221 = C0016.f9 + C0015.f6 + 1752019;
                    break;
                case 1748704:
                case 1752584:
                    if (C0017.m696() > 0) {
                        str4 = "ۨۤۡ";
                        iM221 = C0015.m552(str4);
                    } else {
                        C0013.f2 = 10;
                        str = "ۣۤۡ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 1748826:
                case 1752460:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۢۨ۟");
                    } else {
                        str = "ۢ۟ۡ";
                        iM221 = C0016.m643(str);
                    }
                    break;
                case 1748834:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 6;
                        iM221 = C0014.m221("۟۠ۢ");
                    } else {
                        iM221 = (C0014.f3 / C0016.f9) + 1754599;
                    }
                    break;
                case 1748863:
                    strM262 = str9;
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 61;
                        str3 = "۠ۨ";
                        str9 = strM262;
                        strM246 = str8;
                        str8 = strM246;
                        iM221 = C0016.m643(str3);
                    } else {
                        str9 = strM262;
                        iM221 = C0013.m152("ۤۧۡ");
                    }
                    break;
                case 1749572:
                    String strM473 = m473(this);
                    C0013.m131(textView2, C0016.m627(m359(), 1376, 4, 1455));
                    C0013.m131(textView4, C0016.m627(m359(), 1380, 4, 2794));
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 37;
                        str10 = strM473;
                        iM221 = C0015.m552("ۥۣۦ");
                    } else {
                        str10 = strM473;
                        iM221 = (C0013.f2 ^ C0013.f2) ^ 1755433;
                    }
                    break;
                case 1749700:
                    C0013.m103(o_00202, true);
                    TextView textView5 = (TextView) C0014.m248(o_00202, R.id.ok);
                    TextView textView6 = (TextView) C0014.m248(o_00202, R.id.showSet);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        textView4 = textView6;
                        textView2 = textView5;
                        iM221 = C0016.m643("۠ۨ۠");
                    } else {
                        textView4 = textView6;
                        textView2 = textView5;
                        iM221 = (C0013.f2 | C0013.f2) ^ (-56752);
                    }
                    break;
                case 1749732:
                    iM221 = C0017.m696() <= 0 ? C0015.m552("ۢ۠۟") : C0014.m221("ۨۧۧ");
                    break;
                case 1750601:
                    if (!z) {
                        if (C0013.f2 * (C0013.f2 + 912) >= 0) {
                            C0016.f9 = 44;
                            iM221 = C0014.m221("ۧۨۡ");
                        } else {
                            iM221 = (C0014.f3 + C0017.f10) ^ 1751862;
                        }
                    } else if (C0016.m645() - C0017.m684(this) < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                        super.onBackPressed();
                        str5 = "ۦۢۥ";
                        iM221 = C0015.m552(str5);
                    } else if ((C0016.f9 | (C0016.f9 - 1277)) >= 0) {
                        iM221 = C0016.m643("ۣ۠۟");
                    } else {
                        str2 = "ۣ۟۟";
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1751500:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        str4 = "ۡ۠ۤ";
                        iM221 = C0015.m552(str4);
                    } else {
                        iM221 = (C0016.f9 ^ C0013.f2) ^ (-1755332);
                    }
                    break;
                case 1751686:
                    C0017.m705(C0017.m671(this), C0014.m251(this));
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("ۥۢۨ");
                    } else {
                        iM221 = (C0015.f6 * C0017.f10) + 2384018;
                    }
                    break;
                case 1751742:
                    C0017.m725(textView2, o_00202);
                    C0017.m725(textView4, o_00202);
                    m362(o_00202);
                    if ((C0017.f10 | (C0015.f6 ^ (-2880))) <= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۤ۟ۧ");
                    } else {
                        iM221 = (C0017.f10 ^ C0016.f9) ^ 1747340;
                    }
                    break;
                case 1752459:
                    if (C0017.m712(this)) {
                        C0014.m225(linearLayout2).width = C0017.m717(m291(this), R.dimen.exit_dialog_width_landscape);
                        if (C0017.f10 <= 0) {
                            C0014.m223();
                            str5 = "ۡۦ۟";
                            iM221 = C0015.m552(str5);
                        } else {
                            iM221 = C0017.f10 + C0013.f2 + 1753145;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0014.m223();
                        str4 = "ۡ۠ۤ";
                        iM221 = C0015.m552(str4);
                    } else {
                        iM221 = (C0016.f9 ^ C0013.f2) ^ (-1755332);
                    }
                    break;
                case 1752555:
                    if ((C0016.f9 | (C0016.f9 - 1277)) >= 0) {
                        iM221 = C0016.m643("ۣ۠۟");
                    } else {
                        str2 = "ۣ۟۟";
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1752585:
                    iM221 = C0013.f2 >= 0 ? C0016.m643("ۡۦۧ") : C0015.m552("ۥ۟ۦ");
                    break;
                case 1752670:
                    o_0020 = new O_0020(this);
                    o_0020.f3125O_0002 = this;
                    C0014.m271(o_0020, R.layout.dialog_exit);
                    if (C0017.f10 / (C0015.f6 | (-9237)) >= 0) {
                        C0016.m649();
                        o_00202 = o_0020;
                        iM221 = C0014.m221("ۡۢۡ");
                    } else {
                        o_00202 = o_0020;
                        iM221 = C0017.m657("ۣۢۥ");
                    }
                    break;
                case 1752702:
                    zM125 = C0013.m125((Boolean) m460(C0013.m171(m359(), 1361, 4, 2196), C0016.m577(C0014.m230(C0013.m177()))));
                    if (C0017.m654(C0017.m672(this)) > 0) {
                        if ((C0014.f3 ^ (C0013.f2 - 1426)) >= 0) {
                            C0013.m114();
                            z = zM125;
                            iM221 = C0017.m657("۟ۧۥ");
                        } else {
                            z = zM125;
                            iM221 = (C0013.f2 * C0014.f3) + 1976329;
                        }
                    } else if (C0014.m223() > 0) {
                        str7 = "ۣۡ۠";
                        z = zM125;
                        iM221 = C0017.m657(str7);
                    } else {
                        str2 = "ۣۡ";
                        z = zM125;
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1753445:
                    if ((C0017.f10 ^ (C0013.f2 * 8681)) >= 0) {
                        C0016.m649();
                        str2 = "ۤۥۦ";
                        iM221 = C0017.m657(str2);
                    } else {
                        iM221 = C0013.m152("ۥۧ۠");
                    }
                    break;
                case 1753513:
                    C0014.m242(this);
                    C0014.m268(0);
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 38;
                        imageView = imageView2;
                        textView = textView3;
                        linearLayout = linearLayout2;
                        str6 = "ۥ۟ۥ";
                        imageView2 = imageView;
                        textView3 = textView;
                        linearLayout2 = linearLayout;
                        iM221 = C0017.m657(str6);
                    } else {
                        iM221 = C0014.m221("ۡۦۧ");
                    }
                    break;
                case 1753515:
                    if (C0013.f2 * (C0013.f2 + 912) >= 0) {
                        C0016.f9 = 44;
                        iM221 = C0014.m221("ۧۨۡ");
                    } else {
                        iM221 = (C0014.f3 + C0017.f10) ^ 1751862;
                    }
                    break;
                case 1753572:
                    if (C0013.f2 * (C0017.f10 - 949) <= 0) {
                        C0014.m223();
                        iM221 = C0017.m657("ۢ۟ۡ");
                    } else {
                        str3 = "ۥۣۦ";
                        strM246 = str8;
                        str8 = strM246;
                        iM221 = C0016.m643(str3);
                    }
                    break;
                case 1753663:
                    m298((p_0038.O_0009) m353((p_0038.O_0009) m335(o_0009, m312())));
                    com.bumptech.glide.O_0022 o_0022M302 = m302(m441(m414(this)), this);
                    C0013.m182(o_0022M302);
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        o_0022 = o_0022M302;
                        iM221 = C0015.m552("ۧۢۢ");
                    } else {
                        o_0022 = o_0022M302;
                        iM221 = (C0016.f9 % C0013.f2) + 1754482;
                    }
                    break;
                case 1754471:
                    strM262 = C0014.m262(C0013.m177());
                    if (!C0016.m584(strM262)) {
                        str9 = strM262;
                        o_0009 = new p_0038.O_0009();
                        str6 = "ۦۧ۠";
                        iM221 = C0017.m657(str6);
                    } else if (C0015.f6 >= 0) {
                        C0016.f9 = 61;
                        str3 = "۠ۨ";
                        str9 = strM262;
                        strM246 = str8;
                        str8 = strM246;
                        iM221 = C0016.m643(str3);
                    } else {
                        str9 = strM262;
                        iM221 = C0013.m152("ۤۧۡ");
                    }
                    break;
                case 1754472:
                    if (C0014.f3 + C0016.f9 + 593 <= 0) {
                        packageManagerM247 = packageManager;
                        packageManager = packageManagerM247;
                        iM221 = C0017.m657("ۨۡۦ");
                    } else {
                        iM221 = C0017.m657("ۣۡۥ");
                    }
                    break;
                case 1754507:
                    C0017.m703(C0017.m672(this));
                    if (C0017.f10 % (C0017.f10 % (-161)) <= 0) {
                        C0014.m223();
                        o_0020 = o_00202;
                        o_00202 = o_0020;
                        iM221 = C0017.m657("ۣۢۥ");
                    } else {
                        iM221 = (C0017.f10 ^ C0017.f10) + 56576;
                    }
                    break;
                case 1754530:
                    m323(m393(m352(new com.bumptech.glide.O_0015(m425(o_0022), o_0022, Drawable.class, m426(o_0022)), str9), o_0009), imageView2);
                    iM221 = C0017.m657("ۤۧۡ");
                    break;
                case 1755376:
                    C0014.m225(linearLayout2).width = C0017.m717(m291(this), R.dimen.exit_dialog_width);
                    if (C0014.f3 % (C0014.f3 * 7134) <= 0) {
                        C0016.f9 = 95;
                        iM221 = C0013.m152("۠ۢۡ");
                    } else {
                        iM221 = (C0017.f10 | C0015.f6) ^ (-1755496);
                    }
                    break;
                case 1755405:
                    try {
                        strM638 = C0016.m638(C0013.m132(packageManager, C0013.m128(this), 0));
                        if (C0016.m649() >= 0) {
                            C0016.f9 = 56;
                            iM221 = C0016.m643("ۡۧ");
                        } else {
                            iM221 = (C0016.f9 | C0014.f3) ^ 1755763;
                        }
                    } catch (Exception e) {
                        C0016.m597(e);
                        strM246 = C0014.m246();
                        if (C0015.f6 >= 0) {
                            str8 = strM246;
                            iM221 = C0014.m221("ۨ۠ۨ");
                        } else {
                            str3 = "ۡۦ۟";
                            str8 = strM246;
                            iM221 = C0016.m643(str3);
                        }
                    }
                    break;
                case 1755433:
                    StringBuilder sb2 = new StringBuilder(C0017.m697(m359(), 1384, 6, 2019));
                    C0017.m716(sb2, str10);
                    C0017.m716(sb2, C0017.m697(m359(), 1390, 2, 734));
                    sb = sb2;
                    iM221 = (C0013.f2 - C0017.f10) + 1747972;
                    break;
                case 1755493:
                    m396();
                    iM221 = (C0015.f6 % C0017.f10) + 1747654;
                    break;
                case 1755592:
                    if (C0014.f3 - (C0015.f6 - 7500) <= 0) {
                        C0015.f6 = 11;
                        str8 = strM638;
                        iM221 = C0017.m657("ۤۧۡ");
                    } else {
                        str8 = strM638;
                        iM221 = C0017.f10 + C0013.f2 + 1752158;
                    }
                    break;
                case 1755623:
                    iM221 = (C0016.f9 ^ C0014.f3) + 1749696;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x004d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM152 = C0013.m152("ۧ۟ۦ");
        PopupWindow popupWindow = null;
        O_0033 o_0033M582 = null;
        O_0003 o_0003 = null;
        while (true) {
            switch (iM152) {
                case 56444:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0014.m221("ۡ۠ۢ");
                    } else {
                        iM152 = (C0016.f9 - C0014.f3) + 1752605;
                    }
                    break;
                case 1746812:
                    PopupWindow popupWindowM459 = m459(o_0033M582);
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM152 = C0013.m152("ۧۦۥ");
                        popupWindow = popupWindowM459;
                    } else {
                        iM152 = (-1977056) ^ (C0017.f10 * C0013.f2);
                        popupWindow = popupWindowM459;
                    }
                    break;
                case 1748772:
                    C0013.m121(this);
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        str2 = "ۨۤۧ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0015.f6 ^ C0014.f3) + 1750903;
                    }
                    break;
                case 1748897:
                    if (C0013.m173(C0013.m127(this)) == 0) {
                        str3 = "ۢۥۨ";
                        iM152 = C0017.m657(str3);
                    } else if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0014.m221("ۡ۠ۢ");
                    } else {
                        iM152 = (C0016.f9 - C0014.f3) + 1752605;
                    }
                    break;
                case 1749765:
                    C0013.m107(C0013.m127(this), 8);
                    iM152 = C0016.m643("ۥ۠۟");
                    break;
                case 1750593:
                    o_0033M582 = C0016.m582();
                    str4 = "ۦۨ۟";
                    iM152 = C0013.m152(str4);
                    break;
                case 1750719:
                    C0017.m675(m459(C0016.m582()));
                    iM152 = C0015.m552("ۡۨۨ");
                    break;
                case 1751685:
                    m458(o_0003, m465(m344(this), true) / 2);
                    iM152 = C0017.f10 + C0013.f2 + 1748345;
                    break;
                case 1751715:
                    if (C0015.m553() >= 0) {
                        str = "۠ۧۡ";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = C0013.m152("ۡۤۧ");
                    }
                    break;
                case 1752484:
                    return;
                case 1752553:
                    O_0003 o_0003M172 = C0013.m172(this);
                    if ((C0017.f10 ^ (C0013.f2 + 911)) <= 0) {
                        iM152 = C0016.m643("ۢۥۨ");
                        o_0003 = o_0003M172;
                    } else {
                        iM152 = 1755387 + C0015.f6 + C0017.f10;
                        o_0003 = o_0003M172;
                    }
                    break;
                case 1753693:
                    if (o_0033M582 != null) {
                        if ((C0017.f10 | (C0016.f9 / (-8147))) <= 0) {
                            C0013.m114();
                            iM152 = C0017.m657("ۨ۠ۦ");
                        } else {
                            str = "ۣ۟۠";
                            iM152 = C0016.m643(str);
                        }
                    } else if (C0014.f3 <= 0) {
                        str4 = "ۣ۟ۥ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = (C0013.f2 % C0016.f9) ^ (-1748521);
                    }
                    break;
                case 1754382:
                    super.onConfigurationChanged(configuration);
                    iM152 = (C0013.f2 % C0013.f2) + 1752553;
                    break;
                case 1754446:
                    if (popupWindow != null) {
                        str2 = "ۨ۠ۦ";
                        iM152 = C0015.m552(str2);
                    } else if (C0014.f3 <= 0) {
                        str4 = "ۣ۟ۥ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = (C0013.f2 % C0016.f9) ^ (-1748521);
                    }
                    break;
                case 1754598:
                    if (C0014.f3 <= 0) {
                        str4 = "ۣ۟ۥ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = (C0013.f2 % C0016.f9) ^ (-1748521);
                    }
                    break;
                case 1755374:
                    if (C0013.m143(popupWindow)) {
                        str3 = (C0014.f3 | (C0013.f2 | (-4347))) >= 0 ? "ۧ۟ۦ" : "ۣۥۡ";
                        iM152 = C0017.m657(str3);
                    } else if (C0014.f3 <= 0) {
                        str4 = "ۣ۟ۥ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = (C0013.f2 % C0016.f9) ^ (-1748521);
                    }
                    break;
                case 1755433:
                    if (o_0003 != null) {
                        iM152 = C0013.f2 * (C0016.f9 ^ (-4660)) <= 0 ? C0013.m152("ۤۦۥ") : (C0015.f6 * C0017.f10) ^ (-1249272);
                    } else if (C0015.m553() >= 0) {
                        str = "۠ۧۡ";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = C0013.m152("ۡۤۧ");
                    }
                    break;
                case 1755499:
                    iM152 = (C0014.f3 % C0017.f10) ^ 1754941;
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:146:0x0288. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x014f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:83:0x018e. Please report as an issue. */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 0;
        int i2 = 0;
        super.onDestroy();
        ObjectAnimator objectAnimatorM607 = C0016.m607(this);
        int i3 = 1616;
        loopD3: while (true) {
            i3 ^= 1633;
            switch (i3) {
                case 14:
                    break loopD3;
                case 49:
                    i3 = objectAnimatorM607 != null ? 1709 : 1678;
                    break;
                case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                    C0013.m184(objectAnimatorM607);
                    break loopD3;
                case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                    break loopD3;
                default:
                    break loopD3;
            }
        }


        O_0022 o_0022M197 = null;


        int i4 = 1740;
        loopD4: while (true) {
            i4 ^= 1757;
            switch (i4) {
                case 17:
                    i4 = o_0022M197 != null ? 1833 : 1802;
                    break;
                case 54:
                    break loopD4;
                case 471:
                    break loopD4;
                case TbsListener.ErrorCode.INFO_CODE_MINIQB /* 500 */:
                    C0016.m623(m417(m308(o_0022M197)));
                    m374(m351(o_0022M197), o_0022M197);
                    App appM573 = C0016.m573();
                    m361(appM573, C0013.m171(m359(), 1413, 7, 3030));
                    C0013.m176(appM573, m388());
                    break loopD4;
                default:
                    break loopD4;
            }
        }
        C0013.m176(this, this);
        com.android.cast.dlna.dmr.service.O_0002 o_0002M382 = m382(C0014.m235(this));
        int i5 = 1864;
        while (true) {
            i5 ^= 1881;
            switch (i5) {
                case 17:
                    if (o_0002M382 != null) {
                        i5 = 48736;
                        continue;
                    }
                    break;
                case 47384:
                    m322(C0017.m697(m359(), 1472, 18, 2681));
                    throw null;
                case 47417:
                    m315(o_0002M382, null);
                    com.android.cast.dlna.dmr.service.O_0005.f2828O_0001 = null;
                    VideoView videoViewM101 = C0013.m101(this);
                    int i6 = 48767;
                    loopD6: while (true) {
                        i6 ^= 48784;
                        switch (i6) {
                            case 14:
                                break loopD6;
                            case 45:
                                break loopD6;
                            case 76:
                                m413(videoViewM101);
                                m401(C0013.m101(this));
                                this.f2970O_0003 = null;
                                break loopD6;
                            case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                                i6 = videoViewM101 != null ? 48860 : 48829;
                                break;
                            default:
                                break loopD6;
                        }
                    }
                    ZLives zLivesM115 = C0013.m115(this);
                    int i7 = 48891;
                    loopD7: while (true) {
                        i7 ^= 48908;
                        switch (i7) {
                            case 22:
                                break loopD7;
                            case 53:
                                break loopD7;
                            case 503:
                                if (zLivesM115 != null) {
                                    i7 = 49635;
                                    continue;
                                }
                                break;
                            case 32495:
                                m337(zLivesM115);
                                this.f3019O_0047 = null;
                                break;
                            default:
                                continue;
                        }
                        i7 = 48953;
                    }
                    p_0042.O_0005 o_0005 = (p_0042.O_0005) m399(m386());
                    int i8 = 49666;
                    loopD8: while (true) {
                        i8 ^= 49683;
                        switch (i8) {
                            case 17:
                                i8 = o_0005 != null ? 49759 : 49728;
                                break;
                            case 50:
                                break loopD8;
                            case 76:
                                boolean zM463 = m463(o_0005);
                                int i9 = 49790;
                                loopD9: while (true) {
                                    i9 ^= 49807;
                                    switch (i9) {
                                        case 18:
                                            break loopD9;
                                        case 51:
                                            break loopD9;
                                        case 84:
                                            m415(o_0005);
                                            break loopD9;
                                        case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                                            i9 = zM463 ? 49883 : 49852;
                                            break;
                                        default:
                                            break loopD9;
                                    }
                                }
                                break loopD8;
                            case 83:
                                break loopD8;
                            default:
                                break loopD8;
                        }
                    }
                    p_0080.O_0006 o_0006M330 = m330();
                    String strM171 = C0013.m171(m359(), 1420, 52, 1457);
                    synchronized (o_0006M330) {
                        try {
                            List list = (List) C0017.m655(m354(o_0006M330), this);
                            int i10 = 49914;
                            loopD10: while (true) {
                                i10 ^= 49931;
                                switch (i10) {
                                    case 497:
                                        i10 = list != null ? 50658 : 50627;
                                        break;
                                    case 1711:
                                        break loopD10;
                                    case 1736:
                                        O_0007 o_0007M375 = m375(o_0006M330);
                                        Level levelM269 = C0014.m269();
                                        StringBuilder sb = new StringBuilder(strM171);
                                        C0013.m174(sb, C0013.m182(this));
                                        m443(o_0007M375, levelM269, C0014.m231(sb));
                                        break loopD10;
                                    case 1769:
                                        Iterator itM709 = C0017.m709(list);
                                        loopIter: while (true) {
                                            boolean zM157 = C0013.m157(itM709);
                                            int i11 = 50689;
                                            loopD11: while (true) {
                                                i11 ^= 50706;
                                                switch (i11) {
                                                    case 19:
                                                        i11 = zM157 ? 50782 : 50751;
                                                        break;
                                                    case 45:
                                                        break;
                                                    case 50:
                                                        break;
                                                    case 76:
                                                        List list2 = (List) C0017.m655(m450(o_0006M330), (Class) C0014.m218(itM709));
                                                        int i12 = 50813;
                                                        loopD12: while (true) {
                                                            i12 ^= 50830;
                                                            switch (i12) {
                                                                case 18:
                                                                    break loopD12;
                                                                case 53:
                                                                    break loopD12;
                                                                case 243:
                                                                    i12 = list2 != null ? 51557 : 50875;
                                                                    break;
                                                                case 4075:
                                                                    int iM156 = C0013.m156(list2);
                                                                    int i13 = 0;
                                                                    loopD13: while (true) {
                                                                        int i14 = 51588;
                                                                        loopD14: while (true) {
                                                                            i14 ^= 51605;
                                                                            switch (i14) {
                                                                                case 17:
                                                                                    i14 = i13 < iM156 ? 51681 : 51650;
                                                                                    break;
                                                                                case 54:
                                                                                    break loopD14;
                                                                                case 87:
                                                                                    break loopD13;
                                                                                case 116:
                                                                                    p_0080.O_0015 o_0015 = (p_0080.O_0015) C0016.m562(list2, i13);
                                                                                    com.github.tvbox.osc.ui.dialog.O_0003 o_0003M447 = m447(o_0015);
                                                                                    int i15 = 51712;
                                                                                    loopD15: while (true) {
                                                                                        i15 ^= 51729;
                                                                                        switch (i15) {
                                                                                            case 14:
                                                                                                break loopD15;
                                                                                            case 17:
                                                                                                i15 = (Object) o_0003M447 == this ? 51805 : 51774;
                                                                                                break;
                                                                                            case 47:
                                                                                                i2 = i13;
                                                                                                break loopD15;
                                                                                            case 76:
                                                                                                o_0015.f2127O_0003 = false;
                                                                                                C0013.m163(list2, i13);
                                                                                                i2 = i13 - 1;
                                                                                                iM156--;
                                                                                                break loopD15;
                                                                                            default:
                                                                                                break loopD15;
                                                                                        }
                                                                                    }
                                                                                    i13 = i2 + 1;
                                                                                    int i16 = 51836;
                                                                                    loopD16: while (true) {
                                                                                        i16 ^= 51853;
                                                                                        switch (i16) {
                                                                                            case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                                                                                                i16 = 52518;
                                                                                                break;
                                                                                            case 1963:
                                                                                                break loopD16;
                                                                                        }
                                                                                    }
                                                                                    break loopD14;
                                                                                default:
                                                                                    break loopD14;
                                                                            }
                                                                        }
                                                                    }
                                                                    break loopD12;
                                                                default:
                                                                    break loopD12;
                                                            }
                                                        }
                                                        break loopD11;
                                                    default:
                                                        break;
                                                }
                                                C0014.m263(m354(o_0006M330), this);
                                                int i17 = 52735;
                                                loopD17: while (true) {
                                                    i17 ^= 52752;
                                                    switch (i17) {
                                                        case 14:
                                                            break loopD17;
                                                        case 1007:
                                                            i17 = 52766;
                                                            continue;
                                                        default:
                                                            continue;
                                                    }
                                                }
                                                break loopIter;
                                            }
                                        }
                                        break loopD10;
                                    default:
                                        break loopD10;
                                }
                            }
                        } catch (Throwable th) {
                            int i18 = 52611;
                            while (true) {
                                i18 ^= 52628;
                                switch (i18) {
                                    case 23:
                                        i18 = 52642;
                                        break;
                                    case 54:
                                        throw th;
                                }
                            }
                        }
                    }
                    p_0015.O_0008 o_0008M99 = C0013.m99(this);
                    int i19 = 53510;
                    loopD19: while (true) {
                        i19 ^= 53527;
                        switch (i19) {
                            case 17:
                                i19 = o_0008M99 != null ? 53603 : 53572;
                                break;
                            case 50:
                                break loopD19;
                            case 83:
                                break loopD19;
                            case 116:
                                HashSet hashSet = (HashSet) m292(o_0008M99);
                                try {
                                    try {
                                        boolean zM274 = C0014.m274(hashSet);
                                        int i20 = 53634;
                                        loopD20: while (true) {
                                            i20 ^= 53651;
                                            switch (i20) {
                                                case 17:
                                                    i20 = !zM274 ? 53727 : 53696;
                                                    break;
                                                case 50:
                                                    break loopD20;
                                                case 76:
                                                    C0013.m176((LivePlayActivity) m457(o_0008M99), (p_0076.O_0002) m434(o_0008M99));
                                                    int i21 = 53758;
                                                    loopD21: while (true) {
                                                        i21 ^= 53775;
                                                        switch (i21) {
                                                            case 1009:
                                                                i21 = 54440;
                                                                continue;
                                                            case 1703:
                                                                break loopD21;
                                                            default:
                                                                continue;
                                                        }
                                                    }
                                                    break loopD20;
                                                case 83:
                                                    break loopD20;
                                                default:
                                                    break loopD20;
                                            }
                                        }
                                        i = 55432;
                                        loopDestroyI: while (true) {
                                            i ^= 55449;
                                            switch (i) {
                                                case 17:
                                                    i = 55463;
                                                    continue;
                                                case 62:
                                                    break loopDestroyI;
                                                default:
                                                    continue;
                                            }
                                        }
                                    } catch (Exception e) {
                                        int i22 = 54657;
                                        loopD22: while (true) {
                                            i22 ^= 54674;
                                            switch (i22) {
                                                case 19:
                                                    i22 = 54688;
                                                    break;
                                                case 50:
                                                    break loopD22;
                                                default:
                                                    break loopD22;
                                            }
                                            C0016.m597(e);
                                            int i23 = 55556;
                                            loopD23: while (true) {
                                                i23 ^= 55573;
                                                switch (i23) {
                                                    case 17:
                                                        i23 = 55587;
                                                        continue;
                                                    case 54:
                                                        break loopD23;
                                                    default:
                                                        continue;
                                                }
                                            }
                                        }
                                    }
                                    C0016.m624(hashSet);
                                    i = 55432;
                                } catch (Throwable th2) {
                                    int i24 = 54533;
                                    while (true) {
                                        i24 ^= 54550;
                                        switch (i24) {
                                            case 19:
                                                i24 = 54564;
                                                break;
                                            case 50:
                                                C0016.m624(hashSet);
                                                throw th2;
                                        }
                                    }
                                }
                                break loopD19;
                            default:
                                break loopD19;
                        }
                    }
                    m366(m414(C0016.m573()));
                    m397(m471());
                    m397(m389());
                    m397(m367());
                    m397(m349());
                    return;
                case 47483:
                    break;
                default:
                    continue;
            }
            i5 = 48705;
        }
    }

    public void onDownloadClick(View view) {
        String string;
        int iLastIndexOf;
        p_0033.O_0009 o_0009;
        String str;
        if (this != null) {
            VideoView videoView = this.f2970O_0003;
            if (videoView != null) {
                String str2 = videoView.getmUrl();
                if (!TextUtils.isEmpty(str2)) {
                    O_0015 o_0015 = f2958O_0069;
                    if (o_0015 == null || (o_0009 = o_0015.f3097O_0043) == null || (str = o_0009.f942O_0006) == null) {
                        View viewFindViewById = findViewById(R.id.navigator_container);
                        string = viewFindViewById != null ? ((TextView) viewFindViewById).getText().toString() : "未知频道";
                    } else {
                        string = str;
                    }
                    String strReplaceAll = string.replaceAll("[\\\\/:*?\"<>|]", "_");
                    String str3 = ".ts";
                    boolean z = false;
                    try {
                        String path = Uri.parse(str2).getPath();
                        if (path != null && (iLastIndexOf = path.lastIndexOf(46)) > 0) {
                            String strSubstring = path.substring(iLastIndexOf);
                            if (strSubstring.matches("\\.[a-zA-Z0-9]+")) {
                                str3 = strSubstring;
                                if (strSubstring.equalsIgnoreCase(".mp4")) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            try {
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setPackage("idm.internet.download.manager.plus");
                                intent.setData(Uri.parse(str2));
                                intent.putExtra("title", strReplaceAll + " - 直播录制");
                                intent.addFlags(268435456);
                                startActivity(intent);
                                Toast.makeText(this, "已调用IDM Plus下载 " + strReplaceAll, 0).show();
                                return;
                            } catch (ActivityNotFoundException e) {
                                Toast.makeText(this, "未安装IDM Plus，请先安装", 1).show();
                                return;
                            } catch (Exception e2) {
                                Toast.makeText(this, "调用IDM Plus失败", 0).show();
                                return;
                            }
                        }
                        String str4 = strReplaceAll + str3;
                        File file = new File(p_0023.O_0001.f1335O_0014);
                        file.mkdirs();
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file2 = new File(file, str4);
                        try {
                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str2));
                            request.setTitle("视频下载");
                            request.setDescription("正在下载...");
                            request.setNotificationVisibility(1);
                            request.setDestinationUri(Uri.fromFile(file2));
                            ((DownloadManager) getSystemService("download")).enqueue(request);
                            Toast.makeText(this, strReplaceAll + " 已加入下载", 0).show();
                            return;
                        } catch (Exception e3) {
                            Toast.makeText(this, "下载失败：" + e3.getMessage(), 0).show();
                            return;
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            Toast.makeText(this, "暂无可用下载地址", 0).show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        String str;
        String str2;
        PopupWindow popupWindowM650;
        String str3;
        String str4;
        PopupWindow popupWindowM674;
        String str5;
        int iM657 = C0017.m657("۟ۦۣ");
        VideoView videoView = null;
        PopupWindow popupWindow = null;
        PopupWindow popupWindow2 = null;
        while (true) {
            switch (iM657) {
                case 56419:
                    iM657 = C0013.f2 - (C0014.f3 + (-7985)) <= 0 ? C0014.m221("ۨۤۨ") : (C0014.f3 * C0013.f2) + 1973321;
                    break;
                case 56574:
                    if (!m448(this)) {
                        str3 = "ۡۨۥ";
                        iM657 = C0013.m152(str3);
                    } else if (C0013.m114() <= 0) {
                        C0016.f9 = 17;
                        str5 = "ۧۨۦ";
                        iM657 = C0015.m552(str5);
                    } else {
                        iM657 = (C0013.f2 / C0015.f6) ^ 1755340;
                    }
                    break;
                case 1746751:
                    VideoView videoViewM101 = C0013.m101(this);
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM657 = C0013.m152("ۥۣۥ");
                        videoView = videoViewM101;
                    } else {
                        iM657 = (C0016.f9 ^ C0013.f2) + 1754555;
                        videoView = videoViewM101;
                    }
                    break;
                case 1746816:
                    return;
                case 1746846:
                    if ((C0015.f6 ^ (C0015.f6 - 9266)) <= 0) {
                        str = "۟۠ۤ";
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = C0017.f10 + C0017.f10 + 1753726;
                    }
                    break;
                case 1746908:
                    super.onPause();
                    if (C0017.f10 + (C0015.f6 ^ (-9907)) <= 0) {
                        C0014.m223();
                        iM657 = C0013.m152("ۡۡۡ");
                    } else {
                        iM657 = (C0014.f3 * C0013.f2) + 1968573;
                    }
                    break;
                case 1748673:
                    if (C0017.f10 % (C0015.f6 - 5663) <= 0) {
                        C0015.m553();
                        str3 = "ۢ۠ۦ";
                    } else {
                        str3 = "۟ۦۣ";
                    }
                    iM657 = C0013.m152(str3);
                    break;
                case 1748858:
                case 1751499:
                case 1752734:
                    str = "ۧۤ۠";
                    iM657 = C0015.m552(str);
                    break;
                case 1748894:
                    m319(C0013.m101(this));
                    iM657 = C0013.f2 >= 0 ? C0014.m221("ۦۢۤ") : (C0016.f9 % C0014.f3) + 55977;
                    break;
                case 1749636:
                    if (C0013.m143(popupWindow2)) {
                        if (C0016.f9 <= 0) {
                            C0014.m223();
                            iM657 = C0013.m152("ۥۤۥ");
                        } else {
                            str3 = "ۥۤۥ";
                            iM657 = C0013.m152(str3);
                        }
                    }
                    break;
                case 1749638:
                    if (popupWindow != null) {
                        if (C0015.f6 * C0015.f6 * 3304 <= 0) {
                        }
                        iM657 = C0013.m152("ۦۤ۠");
                    } else if (C0013.f2 >= 0) {
                        str2 = "ۣۧۨ";
                        popupWindowM650 = popupWindow2;
                        iM657 = C0015.m552(str2);
                        popupWindow2 = popupWindowM650;
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 1754539;
                    }
                    break;
                case 1751554:
                    C0017.m675(C0017.m674(C0014.m219()));
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 59;
                        str4 = "ۣۦ";
                        popupWindowM674 = popupWindow;
                        iM657 = C0015.m552(str4);
                        popupWindow = popupWindowM674;
                    } else {
                        iM657 = (C0016.f9 ^ C0016.f9) + 1754537;
                    }
                    break;
                case 1751679:
                    str3 = "ۡۨۥ";
                    iM657 = C0013.m152(str3);
                    break;
                case 1751772:
                    if (C0013.f2 >= 0) {
                        str2 = "ۣۧۨ";
                        popupWindowM650 = popupWindow2;
                        iM657 = C0015.m552(str2);
                        popupWindow2 = popupWindowM650;
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 1754539;
                    }
                    break;
                case 1752583:
                    if (C0014.m200() >= 26) {
                        str2 = "ۨۦ";
                        popupWindowM650 = popupWindow2;
                        iM657 = C0015.m552(str2);
                        popupWindow2 = popupWindowM650;
                    } else if ((C0015.f6 ^ (C0015.f6 - 9266)) <= 0) {
                        str = "۟۠ۤ";
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = C0017.f10 + C0017.f10 + 1753726;
                    }
                    break;
                case 1752614:
                    C0017.m675(C0016.m650(C0013.m142()));
                    str2 = "ۨۤۨ";
                    popupWindowM650 = popupWindow2;
                    iM657 = C0015.m552(str2);
                    popupWindow2 = popupWindowM650;
                    break;
                case 1753512:
                    iM657 = popupWindow2 != null ? C0014.m223() <= 0 ? C0017.m657("ۧۤ۠") : C0017.f10 + C0013.f2 + 1749209 : C0014.m221("ۨۤۨ");
                    break;
                case 1753570:
                    if (C0013.m143(popupWindow)) {
                        iM657 = (C0015.f6 ^ (C0017.f10 / (-4705))) >= 0 ? C0016.m643("ۧۤۦ") : (C0016.f9 | C0017.f10) ^ 1751485;
                    } else if (C0013.f2 >= 0) {
                        str2 = "ۣۧۨ";
                        popupWindowM650 = popupWindow2;
                        iM657 = C0015.m552(str2);
                        popupWindow2 = popupWindowM650;
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 1754539;
                    }
                    break;
                case 1754503:
                    if (videoView == null) {
                        str = "ۧۤ۠";
                        iM657 = C0015.m552(str);
                    } else if (C0017.f10 <= 0) {
                        C0015.f6 = 36;
                        iM657 = C0013.m152("ۣۨ۟");
                    } else {
                        iM657 = (C0014.f3 | C0014.f3) + 1752020;
                    }
                    break;
                case 1754531:
                    popupWindowM674 = C0017.m674(C0014.m219());
                    str4 = "ۢۡۥ";
                    iM657 = C0015.m552(str4);
                    popupWindow = popupWindowM674;
                    break;
                case 1754537:
                    popupWindowM650 = C0016.m650(C0013.m142());
                    str2 = "ۦۢۤ";
                    iM657 = C0015.m552(str2);
                    popupWindow2 = popupWindowM650;
                    break;
                case 1754661:
                    str5 = "ۡۧ۠";
                    iM657 = C0015.m552(str5);
                    break;
                case 1755340:
                    m365(C0013.m101(this));
                    str2 = "ۧۨۦ";
                    popupWindowM650 = popupWindow2;
                    iM657 = C0015.m552(str2);
                    popupWindow2 = popupWindowM650;
                    break;
                case 1755368:
                    m319(videoView);
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 69;
                        iM657 = C0017.m657("ۨ۠۠");
                    }
                    break;
                case 1755500:
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a6  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        VideoView videoViewM101 = null;
        int iM152 = C0013.m152("ۦۣۢ");
        while (true) {
            switch (iM152) {
                case 56478:
                case 1755376:
                    iM152 = (C0014.f3 % C0017.f10) + 1748054;
                    break;
                case 56543:
                    if (C0013.m173(C0016.m596(this)) == 0) {
                        iM152 = (C0017.f10 ^ C0015.f6) + 1749842;
                    } else {
                        if (C0015.m553() >= 0) {
                            str4 = "ۣۡۢ";
                        } else {
                            str4 = "ۧۢۨ";
                        }
                        iM152 = C0014.m221(str4);
                    }
                    break;
                case 56569:
                    C0013.m107(C0017.m652(this), 8);
                    iM152 = (C0017.f10 ^ C0015.f6) + 1751764;
                    break;
                case 1747899:
                    m319(C0013.m101(this));
                    m365(C0013.m101(this));
                    iM152 = (C0013.f2 / C0015.f6) + 1754656;
                    break;
                case 1748617:
                    return;
                case 1748647:
                    if (!m448(this)) {
                        iM152 = (C0014.f3 | C0013.f2) ^ (-1752070);
                    } else if (C0013.m173(C0017.m652(this)) != 0) {
                        iM152 = (C0015.f6 - C0014.f3) ^ (-1752986);
                    } else if (C0016.m649() >= 0) {
                        C0013.m114();
                        str5 = "ۡۧ۟";
                        iM152 = C0016.m643(str5);
                    } else {
                        iM152 = (C0016.f9 - C0014.f3) + 56690;
                    }
                    break;
                case 1748673:
                    iM152 = (C0017.f10 * C0014.f3) ^ 1952808;
                    break;
                case 1748771:
                    if (C0015.m553() >= 0) {
                        str4 = "ۣۡۢ";
                    } else {
                        str4 = "ۧۢۨ";
                    }
                    iM152 = C0014.m221(str4);
                    break;
                case 1748857:
                    C0013.m107(C0013.m116(this), 8);
                    iM152 = C0016.f9 / (C0017.f10 + (-2638)) != 0 ? C0014.m221("ۧۦ") : (C0017.f10 % C0017.f10) + 1753480;
                    break;
                case 1749638:
                    iM152 = (C0016.f9 + C0017.f10) ^ 1754471;
                    break;
                case 1749667:
                    if (C0014.f3 % (C0017.f10 ^ (-9715)) <= 0) {
                        C0015.m553();
                        iM152 = C0017.m657("ۢ۟");
                    } else {
                        iM152 = C0015.m552("ۧۤۥ");
                    }
                    break;
                case 1749790:
                    C0013.m107(C0016.m596(this), 8);
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 39;
                        str2 = "۠ۧۢ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0013.f2 % C0013.f2) + 1754477;
                    }
                    break;
                case 1750598:
                    C0014.m268(0);
                    iM152 = C0013.f2 - (C0013.f2 ^ (-3722)) >= 0 ? C0014.m221("ۡۡۡ") : (C0014.f3 / C0013.f2) + 1748618;
                    break;
                case 1750724:
                    if (C0015.f6 >= 0) {
                        str = "ۨ۠ۧ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 % C0015.f6) + 56101;
                    }
                    break;
                case 1751678:
                    iM152 = (C0014.f3 | C0013.f2) ^ (-1752070);
                    break;
                case 1751712:
                    if (C0013.m173(C0016.m554(this)) == 0) {
                        iM152 = C0017.m657("ۨۥۢ");
                    } else if (C0015.f6 >= 0) {
                        str = "ۨ۠ۧ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 % C0015.f6) + 56101;
                    }
                    break;
                case 1752461:
                    C0013.m165(this);
                    C0017.m656(this);
                    str2 = "۠ۧۢ";
                    iM152 = C0015.m552(str2);
                    break;
                case 1753480:
                    videoViewM101 = C0013.m101(this);
                    if (videoViewM101 == null) {
                        iM152 = (C0014.f3 % C0017.f10) + 1748054;
                    } else {
                        str2 = "ۣۨۧ";
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1753511:
                    super.onPictureInPictureModeChanged(z);
                    if (C0014.m200() < 26) {
                        iM152 = (C0014.f3 % C0017.f10) + 1748054;
                    } else if (C0016.f9 * C0013.f2 * 1940 >= 0) {
                        C0013.f2 = 83;
                        iM152 = C0015.m552("ۦۣۢ");
                    } else {
                        iM152 = C0014.m221("ۡ۠ۦ");
                    }
                    break;
                case 1753631:
                    C0013.m107(C0016.m647(this), 8);
                    if ((C0015.f6 | (C0013.f2 % 2670)) >= 0) {
                        C0016.m649();
                        iM152 = C0014.m221("ۧۨۡ");
                    } else {
                        iM152 = (C0014.f3 | C0017.f10) ^ 1754783;
                    }
                    break;
                case 1754477:
                    if (C0013.m173(C0016.m647(this)) == 0) {
                        if (C0015.m553() >= 0) {
                            C0013.f2 = 0;
                            iM152 = C0017.m657("ۨۥۢ");
                        } else {
                            iM152 = C0015.m552("ۦۦ۟");
                        }
                    } else if (C0014.f3 % (C0017.f10 ^ (-9715)) <= 0) {
                        C0015.m553();
                        iM152 = C0017.m657("ۢ۟");
                    } else {
                        iM152 = C0015.m552("ۧۤۥ");
                    }
                    break;
                case 1754536:
                    if (C0013.m173(C0013.m116(this)) != 0) {
                        iM152 = (C0016.f9 + C0017.f10) ^ 1754471;
                    } else if ((C0014.f3 ^ (C0017.f10 - 2206)) >= 0) {
                        C0017.f10 = 52;
                        iM152 = C0015.m552("ۤۦۢ");
                    } else {
                        str2 = "ۡۧ۟";
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 1754656:
                    if (C0016.m610(this)) {
                        C0014.m242(this);
                        iM152 = (C0016.f9 | C0017.f10) ^ 1750521;
                    } else {
                        iM152 = (C0014.f3 % C0017.f10) + 1748054;
                    }
                    break;
                case 1755401:
                    if (C0017.f10 * (C0014.f3 ^ (-7665)) >= 0) {
                        C0014.m223();
                        str3 = "ۧۢۨ";
                    } else {
                        str3 = "ۨ۠ۨ";
                    }
                    iM152 = C0015.m552(str3);
                    break;
                case 1755468:
                    m319(videoViewM101);
                    m365(C0013.m101(this));
                    if ((C0016.f9 ^ (C0013.f2 / 3673)) <= 0) {
                        C0016.m649();
                        iM152 = C0013.m152("ۤۥ۟");
                    } else {
                        str5 = "ۨۡۢ";
                        iM152 = C0016.m643(str5);
                    }
                    break;
                case 1755525:
                    C0013.m107(C0016.m554(this), 8);
                    str = "ۧۦ";
                    iM152 = C0014.m221(str);
                    break;
                case 1755618:
                    iM152 = (C0015.f6 - C0014.f3) ^ (-1752986);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    @Override // com.github.tvbox.osc.base.O_0001, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        VideoView videoViewM101 = null;
        int iM643 = C0016.m643("ۤ۟");
        while (true) {
            switch (iM643) {
                case 56443:
                    super.onResume();
                    spyp.show(this);
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        iM643 = C0014.m221("ۣۣۧ");
                    } else {
                        iM643 = (C0017.f10 % C0017.f10) ^ 1750593;
                    }
                    break;
                case 1746874:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 50;
                        str = "ۧۢۢ";
                    } else {
                        str = "ۤ۟";
                    }
                    iM643 = C0014.m221(str);
                    break;
                case 1750565:
                    if (C0013.f2 % (C0013.f2 % 7082) != 0) {
                        C0014.f3 = 97;
                        iM643 = C0016.m643("ۦۥ۟");
                    } else {
                        iM643 = (C0014.f3 * C0016.f9) + 1504760;
                    }
                    break;
                case 1750593:
                    videoViewM101 = C0013.m101(this);
                    if (C0015.m553() < 0) {
                        iM643 = C0016.m643("ۧۤۧ");
                    } else {
                        C0017.m696();
                        iM643 = C0014.m221("ۨ۟ۡ");
                    }
                    break;
                case 1753606:
                    this.f3013O_0033 = false;
                    iM643 = C0014.m221("ۨ۟ۡ");
                    break;
                case 1754503:
                    m418(videoViewM101);
                    if (C0014.f3 % (C0015.f6 - 6270) <= 0) {
                        C0015.m553();
                        iM643 = C0016.m643("ۧۤۧ");
                    } else {
                        iM643 = (C0016.f9 % C0014.f3) ^ 1754044;
                    }
                    break;
                case 1754538:
                    if (videoViewM101 != null) {
                        str = "ۣۣۧ";
                        iM643 = C0014.m221(str);
                    } else if (C0013.f2 % (C0013.f2 % 7082) != 0) {
                        C0014.f3 = 97;
                        iM643 = C0016.m643("ۦۥ۟");
                    } else {
                        iM643 = (C0014.f3 * C0016.f9) + 1504760;
                    }
                    break;
                case 1755338:
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str;
        int iM552 = C0015.m552("ۡ۟ۨ");
        while (true) {
            switch (iM552) {
                case 56576:
                    return;
                case 1748618:
                    this.f3006O_0086 = m482((p_0012.O_0002) ((p_0012.O_0008) iBinder));
                    if ((C0014.f3 ^ (C0017.f10 + 1774)) > 0) {
                        iM552 = (C0014.f3 | C0015.f6) + 56837;
                    } else {
                        C0017.f10 = 46;
                        iM552 = C0014.m221("ۦۨۨ");
                    }
                    break;
                case 1753702:
                    if (C0015.f6 - (C0016.f9 - 5250) <= 0) {
                        C0014.m223();
                        str = "۠ۢ۠";
                    } else {
                        str = "ۡ۟ۨ";
                    }
                    iM552 = C0016.m643(str);
                    break;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int iM552 = C0015.m552("۠۟۟");
        while (true) {
            switch (iM552) {
                case 56327:
                    iM552 = C0016.m643(C0013.m114() <= 0 ? "ۦۤۦ" : "۠۟۟");
                    break;
                case 1747648:
                    return;
            }
        }
    }

    public final void onStkbop() {
        String str = null;
        int iM221 = C0014.m221("۟ۥۥ");
        while (true) {
            switch (iM221) {
                case 1746879:
                    super.onStop();
                    if (C0013.m114() > 0) {
                        str = "۠ۧۢ";
                    } else {
                        iM221 = C0014.m221("۟ۥۥ");
                    }
                    break;
                case 1747899:
                    this.f3013O_0033 = true;
                    iM221 = C0016.m643("ۥۢۢ");
                    continue;
                case 1752549:
                    return;
                case 1754567:
                    if (C0017.m696() <= 0) {
                        str = "ۣۣۤ";
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1746879;
                    }
                    break;
                default:
                    continue;
            }
            iM221 = C0016.m643(str);
        }
    }

    @Override // com.nagasoft.player.UrlChanged
    public final void onUrlChanged(String str) {
        String str2 = null;
        int iM657 = C0017.m657("ۨۦۨ");
        while (true) {
            switch (iM657) {
                case 56290:
                    C0016.m608(C0017.m671(this), 21);
                    if (C0014.f3 / (C0013.f2 + 2154) != 0) {
                        str2 = "ۨۦۨ";
                    } else {
                        iM657 = (C0016.f9 - C0016.f9) + 1753449;
                    }
                    break;
                case 1750660:
                    if (C0013.m114() <= 0) {
                        iM657 = C0013.m152("۠ۦ۟");
                    } else {
                        iM657 = C0014.m221("ۨۦۨ");
                        continue;
                    }
                    break;
                case 1753449:
                    return;
                case 1755562:
                    C0013.m117(this, str);
                    str2 = "۟ۡ";
                    break;
                default:
                    continue;
            }
            iM657 = C0016.m643(str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x008d A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        com.github.tvbox.osc.ui.dialog.O_0010 o_0010M228;
        String str;
        String str2;
        boolean zM125 = false;
        int iM221 = C0014.m221("ۨۨۦ");
        com.github.tvbox.osc.ui.dialog.O_0010 o_0010 = null;
        Boolean bool = null;
        O_0008 o_0008 = null;
        while (true) {
            switch (iM221) {
                case 1746789:
                    if (C0013.f2 * (C0017.f10 % 5842) >= 0) {
                        C0016.m649();
                        str2 = "ۡ۠ۥ";
                    } else {
                        str2 = "ۨۨۦ";
                    }
                    iM221 = C0015.m552(str2);
                    break;
                case 1746846:
                    if (C0013.m173(C0013.m127(this)) == 0) {
                        iM221 = (C0015.f6 ^ C0014.f3) + 1750104;
                    } else {
                        if (C0013.f2 - (C0016.f9 ^ (-7849)) <= 0) {
                            C0014.m223();
                            str = "ۣۧ۠";
                        } else {
                            str = "ۦۢ۠";
                        }
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1747684:
                    O_0008 o_0008M671 = C0017.m671(this);
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("۠۠ۤ");
                        o_0008 = o_0008M671;
                    } else {
                        iM221 = 1304597 ^ (C0015.f6 * C0015.f6);
                        o_0008 = o_0008M671;
                    }
                    break;
                case 1747842:
                    return;
                case 1748645:
                    if (C0014.m200() >= 26) {
                        iM221 = (C0015.f6 | C0017.f10) ^ (-1749574);
                    } else if ((C0014.f3 ^ (C0016.f9 + 7828)) <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۤۥۤ");
                    } else {
                        iM221 = C0017.m657("۠ۥۧ");
                    }
                    break;
                case 1749575:
                    if (zM125) {
                        if ((C0016.f9 | (C0015.f6 ^ (-9098))) <= 0) {
                            C0017.m696();
                            iM221 = C0016.m643("ۦۢ۠");
                        } else {
                            iM221 = C0014.m221("ۦۤۤ");
                        }
                    } else if ((C0014.f3 ^ (C0016.f9 + 7828)) <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۤۥۤ");
                    } else {
                        iM221 = C0017.m657("۠ۥۧ");
                    }
                    break;
                case 1749577:
                    if (C0013.f2 - (C0016.f9 ^ (-7849)) <= 0) {
                        C0014.m223();
                        str = "ۣۧ۠";
                    } else {
                        str = "ۦۢ۠";
                    }
                    iM221 = C0014.m221(str);
                    break;
                case 1749663:
                    zM125 = C0013.m125((Boolean) m460(C0017.m697(m359(), 1490, 4, 3234), bool));
                    if (C0016.f9 + (C0014.f3 - 6028) >= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۢۦۦ");
                    } else {
                        str2 = "ۡ۠ۤ";
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1749794:
                    C0013.m107(C0013.m127(this), 8);
                    if (C0016.f9 + (C0015.f6 - 6194) >= 0) {
                        iM221 = C0014.m221("ۨۨۦ");
                    } else {
                        str2 = "ۦۢ۠";
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1750788:
                    if ((C0014.f3 ^ (C0016.f9 + 7828)) <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۤۥۤ");
                    } else {
                        iM221 = C0017.m657("۠ۥۧ");
                    }
                    break;
                case 1753482:
                    C0017.m705(o_0008, C0014.m255(C0014.m219()));
                    str2 = "۠ۥۧ";
                    iM221 = C0015.m552(str2);
                    break;
                case 1753508:
                    o_0010M228 = C0014.m228(C0013.m142());
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۦۡۥ");
                        o_0010 = o_0010M228;
                    } else {
                        iM221 = C0015.m552("۠۠ۤ");
                        o_0010 = o_0010M228;
                    }
                    break;
                case 1753574:
                    m313(this);
                    if (C0016.f9 > 0) {
                        str = "ۣ۟ۤ";
                        iM221 = C0014.m221(str);
                    } else {
                        C0013.f2 = 85;
                        iM221 = C0014.m221("ۦۤۤ");
                    }
                    break;
                case 1753636:
                    C0017.m705(o_0008, o_0010);
                    o_0010M228 = o_0010;
                    iM221 = C0015.m552("ۦۡۥ");
                    o_0010 = o_0010M228;
                    break;
                case 1755622:
                    Boolean boolM577 = C0016.m577(C0017.m658(C0013.m177()));
                    iM221 = 1749784 + (C0016.f9 - C0014.f3);
                    bool = boolM577;
                    break;
                default:
                    return;
            }
        }
    }

    public void onopenkubanclick(View view) {
        PackageManager packageManager = getPackageManager();
        String str = null;
        try { str = "/storage/emulated/0/" + packageManager.getApplicationInfo(getPackageName(), 0).loadLabel(packageManager).toString() + "/backup/酷9伴侣.apk"; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try {
            getPackageManager().getPackageInfo("com.ku9banlu.myapp", 0);
            Intent intent = new Intent();
            intent.setClassName("com.ku9banlu.myapp", "com.ku9banlu.myapp.MainActivity");
            startActivity(intent);
        } catch (PackageManager.NameNotFoundException e) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setDataAndType(FileProvider.getUriForFile(this, getApplicationContext().getPackageName().concat(".fileprovider"), new File(str)), "application/vnd.android.package-archive");
            intent2.addFlags(268435456);
            intent2.addFlags(1);
            startActivity(intent2);
            Toast.makeText(this, "未安装，正在安装...", 0).show();
        }
    }

    public void onshowbfyjcClick(View view) {
        zy.show(this);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x010c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public void setTimeAbdSpeedColor(View view) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۣ۠ۥ");
        String str3 = null;
        GradientDrawable gradientDrawable = null;
        while (true) {
            switch (iM657) {
                case 1746881:
                    return;
                case 1749634:
                    if (!C0016.m584(str3)) {
                        if (C0014.m223() <= 0) {
                            C0017.m696();
                            str2 = "ۤۡۥ";
                        } else {
                            str2 = "ۣۣۣ";
                        }
                        iM657 = C0017.m657(str2);
                    } else if (C0014.f3 / (C0013.f2 * 1991) != 0) {
                        C0015.m553();
                        iM657 = C0013.m152("۟ۢۡ");
                    } else {
                        iM657 = (C0013.f2 % C0014.f3) + 1752883;
                    }
                    break;
                case 1750568:
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    iM657 = 1753451 + (C0017.f10 ^ C0017.f10);
                    gradientDrawable = gradientDrawable2;
                    break;
                case 1750659:
                    C0016.m603(gradientDrawable, C0017.m723(str3));
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 82;
                        iM657 = C0014.m221("ۣ۠ۥ");
                    } else {
                        iM657 = (C0015.f6 / C0013.f2) + 1752488;
                    }
                    break;
                case 1751560:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        str = "ۣۦ";
                        iM657 = C0014.m221(str);
                    } else {
                        iM657 = (C0013.f2 - C0014.f3) ^ (-1750421);
                    }
                    break;
                case 1752489:
                    C0017.m698(gradientDrawable, C0014.m220(C0013.m177()) * C0013.m96(C0014.m207(this)));
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۨ۠۠");
                    } else {
                        iM657 = (C0017.f10 | C0016.f9) + 1752703;
                    }
                    break;
                case 1753451:
                    String strM195 = C0014.m195(C0013.m177());
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 99;
                        iM657 = C0013.m152("۟ۥۧ");
                        str3 = strM195;
                    } else {
                        iM657 = 1754444 + (C0015.f6 / C0016.f9);
                        str3 = strM195;
                    }
                    break;
                case 1753662:
                    C0017.m666(view, gradientDrawable);
                    if ((C0017.f10 | (C0017.f10 * (-6554))) >= 0) {
                        C0014.m223();
                        iM657 = C0016.m643("ۣۣۣ");
                    } else {
                        str = "۟ۥۧ";
                        iM657 = C0014.m221(str);
                    }
                    break;
                case 1754443:
                    if (C0016.m567(C0014.m240(C0017.m661(), str3))) {
                        iM657 = (C0013.f2 * C0017.f10) + 2073108;
                    } else if (C0014.f3 / (C0013.f2 * 1991) != 0) {
                        C0015.m553();
                        iM657 = C0013.m152("۟ۢۡ");
                    } else {
                        iM657 = (C0013.f2 % C0014.f3) + 1752883;
                    }
                    break;
                case 1755368:
                    if (C0014.f3 / (C0013.f2 * 1991) != 0) {
                        C0015.m553();
                        iM657 = C0013.m152("۟ۢۡ");
                    } else {
                        iM657 = (C0013.f2 % C0014.f3) + 1752883;
                    }
                    break;
                default:
                    return;
            }
        }
    }
}
