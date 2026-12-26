package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0105;
import p_0037.O_0048;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomLayoutManager;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.warkiz.widget.IndicatorSeekBar;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.dnsoverhttps.DnsOverHttps;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.render.RenderViewFactory;
import xyz.doikki.videoplayer.render.TextureRenderViewFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class O_0042 implements View.OnKeyListener, View.OnClickListener {
    public static int O_0029 = 0;

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public static int f3276O_0030 = 0;

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public static int f3277O_0038 = 0;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public static int f3278O_0041 = 1;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f8short = {28286, 20880, 29483, 31884, 30061, 21222, 19572, 25594, 31088, -30176, -26682, 25894, 28468, 28327, -32729, 29943, 22830, 30547, 28809, 32558, -30827, -26062, 30614, 30769, 25716, 31600, -30220, 32036, 21099, 23385, -30310, 32074, 22974, -31807, -32745, 29895, 21593, 19449, -29039, 31297, 24560, 27664, -32112, 30272, 25646, 30755, -30106, 32438, -32727, 29131, 27763, 22213, 32355, -25542, 24716, 17619, -31224, 28283, 26863, 25885, 26226, 32096, -28142, -29695, 25699, 28034, 30250, 24026, 2951, 2945, 2950, 2949, -25649, -25722, 26928, -29257, 22010, 27719, 24122, 28743, -25231, 29522, 26922, -25981, -28141, -25903, -28545, -26435, 27890, 30156, 20776, -29865, -30563, -27334, 967, 978, 965, -30688, -27257, 2261, 2252, 2256, 2257, -32388, 28431, 553, 527, 537, 526, 573, 539, 537, 530, 520, 2731, 2694, 2690, 2695, 2694, 2705, 2704, 22423, -29208, 1508, 1509, 1523, 1507, 21142, -25365, 3175, 3174, 3184, 3168, 24704, 32644, 25416, -27830, 28249, 29021, 30518, -26504, 21642, -28939, 20579, 28314, 22032, -26515, 24187, 24706, 21685, -28629, 1411, 1430, 1409, 21910, -28408, 25043, -32470, -28103, -32410, 23078, 22366, 21710, 26414, 27159, -30250, 24248, 25124, -32113, 20998, 30677, -27252, -26641, 22900, -27965, -30049, 24760, 24860, -28197, -24903, 23143, 18933, -28972, 32566, -29561, 22769, 25834, 21624, 21573, -30492, -30304, -27583, 22094, 30771, 22352, -27698, 24037, 32290, 22031, 20977, 24078, 30870, 22699, -26785, -26816, 22202, 21908, 24251, 28514, 29551, -30572, 28322, 30365, 21206, -30207, 32726, -30242, -29176, -32640, 21750, 21034, 26016, -29496, 22718, -30557, 23006, -26814, 21641, 24085, 27039, 28431, 24339, -32283, -28494, -26821, -28209, 27581, 24211, 22192, 31346, 30925, 21309, 537, 524, 539, 24073, 31590, 24200, 24689, -31800, 30488, 27838, 30689, 27595, 21777, 26977, 28543, 21782, 17132, -29784, -27501, 22215, 26530, 32260, -25558, 17779, -27696, -29207, 22572, -30787, 29549, 28115, -27214, 26278, 24760, 2156, 2174, 2169, -28427, 24583, 20595, 23186, 3006, 2996, 2985, -31864, -27937, 25161, 28976, 23619, -31339, 28062, 22704, 22622, 19871, 19757, 25251, -32143, 20680, 17966, 27040, 407, 390, 390, 20023, 25017, 2727, 2746, 2748, 29318, -31991, 1649, 1644, 1642, -30381, -28705, 32412, 31928, -29820, 31334, 3062, 3061, 3060, 29651, -32164, 870, 869, 868, -29632, -30004, 3100, 3073, 3094, 29749, -31302, 3213, 3216, 3207, -31833, -31445, -29491, 22118, 29866, 24302, -27217, -32557, 1164, 1163, 1159, 1156, 2274, 2284, 2277, 21229, 23491, 22125, 23609, 893, 890, 828, 2276, 2279, 2212, 677, 739, 625, 624, 563, 1414, 1410, 1476, 2329, 2331, 2392, 3126, 3127, 30165, 22537, -25142, -31783, 596, 598, 31668, 22120, -27733, -29256, 22269, -28061, -27069, -30640, 2595, 29632, 24092, -25633, -31284, 1634, 32643, 21087, -26724, -30321, 2550, 28689, 24013, -26610, -31203, 2859, 2842, 2823, 2827, 2826, 2829, 2842, 3273, 3311, 3304, 3324, 3323, 3321, 3327, 797, 778, 793, 1613, 1628, 1608, 29854, 30394, 23008, 24669, 2622, 2643, 23523, 25182, 259, 309, 292, -29356, -30078, -26373, -31157, 27840, 28877, 2403, 2404, 2426, 25019, 24616, 21374, 1349, 1395, 1395, 1405, 1346, 1401, 26241, 31372, 32164, 25640, -27974, -29686, 31862, 26106, -29327, 21627, 29777, 26120, 18063, 30372, 23045, 30407, 2098, 19719, 32044, 20877, 32079, 953, 20177, 32558, 21495, 32565, 22795, -31884, 22810, 30168, 2773, 2752, 2775, 26632, 22896, 22213, 29610, 795, 782, 793, 19806, 30122, 24331, 31332, -26829, -32177, -28547, 21180, 30813, 23574, 20912, 28489, 638, 512, 614, 21709, 27188, 19755, 21371, -28510, 24656, 18028, -25487, 27779, 18995, 2248, 2285, 2254, 2300, 2280, 2299, 2285, 2307, 2343, 2355, 2358, 2411, 22437, -27845, -29872, -32383, -26728, -28565, 2502, 2499, 2501, 1199, 1159, 1159, 1167, 1156, 1165, 31947, 21115, 27075, 23789, 25442, 23877, 27699, 22813, 27692, 20565, 25795, 31687, 18894, 28986, 25072, 32500, -31895, 28407, 27825, 29621, 21887, -28794, 23358, 25348, -31276, 20497, -31235, 21916, 1539, 1562, 21060, -30816, 21093, 26049, -25184, 23866, 25539, 28227, 17714, 25814, -25417, 2706, 2691, 2691, 30144, 20875, 26222, -25073, 23164, -32765, 18016, -30954, 26994, -28397, 24667, 20551, 21856, -28897, 26001, -25104, 3025, 3012, 3027, 29831, 20684, 27852, 29640, 30115, -25875, 20566, 25526, 28303, -29362, 30996, -25779, -26322, 22453, 21588, -28470, 24289, 32038, 21179, 21829, 23226, 31778, 21943, -26045, -26020, 23462, -31136, 24662, 30825, 23586, -31438, 28901, -30995, -32453, -29545, 22753, 24125, 27063, -27539, 22438, 23866, 27312, 23568, 22335, 25660, 21536, -29994, -25727, -25430, -27704, 22294, 17540, 20687, 28214, -24665, 23910, 22324, 28430, -30242, 23579, 27765, 20542, -31583, 21696, -30594, -26811, 18679, 26489, 25856, 18715, 25145, 25623, 27762, -28939, 32535, 3283, 3266, 3266, 17267, 27901, 30543, 25131, 24973, 25289, 25244, 22702, -1949, 1907, 25282, 24966, 25043, 23521, -1236, 1084, 1031, 13367, 19416, 23867, 22980, 29651, -28200, -25426, 27574, -31755, 17004, 23392, 16916, 3310, 3323, 3313, 3323, 3325, 3327, 3316, 3235, 3235, 21402, 25098, 21001, -3178, 24432, 28490, 17153, -29504, 22674, 20687, 30112, 24069, -29593, -3178, 28378, 27539, -32290, 25098, 27647, -29328, 29643, 17040, 3254, 3258, -31755, 17004, 17047, 24408, 17044, 16993, 17359, 24236, 17350, 3254, 3258, 17040, 17338, 3254, 3258, 23602, 22466, 3254, 3258, 17041, -31769, 30675, 23839, 22307, 15512, -31755, 17004, 24023, -32349, 17038, 16991, 17153, 25041, -30897, 17381, 31154, 3254, 3258, -30867, 16916, 22291, -31649, 22676, 3240, 3246, 20629, 26988, 23839, 24250, -25858, 15512, -31755, 17004, 17381, 31154, -30867, -25361, 22290, 31330, 24041, 24655, 21265, 24655, -31394, -3178, 29979, 26616, 26784, 21180, 16993, 17359, -32290, 25098, -31935, -31530, 17338, 26679, -3178, 27052, -32349, 28300, 22964, 24524, 30675, 15512, 3216, -31755, 17004, 27002, 24193, 21088, 16993, 17359, -25107, 3235, 22679, 17107, 31262, 22274, 26915, 29502, 15515, 24054, 17293, 24429, 28300, 29643, 30275, -3178, -32590, -25944, 17040, 21449, 24397, -27123, -3173, 21784, 27539, 32427, 21991, -29537, -29328, 21088, 29278, 29277, -3178, -30867, -25361, 22290, 17040, -31894, -31394, 24195, 15512, 3216, 28361, 24479, 24220, 24395, -30867, 17223, 31171, 23904, 21918, 3216, 3314, 3310, 3310, 3306, 3305, 3232, 3253, 3253, 3325, 3315, 3310, 3314, 3311, 3320, 3252, 3321, 3317, 3319, 3253, 3289, 3323, 3310, 3276, 3317, 3326, 3278, 3276, 3285, 3324, 3324, 3315, 3321, 3315, 3323, 3318, 3253, 3278, 3276, 3288, 3317, 3298, 3285, 3273, 3289, 3216, 3314, 3310, 3310, 3306, 3305, 3232, 3253, 3253, 3325, 3315, 3310, 3314, 3311, 3320, 3252, 3321, 3317, 3319, 3253, 3310, 3323, 3313, 3323, 3325, 3327, 3316, 3235, 3235, 3253, 3288, 3317, 3298, 3216, -31755, 17004, -25486, 24220, 3315, 3321, 3317, 3316, 29114, 27594, 27647, -29328, 3315, 3321, 3317, 3316, 3324, 3317, 3316, 3310, 21225, 24426, -3178, 29114, 27594, 16991, 17153, 21221, 
    21949, 31154, 28333, 16958, 25051, 22524, 17146, 17381, 31154, -3178, 27568, 29269, 3315, 3321, 3317, 3316, 3324, 3317, 3316, 3310, 28300, 24044, 24041, -29490, 24054, 24418, 17148, -25608, 28434, 27609, -30942, 24437, -3178, 17047, 21261, 31154, 16916, 16993, 17359, 23004, 17024, 31154, -25458, 15512, -32551, -28274, 24856, 29281, 3066, 3048, 3055, 3067, 3044, 3048, 3066, 22829, -31504, 30710, 23558, 24040, -26250, 22688, 21391, -24845, -28271, 21839, 18141, -27856, -29844, 24907, 24815, 2676, 17553, 28539, 26965, 2589, 2590, 2591, -31817, 29269, -25039, -26427, 25271, 22425, 1519, 19210, 24800, 26318, 1418, 1431, 1408, -29652, 32206, 22512, 23775, 28636, 24512, -32458, -28575, -26443, 23422, 20962, 26216, -30388, 23866, -29401, 23642, 2971, 2946, 2953, 2973, 2978, 3006, 2980, 3001, 2980, 2978, 2979, -32185, 22065, 20717, 26471, -30436, 31947, -30013, -29419, -31618, 29097, -30815, -32649, 22096, 21666, 24461, -2898, -32683, 26442, 27309, 22632, 28244, 23249, -25009, -30688, 28182, 30249, 21090, 22678, 21433, 25184, 32365, 22637, -26727, -26746, 22140, 21431, 21577, 23478, 32046, 22855, -25127, 21490, 28725, -31738, -26137, 23528, 30101, 26785, 22579, 22542, -31569, -29391, 22855, -28830, 32384, 21657, -25884, 2632, 2633, 2655, 2639, 23508, -32341, 2439, 2438, 2448, 2432, 31894, -24881, -25428, 21047, 21357, 28657, -28838, 24531, 22391, 25751, 27054, -30097, -24672, -29441, 22463, 23239, 21073, -26929, 26132, -30995, 20693, -27573, 483, 502, 481, 23121, -27604, 21050, 27843, 23139, -32740, 24202, 24691, 25900, 31272, 31811, -27891, 25820, 31704, 26388, -26858, 3235, 3244, 3235, 23043, 25039, 32459, 24141, 31300, -27173, 25967, -32280, 22949, 24600, 28487, 26278, 32014, 22270, 24713, 21120, 26787, -28478, 1767, 1782, 1782, 31157, 24062, -1607, 25644, 22053, 27654, -27545, 21757, 27140, 26500, 19701, -740, 25702, 22127, 27724, -27603, 524, 537, 526, 32090, 22801, 26574, 19647, -682, 27951, 24358, 25861, -25244, 27692, 23600, 22807, -31896, 28295, 17910, -3041, 25172, 20573, 27262, -28129, 22921, 19056, -29946, 29439, 31530, 31399, 22124, -29677, 25084, 19085, -1180, -30738, 22415, 1040, 1033, 20567, -31309, 20598, 21020, -30491, 23645, 25703, -32073, 22386, 26283, 30274, 26133, 23001, 25059, -30925, 21238, 20908, -30598, 25183, 24689, 21855, -31476, -27557, 25805, 30644, 21101, 22668, 2464, 2474, 2487, 1646, 1650, 1650, 1654, 1653, 1596, 1577, 1577, 1634, 1640, 1653, 1576, 1655, 1651, 1639, 1634, 1599, 1576, 1640, 1635, 1650, 1577, 1634, 1640, 1653, 1579, 1655, 1651, 1635, 1652, 1663, 2547, 2543, 2543, 2539, 2536, 2465, 2484, 2484, 2559, 2549, 2536, 2485, 2554, 2559, 2556, 2542, 2554, 2537, 2559, 2485, 2552, 2548, 2550, 2484, 2559, 2549, 2536, 2486, 2538, 2542, 2558, 2537, 2530, 2522, 2502, 2502, 2498, 2497, 2440, 2461, 2461, 2518, 2524, 2497, 2460, 2517, 2525, 2525, 2517, 2526, 2519, 2461, 2518, 2524, 2497, 2463, 2499, 2503, 2519, 2496, 2507, 2754, 2782, 2782, 2778, 2777, 2704, 2693, 2693, 2766, 2757, 2754, 2692, 2713, 2716, 2714, 2692, 2761, 2756, 2693, 2766, 2756, 2777, 2695, 2779, 2783, 2767, 2776, 2771, 2664, 2676, 2676, 2672, 2675, 2618, 2607, 2607, 2660, 2670, 2675, 2606, 2657, 2668, 2665, 2660, 2670, 2675, 2606, 2659, 2671, 2669, 2607, 2660, 2670, 2675, 2605, 2673, 2677, 2661, 2674, 2681, 527, 531, 531, 535, 532, 605, 584, 584, 515, 520, 527, 585, 535, 530, 517, 584, 515, 521, 532, 586, 534, 530, 514, 533, 542, 3124, 3110, 3105, 3125, 3114, 3110, 3124, 24291, -31938, 28728, 23496, 31316, 19943, 589, 607, 600, 588, 595, 607, 589, 613, 592, 585, 601, 597, 606, 607, 26557, 19660, 22948, 29066, 593, 591, 515, 532, 594, 595, 606, 607, 630, 597, 603, 606, 595, 596, 605, 530, 531, 21454, 27959, -25434, 24167, 262, 376, 286, 22453, 26956, 20051, 20483, 20853, 30156, 30872, 23763, 22667, 22264, 21857, 22419, 23740, 24173, 24724, 30592, 21451, -2145, 21653, 18072, -30738, 24173, 24724, -30368, 28607, 24483, 3092, 3073, 3094, 20484, 30059, 25475, 21407, 22185, 31339, 24432, 27792, 27671, 22177, 27913, 28932, 30252, 28576, 27730, 28097, -31935, 30609, 27853, -30646, 20487, 27066, 1918, 1890, 1890, 1894, 1893, 1836, 1849, 1849, 1906, 1907, 1908, 1891, 1905, 1890, 1908, 1893, 1848, 1895, 1895, 1848, 1909, 1913, 1915, 21548, 25929, 1651, 1566, 22446, 28179, 25659, 21684, 2987, 3014, 23158, 25547, 28179, 26406, 22867, -31602, -2817, 17548, 32475, 30472, 29996, 23158, 25547, 2507, 2509, 2523, 2529, 2509, 2510, 2523, 2523, 2522, 2503, 2529, 2525, 2514, 2527, 2509, 2509, 2514, 2513, 2527, 2522, 2523, 2508, 656, 662, 640, 698, 641, 640, 669, 649, 650, 644, 641, 640, 663, 698, 662, 640, 663, 659, 652, 646, 640, 2474, 2503, 22647, 25034, 21115, -32457, 20675, -31529, 2504, 2514, 21115, -32457, 23287, 18431, 21162, 24282, 2172, 2065, 22945, 24604, 28430, 21421, -32543, -2264, 22308, 20975, 21421, -32543, 24241, 28628, 28749, 29289, 23859, 25742, 28326, 24105, 2500, 2498, 2501, 2502, -26228, -26171, 26250, 28523, 29891, 24371, 28539, 29801, -25829, -31480, -31335, 28138, 27518, 26252, -28854, 24051, 19221, 25755, -30355, 23508, 22034, 28831, 745, 755, 755, -31782, 20835, 24559, 23443, 2142, 2116, 2116, 1831, 1840, 1855, 30012, 24664, 1870, 1876, 1876, 22429, 24391, 32348, 27448, 3118, 3124, 3124, 29594, 29207, 28848, 23360, 3313, 3307, 3307, 29542, 29419, 22586, 30151, 3085, 3095, 3095, 24937, 31286, 31704, 31317, 558, 560, 575, 560, 3230, 3287, 3276, 3273, 3276, 3277, 3285, 3276, 3202, 3281, 3281, 3275, 3270, 3228, 639, 1067, 1045, 1082, 1045, 592, 594, 607, 596, 593, 600, 2472, 2468, 2469, 2469, 2478, 2472, 2495, 2466, 2493, 2466, 2495, 2482, 30720, 31117, 30183, 26448, 1899, 1905, 1905, 27698, 22889, 31645, 31248, 30330, 25805, 1270, 1260, 1260, 24876, 31645, 31248, 1508, 1533, 1421, 1421, 1421, 1421, 21149, 21229, 1431, 1421, 1421, 24477, 19353, -28812, 31652, 21165, -25392, 17369, 27735, 25655, 22405, 21150, 19376, -25325, 22412, 26345, -30619, 28358, -29989, 29778, 1130, 1139, 1135, 1134, -29245, 25520, 24555, 24475, 2291, 30818, 22816, 21821, 18300, 27403, 29153, 27602, -25483, -26218, 30645, 2227, 2238, 2234, 2239, 2238, 2217, 2216, 2290, 2000, 2005, 1994, 2009, 2019, 2006, 1999, 2003, 2002, 2019, 2000, 2005, 1999, 1992, 26882, 29544, -31494, 23052, 2881, 31696, 23186, 17893, 30109, 29544, 27788, 31842, -32611, 28007, 2880, 2915, 1717, 1705, 1700, 1724, 1696, 1719, 1677, 1700, 1718, 1709, 1672, 1700, 1717, 3306, 3318, -30070, 31592, 26320, 23654, 32599, -25330, 25016, 17895, 23986, -29263, 31073, 18484, -31277, 21850, 28811, 23986, 1597, 21501, -31746, 30510, 21264, -29796, 23317, 32452, 21501, 2162, 24458, 
    -28791, 31577, 24423, -30741, 22370, 29363, 24458, 22167, -28344, 1029, 1683, 1703, 1685, 1699, 1706, 1699, 1701, 1714, 1699, 1698};

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f3279O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0037.O_0057 f3280O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0037.O_0075 f3281O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0037.O_0033 f3282O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final CustomRecyclerView f3283O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final CustomRecyclerView f3284O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final CustomRecyclerView f3285O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final LinearLayout f3286O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final LinearLayout f3287O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final LinearLayout f3288O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final LinearLayout f3289O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final LinearLayout f3290O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final LinearLayout f3291O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final PopupWindow f3292O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final Handler f3293O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public O_0051 f3294O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public O_0070 f3295O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public O_0041 f3296O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public O_0053 f3297O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public O_0045 f3298O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public O_0037 f3299O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public O_0043 f3300O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public O_0031 f3301O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public O_0061 f3302O_0031;
    public final View O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public final p_0015.O_0001 f3303O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public TextView f3304O_0028;

    /* JADX WARN: Code duplicated, block: B:321:0x143f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x1052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x103d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x1430 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x1e23 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x1e1d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x19eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x19de A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0097. Please report as an issue. */
    public O_0042(LivePlayActivity livePlayActivity) {
        ArrayList arrayList;
        ArrayList arrayList2;
        p_0033.O_0012 o_0012;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        int i;
        String str2;
        p_0033.O_0012 o_00122;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String strM171;
        String str3;
        ArrayList arrayList7;
        ArrayList arrayList8;
        String str4;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i2;
        String str5;
        String str6;
        p_0033.O_0012 o_00123;
        String str7;
        boolean z;
        String str8;
        String str9;
        LinearLayout linearLayout;
        p_0037.O_0033 o_0033;
        int i3;
        String str10;
        int i4;
        String str11;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        String str12;
        ArrayList arrayList14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        ArrayList arrayList17;
        ArrayList arrayList18;
        Object obj;
        ArrayList arrayList19;
        p_0033.O_0012 o_00124;
        ArrayList arrayList20;
        ArrayList arrayList21;
        ArrayList arrayList22;
        String str13;
        String str14;
        ArrayList arrayList23;
        String str15;
        String str16;
        int i5;
        LinearLayout linearLayout2 = null;
        int i6 = 0;
        ViewGroup.LayoutParams layoutParams = null;
        p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        ArrayList arrayList24 = null;
        ArrayList arrayList25 = null;
        ArrayList arrayList26 = null;
        ArrayList arrayList27 = null;
        ArrayList arrayList28 = null;
        ArrayList arrayList29 = null;
        String str17 = null;
        ArrayList arrayList30 = null;
        ArrayList arrayList31 = null;
        ArrayList arrayList32 = null;
        ArrayList arrayList33 = null;
        ArrayList arrayList34 = null;
        ArrayList arrayList35 = null;
        ArrayList arrayList36 = null;
        ArrayList arrayList37 = null;
        ArrayList arrayList38 = null;
        ArrayList arrayList39 = null;
        ArrayList arrayList40 = null;
        ArrayList arrayList41 = null;
        ArrayList arrayList42 = null;
        ArrayList arrayList43 = null;
        ArrayList arrayList44 = null;
        ArrayList arrayList45 = null;
        String str18 = null;
        ArrayList arrayList46 = null;
        ArrayList arrayList47 = null;
        ArrayList arrayList48 = null;
        ArrayList arrayList49 = null;
        ArrayList arrayList50 = null;
        ArrayList arrayList51 = null;
        p_0033.O_0007 o_0007 = null;
        ArrayList arrayList52 = null;
        p_0033.O_0012 o_00125 = null;
        ArrayList arrayList53 = null;
        ArrayList arrayList54 = null;
        ArrayList arrayList55 = null;
        int i7 = 0;
        ArrayList arrayList56 = null;
        ArrayList arrayList57 = null;
        ArrayList arrayList58 = null;
        int i8 = 0;
        int i9 = 0;
        ArrayList arrayList59 = null;
        ArrayList arrayList60 = null;
        int i10 = 0;
        int i11 = 0;
        ArrayList arrayList61 = null;
        ArrayList arrayList62 = null;
        int i12 = 0;
        ArrayList arrayList63 = null;
        int i13 = 0;
        ArrayList arrayList64 = null;
        p_0033.O_0012 o_00126 = null;
        p_0033.O_0012 o_00127 = null;
        boolean z2 = false;
        int iM221 = C0014.m221("ۥ۟ۥ");
        ArrayList arrayList65 = null;
        ArrayList arrayList66 = null;
        ArrayList arrayList67 = null;
        ArrayList arrayList68 = null;
        String str19 = null;
        ArrayList arrayList69 = null;
        ArrayList arrayList70 = null;
        ArrayList arrayList71 = null;
        ArrayList arrayList72 = null;
        while (true) {
            switch (iM221) {
                case 56328:
                    if (C0013.m114() > 0) {
                        str15 = "ۣۢۡ";
                        o_00124 = o_00125;
                        o_00125 = o_00124;
                        iM221 = C0016.m643(str15);
                    } else {
                        C0014.m223();
                        str14 = "ۨ۠۟";
                        arrayList23 = arrayList55;
                        arrayList55 = arrayList23;
                        iM221 = C0017.m657(str14);
                    }
                    break;
                case 56414:
                    ArrayList arrayList73 = new ArrayList(Arrays.asList("关闭", "腾讯", C0016.m627(f8short, 535, 2, TypedValues.CycleType.TYPE_WAVE_PERIOD), "360", "Google", str19, "Quad9"));
                    ArrayList arrayList74 = new ArrayList(Arrays.asList("缩写模式", "数字模式"));
                    ArrayList arrayList75 = new ArrayList(Arrays.asList(C0014.m239(f8short, RtspMessageChannel.DEFAULT_RTSP_PORT, 4, 765), "一直显示", "触摸显示"));
                    ArrayList arrayList76 = new ArrayList(Arrays.asList("允许开机自启", "获取IP后自启"));
                    ArrayList arrayList77 = new ArrayList(Arrays.asList("清除列表下载", "清除本地列表", C0013.m171(f8short, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR, 7, 2964), "清除图标文件", "清除APP缓存"));
                    arrayList25.add(arrayList29);
                    arrayList25.add(arrayList30);
                    arrayList25.add(arrayList31);
                    arrayList25.add(arrayList32);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        arrayList72 = arrayList77;
                        arrayList49 = arrayList76;
                        arrayList48 = arrayList75;
                        arrayList46 = arrayList73;
                        arrayList47 = arrayList74;
                        iM221 = C0016.m643("ۥۣۢ");
                    } else {
                        arrayList72 = arrayList77;
                        arrayList49 = arrayList76;
                        arrayList48 = arrayList75;
                        arrayList46 = arrayList73;
                        arrayList47 = arrayList74;
                        iM221 = (C0015.f6 ^ C0015.f6) + 1755500;
                    }
                    break;
                case 56416:
                    if (C0014.f3 <= 0) {
                        str13 = "ۣۨۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1755186;
                    }
                    break;
                case 56450:
                    if (i12 < ((ArrayList) arrayList25.get(i13)).size()) {
                        o_00124 = new p_0033.O_0012();
                        o_00124.f964O_0001 = i12;
                        o_00124.f965O_0002 = (String) ((ArrayList) arrayList25.get(i13)).get(i12);
                        if (i13 != 1) {
                            o_0012 = o_00124;
                            o_00125 = o_0012;
                            str13 = "۟ۦۤ";
                        } else if (i12 < arrayList62.size()) {
                            arrayList3 = (ArrayList) arrayList62.get(i12);
                            arrayList4 = new ArrayList();
                            i = 0;
                            if (C0016.f9 <= 0) {
                                str = "ۨۨۦ";
                                o_00125 = o_00124;
                                arrayList53 = arrayList3;
                                arrayList54 = arrayList4;
                                iM221 = C0015.m552(str);
                                i7 = i;
                            } else {
                                str13 = "ۥۧۨ";
                                arrayList53 = arrayList3;
                                arrayList54 = arrayList4;
                                o_00125 = o_00124;
                                i7 = 0;
                            }
                        } else if (C0013.f2 < 0) {
                            C0017.f10 = 7;
                            str15 = "ۦ۟ۢ";
                            o_00125 = o_00124;
                            iM221 = C0016.m643(str15);
                        } else {
                            o_00125 = o_00124;
                            str13 = "ۥۦۥ";
                        }
                        iM221 = C0014.m221(str13);
                        break;
                    } else if (C0015.f6 / (C0016.f9 - 5877) != 0) {
                        C0014.m223();
                        str12 = "۟ۧۤ";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    } else {
                        iM221 = C0016.m643("ۢۦۢ");
                    }
                    break;
                case 56452:
                case 1746845:
                    str10 = C0013.m114() <= 0 ? "ۨۢۤ" : "ۤۦ";
                    iM221 = C0014.m221(str10);
                    break;
                case 56476:
                    if (i7 < arrayList53.size()) {
                        p_0033.O_0012 o_00128 = new p_0033.O_0012();
                        o_00128.f964O_0001 = i7;
                        o_00128.f965O_0002 = (String) arrayList53.get(i7);
                        arrayList54.add(o_00128);
                        i7++;
                        if (C0016.f9 * (C0016.f9 | (-1617)) >= 0) {
                            C0014.f3 = 47;
                            iM221 = C0013.m152("ۥۢ۟");
                        } else {
                            iM221 = C0017.m657("ۣۣۤ");
                        }
                    } else {
                        iM221 = (C0013.f2 | C0013.f2) ^ (-1746635);
                    }
                    break;
                case 56539:
                    str3 = "ۨۡۦ";
                    arrayList5 = arrayList26;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    arrayList7 = arrayList24;
                    arrayList8 = arrayList27;
                    arrayList26 = arrayList5;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList7;
                    arrayList27 = arrayList8;
                    iM221 = C0017.m657(str3);
                    break;
                case 56542:
                case 1747807:
                case 1754444:
                case 1755367:
                    arrayList = arrayList56;
                    arrayList56 = arrayList;
                    iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    break;
                case 56543:
                    ArrayList arrayList78 = new ArrayList(Arrays.asList("分组类型", C0016.m627(f8short, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 5, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR), "图标设置"));
                    ArrayList arrayList79 = new ArrayList(Arrays.asList("轨道切换", "界面主题", "无线投屏", "数据备份"));
                    arrayList20 = new ArrayList(Arrays.asList("WEB风格", "安全DNS", "视频标签", "导航模式", "自启设置", "清除数据"));
                    arrayList21 = new ArrayList(Arrays.asList("媒体信息", "设备信息", "APP信息"));
                    arrayList22 = new ArrayList(Arrays.asList(C0016.m627(f8short, TypedValues.AttributesType.TYPE_PATH_ROTATE, 4, 615), "IJK硬解", "IJK软解", "EXO硬解", "EXO软解", "MPV硬解", "MPV软解"));
                    arrayList37 = arrayList79;
                    arrayList35 = arrayList78;
                    arrayList36 = arrayList24;
                    arrayList40 = arrayList22;
                    arrayList39 = arrayList21;
                    arrayList38 = arrayList20;
                    iM221 = C0015.m552("ۣ۠ۢ");
                    break;
                case 56576:
                    if (C0015.f6 / (C0016.f9 - 5877) != 0) {
                        C0014.m223();
                        str12 = "۟ۧۤ";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    } else {
                        iM221 = C0016.m643("ۢۦۢ");
                    }
                    break;
                case 1746755:
                    o_00125.f967O_0006 = arrayList54;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        arrayList61 = arrayList55;
                        i3 = i9;
                        iM221 = C0015.m552("ۧۢ");
                        i9 = i3;
                    } else {
                        arrayList61 = arrayList55;
                        iM221 = (C0014.f3 | C0013.f2) ^ (-1748779);
                    }
                    break;
                case 1746846:
                    iM221 = (C0015.f6 / C0015.f6) ^ 1753666;
                    break;
                case 1746909:
                    if (i13 != 6) {
                        arrayList56 = arrayList62;
                        if (C0013.f2 < 0) {
                            C0017.m696();
                            str11 = "ۣۧ۟";
                            arrayList11 = arrayList64;
                            i4 = i13;
                            arrayList64 = arrayList11;
                            iM221 = C0017.m657(str11);
                            i13 = i4;
                        } else {
                            str13 = "ۦۣ۟";
                            iM221 = C0014.m221(str13);
                        }
                    } else if (i12 < arrayList28.size()) {
                        ArrayList arrayList80 = (ArrayList) arrayList28.get(i12);
                        ArrayList arrayList81 = new ArrayList();
                        i8 = 0;
                        if (C0013.m114() <= 0) {
                            C0015.f6 = 44;
                            arrayList57 = arrayList80;
                            arrayList58 = arrayList81;
                            arrayList56 = arrayList62;
                            arrayList61 = arrayList62;
                            iM221 = C0015.m552("ۨۨۥ");
                        } else {
                            arrayList57 = arrayList80;
                            arrayList58 = arrayList81;
                            arrayList56 = arrayList62;
                            arrayList61 = arrayList62;
                            iM221 = (C0015.f6 / C0014.f3) + 1755589;
                        }
                    } else {
                        arrayList = arrayList62;
                        arrayList61 = arrayList62;
                        arrayList56 = arrayList;
                        iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    }
                    break;
                case 1747745:
                    ArrayList arrayList82 = new ArrayList(Arrays.asList("默认", "16:9", "4:3", "填充", "原始", "裁剪", "电影"));
                    ArrayList arrayList83 = new ArrayList(Arrays.asList("5s", "10s", "15s", "20s", "25s", "30s"));
                    ArrayList arrayList84 = new ArrayList(Arrays.asList("关闭重连", "1秒后重连", "3秒后重连", "5秒后重连", "10秒后重连", "20秒后重连"));
                    ArrayList arrayList85 = new ArrayList(Arrays.asList("Texture", "Surface"));
                    ArrayList arrayList86 = new ArrayList(Arrays.asList("TCP", C0014.m239(f8short, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 3, 1560)));
                    arrayList65 = arrayList85;
                    arrayList66 = arrayList84;
                    arrayList67 = new ArrayList(Arrays.asList(C0016.m627(f8short, TypedValues.CycleType.TYPE_WAVE_PHASE, 4, 2149), "X5内核", "Tbs调试"));
                    arrayList68 = arrayList86;
                    arrayList70 = arrayList83;
                    arrayList41 = arrayList82;
                    iM221 = (C0013.f2 ^ C0013.f2) + 1750810;
                    break;
                case 1747870:
                    layoutParams.height = i6;
                    this.f3290O_0013.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = this.f3291O_0004.getLayoutParams();
                    layoutParams2.height = i6;
                    this.f3291O_0004.setLayoutParams(layoutParams2);
                    O_0017();
                    p_0037.O_0057 o_0057 = new p_0037.O_0057();
                    o_0057.f1207O_0001 = livePlayActivity;
                    o_0057.setHasStableIds(true);
                    this.f3280O_0002 = o_0057;
                    this.f3283O_0005.setAdapter(o_0057);
                    this.f3283O_0005.addOnScrollListener(new O_0076(this));
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۢۡ۠");
                    } else {
                        iM221 = C0015.m552("ۧ۟ۧ");
                    }
                    break;
                case 1748642:
                    if (C0013.f2 * (C0013.f2 + 1966) >= 0) {
                        C0014.f3 = 93;
                        iM221 = C0013.m152("ۥ۟ۥ");
                    } else {
                        str10 = "ۧۡۦ";
                        iM221 = C0014.m221(str10);
                    }
                    break;
                case 1748673:
                    if (C0013.f2 < 0) {
                        str13 = "ۦۣ۟";
                        iM221 = C0014.m221(str13);
                    } else {
                        C0017.m696();
                        str11 = "ۣۧ۟";
                        arrayList11 = arrayList64;
                        i4 = i13;
                        arrayList64 = arrayList11;
                        iM221 = C0017.m657(str11);
                        i13 = i4;
                    }
                    break;
                case 1748705:
                    if (C0017.f10 - (C0016.f9 * (-3098)) <= 0) {
                        C0016.m649();
                        str16 = "ۦۢۤ";
                        i5 = i10;
                        iM221 = C0015.m552(str16);
                        i11 = i5;
                    } else {
                        iM221 = (C0013.f2 % C0013.f2) ^ 1753697;
                        i11 = i10;
                    }
                    break;
                case 1748831:
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(13)).f966O_0003 = p_0023.O_0018.O_0004().O_0019();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(14)).f966O_0003 = p_0023.O_0018.O_0004().O_0018();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(15)).f966O_0003 = ((Boolean) Hawk.get("音频屏保", Boolean.valueOf(p_0023.O_0018.O_0004().f1492O_0047))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(6)).f963O_0002.get(2)).f967O_0006.get(0)).f966O_0003 = p_0023.O_0018.O_0004().O_0026();
                    ((p_0033.O_0012) ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(6)).f963O_0002.get(2)).f967O_0006.get(1)).f966O_0003 = ((Boolean) Hawk.get(str18, Boolean.valueOf(p_0023.O_0018.O_0004().f1485O_0071))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(6)).f963O_0002.get(2)).f967O_0006.get(2)).f966O_0003 = ((Boolean) Hawk.get("图标首字", Boolean.valueOf(p_0023.O_0018.O_0004().f1490O_0039))).booleanValue();
                    p_0033.O_0012 o_00129 = (p_0033.O_0012) ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(8)).f963O_0002.get(4)).f967O_0006.get(0);
                    z = p_0023.O_0018.O_0004().f1469O_0041;
                    if (C0014.m223() <= 0) {
                        o_00127 = o_00129;
                        z2 = z;
                        iM221 = C0014.m221("ۥۣۣ");
                    } else {
                        str7 = "ۣۡۧ";
                        o_00123 = o_00129;
                        o_00127 = o_00123;
                        z2 = z;
                        iM221 = C0015.m552(str7);
                    }
                    break;
                case 1749574:
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(8)).f966O_0003 = p_0023.O_0018.O_0004().O_0055();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(9)).f966O_0003 = ((Boolean) Hawk.get("画面锁定", Boolean.valueOf(p_0023.O_0018.O_0004().f1487O_0073))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(10)).f966O_0003 = p_0023.O_0018.O_0004().O_0021();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(11)).f966O_0003 = p_0023.O_0018.O_0004().O_0017();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(0)).f966O_0003 = p_0023.O_0018.O_0004().O_0041();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(1)).f966O_0003 = p_0023.O_0018.O_0004().O_0028();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(2)).f966O_0003 = p_0023.O_0018.O_0004().O_0029();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(3)).f966O_0003 = ((Boolean) Hawk.get("关闭密码", Boolean.valueOf(p_0023.O_0018.O_0004().O_0029))).booleanValue();
                    if (C0016.f9 % (C0017.f10 % (-4391)) <= 0) {
                        C0013.m114();
                        iM221 = C0015.m552("ۨۨ");
                    } else {
                        iM221 = (C0016.f9 * C0016.f9) + 1559200;
                    }
                    break;
                case 1749633:
                    arrayList61 = arrayList56;
                    iM221 = (C0013.f2 ^ C0014.f3) + 1752542;
                    break;
                case 1749636:
                case 1750664:
                    iM221 = C0016.m643("ۤ۠ۨ");
                    break;
                case 1749664:
                    this.f3285O_0008.setAdapter(o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1);
                    this.f3285O_0008.addOnScrollListener(new O_0039(this));
                    this.f3282O_0006.setOnItemClickListener(new O_0073(this));
                    ArrayList arrayList87 = new ArrayList(Arrays.asList("线路选择", "播放设置", "分类管理", "订阅管理", "显示设置", "偏好设置", "列表设置", "其他设置", "更多管理", "相关信息"));
                    ArrayList arrayList88 = new ArrayList();
                    arrayList5 = new ArrayList();
                    ArrayList arrayList89 = new ArrayList();
                    ArrayList arrayList90 = new ArrayList();
                    arrayList6 = new ArrayList();
                    strM171 = "回放设置";
                    if ((C0017.f10 ^ (C0017.f10 - 7197)) < 0) {
                        arrayList25 = arrayList88;
                        arrayList28 = arrayList90;
                        str3 = "ۨۨۦ";
                        arrayList7 = arrayList87;
                        arrayList8 = arrayList89;
                        arrayList26 = arrayList5;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList7;
                        arrayList27 = arrayList8;
                        iM221 = C0017.m657(str3);
                    } else {
                        C0014.m223();
                        str4 = "ۧۥ";
                        arrayList26 = arrayList5;
                        arrayList25 = arrayList88;
                        arrayList28 = arrayList90;
                        arrayList9 = arrayList87;
                        arrayList10 = arrayList89;
                        i2 = i12;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList9;
                        arrayList27 = arrayList10;
                        iM221 = C0013.m152(str4);
                        i12 = i2;
                    }
                    break;
                case 1749669:
                    if (C0013.f2 < 0) {
                        str6 = "ۤۦ";
                        arrayList62 = arrayList63;
                        iM221 = C0017.m657(str6);
                    } else {
                        str8 = "۟ۦۤ";
                        arrayList62 = arrayList63;
                        iM221 = C0017.m657(str8);
                    }
                    break;
                case 1749697:
                    if ((C0014.f3 ^ (C0014.f3 / (-114))) >= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۦۢ۠");
                    } else {
                        iM221 = C0017.m657("ۣۨۨ");
                    }
                    break;
                case 1749790:
                    o_0007.f963O_0002 = arrayList52;
                    arrayList51.add(o_0007);
                    i13++;
                    if (C0013.f2 >= 0) {
                        arrayList63 = arrayList62;
                        iM221 = C0017.m657("ۨۧۤ");
                    } else {
                        arrayList63 = arrayList62;
                        iM221 = C0013.m152("۠ۨ");
                    }
                    break;
                case 1750540:
                    if (i9 >= arrayList57.size()) {
                        iM221 = (C0015.f6 / C0015.f6) ^ 1753666;
                    } else {
                        p_0033.O_0012 o_001210 = new p_0033.O_0012();
                        o_001210.f964O_0001 = i9;
                        o_001210.f965O_0002 = (String) arrayList57.get(i9);
                        arrayList58.add(o_001210);
                        i3 = i9 + 1;
                        if (C0017.f10 / (C0016.f9 * 3589) == 0) {
                            iM221 = C0015.m552("ۧۢ");
                            i9 = i3;
                        } else {
                            i9 = i3;
                            iM221 = C0013.m152("۠ۨ");
                        }
                    }
                    break;
                case 1750601:
                    o_00127.f966O_0003 = ((Boolean) Hawk.get("开机自启", Boolean.valueOf(z2))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(8)).f963O_0002.get(4)).f967O_0006.get(1)).f966O_0003 = p_0023.O_0018.O_0004().O_0016();
                    iM221 = (C0016.f9 % C0014.f3) + 1754190;
                    break;
                case 1750624:
                    iM221 = (C0013.f2 | C0013.f2) ^ (-1746635);
                    break;
                case 1750660:
                    iM221 = (C0015.f6 % C0015.f6) + 1754377;
                    break;
                case 1750662:
                    iM221 = (C0013.f2 - C0014.f3) + 1753416;
                    break;
                case 1750810:
                    ArrayList arrayList91 = new ArrayList(Arrays.asList("重载时移URL", "播放器SeekTo"));
                    ArrayList arrayList92 = new ArrayList(Arrays.asList("时移结束重载", "结束返回直播"));
                    ArrayList arrayList93 = new ArrayList(Arrays.asList("传统分组", "列表分组", "二级分组1", "二级分组2"));
                    ArrayList arrayList94 = new ArrayList(Arrays.asList("EPG折叠展示", "EPG一直展示"));
                    String strM172 = "默认首字";
                    String strM627 = "缓存图标";
                    String strM173 = "M3U图标优先";
                    ArrayList arrayList95 = new ArrayList(Arrays.asList(strM627, strM173, strM172));
                    ArrayList arrayList96 = new ArrayList(Arrays.asList(C0016.m627(f8short, InputDeviceCompat.SOURCE_DPAD, 3, 2156), "风格二"));
                    String strM174 = "AdGuard";
                    if (C0017.f10 / (C0016.f9 % (-1985)) <= 0) {
                        C0016.m649();
                        str19 = strM174;
                        arrayList69 = arrayList96;
                        arrayList71 = arrayList95;
                        arrayList44 = arrayList93;
                        arrayList45 = arrayList94;
                        str18 = strM173;
                        arrayList42 = arrayList91;
                        arrayList43 = arrayList92;
                        iM221 = C0016.m643("ۤۧۤ");
                    } else {
                        str19 = strM174;
                        arrayList69 = arrayList96;
                        arrayList71 = arrayList95;
                        arrayList44 = arrayList93;
                        arrayList45 = arrayList94;
                        str18 = strM173;
                        arrayList42 = arrayList91;
                        arrayList43 = arrayList92;
                        iM221 = (C0013.f2 / C0015.f6) + 56414;
                    }
                    break;
                case 1751496:
                    o_00124 = o_00125;
                    if (C0013.f2 < 0) {
                        o_00125 = o_00124;
                        str13 = "ۥۦۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        C0017.f10 = 7;
                        str15 = "ۦ۟ۢ";
                        o_00125 = o_00124;
                        iM221 = C0016.m643(str15);
                    }
                    break;
                case 1751532:
                    int size = arrayList64.size();
                    ArrayList arrayList97 = livePlayActivity.f2972O_0005;
                    if (i13 < size) {
                        p_0033.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = new p_0033.O_0007();
                        ArrayList arrayList98 = new ArrayList();
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f962O_0001 = (String) arrayList64.get(i13);
                        i12 = 0;
                        if (C0013.f2 >= 0) {
                            C0014.m223();
                            o_0007 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                            arrayList52 = arrayList98;
                            arrayList51 = arrayList97;
                            iM221 = C0015.m552("ۧۦ");
                        } else {
                            o_0007 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                            arrayList52 = arrayList98;
                            arrayList51 = arrayList97;
                            iM221 = (C0016.f9 / C0013.f2) + 1749670;
                        }
                    } else {
                        arrayList2 = arrayList97;
                        str7 = "ۦۡۦ";
                        o_00123 = o_00127;
                        arrayList51 = arrayList2;
                        z = z2;
                        o_00127 = o_00123;
                        z2 = z;
                        iM221 = C0015.m552(str7);
                    }
                    break;
                case 1751559:
                    this.f3292O_0011.setTouchable(true);
                    if (!this.f3292O_0011.isShowing()) {
                        iM221 = (C0016.f9 - C0016.f9) ^ 1753512;
                    } else if (C0014.f3 <= 0) {
                        str13 = "ۣۨۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1755186;
                    }
                    break;
                case 1751587:
                    arrayList52.add(o_00125);
                    i2 = i12 + 1;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    str4 = "ۥۢ۟";
                    arrayList9 = arrayList24;
                    arrayList10 = arrayList27;
                    arrayList62 = arrayList61;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList9;
                    arrayList27 = arrayList10;
                    iM221 = C0013.m152(str4);
                    i12 = i2;
                    break;
                case 1751745:
                    this.f3289O_0014 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupLeftHeight);
                    this.f3290O_0013 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupRightHeight);
                    this.f3291O_0004 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupSecondLeftHeight);
                    this.f3286O_0010.setBackground(p_0023.O_0002.f1363O_0017);
                    this.f3287O_0007.setBackground(p_0023.O_0002.f1365O_0018);
                    this.f3288O_0012.setBackground(p_0023.O_0002.f1362O_0016);
                    PopupWindow popupWindow = new PopupWindow(this.O_0040, -1, -1);
                    this.f3292O_0011 = popupWindow;
                    popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                    this.f3292O_0011.setFocusable(true);
                    this.f3292O_0011.setOutsideTouchable(true);
                    this.f3292O_0011.setClippingEnabled(false);
                    arrayList3 = arrayList53;
                    arrayList4 = arrayList54;
                    str = "ۤۡۤ";
                    i = i7;
                    arrayList53 = arrayList3;
                    arrayList54 = arrayList4;
                    iM221 = C0015.m552(str);
                    i7 = i;
                    break;
                case 1752457:
                    if (C0013.f2 >= 0) {
                        arrayList63 = arrayList50;
                        iM221 = C0016.m643("ۣۡۧ");
                    } else {
                        arrayList63 = arrayList50;
                        iM221 = (C0014.f3 % C0016.f9) + 1751411;
                    }
                    break;
                case 1752459:
                    this.f3293O_0015 = new Handler();
                    this.f3303O_0026 = new p_0015.O_0001(this, 17);
                    this.f3279O_0001 = livePlayActivity;
                    View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_set_group, (ViewGroup) null);
                    this.O_0040 = viewInflate;
                    this.f3283O_0005 = (CustomRecyclerView) viewInflate.findViewById(R.id.mSettingGroupView);
                    this.f3284O_0009 = (CustomRecyclerView) this.O_0040.findViewById(R.id.mSettingItemView);
                    this.f3285O_0008 = (CustomRecyclerView) this.O_0040.findViewById(R.id.mSettingSecondItemView);
                    linearLayout = (LinearLayout) this.O_0040.findViewById(R.id.mPoPuLayout);
                    this.f3286O_0010 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupLeftLayout);
                    this.f3287O_0007 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupRightLayout);
                    this.f3288O_0012 = (LinearLayout) this.O_0040.findViewById(R.id.mSetGroupSecondLeftLayout);
                    if (C0015.f6 / (C0017.f10 % (-4186)) != 0) {
                        linearLayout2 = linearLayout;
                        iM221 = C0013.m152("ۣۣۦ");
                    } else {
                        str9 = "ۤۧۤ";
                        o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                        linearLayout2 = linearLayout;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM221 = C0015.m552(str9);
                    }
                    break;
                case 1752522:
                    if (C0013.f2 / (C0016.f9 ^ (-5102)) != 0) {
                        C0013.f2 = 88;
                        iM221 = C0017.m657("ۣۨۤ");
                    } else {
                        iM221 = (C0015.f6 * C0013.f2) ^ 1967001;
                    }
                    break;
                case 1752546:
                    str16 = "۟ۤۢ";
                    i5 = i11;
                    iM221 = C0015.m552(str16);
                    i11 = i5;
                    break;
                case 1752578:
                    o_0012 = o_00125;
                    o_00125 = o_0012;
                    str13 = "۟ۦۤ";
                    iM221 = C0014.m221(str13);
                    break;
                case 1752580:
                case 1754412:
                    if (C0015.f6 / (C0016.f9 - 9441) != 0) {
                        str3 = "ۤ۟ۦ";
                        arrayList5 = arrayList26;
                        strM171 = str17;
                        arrayList6 = arrayList29;
                        arrayList7 = arrayList24;
                        arrayList8 = arrayList27;
                        arrayList26 = arrayList5;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList7;
                        arrayList27 = arrayList8;
                        iM221 = C0017.m657(str3);
                    } else {
                        iM221 = (C0013.f2 | C0016.f9) + 1753699;
                    }
                    break;
                case 1752581:
                case 1755405:
                    if (C0017.f10 / (C0014.f3 ^ (-8320)) != 0) {
                        C0015.m553();
                        str5 = "ۣ۠۟";
                    } else {
                        str5 = "ۣ۟ۨ";
                    }
                    iM221 = C0014.m221(str5);
                    break;
                case 1752676:
                    if (C0014.f3 + (C0014.f3 * TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE) <= 0) {
                        C0013.f2 = 74;
                        arrayList61 = arrayList62;
                        str2 = "ۣ۟ۨ";
                        o_00122 = o_00126;
                        o_00126 = o_00122;
                        iM221 = C0013.m152(str2);
                    } else {
                        arrayList61 = arrayList62;
                        iM221 = (C0014.f3 | C0016.f9) + 1751567;
                    }
                    break;
                case 1752707:
                case 1754377:
                    if (C0015.f6 + (C0014.f3 | 2853) <= 0) {
                        o_00123 = o_00127;
                        str7 = "ۦۤۢ";
                        z = z2;
                    } else {
                        o_00123 = o_00127;
                        str7 = "ۥۡ";
                        z = z2;
                    }
                    o_00127 = o_00123;
                    z2 = z;
                    iM221 = C0015.m552(str7);
                    break;
                case 1752710:
                    str14 = "ۥۡ";
                    arrayList23 = arrayList62;
                    arrayList55 = arrayList23;
                    iM221 = C0017.m657(str14);
                    break;
                case 1753418:
                    if (i13 == 8 && i12 < arrayList26.size()) {
                        arrayList12 = (ArrayList) arrayList26.get(i12);
                        arrayList13 = new ArrayList();
                        if (C0017.m696() > 0) {
                            str12 = "ۡۢۢ";
                            arrayList61 = arrayList56;
                            i10 = 0;
                            arrayList60 = arrayList13;
                            arrayList59 = arrayList12;
                            iM221 = C0013.m152(str12);
                        } else {
                            C0015.f6 = 3;
                            arrayList14 = arrayList34;
                            arrayList15 = arrayList33;
                            arrayList16 = arrayList32;
                            arrayList17 = arrayList30;
                            arrayList60 = arrayList13;
                            arrayList18 = arrayList12;
                            obj = "ۦۡۦ";
                            arrayList19 = arrayList56;
                            i10 = 0;
                            arrayList34 = arrayList14;
                            arrayList33 = arrayList15;
                            arrayList32 = arrayList16;
                            arrayList30 = arrayList17;
                            arrayList59 = arrayList18;
                            arrayList61 = arrayList19;
                            iM221 = C0015.m552(obj);
                        }
                    } else {
                        arrayList = arrayList56;
                        arrayList61 = arrayList56;
                        arrayList56 = arrayList;
                        iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    }
                    break;
                case 1753483:
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(0)).f966O_0003 = p_0023.O_0018.O_0004().O_0030();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(1)).f966O_0003 = ((Boolean) Hawk.get(C0016.m627(f8short, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, 4, 2802), Boolean.valueOf(p_0023.O_0018.O_0004().O_0040))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(2)).f966O_0003 = p_0023.O_0018.O_0004().O_0040();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(3)).f966O_0003 = p_0023.O_0018.O_0004().O_0031();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(4)).f966O_0003 = p_0023.O_0018.O_0004().O_0022();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(5)).f966O_0003 = p_0023.O_0018.O_0004().O_0020();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(6)).f966O_0003 = p_0023.O_0018.O_0004().O_0025();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(4)).f963O_0002.get(7)).f966O_0003 = ((Boolean) Hawk.get("回放标识", Boolean.valueOf(p_0023.O_0018.O_0004().f1473O_0035))).booleanValue();
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 95;
                        iM221 = C0017.m657("ۤۡۤ");
                    } else {
                        str13 = "ۣۢ۟";
                        iM221 = C0014.m221(str13);
                    }
                    break;
                case 1753512:
                    this.f3292O_0011.setAnimationStyle(R.style.Set_Group_PopupAnimation);
                    if (C0015.f6 * (C0014.f3 | (-9175)) <= 0) {
                        iM221 = C0016.m643("ۨۧ۠");
                    } else {
                        str6 = "ۣۨۤ";
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 1753667:
                    o_00125.f967O_0006 = arrayList58;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 25;
                        str9 = "ۦۣ۟";
                        linearLayout = linearLayout2;
                        o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                        arrayList61 = arrayList56;
                        linearLayout2 = linearLayout;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM221 = C0015.m552(str9);
                    } else {
                        arrayList61 = arrayList56;
                        iM221 = C0017.m657("ۧ۟ۨ");
                    }
                    break;
                case 1753697:
                    if (i11 < arrayList59.size()) {
                        p_0033.O_0012 o_001211 = new p_0033.O_0012();
                        o_001211.f964O_0001 = i11;
                        o_001211.f965O_0002 = (String) arrayList59.get(i11);
                        arrayList60.add(o_001211);
                        i11++;
                        iM221 = C0014.f3 <= 0 ? C0016.m643("ۦۧۤ") : (C0017.f10 | C0015.f6) + 1755592;
                    } else if ((C0014.f3 ^ (C0014.f3 / (-114))) >= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۦۢ۠");
                    } else {
                        iM221 = C0017.m657("ۣۨۨ");
                    }
                    break;
                case 1754383:
                    this.f3280O_0002.setOnItemClickListener(new O_0073(this));
                    p_0037.O_0075 o_0075 = new p_0037.O_0075();
                    o_0075.f1211O_0001 = livePlayActivity;
                    o_0075.setHasStableIds(true);
                    this.f3281O_0003 = o_0075;
                    this.f3284O_0009.setAdapter(o_0075);
                    this.f3284O_0009.addOnScrollListener(new O_0063(this));
                    this.f3281O_0003.setOnItemClickListener(new O_0073(this));
                    o_0033 = new p_0037.O_0033();
                    o_0033.f1215O_0001 = livePlayActivity;
                    o_0033.setHasStableIds(true);
                    this.f3282O_0006 = o_0033;
                    str9 = "ۢۢ۠";
                    linearLayout = linearLayout2;
                    linearLayout2 = linearLayout;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                    iM221 = C0015.m552(str9);
                    break;
                case 1754384:
                    arrayList3 = arrayList53;
                    arrayList4 = arrayList54;
                    str = "ۧۥ";
                    i = i7;
                    arrayList53 = arrayList3;
                    arrayList54 = arrayList4;
                    iM221 = C0015.m552(str);
                    i7 = i;
                    break;
                case 1754477:
                    arrayList26.add(arrayList72);
                    livePlayActivity.f2972O_0005.clear();
                    i4 = 0;
                    str11 = "ۥۣ۟";
                    arrayList11 = arrayList36;
                    arrayList64 = arrayList11;
                    iM221 = C0017.m657(str11);
                    i13 = i4;
                    break;
                case 1754564:
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(4)).f966O_0003 = ((Boolean) Hawk.get("后台小窗", Boolean.valueOf(p_0023.O_0018.O_0004().f1467O_0030))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(5)).f966O_0003 = ((Boolean) Hawk.get("快速退出", Boolean.valueOf(p_0023.O_0018.O_0004().f1468O_0038))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(6)).f966O_0003 = p_0023.O_0018.O_0004().O_0043();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(7)).f966O_0003 = ((Boolean) Hawk.get("脚本缓存", Boolean.valueOf(p_0023.O_0018.O_0004().f1477O_0083))).booleanValue();
                    o_00122 = (p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(8);
                    p_0023.O_0018.O_0004().getClass();
                    if (C0017.f10 % (C0016.f9 + 7574) <= 0) {
                        o_00126 = o_00122;
                        iM221 = C0016.m643("ۤۨ");
                    } else {
                        str2 = "ۨ۠ۤ";
                        o_00126 = o_00122;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1754632:
                    break;
                case 1755372:
                    o_00126.f966O_0003 = ((Boolean) Hawk.get("远程调试", Boolean.FALSE)).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(9)).f966O_0003 = ((Boolean) Hawk.get("记忆多源", Boolean.valueOf(p_0023.O_0018.O_0004().f1478O_0045))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(10)).f966O_0003 = p_0023.O_0018.O_0004().O_0038();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(11)).f966O_0003 = ((Boolean) Hawk.get("遍历多源", Boolean.valueOf(p_0023.O_0018.O_0004().f1480O_0057))).booleanValue();
                    ((p_0033.O_0012) ((p_0033.O_0007) arrayList51.get(5)).f963O_0002.get(12)).f966O_0003 = ((Boolean) Hawk.get("开启本地视频", Boolean.valueOf(p_0023.O_0018.O_0004().f1486O_0033))).booleanValue();
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM221 = C0015.m552("ۧ۟ۧ");
                    } else {
                        str8 = "ۡۦۤ";
                        iM221 = C0017.m657(str8);
                    }
                    break;
                case 1755465:
                    this.O_0040.setOnKeyListener(this);
                    linearLayout2.setOnClickListener(this);
                    this.f3295O_0017 = new O_0070(livePlayActivity);
                    this.f3296O_0022 = new O_0041(livePlayActivity);
                    this.f3298O_0021 = new O_0045(livePlayActivity);
                    this.f3300O_0020 = new O_0043(livePlayActivity);
                    this.f3301O_0025 = new O_0031(livePlayActivity);
                    int i14 = p_0023.O_0022.f1438O_0005;
                    ViewGroup.LayoutParams layoutParams3 = this.f3289O_0014.getLayoutParams();
                    layoutParams3.height = i14;
                    this.f3289O_0014.setLayoutParams(layoutParams3);
                    layoutParams = this.f3290O_0013.getLayoutParams();
                    i6 = i14;
                    iM221 = C0016.f9 + C0017.f10 + 1746607;
                    break;
                case 1755500:
                    arrayList25.add(arrayList33);
                    arrayList25.add(arrayList34);
                    arrayList25.add(arrayList35);
                    arrayList25.add(arrayList37);
                    arrayList25.add(arrayList38);
                    arrayList25.add(arrayList39);
                    arrayList27.add(arrayList40);
                    arrayList27.add(arrayList41);
                    arrayList27.add(arrayList70);
                    arrayList27.add(arrayList66);
                    arrayList27.add(arrayList65);
                    if (C0013.f2 / (C0017.f10 * 6390) != 0) {
                        C0016.m649();
                        arrayList50 = arrayList27;
                        iM221 = C0013.m152("ۥۦۥ");
                    } else {
                        str12 = "ۨۧ۠";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList50 = arrayList27;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    }
                    break;
                case 1755585:
                    arrayList50.add(arrayList68);
                    arrayList50.add(arrayList67);
                    arrayList50.add(arrayList42);
                    arrayList50.add(arrayList43);
                    arrayList28.add(arrayList44);
                    arrayList28.add(arrayList45);
                    arrayList28.add(arrayList71);
                    arrayList26.add(arrayList69);
                    arrayList26.add(arrayList46);
                    arrayList26.add(arrayList47);
                    arrayList26.add(arrayList48);
                    arrayList26.add(arrayList49);
                    str3 = "ۧۢۨ";
                    arrayList5 = arrayList26;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    arrayList7 = arrayList24;
                    arrayList8 = arrayList27;
                    arrayList26 = arrayList5;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList7;
                    arrayList27 = arrayList8;
                    iM221 = C0017.m657(str3);
                    break;
                case 1755588:
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 54;
                        iM221 = C0016.m643("ۧۢۨ");
                        i9 = i8;
                    } else {
                        i9 = i8;
                        str2 = "ۣ۟ۨ";
                        o_00122 = o_00126;
                        o_00126 = o_00122;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1755589:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 85;
                        str6 = "ۡ۠ۡ";
                        iM221 = C0017.m657(str6);
                    } else {
                        iM221 = (C0013.f2 - C0013.f2) + 1754412;
                    }
                    break;
                case 1755619:
                    o_00125.f967O_0006 = arrayList60;
                    if (C0015.f6 / (C0016.f9 % 4219) >= 0) {
                        C0015.f6 = 28;
                        arrayList22 = arrayList40;
                        arrayList21 = arrayList39;
                        arrayList20 = arrayList38;
                        arrayList40 = arrayList22;
                        arrayList39 = arrayList21;
                        arrayList38 = arrayList20;
                        iM221 = C0015.m552("ۣ۠ۢ");
                    } else {
                        iM221 = (C0015.f6 ^ C0014.f3) + 1749943;
                    }
                    break;
                case 1755621:
                    arrayList2 = arrayList51;
                    str7 = "ۦۡۦ";
                    o_00123 = o_00127;
                    arrayList51 = arrayList2;
                    z = z2;
                    o_00127 = o_00123;
                    z2 = z;
                    iM221 = C0015.m552(str7);
                    break;
                case 1755622:
                    arrayList17 = new ArrayList(Arrays.asList("解码方式", "画面比例", "超时换源", "断线重连", "渲染类型", "RTSP通道", "浏览内核", str17, "时移设置"));
                    arrayList31 = new ArrayList();
                    arrayList16 = new ArrayList(Arrays.asList("频道搜索", "列表订阅", "EPG订阅", "JSON解析", "UserAgent", "Headers", "分类配置", "推送频道"));
                    ArrayList arrayList99 = new ArrayList(Arrays.asList("显示时间", "显示网速", "列表图标", "底部图标", "关闭EPG", "关闭收藏", "隐藏序号", "回放标识", "快捷菜单", "画面锁定", "列表desc", "底部desc"));
                    ArrayList arrayList100 = new ArrayList(Arrays.asList("解码记忆", "换台反转", "跨选分类", "关闭密码", C0017.m697(f8short, 198, 4, InputDeviceCompat.SOURCE_DPAD), "快速退出", "开启时移", "脚本缓存", "远程调试", "记忆多源", "记忆进度", "遍历多源", "本地视频", "隧道模式", "逐行扫描", "音频屏保"));
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 85;
                        arrayList34 = arrayList100;
                        arrayList33 = arrayList99;
                        arrayList32 = arrayList16;
                        arrayList30 = arrayList17;
                        iM221 = C0014.m221("ۧ۟ۡ");
                    } else {
                        arrayList14 = arrayList100;
                        arrayList15 = arrayList99;
                        arrayList18 = arrayList59;
                        obj = "ۧۦ";
                        arrayList19 = arrayList61;
                        arrayList34 = arrayList14;
                        arrayList33 = arrayList15;
                        arrayList32 = arrayList16;
                        arrayList30 = arrayList17;
                        arrayList59 = arrayList18;
                        arrayList61 = arrayList19;
                        iM221 = C0015.m552(obj);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0010. Please report as an issue. */
    public final void O_0001() {
        String str;
        CustomRecyclerView customRecyclerView;
        String str2;
        O_0048 o_0048;
        String str3;
        O_0048 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
        String str4;
        List<p_0033.O_0011> list = null;
        LivePlayActivity livePlayActivity = null;
        O_0037 o_0037 = null;
        O_0048 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = null;
        ArrayList arrayList = null;
        O_0048 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = null;
        CustomRecyclerView customRecyclerView2 = null;
        CustomRecyclerView customRecyclerView3 = null;
        int iM152 = C0013.m152("ۦۨۥ");
        while (true) {
            switch (iM152) {
                case 56358:
                    customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                    o_0048 = new O_0048();
                    if (C0015.f6 % (C0014.f3 - 9527) >= 0) {
                        C0014.m223();
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o_0048;
                        iM152 = C0016.m643("ۦۨۥ");
                    } else {
                        str2 = "ۥۨۧ";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o_0048;
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 56482:
                    if (list.isEmpty()) {
                        p_0023.O_0011.O_0016(2, "正在获取轨道信息或不支持此解码");
                        if (C0013.f2 >= 0) {
                            C0016.m649();
                        } else {
                            iM152 = (C0017.f10 - C0014.f3) + 1747516;
                        }
                    } else {
                        iM152 = (C0015.f6 + C0013.f2) ^ (-55339);
                    }
                    break;
                case 56506:
                    if (this.f3299O_0019 == null) {
                        O_0037 o_00372 = new O_0037(livePlayActivity);
                        if (C0014.f3 <= 0) {
                            C0015.f6 = 80;
                            o_0037 = o_00372;
                            iM152 = C0016.m643("ۣۤۤ");
                        } else {
                            o_0037 = o_00372;
                            iM152 = C0015.f6 + C0014.f3 + 1755711;
                        }
                    } else {
                        iM152 = (C0016.f9 - C0013.f2) + 1750815;
                    }
                    break;
                case 1746690:
                    iM152 = (C0015.f6 + C0013.f2) ^ (-55339);
                    break;
                case 1747653:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.setOnTrackItemClickListener(new p_0023.O_0019(o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3, 21));
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 47;
                        iM152 = C0015.m552("ۣۡۢ");
                    } else {
                        iM152 = C0017.m657("ۥۧۧ");
                    }
                    break;
                case 1747774:
                case 1755585:
                    break;
                case 1747936:
                    arrayList.clear();
                    arrayList.addAll(list);
                    if ((C0015.f6 | C0016.f9 | (-8993)) >= 0) {
                        C0014.f3 = 57;
                        str2 = "ۦۣ۠";
                        o_0048 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o_0048;
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = C0017.m657("ۦۤۧ");
                    }
                    break;
                case 1748796:
                    iM152 = (C0013.f2 * C0016.f9) ^ (-1600033);
                    break;
                case 1748862:
                    iM152 = (C0016.f9 - C0013.f2) + 1750815;
                    break;
                case 1749818:
                    CustomRecyclerView customRecyclerView4 = (CustomRecyclerView) o_0037.findViewById(R.id.track_GridView);
                    o_0037.f3309O_0001 = customRecyclerView4;
                    customRecyclerView2 = customRecyclerView4;
                    iM152 = (C0017.f10 % C0013.f2) + 56325;
                    break;
                case 1750596:
                    customRecyclerView = customRecyclerView3;
                    customRecyclerView3 = customRecyclerView;
                    iM152 = (C0016.f9 / C0016.f9) + 1755584;
                    break;
                case 1751499:
                    customRecyclerView2.setAdapter(o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3);
                    customRecyclerView2.setOnItemListener(new p_0023.O_0019(o_0037, 20));
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        str4 = "ۥۧۧ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = C0013.m152("۠۟ۤ");
                    }
                    break;
                case 1751526:
                    customRecyclerView3.setSelection(0);
                    if (C0014.f3 % (C0017.f10 + 8910) <= 0) {
                        iM152 = C0013.m152("ۨۧ۠");
                    } else {
                        str = "ۨۧ۠";
                        customRecyclerView = customRecyclerView3;
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1751591:
                    customRecyclerView = this.f3299O_0019.f3309O_0001;
                    if (customRecyclerView == null) {
                        customRecyclerView3 = customRecyclerView;
                        iM152 = (C0016.f9 / C0016.f9) + 1755584;
                    } else if (C0016.f9 * (C0016.f9 ^ 2575) <= 0) {
                        str = "ۤۢۥ";
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    } else {
                        customRecyclerView3 = customRecyclerView;
                        iM152 = (C0015.f6 + C0017.f10) ^ 1751496;
                    }
                    break;
                case 1751651:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1 = this.f3299O_0019.f3310O_0002;
                    arrayList = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1.f1310O_0006;
                    if (C0015.f6 - (C0017.f10 * 3625) >= 0) {
                        C0013.m114();
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0015.m552("۠۟ۤ");
                    } else {
                        str3 = "۠ۨۨ";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1752709:
                    this.f3299O_0019 = o_0037;
                    if (C0016.f9 + (C0016.f9 / 5711) <= 0) {
                        iM152 = C0017.m657("۠ۨۨ");
                    } else {
                        str4 = "ۣۤۤ";
                        iM152 = C0013.m152(str4);
                    }
                    break;
                case 1752740:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1309O_0003 = -1;
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1310O_0006 = new ArrayList();
                    if (C0017.m696() > 0) {
                        str2 = "ۦۣ۠";
                        o_0048 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o_0048;
                        iM152 = C0015.m552(str2);
                    } else {
                        C0015.m553();
                        str3 = "ۦ۠";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1753539:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1307O_0001 = livePlayActivity;
                    o_0037.f3310O_0002 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                    iM152 = C0013.f2 / (C0013.f2 | 4365) <= 0 ? C0017.m657("ۥۨۧ") : C0015.m552("ۤ۟ۦ");
                    break;
                case 1753577:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2.notifyDataSetChanged();
                    this.f3299O_0019.show();
                    if (C0013.f2 / (C0016.f9 ^ (-5828)) != 0) {
                        C0015.m553();
                        iM152 = C0015.m552("ۥۧ");
                    } else {
                        customRecyclerView = customRecyclerView3;
                        str = "ۤۢۥ";
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1753699:
                    LivePlayActivity livePlayActivity2 = this.f3279O_0001;
                    List<p_0033.O_0011> trackData = livePlayActivity2.f2970O_0003.getTrackData();
                    iM152 = (C0016.f9 / C0017.f10) ^ 56482;
                    list = trackData;
                    livePlayActivity = livePlayActivity2;
                    break;
                case 1755499:
                    o_0037.setContentView(R.layout.dialog_track);
                    o_0037.setCanceledOnTouchOutside(true);
                    if (C0013.f2 * (C0014.f3 - 2540) <= 0) {
                        C0015.f6 = 46;
                        iM152 = C0017.m657("ۦۤۧ");
                    } else {
                        iM152 = (C0015.f6 ^ C0016.f9) + 1750519;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public final void O_0002() {
        String str;
        String str2;
        O_0001 o_0001;
        String str3;
        String str4;
        String str5;
        String str6;
        TextView textView;
        StringBuilder sb;
        LivePlayActivity livePlayActivity = null;
        O_0001 o_00012 = null;
        PackageManager packageManager = null;
        String str7 = null;
        String str8 = null;
        TextView textView2 = null;
        String str9 = null;
        boolean zIsEmpty = false;
        String strM239 = null;
        StringBuilder sb2 = null;
        StringBuilder sb3 = null;
        int iM643 = C0016.m643("ۡ۟۟");
        while (true) {
            switch (iM643) {
                case 1746782:
                    iM643 = (C0014.f3 | C0015.f6) + 1748189;
                    break;
                case 1746812:
                    sb2.append("更新日志：\n1、修复已知问题");
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 26;
                        str = "ۨۧۦ";
                        iM643 = C0016.m643(str);
                    } else {
                        iM643 = (C0014.f3 - C0013.f2) ^ 1754712;
                    }
                    break;
                case 1747805:
                    iM643 = (C0013.f2 ^ C0017.f10) + 1749310;
                    break;
                case 1747809:
                    if ((C0016.f9 | C0014.f3 | 2017) <= 0) {
                        C0013.m114();
                        iM643 = C0017.m657("۠ۥۥ");
                    } else {
                        iM643 = C0015.m552("ۢۨۡ");
                    }
                    break;
                case 1747840:
                case 1754570:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("ۣۡ۠");
                    } else {
                        str3 = "ۥۣ۠";
                        iM643 = C0016.m643(str3);
                    }
                    break;
                case 1747904:
                    sb3.append(str8);
                    sb3.append("更新日志：\n");
                    iM643 = (C0015.f6 | C0013.f2) + 1752811;
                    break;
                case 1747928:
                    try {
                        str7 = packageManager.getPackageInfo(livePlayActivity.getPackageName(), 0).versionName;
                        if (C0015.m553() >= 0) {
                            C0016.m649();
                            iM643 = C0016.m643("ۦۧۧ");
                        } else {
                            str7 = str7;
                            iM643 = C0014.m221("ۡ۠ۧ");
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                        str4 = "";
                        if (C0014.f3 + C0016.f9 + 3387 <= 0) {
                            C0013.f2 = 60;
                            str8 = "";
                            iM643 = C0016.m643("۠ۤۥ");
                        } else {
                            str8 = str4;
                            iM643 = C0014.m221("ۡۥۣ");
                        }
                    }
                    break;
                case 1748609:
                    LivePlayActivity livePlayActivity2 = this.f3279O_0001;
                    o_0001 = new O_0001(livePlayActivity2);
                    if ((C0014.f3 ^ (C0017.f10 / (-1111))) <= 0) {
                        livePlayActivity = livePlayActivity2;
                        str2 = "۠ۨ۠";
                    } else {
                        str2 = "ۣۣ۟";
                        livePlayActivity = livePlayActivity2;
                    }
                    o_00012 = o_0001;
                    iM643 = C0013.m152(str2);
                    break;
                case 1748648:
                    if (C0016.f9 > 0) {
                        str = "۠ۤۥ";
                        str8 = str7;
                        iM643 = C0016.m643(str);
                    } else {
                        C0014.f3 = 17;
                        str8 = str7;
                        str7 = str7;
                        iM643 = C0014.m221("ۡ۠ۧ");
                    }
                    break;
                case 1748799:
                case 1749851:
                    iM643 = C0013.f2 - (C0014.f3 + 8884) >= 0 ? C0015.m552("ۥۣۦ") : (C0013.f2 - C0017.f10) + 1756806;
                    break;
                case 1749577:
                    if ((C0017.f10 ^ (C0014.f3 / 4579)) > 0) {
                        str2 = "ۧۥۨ";
                        o_0001 = o_00012;
                        o_00012 = o_0001;
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = C0014.m221("ۣۧۧ");
                    }
                    break;
                case 1750655:
                    o_00012.setContentView(R.layout.dialog_about);
                    o_00012.setCanceledOnTouchOutside(true);
                    if ((C0017.f10 | (C0013.f2 ^ 6127)) >= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۧۦۤ");
                    } else {
                        iM643 = C0014.m221("ۣۧۧ");
                    }
                    break;
                case 1750694:
                    iM643 = (C0015.f6 / C0014.f3) + 1751688;
                    break;
                case 1751651:
                    if (C0017.m696() <= 0) {
                        str3 = "ۤۤۡ";
                        iM643 = C0016.m643(str3);
                    } else {
                        iM643 = C0016.m643("ۡ۠ۧ");
                    }
                    break;
                case 1751687:
                    sb = new StringBuilder(strM239);
                    sb.append(str8);
                    if (C0017.f10 <= 0) {
                        sb2 = sb;
                        iM643 = C0017.m657("ۧۥۨ");
                    } else {
                        sb2 = sb;
                        iM643 = C0014.m221("ۣ۟۠");
                    }
                    break;
                case 1752488:
                    ((TextView) o_00012.findViewById(R.id.about_text)).setText("本软件基于takagen99开源库，只提供聚合展示功能，所有资源来自网上, 软件不参与任何制作, 上传, 储存, 下载等内容。软件免费且仅供测试使用, 请于安装后24小时内删除。软件使用请遵守相关法律法规，禁止携带任何资源进行传播，收费或售卖等。\n软件无创建任何酷9名义的官方群、公众号或网站，谨防上当受骗！如有爱好者自建组织，请遵守上述规则。\n打包分发请保留出处\nhttps://github.com/CatVodTVOfficial/TVBoxOSC\nhttps://github.com/takagen99/Box\n软件部分icon素材来自iconfont平台，素材仅供广大用户交流学习使用，未经iconfont或其关联公司书面授权许可，不得用于任何商业用途。");
                    o_00012.show();
                    iM643 = (C0013.f2 | C0014.f3) + 1754807;
                    break;
                case 1752554:
                    sb3.append(str9);
                    textView2.setText(sb3.toString());
                    iM643 = C0014.m221("ۢ۟ۦ");
                    break;
                case 1752579:
                    packageManager = livePlayActivity.getPackageManager();
                    if (C0013.m114() > 0) {
                        o_0001 = o_00012;
                        str2 = "۠ۨ۠";
                        o_00012 = o_0001;
                        iM643 = C0013.m152(str2);
                    } else {
                        C0015.f6 = 46;
                        sb = sb2;
                        sb2 = sb;
                        iM643 = C0014.m221("ۣ۟۠");
                    }
                    break;
                case 1753569:
                    if (zIsEmpty) {
                        iM643 = (C0015.f6 / C0014.f3) + 1751688;
                    } else {
                        StringBuilder sb4 = new StringBuilder(strM239);
                        if ((C0015.f6 | C0015.f6 | 5665) >= 0) {
                            sb3 = sb4;
                            iM643 = C0014.m221("ۡ۟۟");
                        } else {
                            sb3 = sb4;
                            iM643 = (C0013.f2 % C0017.f10) ^ (-1747530);
                        }
                    }
                    break;
                case 1753670:
                    zIsEmpty = TextUtils.isEmpty(str9);
                    strM239 = "版本";
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("۠ۤۡ");
                    } else {
                        str6 = str9;
                        textView = textView2;
                        str5 = "ۦۤ۟";
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    }
                    break;
                case 1754414:
                    break;
                case 1754507:
                    ((TextView) o_00012.findViewById(R.id.about_title)).setText("APP信息");
                    int i = p_0056.O_0001.f1595O_0001;
                    if (C0017.f10 % (C0014.f3 + 7843) <= 0) {
                        iM643 = C0014.m221("ۥۢۧ");
                    } else {
                        str = "ۥۣۡ";
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1754597:
                    textView2.setText(sb2.toString());
                    if (C0016.f9 + (C0014.f3 / (-4240)) > 0) {
                        str5 = "ۥۣ۠";
                        str6 = str9;
                        textView = textView2;
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    } else {
                        C0015.f6 = 35;
                        str4 = str8;
                        str8 = str4;
                        iM643 = C0014.m221("ۡۥۣ");
                    }
                    break;
                case 1755591:
                    textView = (TextView) o_00012.findViewById(R.id.Update_log);
                    str6 = O_0056.f3318O_0022;
                    if (C0015.f6 * (C0017.f10 % 3983) >= 0) {
                        C0013.m114();
                        str5 = "ۦۤ۟";
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    } else {
                        iM643 = (C0014.f3 % C0013.f2) + 1753501;
                        str9 = str6;
                        textView2 = textView;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    public final void O_0003() {
        String str;
        int i;
        String str2;
        String str3;
        O_0070 o_0070;
        CustomRecyclerView customRecyclerView;
        String str4;
        ArrayList arrayList;
        String str5;
        int iM657 = C0017.m657("ۡ۟ۢ");
        ArrayList arrayList2 = null;
        O_0070 o_00702 = null;
        CustomRecyclerView customRecyclerView2 = null;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            switch (iM657) {
                case 56576:
                case 1749727:
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 21;
                        iM657 = C0013.m152("ۤ۠۠");
                    } else {
                        iM657 = C0017.m657("ۣۨ۠");
                    }
                    break;
                case 1746975:
                    if (arrayList2.isEmpty()) {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    } else if (C0015.f6 * C0014.f3 * 9926 >= 0) {
                        customRecyclerView = customRecyclerView2;
                        iM657 = C0013.m152("ۥۨ۠");
                        customRecyclerView2 = customRecyclerView;
                    } else {
                        iM657 = C0015.m552("ۨۢ۟");
                    }
                    break;
                case 1747715:
                case 1750750:
                    str2 = "۠ۢۨ";
                    iM657 = C0013.m152(str2);
                    break;
                case 1747750:
                    break;
                case 1747780:
                    o_00702.f3209O_0001.setText("");
                    if (C0014.m223() <= 0) {
                        iM657 = C0017.m657("ۡ۟ۨ");
                    } else {
                        str4 = "۠ۥ۟";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1747834:
                    o_00702.f3210O_0002.setText("");
                    iM657 = C0016.m649() >= 0 ? C0017.m657("ۨۢۥ") : (C0015.f6 * C0013.f2) ^ 1970809;
                    break;
                case 1747930:
                    if ((C0013.f2 | (C0014.f3 / 4172)) >= 0) {
                        C0014.f3 = 22;
                        iM657 = C0014.m221("۠ۥ۟");
                        i3 = i2;
                    } else {
                        i = i2;
                        iM657 = C0015.m552("ۢۥۨ");
                        i3 = i;
                    }
                    break;
                case 1748612:
                    if (this.f3295O_0017 == null) {
                        if (C0015.m553() >= 0) {
                            iM657 = C0014.m221("ۤۧۢ");
                        } else {
                            str = "ۡ۟ۨ";
                            iM657 = C0016.m643(str);
                        }
                    } else if (C0013.f2 - (C0015.f6 - 9352) <= 0) {
                        C0017.f10 = 55;
                        iM657 = C0017.m657("ۡۨۨ");
                    } else {
                        iM657 = (C0015.f6 + C0016.f9) ^ (-1753871);
                    }
                    break;
                case 1748618:
                    this.f3295O_0017 = new O_0070(this.f3279O_0001);
                    if ((C0014.f3 | (C0016.f9 - 9714)) >= 0) {
                    }
                    iM657 = C0013.m152("ۦۣۧ");
                    break;
                case 1748646:
                    if (((AddressItem) arrayList2.get(i3)).isSelected()) {
                        iM657 = C0015.m552("ۣۨۥ");
                    } else if ((C0016.f9 ^ (C0015.f6 ^ (-5699))) <= 0) {
                        C0017.f10 = 31;
                        str5 = "ۦ۟۟";
                        iM657 = C0014.m221(str5);
                    } else {
                        iM657 = (C0017.f10 - C0013.f2) + 1748394;
                    }
                    break;
                case 1748649:
                    arrayList = o_00702.f3212O_0006;
                    str4 = "۟ۨۨ";
                    iM657 = C0014.m221(str4);
                    arrayList2 = arrayList;
                    break;
                case 1748706:
                    if (o_00702.f3214O_0009.f3026O_0091 != 0) {
                        str5 = "ۣ۠ۧ";
                        iM657 = C0014.m221(str5);
                    } else if ((C0015.f6 ^ (C0013.f2 | 8788)) <= 0) {
                        C0015.f6 = 83;
                        str4 = "ۣ۠ۦ";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    } else {
                        iM657 = C0016.m643("ۤۧۢ");
                    }
                    break;
                case 1749609:
                    i2 = i3 + 1;
                    iM657 = (C0017.f10 % C0016.f9) + 1747551;
                    break;
                case 1749635:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 54;
                        str2 = "ۥۥۣ";
                    } else {
                        str2 = "ۡ۟ۢ";
                    }
                    iM657 = C0013.m152(str2);
                    break;
                case 1749765:
                    if (C0016.f9 % (C0017.f10 + 5856) <= 0) {
                        C0014.f3 = 75;
                        iM657 = C0016.m643("ۦۧۦ");
                    } else {
                        iM657 = (C0016.f9 - C0015.f6) + 55359;
                    }
                    break;
                case 1750816:
                    customRecyclerView2.O_0006(i3);
                    if (C0013.f2 - (C0013.f2 % (-1345)) != 0) {
                        str = "۠ۢۨ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0014.f3 % C0016.f9) ^ 1754588;
                    }
                    break;
                case 1751743:
                    customRecyclerView = o_00702.f3213O_0005;
                    iM657 = C0013.m152("ۥۨ۠");
                    customRecyclerView2 = customRecyclerView;
                    break;
                case 1752458:
                    if (C0013.f2 - (C0015.f6 - 9352) <= 0) {
                        C0017.f10 = 55;
                        iM657 = C0017.m657("ۡۨۨ");
                    } else {
                        iM657 = (C0015.f6 + C0016.f9) ^ (-1753871);
                    }
                    break;
                case 1752733:
                    if (customRecyclerView2 == null) {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    } else if (C0014.f3 - (C0015.f6 - 7730) <= 0) {
                        C0014.f3 = 32;
                        iM657 = C0014.m221("ۣۦۡ");
                    } else {
                        iM657 = (C0014.f3 * C0017.f10) + 1286426;
                    }
                    break;
                case 1753666:
                    this.f3295O_0017.show();
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 38;
                        iM657 = C0015.m552("ۥ۟ۤ");
                    } else {
                        iM657 = C0016.m643("ۦۧۦ");
                    }
                    break;
                case 1753669:
                    o_0070 = this.f3295O_0017;
                    if (C0017.f10 * (C0016.f9 | (-5588)) >= 0) {
                        C0014.f3 = 30;
                        str3 = "ۢۡۢ";
                    } else {
                        str3 = "ۣۡۢ";
                    }
                    iM657 = C0014.m221(str3);
                    o_00702 = o_0070;
                    break;
                case 1754533:
                    customRecyclerView2.setSelection(i3);
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        i = i3;
                        iM657 = C0015.m552("ۢۥۨ");
                        i3 = i;
                    } else {
                        iM657 = (C0015.f6 % C0014.f3) + 1755830;
                    }
                    break;
                case 1754538:
                    if ((C0016.f9 ^ (C0015.f6 ^ (-5699))) <= 0) {
                        C0017.f10 = 31;
                        str5 = "ۦ۟۟";
                        iM657 = C0014.m221(str5);
                    } else {
                        iM657 = (C0017.f10 - C0013.f2) + 1748394;
                    }
                    break;
                case 1754597:
                    if (C0016.f9 * (C0017.f10 - 1080) >= 0) {
                        C0017.f10 = 57;
                        iM657 = C0016.m643("ۨۨ");
                        i3 = 0;
                    } else {
                        str3 = "ۣۨ۠";
                        o_0070 = o_00702;
                        i3 = 0;
                        iM657 = C0014.m221(str3);
                        o_00702 = o_0070;
                    }
                    break;
                case 1755429:
                    if (C0016.f9 + (C0013.f2 * 6093) >= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۡ۠ۥ");
                    } else {
                        iM657 = (C0016.f9 - C0016.f9) + 1754597;
                    }
                    break;
                case 1755435:
                    if ((C0015.f6 ^ (C0013.f2 | 8788)) <= 0) {
                        C0015.f6 = 83;
                        str4 = "ۣ۠ۦ";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    } else {
                        iM657 = C0016.m643("ۤۧۢ");
                    }
                    break;
                case 1755461:
                    if (i3 < arrayList2.size()) {
                        iM657 = (C0014.f3 | C0017.f10) + 1747823;
                    } else {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1755618:
                    iM657 = (C0015.f6 | C0014.f3) ^ (-1747464);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public final void O_0006() {
        O_0002 o_0002;
        String str;
        TextView textView;
        CustomRecyclerView customRecyclerView;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        p_0037.O_0005 o_0005;
        O_0002 o_00022 = null;
        p_0037.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        LivePlayActivity livePlayActivity2 = null;
        TextView textView2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        int iM552 = C0015.m552("ۣ۟۠");
        while (true) {
            switch (iM552) {
                case 56474:
                    customRecyclerView2.setAdapter(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 78;
                        iM552 = C0014.m221("ۣ۟۟");
                    } else {
                        iM552 = C0014.m221("ۣۡۢ");
                    }
                    break;
                case 56475:
                    o_00022.f3034O_0001 = customRecyclerView2;
                    if (C0017.m696() > 0) {
                        o_0002 = o_00022;
                        o_00022 = o_0002;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    } else {
                        str = "ۣ۟۠";
                        textView = textView2;
                        textView2 = textView;
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1746812:
                    LivePlayActivity livePlayActivity3 = this.f3279O_0001;
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 58;
                        livePlayActivity2 = livePlayActivity3;
                        iM552 = C0017.m657("ۣۥ۠");
                    } else {
                        livePlayActivity = livePlayActivity3;
                        str2 = "ۦۤۨ";
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1746968:
                    textView2.requestFocus();
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 75;
                        o_0002 = o_00022;
                        o_00022 = o_0002;
                        iM552 = C0017.m657("ۦۤۦ");
                    } else {
                        iM552 = C0014.m221("۠ۡۢ");
                    }
                    break;
                case 1747681:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1107O_0002 = livePlayActivity2;
                    iM552 = C0015.f6 >= 0 ? C0015.m552("۟ۨۡ") : C0015.f6 + C0016.f9 + 1749998;
                    break;
                case 1747713:
                    o_00022.show();
                    if (C0017.f10 * (C0014.f3 - 6073) >= 0) {
                        C0016.m649();
                        iM552 = C0014.m221("ۦۣۢ");
                    } else {
                        o_0005 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        iM552 = C0013.m152("ۦۣۤ");
                    }
                    break;
                case 1748804:
                    o_00022.f3035O_0002 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                    if (C0015.f6 / (C0014.f3 * (-8773)) != 0) {
                        C0016.f9 = 46;
                        iM552 = C0014.m221("ۣۡۢ");
                    } else {
                        iM552 = (C0017.f10 - C0017.f10) ^ 56474;
                    }
                    break;
                case 1749665:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.setHasStableIds(true);
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 92;
                        iM552 = C0015.m552("ۡۥۨ");
                    } else {
                        str3 = "ۡۥۨ";
                        textView = textView2;
                        textView2 = textView;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1749727:
                    textView2.setOnClickListener(o_00022);
                    iM552 = C0014.m223() <= 0 ? C0014.m221("ۢۤۡ") : (C0017.f10 ^ C0014.f3) + 1746706;
                    break;
                case 1750531:
                    o_0005 = new p_0037.O_0005();
                    if (C0016.f9 <= 0) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        iM552 = C0013.m152("ۦۣۤ");
                    } else {
                        str2 = "ۣۥ۠";
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        livePlayActivity = livePlayActivity2;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1750596:
                    o_00022.O_0008(O_0002.O_0009());
                    if (C0014.f3 - (C0017.f10 - 8244) <= 0) {
                        C0015.m553();
                        customRecyclerView = customRecyclerView2;
                        str2 = "ۥ۠";
                        livePlayActivity = livePlayActivity2;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) ^ 1749727;
                    }
                    break;
                case 1750718:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1106O_0001 = new ArrayList();
                    if (C0013.m114() <= 0) {
                    }
                    iM552 = C0013.m152("۠۠ۡ");
                    break;
                case 1753541:
                    customRecyclerView = (CustomRecyclerView) o_00022.findViewById(R.id.mBackupGridView);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0017.m657("ۦۤۨ");
                    } else {
                        str2 = "ۥ۠";
                        livePlayActivity = livePlayActivity2;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1753543:
                    break;
                case 1753576:
                    o_00022.setContentView(R.layout.dialog_backup);
                    iM552 = C0014.m221("ۣۨۤ");
                    break;
                case 1753578:
                    o_0002 = new O_0002(livePlayActivity2);
                    if (C0016.f9 > 0) {
                        o_00022 = o_0002;
                        iM552 = C0017.m657("ۦۤۦ");
                    } else {
                        C0014.f3 = 40;
                        o_00022 = o_0002;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    }
                    break;
                case 1755343:
                    customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                    iM552 = (C0017.f10 | C0016.f9) + 1754569;
                    break;
                case 1755495:
                    o_00022.setCanceledOnTouchOutside(true);
                    iM552 = (C0017.f10 / C0014.f3) + 1753540;
                    break;
                case 1755522:
                    iM552 = (C0016.f9 - C0013.f2) + 1745976;
                    break;
                case 1755528:
                    textView = (TextView) o_00022.findViewById(R.id.backup);
                    if ((C0015.f6 | (C0015.f6 - 4948)) < 0) {
                        str = "ۣ۟۟";
                        textView2 = textView;
                        iM552 = C0013.m152(str);
                    } else {
                        C0017.m696();
                        str3 = "ۨۥۥ";
                        textView2 = textView;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O_0005(int i) {
        boolean z;
        boolean z2;
        int i2 = O_0029;
        if (i2 == 0) {
            this.f3281O_0003.O_0001(i, true, true);
        }
        LivePlayActivity livePlayActivity = this.f3279O_0001;
        ArrayList arrayList = ((p_0033.O_0012) ((p_0033.O_0007) livePlayActivity.f2972O_0005.get(i2)).f963O_0002.get(i)).f967O_0006;
        if (arrayList.isEmpty()) {
            this.f3288O_0012.setVisibility(8);
            this.f3286O_0010.setBackground(p_0023.O_0002.f1363O_0017);
        } else {
            this.f3281O_0003.O_0002(i);
            p_0037.O_0033 o_0033 = this.f3282O_0006;
            o_0033.getClass();
            ArrayList arrayList2 = p_0037.O_0033.f1214O_0003;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            o_0033.notifyDataSetChanged();
            this.f3288O_0012.setVisibility(0);
            this.f3286O_0010.setBackground(p_0023.O_0002.f1364O_0022);
        }
        int iO_0010 = -1;
        switch (i2) {
            case 0:
                p_0033.O_0009 o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                if (o_0009 != null) {
                    o_0009.f945O_0008 = i;
                    this.f3279O_0001.O_0018(O_0015.f3052O_0039, O_0015.f3053O_0042, O_0015.f3054O_0047, true, false);
                }
                break;
            case 1:
                switch (i) {
                    case 0:
                        iO_0010 = p_0004.O_0007.f190O_0002;
                        break;
                    case 1:
                        iO_0010 = p_0004.O_0007.f191O_0003;
                        break;
                    case 2:
                        iO_0010 = p_0023.O_0018.O_0004().O_0010();
                        break;
                    case 3:
                        iO_0010 = p_0023.O_0018.O_0004().O_0014();
                        break;
                    case 4:
                        iO_0010 = ((Integer) Hawk.get("渲染类型", Integer.valueOf(p_0023.O_0018.O_0004().f1443O_0003))).intValue();
                        break;
                    case 5:
                        iO_0010 = p_0023.O_0018.O_0004().O_0013();
                        break;
                    case 6:
                        p_0023.O_0018.O_0004().getClass();
                        iO_0010 = ((Integer) Hawk.get("浏览内核", 0)).intValue();
                        break;
                    case 7:
                        iO_0010 = p_0023.O_0018.O_0004().O_0012();
                        break;
                    case 8:
                        iO_0010 = p_0023.O_0018.O_0004().O_0011();
                        break;
                }
                this.f3282O_0006.O_0001(iO_0010, true, true);
                break;
            case 2:
                boolean z3 = ((p_0033.O_0012) p_0037.O_0075.f1210O_0003.get(i)).f966O_0003;
                ArrayList arrayList3 = p_0051.O_0001.O_0002().f882O_0003;
                if (i >= arrayList3.size()) {
                    return;
                }
                p_0033.O_0005 o_0005 = (p_0033.O_0005) arrayList3.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(o_0005.f933O_0025.f909O_0001);
                sb.append(" / ");
                sb.append(o_0005.f912O_0002);
                sb.append(z3 ? "已显示" : "已移除");
                p_0023.O_0011.O_0016(0, sb.toString());
                boolean z4 = !z3;
                String str = o_0005.f931O_0019;
                p_0023.O_0018.O_0004().getClass();
                Hawk.put(str, Boolean.valueOf(z4));
                o_0005.f915O_0005 = z4;
                this.f3281O_0003.O_0001(i, z4, false);
                p_0051.O_0001.O_0002().O_0010();
                ArrayList arrayList4 = p_0051.O_0001.O_0002().f880O_0001;
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList4.size();
                int i3 = O_0015.f3056O_0037;
                if (size > i3) {
                    arrayList5 = ((p_0033.O_0006) arrayList4.get(i3)).f910O_0002;
                }
                LivePlayActivity.f2958O_0069.f3093O_0030.O_0001(arrayList5);
                p_0037.O_0017 o_0017 = LivePlayActivity.f2958O_0069.O_0029;
                o_0017.getClass();
                ArrayList arrayList6 = p_0037.O_0017.f1131O_0002;
                arrayList6.clear();
                arrayList6.addAll(arrayList4);
                o_0017.notifyDataSetChanged();
                break;
            case 3:
                switch (i) {
                    case 0:
                        O_0015();
                        break;
                    case 1:
                        O_0003();
                        break;
                    case 2:
                        O_0008();
                        break;
                    case 3:
                        O_0013();
                        break;
                    case 4:
                        O_0019();
                        break;
                    case 5:
                        O_0012();
                        break;
                    case 6:
                        O_0007();
                        break;
                    case 7:
                        O_0021();
                        break;
                }
                break;
            case 4:
                switch (i) {
                    case 0:
                        z = !p_0023.O_0018.O_0004().O_0030();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put("显示时间", Boolean.valueOf(z));
                        livePlayActivity.O_0035();
                        break;
                    case 1:
                        boolean z5 = p_0023.O_0018.O_0004().O_0040;
                        String strM697 = "显示网速";
                        z = !((Boolean) Hawk.get(strM697, Boolean.valueOf(z5))).booleanValue();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put(strM697, Boolean.valueOf(z));
                        livePlayActivity.O_0032();
                        break;
                    case 2:
                        z = !p_0023.O_0018.O_0004().O_0040();
                        p_0008.O_0001.O_0028("列表图标", z);
                        break;
                    case 3:
                        z = !p_0023.O_0018.O_0004().O_0031();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put("底部图标", Boolean.valueOf(z));
                        livePlayActivity.O_0029();
                        break;
                    case 4:
                        z = !p_0023.O_0018.O_0004().O_0022();
                        p_0008.O_0001.O_0028(C0016.m627(f8short, 1205, 5, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE), z);
                        break;
                    case 5:
                        boolean z6 = !p_0023.O_0018.O_0004().O_0020();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put("关闭收藏", Boolean.valueOf(z6));
                        p_0051.O_0001.O_0002().O_0010();
                        ArrayList arrayList7 = p_0051.O_0001.O_0002().f880O_0001;
                        ArrayList arrayList8 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i4 = O_0015.f3056O_0037;
                        if (size2 > i4) {
                            arrayList8 = ((p_0033.O_0006) arrayList7.get(i4)).f910O_0002;
                        }
                        LivePlayActivity.f2958O_0069.f3093O_0030.O_0001(arrayList8);
                        p_0037.O_0017 o_00172 = LivePlayActivity.f2958O_0069.O_0029;
                        o_00172.getClass();
                        ArrayList arrayList9 = p_0037.O_0017.f1131O_0002;
                        arrayList9.clear();
                        arrayList9.addAll(arrayList7);
                        o_00172.notifyDataSetChanged();
                        z = z6;
                        break;
                    case 6:
                        z = !p_0023.O_0018.O_0004().O_0025();
                        p_0008.O_0001.O_0028("隐藏序号", z);
                        break;
                    case 7:
                        boolean z7 = p_0023.O_0018.O_0004().f1473O_0035;
                        String strM239 = C0014.m239(f8short, 1193, 4, TypedValues.CycleType.TYPE_WAVE_PHASE);
                        z = !((Boolean) Hawk.get(strM239, Boolean.valueOf(z7))).booleanValue();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put(strM239, Boolean.valueOf(z));
                        livePlayActivity.O_0041();
                        break;
                    case 8:
                        z = !p_0023.O_0018.O_0004().O_0055();
                        p_0008.O_0001.O_0028("快捷菜单", z);
                        break;
                    case 9:
                        boolean z8 = p_0023.O_0018.O_0004().f1487O_0073;
                        String strM627 = "画面锁定";
                        z = !((Boolean) Hawk.get(strM627, Boolean.valueOf(z8))).booleanValue();
                        p_0008.O_0001.O_0028(strM627, z);
                        break;
                    case 10:
                        z = !p_0023.O_0018.O_0004().O_0021();
                        p_0008.O_0001.O_0028("列表DESC", z);
                        break;
                    case 11:
                        z = !p_0023.O_0018.O_0004().O_0017();
                        p_0008.O_0001.O_0028("底部DESC", z);
                        break;
                    default:
                        z = false;
                        break;
                }
                this.f3281O_0003.O_0001(i, z, false);
                break;
            case 5:
                String strM628 = "关闭";
                String strM2310 = "开启";
                switch (i) {
                    case 0:
                        z2 = !p_0023.O_0018.O_0004().O_0041();
                        p_0008.O_0001.O_0028("记忆解码", z2);
                        break;
                    case 1:
                        z2 = !p_0023.O_0018.O_0004().O_0028();
                        p_0008.O_0001.O_0028("换台反转", z2);
                        break;
                    case 2:
                        z2 = !p_0023.O_0018.O_0004().O_0029();
                        p_0008.O_0001.O_0028("跨选分类", z2);
                        break;
                    case 3:
                        boolean z9 = p_0023.O_0018.O_0004().O_0029;
                        String strM698 = "关闭密码";
                        z2 = !((Boolean) Hawk.get(strM698, Boolean.valueOf(z9))).booleanValue();
                        p_0008.O_0001.O_0028(strM698, z2);
                        break;
                    case 4:
                        boolean z10 = p_0023.O_0018.O_0004().f1467O_0030;
                        String strM2311 = "后台小窗";
                        z2 = !((Boolean) Hawk.get(strM2311, Boolean.valueOf(z10))).booleanValue();
                        p_0008.O_0001.O_0028(strM2311, z2);
                        break;
                    case 5:
                        boolean z11 = p_0023.O_0018.O_0004().f1468O_0038;
                        String strM171 = "快速退出";
                        z2 = !((Boolean) Hawk.get(strM171, Boolean.valueOf(z11))).booleanValue();
                        p_0008.O_0001.O_0028(strM171, z2);
                        break;
                    case 6:
                        z2 = !p_0023.O_0018.O_0004().O_0043();
                        p_0008.O_0001.O_0028("开启时移", z2);
                        break;
                    case 7:
                        boolean z12 = p_0023.O_0018.O_0004().f1477O_0083;
                        String strM629 = "脚本缓存";
                        boolean zBooleanValue = ((Boolean) Hawk.get(strM629, Boolean.valueOf(z12))).booleanValue();
                        z2 = !zBooleanValue;
                        p_0008.O_0001.O_0028(strM629, z2);
                        if (zBooleanValue) {
                            p_0023.O_0015.f1424O_0006.clear();
                        }
                        break;
                    case 8:
                        p_0023.O_0018.O_0004().getClass();
                        Boolean bool = Boolean.FALSE;
                        String strM6210 = "远程调试";
                        boolean zBooleanValue2 = ((Boolean) Hawk.get(strM6210, bool)).booleanValue();
                        z2 = !zBooleanValue2;
                        p_0008.O_0001.O_0028(strM6210, z2);
                        if (!zBooleanValue2) {
                            p_0023.O_0011.O_0016(2, "远程调试已开启，请注意及时关闭");
                        }
                        break;
                    case 9:
                        boolean z13 = p_0023.O_0018.O_0004().f1478O_0045;
                        String strM6211 = "记忆多源";
                        z2 = !((Boolean) Hawk.get(strM6211, Boolean.valueOf(z13))).booleanValue();
                        p_0008.O_0001.O_0028(strM6211, z2);
                        break;
                    case 10:
                        boolean zO_0038 = p_0023.O_0018.O_0004().O_0038();
                        z2 = !zO_0038;
                        p_0008.O_0001.O_0028("记忆进度", z2);
                        if (zO_0038) {
                            p_0023.O_0018.O_0004().getClass();
                            Hawk.delete("VODPosition");
                        }
                        break;
                    case 11:
                        boolean z14 = p_0023.O_0018.O_0004().f1480O_0057;
                        String strM172 = "遍历多源";
                        z2 = !((Boolean) Hawk.get(strM172, Boolean.valueOf(z14))).booleanValue();
                        p_0008.O_0001.O_0028(strM172, z2);
                        break;
                    case 12:
                        boolean z15 = p_0023.O_0018.O_0004().f1486O_0033;
                        String strM173 = "开启本地视频";
                        z2 = !((Boolean) Hawk.get(strM173, Boolean.valueOf(z15))).booleanValue();
                        p_0023.O_0018.O_0004().getClass();
                        Hawk.put(strM173, Boolean.valueOf(z2));
                        livePlayActivity.O_0053(3);
                        break;
                    case 13:
                        boolean zO_0019 = p_0023.O_0018.O_0004().O_0019();
                        boolean z16 = !zO_0019;
                        p_0023.O_0018.O_0004().getClass();
                        String strM6212 = "隧道模式";
                        Hawk.put(strM6212, Boolean.valueOf(z16));
                        StringBuilder sb2 = new StringBuilder(strM6212);
                        if (zO_0019) {
                            strM2310 = strM628;
                        }
                        sb2.append(strM2310);
                        sb2.append(" 仅支持EXO解码");
                        p_0023.O_0011.O_0016(2, sb2.toString());
                        if (p_0004.O_0007.f190O_0002 >= 3) {
                            livePlayActivity.f2970O_0003.release();
                            livePlayActivity.f2970O_0003.start();
                        }
                        z2 = z16;
                        break;
                    case 14:
                        boolean zO_0018 = p_0023.O_0018.O_0004().O_0018();
                        boolean z17 = !zO_0018;
                        p_0023.O_0018.O_0004().getClass();
                        String strM699 = "逐行扫描";
                        Hawk.put(strM699, Boolean.valueOf(z17));
                        StringBuilder sb3 = new StringBuilder(strM699);
                        if (zO_0018) {
                            strM2310 = strM628;
                        }
                        sb3.append(strM2310);
                        sb3.append(" 仅支持IJK解码");
                        p_0023.O_0011.O_0016(2, sb3.toString());
                        z2 = z17;
                        break;
                    case 15:
                        boolean z18 = p_0023.O_0018.O_0004().f1492O_0047;
                        String strM6213 = "音频屏保";
                        z2 = !((Boolean) Hawk.get(strM6213, Boolean.valueOf(z18))).booleanValue();
                        p_0008.O_0001.O_0028(strM6213, z2);
                        break;
                    default:
                        z2 = false;
                        break;
                }
                this.f3281O_0003.O_0001(i, z2, false);
                break;
            case 6:
                if (i == 0) {
                    iO_0010 = p_0023.O_0018.O_0004().O_0005();
                } else if (i == 1) {
                    iO_0010 = p_0023.O_0018.O_0004().O_0006();
                }
                if (i > 1) {
                    return;
                } else {
                    this.f3282O_0006.O_0001(iO_0010, true, true);
                }
                break;
            case 7:
                if (i == 0) {
                    O_0001();
                } else if (i == 1) {
                    O_0014();
                } else if (i == 2) {
                    livePlayActivity.O_0043();
                } else if (i == 3) {
                    O_0006();
                }
                break;
            case 8:
                if (i == 0) {
                    iO_0010 = ((Integer) Hawk.get("webview加载类型", Integer.valueOf(p_0023.O_0018.O_0004().f1463O_0025))).intValue();
                } else if (i == 1) {
                    iO_0010 = p_0023.O_0018.O_0004().O_0002();
                } else if (i == 2) {
                    iO_0010 = ((Integer) Hawk.get("视频标签", Integer.valueOf(p_0023.O_0018.O_0004().f1458O_0022))).intValue();
                } else if (i == 3) {
                    iO_0010 = p_0023.O_0018.O_0004().O_0007();
                }
                if (i > 3) {
                    return;
                } else {
                    this.f3282O_0006.O_0001(iO_0010, true, true);
                }
                break;
            case 9:
                if (i == 0) {
                    new O_0075(this.f3279O_0001).show();
                } else if (i == 1) {
                    O_0010();
                } else if (i == 2) {
                    O_0002();
                }
                break;
        }
        O_0022();
    }

    /* JADX WARN: Code duplicated, block: B:1001:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1006:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1010:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1014:0x0450 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1016:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1019:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1021:0x0e55 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1025:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1026:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1027:0x08dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1036:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1041:0x0537 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1043:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1044:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1051:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1062:0x144b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1066:0x0f6f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1067:0x0f6b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1068:0x0f99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1069:0x0f8d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1070:0x13ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1072:0x13e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1073:0x0786 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1078:0x066d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1079:0x0661 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1080:0x07dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1088:0x0eff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1108:0x093c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1109:0x092f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1117:0x0880 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1118:0x0877 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1120:0x08e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1126:0x09a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1128:0x09a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1140:0x10c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1143:0x10b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1150:0x0c9b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1151:0x0e5e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1170:0x0c85 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1172:0x0c79 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1182:0x14c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1184:0x14b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1192:0x0ef2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1194:0x1444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1220:0x1346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1231:0x133b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:370:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:889:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:890:0x0cd6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:895:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:898:0x07e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:906:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:911:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:916:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:929:0x12a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:930:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:934:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:951:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:953:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:954:0x0cda A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:956:0x078f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:964:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:965:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:966:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:968:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:969:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:970:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:972:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:973:0x0ab9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:974:0x0aad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:976:0x0c64 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:977:0x0c5d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:978:0x0ee4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:979:0x0ca8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:981:0x0ed7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:982:0x12a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:984:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:986:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:988:0x0862 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:990:0x085a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:994:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:995:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:998:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:190:0x05cd. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0031. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0189. Please report as an issue. */
    public final void O_0009(int i) {
        boolean z;
        p_0037.O_0033 o_0033;
        int i2;
        LivePlayActivity livePlayActivity;
        RenderViewFactory renderViewFactory;
        HttpUrl httpUrl;
        String strM171;
        String str;
        String str2;
        HttpUrl httpUrl2;
        DnsOverHttps dnsOverHttps;
        String str3;
        String str4;
        Object obj;
        String str5;
        Object obj2;
        p_0056.O_0012 o_0012;
        String str6;
        String str7;
        String str8;
        String strM627;
        String str9;
        String str10;
        String str11;
        String str12;
        com.github.tvbox.osc.base.O_0001 o_0001;
        String str13;
        String str14;
        boolean z2;
        String str15;
        Object obj3;
        String strM239;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        VideoView videoView;
        String str27;
        String str28;
        p_0039.O_0003 o_0003;
        RenderViewFactory renderViewFactory2;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        boolean z3;
        String str35;
        boolean z4;
        boolean z5;
        String str36;
        String str37;
        boolean z6 = false;
        p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        int i3 = 0;
        LivePlayActivity livePlayActivity2 = null;
        RenderViewFactory renderViewFactory3 = null;
        HttpUrl httpUrl3 = null;
        boolean z7 = false;
        boolean z8 = false;
        String strM172 = null;
        DnsOverHttps dnsOverHttps2 = null;
        HttpUrl httpUrl4 = null;
        HttpUrl httpUrl5 = null;
        boolean z9 = false;
        boolean z10 = false;
        String str38 = null;
        p_0056.O_0012 o_00122 = null;
        com.github.tvbox.osc.base.O_0001 o_00012 = null;
        VideoView videoView2 = null;
        p_0039.O_0003 o_00032 = null;
        RenderViewFactory renderViewFactoryCreate = null;
        String str39 = null;
        boolean z11 = false;
        boolean z12 = false;
        int iM221 = C0014.m221("ۧۤۦ");
        while (true) {
            switch (iM221) {
                case 56290:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        str8 = "۠ۤۢ";
                        iM221 = C0017.m657(str8);
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) + 1750501;
                    }
                    break;
                case 56292:
                    new O_0017(i, livePlayActivity2, "是否清除已下载的网络列表文件？").show();
                    iM221 = C0017.m657("ۥۣۨ");
                    break;
                case 56297:
                    if ((C0014.f3 | C0014.f3 | 4175) <= 0) {
                        C0016.f9 = 8;
                        iM221 = C0016.m643("ۢۥۣ");
                    } else {
                        iM221 = (C0013.f2 ^ C0015.f6) ^ 1751240;
                    }
                    break;
                case 56319:
                    if ((C0014.f3 | C0016.f9 | 8159) <= 0) {
                        C0014.f3 = 9;
                        iM221 = C0015.m552("ۡۢۡ");
                    } else {
                        iM221 = (C0017.f10 / C0016.f9) + 1752452;
                    }
                    break;
                case 56321:
                    strM172 = "https://doh.360.cn/dns-query";
                    if (C0014.f3 - (C0015.f6 - 2444) <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۣۤۦ");
                    } else {
                        iM221 = C0017.m657("ۧۤۢ");
                    }
                    break;
                case 56324:
                case 56511:
                case 56544:
                case 56572:
                case 56574:
                case 1746687:
                case 1746781:
                case 1746909:
                case 1746966:
                case 1747686:
                case 1748644:
                case 1748736:
                case 1748766:
                case 1750631:
                case 1750655:
                case 1751617:
                case 1751623:
                case 1751655:
                case 1752553:
                case 1752610:
                case 1752703:
                case 1753414:
                case 1754441:
                case 1754624:
                case 1754626:
                case 1755463:
                    iM221 = C0017.f10 <= 0 ? C0017.m657("ۥۦۡ") : (C0016.f9 * C0015.f6) + 2098165;
                    break;
                case 56326:
                    if (C0017.f10 % (C0013.f2 ^ 4015) <= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۣۧۡ");
                    } else {
                        str12 = "ۤۤۧ";
                        o_0001 = o_00012;
                        o_00012 = o_0001;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 56352:
                    livePlayActivity = livePlayActivity2;
                    o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        obj2 = "ۧۦۨ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    } else {
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        obj2 = "ۡۦۡ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    httpUrl3 = httpUrl;
                    iM221 = C0015.m552(obj2);
                    break;
                case 56420:
                    iM221 = C0015.m552("ۦۥ");
                    break;
                case 56447:
                    if (QbSdk.getTbsVersion(p_0056.O_0012.f1605O_0003.f1606O_0001) > 0) {
                        QbSdk.unForceSysWebView();
                        if (QbSdk.canLoadX5(livePlayActivity2.getApplicationContext())) {
                            p_0023.O_0018.O_0004().getClass();
                            Hawk.put(str38, Integer.valueOf(i));
                            p_0023.O_0011.O_0016(0, "切换X5内核成功");
                            if (C0017.f10 <= 0) {
                                iM221 = C0014.m221("۠۠ۥ");
                            } else {
                                str4 = "ۨۢ۠";
                                iM221 = C0016.m643(str4);
                            }
                        } else if (C0014.f3 <= 0) {
                            C0017.f10 = 91;
                            iM221 = C0015.m552("ۦۤۧ");
                        } else {
                            iM221 = (C0013.f2 + C0014.f3) ^ 1746827;
                        }
                    } else if (C0013.f2 + (C0014.f3 - 2941) >= 0) {
                        iM221 = C0015.m552("ۤۡۨ");
                    } else {
                        obj2 = "۟ۦۦ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 56478:
                    if (C0017.f10 + (C0013.f2 - 6354) >= 0) {
                        str21 = "۟۟";
                        iM221 = C0015.m552(str21);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1753632;
                    }
                    break;
                case 56510:
                    if (C0017.f10 > 0) {
                        C0013.f2 = 73;
                        str34 = "ۣۥ";
                        z3 = z8;
                        z8 = z3;
                        iM221 = C0013.m152(str34);
                    } else {
                        iM221 = C0015.m552("ۣۤۨ");
                    }
                    break;
                case 1746695:
                    livePlayActivity = livePlayActivity2;
                    o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0014.f3 - (C0016.f9 - 8323) <= 0) {
                        C0014.f3 = 90;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        obj = "ۦۣۤ";
                        httpUrl3 = httpUrl;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) ^ 1753944;
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1746696:
                    if (C0014.m223() <= 0) {
                        str37 = "ۢۦۥ";
                        iM221 = C0015.m552(str37);
                    } else {
                        C0014.f3 = 89;
                        str = "ۣۤۡ";
                        iM221 = C0015.m552(str);
                    }
                    break;
                case 1746722:
                    p_0023.O_0011.O_0016(2, "X5内核无法加载，使用系统内核");
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put(str38, 0);
                    if (C0015.f6 + C0015.f6 + 5496 > 0) {
                        str27 = "ۣۢۢ";
                        iM221 = C0014.m221(str27);
                    } else {
                        C0017.f10 = 65;
                        o_0001 = o_00012;
                        str12 = "۟ۥۦ";
                        o_00012 = o_0001;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 1746725:
                    strM172 = "";
                    iM221 = (C0013.f2 ^ (C0017.f10 * (-229))) <= 0 ? C0016.m643("ۣ۠ۦ") : C0017.m657("ۥ۠ۧ");
                    break;
                case 1746749:
                    str32 = "۠ۧۦ";
                    iM221 = C0013.m152(str32);
                    break;
                case 1746757:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("断线重连", Integer.valueOf(i));
                    if (C0014.f3 % (C0017.f10 ^ (-3099)) <= 0) {
                        iM221 = C0013.m152("ۢۦۥ");
                    } else {
                        str17 = "ۥۨۤ";
                        iM221 = C0015.m552(str17);
                    }
                    break;
                case 1746812:
                    boolean z13 = p_0023.O_0018.O_0004().f1485O_0071;
                    String strM2310 = "M3U图标优先";
                    z10 = !((Boolean) Hawk.get(strM2310, Boolean.valueOf(z13))).booleanValue();
                    p_0008.O_0001.O_0028(strM2310, z10);
                    str7 = "ۥۨۨ";
                    o_0012 = o_00122;
                    o_00122 = o_0012;
                    iM221 = C0016.m643(str7);
                    break;
                case 1746845:
                    Hawk.put("回放方式", Integer.valueOf(i));
                    if (C0015.f6 - (C0016.f9 - 6742) <= 0) {
                        C0017.f10 = 9;
                        iM221 = C0015.m552("ۡ۟۠");
                    } else {
                        str6 = "ۧۦۢ";
                        iM221 = C0015.m552(str6);
                    }
                    break;
                case 1746850:
                    O_0011(i);
                    if ((C0017.f10 ^ (C0016.f9 | 9455)) <= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۣ۟");
                    } else {
                        iM221 = C0017.m657("۠ۦ");
                    }
                    break;
                case 1746851:
                    p_0023.O_0018.O_0004().getClass();
                    if (C0015.f6 + (C0015.f6 - 8342) >= 0) {
                        iM221 = C0014.m221("ۧۤۦ");
                    } else {
                        str20 = "۟ۤۢ";
                        iM221 = C0016.m643(str20);
                    }
                    break;
                case 1746873:
                    iM221 = (C0013.f2 ^ (C0016.f9 + 4060)) >= 0 ? C0015.m552("ۧۧ۠") : (C0015.f6 | C0014.f3) ^ (-1753256);
                    break;
                case 1746878:
                    if (i != 2) {
                        iM221 = C0015.f6 * (C0016.f9 * 6552) <= 0 ? C0017.m657("ۣۧ۠") : (C0015.f6 * C0013.f2) + 1445274;
                    } else if (C0015.f6 - (C0016.f9 / (-7613)) < 0) {
                        str = "۠۠ۥ";
                        iM221 = C0015.m552(str);
                    } else {
                        C0013.f2 = 7;
                        str2 = "ۧۡۨ";
                        httpUrl2 = httpUrl5;
                        httpUrl5 = httpUrl2;
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1746880:
                    QbSdk.installLocalTbsCore(o_00012, 46294, p_0023.O_0001.f1341O_0017);
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        iM221 = C0017.m657("۟ۦۨ");
                    }
                    break;
                case 1746911:
                    o_0012 = p_0056.O_0012.f1605O_0003;
                    if (QbSdk.getTbsVersion(o_0012.f1606O_0001) <= 0) {
                        if (C0016.f9 <= 0) {
                            o_00122 = o_0012;
                            obj2 = "ۤۢۨ";
                            httpUrl = httpUrl3;
                            httpUrl3 = httpUrl;
                            iM221 = C0015.m552(obj2);
                        } else {
                            C0016.m649();
                            str7 = "ۤۨ";
                            o_00122 = o_0012;
                            iM221 = C0016.m643(str7);
                        }
                    } else if (C0016.f9 > 0) {
                        livePlayActivity = livePlayActivity2;
                        o_00122 = o_0012;
                        obj = "۟ۥ۟";
                        renderViewFactory = renderViewFactory3;
                        z = z6;
                        i2 = i3;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        str6 = "ۧ۟ۥ";
                        o_00122 = o_0012;
                        iM221 = C0015.m552(str6);
                    }
                    break;
                case 1746913:
                    dnsOverHttps2.setUrl(httpUrl5);
                    if (i > 0) {
                        z12 = z6;
                        iM221 = (C0013.f2 - C0014.f3) + 1748610;
                    } else {
                        iM221 = C0016.m643("ۦۨۨ");
                    }
                    break;
                case 1746936:
                    iM221 = C0017.f10 + C0015.f6 + 1750647;
                    break;
                case 1746941:
                case 1754499:
                    iM221 = (C0014.f3 - C0014.f3) + 1746913;
                    break;
                case 1746942:
                case 1752516:
                    if (C0014.f3 > 0) {
                        str24 = "ۨۦ۠";
                        iM221 = C0015.m552(str24);
                    } else {
                        C0014.m223();
                        str10 = "ۣۦۤ";
                        iM221 = C0015.m552(str10);
                    }
                    break;
                case 1746943:
                    boolean zO_0026 = p_0023.O_0018.O_0004().O_0026();
                    boolean z14 = !zO_0026;
                    p_0008.O_0001.O_0028("图片缓存开关", z14);
                    if (!zO_0026) {
                        p_0023.O_0011.O_0016(2, "已开启图标缓存，将下载图标至本地");
                        if (C0013.m114() > 0) {
                            str34 = "ۡۦۥ";
                            z9 = z14;
                            z3 = z8;
                            z10 = z14;
                            z8 = z3;
                            iM221 = C0013.m152(str34);
                        } else {
                            C0016.f9 = 43;
                            z4 = z14;
                            z5 = z14;
                            z9 = z4;
                            z10 = z5;
                            iM221 = C0017.m657("ۥ۟ۢ");
                        }
                    } else {
                        z9 = z14;
                        z10 = z14;
                        iM221 = (C0017.f10 | C0016.f9) + 1746783;
                    }
                    break;
                case 1746969:
                    str19 = "ۣ۠ۤ";
                    iM221 = C0017.m657(str19);
                    break;
                case 1746975:
                case 1747809:
                case 1753507:
                    str16 = "ۢۡ۟";
                    iM221 = C0016.m643(str16);
                    break;
                case 1747649:
                    iM221 = C0016.m649() >= 0 ? C0015.m552("ۥۢۢ") : (C0014.f3 ^ C0015.f6) + 1748148;
                    break;
                case 1747653:
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 27;
                        iM221 = C0017.m657("۟۟ۧ");
                    } else {
                        str10 = "۟ۧۦ";
                        iM221 = C0015.m552(str10);
                    }
                    break;
                case 1747654:
                    if (C0016.f9 * (C0016.f9 % 4212) <= 0) {
                        C0017.m696();
                        str11 = "ۤ۠ۧ";
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1752674;
                    }
                    break;
                case 1747657:
                    iM221 = C0017.m696() > 0 ? C0015.m552("ۣۧۢ") : (C0016.f9 * C0017.f10) ^ 2051215;
                    break;
                case 1747685:
                case 1749632:
                case 1749697:
                case 1751586:
                    break;
                case 1747714:
                    if (C0014.m223() > 0) {
                        C0015.m553();
                        str14 = "ۡۧۡ";
                        dnsOverHttps = dnsOverHttps2;
                        dnsOverHttps2 = dnsOverHttps;
                        iM221 = C0014.m221(str14);
                    } else {
                        iM221 = (C0013.f2 * C0015.f6) - 249029;
                    }
                    break;
                case 1747742:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, z10, false);
                    iM221 = C0014.f3 <= 0 ? C0013.m152("ۡۦۡ") : C0017.m657("ۣ۠ۨ");
                    break;
                case 1747746:
                    httpUrl4 = HttpUrl.get(strM172);
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۧۧۢ");
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1755492;
                    }
                    break;
                case 1747748:
                    if ((C0014.f3 | (C0016.f9 / (-1711))) <= 0) {
                        str15 = "ۦۢۨ";
                        iM221 = C0017.m657(str15);
                    } else {
                        iM221 = C0017.m657("ۨۦ");
                    }
                    break;
                case 1747774:
                    iM221 = (C0015.f6 * C0017.f10) + 2386097;
                    break;
                case 1747779:
                    if (C0016.f9 * (C0014.f3 + 3575) <= 0) {
                        str8 = "ۨۡۤ";
                        iM221 = C0017.m657(str8);
                    } else {
                        str24 = "ۥۡۢ";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1747781:
                    iM221 = (C0014.f3 ^ C0016.f9) + 55667;
                    break;
                case 1747807:
                case 1747835:
                case 1748705:
                case 1750629:
                case 1751499:
                case 1754538:
                case 1755623:
                    if (C0016.m649() < 0) {
                        str25 = "ۢۤۨ";
                        iM221 = C0017.m657(str25);
                    } else {
                        C0016.m649();
                        str29 = "ۤۢ۟";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1747837:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 9;
                        str35 = "ۤ۟۠";
                        iM221 = C0016.m643(str35);
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) ^ (-1751524);
                    }
                    break;
                case 1747838:
                    if (i3 == 0) {
                        if ((C0014.f3 | C0016.f9 | 8159) <= 0) {
                            C0014.f3 = 9;
                            iM221 = C0015.m552("ۡۢۡ");
                        } else {
                            iM221 = (C0017.f10 / C0016.f9) + 1752452;
                        }
                    } else if (i3 == 1) {
                        if (C0017.f10 <= 0) {
                            C0015.f6 = 9;
                            str35 = "ۤ۟۠";
                            iM221 = C0016.m643(str35);
                        } else {
                            iM221 = (C0013.f2 - C0016.f9) ^ (-1751524);
                        }
                    } else if (i3 != 2) {
                        iM221 = C0013.m152("ۦۧۦ");
                    } else if (C0013.f2 * (C0016.f9 + 9321) >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۧۨۤ");
                    } else {
                        iM221 = C0014.m221("ۥۢ۟");
                    }
                    break;
                case 1747842:
                    switch (i3) {
                        case 0:
                            if (C0014.m223() <= 0) {
                                str37 = "ۢۦۥ";
                                iM221 = C0015.m552(str37);
                            } else {
                                C0014.f3 = 89;
                                str = "ۣۤۡ";
                                iM221 = C0015.m552(str);
                            }
                            break;
                        case 1:
                            if (C0015.f6 + (C0015.f6 * 9870) < 0) {
                                iM221 = (C0013.f2 % C0016.f9) + 1747244;
                            } else {
                                C0015.m553();
                                str31 = "۟ۢۢ";
                                iM221 = C0017.m657(str31);
                            }
                            break;
                        case 2:
                            if (C0017.f10 - (C0013.f2 % 3578) > 0) {
                                iM221 = (C0015.f6 ^ C0016.f9) + 1755328;
                            } else {
                                C0013.f2 = 4;
                                str37 = "ۡۨۧ";
                                iM221 = C0015.m552(str37);
                            }
                            break;
                        case 3:
                            if (C0015.f6 % (C0016.f9 + 8760) < 0) {
                                iM221 = (C0015.f6 * C0017.f10) + 2383032;
                            } else {
                                str27 = "ۧۢۤ";
                                iM221 = C0014.m221(str27);
                            }
                            break;
                        case 4:
                            if (C0017.f10 > 0) {
                                iM221 = C0015.m552("ۣۤۨ");
                            } else {
                                C0013.f2 = 73;
                                str34 = "ۣۥ";
                                z3 = z8;
                                z8 = z3;
                                iM221 = C0013.m152(str34);
                            }
                            break;
                        case 5:
                            iM221 = (C0015.f6 + C0017.f10) ^ 1755392;
                            break;
                        case 6:
                            if (C0015.f6 < 0) {
                                str16 = "ۧۡۢ";
                                iM221 = C0016.m643(str16);
                            } else {
                                C0014.f3 = 41;
                                iM221 = C0014.m221("ۣۡۧ");
                            }
                            break;
                        case 7:
                            if (C0015.f6 / (C0016.f9 | (-9305)) == 0) {
                                iM221 = (C0017.f10 % C0015.f6) + 1746805;
                            } else {
                                C0013.m114();
                                iM221 = C0013.m152("ۣۥۨ");
                            }
                            break;
                        case 8:
                            if (C0017.f10 > 0) {
                                iM221 = (C0014.f3 % C0015.f6) + 1754032;
                            } else {
                                C0015.f6 = 50;
                                str20 = "ۣ۠ۧ";
                                iM221 = C0016.m643(str20);
                            }
                            break;
                        default:
                            if (C0016.f9 > 0) {
                                iM221 = (C0013.f2 * C0014.f3) ^ (-1690811);
                            } else {
                                C0017.m696();
                                iM221 = C0016.m643("ۨ۠ۧ");
                            }
                            break;
                    }
                    break;
                case 1747872:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۦۧۦ");
                    } else {
                        iM221 = (C0014.f3 | C0013.f2) + 1755019;
                    }
                    break;
                case 1747901:
                case 1753605:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 40;
                        iM221 = C0016.m643("۠ۦۤ");
                    } else {
                        iM221 = C0014.m221("ۡۨۤ");
                    }
                    break;
                case 1747903:
                    p_0023.O_0011.O_0016(2, "X5内核未安装，开始安装");
                    o_0001 = o_00122.f1606O_0001;
                    QbSdk.reset(o_0001);
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        o_00012 = o_0001;
                        iM221 = C0015.m552("۟ۧۧ");
                    } else {
                        str12 = "۟ۥۦ";
                        o_00012 = o_0001;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 1748610:
                    iM221 = C0015.m552("ۣۢۤ");
                    break;
                case 1748640:
                    if (C0017.f10 > 0) {
                        C0015.f6 = 50;
                        str20 = "ۣ۠ۧ";
                        iM221 = C0016.m643(str20);
                    } else {
                        iM221 = (C0014.f3 % C0015.f6) + 1754032;
                    }
                    break;
                case 1748679:
                    iM221 = (C0013.f2 ^ C0013.f2) + 1750631;
                    break;
                case 1748708:
                    iM221 = C0017.m657("۠ۤ");
                    break;
                case 1748771:
                    if (C0015.f6 % (C0016.f9 + 8760) < 0) {
                        str27 = "ۧۢۤ";
                        iM221 = C0014.m221(str27);
                    } else {
                        iM221 = (C0015.f6 * C0017.f10) + 2383032;
                    }
                    break;
                case 1748828:
                    if (i3 < 3) {
                        iM221 = (C0017.f10 - C0013.f2) + 1754340;
                    } else if (C0015.f6 * C0013.f2 * 9696 >= 0) {
                        C0015.f6 = 62;
                        str36 = "ۥ۟ۡ";
                        iM221 = C0017.m657(str36);
                    } else {
                        iM221 = (C0016.f9 % C0014.f3) + 1749414;
                    }
                    break;
                case 1748831:
                    str36 = "ۣۧ۟";
                    iM221 = C0017.m657(str36);
                    break;
                case 1748832:
                    z10 = z9;
                    iM221 = (C0016.f9 / C0014.f3) + 1747742;
                    break;
                case 1748860:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        str13 = "ۦ۟ۡ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0015.f6 + C0015.f6) ^ (-1754121);
                    }
                    break;
                case 1748888:
                    if ((C0015.f6 | C0016.f9 | 84) < 0) {
                        obj2 = "ۥۦ۠";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    } else {
                        C0016.f9 = 99;
                        str23 = "ۣۡۢ";
                        iM221 = C0015.m552(str23);
                    }
                    break;
                case 1748893:
                    videoView2.setRenderViewFactory(renderViewFactoryCreate);
                    videoView2.initRenderView();
                    livePlayActivity2.O_0026();
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۥۣ۠");
                    } else {
                        str33 = "۟ۨ";
                        iM221 = C0014.m221(str33);
                    }
                    break;
                case 1749571:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("导航栏模式", Integer.valueOf(i));
                    livePlayActivity2.O_0040();
                    O_0015.f3063O_0069 = true;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("ۥ۠ۧ");
                    } else {
                        str29 = "ۣ۠ۧ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1749572:
                    strM172 = "https://dns.adguard.com/dns-query";
                    iM221 = C0013.m114() <= 0 ? C0013.m152("ۦۤ") : (C0015.f6 - C0016.f9) + 1753771;
                    break;
                case 1749578:
                    if (C0013.f2 + (C0015.f6 ^ (-8206)) <= 0) {
                        iM221 = C0016.m643("ۣۣ۟");
                    } else {
                        str30 = "ۧۤۧ";
                        iM221 = C0014.m221(str30);
                    }
                    break;
                case 1749601:
                    iM221 = (C0015.f6 * C0017.f10) + 2391738;
                    break;
                case 1749665:
                    new O_0017(i, livePlayActivity2, "是否清除图标文件？").show();
                    if (C0016.f9 + (C0013.f2 * 5267) >= 0) {
                        str28 = "ۨۦۡ";
                        o_0003 = o_00032;
                        renderViewFactory2 = renderViewFactoryCreate;
                        o_00032 = o_0003;
                        renderViewFactoryCreate = renderViewFactory2;
                        iM221 = C0017.m657(str28);
                    } else {
                        iM221 = C0017.m657("ۣۥۦ");
                    }
                    break;
                case 1749672:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        str5 = "ۡۦۥ";
                        iM221 = C0015.m552(str5);
                    } else {
                        iM221 = C0014.m221("ۦۦ۠");
                    }
                    break;
                case 1749698:
                    if (C0013.f2 + (C0014.f3 ^ (-5952)) >= 0) {
                        C0017.f10 = 94;
                        str16 = "ۡۡۡ";
                        iM221 = C0016.m643(str16);
                    } else {
                        iM221 = (C0017.f10 * C0015.f6) ^ (-618135);
                    }
                    break;
                case 1749729:
                    if (C0013.f2 * (C0016.f9 + 9321) >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۧۨۤ");
                    } else {
                        iM221 = C0014.m221("ۥۢ۟");
                    }
                    break;
                case 1749734:
                    dnsOverHttps = p_0056.O_0008.f1602O_0001;
                    if (strM172.isEmpty()) {
                        dnsOverHttps2 = dnsOverHttps;
                        httpUrl5 = httpUrl3;
                        iM221 = C0013.f2 + C0013.f2 + 1749619;
                    } else {
                        str14 = "۠ۢۤ";
                        dnsOverHttps2 = dnsOverHttps;
                        iM221 = C0014.m221(str14);
                    }
                    break;
                case 1749757:
                case 1750656:
                case 1755407:
                case 1755467:
                    iM221 = (C0017.f10 | C0016.f9) + 1746783;
                    break;
                case 1749760:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 93;
                        iM221 = C0017.m657("ۣۨۦ");
                    } else {
                        iM221 = (C0014.f3 % C0017.f10) + 1750092;
                    }
                    break;
                case 1749793:
                    O_0004(i);
                    if (C0016.f9 * (C0015.f6 | 2463) >= 0) {
                        C0013.f2 = 17;
                        iM221 = C0017.m657("۟ۦۦ");
                    } else {
                        iM221 = C0015.m552("ۨۨ۟");
                    }
                    break;
                case 1749822:
                    boolean z15 = p_0023.O_0018.O_0004().f1469O_0041;
                    String strM628 = "开机自启";
                    z2 = !((Boolean) Hawk.get(strM628, Boolean.valueOf(z15))).booleanValue();
                    p_0008.O_0001.O_0028(strM628, z2);
                    if (C0016.f9 <= 0) {
                        z7 = z2;
                        iM221 = C0013.m152("ۨۢۨ");
                    } else {
                        str18 = "ۢۨ۟";
                        z7 = z2;
                        iM221 = C0017.m657(str18);
                    }
                    break;
                case 1749849:
                    if ((C0013.f2 | (C0016.f9 ^ 7352)) >= 0) {
                        C0014.f3 = 80;
                        z8 = z7;
                        iM221 = C0017.m657("ۣۨۦ");
                    } else {
                        str3 = "ۥۨۥ";
                        z8 = z7;
                        iM221 = C0014.m221(str3);
                    }
                    break;
                case 1749852:
                    if (i3 < 2) {
                        if (C0015.f6 >= 0) {
                            C0014.m223();
                            iM221 = C0016.m643("ۣۧۧ");
                        } else {
                            str11 = "ۣۨۥ";
                            iM221 = C0017.m657(str11);
                        }
                    } else if (C0016.m649() >= 0) {
                    }
                    break;
                case 1749856:
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    iM221 = (C0014.f3 + C0016.f9) ^ 1749422;
                                } else if (i3 == 4) {
                                    iM221 = C0017.f10 + C0015.f6 + 1750647;
                                } else if (i3 != 5) {
                                    if (C0013.f2 - (C0017.f10 * (-6746)) <= 0) {
                                        C0013.m114();
                                        iM221 = C0017.m657("ۡۢۢ");
                                    } else {
                                        str30 = "ۧ۟ۨ";
                                        iM221 = C0014.m221(str30);
                                    }
                                } else if ((C0015.f6 | C0016.f9 | 84) < 0) {
                                    C0016.f9 = 99;
                                    str23 = "ۣۡۢ";
                                    iM221 = C0015.m552(str23);
                                } else {
                                    obj2 = "ۥۦ۠";
                                    httpUrl = httpUrl3;
                                    httpUrl3 = httpUrl;
                                    iM221 = C0015.m552(obj2);
                                }
                            } else if (C0014.f3 <= 0) {
                                C0016.f9 = 1;
                                iM221 = C0016.m643("ۣۨ۠");
                            } else {
                                iM221 = (C0017.f10 * C0017.f10) + 1076649;
                            }
                        } else if (C0016.f9 - (C0013.f2 / 624) <= 0) {
                            C0014.m223();
                            str26 = "ۣ۠ۥ";
                            videoView = videoView2;
                            videoView2 = videoView;
                            iM221 = C0016.m643(str26);
                        } else {
                            iM221 = (C0016.f9 | C0014.f3) + 1750818;
                        }
                    } else if (C0013.f2 + C0013.f2 + 8220 > 0) {
                        C0015.f6 = 91;
                        str32 = "ۢۧۤ";
                        iM221 = C0013.m152(str32);
                    } else {
                        str21 = "ۧۡۦ";
                        iM221 = C0015.m552(str21);
                    }
                    break;
                case 1750534:
                    livePlayActivity = livePlayActivity2;
                    o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        obj3 = "ۢۤۧ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        httpUrl3 = httpUrl;
                        iM221 = C0017.m657(obj3);
                    } else {
                        iM221 = (C0016.f9 * C0015.f6) ^ (-2066762);
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1750570:
                    if (C0014.f3 / (C0016.f9 ^ 8326) != 0) {
                        C0016.m649();
                        str22 = "۟ۥۤ";
                        iM221 = C0013.m152(str22);
                    } else {
                        iM221 = C0016.m643("ۧۧ");
                    }
                    break;
                case 1750598:
                    String strM173 = "https://doh.pub/dns-query";
                    if (C0014.f3 / (C0014.f3 | (-7524)) != 0) {
                        C0016.f9 = 3;
                        str39 = strM173;
                        iM221 = C0016.m643("ۥۨۤ");
                    } else {
                        str39 = strM173;
                        iM221 = (C0014.f3 * C0017.f10) + 1292408;
                    }
                    break;
                case 1750624:
                    this.f3279O_0001.O_0018(O_0015.f3052O_0039, O_0015.f3053O_0042, O_0015.f3054O_0047, true, false);
                    if (C0015.f6 % (C0013.f2 | 3198) >= 0) {
                        iM221 = C0014.m221("ۧ۠ۥ");
                    } else {
                        obj2 = "ۣۧ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 1750633:
                    iM221 = (C0013.f2 / C0014.f3) + 1746725;
                    break;
                case 1750663:
                    iM221 = C0013.m152("ۣۧۡ");
                    break;
                case 1750690:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("视频标签", Integer.valueOf(i));
                    iM221 = C0017.m696() <= 0 ? C0016.m643("۠ۥۢ") : (C0016.f9 ^ C0017.f10) + 1750008;
                    break;
                case 1750693:
                    if (i == 0) {
                        iM221 = (C0015.f6 * C0017.f10) + 2386097;
                    } else if (i != 1) {
                        z8 = false;
                        if (C0014.f3 <= 0) {
                            C0013.f2 = 40;
                            iM221 = C0016.m643("ۨ۟ۤ");
                        } else {
                            iM221 = (C0013.f2 % C0014.f3) ^ (-1754127);
                        }
                    } else if (C0016.f9 * (C0016.f9 % 4212) <= 0) {
                        C0017.m696();
                        str11 = "ۤ۠ۧ";
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1752674;
                    }
                    break;
                case 1750695:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("渲染类型", Integer.valueOf(i));
                    p_0004.O_0007 o_0007 = livePlayActivity2.f2976O_0007;
                    videoView = livePlayActivity2.f2970O_0003;
                    o_0007.getClass();
                    if (i == 0) {
                        renderViewFactoryCreate = TextureRenderViewFactory.create();
                        if (C0016.f9 % (C0015.f6 % (-1527)) <= 0) {
                            C0013.m114();
                            videoView2 = videoView;
                            iM221 = C0014.m221("ۥۨ۟");
                        } else {
                            videoView2 = videoView;
                            iM221 = (C0014.f3 / C0015.f6) + 1748860;
                        }
                    } else {
                        str26 = "ۤۦۦ";
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    }
                    break;
                case 1750720:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, true, true);
                    if (C0016.f9 + (C0016.f9 / (-3413)) <= 0) {
                        C0015.m553();
                        z2 = z7;
                        str18 = "ۢۨ۟";
                        z7 = z2;
                        iM221 = C0017.m657(str18);
                    } else {
                        iM221 = (C0016.f9 + C0015.f6) ^ (-1747663);
                    }
                    break;
                case 1750724:
                    if (C0017.f10 - (C0016.f9 ^ 3039) >= 0) {
                        C0017.f10 = 79;
                        iM221 = C0014.m221("ۣۧ۠");
                    } else {
                        iM221 = (C0013.f2 / C0017.f10) + 1746909;
                    }
                    break;
                case 1750780:
                    p_0023.O_0011.O_0016(0, "切换系统内核成功");
                    str22 = "۟ۥۤ";
                    iM221 = C0013.m152(str22);
                    break;
                case 1750786:
                    if (C0016.f9 > 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۨ۠ۧ");
                    } else {
                        iM221 = (C0013.f2 * C0014.f3) ^ (-1690811);
                    }
                    break;
                case 1750817:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, true, true);
                    iM221 = C0015.m553() >= 0 ? C0013.m152("ۡۤۦ") : C0015.m552("ۥۦۨ");
                    break;
                case 1751492:
                    iM221 = (C0015.f6 + C0017.f10) ^ 1755392;
                    break;
                case 1751496:
                    if ((C0017.f10 | (C0014.f3 - 6901)) >= 0) {
                        renderViewFactoryCreate = o_00032;
                        iM221 = C0017.m657("ۦۨۨ");
                    } else {
                        renderViewFactoryCreate = o_00032;
                        iM221 = (C0015.f6 % C0016.f9) + 1749226;
                    }
                    break;
                case 1751532:
                    z12 = z11;
                    iM221 = C0017.m657("ۨۦ۠");
                    break;
                case 1751560:
                    if (C0017.f10 - (C0017.f10 | (-7272)) <= 0) {
                        C0013.m114();
                        iM221 = C0014.m221("۠ۢۦ");
                    } else {
                        str25 = "۟ۨۨ";
                        iM221 = C0017.m657(str25);
                    }
                    break;
                case 1751561:
                    if (C0013.f2 + C0013.f2 + 8220 > 0) {
                        str21 = "ۧۡۦ";
                        iM221 = C0015.m552(str21);
                    } else {
                        C0015.f6 = 91;
                        str32 = "ۢۧۤ";
                        iM221 = C0013.m152(str32);
                    }
                    break;
                case 1751594:
                    HashMap map = new HashMap();
                    Boolean bool = Boolean.TRUE;
                    map.put("use_speedy_classloader", bool);
                    map.put("use_dexloader_service", bool);
                    QbSdk.initTbsSettings(map);
                    QbSdk.setTbsListener(new p_0004.O_0007(22));
                    if (!new File(p_0023.O_0001.f1341O_0017).exists()) {
                        p_0023.O_0011.O_0016(1, "X5内核安装失败: 安装包不存在");
                        str26 = "ۤۡۥ";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else {
                        str32 = "۠ۧۦ";
                        iM221 = C0013.m152(str32);
                    }
                    break;
                case 1751618:
                case 1753571:
                case 1755496:
                case 1755593:
                    iM221 = (C0016.f9 | C0016.f9) + 1746436;
                    break;
                case 1751620:
                    if (C0016.f9 - (C0013.f2 / 624) <= 0) {
                        C0014.m223();
                        str26 = "ۣ۠ۥ";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else {
                        iM221 = (C0016.f9 | C0014.f3) + 1750818;
                    }
                    break;
                case 1751649:
                    if ((C0014.f3 | (C0015.f6 ^ 5568)) >= 0) {
                        iM221 = C0014.m221("ۡۢ");
                    } else {
                        str23 = "ۧۢۦ";
                        iM221 = C0015.m552(str23);
                    }
                    break;
                case 1751653:
                    strM171 = str38;
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str38 = strM171;
                        iM221 = C0014.m221("۟۠ۢ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0016.f9 | C0016.f9) + 1751334;
                    }
                    break;
                case 1751683:
                    iM221 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                    break;
                case 1751684:
                    if (C0015.f6 * C0013.f2 * 9696 >= 0) {
                        C0015.f6 = 62;
                        str36 = "ۥ۟ۡ";
                        iM221 = C0017.m657(str36);
                    } else {
                        iM221 = (C0016.f9 % C0014.f3) + 1749414;
                    }
                    break;
                case 1751712:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("EPG展示", Integer.valueOf(i));
                    if (C0015.f6 - (C0014.f3 % (-7676)) < 0) {
                        str5 = "ۢۥۣ";
                        iM221 = C0015.m552(str5);
                    } else {
                        str33 = "ۦۥ";
                        iM221 = C0014.m221(str33);
                    }
                    break;
                case 1751716:
                    if (i == 1) {
                        o_0003 = new p_0039.O_0003();
                        if (C0016.f9 % (C0015.f6 ^ (-4594)) <= 0) {
                            C0017.m696();
                            o_00032 = o_0003;
                            renderViewFactoryCreate = renderViewFactory3;
                            iM221 = C0016.m643("ۢۥ۠");
                        } else {
                            str28 = "ۣۤ۟";
                            renderViewFactory2 = renderViewFactory3;
                            o_00032 = o_0003;
                            renderViewFactoryCreate = renderViewFactory2;
                            iM221 = C0017.m657(str28);
                        }
                    } else {
                        renderViewFactoryCreate = renderViewFactory3;
                        if (C0017.m696() <= 0) {
                            C0015.f6 = 40;
                            iM221 = C0016.m643("۠ۦۤ");
                        } else {
                            iM221 = C0014.m221("ۡۨۤ");
                        }
                    }
                    break;
                case 1751743:
                case 1752673:
                case 1753632:
                    iM221 = (C0017.f10 - C0015.f6) + 1751142;
                    break;
                case 1751773:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("安全DNS", Integer.valueOf(i));
                    DnsOverHttps dnsOverHttps3 = p_0056.O_0008.f1602O_0001;
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۡ۠۟");
                    } else {
                        str22 = "ۨ۟ۤ";
                        iM221 = C0013.m152(str22);
                    }
                    break;
                case 1751776:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put(str38, Integer.valueOf(i));
                    QbSdk.forceSysWebView();
                    if (C0017.f10 % (C0014.f3 * (-18)) <= 0) {
                        C0013.f2 = 59;
                        iM221 = C0015.m552("ۣۨۨ");
                    } else {
                        iM221 = (C0014.f3 % C0013.f2) + 1750611;
                    }
                    break;
                case 1751777:
                    dnsOverHttps = dnsOverHttps2;
                    str14 = "۠ۢۤ";
                    dnsOverHttps2 = dnsOverHttps;
                    iM221 = C0014.m221(str14);
                    break;
                case 1752453:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("本地分组", Integer.valueOf(i));
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM221 = C0013.m152("ۣ۟۠");
                    } else {
                        z4 = z9;
                        z5 = z10;
                        z9 = z4;
                        z10 = z5;
                        iM221 = C0017.m657("ۥ۟ۢ");
                    }
                    break;
                case 1752456:
                    if (C0015.m553() >= 0) {
                        iM221 = C0016.m643("۟ۤۢ");
                    } else {
                        obj3 = "ۧۧ۠";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0017.m657(obj3);
                    }
                    break;
                case 1752460:
                    strM171 = str38;
                    if (C0013.f2 / (C0015.f6 - 629) != 0) {
                        str38 = strM171;
                        iM221 = C0015.m552("ۦ۟ۥ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0015.f6 ^ C0014.f3) + 1754010;
                    }
                    break;
                case 1752491:
                    strM627 = "https://dns.quad9.net/dns-query";
                    if (C0016.m649() < 0) {
                        str9 = "ۡ۟۠";
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    } else {
                        strM172 = strM627;
                        iM221 = C0016.m643("ۧۥ۠");
                    }
                    break;
                case 1752492:
                    if (C0015.f6 % (C0017.f10 + 9161) >= 0) {
                        C0016.f9 = 91;
                        iM221 = C0015.m552("ۥۤۨ");
                    } else {
                        iM221 = (C0015.f6 / C0013.f2) ^ 1747834;
                    }
                    break;
                case 1752523:
                    videoView = videoView2;
                    str26 = "ۤۦۦ";
                    videoView2 = videoView;
                    iM221 = C0016.m643(str26);
                    break;
                case 1752546:
                    if (i == 0) {
                        iM221 = (C0014.f3 / C0013.f2) + 1746944;
                    } else if (i == 1) {
                        str26 = "ۣ۟۠";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else if (i != 2) {
                        z10 = false;
                        iM221 = C0014.m221("ۨۤۧ");
                    } else if (C0013.f2 >= 0) {
                        C0015.f6 = 30;
                        iM221 = C0013.m152("ۡۧ۠");
                    } else {
                        str24 = "ۨۥ۠";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1752554:
                    if (C0013.f2 - (C0016.f9 | (-8358)) <= 0) {
                        C0015.f6 = 47;
                    } else {
                        iM221 = (C0014.f3 % C0017.f10) ^ 1748178;
                    }
                    break;
                case 1752578:
                    iM221 = C0016.m643("ۦۨۨ");
                    break;
                case 1752617:
                    if (C0015.f6 / (C0016.f9 | (-9305)) == 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۣۥۨ");
                    } else {
                        iM221 = (C0017.f10 % C0015.f6) + 1746805;
                    }
                    break;
                case 1752644:
                    new O_0017(i, livePlayActivity2, "是否清除EPG缓存文件？").show();
                    if (C0016.f9 - (C0017.f10 / 1021) > 0) {
                        str = "۠ۢۦ";
                        iM221 = C0015.m552(str);
                    } else {
                        C0013.f2 = 46;
                        iM221 = C0017.m657("۠ۦ");
                    }
                    break;
                case 1752670:
                    iM221 = C0015.f6 + (C0016.f9 | 3851) <= 0 ? C0014.m221("ۥۦ۟") : (C0015.f6 - C0015.f6) + 1755593;
                    break;
                case 1752671:
                    if (i == 0) {
                        if (C0013.f2 + (C0014.f3 ^ (-5952)) >= 0) {
                            C0017.f10 = 94;
                            str16 = "ۡۡۡ";
                            iM221 = C0016.m643(str16);
                        } else {
                            iM221 = (C0017.f10 * C0015.f6) ^ (-618135);
                        }
                    } else if (i == 1) {
                        if (C0016.f9 * (C0014.f3 + 3575) <= 0) {
                            str8 = "ۨۡۤ";
                            iM221 = C0017.m657(str8);
                        } else {
                            str24 = "ۥۡۢ";
                            iM221 = C0015.m552(str24);
                        }
                    } else if (i == 2) {
                        iM221 = (C0016.f9 % C0016.f9) + 1752644;
                    } else if (i == 3) {
                        if (C0014.f3 <= 0) {
                            C0014.m223();
                            str8 = "۠ۤۢ";
                            iM221 = C0017.m657(str8);
                        } else {
                            iM221 = (C0013.f2 - C0016.f9) + 1750501;
                        }
                    } else if (i == 4) {
                        if ((C0014.f3 | (C0015.f6 ^ 5568)) >= 0) {
                            iM221 = C0014.m221("ۡۢ");
                        } else {
                            str23 = "ۧۢۦ";
                            iM221 = C0015.m552(str23);
                        }
                    } else if ((C0014.f3 | (C0016.f9 % (-6888))) > 0) {
                        iM221 = C0016.m643("ۧۥ۠");
                    } else {
                        C0017.m696();
                        str19 = "۠۟ۥ";
                        iM221 = C0017.m657(str19);
                    }
                    break;
                case 1752674:
                    boolean z16 = !p_0023.O_0018.O_0004().O_0016();
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("获取IP后自启", Boolean.valueOf(z16));
                    p_0023.O_0011.O_0016(2, "允许开机自启时生效");
                    str34 = "ۢۢۨ";
                    z3 = z16;
                    z8 = z3;
                    iM221 = C0013.m152(str34);
                    break;
                case 1752679:
                    strM171 = "浏览内核";
                    if (i == 0) {
                        if (C0017.f10 <= 0) {
                            C0016.m649();
                            str38 = strM171;
                            iM221 = C0014.m221("۟۠ۢ");
                        } else {
                            str38 = strM171;
                            iM221 = (C0016.f9 | C0016.f9) + 1751334;
                        }
                    } else if (i == 1) {
                        if (C0013.f2 / (C0014.f3 % 8509) != 0) {
                            C0017.m696();
                            str30 = "ۦۤۥ";
                            str38 = strM171;
                            iM221 = C0014.m221(str30);
                        } else {
                            str38 = strM171;
                            iM221 = C0015.m552("ۣۤ");
                        }
                    } else if (i != 2) {
                        str = "ۥۦ۟";
                        str38 = strM171;
                        iM221 = C0015.m552(str);
                    } else if (C0013.f2 / (C0015.f6 - 629) != 0) {
                        str38 = strM171;
                        iM221 = C0015.m552("ۦ۟ۥ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0015.f6 ^ C0014.f3) + 1754010;
                    }
                    break;
                case 1752732:
                    if ((C0017.f10 | (C0015.f6 + 9264)) <= 0) {
                        C0017.m696();
                        str17 = "ۢۢ۠";
                        iM221 = C0015.m552(str17);
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2184167;
                    }
                    break;
                case 1752734:
                    if (C0013.f2 + (C0014.f3 - 2941) >= 0) {
                        iM221 = C0015.m552("ۤۡۨ");
                    } else {
                        obj2 = "۟ۦۦ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 1752736:
                    iM221 = C0016.f9 <= 0 ? C0014.m221("ۣۣۢ") : (C0017.f10 % C0013.f2) + 1747653;
                    break;
                case 1752737:
                    iM221 = C0016.f9 + C0016.f9 + 1747852;
                    break;
                case 1752738:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, z8, false);
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        iM221 = C0014.m221("۟ۨ");
                    } else {
                        iM221 = C0016.m643("ۢ۠۟");
                    }
                    break;
                case 1752741:
                    iM221 = (C0016.f9 / C0013.f2) + 1755408;
                    break;
                case 1753416:
                    iM221 = C0017.m657("ۣۡ۠");
                    break;
                case 1753482:
                    iM221 = C0016.f9 <= 0 ? C0015.m552("ۣۣۧ") : (C0017.f10 | C0014.f3) ^ 1751413;
                    break;
                case 1753512:
                    str26 = "ۣ۟۠";
                    videoView = videoView2;
                    videoView2 = videoView;
                    iM221 = C0016.m643(str26);
                    break;
                case 1753515:
                    if (C0015.f6 * (C0016.f9 * 6552) <= 0) {
                    }
                    break;
                case 1753516:
                    if (C0017.f10 - (C0013.f2 % 3578) > 0) {
                        C0013.f2 = 4;
                        str37 = "ۡۨۧ";
                        iM221 = C0015.m552(str37);
                    } else {
                        iM221 = (C0015.f6 ^ C0016.f9) + 1755328;
                    }
                    break;
                case 1753539:
                    iM221 = (C0014.f3 + C0016.f9) ^ 1749422;
                    break;
                case 1753634:
                    iM221 = (C0016.f9 % C0016.f9) + 1752644;
                    break;
                case 1753635:
                    if (i3 != 6) {
                        iM221 = C0016.f9 <= 0 ? C0014.m221("ۣ۟۠") : (C0015.f6 ^ C0013.f2) + 1750065;
                    } else if ((C0017.f10 | (C0015.f6 + 9264)) <= 0) {
                        C0017.m696();
                        str17 = "ۢۢ۠";
                        iM221 = C0015.m552(str17);
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2184167;
                    }
                    break;
                case 1753669:
                    iM221 = C0013.f2 + C0013.f2 + 1753398;
                    break;
                case 1753696:
                    if (C0015.f6 + (C0015.f6 * 9870) < 0) {
                        C0015.m553();
                        str31 = "۟ۢۢ";
                        iM221 = C0017.m657(str31);
                    } else {
                        iM221 = (C0013.f2 % C0016.f9) + 1747244;
                    }
                    break;
                case 1753700:
                    livePlayActivity2.O_0022(-1, "https://debugtbs.qq.com");
                    if (C0015.m553() >= 0) {
                        str3 = "۟۠ۦ";
                        iM221 = C0014.m221(str3);
                    } else {
                        iM221 = (C0015.f6 * C0013.f2) + 1448132;
                    }
                    break;
                case 1753702:
                    z11 = false;
                    iM221 = (C0013.f2 * C0017.f10) + 2075006;
                    break;
                case 1754375:
                    iM221 = C0015.f6 - (C0015.f6 ^ (-8834)) >= 0 ? C0017.m657("ۦۢۤ") : (C0016.f9 / C0013.f2) + 1746967;
                    break;
                case 1754376:
                    o_0012 = o_00122;
                    if (C0016.f9 <= 0) {
                        o_00122 = o_0012;
                        obj2 = "ۤۢۨ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    } else {
                        C0016.m649();
                        str7 = "ۤۨ";
                        o_00122 = o_0012;
                        iM221 = C0016.m643(str7);
                    }
                    break;
                case 1754378:
                    if (C0015.f6 < 0) {
                        C0014.f3 = 41;
                        iM221 = C0014.m221("ۣۡۧ");
                    } else {
                        str16 = "ۧۡۢ";
                        iM221 = C0016.m643(str16);
                    }
                    break;
                case 1754381:
                    strM172 = "https://dns.alidns.com/dns-query";
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("۠۟ۤ");
                    } else {
                        str15 = "ۢ۟ۧ";
                        iM221 = C0017.m657(str15);
                    }
                    break;
                case 1754384:
                    str20 = "۟ۢ۠";
                    iM221 = C0016.m643(str20);
                    break;
                case 1754412:
                    if (C0013.f2 < 0) {
                        str25 = "ۦ۟ۧ";
                        iM221 = C0017.m657(str25);
                    } else {
                        iM221 = C0014.m221("ۢ۟ۡ");
                    }
                    break;
                case 1754440:
                    if (i < 2) {
                        str13 = "ۣۨۦ";
                        iM221 = C0014.m221(str13);
                    } else if (C0013.f2 >= 0) {
                        C0013.f2 = 57;
                        iM221 = C0015.m552("ۧۧ۟");
                    } else {
                        str29 = "ۥۦۨ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1754444:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("webview加载类型", Integer.valueOf(i));
                    if (i == 1) {
                        p_0023.O_0011.O_0016(2, "确保webview_jscode文件实现ku9.hideLoading()");
                        if (C0016.f9 * (C0017.f10 ^ (-4957)) >= 0) {
                            C0013.f2 = 25;
                            iM221 = C0016.m643("ۧۤۢ");
                        } else {
                            str8 = "ۡۢۥ";
                            iM221 = C0017.m657(str8);
                        }
                    } else if (C0017.f10 <= 0) {
                    }
                    break;
                case 1754446:
                    if (C0016.f9 / (C0015.f6 ^ 5708) == 0) {
                        C0016.m649();
                        iM221 = C0014.m221("۠۟ۢ");
                    } else {
                        iM221 = C0013.m152("ۥ۠ۦ");
                    }
                    break;
                case 1754475:
                    new O_0017(i, livePlayActivity2, "是否清除APP缓存？").show();
                    if (C0014.f3 + (C0017.f10 / (-5701)) <= 0) {
                        C0014.f3 = 46;
                        iM221 = C0016.m643("ۣۤ۟");
                    } else {
                        iM221 = (C0017.f10 ^ C0015.f6) ^ (-1747860);
                    }
                    break;
                case 1754503:
                    if (C0013.f2 >= 0) {
                        str4 = "ۥۡۧ";
                        iM221 = C0016.m643(str4);
                    } else {
                        iM221 = (C0014.f3 ^ C0013.f2) ^ (-1752540);
                    }
                    break;
                case 1754508:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 91;
                        iM221 = C0015.m552("ۦۤۧ");
                    } else {
                        iM221 = (C0013.f2 + C0014.f3) ^ 1746827;
                    }
                    break;
                case 1754532:
                    if (C0013.f2 - (C0014.f3 * (-9205)) <= 0) {
                        C0014.m223();
                        strM239 = strM172;
                        str9 = "۟ۨۢ";
                        strM627 = strM239;
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    } else {
                        iM221 = C0015.m552("۟۟۟");
                    }
                    break;
                case 1754533:
                    if (C0017.f10 % (C0013.f2 * 6731) <= 0) {
                        iM221 = C0016.m643("ۡۢۥ");
                    } else {
                        str31 = "ۤ۟ۦ";
                        iM221 = C0017.m657(str31);
                    }
                    break;
                case 1754537:
                    z = true;
                    o_0033 = this.f3282O_0006;
                    i2 = f3276O_0030;
                    int i4 = O_0029;
                    livePlayActivity = this.f3279O_0001;
                    renderViewFactory = null;
                    httpUrl = null;
                    if (i4 != 1) {
                        if (i4 != 6) {
                            if (i4 != 8) {
                                iM221 = (C0014.f3 * C0014.f3) + 1438405;
                                livePlayActivity2 = livePlayActivity;
                                o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                                httpUrl3 = null;
                                renderViewFactory3 = null;
                                z6 = true;
                                i3 = i2;
                            } else {
                                if (C0016.f9 <= 0) {
                                    C0017.m696();
                                    livePlayActivity2 = livePlayActivity;
                                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                                    obj2 = "ۧۦۨ";
                                    renderViewFactory3 = renderViewFactory;
                                    z6 = z;
                                    i3 = i2;
                                } else {
                                    livePlayActivity2 = livePlayActivity;
                                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                                    obj2 = "ۡۦۡ";
                                    renderViewFactory3 = renderViewFactory;
                                    z6 = z;
                                    i3 = i2;
                                }
                                httpUrl3 = httpUrl;
                                iM221 = C0015.m552(obj2);
                            }
                        } else if (C0013.f2 >= 0) {
                            C0014.m223();
                            livePlayActivity2 = livePlayActivity;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                            obj3 = "ۢۤۧ";
                            renderViewFactory3 = renderViewFactory;
                            z6 = z;
                            i3 = i2;
                            httpUrl3 = httpUrl;
                            iM221 = C0017.m657(obj3);
                        } else {
                            iM221 = (C0016.f9 * C0015.f6) ^ (-2066762);
                            livePlayActivity2 = livePlayActivity;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                            httpUrl3 = httpUrl;
                            renderViewFactory3 = renderViewFactory;
                            z6 = z;
                            i3 = i2;
                        }
                    } else if (C0014.f3 - (C0016.f9 - 8323) <= 0) {
                        C0014.f3 = 90;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        obj = "ۦۣۤ";
                        httpUrl3 = httpUrl;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) ^ 1753944;
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1754562:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM221 = C0017.m657("ۤۤۥ");
                    } else {
                        iM221 = (C0016.f9 / C0015.f6) + 1751617;
                    }
                    break;
                case 1754592:
                    iM221 = (C0014.f3 / C0013.f2) + 1746944;
                    break;
                case 1754595:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("时移结束播放设置", Integer.valueOf(i));
                    if (C0015.f6 + (C0013.f2 * 9362) >= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("۠ۡ");
                    } else {
                        iM221 = (C0016.f9 / C0015.f6) ^ 1754375;
                    }
                    break;
                case 1754625:
                    str11 = "ۨۥۨ";
                    iM221 = C0017.m657(str11);
                    break;
                case 1754627:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("超时换源", Integer.valueOf(i));
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 15;
                        iM221 = C0016.m643("ۣ۠ۡ");
                    } else {
                        str35 = "ۧۨۥ";
                        iM221 = C0016.m643(str35);
                    }
                    break;
                case 1754630:
                    if (C0013.f2 >= 0) {
                        C0013.f2 = 57;
                        iM221 = C0015.m552("ۧۧ۟");
                    } else {
                        str29 = "ۥۦۨ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1754631:
                    strM172 = str39;
                    iM221 = (C0014.f3 + C0017.f10) ^ 1750926;
                    break;
                case 1754632:
                    iM221 = C0014.m221("ۥۧۡ");
                    break;
                case 1754660:
                    iM221 = C0017.f10 <= 0 ? C0016.m643("ۤۢۨ") : (C0015.f6 + C0015.f6) ^ (-1754956);
                    break;
                case 1755341:
                    switch (i) {
                        case 1:
                            iM221 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                            break;
                        case 2:
                            if (C0017.m696() > 0) {
                            }
                            break;
                        case 3:
                            if (C0014.m223() > 0) {
                                iM221 = (C0013.f2 * C0015.f6) - 249029;
                            } else {
                                C0015.m553();
                                str14 = "ۡۧۡ";
                                dnsOverHttps = dnsOverHttps2;
                                dnsOverHttps2 = dnsOverHttps;
                                iM221 = C0014.m221(str14);
                            }
                            break;
                        case 4:
                            str11 = "ۨۥۨ";
                            iM221 = C0017.m657(str11);
                            break;
                        case 5:
                            if (C0013.f2 < 0) {
                                iM221 = C0014.m221("ۢ۟ۡ");
                            } else {
                                str25 = "ۦ۟ۧ";
                                iM221 = C0017.m657(str25);
                            }
                            break;
                        case 6:
                            if (C0016.f9 / (C0015.f6 ^ 5708) == 0) {
                                iM221 = C0013.m152("ۥ۠ۦ");
                            } else {
                                C0016.m649();
                                iM221 = C0014.m221("۠۟ۢ");
                            }
                            break;
                        default:
                            iM221 = (C0013.f2 / C0014.f3) + 1746725;
                            break;
                    }
                    break;
                case 1755374:
                    if (C0013.f2 % (C0016.f9 % (-6230)) >= 0) {
                        C0014.f3 = 29;
                        iM221 = C0016.m643("ۢۨۦ");
                    } else {
                        iM221 = (C0015.f6 % C0016.f9) + 1752886;
                    }
                    break;
                case 1755399:
                    iM221 = C0015.m552("ۣۣ۠");
                    break;
                case 1755402:
                    strM171 = str38;
                    if (C0013.f2 / (C0014.f3 % 8509) != 0) {
                        C0017.m696();
                        str30 = "ۦۤۥ";
                        str38 = strM171;
                        iM221 = C0014.m221(str30);
                    } else {
                        str38 = strM171;
                        iM221 = C0015.m552("ۣۤ");
                    }
                    break;
                case 1755403:
                    new O_0017(i, livePlayActivity2, "是否清除本地列表文件？").show();
                    str13 = "ۦ۟ۡ";
                    iM221 = C0014.m221(str13);
                    break;
                case 1755430:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۦۦ۠");
                    } else {
                        iM221 = (C0015.f6 / C0013.f2) ^ 1755497;
                    }
                    break;
                case 1755438:
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("RTSP通道", Integer.valueOf(i));
                    livePlayActivity2.f2970O_0003.release();
                    livePlayActivity2.f2970O_0003.start();
                    iM221 = (C0016.f9 / C0017.f10) + 1754632;
                    break;
                case 1755466:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, true, true);
                    if (C0013.f2 + (C0016.f9 / 1363) >= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۤۤۡ");
                    } else {
                        iM221 = (C0017.f10 % C0013.f2) + 1747805;
                    }
                    break;
                case 1755469:
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 1;
                        iM221 = C0016.m643("ۣۨ۠");
                    } else {
                        iM221 = (C0017.f10 * C0017.f10) + 1076649;
                    }
                    break;
                case 1755492:
                    if (C0015.f6 * (C0013.f2 / 1041) != 0) {
                        C0015.f6 = 32;
                        httpUrl5 = httpUrl4;
                        iM221 = C0013.m152("ۧۧۧ");
                    } else {
                        str2 = "۟ۦۨ";
                        httpUrl2 = httpUrl4;
                        httpUrl5 = httpUrl2;
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1755499:
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 87;
                        iM221 = C0016.m643("۠ۢ۠");
                    } else {
                        str18 = "ۢۥ۠";
                        iM221 = C0017.m657(str18);
                    }
                    break;
                case 1755523:
                    boolean z17 = p_0023.O_0018.O_0004().f1490O_0039;
                    String strM174 = "图标首字";
                    z10 = !((Boolean) Hawk.get(strM174, Boolean.valueOf(z17))).booleanValue();
                    p_0008.O_0001.O_0028(strM174, z10);
                    if ((C0017.f10 ^ (C0013.f2 / 5894)) <= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۣۢۨ");
                    } else {
                        iM221 = (C0013.f2 ^ C0015.f6) ^ 1756040;
                    }
                    break;
                case 1755531:
                    strM239 = "https://dns.google/dns-query";
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 21;
                        strM172 = strM239;
                        iM221 = C0016.m643("ۨ۠ۦ");
                    } else {
                        str9 = "۟ۨۢ";
                        strM627 = strM239;
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    }
                    break;
                case 1755554:
                    IjkMediaPlayer.toggleDotPort(z12);
                    iM221 = C0017.f10 - (C0015.f6 * (-5321)) >= 0 ? C0014.m221("ۢۡ۟") : (C0015.f6 ^ C0017.f10) + 1754584;
                    break;
                case 1755555:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O_0001(i, true, true);
                    if (C0014.f3 / (C0017.f10 * 6054) != 0) {
                        C0015.f6 = 97;
                        iM221 = C0014.m221("ۣۢۢ");
                    } else {
                        iM221 = (C0013.f2 | C0014.f3) + 1750249;
                    }
                    break;
                case 1755558:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 30;
                        iM221 = C0013.m152("ۡۧ۠");
                    } else {
                        str24 = "ۨۥ۠";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1755615:
                    O_0022();
                    iM221 = C0016.f9 + (C0017.f10 + 1592) <= 0 ? C0016.m643("ۣۣۤ") : C0015.m552("ۤۢ۠");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public final void O_0008() {
        O_0041 o_0041;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        CustomRecyclerView customRecyclerView;
        String str5;
        ArrayList arrayList;
        String str6;
        O_0041 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = null;
        CustomRecyclerView customRecyclerView2 = null;
        ArrayList arrayList2 = null;
        int i2 = 0;
        int iM152 = C0013.m152("ۧۦۧ");
        int i3 = 0;
        while (true) {
            switch (iM152) {
                case 56382:
                    if (!arrayList2.isEmpty()) {
                        iM152 = C0017.m657("ۢۨ۟");
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 56452:
                    if (i3 < arrayList2.size()) {
                        if (C0016.f9 - (C0017.f10 % (-3200)) >= 0) {
                            C0016.m649();
                            iM152 = C0013.m152("۟۟ۤ");
                        } else {
                            iM152 = (C0017.f10 ^ C0016.f9) ^ 1748006;
                        }
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 56507:
                    if (customRecyclerView2 != null) {
                        if (C0015.f6 * C0015.f6 * (-199) >= 0) {
                            C0015.m553();
                            iM152 = C0017.m657("ۢۨ۟");
                        } else {
                            iM152 = (C0017.f10 % C0013.f2) + 1750630;
                        }
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 1746692:
                    if (C0014.m223() <= 0) {
                        str4 = "ۣۤ۟";
                        customRecyclerView = customRecyclerView2;
                        customRecyclerView2 = customRecyclerView;
                        iM152 = C0015.m552(str4);
                    } else {
                        iM152 = (C0017.f10 ^ C0017.f10) + 1748613;
                    }
                    break;
                case 1746718:
                    customRecyclerView2.O_0006(i3);
                    if (C0017.f10 + (C0015.f6 / (-2254)) <= 0) {
                        C0014.m223();
                        iM152 = C0013.m152("ۨۤۥ");
                    } else {
                        iM152 = C0014.m221("ۧۥۨ");
                    }
                    break;
                case 1746757:
                    this.f3296O_0022 = new O_0041(this.f3279O_0001);
                    str2 = "ۡۤۨ";
                    iM152 = C0015.m552(str2);
                    break;
                case 1746820:
                    str3 = "۟۟ۤ";
                    i3 = i2;
                    iM152 = C0015.m552(str3);
                    break;
                case 1746940:
                    o_0041 = this.f3296O_0022;
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o_0041;
                        iM152 = C0016.m643("۟ۧۨ");
                    } else {
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o_0041;
                        iM152 = C0013.m152("ۤ۟ۨ");
                    }
                    break;
                case 1746944:
                    if ((C0017.f10 ^ (C0014.f3 | (-7934))) >= 0) {
                        C0014.m223();
                        str5 = "ۢۨۨ";
                        arrayList = arrayList2;
                        arrayList2 = arrayList;
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0013.f2 | C0017.f10) + 1747847;
                    }
                    break;
                case 1746971:
                case 1748613:
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۦۧ۟");
                    } else {
                        iM152 = (C0013.f2 / C0016.f9) ^ 56452;
                    }
                    break;
                case 1747653:
                    iM152 = C0017.f10 + C0017.f10 + 1746134;
                    break;
                case 1747710:
                    customRecyclerView = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3164O_0010;
                    str4 = "ۦۡ";
                    customRecyclerView2 = customRecyclerView;
                    iM152 = C0015.m552(str4);
                    break;
                case 1747776:
                case 1749663:
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 1748649:
                    if (!((AddressItem) arrayList2.get(i3)).isSelected()) {
                        if (C0016.f9 + (C0014.f3 * (-4286)) >= 0) {
                            C0016.f9 = 10;
                            iM152 = C0013.m152("ۢۥۦ");
                        } else {
                            iM152 = (C0016.f9 + C0017.f10) ^ 1749584;
                        }
                    } else if (C0017.f10 > 0) {
                        str3 = "۟۠۟";
                        iM152 = C0015.m552(str3);
                    } else {
                        i = i2;
                        str6 = "ۣ۟ۨ";
                        i2 = i;
                        iM152 = C0017.m657(str6);
                    }
                    break;
                case 1748773:
                    this.f3296O_0022.show();
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM152 = C0017.m657("۠ۡ۟");
                    } else {
                        str6 = "۟ۧۤ";
                        iM152 = C0017.m657(str6);
                    }
                    break;
                case 1749668:
                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3157O_0001.setText("");
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        iM152 = C0014.m221("ۣۣۧ");
                    } else {
                        iM152 = (C0014.f3 % C0014.f3) ^ 1755497;
                    }
                    break;
                case 1749849:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        iM152 = C0015.m552("۟ۨۤ");
                    } else {
                        iM152 = (C0017.f10 | C0013.f2) ^ (-1753815);
                    }
                    break;
                case 1750663:
                    arrayList = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3160O_0006;
                    str5 = "ۢ۠";
                    arrayList2 = arrayList;
                    iM152 = C0013.m152(str5);
                    break;
                case 1750719:
                    i = i3 + 1;
                    if (C0014.m223() > 0) {
                        str6 = "ۣ۟ۨ";
                        i2 = i;
                        iM152 = C0017.m657(str6);
                    } else {
                        str = "ۢۢۤ";
                        i2 = i;
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1750783:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        str3 = "ۣۧ۟";
                        iM152 = C0015.m552(str3);
                    } else {
                        iM152 = C0014.m221("ۧۦۧ");
                    }
                    break;
                case 1751501:
                    if (o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O_0008.f3026O_0091 != 1) {
                        if ((C0016.f9 ^ (C0017.f10 % (-4141))) <= 0) {
                            C0015.f6 = 72;
                            iM152 = C0013.m152("۟ۡۧ");
                        } else {
                            iM152 = (C0016.f9 | C0017.f10) + 1748709;
                        }
                    } else if ((C0017.f10 ^ (C0014.f3 | (-7934))) >= 0) {
                        C0014.m223();
                        str5 = "ۢۨۨ";
                        arrayList = arrayList2;
                        arrayList2 = arrayList;
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0013.f2 | C0017.f10) + 1747847;
                    }
                    break;
                case 1751616:
                    if (C0016.f9 + (C0014.f3 * (-4286)) >= 0) {
                        C0016.f9 = 10;
                        iM152 = C0013.m152("ۢۥۦ");
                    } else {
                        iM152 = (C0016.f9 + C0017.f10) ^ 1749584;
                    }
                    break;
                case 1753694:
                    if (C0014.f3 <= 0) {
                        iM152 = C0014.m221("۠۟ۤ");
                        i3 = 0;
                    } else {
                        str = "ۤۨ";
                        i = i2;
                        i3 = 0;
                        i2 = i;
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1754570:
                    customRecyclerView2.setSelection(i3);
                    if ((C0017.f10 ^ (C0014.f3 | (-4656))) >= 0) {
                        C0015.m553();
                        o_0041 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o_0041;
                        iM152 = C0013.m152("ۤ۟ۨ");
                    } else {
                        iM152 = (C0016.f9 - C0013.f2) + 1746817;
                    }
                    break;
                case 1754600:
                    if (this.f3296O_0022 == null) {
                        if (C0017.m696() <= 0) {
                            C0014.m223();
                            iM152 = C0015.m552("ۣۣ۠");
                        } else {
                            iM152 = C0013.m152("۟ۡۧ");
                        }
                    } else if ((C0015.f6 ^ (C0014.f3 / (-7518))) >= 0) {
                        C0016.f9 = 33;
                        str2 = "ۧۤۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0013.f2 / C0013.f2) + 1748772;
                    }
                    break;
                case 1755402:
                    break;
                case 1755497:
                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3158O_0002.setText("");
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 86;
                        iM152 = C0015.m552("ۢۢ۟");
                    } else {
                        iM152 = (C0017.f10 * C0013.f2) + 2071184;
                    }
                    break;
                case 1755590:
                    if ((C0015.f6 ^ (C0014.f3 / (-7518))) >= 0) {
                        C0016.f9 = 33;
                        str2 = "ۧۤۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0013.f2 / C0013.f2) + 1748772;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ca  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0026. Please report as an issue. */
    public final void O_0010() {
        TextView textView;
        StringBuilder sb;
        TextView textView2;
        String str;
        String str2;
        String strM239;
        String str3;
        WifiInfo connectionInfo;
        String str4;
        String ssid;
        TextView textView3;
        Object obj;
        String str5;
        String str6;
        String str7;
        String str8;
        String strO_0006;
        LivePlayActivity livePlayActivity = null;
        TextView textView4 = null;
        TextView textView5 = null;
        StringBuilder sb2 = null;
        StringBuilder sb3 = null;
        TextView textView6 = null;
        TextView textView7 = null;
        String str9 = null;
        WifiInfo wifiInfo = null;
        String str10 = null;
        String str11 = null;
        String strM627 = null;
        TextView textView8 = null;
        TextView textView9 = null;
        StringBuilder sb4 = null;
        int iM657 = C0017.m657("ۢۦۢ");
        String str12 = null;
        StringBuilder sb5 = null;
        O_0001 o_0001 = null;
        TextView textView10 = null;
        while (true) {
            switch (iM657) {
                case 56417:
                    strO_0006 = p_0008.O_0001.O_0006(1, 1, str10);
                    if (C0015.f6 / (C0014.f3 + 8870) != 0) {
                        C0016.m649();
                        strM627 = strO_0006;
                        iM657 = C0013.m152("ۥۣ۠");
                    } else {
                        str8 = "ۥۣۢ";
                        strM627 = strO_0006;
                        iM657 = C0013.m152(str8);
                    }
                    break;
                case 56574:
                    TextView textView11 = (TextView) o_0001.findViewById(R.id.about_Models);
                    StringBuilder sb6 = new StringBuilder("设备型号:  ");
                    sb6.append(Build.MODEL);
                    if ((C0017.f10 | (C0016.f9 - 4636)) >= 0) {
                        sb2 = sb6;
                        textView5 = textView11;
                        iM657 = C0017.m657("ۢ۠ۥ");
                    } else {
                        sb2 = sb6;
                        textView5 = textView11;
                        iM657 = (C0017.f10 / C0013.f2) + 1754501;
                    }
                    break;
                case 1747679:
                case 1749788:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        str6 = "ۦۡۨ";
                        iM657 = C0016.m643(str6);
                    } else {
                        iM657 = (C0014.f3 - C0017.f10) + 1749926;
                    }
                    break;
                case 1747688:
                    TextView textView12 = (TextView) o_0001.findViewById(R.id.about_Network_name);
                    StringBuilder sb7 = new StringBuilder("网络名称:  ");
                    String strO_0009 = O_0001.O_0009(livePlayActivity);
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        sb5 = sb7;
                        textView7 = textView12;
                        str9 = strO_0009;
                        iM657 = C0017.m657("ۢۢۤ");
                    } else {
                        sb5 = sb7;
                        textView7 = textView12;
                        str9 = strO_0009;
                        iM657 = (C0017.f10 - C0015.f6) ^ 1754966;
                    }
                    break;
                case 1747717:
                    str3 = "۠ۦۡ";
                    strM627 = str11;
                    iM657 = C0013.m152(str3);
                    break;
                case 1747745:
                    break;
                case 1747778:
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) livePlayActivity.getSystemService("connectivity")).getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        if (C0016.m649() >= 0) {
                            C0014.m223();
                            iM657 = C0016.m643("ۣۥۢ");
                        } else {
                            iM657 = (C0016.f9 ^ C0017.f10) ^ 1753225;
                        }
                    } else if (C0013.f2 - (C0017.f10 | 1016) >= 0) {
                        C0017.m696();
                        iM657 = C0013.m152("۠ۦۡ");
                    } else {
                        iM657 = C0015.m552("ۣۧ۠");
                    }
                    break;
                case 1747780:
                    ((TextView) o_0001.findViewById(R.id.about_Network_type)).setText("网络类型:  ".concat(O_0001.O_0009(livePlayActivity)));
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        iM657 = C0016.m643("ۦۥۥ");
                    } else {
                        iM657 = C0013.m152("۠۠ۨ");
                    }
                    break;
                case 1747808:
                    if (!str10.startsWith(str12)) {
                        str7 = strM627;
                        if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                            C0016.f9 = 54;
                            str8 = "ۤۡ";
                            strO_0006 = str7;
                            strM627 = strO_0006;
                            iM657 = C0013.m152(str8);
                        } else {
                            strM627 = str7;
                            iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                        }
                    } else if (str10.endsWith(str12)) {
                        strM627 = str10;
                        iM657 = (C0016.f9 / C0013.f2) + 56418;
                    } else {
                        str7 = str10;
                        if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                            C0016.f9 = 54;
                            str8 = "ۤۡ";
                            strO_0006 = str7;
                            strM627 = strO_0006;
                            iM657 = C0013.m152(str8);
                        } else {
                            strM627 = str7;
                            iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                        }
                    }
                    break;
                case 1747867:
                    sb5.append(strM627);
                    textView7.setText(sb5.toString());
                    textView2 = (TextView) o_0001.findViewById(R.id.about_Network_status);
                    if (C0017.f10 > 0) {
                        str2 = "ۣ۠ۥ";
                        textView8 = textView2;
                        strM239 = str11;
                        str11 = strM239;
                        iM657 = C0014.m221(str2);
                    } else {
                        str = "ۨۤۢ";
                        textView8 = textView2;
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747874:
                case 1748888:
                case 1750816:
                    str7 = strM627;
                    if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                        C0016.f9 = 54;
                        str8 = "ۤۡ";
                        strO_0006 = str7;
                        strM627 = strO_0006;
                        iM657 = C0013.m152(str8);
                    } else {
                        strM627 = str7;
                        iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                    }
                    break;
                case 1748835:
                    strM239 = "MOBILE";
                    str2 = "۠ۡۦ";
                    str11 = strM239;
                    iM657 = C0014.m221(str2);
                    break;
                case 1748894:
                    connectionInfo = wifiInfo;
                    ssid = str10;
                    if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                        wifiInfo = connectionInfo;
                        str10 = ssid;
                        iM657 = C0014.m221("ۢۧ۠");
                    } else {
                        wifiInfo = connectionInfo;
                        str10 = ssid;
                        iM657 = (C0016.f9 | C0015.f6) + 1753095;
                    }
                    break;
                case 1749607:
                    ssid = wifiInfo.getSSID();
                    if (ssid == null || ssid.isEmpty()) {
                        connectionInfo = wifiInfo;
                        if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = C0014.m221("ۢۧ۠");
                        } else {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = (C0016.f9 | C0015.f6) + 1753095;
                        }
                    } else {
                        textView3 = textView6;
                        obj = "ۥۧۦ";
                        str5 = ssid;
                        textView6 = textView3;
                        str10 = str5;
                        iM657 = C0014.m221(obj);
                    }
                    break;
                case 1749668:
                    textView = (TextView) o_0001.findViewById(R.id.about_IP_address);
                    sb = new StringBuilder("IP    地址:  ");
                    sb.append(p_0042.O_0005.O_0007(livePlayActivity));
                    if ((C0015.f6 ^ (C0015.f6 ^ 9953)) <= 0) {
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0014.m221("ۥۣۢ");
                    } else {
                        str3 = "ۨۧۡ";
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0013.m152(str3);
                    }
                    break;
                case 1749790:
                    LivePlayActivity livePlayActivity2 = this.f3279O_0001;
                    O_0001 o_00012 = new O_0001(livePlayActivity2);
                    o_00012.setContentView(R.layout.dialog_system_information);
                    if (C0013.f2 % (C0017.f10 ^ 3996) >= 0) {
                        o_0001 = o_00012;
                        livePlayActivity = livePlayActivity2;
                        iM657 = C0016.m643("ۡۨ۟");
                    } else {
                        o_0001 = o_00012;
                        livePlayActivity = livePlayActivity2;
                        iM657 = (C0017.f10 / C0013.f2) ^ (-1752588);
                    }
                    break;
                case 1750562:
                    str = "ۣۨۥ";
                    textView2 = textView8;
                    textView8 = textView2;
                    iM657 = C0017.m657(str);
                    break;
                case 1750780:
                    textView8.setText("网络状态:  正常");
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        iM657 = C0015.m552("ۥۡۡ");
                    } else {
                        iM657 = (C0013.f2 * C0016.f9) + 1926633;
                    }
                    break;
                case 1751494:
                    if (C0013.f2 / (C0013.f2 % 8491) <= 0) {
                        C0016.f9 = 76;
                        iM657 = C0016.m643("ۨۡۦ");
                    } else {
                        iM657 = (C0014.f3 - C0013.f2) + 1748833;
                    }
                    break;
                case 1752485:
                    if (C0017.f10 > 0) {
                        str6 = "۠۠۟";
                        iM657 = C0016.m643(str6);
                    } else {
                        str4 = "ۣ۠ۥ";
                        iM657 = C0016.m643(str4);
                    }
                    break;
                case 1752517:
                    sb3.append(Build.VERSION.SDK_INT);
                    textView10.setText(sb3.toString());
                    textView3 = (TextView) o_0001.findViewById(R.id.about_System_version);
                    if (C0017.f10 - (C0016.f9 % (-9954)) <= 0) {
                        C0013.f2 = 92;
                        obj = "ۤ۟ۡ";
                        str5 = str10;
                        textView6 = textView3;
                        str10 = str5;
                        iM657 = C0014.m221(obj);
                    } else {
                        textView6 = textView3;
                        iM657 = (C0013.f2 ^ C0017.f10) + 1756192;
                    }
                    break;
                case 1752578:
                    strM627 = "WiFi";
                    if (C0015.f6 + (C0013.f2 / (-7496)) >= 0) {
                        C0013.f2 = 90;
                        textView = textView9;
                        sb = sb4;
                        str3 = "ۨۧۡ";
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0013.m152(str3);
                    } else {
                        iM657 = C0017.m657("ۣ۠۟");
                    }
                    break;
                case 1752580:
                    iM657 = (C0017.f10 + C0016.f9) ^ 1748813;
                    break;
                case 1752586:
                    o_0001.setCanceledOnTouchOutside(true);
                    ((TextView) o_0001.findViewById(R.id.about_title)).setText("设备信息");
                    TextView textView13 = (TextView) o_0001.findViewById(R.id.about_Brand);
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 33;
                        textView4 = textView13;
                        iM657 = C0013.m152("ۨۦ");
                    } else {
                        textView4 = textView13;
                        iM657 = C0017.m657("ۨ۠ۥ");
                    }
                    break;
                case 1752708:
                    if (str10.equals("<unknown ssid>")) {
                        connectionInfo = wifiInfo;
                        ssid = str10;
                        if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = C0014.m221("ۢۧ۠");
                        } else {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = (C0016.f9 | C0015.f6) + 1753095;
                        }
                    } else {
                        String strM2310 = C0014.m239(f8short, 1829, 1, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO);
                        if (C0013.f2 + (C0017.f10 % (-3546)) <= 0) {
                            str12 = strM2310;
                            strM627 = str10;
                            iM657 = C0017.m657("ۨۤ۟");
                        } else {
                            str12 = strM2310;
                            strM627 = str10;
                            iM657 = (C0016.f9 | C0014.f3) + 1746853;
                        }
                    }
                    break;
                case 1753450:
                    if ("无线网络".equals(str9)) {
                        connectionInfo = ((WifiManager) livePlayActivity.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
                        if (connectionInfo == null) {
                            ssid = str10;
                            if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                                wifiInfo = connectionInfo;
                                str10 = ssid;
                                iM657 = C0014.m221("ۢۧ۠");
                            } else {
                                wifiInfo = connectionInfo;
                                str10 = ssid;
                                iM657 = (C0016.f9 | C0015.f6) + 1753095;
                            }
                        } else if (C0016.m649() >= 0) {
                            C0014.m223();
                            wifiInfo = connectionInfo;
                            iM657 = C0017.m657("ۡۦۨ");
                        } else {
                            str4 = "ۢ۠ۥ";
                            wifiInfo = connectionInfo;
                            iM657 = C0016.m643(str4);
                        }
                    } else {
                        if ((C0014.f3 ^ (C0015.f6 * (-8366))) <= 0) {
                            C0017.f10 = 81;
                            str2 = "ۣ۠۠";
                            strM239 = str11;
                        } else {
                            str2 = "ۡۦۨ";
                            strM239 = str11;
                        }
                        str11 = strM239;
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1753606:
                    textView8.setText("网络状态:  无网络");
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 45;
                        iM657 = C0014.m221("ۣۧۡ");
                    } else {
                        iM657 = (C0015.f6 + C0013.f2) ^ (-1750581);
                    }
                    break;
                case 1754499:
                    textView5.setText(sb2.toString());
                    TextView textView14 = (TextView) o_0001.findViewById(R.id.about_SDK_version);
                    StringBuilder sb8 = new StringBuilder("SDK版本:  ");
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 45;
                        textView10 = textView14;
                        sb3 = sb8;
                        iM657 = C0015.m552("ۣۧ۟");
                    } else {
                        textView10 = textView14;
                        sb3 = sb8;
                        iM657 = C0017.m657("ۥۡۡ");
                    }
                    break;
                case 1754501:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM657 = C0016.m643("ۣۥۢ");
                    } else {
                        iM657 = (C0016.f9 ^ C0017.f10) ^ 1753225;
                    }
                    break;
                case 1755373:
                    textView4.setText("设备品牌:  " + Build.BRAND);
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM657 = C0017.m657("ۣ۠ۢ");
                    } else {
                        iM657 = (C0014.f3 | C0015.f6) + 56835;
                    }
                    break;
                case 1755491:
                    textView6.setText("安卓版本:  " + Build.VERSION.RELEASE);
                    if (C0013.f2 - (C0016.f9 ^ 793) >= 0) {
                        C0013.f2 = 54;
                        iM657 = C0013.m152("۠۠ۨ");
                    } else {
                        iM657 = (C0016.f9 * C0016.f9) + 1552416;
                    }
                    break;
                case 1755494:
                    if ((C0014.f3 ^ (C0015.f6 * (-8366))) <= 0) {
                        C0017.f10 = 81;
                        str2 = "ۣ۠۠";
                        strM239 = str11;
                    } else {
                        str2 = "ۡۦۨ";
                        strM239 = str11;
                    }
                    str11 = strM239;
                    iM657 = C0014.m221(str2);
                    break;
                case 1755586:
                    textView9.setText(sb4.toString());
                    o_0001.show();
                    if (C0015.f6 % (C0016.f9 + 1994) >= 0) {
                        C0013.f2 = 66;
                        iM657 = C0015.m552("ۡۨۥ");
                    } else {
                        iM657 = C0017.m657("ۣ۠ۢ");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public final void O_0007() {
        ArrayList arrayList;
        String str;
        String str2;
        O_0031 o_0031;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int iM657 = C0017.m657("ۡ۠ۤ");
        Iterator it = null;
        ArrayList arrayList2 = null;
        O_0031 o_00312 = null;
        while (true) {
            switch (iM657) {
                case 56382:
                    iM657 = (C0016.f9 % C0017.f10) + 1750374;
                    break;
                case 56415:
                    arrayList2.addAll(((p_0033.O_0006) it.next()).f910O_0002);
                    if (C0014.f3 * (C0013.f2 | (-3564)) < 0) {
                        str5 = "ۤۢ";
                        iM657 = C0015.m552(str5);
                    } else {
                        C0016.m649();
                        str3 = "ۣۧۡ";
                        iM657 = C0014.m221(str3);
                    }
                    break;
                case 56420:
                    break;
                case 56446:
                    if (C0013.f2 * (C0016.f9 ^ (-1878)) <= 0) {
                        C0016.m649();
                        o_0031 = o_00312;
                        str7 = "ۦ۠ۤ";
                        o_00312 = o_0031;
                        iM657 = C0017.m657(str7);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) + 1754439;
                    }
                    break;
                case 1746755:
                    o_00312.f3128O_0001.setText("");
                    if (C0016.f9 <= 0) {
                        iM657 = C0015.m552("ۦۣۤ");
                    } else {
                        str3 = "۟ۨۡ";
                        iM657 = C0014.m221(str3);
                    }
                    break;
                case 1746968:
                    o_00312.f3129O_0002.setText("");
                    if ((C0016.f9 ^ (C0013.f2 % (-5121))) < 0) {
                        str6 = "ۣۧ";
                        iM657 = C0015.m552(str6);
                    } else {
                        C0016.f9 = 8;
                        str = "ۣۨۥ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747680:
                    if (!it.hasNext()) {
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 35;
                            str4 = "ۤ۟";
                            iM657 = C0017.m657(str4);
                        } else {
                            iM657 = (C0014.f3 % C0013.f2) + 1748631;
                        }
                    } else if (C0013.f2 < 0) {
                        str = "ۣۢ";
                        iM657 = C0017.m657(str);
                    } else {
                        C0017.f10 = 91;
                        str5 = "ۡ۠ۤ";
                        iM657 = C0015.m552(str5);
                    }
                    break;
                case 1748645:
                    if (this.f3301O_0025 != null) {
                        iM657 = (C0016.f9 % C0017.f10) + 1750374;
                    } else if (C0017.f10 - (C0016.f9 + 873) >= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۧۡۡ");
                    } else {
                        str2 = "ۣ۟ۤ";
                        arrayList = arrayList2;
                        iM657 = C0013.m152(str2);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1748800:
                    this.f3301O_0025.show();
                    str4 = "ۣ۠۠";
                    iM657 = C0017.m657(str4);
                    break;
                case 1749670:
                    arrayList2.clear();
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 0;
                        iM657 = C0017.m657("ۡۥۤ");
                    } else {
                        str7 = "ۥۣۤ";
                        iM657 = C0017.m657(str7);
                    }
                    break;
                case 1750536:
                    this.f3301O_0025 = new O_0031(this.f3279O_0001);
                    if (C0015.f6 >= 0) {
                        iM657 = C0017.m657("ۣۨ۠");
                    } else {
                        str4 = "ۣۨۥ";
                        iM657 = C0017.m657(str4);
                    }
                    break;
                case 1750563:
                    o_0031 = this.f3301O_0025;
                    str7 = "ۦ۠ۤ";
                    o_00312 = o_0031;
                    iM657 = C0017.m657(str7);
                    break;
                case 1750811:
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 35;
                        str4 = "ۤ۟";
                        iM657 = C0017.m657(str4);
                    } else {
                        iM657 = (C0014.f3 % C0013.f2) + 1748631;
                    }
                    break;
                case 1750816:
                    arrayList = this.f3301O_0025.f3130O_0003.f1127O_0006;
                    if (C0015.f6 < 0) {
                        str = "ۢۢۦ";
                        arrayList2 = arrayList;
                        iM657 = C0017.m657(str);
                    } else {
                        C0015.f6 = 59;
                        str2 = "ۣۧ";
                        iM657 = C0013.m152(str2);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1751780:
                    if (C0015.f6 / (C0013.f2 - 556) != 0) {
                        C0017.m696();
                        str6 = "ۨۦۤ";
                    } else {
                        str6 = "ۡ۠ۤ";
                    }
                    iM657 = C0015.m552(str6);
                    break;
                case 1752582:
                    Iterator it2 = p_0051.O_0001.O_0002().f880O_0001.iterator();
                    if (C0013.f2 * (C0016.f9 - 4279) <= 0) {
                        iM657 = C0016.m643("ۣ۠۠");
                        it = it2;
                    } else {
                        iM657 = (C0016.f9 / C0016.f9) + 1747679;
                        it = it2;
                    }
                    break;
                case 1753450:
                    if (o_00312.f3132O_0005.f3026O_0091 != 4) {
                        iM657 = C0017.f10 * (C0017.f10 / TbsListener.ErrorCode.APK_VERSION_ERROR) <= 0 ? C0014.m221("ۥۣۤ") : (C0016.f9 - C0016.f9) + 1746755;
                    } else if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("ۨۡۦ");
                    } else {
                        iM657 = (C0016.f9 | C0015.f6) + 56937;
                    }
                    break;
                case 1753573:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("ۨۡۦ");
                    } else {
                        iM657 = (C0016.f9 | C0015.f6) + 56937;
                    }
                    break;
                case 1754439:
                case 1754501:
                    iM657 = (C0015.f6 * C0016.f9) + 2090230;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    public final void O_0012() {
        String str;
        ArrayList arrayList;
        O_0043 o_0043;
        String str2;
        String str3;
        String str4;
        int iIndexOf = 0;
        int iM643 = C0016.m643("ۣ۠۠");
        CustomRecyclerView customRecyclerView = null;
        ArrayList arrayList2 = null;
        O_0043 o_00432 = null;
        while (true) {
            switch (iM643) {
                case 56576:
                    iIndexOf = arrayList2.indexOf(p_0023.O_0018.O_0009());
                    if (C0013.f2 - (C0016.f9 + 2526) < 0) {
                        str3 = "ۣۨ۠";
                        iM643 = C0015.m552(str3);
                    } else {
                        C0016.f9 = 74;
                        o_0043 = o_00432;
                        iM643 = C0017.m657("ۥ۟ۥ");
                        o_00432 = o_0043;
                    }
                    break;
                case 1746787:
                    p_0023.O_0018.O_0004().getClass();
                    iM643 = C0017.f10 <= 0 ? C0015.m552("ۣ۠۠") : (C0015.f6 - C0015.f6) + 56576;
                    break;
                case 1746878:
                    if (arrayList2.isEmpty()) {
                        iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    } else if (C0013.f2 - (C0015.f6 / 7081) >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠ۥ۠");
                    } else {
                        iM643 = (C0017.f10 ^ C0014.f3) + 1746525;
                    }
                    break;
                case 1746943:
                    o_00432.f3169O_0001.setText("");
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM643 = C0016.m643("ۦۡ۠");
                    } else {
                        iM643 = C0015.m552("ۨۥۥ");
                    }
                    break;
                case 1747773:
                    if (this.f3300O_0020 == null) {
                        if (C0015.m553() >= 0) {
                            C0017.f10 = 24;
                            iM643 = C0016.m643("ۦ۟ۦ");
                        } else {
                            iM643 = (C0017.f10 | C0015.f6) + 1748705;
                        }
                    } else if (C0017.f10 * (C0015.f6 ^ 1620) >= 0) {
                        C0013.m114();
                        str3 = "ۡۢۢ";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = C0015.m552("ۢۢۨ");
                    }
                    break;
                case 1747835:
                    o_0043 = this.f3300O_0020;
                    if (C0014.f3 / (C0017.f10 ^ (-8672)) != 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۨۥۥ");
                        o_00432 = o_0043;
                    } else {
                        iM643 = C0017.m657("ۥ۟ۥ");
                        o_00432 = o_0043;
                    }
                    break;
                case 1748702:
                    this.f3300O_0020 = new O_0043(this.f3279O_0001);
                    iM643 = C0014.f3 + (C0017.f10 / 1019) <= 0 ? C0015.m552("ۢۡۧ") : (C0016.f9 / C0015.f6) + 1749672;
                    break;
                case 1748737:
                    iM643 = (C0013.f2 | C0013.f2) ^ (-1754091);
                    break;
                case 1749640:
                    iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    break;
                case 1749672:
                    this.f3300O_0020.show();
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("ۤۥۡ");
                    } else {
                        str4 = "۠ۥ۠";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1749850:
                    if (customRecyclerView == null) {
                        iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    } else if (C0015.f6 % (C0017.f10 ^ (-4859)) >= 0) {
                        C0015.m553();
                        iM643 = C0016.m643("ۦۨۥ");
                    } else {
                        str = "ۦۡ۠";
                        arrayList = arrayList2;
                        iM643 = C0017.m657(str);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1751525:
                    customRecyclerView.setSelection(iIndexOf);
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                        str4 = "۟ۧۧ";
                        iM643 = C0017.m657(str4);
                    } else {
                        iM643 = (C0015.f6 / C0014.f3) + 1755558;
                    }
                    break;
                case 1751680:
                    if (C0017.f10 * (C0015.f6 ^ 1620) >= 0) {
                        C0013.m114();
                        str3 = "ۡۢۢ";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = C0015.m552("ۢۢۨ");
                    }
                    break;
                case 1752459:
                    if (o_00432.f3174O_0009.f3026O_0091 == 3) {
                        iM643 = (C0013.f2 | C0013.f2) ^ (-1754091);
                    } else if ((C0014.f3 ^ (C0016.f9 | 2810)) > 0) {
                        str3 = "۟ۧۧ";
                        iM643 = C0015.m552(str3);
                    } else {
                        C0014.m223();
                        str2 = "ۤ۠ۡ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1753421:
                    if (C0014.f3 - (C0017.f10 % (-4401)) >= 0) {
                        C0014.f3 = 57;
                        str = "ۧ۟ۡ";
                        arrayList = arrayList2;
                    } else {
                        str = "ۣ۠۠";
                        arrayList = arrayList2;
                    }
                    iM643 = C0017.m657(str);
                    arrayList2 = arrayList;
                    break;
                case 1753477:
                    arrayList = o_00432.f3172O_0006;
                    str = "۟ۥۤ";
                    iM643 = C0017.m657(str);
                    arrayList2 = arrayList;
                    break;
                case 1753699:
                    CustomRecyclerView customRecyclerView2 = o_00432.f3173O_0005;
                    iM643 = (C0013.f2 / C0014.f3) + 1749850;
                    customRecyclerView = customRecyclerView2;
                    break;
                case 1755371:
                    customRecyclerView.O_0006(iIndexOf);
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 6;
                        iM643 = C0015.m552("ۡۢ۟");
                    } else {
                        str2 = "ۤ۠ۡ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1755528:
                    o_00432.f3170O_0002.setText("");
                    if (C0016.f9 + (C0013.f2 ^ 271) <= 0) {
                        iM643 = C0014.m221("۟ۢۦ");
                    } else {
                        str2 = "ۦۨۥ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1755557:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0038. Please report as an issue. */
    public final void O_0014() {
        int i;
        CustomRecyclerView customRecyclerView;
        int iIntValue;
        O_0026 o_0026;
        LivePlayActivity livePlayActivity;
        String str;
        IndicatorSeekBar indicatorSeekBar;
        TextView textView;
        IndicatorSeekBar indicatorSeekBar2;
        int iIntValue2;
        String str2;
        float f;
        float f2;
        O_0026 o_00262;
        String str3;
        int i2;
        int iO_0008;
        String str4;
        IndicatorSeekBar indicatorSeekBar3;
        TextView textView2;
        String str5;
        O_0105 o_0105;
        StringBuilder sb;
        String str6;
        String str7;
        int i3 = 0;
        LivePlayActivity livePlayActivity2 = null;
        O_0026 o_00263 = null;
        IndicatorSeekBar indicatorSeekBar4 = null;
        TextView textView3 = null;
        IndicatorSeekBar indicatorSeekBar5 = null;
        TextView textView4 = null;
        IndicatorSeekBar indicatorSeekBar6 = null;
        TextView textView5 = null;
        O_0105 o_01052 = null;
        CustomRecyclerView customRecyclerView2 = null;
        p_0037.O_0003 o_0003 = null;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        int iIntValue3 = 0;
        StringBuilder sb2 = null;
        int iIntValue4 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int iM552 = C0015.m552("ۣ۟ۡ");
        LinearLayout linearLayout = null;
        CustomRecyclerView customRecyclerView3 = null;
        TextView textView6 = null;
        TextView textView7 = null;
        TextView textView8 = null;
        while (true) {
            switch (iM552) {
                case 56386:
                    if (f3278O_0041 == 0) {
                        i8 = i3;
                        if (C0015.f6 + (C0013.f2 * (-2682)) <= 0) {
                            C0015.m553();
                            o_00262 = o_00263;
                            str3 = "۠ۧ";
                            i2 = i3;
                            o_00263 = o_00262;
                            i3 = i2;
                            iM552 = C0016.m643(str3);
                        } else {
                            iM552 = C0016.f9 + C0013.f2 + 1752596;
                        }
                    } else if (O_0015.f3051O_0063 != 4) {
                        i = i3;
                        if (C0016.f9 + (C0017.f10 % 964) <= 0) {
                            iM552 = C0014.m221("ۧۢۥ");
                            i8 = i;
                        } else {
                            iM552 = (C0017.f10 / C0014.f3) ^ 1753579;
                            i8 = i;
                        }
                    } else {
                        str6 = "ۦۦۧ";
                        i8 = i3;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1746813:
                    livePlayActivity = this.f3279O_0001;
                    O_0026 o_00264 = new O_0026(livePlayActivity);
                    o_00264.setContentView(R.layout.dialog_interface_setting);
                    if (C0016.f9 / (C0014.f3 * (-451)) == 0) {
                        o_00262 = o_00264;
                        livePlayActivity2 = livePlayActivity;
                        str3 = "ۣۦ۟";
                        i2 = 0;
                        o_00263 = o_00262;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        C0017.f10 = 1;
                        o_0026 = o_00264;
                        i3 = 0;
                        str2 = "ۦۡ۠";
                        o_00263 = o_0026;
                        livePlayActivity2 = livePlayActivity;
                        f = f4;
                        f2 = f3;
                        iM552 = C0016.m643(str2);
                        f4 = f;
                        f3 = f2;
                    }
                    break;
                case 1746879:
                    o_00263.f3148O_0012 = customRecyclerView3;
                    customRecyclerView3.setLayoutManager(new CustomLayoutManager(livePlayActivity2, 0));
                    o_0105 = new O_0105(livePlayActivity2, p_0023.O_0002.f1370O_0031);
                    o_00263.f3149O_0014 = o_0105;
                    if (C0015.f6 % (C0014.f3 | 1965) >= 0) {
                        C0014.f3 = 46;
                        o_01052 = o_0105;
                        iM552 = C0017.m657("ۦۡۥ");
                    } else {
                        str5 = "ۢۦۨ";
                        sb = sb2;
                        o_01052 = o_0105;
                        sb2 = sb;
                        iM552 = C0014.m221(str5);
                    }
                    break;
                case 1747654:
                case 1754595:
                    if (C0015.f6 + (C0013.f2 * (-2682)) <= 0) {
                        C0015.m553();
                        o_00262 = o_00263;
                        str3 = "۠ۧ";
                        i2 = i3;
                        o_00263 = o_00262;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        iM552 = C0016.f9 + C0013.f2 + 1752596;
                    }
                    break;
                case 1748711:
                    indicatorSeekBar6.setProgress(iIntValue3);
                    sb = new StringBuilder();
                    sb.append(iIntValue3);
                    sb.append("");
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                    }
                    str5 = "ۤۤۡ";
                    o_0105 = o_01052;
                    o_01052 = o_0105;
                    sb2 = sb;
                    iM552 = C0014.m221(str5);
                    break;
                case 1748737:
                    o_00263.f3141O_0003 = indicatorSeekBar5;
                    textView2 = (TextView) o_00263.findViewById(R.id.bottomWidth);
                    indicatorSeekBar3 = (IndicatorSeekBar) o_00263.findViewById(R.id.bottomWidthSeekBar);
                    o_00263.f3142O_0006 = indicatorSeekBar3;
                    if (C0017.f10 * (C0015.f6 | 1817) < 0) {
                        str3 = "ۨۥۧ";
                        indicatorSeekBar6 = indicatorSeekBar3;
                        o_00262 = o_00263;
                        textView4 = textView2;
                        i2 = i3;
                        o_00263 = o_00262;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        C0017.f10 = 67;
                        str4 = "ۥ۠ۡ";
                        indicatorSeekBar6 = indicatorSeekBar3;
                        textView4 = textView2;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                case 1748795:
                    indicatorSeekBar2 = (IndicatorSeekBar) o_00263.findViewById(R.id.textSizeSeekBar);
                    o_00263.f3140O_0002 = indicatorSeekBar2;
                    textView = (TextView) o_00263.findViewById(R.id.ListWidth);
                    indicatorSeekBar = (IndicatorSeekBar) o_00263.findViewById(R.id.listWidthSeekBar);
                    str = "ۣۣۡ";
                    iIntValue2 = i6;
                    indicatorSeekBar5 = indicatorSeekBar;
                    textView3 = textView;
                    indicatorSeekBar4 = indicatorSeekBar2;
                    i6 = iIntValue2;
                    iM552 = C0017.m657(str);
                    break;
                case 1748802:
                    o_0003.setOnSelectListener(new O_0040(o_00263));
                    float f5 = -12;
                    indicatorSeekBar4.setMin(f5);
                    str2 = "ۤ۠ۧ";
                    f = 12;
                    f2 = f5;
                    iM552 = C0016.m643(str2);
                    f4 = f;
                    f3 = f2;
                    break;
                case 1748863:
                    TextView textView9 = (TextView) o_00263.findViewById(R.id.bottomWidthTick);
                    o_00263.f3145O_0008 = textView9;
                    o_00263.f3150O_0013 = new TextView[]{(TextView) o_00263.findViewById(R.id.textTheme), (TextView) o_00263.findViewById(R.id.textBackgroundTheme), textView8, textView3, textView4};
                    customRecyclerView3 = (CustomRecyclerView) o_00263.findViewById(R.id.textTheme_GridView);
                    textView7 = textView9;
                    iM552 = (C0015.f6 | C0016.f9) + 1747396;
                    break;
                case 1749731:
                    indicatorSeekBar6.setMin(f3);
                    indicatorSeekBar6.setMax(f4);
                    iIntValue3 = ((Integer) Hawk.get("底部信息栏宽度", Integer.valueOf(p_0023.O_0018.O_0004().f1462O_0020))).intValue();
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM552 = C0014.m221("ۦۤۨ");
                    } else {
                        str4 = "ۡۢۨ";
                        indicatorSeekBar3 = indicatorSeekBar6;
                        textView2 = textView4;
                        indicatorSeekBar6 = indicatorSeekBar3;
                        textView4 = textView2;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                case 1749796:
                    customRecyclerView3.setAdapter(o_01052);
                    o_01052.setOnSelectListener(new O_0040(o_00263));
                    customRecyclerView = (CustomRecyclerView) o_00263.findViewById(R.id.backgroundTheme_GridView);
                    o_00263.f3146O_0010 = customRecyclerView;
                    if ((C0014.f3 | (C0017.f10 + 1541)) > 0) {
                        o_0026 = o_00263;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity = livePlayActivity2;
                        str2 = "ۦۡ۠";
                        o_00263 = o_0026;
                        livePlayActivity2 = livePlayActivity;
                        f = f4;
                        f2 = f3;
                        iM552 = C0016.m643(str2);
                        f4 = f;
                        f3 = f2;
                    } else {
                        iIntValue = i4;
                        customRecyclerView2 = customRecyclerView;
                        i4 = iIntValue;
                        iM552 = C0017.m657("ۨ۠ۨ");
                    }
                    break;
                case 1750537:
                    customRecyclerView3.O_0006(Math.max(0, iIntValue4 - 2));
                    iIntValue2 = ((Integer) Hawk.get("背景色系", Integer.valueOf(p_0023.O_0018.O_0004().f1446O_0009))).intValue();
                    customRecyclerView2.O_0006(Math.max(0, iIntValue2 - 2));
                    if (C0014.f3 + (C0014.f3 | 3552) <= 0) {
                        C0016.m649();
                        str = "ۣۦ۟";
                        indicatorSeekBar = indicatorSeekBar5;
                        textView = textView3;
                        indicatorSeekBar2 = indicatorSeekBar4;
                        indicatorSeekBar5 = indicatorSeekBar;
                        textView3 = textView;
                        indicatorSeekBar4 = indicatorSeekBar2;
                        i6 = iIntValue2;
                        iM552 = C0017.m657(str);
                    } else {
                        i6 = iIntValue2;
                        iM552 = (C0016.f9 % C0016.f9) + 56386;
                    }
                    break;
                case 1750748:
                    o_00263.setCanceledOnTouchOutside(true);
                    o_00263.f3139O_0001 = livePlayActivity2;
                    linearLayout = (LinearLayout) o_00263.findViewById(R.id.interface_layout);
                    textView8 = (TextView) o_00263.findViewById(R.id.textSize);
                    iM552 = (C0013.f2 / C0014.f3) ^ 1748795;
                    break;
                case 1751531:
                    indicatorSeekBar4.setMax(f4);
                    iIntValue = ((Integer) Hawk.get("字体设置", Integer.valueOf(p_0023.O_0018.O_0004().f1460O_0021))).intValue();
                    indicatorSeekBar4.setProgress(iIntValue);
                    customRecyclerView = customRecyclerView2;
                    customRecyclerView2 = customRecyclerView;
                    i4 = iIntValue;
                    iM552 = C0017.m657("ۨ۠ۨ");
                    break;
                case 1751594:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۣ۟ۥ");
                        i8 = i7;
                    } else {
                        iM552 = (C0015.f6 % C0017.f10) + 1753419;
                        i8 = i7;
                    }
                    break;
                case 1751621:
                    i = i8;
                    if (C0016.f9 + (C0017.f10 % 964) <= 0) {
                        iM552 = C0014.m221("ۧۢۥ");
                        i8 = i;
                    } else {
                        iM552 = (C0017.f10 / C0014.f3) ^ 1753579;
                        i8 = i;
                    }
                    break;
                case 1751649:
                    textView7.setText(sb2.toString());
                    indicatorSeekBar4.setOnSeekChangeListener(o_00263);
                    indicatorSeekBar5.setOnSeekChangeListener(o_00263);
                    indicatorSeekBar6.setOnSeekChangeListener(o_00263);
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۣ۟ۡ");
                    } else {
                        iO_0008 = i5;
                        str6 = "ۨ۟۟";
                        i5 = iO_0008;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1752486:
                    if (C0013.f2 + (C0017.f10 % 5561) <= 0) {
                        str7 = "ۥ۠ۦ";
                        iO_0008 = i5;
                    } else {
                        str7 = "ۣ۟ۡ";
                        iO_0008 = i5;
                    }
                    i5 = iO_0008;
                    iM552 = C0016.m643(str7);
                    break;
                case 1752644:
                    O_0026.f3136O_0015 = i8;
                    o_00263.O_0008(i8);
                    O_0026.f3138O_0017 = iIntValue4;
                    O_0026.f3137O_0016 = i6;
                    str5 = "ۦۡۥ";
                    o_0105 = o_01052;
                    sb = sb2;
                    o_01052 = o_0105;
                    sb2 = sb;
                    iM552 = C0014.m221(str5);
                    break;
                case 1752677:
                    indicatorSeekBar5.setMin(f3);
                    indicatorSeekBar5.setMax(f4);
                    iO_0008 = p_0023.O_0018.O_0004().O_0008();
                    indicatorSeekBar5.setProgress(iO_0008);
                    if (C0013.f2 < 0) {
                        str7 = "ۥۨۥ";
                        i5 = iO_0008;
                        iM552 = C0016.m643(str7);
                    } else {
                        C0015.f6 = 35;
                        str6 = "ۨ۟۟";
                        i5 = iO_0008;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1752738:
                    textView6.setText(i5 + "");
                    str = "ۢۤۥ";
                    indicatorSeekBar = indicatorSeekBar5;
                    textView = textView3;
                    indicatorSeekBar2 = indicatorSeekBar4;
                    iIntValue2 = i6;
                    indicatorSeekBar5 = indicatorSeekBar;
                    textView3 = textView;
                    indicatorSeekBar4 = indicatorSeekBar2;
                    i6 = iIntValue2;
                    iM552 = C0017.m657(str);
                    break;
                case 1753477:
                    customRecyclerView2.setLayoutManager(new CustomLayoutManager(livePlayActivity2, 0));
                    p_0037.O_0003 o_00032 = new p_0037.O_0003(p_0023.O_0002.O_0040);
                    o_00263.f3147O_0007 = o_00032;
                    customRecyclerView2.setAdapter(o_00032);
                    o_0003 = o_00032;
                    iM552 = C0016.m643("ۡۥۦ");
                    break;
                case 1753482:
                    break;
                case 1753578:
                    if (C0016.f9 / (C0017.f10 | (-9064)) != 0) {
                        i7 = -1;
                        iM552 = C0016.m643("ۥۥۤ");
                    } else {
                        i7 = -1;
                        iM552 = (C0017.f10 % C0015.f6) + 1751548;
                    }
                    break;
                case 1753639:
                    if ((C0017.f10 | (C0013.f2 - 4443)) >= 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۢۦۨ");
                    } else {
                        iM552 = (C0014.f3 - C0015.f6) ^ 1753305;
                    }
                    break;
                case 1755336:
                    linearLayout.setOnKeyListener(o_00263);
                    o_00263.show();
                    iIntValue4 = ((Integer) Hawk.get("主题切换", Integer.valueOf(p_0023.O_0018.O_0004().f1445O_0005))).intValue();
                    iM552 = (C0016.f9 * C0014.f3) + 1501691;
                    break;
                case 1755376:
                    textView5.setText(i4 + "");
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 33;
                        iM552 = C0013.m152("ۥۨۥ");
                    } else {
                        str = "ۥۦۦ";
                        indicatorSeekBar = indicatorSeekBar5;
                        textView = textView3;
                        indicatorSeekBar2 = indicatorSeekBar4;
                        iIntValue2 = i6;
                        indicatorSeekBar5 = indicatorSeekBar;
                        textView3 = textView;
                        indicatorSeekBar4 = indicatorSeekBar2;
                        i6 = iIntValue2;
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1755530:
                    TextView textView10 = (TextView) o_00263.findViewById(R.id.textSizeTick);
                    o_00263.f3143O_0005 = textView10;
                    TextView textView11 = (TextView) o_00263.findViewById(R.id.listWidthTick);
                    o_00263.f3144O_0009 = textView11;
                    textView6 = textView11;
                    textView5 = textView10;
                    iM552 = C0013.m152("ۡۧۥ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01af A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001d. Please report as an issue. */
    public final void O_0013() {
        String str;
        LivePlayActivity livePlayActivity;
        EditText editText;
        p_0037.O_0061 o_0061;
        CustomRecyclerView customRecyclerView;
        O_0053 o_0053;
        TextView textView;
        ImageView imageView;
        Object obj;
        ImageView imageView2;
        String str2;
        TextView textView2;
        String str3;
        LivePlayActivity livePlayActivity2 = null;
        final O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = null;
        ImageView imageView3 = null;
        TextView textView3 = null;
        EditText editText2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        ImageView imageView4 = null;
        ImageView imageView5 = null;
        TextView textView4 = null;
        TextView textView5 = null;
        p_0037.O_0061 o_00612 = null;
        int iM552 = C0015.m552("۟ۢۤ");
        ArrayList arrayList = null;
        StringBuilder sb = null;
        ArrayList arrayList2 = null;
        String str4 = null;
        while (true) {
            switch (iM552) {
                case 56320:
                    textView2 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.jsonButton);
                    textView2.setVisibility(0);
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 64;
                        textView5 = textView2;
                        iM552 = C0014.m221("ۣۥۥ");
                    } else {
                        textView5 = textView2;
                        iM552 = C0013.m152("ۤۥۣ");
                    }
                    break;
                case 1746721:
                    imageView5.requestFocus();
                    TextView textView6 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.okButton);
                    if (C0017.f10 * (C0015.f6 ^ (-3358)) <= 0) {
                        C0017.m696();
                        textView4 = textView6;
                        iM552 = C0016.m643("ۧۥۥ");
                    } else {
                        textView = textView6;
                        imageView = imageView3;
                        obj = "۠۠";
                        textView4 = textView;
                        imageView3 = imageView;
                        iM552 = C0016.m643(obj);
                    }
                    break;
                case 1746752:
                    customRecyclerView2.setAdapter(o_00612);
                    textView5.setOnClickListener(new O_0032(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, livePlayActivity2, 0));
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۤۦ");
                    } else {
                        str3 = "ۣۢ۠";
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1746785:
                    if (this.f3297O_0018 == null) {
                        LivePlayActivity livePlayActivity3 = this.f3279O_0001;
                        if (C0015.f6 / (C0015.f6 - 1797) != 0) {
                            C0017.f10 = 24;
                            livePlayActivity2 = livePlayActivity3;
                            iM552 = C0015.m552("ۣۢ۠");
                        } else {
                            livePlayActivity = livePlayActivity3;
                            str = "ۦ۠ۢ";
                            livePlayActivity2 = livePlayActivity;
                            iM552 = C0015.m552(str);
                        }
                    } else {
                        iM552 = C0014.m223() <= 0 ? C0015.m552("ۦۨۤ") : (C0014.f3 % C0013.f2) ^ 1750540;
                    }
                    break;
                case 1746874:
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.setContentView(R.layout.dialog_url_edit);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.setCanceledOnTouchOutside(true);
                    iM552 = (C0015.f6 / C0013.f2) + 1755555;
                    break;
                case 1746940:
                    textView3.setText(sb.toString());
                    imageView3.setImageBitmap(LivePlayActivity.f2962O_0100);
                    if (C0014.f3 * (C0015.f6 ^ (-8277)) <= 0) {
                        C0016.f9 = 4;
                    }
                    iM552 = C0014.m221("ۡۦ۠");
                    break;
                case 1747657:
                    if (C0014.m223() <= 0) {
                    }
                    break;
                case 1747716:
                    editText = (EditText) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.input_live);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3181O_0002 = editText;
                    if (C0016.f9 + (C0014.f3 / 6493) <= 0) {
                        C0016.f9 = 87;
                        editText2 = editText;
                        iM552 = C0013.m152("۠ۡۥ");
                    } else {
                        editText2 = editText;
                        iM552 = C0015.m552("ۧۤۥ");
                    }
                    break;
                case 1747779:
                    o_00612.f1198O_0003 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                    o_00612.f1200O_0005 = arrayList2;
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 22;
                    }
                    iM552 = C0014.m221("ۢۤۦ");
                    break;
                case 1748612:
                    customRecyclerView2.addItemDecoration(new p_0044.O_0008(6));
                    p_0037.O_0061 o_00613 = new p_0037.O_0061();
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 93;
                        o_0061 = o_00613;
                        customRecyclerView = customRecyclerView2;
                        o_00612 = o_0061;
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0014.m221("ۥۨۧ");
                    } else {
                        o_00612 = o_00613;
                        iM552 = C0017.m657("ۧۥۥ");
                    }
                    break;
                case 1748649:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 58;
                        str3 = "۟ۥۡ";
                    } else {
                        str3 = "۟ۢۤ";
                    }
                    iM552 = C0017.m657(str3);
                    break;
                case 1748827:
                    final int i = 2;
                    imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0035
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i) {
                                case 0:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O_0001.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O_0002.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        p_0023.O_0011.O_0016(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        p_0037.O_0061 o_00614 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O_0003;
                                        boolean z = o_00614.f1199O_0006;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O_0006;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                        } else if (o_00614.f1199O_0006) {
                                            AddressItem addressItem2 = o_00614.f1201O_0009;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o_00614.notifyItemChanged(iIndexOf);
                                                o_00614.f1199O_0006 = false;
                                                p_0023.O_0018.O_0004().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            }
                                            p_0023.O_0011.O_0016(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            p_0023.O_0011.O_0016(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O_0001.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O_0002.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O_0003.f1199O_0006 = false;
                                    break;
                                default:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O_0009.O_0022(6, LivePlayActivity.f2963O_0101);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    if (p_0080.O_0006.O_0002().O_0005(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1)) {
                        if (C0017.f10 <= 0) {
                            livePlayActivity = livePlayActivity2;
                            str = "۟ۨ۟";
                            livePlayActivity2 = livePlayActivity;
                            iM552 = C0015.m552(str);
                        } else {
                            iM552 = (C0014.f3 / C0015.f6) + 1751563;
                        }
                    } else if (C0013.f2 - (C0013.f2 ^ 5543) <= 0) {
                        C0016.f9 = 79;
                        iM552 = C0013.m152("ۣ۠۠");
                    } else {
                        iM552 = (C0017.f10 % C0015.f6) ^ 1750765;
                    }
                    break;
                case 1748866:
                    imageView4.setVisibility(0);
                    imageView2 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.urlClearButton);
                    if (C0013.f2 + (C0013.f2 ^ (-6313)) <= 0) {
                        C0014.f3 = 89;
                        imageView5 = imageView2;
                        iM552 = C0013.m152("۟ۢۤ");
                    } else {
                        str2 = "۟۠ۢ";
                        imageView5 = imageView2;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1749605:
                    final int i2 = 0;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0035
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i2) {
                                case 0:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O_0001.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O_0002.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        p_0023.O_0011.O_0016(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        p_0037.O_0061 o_00614 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O_0003;
                                        boolean z = o_00614.f1199O_0006;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O_0006;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                        } else if (o_00614.f1199O_0006) {
                                            AddressItem addressItem2 = o_00614.f1201O_0009;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o_00614.notifyItemChanged(iIndexOf);
                                                o_00614.f1199O_0006 = false;
                                                p_0023.O_0018.O_0004().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            }
                                            p_0023.O_0011.O_0016(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            p_0023.O_0011.O_0016(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O_0001.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O_0002.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O_0003.f1199O_0006 = false;
                                    break;
                                default:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O_0009.O_0022(6, LivePlayActivity.f2963O_0101);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    final int i3 = 1;
                    imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O_0035
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i3) {
                                case 0:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O_0001.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O_0002.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        p_0023.O_0011.O_0016(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        p_0037.O_0061 o_00614 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O_0003;
                                        boolean z = o_00614.f1199O_0006;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O_0006;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                        } else if (o_00614.f1199O_0006) {
                                            AddressItem addressItem2 = o_00614.f1201O_0009;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        p_0023.O_0011.O_0016(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o_00614.notifyItemChanged(iIndexOf);
                                                o_00614.f1199O_0006 = false;
                                                p_0023.O_0018.O_0004().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            }
                                            p_0023.O_0011.O_0016(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O_0009(addressItem);
                                            p_0023.O_0011.O_0016(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O_0001.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O_0002.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O_0003.f1199O_0006 = false;
                                    break;
                                default:
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O_0009.O_0022(6, LivePlayActivity.f2963O_0101);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    if (C0015.f6 * (C0013.f2 % 3716) <= 0) {
                        C0014.m223();
                        editText = editText2;
                        editText2 = editText;
                        iM552 = C0015.m552("ۧۤۥ");
                    } else {
                        iM552 = (C0017.f10 + C0015.f6) ^ 1755533;
                    }
                    break;
                case 1749732:
                    o_00612.setHasStableIds(true);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3182O_0003 = o_00612;
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 91;
                        iM552 = C0014.m221("ۤۡۨ");
                    } else {
                        o_0053 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0053;
                        iM552 = C0017.m657("۟ۡۢ");
                    }
                    break;
                case 1750563:
                    TextView textView7 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.tvAddress);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3180O_0001 = (EditText) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.input_liveName);
                    if ((C0014.f3 ^ (C0014.f3 + 7416)) <= 0) {
                        C0016.m649();
                        textView3 = textView7;
                        iM552 = C0013.m152("۠۠");
                    } else {
                        textView3 = textView7;
                        iM552 = (C0017.f10 - C0014.f3) + 1747458;
                    }
                    break;
                case 1750693:
                    this.f3297O_0018.show();
                    if (C0017.f10 % (C0013.f2 - 5712) <= 0) {
                        C0017.f10 = 42;
                        iM552 = C0015.m552("ۧۦ۠");
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) + 1754663;
                    }
                    break;
                case 1750723:
                    p_0080.O_0006.O_0002().O_0012(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1);
                    if (C0014.f3 - (C0017.f10 - 904) > 0) {
                        str3 = "ۤۡۨ";
                        iM552 = C0017.m657(str3);
                    } else {
                        C0014.f3 = 96;
                        textView2 = textView5;
                        textView5 = textView2;
                        iM552 = C0013.m152("ۤۥۣ");
                    }
                    break;
                case 1751563:
                    this.f3297O_0018 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                    iM552 = (C0014.f3 ^ (C0015.f6 / 5886)) <= 0 ? C0014.m221("ۨۦۡ") : C0017.m657("ۣۤۦ");
                    break;
                case 1751682:
                    p_0023.O_0018.O_0004().getClass();
                    arrayList = new ArrayList();
                    iM552 = (C0013.f2 % C0017.f10) + 1754987;
                    break;
                case 1752740:
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3184O_0005 = customRecyclerView2;
                    ImageView imageView6 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.urlTypeButton);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        imageView4 = imageView6;
                        iM552 = C0016.m643("ۦ۠ۢ");
                    } else {
                        str = "ۡۧۨ";
                        livePlayActivity = livePlayActivity2;
                        imageView4 = imageView6;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1753448:
                    o_0053 = new O_0053(livePlayActivity2);
                    o_0053.f3185O_0009 = livePlayActivity2;
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 71;
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0053;
                        iM552 = C0017.m657("۟ۡۢ");
                    } else {
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o_0053;
                        iM552 = (C0015.f6 % C0016.f9) + 1747207;
                    }
                    break;
                case 1754380:
                    StringBuilder sb2 = new StringBuilder("扫码输入(点击二维码查看说明)\n");
                    sb2.append(str4);
                    sb = sb2;
                    iM552 = (C0016.f9 - C0014.f3) + 1747061;
                    break;
                case 1754536:
                    editText2.setHint("地址(点击左侧提示按钮配置headers)");
                    CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.mLiveUrlGridView);
                    if (C0013.f2 + (C0013.f2 % (-2336)) >= 0) {
                        C0017.f10 = 10;
                        customRecyclerView2 = customRecyclerView3;
                        iM552 = C0014.m221("ۨۢۨ");
                    } else {
                        o_0061 = o_00612;
                        customRecyclerView = customRecyclerView3;
                        o_00612 = o_0061;
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0014.m221("ۥۨۧ");
                    }
                    break;
                case 1754567:
                    o_00612.f1196O_0001 = -1;
                    o_00612.f1197O_0002 = livePlayActivity2;
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 25;
                        str2 = "ۨۦۢ";
                        imageView2 = imageView5;
                        imageView5 = imageView2;
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = (C0014.f3 | C0013.f2) + 1748172;
                    }
                    break;
                case 1754593:
                    ArrayList arrayList3 = (ArrayList) Hawk.get("live_json_list", arrayList);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3183O_0006 = arrayList3;
                    if ((C0016.f9 ^ (C0017.f10 % (-5879))) <= 0) {
                        C0015.f6 = 15;
                        arrayList2 = arrayList3;
                        iM552 = C0016.m643("ۡ۠ۨ");
                    } else {
                        arrayList2 = arrayList3;
                        iM552 = (C0016.f9 + C0016.f9) ^ 1748464;
                    }
                    break;
                case 1754663:
                    break;
                case 1755438:
                    if (C0017.f10 <= 0) {
                        livePlayActivity = livePlayActivity2;
                        str = "۟ۨ۟";
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = (C0014.f3 / C0015.f6) + 1751563;
                    }
                    break;
                case 1755555:
                    imageView4.setOnClickListener(new O_0038(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, 1));
                    String str5 = LivePlayActivity.f2963O_0101;
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        str4 = str5;
                        iM552 = C0017.m657("۟ۥ۠");
                    } else {
                        str4 = str5;
                        iM552 = C0014.m221("ۧ۟ۤ");
                    }
                    break;
                case 1755556:
                    ((TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.title)).setText("JSON解析");
                    ImageView imageView7 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.ivQRCode);
                    if (C0013.m114() <= 0) {
                        textView = textView4;
                        imageView = imageView7;
                        obj = "۟ۧۤ";
                        textView4 = textView;
                        imageView3 = imageView;
                        iM552 = C0016.m643(obj);
                    } else {
                        imageView3 = imageView7;
                        iM552 = (C0016.f9 * C0016.f9) + 1555199;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x007b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public final void O_0004(int i) {
        String str;
        p_0033.O_0009 o_0009;
        String str2;
        String strM171;
        HashMap map;
        p_0004.O_0007 o_0007;
        LivePlayActivity livePlayActivity;
        String str3;
        String str4;
        String strO_0002;
        String str5;
        p_0033.O_0009 o_00092 = null;
        LivePlayActivity livePlayActivity2 = null;
        p_0004.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = null;
        String str6 = null;
        String str7 = null;
        HashMap map2 = null;
        HashMap map3 = null;
        boolean z = false;
        JSONException e = null;
        int iM221 = C0014.m221("ۧۥۧ");
        JSONObject jSONObject = null;
        p_0023.O_0018 o_0018 = null;
        while (true) {
            switch (iM221) {
                case 56290:
                    strM171 = "playerHashMap";
                    if (C0017.f10 - (C0015.f6 - 4693) > 0) {
                        str5 = "ۦۨۨ";
                        str7 = strM171;
                        iM221 = C0014.m221(str5);
                    } else {
                        C0015.m553();
                        str2 = "ۦۡۥ";
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 56322:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("۟ۡۢ");
                    } else {
                        iM221 = C0014.m221("ۥۢۡ");
                    }
                    break;
                case 56356:
                    iM221 = (C0015.f6 + C0014.f3) ^ (-1752440);
                    break;
                case 56415:
                    Hawk.put(str7, map3);
                    iM221 = C0013.m114() <= 0 ? C0016.m643("ۤۦۦ") : C0014.m221("ۥۢۡ");
                    break;
                case 56482:
                case 1748739:
                    break;
                case 56483:
                    map3.clear();
                    if (C0015.f6 / (C0016.f9 ^ (-1744)) != 0) {
                        o_0007 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                        livePlayActivity = livePlayActivity2;
                        iM221 = C0013.m152("۠ۨ۠");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0007;
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM221 = (C0014.f3 - C0013.f2) ^ 1751545;
                    }
                    break;
                case 1747710:
                case 1751716:
                    if (C0015.f6 >= 0) {
                        str3 = "ۦۣ";
                        o_0009 = o_00092;
                    } else {
                        str3 = "ۢۥ۠";
                        o_0009 = o_00092;
                    }
                    o_00092 = o_0009;
                    iM221 = C0017.m657(str3);
                    break;
                case 1747928:
                    strO_0002 = o_00092.O_0002();
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.getClass();
                    str4 = "۟ۡ";
                    str6 = strO_0002;
                    iM221 = C0016.m643(str4);
                    break;
                case 1748892:
                    iM221 = (C0013.f2 ^ C0016.f9) + 1754621;
                    break;
                case 1749640:
                    try {
                        map3.put(str6, jSONObject);
                        if (C0013.f2 - (C0014.f3 | (-2991)) <= 0) {
                            C0014.m223();
                            iM221 = C0017.m657("ۢۥ۠");
                        } else {
                            iM221 = (C0014.f3 / C0016.f9) ^ 56357;
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        str2 = "۠ۡ۟";
                        strM171 = str7;
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1749757:
                    e.printStackTrace();
                    iM221 = (C0013.f2 - C0013.f2) + 1754661;
                    break;
                case 1749818:
                case 1752484:
                    iM221 = (C0016.f9 * C0017.f10) ^ 2044870;
                    break;
                case 1749857:
                    boolean zO_0041 = p_0023.O_0018.O_0004().O_0041();
                    JSONObject jSONObject2 = new JSONObject();
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("ۤ۟ۢ");
                        jSONObject = jSONObject2;
                        z = zO_0041;
                    } else {
                        iM221 = (C0014.f3 % C0013.f2) + 1753531;
                        jSONObject = jSONObject2;
                        z = zO_0041;
                    }
                    break;
                case 1751492:
                    Hawk.put("解码方式", Integer.valueOf(i));
                    iM221 = (C0016.f9 - C0017.f10) ^ (-56794);
                    break;
                case 1751495:
                    o_0009 = o_00092;
                    o_00092 = o_0009;
                    iM221 = (C0014.f3 ^ C0015.f6) + 1751904;
                    break;
                case 1751589:
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("۟ۡۨ");
                    } else {
                        iM221 = C0015.m552("ۧۧۢ");
                    }
                    break;
                case 1751594:
                    livePlayActivity = this.f3279O_0001;
                    o_0007 = livePlayActivity.f2976O_0007;
                    if (C0017.f10 <= 0) {
                        iM221 = C0015.m552("ۦۨۦ");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0007;
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM221 = C0013.m152("۠ۨ۠");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0007;
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1751620:
                    p_0023.O_0018.O_0004().getClass();
                    if (C0015.f6 % (C0014.f3 - 7404) >= 0) {
                        C0015.f6 = 48;
                    } else {
                        iM221 = (C0014.f3 + C0016.f9) ^ 57266;
                    }
                    break;
                case 1752548:
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۣۢ");
                    } else {
                        iM221 = (C0013.f2 * C0016.f9) + 1927725;
                    }
                    break;
                case 1752617:
                    o_0018.getClass();
                    map = (HashMap) Hawk.get(str7, map2);
                    map3 = map;
                    iM221 = C0016.m643("ۢۨۧ");
                    break;
                case 1752673:
                    jSONObject.put("pl", i);
                    if ((C0016.f9 | (C0017.f10 + 2728)) <= 0) {
                        C0017.f10 = 41;
                        strM171 = str7;
                        str5 = "ۦۨۨ";
                        str7 = strM171;
                    } else {
                        str5 = "ۢۡۧ";
                    }
                    iM221 = C0014.m221(str5);
                    break;
                case 1753482:
                    if (C0014.f3 + (C0014.f3 - 3062) >= 0) {
                        C0014.m223();
                        str4 = "ۧۥ۠";
                        strO_0002 = str6;
                        str6 = strO_0002;
                        iM221 = C0016.m643(str4);
                    } else {
                        iM221 = C0013.m152("ۦۨۨ");
                    }
                    break;
                case 1753577:
                case 1753664:
                    if (C0013.f2 >= 0) {
                        str = "۠۟ۡ";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = (C0013.f2 % C0016.f9) + 1755055;
                    }
                    break;
                case 1753700:
                    if (z) {
                        str3 = "ۥۦۢ";
                        o_0009 = o_00092;
                        o_00092 = o_0009;
                        iM221 = C0017.m657(str3);
                    } else if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("۟ۡۨ");
                    } else {
                        iM221 = C0015.m552("ۧۧۢ");
                    }
                    break;
                case 1753702:
                    p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
                    HashMap map4 = new HashMap();
                    iM221 = (C0017.f10 * C0013.f2) + 2076091;
                    o_0018 = o_0018O_0004;
                    map2 = map4;
                    break;
                case 1754569:
                    o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    if (o_0009 != null) {
                        o_00092 = o_0009;
                        iM221 = (C0014.f3 ^ C0015.f6) + 1751904;
                    } else {
                        str3 = "ۥۧ";
                        o_00092 = o_0009;
                        iM221 = C0017.m657(str3);
                    }
                    break;
                case 1754626:
                    p_0023.O_0018.O_0004().getClass();
                    str = "ۤ۟۟";
                    iM221 = C0015.m552(str);
                    break;
                case 1754661:
                    livePlayActivity2.O_0026();
                    LivePlayActivity.f2960O_0092.setVisibility(8);
                    if (C0016.f9 % (C0013.f2 ^ 4547) > 0) {
                        str2 = "ۣۡۥ";
                        strM171 = str7;
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    } else {
                        C0014.m223();
                        map = map3;
                        map3 = map;
                        iM221 = C0016.m643("ۢۨۧ");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public final void O_0011(int i) {
        String str;
        Object obj;
        int i2;
        int i3;
        int i4;
        int i5;
        VideoView videoView;
        p_0033.O_0005 o_0005;
        String str2;
        int i6 = 0;
        p_0033.O_0009 o_0009 = null;
        VideoView videoView2 = null;
        p_0033.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int iM221 = C0014.m221("ۤۢ۠");
        LivePlayActivity livePlayActivity = null;
        p_0004.O_0007 o_0007 = null;
        while (true) {
            switch (iM221) {
                case 56352:
                    if (i9 != -1) {
                        iM221 = (C0014.f3 * C0017.f10) + 1291193;
                    } else {
                        str2 = "ۢۢۧ";
                        i11 = i6;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 56390:
                    if ((C0016.f9 ^ (C0014.f3 | 2717)) <= 0) {
                        str = "ۧۥ۟";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = C0015.m552("ۢۦۢ");
                    }
                    break;
                case 56475:
                    i9 = i8;
                    iM221 = C0014.m221("ۡۡ");
                    break;
                case 1747840:
                    videoView = livePlayActivity.f2970O_0003;
                    o_0005 = o_0009.f954O_0016;
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 43;
                        iM221 = C0017.m657("ۡۡۧ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        videoView2 = videoView;
                    } else {
                        iM221 = C0017.m657("ۦۨۥ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        videoView2 = videoView;
                    }
                    break;
                case 1747898:
                    if (C0014.f3 % (C0014.f3 - 9990) <= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۨ۠ۡ");
                    } else {
                        iM221 = (C0017.f10 ^ C0016.f9) + 1747280;
                    }
                    break;
                case 1747935:
                    LivePlayActivity livePlayActivity2 = this.f3279O_0001;
                    p_0004.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = livePlayActivity2.f2976O_0007;
                    iM221 = (C0017.f10 | C0015.f6) ^ (-1747843);
                    livePlayActivity = livePlayActivity2;
                    o_0007 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                    break;
                case 1748679:
                    videoView2.setScreenScaleType(i11);
                    p_0004.O_0007.f191O_0003 = i11;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۣۤۧ");
                    } else {
                        str = "ۧ۟ۢ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1748802:
                    iM221 = (C0014.f3 * C0017.f10) + 1291193;
                    break;
                case 1748826:
                case 1752705:
                    if (C0017.f10 > 0) {
                        str = "ۡۡ";
                        iM221 = C0014.m221(str);
                    } else {
                        C0017.f10 = 13;
                        str2 = "ۡۡ۠";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1749671:
                    if ((C0016.f9 | (C0015.f6 % 2191)) >= 0) {
                        C0014.f3 = 59;
                        iM221 = C0014.m221("ۡۡ");
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1751995;
                    }
                    break;
                case 1749790:
                    i8 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f919O_0007;
                    iM221 = (C0016.f9 - C0017.f10) + 56854;
                    break;
                case 1751586:
                    p_0033.O_0009 o_00092 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    if (C0016.f9 <= 0) {
                        o_0009 = o_00092;
                        iM221 = C0013.m152("ۦ۟ۡ");
                        i6 = i;
                    } else {
                        o_0009 = o_00092;
                        obj = "ۣۧۧ";
                        i2 = i;
                        i3 = i10;
                        i4 = i9;
                        iM221 = C0017.m657(obj);
                        i6 = i2;
                        i10 = i3;
                        i9 = i4;
                    }
                    break;
                case 1751744:
                case 1755400:
                    if (C0017.f10 + (C0013.f2 | 8172) <= 0) {
                        C0016.f9 = 21;
                        iM221 = C0014.m221("ۦۣ");
                    } else {
                        iM221 = (C0017.f10 ^ C0013.f2) ^ (-1748092);
                    }
                    break;
                case 1752454:
                    if (i7 != -1) {
                        if (C0016.f9 % (C0013.f2 - 5952) <= 0) {
                            i5 = i10;
                            i4 = i7;
                            obj = "ۥۣ۟";
                            i2 = i6;
                            i3 = i5;
                            iM221 = C0017.m657(obj);
                            i6 = i2;
                            i10 = i3;
                            i9 = i4;
                        } else {
                            iM221 = (C0015.f6 % C0017.f10) + 1756391;
                            i9 = i7;
                        }
                    } else if ((C0016.f9 ^ (C0014.f3 | 2717)) <= 0) {
                        str = "ۧۥ۟";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = C0015.m552("ۢۦۢ");
                    }
                    break;
                case 1752577:
                    if ((C0017.f10 | (C0013.f2 / 7527)) <= 0) {
                        iM221 = C0013.m152("ۨۨ۠");
                        i11 = i10;
                    } else {
                        o_0005 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        videoView = videoView2;
                        i11 = i10;
                        iM221 = C0017.m657("ۡۡۧ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        videoView2 = videoView;
                    }
                    break;
                case 1752677:
                case 1754378:
                    break;
                case 1753416:
                    i5 = i9;
                    i4 = i9;
                    obj = "ۥۣ۟";
                    i2 = i6;
                    i3 = i5;
                    iM221 = C0017.m657(obj);
                    i6 = i2;
                    i10 = i3;
                    i9 = i4;
                    break;
                case 1753603:
                    Hawk.put("画面比例", Integer.valueOf(i6));
                    i7 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O_0040;
                    iM221 = C0016.m643("ۥ۟۠");
                    break;
                case 1753699:
                    o_0007.getClass();
                    p_0023.O_0018.O_0004().getClass();
                    if (C0015.f6 - (C0017.f10 * (-7662)) <= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۢۨ");
                    } else {
                        str = "ۦۥۢ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1754376:
                    iM221 = C0015.m552("ۤۢ۠");
                    break;
                case 1754627:
                    if (o_0009 == null) {
                        if (C0016.f9 <= 0) {
                            C0017.f10 = 64;
                            iM221 = C0016.m643("ۥ۟۠");
                        } else {
                            iM221 = (C0017.f10 - C0013.f2) + 1751462;
                        }
                    } else if (C0014.f3 % (C0014.f3 - 9990) <= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۨ۠ۡ");
                    } else {
                        iM221 = (C0017.f10 ^ C0016.f9) + 1747280;
                    }
                    break;
                case 1755616:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 38;
                        iM221 = C0014.m221("ۢۢۧ");
                    } else {
                        iM221 = (C0017.f10 | C0013.f2) + 1752842;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    public final void O_0015() {
        String str;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        O_0051 o_0051;
        String str4;
        String str5;
        int iM643 = C0016.m643("ۢۧۥ");
        O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = null;
        p_0060.O_0008 o_0008 = null;
        LivePlayActivity livePlayActivity2 = null;
        O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = null;
        O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03 = null;
        p_0015.O_0001 o_0001 = null;
        while (true) {
            switch (iM643) {
                case 56293:
                    break;
                case 56483:
                    this.f3294O_0016.O_0003();
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 40;
                        iM643 = C0016.m643("۠ۤۦ");
                    } else {
                        str3 = "ۧۢۧ";
                        iM643 = C0014.m221(str3);
                    }
                    break;
                case 1747657:
                    this.f3294O_0016 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03;
                    str3 = "ۥۦۣ";
                    iM643 = C0014.m221(str3);
                    break;
                case 1747684:
                    p_0015.O_0001 o_00012 = this.f3303O_0026;
                    if (C0015.f6 >= 0) {
                        iM643 = C0016.m643("ۧۢۧ");
                        o_0001 = o_00012;
                    } else {
                        iM643 = (C0014.f3 ^ C0014.f3) + 1752705;
                        o_0001 = o_00012;
                    }
                    break;
                case 1747745:
                    O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O04 = new O_0051(livePlayActivity2);
                    iM643 = C0017.f10 + C0014.f3 + 1746273;
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O04;
                    break;
                case 1747810:
                    p_0060.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = livePlayActivity2.f3007O_0057;
                    if ((C0015.f6 | (C0015.f6 ^ 5884)) >= 0) {
                        iM643 = C0014.m221("ۥۦۦ");
                        o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    } else {
                        iM643 = C0013.m152("۠۠ۤ");
                        o_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    }
                    break;
                case 1747932:
                    if (o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 != null) {
                        if (C0016.m649() >= 0) {
                            str5 = "ۧ۠ۧ";
                        } else {
                            str5 = "ۥۨ";
                        }
                        iM643 = C0015.m552(str5);
                    } else if (C0015.f6 - (C0013.f2 + 2885) >= 0) {
                        C0017.m696();
                        iM643 = C0017.m657("ۥۣۧ");
                    } else {
                        iM643 = C0015.f6 + C0015.f6 + 1749295;
                    }
                    break;
                case 1749824:
                    o_0051 = this.f3294O_0016;
                    iM643 = C0015.m552("ۤۤۨ");
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = o_0051;
                    break;
                case 1750630:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01.getClass();
                    if (C0013.f2 / (C0013.f2 + 9857) != 0) {
                        C0013.m114();
                    }
                    str4 = "ۦۣۥ";
                    iM643 = C0013.m152(str4);
                    break;
                case 1751656:
                    livePlayActivity = this.f3279O_0001;
                    if (C0014.f3 - (C0013.f2 | (-6943)) <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("۠ۨۤ");
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        str2 = "۠ۨۤ";
                        iM643 = C0015.m552(str2);
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1752674:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03.f3229O_0007.requestFocus();
                    if (C0016.f9 % (C0016.f9 ^ (-7387)) > 0) {
                        str4 = "ۥۨ";
                        iM643 = C0013.m152(str4);
                    } else {
                        C0017.m696();
                        o_0051 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02;
                        iM643 = C0015.m552("ۤۤۨ");
                        o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = o_0051;
                    }
                    break;
                case 1752677:
                    livePlayActivity2.f3007O_0057.post(o_0001);
                    if (C0016.m649() >= 0) {
                        str2 = "۠۟ۨ";
                        livePlayActivity = livePlayActivity2;
                        iM643 = C0015.m552(str2);
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM643 = C0016.f9 + C0016.f9 + 55409;
                    }
                    break;
                case 1752705:
                    o_0008.removeCallbacks(o_0001);
                    iM643 = C0017.f10 + C0017.f10 + 1751035;
                    break;
                case 1753544:
                    p_0047.O_0001.O_0014(new p_0007.O_0003(o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01, 13));
                    if (C0014.m223() <= 0) {
                        iM643 = C0016.m643("ۢۧۥ");
                    } else {
                        str = "۠ۤۦ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1754437:
                    if (C0017.f10 - (C0014.f3 * 7235) >= 0) {
                        C0016.m649();
                        str3 = "ۢۡ۠";
                        iM643 = C0014.m221(str3);
                    } else {
                        iM643 = (C0013.f2 / C0015.f6) + 1749824;
                    }
                    break;
                case 1754476:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = this.f3294O_0016;
                    if (C0013.f2 - (C0016.f9 ^ 1803) >= 0) {
                        C0016.f9 = 48;
                        str = "۟ۤ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0013.f2 * C0013.f2) ^ 1632258;
                    }
                    break;
                case 1755495:
                    if (C0016.m649() >= 0) {
                        str5 = "ۧ۠ۧ";
                    } else {
                        str5 = "ۥۨ";
                    }
                    iM643 = C0015.m552(str5);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0263  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public final void O_0016(int i) {
        String str;
        int i2;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        String str6;
        String str7;
        String str8;
        p_0037.O_0057 o_0057;
        String str9;
        p_0037.O_0057 o_00572 = null;
        LivePlayActivity livePlayActivity2 = null;
        p_0037.O_0075 o_0075 = null;
        ArrayList arrayList = null;
        int i4 = 0;
        int i5 = 0;
        int iM643 = C0016.m643("۟ۢۥ");
        int i6 = 0;
        while (true) {
            switch (iM643) {
                case 56381:
                    iM643 = C0014.f3 * (C0017.f10 / (-489)) >= 0 ? C0013.m152("ۨۡ") : (C0015.f6 % C0013.f2) + 1755750;
                    break;
                case 56388:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۤ۠ۨ");
                    } else {
                        str8 = "ۥۨ۟";
                        iM643 = C0013.m152(str8);
                    }
                    break;
                case 56575:
                    i2 = O_0029;
                    if (i2 == -1) {
                        i4 = i2;
                        iM643 = (C0013.f2 * C0015.f6) ^ 1994112;
                    } else if (C0016.m649() >= 0) {
                        i4 = i2;
                        iM643 = C0016.m643("ۤۧۦ");
                    } else {
                        i4 = i2;
                        iM643 = (C0014.f3 / C0015.f6) ^ 1755337;
                    }
                    break;
                case 56576:
                    if (C0015.f6 * C0013.f2 * 8923 >= 0) {
                        C0013.m114();
                        str8 = "ۢۧۤ";
                        iM643 = C0013.m152(str8);
                    } else {
                        iM643 = (C0014.f3 % C0017.f10) + 1754002;
                    }
                    break;
                case 1746786:
                    if (i != -1) {
                        livePlayActivity = this.f3279O_0001;
                        if (i < livePlayActivity.f2972O_0005.size()) {
                            if (C0016.f9 - (C0013.f2 - 7178) <= 0) {
                                str6 = "ۨۦۢ";
                                livePlayActivity2 = livePlayActivity;
                            } else {
                                str6 = "ۥۨۢ";
                                livePlayActivity2 = livePlayActivity;
                            }
                            iM643 = C0017.m657(str6);
                        } else if (C0013.f2 * (C0013.f2 - 3824) <= 0) {
                            str3 = "ۧ۠ۤ";
                            livePlayActivity2 = livePlayActivity;
                            iM643 = C0017.m657(str3);
                        } else {
                            livePlayActivity2 = livePlayActivity;
                            iM643 = 1752160 + (C0015.f6 % C0013.f2);
                        }
                    } else if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1746815:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 75;
                        str5 = "ۢۧۥ";
                        i3 = i5;
                    } else {
                        str5 = "۟ۢۥ";
                        i3 = i5;
                    }
                    i5 = i3;
                    iM643 = C0014.m221(str5);
                    break;
                case 1746847:
                    if (C0013.f2 < 0) {
                        str8 = "ۢۦ";
                        iM643 = C0013.m152(str8);
                    } else {
                        C0017.f10 = 38;
                        str7 = "ۡۧۤ";
                        iM643 = C0017.m657(str7);
                    }
                    break;
                case 1746876:
                case 1748702:
                case 1750754:
                case 1752551:
                case 1752675:
                    if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1747714:
                    if (C0016.m649() < 0) {
                        str8 = "ۢ۠۟";
                        iM643 = C0013.m152(str8);
                    } else {
                        str4 = "ۦۥۣ";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1747781:
                    this.f3284O_0009.O_0006(Math.max(0, LivePlayActivity.f2958O_0069.f3097O_0043.f945O_0008 - 4));
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 25;
                        iM643 = C0016.m643("ۡ۠ۡ");
                    } else {
                        str5 = "ۡ۠ۡ";
                        i3 = i5;
                        i5 = i3;
                        iM643 = C0014.m221(str5);
                    }
                    break;
                case 1747811:
                    o_00572.getClass();
                    i3 = O_0029;
                    O_0029 = i;
                    if ((C0015.f6 ^ (C0014.f3 / 5552)) >= 0) {
                        C0013.m114();
                        i5 = i3;
                        iM643 = C0016.m643("ۨۡۨ");
                    } else {
                        str5 = "۠ۨۧ";
                        i5 = i3;
                        iM643 = C0014.m221(str5);
                    }
                    break;
                case 1747929:
                    i2 = i4;
                    i4 = i2;
                    iM643 = (C0013.f2 * C0015.f6) ^ 1994112;
                    break;
                case 1747935:
                    if (i5 != -1) {
                        if ((C0017.f10 ^ (C0016.f9 | (-9265))) >= 0) {
                            C0016.f9 = 85;
                            iM643 = C0015.m552("ۢۦ");
                        } else {
                            iM643 = (C0015.f6 * C0014.f3) + 2184973;
                        }
                    } else if (C0017.f10 - (C0017.f10 % (-8094)) != 0) {
                        C0017.f10 = 36;
                        str2 = "ۣۢۧ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0017.m657("ۨۧ");
                    }
                    break;
                case 1748641:
                    f3276O_0030 = -1;
                    if (C0016.f9 % (C0015.f6 ^ 618) <= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("۠ۤۧ");
                    } else {
                        str3 = "ۤۤۢ";
                        livePlayActivity = livePlayActivity2;
                        livePlayActivity2 = livePlayActivity;
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1748642:
                    f3276O_0030 = LivePlayActivity.f2958O_0069.f3097O_0043.f945O_0008;
                    iM643 = C0017.m657("ۡۦۣ");
                    break;
                case 1748648:
                    o_00572.notifyItemChanged(i5);
                    iM643 = (C0013.f2 * C0014.f3) + 278397;
                    break;
                case 1748671:
                    livePlayActivity = livePlayActivity2;
                    if (C0016.f9 - (C0013.f2 - 7178) <= 0) {
                        str6 = "ۨۦۢ";
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        str6 = "ۥۨۢ";
                        livePlayActivity2 = livePlayActivity;
                    }
                    iM643 = C0017.m657(str6);
                    break;
                case 1748704:
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("۠ۨۡ");
                    } else {
                        iM643 = (C0014.f3 | C0013.f2) ^ (-1750891);
                    }
                    break;
                case 1748830:
                    break;
                case 1749601:
                    p_0033.O_0009 o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    if (o_0009 != null) {
                        this.f3281O_0003.O_0001(o_0009.f945O_0008, true, true);
                        str7 = "ۣ۠ۨ";
                        iM643 = C0017.m657(str7);
                    } else if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1749727:
                    o_0075.notifyDataSetChanged();
                    if (i != 0) {
                        if (i != 2) {
                            iM643 = C0013.m114() <= 0 ? C0014.m221("ۨۧۥ") : (C0013.f2 | C0017.f10) + 1753653;
                        } else if (C0013.f2 < 0) {
                            C0017.f10 = 38;
                            str7 = "ۡۧۤ";
                            iM643 = C0017.m657(str7);
                        } else {
                            str8 = "ۢۦ";
                            iM643 = C0013.m152(str8);
                        }
                    } else if (C0016.m649() < 0) {
                        str4 = "ۦۥۣ";
                        iM643 = C0017.m657(str4);
                    } else {
                        str8 = "ۢ۠۟";
                        iM643 = C0013.m152(str8);
                    }
                    break;
                case 1751495:
                case 1753445:
                    if (C0016.f9 - (C0014.f3 - 1748) <= 0) {
                        C0016.f9 = 31;
                        iM643 = C0017.m657("ۧۦۡ");
                    } else {
                        str2 = "ۣۤۨ";
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1751532:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۟ۢۥ");
                    } else {
                        iM643 = (C0013.f2 + C0015.f6) ^ (-1754453);
                    }
                    break;
                case 1751650:
                    if (C0013.f2 + (C0014.f3 * 3458) <= 0) {
                        str = "ۢۤۡ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = C0016.m643("ۡۢ۟");
                    }
                    break;
                case 1751747:
                    if (C0017.f10 - (C0017.f10 % (-8094)) != 0) {
                        C0017.f10 = 36;
                        str2 = "ۣۢۧ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0017.m657("ۨۧ");
                    }
                    break;
                case 1751775:
                    if (i6 < p_0051.O_0001.O_0002().f882O_0003.size()) {
                        this.f3281O_0003.O_0001(i6, ((p_0033.O_0005) p_0051.O_0001.O_0002().f882O_0003.get(i6)).f915O_0005, false);
                        if (C0013.m114() <= 0) {
                            C0017.f10 = 72;
                            iM643 = C0017.m657("ۡۦۣ");
                        } else {
                            iM643 = C0017.f10 + C0013.f2 + 1752152;
                        }
                    } else if (C0014.f3 * (C0017.f10 / (-489)) >= 0) {
                    }
                    break;
                case 1751779:
                    iM643 = (C0017.f10 / C0017.f10) ^ 1746877;
                    break;
                case 1752579:
                    i6++;
                    iM643 = C0014.f3 % (C0017.f10 % (-5271)) <= 0 ? C0014.m221("ۥۢۤ") : (C0017.f10 * C0014.f3) + 1293184;
                    break;
                case 1752732:
                    str6 = "ۣۤۨ";
                    i6 = 0;
                    iM643 = C0017.m657(str6);
                    break;
                case 1752735:
                    this.f3288O_0012.setVisibility(8);
                    this.f3286O_0010.setBackground(p_0023.O_0002.f1363O_0017);
                    o_0057 = this.f3280O_0002;
                    if ((C0016.f9 | (C0014.f3 % 5904)) <= 0) {
                        str9 = "ۨ۟۟";
                        o_00572 = o_0057;
                        iM643 = C0015.m552(str9);
                    } else {
                        o_00572 = o_0057;
                        iM643 = C0013.f2 + C0014.f3 + 1747642;
                    }
                    break;
                case 1753516:
                    this.f3284O_0009.O_0006(0);
                    if (i == 1 || i == 6) {
                        iM643 = C0014.m221("ۡ۠۠");
                    } else if (C0016.m649() >= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۡۢۡ");
                    } else {
                        str4 = "ۣۨ۟";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1753540:
                case 1755336:
                    iM643 = C0014.m221("ۡ۠۠");
                    break;
                case 1754411:
                    ArrayList arrayList2 = p_0037.O_0075.f1210O_0003;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (C0015.f6 / (C0014.f3 % 5935) >= 0) {
                        C0017.m696();
                        iM643 = C0015.m552("۠ۨۧ");
                    } else {
                        str = "ۢۤۡ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1754438:
                    o_0075 = this.f3281O_0003;
                    arrayList = ((p_0033.O_0007) livePlayActivity2.f2972O_0005.get(i)).f963O_0002;
                    o_0075.getClass();
                    livePlayActivity = livePlayActivity2;
                    str3 = "ۧ۠ۤ";
                    livePlayActivity2 = livePlayActivity;
                    iM643 = C0017.m657(str3);
                    break;
                case 1754565:
                    f3276O_0030 = 0;
                    str9 = "ۡۢۡ";
                    o_0057 = o_00572;
                    o_00572 = o_0057;
                    iM643 = C0015.m552(str9);
                    break;
                case 1755337:
                    o_00572.notifyItemChanged(i4);
                    str = "ۧۡ۠";
                    iM643 = C0015.m552(str);
                    break;
                case 1755369:
                    this.f3284O_0009.O_0006(0);
                    f3276O_0030 = 0;
                    str = "ۨۧۥ";
                    iM643 = C0015.m552(str);
                    break;
                case 1755407:
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۥۨ۟");
                    } else {
                        iM643 = (C0013.f2 / C0017.f10) + 1753445;
                    }
                    break;
                case 1755460:
                    if (i == 8) {
                        str7 = "ۤ۠ۨ";
                        iM643 = C0017.m657(str7);
                    } else if (C0015.f6 * C0013.f2 * 8923 >= 0) {
                        C0013.m114();
                        str8 = "ۢۧۤ";
                        iM643 = C0013.m152(str8);
                    } else {
                        iM643 = (C0014.f3 % C0017.f10) + 1754002;
                    }
                    break;
                case 1755590:
                    if (C0016.f9 % (C0016.f9 * 2678) <= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("ۣ۠ۨ");
                    } else {
                        iM643 = (C0013.f2 * C0014.f3) + 1974497;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O_0017() {
        ViewGroup.LayoutParams layoutParams;
        String str;
        String str2;
        ViewGroup.LayoutParams layoutParams2;
        String str3;
        String str4;
        String str5;
        int iM152 = C0013.m152("ۥۡۦ");
        TextPaint paint = null;
        ViewGroup.LayoutParams layoutParams3 = null;
        ViewGroup.LayoutParams layoutParams4 = null;
        ViewGroup.LayoutParams layoutParams5 = null;
        int i = 0;
        while (true) {
            switch (iM152) {
                case 56291:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 14;
                        str4 = "۠ۧۡ";
                    } else {
                        str4 = "ۨ۠ۧ";
                    }
                    iM152 = C0016.m643(str4);
                    break;
                case 56506:
                    this.f3304O_0028 = new TextView(this.f3279O_0001);
                    iM152 = (C0013.f2 ^ C0016.f9) + 1755427;
                    break;
                case 1746695:
                    layoutParams3.width = (int) paint.measureText("宽设置主菜单的宽2");
                    if (C0016.m649() >= 0) {
                        iM152 = C0014.m221("۟۟ۧ");
                    } else {
                        str = "ۣۢۦ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1747749:
                    layoutParams2 = this.f3288O_0012.getLayoutParams();
                    str2 = "ۦۤۡ";
                    iM152 = C0014.m221(str2);
                    layoutParams4 = layoutParams2;
                    break;
                case 1749850:
                    if (C0015.f6 % (C0017.f10 % (-1911)) >= 0) {
                        str2 = "ۢۢ";
                        layoutParams2 = layoutParams4;
                        iM152 = C0014.m221(str2);
                        layoutParams4 = layoutParams2;
                    } else {
                        iM152 = (C0017.f10 % C0013.f2) + 1752489;
                    }
                    break;
                case 1750631:
                    this.f3287O_0007.setLayoutParams(layoutParams3);
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 91;
                        iM152 = C0017.m657("ۥۡۦ");
                    } else {
                        str3 = "ۨۢۦ";
                        layoutParams = layoutParams5;
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1750819:
                    layoutParams5.width = (int) paint.measureText("宽设置子菜单的宽2");
                    iM152 = (C0016.f9 ^ C0014.f3) + 1752547;
                    break;
                case 1752521:
                    paint = this.f3304O_0028.getPaint();
                    if (C0016.m649() < 0) {
                        str4 = "ۥۤۥ";
                        iM152 = C0016.m643(str4);
                    } else {
                        str5 = "ۦۤۡ";
                        iM152 = C0015.m552(str5);
                    }
                    break;
                case 1752522:
                    if (this.f3304O_0028 != null) {
                        if (C0016.f9 <= 0) {
                            C0015.f6 = 14;
                            str4 = "۠ۧۡ";
                        } else {
                            str4 = "ۨ۠ۧ";
                        }
                        iM152 = C0016.m643(str4);
                    } else if ((C0014.f3 ^ (C0016.f9 % 1351)) <= 0) {
                        C0013.m114();
                        iM152 = C0013.m152("ۨۤۢ");
                    } else {
                        iM152 = (C0014.f3 - C0014.f3) + 56506;
                    }
                    break;
                case 1752614:
                    layoutParams3 = this.f3287O_0007.getLayoutParams();
                    if (C0013.f2 - (C0016.f9 / 7839) >= 0) {
                        C0016.f9 = 80;
                        iM152 = C0016.m643("ۣۢۦ");
                    } else {
                        str5 = "۟۟ۧ";
                        iM152 = C0015.m552(str5);
                    }
                    break;
                case 1753452:
                    this.f3286O_0010.setLayoutParams(layoutParams5);
                    if (C0015.f6 < 0) {
                        str4 = "۠ۢۧ";
                        iM152 = C0016.m643(str4);
                    } else {
                        C0013.f2 = 88;
                        layoutParams = layoutParams5;
                        str3 = "ۣۨۨ";
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1753481:
                    this.f3304O_0028.setTextSize(0, p_0023.O_0022.f1435O_0002 + i);
                    if (C0014.f3 / (C0013.f2 | 7644) >= 0) {
                        C0017.f10 = 26;
                        str = "ۨۢۦ";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = (C0015.f6 % C0017.f10) + 1753296;
                    }
                    break;
                case 1753571:
                    layoutParams4.width = (int) paint.measureText("宽设置子菜单的宽加长2");
                    iM152 = C0017.f10 % (C0015.f6 ^ 9664) <= 0 ? C0014.m221("ۦ۠ۦ") : C0017.m657("ۦۤۤ");
                    break;
                case 1753574:
                    this.f3288O_0012.setLayoutParams(layoutParams4);
                    iM152 = C0013.f2 >= 0 ? C0016.m643("ۥۤۥ") : (C0017.f10 * C0014.f3) ^ 1950953;
                    break;
                case 1755375:
                    int iO_0008 = p_0023.O_0018.O_0004().O_0008();
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 84;
                        iM152 = C0013.m152("ۦۤۤ");
                        i = iO_0008;
                    } else {
                        iM152 = C0015.f6 + C0014.f3 + 1753693;
                        i = iO_0008;
                    }
                    break;
                case 1755436:
                    layoutParams = this.f3286O_0010.getLayoutParams();
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 74;
                        iM152 = C0014.m221("ۥۡۥ");
                        layoutParams5 = layoutParams;
                    } else {
                        str3 = "ۣۨۨ";
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1755494:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O_0022() {
        int iM552 = C0015.m552("ۡۧۡ");
        p_0015.O_0001 o_0001 = null;
        Handler handler = null;
        while (true) {
            switch (iM552) {
                case 56575:
                    return;
                case 1748614:
                    iM552 = (C0014.f3 % C0014.f3) ^ 1748859;
                    continue;
                case 1748677:
                    handler.removeCallbacks(o_0001);
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 33;
                        iM552 = C0017.m657("ۡۧۡ");
                    }
                    break;
                case 1748859:
                    Handler handler2 = this.f3293O_0015;
                    if (C0013.m114() <= 0) {
                        iM552 = C0013.m152("ۨۧ");
                        handler = handler2;
                    } else {
                        iM552 = 1752855 + (C0013.f2 | C0013.f2);
                        handler = handler2;
                        continue;
                    }
                    break;
                case 1752461:
                    p_0015.O_0001 o_00012 = this.f3303O_0026;
                    if (C0014.f3 * (C0014.f3 - 534) <= 0) {
                        iM552 = C0013.m152("ۡ۟ۤ");
                        o_0001 = o_00012;
                    } else {
                        iM552 = C0013.m152("ۡۡۥ");
                        o_0001 = o_00012;
                        continue;
                    }
                    break;
                case 1755558:
                    handler.postDelayed(o_0001, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                    if (C0015.f6 / (C0016.f9 - 184) >= 0) {
                        C0014.f3 = 22;
                    } else {
                        iM552 = (C0017.f10 | C0015.f6) + 56578;
                    }
                    break;
                default:
                    continue;
            }
            iM552 = C0017.m657("ۨۦۤ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0030. Please report as an issue. */
    public final void O_0018(int i) {
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        int i4;
        LivePlayActivity livePlayActivity;
        String str2;
        int i5;
        String str3;
        Object obj;
        int i6;
        String str4;
        int i7;
        p_0033.O_0012 o_0012;
        p_0033.O_0005 o_0005;
        String str5;
        PopupWindow popupWindow;
        String str6;
        String str7;
        ArrayList arrayList5;
        String str8;
        p_0037.O_0057 o_0057;
        String str9;
        String str10;
        ArrayList arrayList6;
        p_0033.O_0009 o_0009;
        String str11;
        int i8 = 0;
        LivePlayActivity livePlayActivity2 = null;
        PopupWindow popupWindow2 = null;
        p_0033.O_0009 o_00092 = null;
        ArrayList arrayList7 = null;
        ArrayList arrayList8 = null;
        ArrayList arrayList9 = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        p_0037.O_0075 o_0075 = null;
        ArrayList arrayList10 = null;
        ArrayList arrayList11 = null;
        ArrayList arrayList12 = null;
        ArrayList arrayList13 = null;
        int i12 = 0;
        p_0033.O_0012 o_00122 = null;
        p_0033.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        int i13 = 0;
        int i14 = 0;
        p_0037.O_0057 o_00572 = null;
        Handler handler = null;
        p_0033.O_0012 o_00123 = null;
        int i15 = 0;
        int iM657 = C0017.m657("ۣ۠۠");
        while (true) {
            switch (iM657) {
                case 56322:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 34;
                        str = "ۨ۟ۥ";
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList13;
                        i3 = i12;
                        i4 = i13;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    } else {
                        iM657 = C0014.f3 + C0016.f9 + 1748759;
                        i14 = i13;
                    }
                    break;
                case 56359:
                case 1752580:
                    str10 = "ۡ۟ۤ";
                    iM657 = C0017.m657(str10);
                    break;
                case 56390:
                case 1748616:
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 48;
                        str3 = "ۥۧ۠";
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0013.f2 - C0017.f10) + 1753919;
                    }
                    break;
                case 56416:
                    this.f3292O_0011.update();
                    int visibility = livePlayActivity2.f2978O_0014.getVisibility();
                    Handler handler2 = this.f3293O_0015;
                    if ((C0013.f2 | (C0016.f9 % (-146))) >= 0) {
                        C0015.m553();
                        handler = handler2;
                        i15 = visibility;
                        iM657 = C0016.m643("ۤۢۦ");
                    } else {
                        handler = handler2;
                        i15 = visibility;
                        iM657 = (C0016.f9 - C0014.f3) + 1748053;
                    }
                    break;
                case 56545:
                    iM657 = (C0017.f10 ^ (C0015.f6 ^ (-7013))) <= 0 ? C0013.m152("ۢۢۢ") : C0016.m643("ۣۨ");
                    break;
                case 56571:
                    ((p_0033.O_0007) arrayList7.get(2)).f963O_0002 = arrayList13;
                    o_0057 = this.f3280O_0002;
                    o_0057.getClass();
                    if (C0017.f10 <= 0) {
                        str8 = "ۣۣ";
                        arrayList5 = arrayList11;
                        o_00572 = o_0057;
                        arrayList11 = arrayList5;
                        iM657 = C0017.m657(str8);
                    } else {
                        o_00572 = o_0057;
                        iM657 = (C0014.f3 ^ C0013.f2) + 1748608;
                    }
                    break;
                case 56572:
                    arrayList11.addAll(arrayList10);
                    o_0075.notifyDataSetChanged();
                    iM657 = (C0017.f10 | C0013.f2) + 1749708;
                    break;
                case 1746817:
                case 1750787:
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 83;
                        iM657 = C0014.m221("ۡۨۤ");
                    } else {
                        str2 = "ۥۣۥ";
                        livePlayActivity = livePlayActivity2;
                        i5 = i8;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    }
                    break;
                case 1746849:
                    break;
                case 1746905:
                    handler.post(livePlayActivity2.f3021O_0037);
                    if ((C0016.f9 | (C0014.f3 / 8506)) <= 0) {
                        C0014.f3 = 25;
                        popupWindow = popupWindow2;
                        popupWindow2 = popupWindow;
                        iM657 = C0013.m152("ۢۡۢ");
                    } else {
                        iM657 = (C0014.f3 / C0017.f10) + 1749791;
                    }
                    break;
                case 1746909:
                    livePlayActivity2.O_0012(true, this.f3292O_0011.getContentView());
                    if ((C0014.f3 ^ (C0016.f9 - 3407)) < 0) {
                        str11 = "ۣۣ";
                        iM657 = C0014.m221(str11);
                    } else {
                        C0015.m553();
                        str5 = "ۣۥۥ";
                        o_0012 = o_00122;
                        o_0005 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        o_00122 = o_0012;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                        iM657 = C0016.m643(str5);
                    }
                    break;
                case 1747648:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("۠۠ۨ");
                    } else {
                        str9 = "ۣۧۧ";
                        iM657 = C0013.m152(str9);
                    }
                    break;
                case 1747649:
                    if (C0017.f10 * (C0017.f10 | (-7034)) >= 0) {
                        iM657 = C0013.m152("ۣۢۧ");
                        i14 = i12;
                    } else {
                        iM657 = (C0017.f10 - C0014.f3) + 1748356;
                        i14 = i12;
                    }
                    break;
                case 1747653:
                    ArrayList arrayList14 = p_0037.O_0057.f1206O_0003;
                    arrayList14.clear();
                    arrayList14.addAll(arrayList7);
                    if (C0015.m553() < 0) {
                        str6 = "ۥۥ۟";
                        iM657 = C0015.m552(str6);
                    } else {
                        C0016.f9 = 56;
                        str9 = "ۣ۟ۥ";
                        iM657 = C0013.m152(str9);
                    }
                    break;
                case 1747683:
                    f3278O_0041 = i;
                    int iO_0007 = p_0023.O_0018.O_0004().O_0007();
                    livePlayActivity = this.f3279O_0001;
                    if (C0014.f3 > 0) {
                        str2 = "ۡۦۥ";
                        i5 = iO_0007;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    } else {
                        C0015.m553();
                        i8 = iO_0007;
                        str7 = "ۥۢۤ";
                        livePlayActivity2 = livePlayActivity;
                        iM657 = C0013.m152(str7);
                    }
                    break;
                case 1747688:
                    iM657 = (C0015.f6 ^ C0016.f9) + 1754402;
                    break;
                case 1747932:
                    if (i15 == 0 && livePlayActivity2.f3001O_0053) {
                        if (C0016.f9 <= 0) {
                            C0013.m114();
                            iM657 = C0015.m552("۟ۤۦ");
                        } else {
                            iM657 = (C0016.f9 | C0017.f10) + 1745946;
                        }
                    } else if ((C0016.f9 ^ (C0015.f6 - 1865)) >= 0) {
                        str10 = "ۤۧۦ";
                        iM657 = C0017.m657(str10);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) ^ 1749791;
                    }
                    break;
                case 1748614:
                    if (i14 < arrayList12.size()) {
                        o_0012 = new p_0033.O_0012();
                        o_0005 = (p_0033.O_0005) arrayList12.get(i14);
                        if ((C0016.f9 ^ (C0015.f6 - 1289)) >= 0) {
                            o_00122 = o_0012;
                            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                            iM657 = C0017.m657("ۤۥۧ");
                        } else {
                            str5 = "ۦۦۤ";
                            o_00122 = o_0012;
                            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0005;
                            iM657 = C0016.m643(str5);
                        }
                    } else if ((C0017.f10 ^ (C0015.f6 ^ (-7013))) <= 0) {
                    }
                    break;
                case 1748615:
                    o_00123.f965O_0002 = (String) arrayList8.get(i11);
                    arrayList9.add(o_00123);
                    i2 = i11 + 1;
                    if (C0016.f9 % (C0015.f6 * 5394) <= 0) {
                        C0017.m696();
                        i10 = i2;
                        iM657 = C0013.m152("ۢۥۧ");
                    } else {
                        arrayList = arrayList8;
                        arrayList2 = arrayList9;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        obj = "ۤۨ۟";
                        i6 = i2;
                        i10 = i6;
                        iM657 = C0015.m552(obj);
                    }
                    break;
                case 1748706:
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        str2 = "ۧ۠ۥ";
                        livePlayActivity = livePlayActivity2;
                        i5 = i8;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    } else {
                        iM657 = (C0015.f6 % C0015.f6) ^ 1747683;
                    }
                    break;
                case 1748832:
                    if (i8 != 2) {
                        if (C0013.f2 - (C0017.f10 - 6121) <= 0) {
                            C0014.m223();
                            iM657 = C0015.m552("۠ۢ");
                        } else {
                            str7 = "۟ۦۤ";
                            livePlayActivity = livePlayActivity2;
                            livePlayActivity2 = livePlayActivity;
                            iM657 = C0013.m152(str7);
                        }
                    } else if ((C0014.f3 | (C0017.f10 % (-1352))) <= 0) {
                        C0013.m114();
                        str6 = "ۥۣۦ";
                        iM657 = C0015.m552(str6);
                    } else {
                        iM657 = (C0013.f2 | C0015.f6) + 56673;
                    }
                    break;
                case 1749571:
                    LivePlayActivity.O_0082.f3281O_0003.O_0001(LivePlayActivity.f2958O_0069.f3097O_0043.f945O_0008, true, true);
                    if (C0013.f2 >= 0) {
                        C0013.f2 = 68;
                        iM657 = C0013.m152("۟ۦ۠");
                    } else {
                        str = "ۥۣۥ";
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList13;
                        i3 = i12;
                        i4 = i14;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    }
                    break;
                case 1749635:
                    if (popupWindow2.isShowing()) {
                        iM657 = C0016.f9 <= 0 ? C0015.m552("ۡۦۥ") : C0017.m657("ۦۣۤ");
                    } else {
                        popupWindow = popupWindow2;
                        if (C0017.f10 <= 0) {
                            C0016.f9 = 89;
                            str11 = "ۣۣۡ";
                            popupWindow2 = popupWindow;
                            iM657 = C0014.m221(str11);
                        } else {
                            popupWindow2 = popupWindow;
                            iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                        }
                    }
                    break;
                case 1749641:
                    arrayList = o_00092.f943O_0005;
                    arrayList2 = new ArrayList();
                    i9 = 0;
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        i2 = i10;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        obj = "ۤۨ۟";
                        i6 = i2;
                        i10 = i6;
                        iM657 = C0015.m552(obj);
                    } else {
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        iM657 = (C0015.f6 / C0016.f9) + 1751687;
                    }
                    break;
                case 1749764:
                    if (C0013.f2 - (C0013.f2 - 9253) <= 0) {
                        str4 = "ۨۤ";
                        i7 = i11;
                        iM657 = C0015.m552(str4);
                        i11 = i7;
                    } else {
                        iM657 = (C0017.f10 % C0017.f10) ^ 1752580;
                    }
                    break;
                case 1749791:
                    this.f3292O_0011.showAtLocation(livePlayActivity2.f2970O_0003, 8388629, 0, 0);
                    popupWindow = LivePlayActivity.f2958O_0069.f3089O_0025;
                    if (popupWindow != null) {
                        popupWindow2 = popupWindow;
                        iM657 = C0013.m152("ۢۡۢ");
                    } else if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        str11 = "ۣۣۡ";
                        popupWindow2 = popupWindow;
                        iM657 = C0014.m221(str11);
                    } else {
                        popupWindow2 = popupWindow;
                        iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                    }
                    break;
                case 1750632:
                    if ((C0016.f9 ^ (C0015.f6 - 1865)) >= 0) {
                        str10 = "ۤۧۦ";
                        iM657 = C0017.m657(str10);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) ^ 1749791;
                    }
                    break;
                case 1750692:
                    if ((C0016.f9 | (C0014.f3 ^ (-8143))) >= 0) {
                        C0014.f3 = 48;
                    } else {
                        iM657 = (C0013.f2 + C0014.f3) ^ 56559;
                    }
                    break;
                case 1750723:
                    if ((C0014.f3 | (C0017.f10 % (-1352))) <= 0) {
                        C0013.m114();
                        str6 = "ۥۣۦ";
                        iM657 = C0015.m552(str6);
                    } else {
                        iM657 = (C0013.f2 | C0015.f6) + 56673;
                    }
                    break;
                case 1751592:
                    o_0075.getClass();
                    arrayList5 = p_0037.O_0075.f1210O_0003;
                    arrayList5.clear();
                    str8 = "ۨۤ";
                    o_0057 = o_00572;
                    o_00572 = o_0057;
                    arrayList11 = arrayList5;
                    iM657 = C0017.m657(str8);
                    break;
                case 1751686:
                    if (C0017.f10 + C0015.f6 + 6019 > 0) {
                        str4 = "ۥۧۢ";
                        i7 = i9;
                        iM657 = C0015.m552(str4);
                        i11 = i7;
                    } else {
                        C0017.f10 = 88;
                        i11 = i9;
                        iM657 = C0016.m643("ۣۨۥ");
                    }
                    break;
                case 1751771:
                    if ((C0014.f3 ^ (C0015.f6 / 5763)) <= 0) {
                        iM657 = C0014.m221("ۣۨ");
                        i11 = i10;
                    } else {
                        iM657 = (C0013.f2 - C0014.f3) ^ (-1750297);
                        i11 = i10;
                    }
                    break;
                case 1752551:
                    O_0022();
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM657 = C0013.m152("ۥۧۢ");
                    } else {
                        str3 = "۟ۤۦ";
                        iM657 = C0016.m643(str3);
                    }
                    break;
                case 1752583:
                    arrayList3 = p_0051.O_0001.O_0002().f882O_0003;
                    arrayList4 = new ArrayList();
                    i3 = 0;
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = 0;
                        iM657 = C0016.m643("ۨۤ۠");
                    } else {
                        str = "۠۟۠";
                        i4 = i14;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    }
                    break;
                case 1752639:
                    o_00572.notifyDataSetChanged();
                    O_0016(0);
                    this.f3283O_0005.O_0006(0);
                    if ((C0015.f6 ^ (C0017.f10 ^ (-3410))) <= 0) {
                        C0013.m114();
                        iM657 = C0014.m221("ۣۤۥ");
                    } else {
                        livePlayActivity = livePlayActivity2;
                        str7 = "ۥۢۤ";
                        livePlayActivity2 = livePlayActivity;
                        iM657 = C0013.m152(str7);
                    }
                    break;
                case 1752704:
                    if (i11 < arrayList8.size()) {
                        p_0033.O_0012 o_00124 = new p_0033.O_0012();
                        o_00124.f964O_0001 = i11;
                        o_00123 = o_00124;
                        iM657 = C0014.f3 + C0015.f6 + 1748827;
                    } else {
                        iM657 = (C0015.f6 ^ C0016.f9) + 1754402;
                    }
                    break;
                case 1753448:
                    arrayList6 = arrayList7;
                    o_0009 = o_00092;
                    arrayList7 = arrayList6;
                    o_00092 = o_0009;
                    iM657 = (C0017.f10 * C0015.f6) ^ (-1247228);
                    break;
                case 1753543:
                    handler.post(LivePlayActivity.f2958O_0069.f3106O_0057);
                    if ((C0015.f6 ^ (C0015.f6 | (-1772))) <= 0) {
                        C0014.f3 = 34;
                        iM657 = C0014.m221("ۢۡۨ");
                    } else {
                        iM657 = C0016.m643("ۣۨۥ");
                    }
                    break;
                case 1753636:
                    String str12 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f912O_0002;
                    o_00122.f964O_0001 = i14;
                    o_00122.f965O_0002 = str12;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 71;
                        iM657 = C0015.m552("ۡۨ");
                    } else {
                        iM657 = (C0017.f10 % C0013.f2) + 1755459;
                    }
                    break;
                case 1753701:
                    ((p_0033.O_0007) arrayList7.get(0)).f963O_0002 = arrayList9;
                    o_0075 = LivePlayActivity.O_0082.f3281O_0003;
                    arrayList10 = ((p_0033.O_0007) arrayList7.get(0)).f963O_0002;
                    obj = "ۤۢۦ";
                    i6 = i10;
                    i10 = i6;
                    iM657 = C0015.m552(obj);
                    break;
                case 1755342:
                    popupWindow = popupWindow2;
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        str11 = "ۣۣۡ";
                        popupWindow2 = popupWindow;
                        iM657 = C0014.m221(str11);
                    } else {
                        popupWindow2 = popupWindow;
                        iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                    }
                    break;
                case 1755466:
                    o_0009 = LivePlayActivity.f2958O_0069.f3097O_0043;
                    arrayList6 = livePlayActivity2.f2972O_0005;
                    if (o_0009 != null) {
                        arrayList7 = arrayList6;
                        o_00092 = o_0009;
                        iM657 = (C0017.f10 * C0015.f6) ^ (-1247228);
                    } else if (C0017.m696() <= 0) {
                        arrayList7 = arrayList6;
                        o_00092 = o_0009;
                        iM657 = C0014.m221("۟ۦۤ");
                    } else {
                        arrayList7 = arrayList6;
                        o_00092 = o_0009;
                        iM657 = (C0013.f2 % C0017.f10) + 1748042;
                    }
                    break;
                case 1755492:
                    o_00122.f966O_0003 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f915O_0005;
                    arrayList13.add(o_00122);
                    i13 = i14 + 1;
                    if ((C0015.f6 | (C0017.f10 / (-8761))) >= 0) {
                        C0017.f10 = 3;
                        iM657 = C0014.m221("ۦ۠ۢ");
                    } else {
                        iM657 = (C0017.f10 % C0017.f10) ^ 56322;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    public final void O_0021() {
        String str;
        O_0061 o_0061;
        O_0061 o_00612 = null;
        int iM643 = C0016.m643("۠ۡۥ");
        while (true) {
            switch (iM643) {
                case 1746942:
                    o_0061 = this.f3302O_0031;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠۠ۡ");
                        o_00612 = o_0061;
                    } else {
                        iM643 = C0017.m657("ۣ۠ۧ");
                        o_00612 = o_0061;
                    }
                    break;
                case 1747681:
                    this.f3302O_0031.f3191O_0003.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۡۢۢ");
                    } else {
                        iM643 = C0013.m152("ۤۦۢ");
                    }
                    break;
                case 1747716:
                    if (this.f3302O_0031 != null) {
                        if ((C0016.f9 ^ (C0013.f2 * 7931)) >= 0) {
                            C0013.m114();
                            iM643 = C0014.m221("۠ۥ");
                        } else {
                            iM643 = (C0017.f10 % C0013.f2) + 1747648;
                        }
                    } else if (C0017.f10 > 0) {
                        str = "ۤۦۨ";
                        iM643 = C0014.m221(str);
                    } else {
                        C0017.f10 = 2;
                        iM643 = C0014.m221("۟ۧۦ");
                    }
                    break;
                case 1747900:
                    if (o_00612.f3194O_0009.f3026O_0091 == 5) {
                        if (C0013.f2 >= 0) {
                            str = "ۤۧۤ";
                            iM643 = C0014.m221(str);
                        } else {
                            iM643 = (C0014.f3 * C0017.f10) + 1291354;
                        }
                    } else if (C0017.f10 * (C0013.f2 % (-3100)) < 0) {
                        iM643 = C0016.m643("ۡۢۢ");
                    } else {
                        C0017.m696();
                        o_0061 = o_00612;
                        iM643 = C0017.m657("ۣ۠ۧ");
                        o_00612 = o_0061;
                    }
                    break;
                case 1748705:
                    o_00612.f3189O_0001.setText("");
                    iM643 = (C0017.f10 / C0016.f9) ^ 1755587;
                    break;
                case 1748797:
                    if (C0013.f2 >= 0) {
                        str = "ۤۧۤ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) + 1291354;
                    }
                    break;
                case 1751712:
                    this.f3302O_0031.show();
                    iM643 = C0014.m221("۟ۧۦ");
                    break;
                case 1751718:
                    this.f3302O_0031 = new O_0061(this.f3279O_0001);
                    if (C0013.f2 / (C0013.f2 - 5440) != 0) {
                        C0017.f10 = 21;
                        iM643 = C0014.m221("ۨۡۤ");
                    } else {
                        str = "۠۠ۡ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1751779:
                    iM643 = C0016.m649() >= 0 ? C0015.m552("ۦۢ") : (C0014.f3 / C0015.f6) ^ 1747716;
                    break;
                case 1753577:
                    break;
                case 1755403:
                    if ((C0016.f9 ^ (C0013.f2 * 7931)) >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠ۥ");
                    } else {
                        iM643 = (C0017.f10 % C0013.f2) + 1747648;
                    }
                    break;
                case 1755586:
                    o_00612.f3190O_0002.setText("");
                    iM643 = C0015.m553() >= 0 ? C0017.m657("۠ۡۥ") : (C0016.f9 % C0017.f10) + 1753135;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000c. Please report as an issue. */
    public final void O_0019() {
        String str;
        O_0045 o_0045;
        String str2;
        CustomRecyclerView customRecyclerView;
        String str3;
        CustomRecyclerView customRecyclerView2 = null;
        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = null;
        int i = 0;
        int iM221 = C0014.m221("ۢۤۢ");
        while (true) {
            switch (iM221) {
                case 1746752:
                    if (o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3202O_0009.f3026O_0091 == 2) {
                        iM221 = (C0016.f9 | C0016.f9) ^ 1746655;
                    } else {
                        if (C0015.f6 * (C0015.f6 - 8015) <= 0) {
                            C0013.f2 = 67;
                            str3 = "ۥ۟ۧ";
                        } else {
                            str3 = "ۣۨۡ";
                        }
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1746787:
                    customRecyclerView2.O_0006(i);
                    if ((C0017.f10 ^ (C0015.f6 / (-1874))) <= 0) {
                        iM221 = C0015.m552("ۢۥۣ");
                    } else {
                        str3 = "ۥ۟ۧ";
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1746789:
                    p_0023.O_0018.O_0004().getClass();
                    if ((C0013.f2 | (C0014.f3 + 267)) >= 0) {
                        C0013.m114();
                        iM221 = C0017.m657("ۨۨ۟");
                    } else {
                        iM221 = C0014.m221("ۥۡۡ");
                    }
                    break;
                case 1746938:
                    o_0045 = this.f3298O_0021;
                    str = "۟ۡۢ";
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o_0045;
                    iM221 = C0015.m552(str);
                    break;
                case 1747713:
                    this.f3298O_0021.show();
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 65;
                        iM221 = C0015.m552("ۨ۟ۥ");
                    } else {
                        customRecyclerView = customRecyclerView2;
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0017.m657("۟ۧۢ");
                    }
                    break;
                case 1749571:
                    this.f3298O_0021 = new O_0045(this.f3279O_0001);
                    if ((C0017.f10 | (C0017.f10 * 7754)) <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۧۤۦ");
                    } else {
                        str2 = "۠ۡۢ";
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1749728:
                    if (this.f3298O_0021 == null) {
                        if (C0015.f6 + (C0014.f3 / (-1673)) >= 0) {
                            C0017.m696();
                            iM221 = C0013.m152("ۣ۠ۢ");
                        } else {
                            iM221 = C0014.f3 + C0013.f2 + 1749402;
                        }
                    } else if (C0016.f9 <= 0) {
                        str2 = "ۡۥۣ";
                        iM221 = C0015.m552(str2);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1746808;
                    }
                    break;
                case 1749760:
                    break;
                case 1750565:
                    break;
                case 1750568:
                    customRecyclerView = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3201O_0005;
                    if (C0015.f6 * (C0017.f10 | 795) >= 0) {
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0017.m657("۟ۧۢ");
                    } else {
                        customRecyclerView2 = customRecyclerView;
                        iM221 = (C0014.f3 * C0015.f6) + 2190862;
                    }
                    break;
                case 1750780:
                    if ((C0017.f10 ^ (C0014.f3 ^ 5316)) <= 0) {
                        C0016.m649();
                        str = "ۦۣۡ";
                        o_0045 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                    } else {
                        str = "ۢۤۢ";
                        o_0045 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                    }
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o_0045;
                    iM221 = C0015.m552(str);
                    break;
                case 1752461:
                    customRecyclerView2.setSelection(i);
                    if ((C0014.f3 | (C0017.f10 ^ 1856)) <= 0) {
                        C0013.m114();
                        iM221 = C0016.m643("۟ۢۦ");
                    } else {
                        iM221 = (C0017.f10 | C0016.f9) + 1748801;
                    }
                    break;
                case 1752517:
                    int iIntValue = ((Integer) Hawk.get("UaSelected", 0)).intValue();
                    if (C0015.f6 / (C0016.f9 % (-7391)) >= 0) {
                    }
                    i = iIntValue;
                    iM221 = C0017.m657("ۣ۠ۥ");
                    break;
                case 1754537:
                    iM221 = customRecyclerView2 != null ? C0017.f10 + C0015.f6 + 1755569 : (C0017.f10 * C0015.f6) + 2386035;
                    break;
                case 1754662:
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3198O_0002.setText("");
                    str2 = "۟ۢۨ";
                    iM221 = C0015.m552(str2);
                    break;
                case 1755342:
                    if (C0016.f9 <= 0) {
                        str2 = "ۡۥۣ";
                        iM221 = C0015.m552(str2);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1746808;
                    }
                    break;
                case 1755402:
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3197O_0001.setText("");
                    if (C0015.f6 + (C0013.f2 * (-7662)) <= 0) {
                        C0014.f3 = 25;
                        iM221 = C0014.m221("ۧۨۧ");
                    } else {
                        str = "ۧۨۧ";
                        o_0045 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o_0045;
                        iM221 = C0015.m552(str);
                    }
                    break;
                case 1755435:
                    iM221 = (C0016.f9 | C0016.f9) ^ 1746655;
                    break;
                case 1755615:
                    if (!o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3200O_0006.isEmpty()) {
                        iM221 = (C0017.f10 - C0017.f10) ^ 1746787;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        PopupWindow popupWindow = null;
        int iM657 = C0017.m657("ۦۨ");
        while (true) {
            switch (iM657) {
                case 56327:
                    iM657 = C0017.m657("ۥۤ");
                    break;
                case 56479:
                    break;
                case 56514:
                    if (view.getId() != R.id.mPoPuLayout) {
                        iM657 = C0017.m657("ۥۤ");
                    } else {
                        str2 = "ۨۨۡ";
                        iM657 = C0015.m552(str2);
                    }
                    break;
                case 1747685:
                    iM657 = (C0017.f10 % C0014.f3) + 56256;
                    break;
                case 1748892:
                    if (!popupWindow.isShowing()) {
                        iM657 = C0017.m657("ۥۤ");
                    } else {
                        if (C0016.f9 - (C0016.f9 - 3527) <= 0) {
                            C0014.m223();
                            str2 = "ۧۦۣ";
                        } else {
                            str2 = "ۣۨۦ";
                        }
                        iM657 = C0015.m552(str2);
                    }
                    break;
                case 1750817:
                    this.f3292O_0011.dismiss();
                    if (C0017.f10 / (C0014.f3 + 1426) != 0) {
                        C0015.f6 = 67;
                        str = "ۣۡۨ";
                    } else {
                        str = "ۥۤ";
                    }
                    iM657 = C0015.m552(str);
                    break;
                case 1754596:
                    if (popupWindow == null) {
                        iM657 = C0017.m657("ۥۤ");
                    } else if (C0015.f6 % (C0016.f9 / TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS) >= 0) {
                        C0017.f10 = 66;
                        iM657 = C0015.m552("ۥۤ");
                    } else {
                        str = "ۣۡۨ";
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1755617:
                    popupWindow = this.f3292O_0011;
                    if (C0015.f6 - (C0014.f3 + 7321) >= 0) {
                        C0017.m696();
                        iM657 = C0017.m657("ۦۨ");
                    } else {
                        str2 = "ۧۦۣ";
                        iM657 = C0015.m552(str2);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:571:0x0b1c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0a06 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0b37 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0777 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x08ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0b61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0516 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x09fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0b01 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x04a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0af3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x076e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x050d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0aa9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x0a99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x06ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:0x069e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x07eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x07dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0b2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:0x0808 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:0x07fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x09d6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:270:0x07d1. Please report as an issue. */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        int i4;
        int i5;
        int i6;
        String str4;
        String str5;
        String str6;
        int i7;
        int i8;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        int i9;
        String str16;
        String str17;
        int i10;
        int i11;
        p_0037.O_0033 o_0033;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = null;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int iM552 = C0015.m552("ۢۦ۠");
        while (true) {
            switch (iM552) {
                case 56296:
                    if (C0016.m649() < 0) {
                        str12 = "ۥۥۦ";
                        iM552 = C0016.m643(str12);
                    } else {
                        iM552 = (C0014.f3 / C0013.f2) + 1748617;
                    }
                    break;
                case 56328:
                    if ((C0016.f9 ^ (C0015.f6 % (-9275))) >= 0) {
                        C0014.m223();
                        str20 = "ۤۨۧ";
                        iM552 = C0014.m221(str20);
                    } else {
                        iM552 = (C0015.f6 ^ C0016.f9) ^ (-1749409);
                    }
                    break;
                case 56357:
                    i4 = i16;
                    if (C0016.f9 > 0) {
                        str12 = "ۨ۟ۡ";
                        i16 = i4;
                        iM552 = C0016.m643(str12);
                    } else {
                        C0016.m649();
                        str3 = "ۦۧۢ";
                        i16 = i4;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 56542:
                    i3 = i12;
                    if (C0014.f3 - (C0015.f6 | 638) <= 0) {
                        C0017.f10 = 82;
                        str19 = "۠ۦ۠";
                        i12 = i3;
                        iM552 = C0013.m152(str19);
                    } else {
                        i12 = i3;
                        iM552 = 1748736 ^ (C0016.f9 / C0015.f6);
                    }
                    break;
                case 1746688:
                case 1747904:
                    if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    } else {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1746718:
                    if (C0015.m553() < 0) {
                        C0014.f3 = 35;
                        str14 = "ۥۨۧ";
                        iM552 = C0015.m552(str14);
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                    }
                    break;
                case 1746786:
                    return true;
                case 1746811:
                    if (i13 == 6) {
                        i2 = i13;
                        if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                            C0017.m696();
                            str7 = "ۣ۟ۡ";
                            i13 = i2;
                            iM552 = C0017.m657(str7);
                        } else {
                            i13 = i2;
                            iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                        }
                    } else {
                        str2 = "ۨۢ۠";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1746820:
                case 1747927:
                    if ((C0014.f3 ^ (C0017.f10 ^ 8069)) <= 0) {
                        C0016.f9 = 17;
                        iM552 = C0015.m552("ۢ۠ۥ");
                    } else {
                        iM552 = C0014.f3 + C0014.f3 + 1746523;
                    }
                    break;
                case 1746845:
                    i9 = f3277O_0038;
                    if (i9 != -1) {
                        str16 = C0014.f3 <= 0 ? "ۣۦۤ" : "۠۠ۢ";
                        i23 = i9;
                        iM552 = C0013.m152(str16);
                    } else if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                        C0014.f3 = 57;
                        i23 = i9;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        i23 = i9;
                        iM552 = 1754190 + (C0016.f9 % C0015.f6);
                    }
                    break;
                case 1746851:
                    this.f3281O_0003.notifyItemChanged(f3276O_0030);
                    this.f3281O_0003.O_0002(f3276O_0030);
                    i8 = O_0029;
                    if (i8 == 1 || i8 == 6) {
                        if (C0014.m223() <= 0) {
                            C0014.f3 = 92;
                            i21 = i8;
                            iM552 = C0014.m221("ۤۡ");
                        } else {
                            i21 = i8;
                            iM552 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                        }
                    } else if ((C0015.f6 | (C0017.f10 ^ (-3793))) >= 0) {
                        C0017.f10 = 47;
                        i21 = i8;
                        iM552 = C0017.m657("ۦۦ۟");
                    } else {
                        i21 = i8;
                        iM552 = (C0014.f3 / C0017.f10) + 1748896;
                    }
                    break;
                case 1746879:
                    return true;
                case 1746937:
                    O_0029 = 0;
                    p_0037.O_0057 o_0057 = this.f3280O_0002;
                    o_0057.notifyItemChanged(o_0057.getItemCount() - 1);
                    str6 = "ۢۧۥ";
                    iM552 = C0017.m657(str6);
                    break;
                case 1746938:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 90;
                        iM552 = C0013.m152("ۣۥ۠");
                    } else {
                        iM552 = (C0015.f6 / C0015.f6) + 1751711;
                    }
                    break;
                case 1746943:
                    f3278O_0041 = 2;
                    f3277O_0038 = 0;
                    this.f3282O_0006.notifyItemChanged(0);
                    iM552 = C0013.f2 + C0013.f2 + 1755197;
                    break;
                case 1746974:
                    f3277O_0038 = 0;
                    p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3 = this.f3282O_0006;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3.notifyItemChanged(o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3.getItemCount() - 1);
                    iM552 = C0014.m221("ۣۦۨ");
                    break;
                case 1747649:
                    this.f3280O_0002.notifyItemChanged(O_0029);
                    O_0016(O_0029);
                    iM552 = (C0014.f3 ^ C0017.f10) + 1755201;
                    break;
                case 1747654:
                    switch (i) {
                        case 19:
                            if (C0015.f6 / (C0017.f10 * (-2901)) == 0) {
                                iM552 = (C0015.f6 | C0016.f9) + 1748359;
                            } else {
                                C0016.m649();
                                iM552 = C0017.m657("ۣ۠۠");
                            }
                            break;
                        case 20:
                            if (C0013.f2 % (C0014.f3 * (-604)) >= 0) {
                                str20 = "ۢ۟ۥ";
                                iM552 = C0014.m221(str20);
                            } else {
                                str15 = "ۣۢ۟";
                                iM552 = C0014.m221(str15);
                            }
                            break;
                        case 21:
                            if (C0016.m649() < 0) {
                                iM552 = (C0014.f3 / C0013.f2) + 1748617;
                            } else {
                                str12 = "ۥۥۦ";
                                iM552 = C0016.m643(str12);
                            }
                            break;
                        case 22:
                            iM552 = (C0014.f3 - C0013.f2) + 1750791;
                            break;
                        case 23:
                            if (C0015.m553() < 0) {
                                iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                            } else {
                                C0014.f3 = 35;
                                str14 = "ۥۨۧ";
                                iM552 = C0015.m552(str14);
                            }
                            break;
                        default:
                            if (C0013.f2 + (C0016.f9 * 3642) > 0) {
                                iM552 = (C0013.f2 | C0015.f6) + 1754759;
                            } else {
                                C0016.f9 = 63;
                                iM552 = C0016.m643("ۦۤۨ");
                            }
                            break;
                    }
                    break;
                case 1747655:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.notifyItemChanged(i18);
                    iM552 = C0017.f10 + C0017.f10 + 1751772;
                    break;
                case 1747681:
                    i6 = i24;
                    i24 = i6;
                    iM552 = (-1750781) ^ (C0017.f10 / C0015.f6);
                    break;
                case 1747682:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2.notifyItemChanged(i23);
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        iM552 = C0015.m552("ۤۨ۟");
                    } else {
                        iM552 = (C0015.f6 | C0014.f3) ^ (-1754893);
                    }
                    break;
                case 1747749:
                    return true;
                case 1747842:
                    i7 = f3278O_0041;
                    if (i7 == 0) {
                        int i25 = f3276O_0030;
                        if (i25 <= 0) {
                            i20 = i7;
                            iM552 = 1749310 + (C0015.f6 ^ C0016.f9);
                        } else {
                            f3276O_0030 = i25 - 1;
                            this.f3281O_0003.notifyItemChanged(i25);
                            this.f3284O_0009.O_0003(f3276O_0030);
                            if ((C0015.f6 ^ (C0016.f9 + 14)) < 0) {
                                str9 = "۟ۧۢ";
                                i20 = i7;
                                iM552 = C0014.m221(str9);
                            } else {
                                C0013.f2 = 71;
                                i20 = i7;
                                iM552 = C0014.m221("ۦۨۨ");
                            }
                        }
                    } else if (C0014.f3 * (C0015.f6 | (-7275)) >= 0) {
                        C0015.m553();
                        str21 = "ۦ۠ۧ";
                        i20 = i7;
                        iM552 = C0017.m657(str21);
                    } else {
                        i20 = i7;
                        iM552 = 1748487 + (C0014.f3 - C0015.f6);
                    }
                    break;
                case 1747865:
                    if (C0015.f6 - (C0016.f9 ^ 5140) >= 0) {
                        C0013.m114();
                        str13 = "ۤۨ";
                        iM552 = C0014.m221(str13);
                    } else {
                        iM552 = (C0017.f10 - C0017.f10) + 1746974;
                    }
                    break;
                case 1748609:
                    f3276O_0030 = this.f3281O_0003.getItemCount() - 1;
                    this.f3281O_0003.notifyItemChanged(0);
                    iM552 = (C0013.f2 * C0013.f2) ^ 1632448;
                    break;
                case 1748616:
                    i5 = f3278O_0041;
                    if (i5 == 1) {
                        f3278O_0041 = i5 - 1;
                        i15 = O_0029;
                        if (i15 == 1 || i15 == 6) {
                            if (C0017.f10 / (C0016.f9 ^ 3418) != 0) {
                                C0016.f9 = 23;
                                str22 = "۠۠ۥ";
                                i14 = i5;
                                iM552 = C0015.m552(str22);
                            } else {
                                i14 = i5;
                                iM552 = 1755588 ^ (C0015.f6 / C0017.f10);
                            }
                        } else if (C0017.m696() <= 0) {
                            i14 = i5;
                            iM552 = C0013.m152("ۢۡۥ");
                        } else {
                            i14 = i5;
                            iM552 = 1754622 + (C0014.f3 ^ C0016.f9);
                        }
                    } else {
                        str19 = "ۨ۠ۡ";
                        i14 = i5;
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1748617:
                    i5 = i14;
                    str19 = "ۨ۠ۡ";
                    i14 = i5;
                    iM552 = C0013.m152(str19);
                    break;
                case 1748642:
                    str15 = "ۨۧۨ";
                    iM552 = C0014.m221(str15);
                    break;
                case 1748643:
                    this.f3281O_0003.notifyItemChanged(f3276O_0030);
                    iM552 = (C0015.f6 / C0016.f9) + 1746787;
                    break;
                case 1748736:
                    if (i12 == 2) {
                        f3278O_0041 = 0;
                        this.f3282O_0006.notifyItemChanged(f3277O_0038);
                        if (C0016.f9 <= 0) {
                            C0015.m553();
                            iM552 = C0014.m221("ۦۣۨ");
                        } else {
                            iM552 = (C0013.f2 / C0014.f3) + 1748643;
                        }
                    } else if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    } else {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1748737:
                    if (C0013.f2 % (C0014.f3 * (-604)) >= 0) {
                        str20 = "ۢ۟ۥ";
                        iM552 = C0014.m221(str20);
                    } else {
                        str15 = "ۣۢ۟";
                        iM552 = C0014.m221(str15);
                    }
                    break;
                case 1748740:
                    O_0005(f3276O_0030);
                    if (C0017.f10 / (C0017.f10 - 6980) != 0) {
                        C0016.f9 = 13;
                        iM552 = C0016.m643("ۥۥۢ");
                    } else {
                        iM552 = C0013.m152("ۡ۠ۡ");
                    }
                    break;
                case 1748770:
                case 1749579:
                case 1755468:
                    i9 = i23;
                    if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                        C0014.f3 = 57;
                        i23 = i9;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        i23 = i9;
                        iM552 = 1754190 + (C0016.f9 % C0015.f6);
                    }
                    break;
                case 1748773:
                    iM552 = C0013.m152("۟ۧۧ");
                    break;
                case 1748835:
                    str12 = "ۤۥۥ";
                    iM552 = C0016.m643(str12);
                    break;
                case 1748858:
                case 1754445:
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۥۨ");
                    } else {
                        iM552 = (C0014.f3 - C0013.f2) + 1750784;
                    }
                    break;
                case 1748896:
                    if (i21 != 8) {
                        i9 = i23;
                        if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                            C0014.f3 = 57;
                            i23 = i9;
                            iM552 = C0016.m643("۟ۤۦ");
                        } else {
                            i23 = i9;
                            iM552 = 1754190 + (C0016.f9 % C0015.f6);
                        }
                    } else if (C0015.f6 - (C0017.f10 / 3545) >= 0) {
                        str10 = "ۣ۠ۡ";
                        iM552 = C0013.m152(str10);
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) + 1750855;
                    }
                    break;
                case 1749576:
                    i4 = f3278O_0041;
                    if (i4 == 0) {
                        int i26 = f3276O_0030;
                        if (i26 < this.f3281O_0003.getItemCount() - 1) {
                            f3276O_0030++;
                            this.f3281O_0003.notifyItemChanged(i26);
                            this.f3284O_0009.O_0003(f3276O_0030);
                            if (C0015.f6 * (C0014.f3 | (-66)) <= 0) {
                                C0017.m696();
                                i16 = i4;
                                iM552 = C0016.m643("ۨۧۨ");
                            } else {
                                str2 = "ۢۡ۠";
                                i16 = i4;
                                iM552 = C0016.m643(str2);
                            }
                        } else if (C0016.f9 > 0) {
                            C0016.m649();
                            str3 = "ۦۧۢ";
                            i16 = i4;
                            iM552 = C0017.m657(str3);
                        } else {
                            str12 = "ۨ۟ۡ";
                            i16 = i4;
                            iM552 = C0016.m643(str12);
                        }
                    } else if (C0017.f10 - (C0014.f3 - 9162) <= 0) {
                        C0017.f10 = 19;
                        str18 = "ۦۤۢ";
                        i16 = i4;
                        iM552 = C0015.m552(str18);
                    } else {
                        i16 = i4;
                        iM552 = 2191787 + (C0015.f6 * C0014.f3);
                    }
                    break;
                case 1749633:
                    if (C0015.m553() >= 0) {
                        iM552 = C0016.m643("ۧ۟ۦ");
                    } else {
                        str18 = "ۣۨۨ";
                        iM552 = C0015.m552(str18);
                    }
                    break;
                case 1749638:
                    this.f3285O_0008.O_0006(f3277O_0038);
                    iM552 = C0013.f2 >= 0 ? C0014.m221("ۧۡۧ") : (C0016.f9 ^ C0017.f10) + 1753729;
                    break;
                case 1749640:
                    return true;
                case 1749671:
                case 1755498:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 40;
                        str23 = "ۤۢۤ";
                        iM552 = C0017.m657(str23);
                    } else {
                        iM552 = C0017.f10 + C0016.f9 + 1750393;
                    }
                    break;
                case 1749763:
                case 1753605:
                    iM552 = (C0015.f6 ^ C0013.f2) ^ 1753326;
                    break;
                case 1749787:
                    f3277O_0038 = this.f3282O_0006.getItemCount() - 1;
                    this.f3282O_0006.notifyItemChanged(0);
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 63;
                        iM552 = C0017.m657("ۣۨۧ");
                    } else {
                        i5 = i14;
                        i14 = i5;
                        iM552 = C0013.m152("ۢۡۥ");
                    }
                    break;
                case 1749788:
                    if (keyEvent.getAction() == 0) {
                        if (i != 66) {
                            iM552 = (C0014.f3 / C0014.f3) + 1747653;
                        } else if (C0015.m553() < 0) {
                            C0014.f3 = 35;
                            str14 = "ۥۨۧ";
                            iM552 = C0015.m552(str14);
                        } else {
                            iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                        }
                    } else if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۥۨ");
                    } else {
                        iM552 = (C0014.f3 - C0013.f2) + 1750784;
                    }
                    break;
                case 1749823:
                case 1751557:
                    if (C0014.f3 <= 0) {
                        str4 = "ۣۡ۠";
                        iM552 = C0016.m643(str4);
                    } else {
                        iM552 = (C0013.f2 - C0014.f3) + 1755341;
                    }
                    break;
                case 1749824:
                    this.f3283O_0005.O_0006(O_0029);
                    str22 = "ۥۨۨ";
                    iM552 = C0015.m552(str22);
                    break;
                case 1749825:
                    if (i20 == 1) {
                        int i27 = O_0029;
                        if (i27 > 0) {
                            O_0029 = i27 - 1;
                            this.f3280O_0002.notifyItemChanged(i27);
                            this.f3283O_0005.O_0003(O_0029);
                            if (C0017.m696() <= 0) {
                                C0017.m696();
                                iM552 = C0017.m657("ۥۥۤ");
                            } else {
                                iM552 = C0016.m643("ۥۥۢ");
                            }
                        } else if (C0013.f2 >= 0) {
                            C0016.f9 = 33;
                            str6 = "ۡ۠ۦ";
                            iM552 = C0017.m657(str6);
                        } else {
                            iM552 = (C0014.f3 - C0017.f10) + 1750794;
                        }
                    } else {
                        str12 = "ۤۥۥ";
                        iM552 = C0016.m643(str12);
                    }
                    break;
                case 1749826:
                    iM552 = (C0014.f3 | C0016.f9) + 1749763;
                    break;
                case 1749851:
                    iM552 = (C0014.f3 - C0013.f2) + 1750791;
                    break;
                case 1750536:
                    O_0029 = this.f3280O_0002.getItemCount() - 1;
                    this.f3280O_0002.notifyItemChanged(0);
                    iM552 = (C0016.f9 / C0014.f3) + 1754598;
                    break;
                case 1750539:
                    iM552 = (C0016.f9 ^ C0014.f3) + 1745783;
                    break;
                case 1750564:
                    if (i16 == 2) {
                        int i28 = f3277O_0038;
                        if (i28 < this.f3282O_0006.getItemCount() - 1) {
                            f3277O_0038++;
                            this.f3282O_0006.notifyItemChanged(i28);
                            this.f3284O_0009.O_0003(f3277O_0038);
                            iM552 = (C0015.f6 / C0014.f3) ^ (-1751741);
                        } else if (C0015.f6 - (C0016.f9 ^ 5140) >= 0) {
                            C0013.m114();
                            str13 = "ۤۨ";
                            iM552 = C0014.m221(str13);
                        } else {
                            iM552 = (C0017.f10 - C0017.f10) + 1746974;
                        }
                    } else {
                        i11 = i19;
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 74;
                            i19 = i11;
                            iM552 = C0016.m643("۟ۦۦ");
                        } else {
                            i19 = i11;
                            iM552 = (C0015.f6 / C0015.f6) + 1754381;
                        }
                    }
                    break;
                case 1750598:
                    O_0005(f3276O_0030);
                    iM552 = C0016.f9 + C0017.f10 + 1752246;
                    break;
                case 1750602:
                case 1753510:
                    str4 = "ۥۣۤ";
                    iM552 = C0016.m643(str4);
                    break;
                case 1750660:
                case 1753538:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        iM552 = C0013.m152("ۦۦۣ");
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) + 1503895;
                    }
                    break;
                case 1750661:
                case 1751712:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        str24 = "۠۠ۦ";
                    } else {
                        str24 = "۟ۤۨ";
                    }
                    iM552 = C0015.m552(str24);
                    break;
                case 1750692:
                    this.f3284O_0009.O_0006(f3276O_0030);
                    iM552 = (C0014.f3 + C0013.f2) ^ 1746698;
                    break;
                case 1750718:
                case 1754626:
                case 1755593:
                    i11 = i19;
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 74;
                        i19 = i11;
                        iM552 = C0016.m643("۟ۦۦ");
                    } else {
                        i19 = i11;
                        iM552 = (C0015.f6 / C0015.f6) + 1754381;
                    }
                    break;
                case 1750750:
                    i10 = i17;
                    if (C0016.f9 - (C0016.f9 % 9509) != 0) {
                        str17 = "ۡۡۦ";
                        i17 = i10;
                        iM552 = C0014.m221(str17);
                    } else {
                        i17 = i10;
                        iM552 = (-1748409) ^ (C0015.f6 ^ C0016.f9);
                    }
                    break;
                case 1750751:
                    if (C0016.m649() >= 0) {
                        str11 = "ۡۤۢ";
                        iM552 = C0017.m657(str11);
                    } else {
                        iM552 = (C0017.f10 % C0016.f9) + 1750185;
                    }
                    break;
                case 1750753:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 99;
                        iM552 = C0013.m152("ۦ۟ۦ");
                    } else {
                        str23 = "۟ۧۡ";
                        iM552 = C0017.m657(str23);
                    }
                    break;
                case 1750757:
                    this.f3285O_0008.O_0006(f3277O_0038);
                    if (C0017.f10 <= 0) {
                        iM552 = C0014.m221("ۤۧۧ");
                    } else {
                        str8 = "ۦۣۨ";
                        iM552 = C0015.m552(str8);
                    }
                    break;
                case 1750780:
                    if (i24 != 2) {
                        str4 = "ۥۣۤ";
                        iM552 = C0016.m643(str4);
                    } else if (C0013.f2 >= 0) {
                        C0015.m553();
                        iM552 = C0017.m657("ۣ۟ۤ");
                    } else {
                        str16 = "ۥۤۧ";
                        i9 = i23;
                        i23 = i9;
                        iM552 = C0013.m152(str16);
                    }
                    break;
                case 1750819:
                    o_0033 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    if (C0014.f3 - (C0015.f6 ^ (-7903)) >= 0) {
                        C0014.m223();
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM552 = C0013.m152("ۣۧۦ");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM552 = 1752509 + (C0016.f9 ^ C0014.f3);
                    }
                    break;
                case 1751532:
                    i7 = i20;
                    i20 = i7;
                    iM552 = 1749310 + (C0015.f6 ^ C0016.f9);
                    break;
                case 1751561:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 33;
                        str6 = "ۡ۠ۦ";
                        iM552 = C0017.m657(str6);
                    } else {
                        iM552 = (C0014.f3 - C0017.f10) + 1750794;
                    }
                    break;
                case 1751563:
                    O_0005(0);
                    if (C0017.m696() > 0) {
                        str7 = "ۧۥۨ";
                        iM552 = C0017.m657(str7);
                    } else {
                        C0013.f2 = 16;
                        iM552 = C0015.m552("ۥۣۤ");
                    }
                    break;
                case 1751649:
                    i7 = i20;
                    if (C0014.f3 * (C0015.f6 | (-7275)) >= 0) {
                        C0015.m553();
                        str21 = "ۦ۠ۧ";
                        i20 = i7;
                        iM552 = C0017.m657(str21);
                    } else {
                        i20 = i7;
                        iM552 = 1748487 + (C0014.f3 - C0015.f6);
                    }
                    break;
                case 1751656:
                    return true;
                case 1751684:
                    if (i20 != 2) {
                        i9 = i23;
                        if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                            C0014.f3 = 57;
                            i23 = i9;
                            iM552 = C0016.m643("۟ۤۦ");
                        } else {
                            i23 = i9;
                            iM552 = 1754190 + (C0016.f9 % C0015.f6);
                        }
                    } else {
                        int i29 = f3277O_0038;
                        if (i29 > 0) {
                            f3277O_0038 = i29 - 1;
                            this.f3282O_0006.notifyItemChanged(i29);
                            this.f3285O_0008.O_0003(f3277O_0038);
                            str11 = "ۦۣۨ";
                            iM552 = C0017.m657(str11);
                        } else if ((C0017.f10 ^ (C0014.f3 ^ (-942))) >= 0) {
                            iM552 = C0013.m152("ۣۤۥ");
                        } else {
                            str7 = "ۢۦ۟";
                            iM552 = C0017.m657(str7);
                        }
                    }
                    break;
                case 1751740:
                    if (C0015.m553() >= 0) {
                        i7 = i20;
                        str9 = "۟ۧۢ";
                        i20 = i7;
                        iM552 = C0014.m221(str9);
                    } else {
                        iM552 = (C0015.f6 * C0013.f2) + 1448255;
                    }
                    break;
                case 1751741:
                    return false;
                case 1751748:
                    i3 = f3278O_0041;
                    if (i3 == 0) {
                        f3278O_0041 = i3 + 1;
                        this.f3280O_0002.notifyItemChanged(O_0029);
                        this.f3281O_0003.notifyItemChanged(f3276O_0030);
                        i2 = O_0029;
                        if (i2 == 1) {
                            i12 = i3;
                            if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                                C0017.m696();
                                str7 = "ۣ۟ۡ";
                                i13 = i2;
                                iM552 = C0017.m657(str7);
                            } else {
                                i13 = i2;
                                iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                            }
                        } else if (C0016.m649() >= 0) {
                            C0016.m649();
                            iM552 = C0013.m152("ۨۧۧ");
                            i13 = i2;
                            i12 = i3;
                        } else {
                            iM552 = C0016.m643("ۣ۟۟");
                            i13 = i2;
                            i12 = i3;
                        }
                    } else if (C0014.f3 - (C0015.f6 | 638) <= 0) {
                        C0017.f10 = 82;
                        str19 = "۠ۦ۠";
                        i12 = i3;
                        iM552 = C0013.m152(str19);
                    } else {
                        i12 = i3;
                        iM552 = 1748736 ^ (C0016.f9 / C0015.f6);
                    }
                    break;
                case 1751771:
                    this.f3281O_0003.O_0002(-1);
                    this.f3288O_0012.setVisibility(8);
                    this.f3286O_0010.setBackground(p_0023.O_0002.f1363O_0017);
                    iM552 = (C0013.f2 / C0015.f6) ^ 1750539;
                    break;
                case 1752456:
                    this.f3281O_0003.notifyItemChanged(f3276O_0030);
                    this.f3281O_0003.O_0002(f3276O_0030);
                    i10 = O_0029;
                    if (i10 == 1 || i10 == 6) {
                        if (C0016.f9 - (C0016.f9 % 9509) != 0) {
                            str17 = "ۡۡۦ";
                            i17 = i10;
                            iM552 = C0014.m221(str17);
                        } else {
                            i17 = i10;
                            iM552 = (-1748409) ^ (C0015.f6 ^ C0016.f9);
                        }
                    } else if (C0013.f2 % (C0015.f6 - 8394) >= 0) {
                        C0016.m649();
                        i17 = i10;
                        iM552 = C0017.m657("ۨ۟۟");
                    } else {
                        i17 = i10;
                        iM552 = C0014.m221("ۨۤ۟");
                    }
                    break;
                case 1752486:
                    break;
                case 1752518:
                    i5 = i14;
                    if (C0017.f10 / (C0016.f9 ^ 3418) != 0) {
                        C0016.f9 = 23;
                        str22 = "۠۠ۥ";
                        i14 = i5;
                        iM552 = C0015.m552(str22);
                    } else {
                        i14 = i5;
                        iM552 = 1755588 ^ (C0015.f6 / C0017.f10);
                    }
                    break;
                case 1752612:
                    return true;
                case 1752616:
                    O_0009(f3277O_0038);
                    iM552 = C0015.m552("ۥۣۤ");
                    break;
                case 1752641:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM552 = C0017.m657("ۢۡۧ");
                    } else {
                        str21 = "ۢۢۧ";
                        iM552 = C0017.m657(str21);
                    }
                    break;
                case 1752642:
                    iM552 = (C0013.f2 ^ C0014.f3) ^ (-1747054);
                    break;
                case 1752644:
                    i6 = f3278O_0041;
                    if (i6 == 0) {
                        O_0005(f3276O_0030);
                        if (C0013.f2 * (C0014.f3 ^ (-1533)) <= 0) {
                            C0013.m114();
                            i24 = i6;
                            iM552 = C0017.m657("ۢۥۦ");
                        } else {
                            i24 = i6;
                            iM552 = C0013.m152("ۧۧ۟");
                        }
                    } else {
                        i24 = i6;
                        iM552 = (-1750781) ^ (C0017.f10 / C0015.f6);
                    }
                    break;
                case 1752708:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 46;
                        iM552 = C0017.m657("۠ۦۡ");
                    } else {
                        str15 = "۟ۤۢ";
                        iM552 = C0014.m221(str15);
                    }
                    break;
                case 1752741:
                    this.f3280O_0002.notifyItemChanged(O_0029);
                    O_0016(O_0029);
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 35;
                        iM552 = C0015.m552("ۢۧۥ");
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1750343;
                    }
                    break;
                case 1753414:
                    i11 = f3277O_0038;
                    if (i11 != -1) {
                        if (C0015.f6 + C0013.f2 + 5610 <= 0) {
                            C0016.m649();
                            i19 = i11;
                            iM552 = C0017.m657("ۡ۟ۧ");
                        } else {
                            i19 = i11;
                            iM552 = C0015.m552("ۦۤۧ");
                        }
                    } else if (C0016.f9 <= 0) {
                        C0014.f3 = 74;
                        i19 = i11;
                        iM552 = C0016.m643("۟ۦۦ");
                    } else {
                        i19 = i11;
                        iM552 = (C0015.f6 / C0015.f6) + 1754381;
                    }
                    break;
                case 1753422:
                    i4 = i16;
                    if (C0017.f10 - (C0014.f3 - 9162) <= 0) {
                        C0017.f10 = 19;
                        str18 = "ۦۤۢ";
                        i16 = i4;
                        iM552 = C0015.m552(str18);
                    } else {
                        i16 = i4;
                        iM552 = 2191787 + (C0015.f6 * C0014.f3);
                    }
                    break;
                case 1753509:
                    iM552 = C0016.f9 / (C0013.f2 * 1866) != 0 ? C0013.m152("ۣۨۢ") : (C0017.f10 - C0015.f6) + 1747174;
                    break;
                case 1753546:
                case 1755619:
                    if (C0015.f6 >= 0) {
                        str2 = "ۤۡ۠";
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = C0016.m643("ۥ۟ۢ");
                    }
                    break;
                case 1753547:
                    if (C0015.f6 < 0) {
                        str9 = "ۢۧۤ";
                        iM552 = C0014.m221(str9);
                    } else {
                        C0014.m223();
                        str8 = "ۣۦۨ";
                        iM552 = C0015.m552(str8);
                    }
                    break;
                case 1753577:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.notifyItemChanged(i19);
                    if ((C0013.f2 ^ (C0013.f2 / 6469)) >= 0) {
                        C0017.f10 = 65;
                        i2 = i13;
                        i3 = i12;
                        iM552 = C0016.m643("ۣ۟۟");
                        i13 = i2;
                        i12 = i3;
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) + 1754382;
                    }
                    break;
                case 1753631:
                    if (C0015.f6 / (C0017.f10 * (-2901)) == 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۣ۠۠");
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1748359;
                    }
                    break;
                case 1753695:
                    this.f3284O_0009.O_0006(f3276O_0030);
                    str = "ۥ۟ۢ";
                    iM552 = C0015.m552(str);
                    break;
                case 1753697:
                    this.f3282O_0006.notifyItemChanged(f3277O_0038);
                    o_0033 = this.f3282O_0006;
                    int i30 = f3277O_0038;
                    o_0033.getClass();
                    i18 = f3277O_0038;
                    f3277O_0038 = i30;
                    if (i18 != -1) {
                        if (C0016.m649() >= 0) {
                            C0015.f6 = 94;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                            iM552 = C0014.m221("ۥۨۨ");
                        } else {
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                            iM552 = 1747486 + C0014.f3 + C0013.f2;
                        }
                    } else if (C0014.f3 - (C0015.f6 ^ (-7903)) >= 0) {
                        C0014.m223();
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM552 = C0013.m152("ۣۧۦ");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o_0033;
                        iM552 = 1752509 + (C0016.f9 ^ C0014.f3);
                    }
                    break;
                case 1753702:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2.notifyItemChanged(i22);
                    if (C0016.f9 + (C0017.f10 | 4051) <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۣۣۥ");
                    } else {
                        str7 = "۟ۤۢ";
                        iM552 = C0017.m657(str7);
                    }
                    break;
                case 1754382:
                    O_0022();
                    if (C0015.f6 >= 0) {
                        iM552 = C0013.m152("ۦۥۤ");
                    } else {
                        str = "۟ۥۥ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1754384:
                    this.f3282O_0006.notifyItemChanged(f3277O_0038);
                    p_0037.O_0033 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4 = this.f3282O_0006;
                    int i31 = f3277O_0038;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4.getClass();
                    i22 = f3277O_0038;
                    f3277O_0038 = i31;
                    if (i22 == -1) {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        if (C0017.m696() <= 0) {
                            C0014.f3 = 46;
                            iM552 = C0017.m657("۠ۦۡ");
                        } else {
                            str15 = "۟ۤۢ";
                            iM552 = C0014.m221(str15);
                        }
                    } else if ((C0015.f6 ^ (C0014.f3 % 9578)) >= 0) {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        iM552 = C0013.m152("ۣۧ۠");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        iM552 = C0014.m221("ۦۨۨ");
                    }
                    break;
                case 1754409:
                    this.f3281O_0003.notifyItemChanged(f3276O_0030);
                    str14 = "ۤۤۨ";
                    iM552 = C0015.m552(str14);
                    break;
                case 1754502:
                    if (C0017.m696() <= 0) {
                        iM552 = C0013.m152("ۣۣۤ");
                    } else {
                        str5 = "ۡۧ۠";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1754570:
                    this.f3280O_0002.notifyItemChanged(O_0029);
                    this.f3281O_0003.notifyItemChanged(f3276O_0030);
                    iM552 = C0014.f3 * (C0013.f2 + 5773) <= 0 ? C0013.m152("۠ۨ") : C0016.f9 + C0013.f2 + 1752593;
                    break;
                case 1754598:
                    this.f3283O_0005.O_0006(O_0029);
                    iM552 = (C0013.f2 | C0016.f9) ^ (-1747649);
                    break;
                case 1754623:
                    str3 = "ۣۡۨ";
                    i4 = i16;
                    i16 = i4;
                    iM552 = C0017.m657(str3);
                    break;
                case 1754632:
                    O_0022();
                    str13 = "ۢۡۧ";
                    iM552 = C0014.m221(str13);
                    break;
                case 1755336:
                    if (C0013.f2 + (C0016.f9 * 3642) > 0) {
                        C0016.f9 = 63;
                        iM552 = C0016.m643("ۦۤۨ");
                    } else {
                        iM552 = (C0013.f2 | C0015.f6) + 1754759;
                    }
                    break;
                case 1755338:
                    f3276O_0030 = 0;
                    p_0037.O_0075 o_0075 = this.f3281O_0003;
                    o_0075.notifyItemChanged(o_0075.getItemCount() - 1);
                    if (C0016.f9 % (C0017.f10 - 4749) > 0) {
                        str4 = "ۦۨۡ";
                        iM552 = C0016.m643(str4);
                    } else {
                        C0014.f3 = 72;
                        str5 = "۟ۥۥ";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1755369:
                    if (i14 == 0) {
                        if (!((p_0033.O_0012) ((p_0033.O_0007) this.f3279O_0001.f2972O_0005.get(O_0029)).f963O_0002.get(f3276O_0030)).f967O_0006.isEmpty()) {
                            iM552 = C0013.m152("۟ۧۧ");
                        } else if (C0013.f2 % (C0015.f6 + 6251) >= 0) {
                            C0014.f3 = 79;
                            iM552 = C0016.m643("ۥۧۦ");
                        } else {
                            str23 = "۠ۢۧ";
                            iM552 = C0017.m657(str23);
                        }
                    } else if (C0016.m649() >= 0) {
                        C0017.f10 = 40;
                        str23 = "ۤۢۤ";
                        iM552 = C0017.m657(str23);
                    } else {
                        iM552 = C0017.f10 + C0016.f9 + 1750393;
                    }
                    break;
                case 1755406:
                    if ((C0017.f10 ^ (C0014.f3 ^ (-942))) >= 0) {
                        iM552 = C0013.m152("ۣۤۥ");
                    } else {
                        str7 = "ۢۦ۟";
                        iM552 = C0017.m657(str7);
                    }
                    break;
                case 1755430:
                    if (i13 == 8) {
                        if (C0013.f2 + (C0015.f6 % (-5438)) >= 0) {
                            C0016.f9 = 46;
                            iM552 = C0014.m221("ۤۥۥ");
                        } else {
                            iM552 = (C0014.f3 ^ C0013.f2) + 1752726;
                        }
                    } else if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    } else {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1755462:
                    if (i16 == 1) {
                        int i32 = O_0029;
                        if (i32 < this.f3280O_0002.getItemCount() - 1) {
                            O_0029++;
                            this.f3280O_0002.notifyItemChanged(i32);
                            this.f3283O_0005.O_0003(O_0029);
                            if (C0015.f6 >= 0) {
                                C0015.m553();
                                iM552 = C0015.m552("۟ۧۡ");
                            } else {
                                str12 = "ۨۤۨ";
                                iM552 = C0016.m643(str12);
                            }
                        } else if (C0014.f3 <= 0) {
                            C0017.f10 = 99;
                            iM552 = C0013.m152("ۦ۟ۦ");
                        } else {
                            str23 = "۟ۧۡ";
                            iM552 = C0017.m657(str23);
                        }
                    } else if (C0016.m649() >= 0) {
                        str11 = "ۡۤۢ";
                        iM552 = C0017.m657(str11);
                    } else {
                        iM552 = (C0017.f10 % C0016.f9) + 1750185;
                    }
                    break;
                case 1755463:
                    if ((C0015.f6 | C0014.f3 | 4468) >= 0) {
                        C0015.m553();
                        iM552 = C0013.m152("ۧ۟ۨ");
                    } else {
                        str17 = "ۣۨۧ";
                        i10 = i17;
                        i17 = i10;
                        iM552 = C0014.m221(str17);
                    }
                    break;
                case 1755491:
                    if (i17 != 8) {
                        i11 = i19;
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 74;
                            i19 = i11;
                            iM552 = C0016.m643("۟ۦۦ");
                        } else {
                            i19 = i11;
                            iM552 = (C0015.f6 / C0015.f6) + 1754381;
                        }
                    } else if (C0014.f3 * C0017.f10 * 3071 <= 0) {
                        C0016.f9 = 76;
                        iM552 = C0016.m643("۟ۧۧ");
                    } else {
                        str6 = "ۣۡۦ";
                        iM552 = C0017.m657(str6);
                    }
                    break;
                case 1755500:
                    if ((C0015.f6 ^ (C0013.f2 / (-4449))) >= 0) {
                        C0014.m223();
                        iM552 = C0017.m657("۟ۤۢ");
                    } else {
                        iM552 = C0017.m657("ۣۣۤ");
                    }
                    break;
                case 1755527:
                    iM552 = i15 == 8 ? C0013.m114() <= 0 ? C0013.m152("۟ۨۧ") : (C0014.f3 - C0016.f9) ^ 1755581 : (C0013.f2 * C0015.f6) + 1449220;
                    break;
                case 1755531:
                    i2 = i13;
                    if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                        C0017.m696();
                        str7 = "ۣ۟ۡ";
                        i13 = i2;
                        iM552 = C0017.m657(str7);
                    } else {
                        i13 = i2;
                        iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                    }
                    break;
                case 1755588:
                    f3276O_0030 = 0;
                    str10 = "ۤۡۨ";
                    iM552 = C0013.m152(str10);
                    break;
                case 1755592:
                    i8 = i21;
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 92;
                        i21 = i8;
                        iM552 = C0014.m221("ۤۡ");
                    } else {
                        i21 = i8;
                        iM552 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
