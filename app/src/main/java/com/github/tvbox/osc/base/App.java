package com.github.tvbox.osc.base;

import p_0056.O_0008;
import p_0064.O_0002;
import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.multidex.MultiDexApplication;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.dialog.C0016;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O_0060;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import me.jessyan.autosize.AutoSizeConfig;
import me.jessyan.autosize.unit.Subunits;
import me.jessyan.autosize.unit.UnitsManager;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import org.eclipse.jetty.util.O_0007;
import tv.danmaku.ijk.media.player.IjkLibLoader;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import xyz.doikki.videoplayer.exo.ExoMediaSourceHelper;

/* JADX INFO: loaded from: classes3.dex */
public class App extends MultiDexApplication implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static App f2953O_0001;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f1short = {2158, 2084, 2099, 2099, 2094, 2099, 2061, 2094, 2086, 749, 740, 742, 23959, 23388, 24029, 23318, 24968, -32406, 2581, 2591, 2566, 2621, 2788, 1395, 1382, 1380, 1330, 1388, 1395, 1382, 1380, 1330, -25435, -30247, 26507, 20807, 22016, 28665, 3101, 3095, 3095, 1313, 1331, 22498, -27780, -31894, -30277, -24801, -26388, 1068, 1065, 1071, 801, 777, 777, 769, 778, 771, 2670, 2635, 2664, 2650, 2638, 2653, 2635, 1962, 1934, 1946, 1951, 1986, 1569, 1541, 1579, 1558, 1537, 1598, 1538, 1551, 1559, 1547, 1564, 1851, 1840, 1847, 1852, 1854, 1852, 1847, 1850, 3026, 3022, 3022, 3018, 3017, 2944, 2965, 2965, 3038, 3028, 3017, 2964, 3019, 3023, 3035, 3038, 2947, 2964, 3028, 3039, 3022, 2965, 3038, 3028, 3017, 2967, 3019, 3023, 3039, 3016, 3011, 919, 907, 907, 911, 908, 965, 976, 976, 923, 913, 908, 977, 926, 923, 920, 906, 926, 909, 923, 977, 924, 912, 914, 976, 923, 913, 908, 978, 910, 906, 922, 909, 902, 881, 877, 877, 873, 874, 803, 822, 822, 893, 887, 874, 823, 894, 886, 886, 894, 885, 892, 822, 893, 887, 874, 820, 872, 876, 892, 875, 864, 2967, 2955, 2955, 2959, 2956, 3013, 3024, 3024, 2971, 2960, 2967, 3025, 3020, 3017, 3023, 3025, 2972, 2961, 3024, 2971, 2961, 2956, 3026, 2958, 2954, 2970, 2957, 2950, 2652, 2624, 2624, 2628, 2631, 2574, 2587, 2587, 2640, 2650, 2631, 2586, 2645, 2648, 2653, 2640, 2650, 2631, 2586, 2647, 2651, 2649, 2587, 2640, 2650, 2631, 2585, 2629, 2625, 2641, 2630, 2637, 859, 839, 839, 835, 832, 777, 796, 796, 855, 860, 859, 797, 835, 838, 849, 796, 855, 861, 832, 798, 834, 838, 854, 833, 842, 1932, 1960, 1924, 1964, 1191, 1187, 1152, 1212, 1212, 1208, 1163, 1188, 1185, 1197, 1190, 1212, 1256, 1269, 1269, 1256, 1190, 1213, 1188, 1188};

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۥ۠, reason: not valid java name and contains not printable characters */
    public static ConnectionSpec m46() {
        String str;
        String str2;
        ConnectionSpec connectionSpec = null;
        ConnectionSpec connectionSpec2 = null;
        int iM657 = C0017.m657("ۡۢۧ");
        while (true) {
            switch (iM657) {
                case 1747871:
                    connectionSpec2 = connectionSpec;
                    iM657 = (C0015.f6 | C0016.f9) ^ (-1749350);
                    break;
                case 1747874:
                    iM657 = (C0015.f6 / C0017.f10) + 1748710;
                    break;
                case 1747904:
                case 1755344:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 71;
                        iM657 = C0015.m552("ۥۥۢ");
                    } else {
                        iM657 = C0017.m657("ۢۨۧ");
                    }
                    break;
                case 1748710:
                    if (C0013.m114() > 0) {
                        if (C0016.f9 * (C0013.f2 + 6451) <= 0) {
                            C0017.f10 = 63;
                        }
                        iM657 = C0014.m221("ۨۨۦ");
                    } else {
                        if ((C0015.f6 | (C0014.f3 ^ (-642))) >= 0) {
                            str2 = "۟ۤۧ";
                        } else {
                            str2 = "ۤۤۢ";
                        }
                        iM657 = C0015.m552(str2);
                    }
                    break;
                case 1748826:
                    connectionSpec2 = null;
                    iM657 = (C0015.f6 + C0014.f3) ^ (-1749997);
                    break;
                case 1749823:
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        str = "۠ۦۨ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0013.f2 ^ C0017.f10) + 1756045;
                    }
                    break;
                case 1749857:
                    break;
                case 1751648:
                    if ((C0015.f6 | (C0014.f3 ^ (-642))) >= 0) {
                        str2 = "۟ۤۧ";
                    } else {
                        str2 = "ۤۤۢ";
                    }
                    iM657 = C0015.m552(str2);
                    break;
                case 1751650:
                    if (C0017.f10 * (C0016.f9 % (-1517)) <= 0) {
                        iM657 = C0015.m552("۠ۦۥ");
                    } else {
                        str = "ۡۦ۟";
                        iM657 = C0016.m643(str);
                    }
                    break;
                case 1755622:
                    ConnectionSpec connectionSpec3 = ConnectionSpec.MODERN_TLS;
                    iM657 = 1747872 + (C0017.f10 / C0015.f6);
                    connectionSpec = connectionSpec3;
                    break;
                default:
                    break;
            }
            return connectionSpec2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۟ۧۧۢ, reason: not valid java name and contains not printable characters */
    public static UnitsManager m47(Object obj, boolean z) {
        String str;
        String str2;
        UnitsManager supportSP;
        UnitsManager unitsManager = null;
        UnitsManager unitsManager2 = null;
        int iM552 = C0015.m552("۟۟ۦ");
        while (true) {
            switch (iM552) {
                case 1746694:
                    if (C0013.m114() > 0) {
                        iM552 = (C0017.f10 / C0016.f9) + 1750663;
                    } else {
                        str2 = "ۨ۟ۨ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1747711:
                    iM552 = C0016.m643(C0017.f10 - (C0014.f3 + 3984) >= 0 ? "ۧۧۢ" : "ۥۤۨ");
                    break;
                case 1748892:
                case 1752617:
                    if (C0017.f10 * (C0016.f9 - 8876) < 0) {
                        str = "ۦۦۤ";
                        iM552 = C0014.m221(str);
                    } else {
                        str2 = "ۧ۟ۦ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1750664:
                    supportSP = ((UnitsManager) obj).setSupportSP(z);
                    if (C0014.f3 <= 0) {
                        iM552 = C0015.m552("ۦۦۤ");
                        unitsManager = supportSP;
                    } else {
                        iM552 = C0017.m657("ۣۧۨ");
                        unitsManager = supportSP;
                    }
                    break;
                case 1750788:
                    if (C0013.f2 + (C0016.f9 * PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED) > 0) {
                        str2 = "ۦۦۤ";
                        unitsManager2 = unitsManager;
                        iM552 = C0015.m552(str2);
                    } else {
                        C0013.f2 = 3;
                        supportSP = unitsManager;
                        unitsManager2 = unitsManager;
                        iM552 = C0017.m657("ۣۧۨ");
                        unitsManager = supportSP;
                    }
                    break;
                case 1751624:
                    str2 = "ۨ۟ۨ";
                    iM552 = C0015.m552(str2);
                    break;
                case 1753636:
                    break;
                case 1754626:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        str = "ۣۣۡ";
                        iM552 = C0014.m221(str);
                    } else {
                        iM552 = (C0013.f2 - C0013.f2) + 1746694;
                    }
                    break;
                case 1755345:
                    iM552 = C0017.f10 + (C0015.f6 + (-2392)) >= 0 ? C0016.m643("ۥۤۨ") : C0016.m643("ۨۧۢ");
                    break;
                case 1755587:
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        unitsManager2 = null;
                    } else {
                        unitsManager2 = null;
                        iM552 = C0015.m552("۠ۡ۠");
                    }
                    break;
                default:
                    break;
            }
            return unitsManager2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟۠ۦۣۧ, reason: not valid java name and contains not printable characters */
    public static UnitsManager m48(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM152 = C0013.m152("۟۟ۡ");
        UnitsManager supportSubunits = null;
        UnitsManager unitsManager = null;
        while (true) {
            switch (iM152) {
                case 56358:
                    if ((C0015.f6 | (C0017.f10 / 3136)) >= 0) {
                        str3 = "ۡۧ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0013.f2 * C0015.f6) + 1450212;
                    }
                    break;
                case 1746689:
                    if (C0013.m114() <= 0) {
                        if (C0017.f10 + (C0017.f10 / 1393) <= 0) {
                            str4 = "ۣۤۧ";
                        } else {
                            str4 = "ۡۧ";
                        }
                        iM152 = C0017.m657(str4);
                    } else if (C0013.m114() > 0) {
                        str3 = "ۣ۟۟";
                        iM152 = C0013.m152(str3);
                    } else {
                        C0017.f10 = 14;
                        iM152 = C0014.m221("ۥۣ۟");
                    }
                    break;
                case 1748830:
                case 1752520:
                    if (C0015.f6 - (C0016.f9 % (-3061)) >= 0) {
                        C0015.m553();
                        str = "ۧۢۡ";
                    } else {
                        str = "ۣۤ۟";
                    }
                    iM152 = C0013.m152(str);
                    break;
                case 1749574:
                    iM152 = (C0015.f6 % C0013.f2) + 1747070;
                    break;
                case 1749575:
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        str2 = "ۡۦۣ";
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = C0015.m552("ۥۡۤ");
                    }
                    break;
                case 1750531:
                    supportSubunits = ((UnitsManager) obj).setSupportSubunits((Subunits) obj2);
                    iM152 = C0014.m221("ۥۣ۟");
                    break;
                case 1751496:
                    break;
                case 1752457:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        iM152 = C0015.m552("ۨۦۨ");
                        unitsManager = supportSubunits;
                    } else {
                        str2 = "ۣۤ۟";
                        unitsManager = supportSubunits;
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1753513:
                    if (C0017.f10 + (C0017.f10 / 1393) <= 0) {
                        str4 = "ۣۤۧ";
                    } else {
                        str4 = "ۡۧ";
                    }
                    iM152 = C0017.m657(str4);
                    break;
                case 1755562:
                    if ((C0015.f6 | (C0017.f10 / (-6391))) >= 0) {
                        C0014.f3 = 3;
                        iM152 = C0013.m152("ۣۢ۟");
                        unitsManager = null;
                    } else {
                        str3 = "ۢ۟ۤ";
                        unitsManager = null;
                        iM152 = C0013.m152(str3);
                    }
                    break;
                default:
                    break;
            }
            return unitsManager;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x002e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۡۡ۟ۤ, reason: not valid java name and contains not printable characters */
    public static Context m49(Object obj, Object obj2) {
        String str;
        String str2;
        Context context;
        int iM552 = C0015.m552("۟۟ۧ");
        Context contextO_0038 = null;
        Context context2 = null;
        while (true) {
            switch (iM552) {
                case 56541:
                    break;
                case 1746695:
                    if (C0014.m223() > 0) {
                        iM552 = (C0015.f6 / C0017.f10) + 1749856;
                    } else if (C0016.m649() >= 0) {
                        C0013.f2 = 9;
                        iM552 = C0016.m643("ۥۣۤ");
                    } else {
                        iM552 = C0015.m552("۠۟۟");
                    }
                    break;
                case 1746758:
                    if (C0015.m553() >= 0) {
                        C0015.m553();
                        iM552 = C0017.m657("ۣ۠۟");
                        context2 = contextO_0038;
                    } else {
                        str = "ۧۤ";
                        context2 = contextO_0038;
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1746786:
                    if (C0016.m649() >= 0) {
                        C0017.m696();
                        str2 = "۠۠ۧ";
                        context = context2;
                    } else {
                        str2 = "۟۟ۧ";
                        context = context2;
                    }
                    iM552 = C0013.m152(str2);
                    context2 = context;
                    break;
                case 1747648:
                    if ((C0017.f10 | (C0017.f10 + 4719)) <= 0) {
                        str = "ۧۤ";
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = (C0013.f2 - C0013.f2) + 1750562;
                    }
                    break;
                case 1749856:
                    contextO_0038 = O_0007.O_0038((Context) obj, (String) obj2);
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 75;
                        iM552 = C0015.m552("ۦ۟ۦ");
                    } else {
                        iM552 = (C0017.f10 / C0017.f10) + 1746757;
                    }
                    break;
                case 1750562:
                    str2 = "ۦ۟ۦ";
                    context = null;
                    iM552 = C0013.m152(str2);
                    context2 = context;
                    break;
                case 1750597:
                case 1753600:
                    if (C0013.f2 % (C0013.f2 - 2449) >= 0) {
                        C0017.m696();
                        iM552 = C0015.m552("۟۠ۧ");
                    } else {
                        str2 = "ۧۤ";
                        context = context2;
                        iM552 = C0013.m152(str2);
                        context2 = context;
                    }
                    break;
                case 1752460:
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 9;
                        iM552 = C0016.m643("ۥۣۤ");
                    } else {
                        iM552 = C0015.m552("۠۟۟");
                    }
                    break;
                case 1753421:
                    iM552 = C0016.f9 * (C0016.f9 ^ (-3814)) >= 0 ? C0014.m221("۟۟ۧ") : (C0013.f2 ^ C0015.f6) ^ 1750218;
                    break;
                default:
                    break;
            }
            return context2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۡۢ, reason: not valid java name and contains not printable characters */
    public static List m50(Object obj) {
        String str;
        int iM152 = C0013.m152("ۤۡۨ");
        List listImmutableList = null;
        List list = null;
        while (true) {
            switch (iM152) {
                case 56289:
                case 1754476:
                    iM152 = (C0015.f6 ^ (C0016.f9 + (-7574))) <= 0 ? C0016.m643("ۨ۠ۦ") : (C0014.f3 ^ C0016.f9) ^ 1746071;
                    break;
                case 1746718:
                    break;
                case 1747933:
                    listImmutableList = Util.immutableList((Object[]) obj);
                    str = "ۡ۠ۤ";
                    iM152 = C0017.m657(str);
                    break;
                case 1748645:
                    iM152 = C0017.f10 + C0017.f10 + 1745076;
                    list = listImmutableList;
                    break;
                case 1751563:
                    if (C0014.m223() >= 0) {
                        if (C0014.m223() <= 0) {
                            C0016.m649();
                        }
                        iM152 = C0013.m152("۠ۨۥ");
                    } else if (C0016.m649() >= 0) {
                        str = "ۦۣۧ";
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = C0016.m643("ۥ۠ۧ");
                    }
                    break;
                case 1752492:
                    iM152 = C0015.f6 / (C0016.f9 + (-7051)) != 0 ? C0014.m221("ۤۡۨ") : (C0016.f9 ^ C0017.f10) + 1753909;
                    break;
                case 1753483:
                    if (C0016.m649() >= 0) {
                        str = "ۦۣۧ";
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = C0016.m643("ۥ۠ۧ");
                    }
                    break;
                case 1753667:
                    iM152 = C0013.m114() <= 0 ? C0013.m152("۟۠") : (C0014.f3 * C0016.f9) + 1505630;
                    break;
                case 1754564:
                    iM152 = (C0017.f10 | C0015.f6) + 1753670;
                    list = null;
                    break;
                case 1755468:
                    iM152 = (C0017.f10 - C0015.f6) + 1749967;
                    break;
                default:
                    break;
            }
            return list;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢۡۢ, reason: not valid java name and contains not printable characters */
    public static ExoMediaSourceHelper m51(Object obj) {
        String str;
        ExoMediaSourceHelper exoMediaSourceHelper;
        String str2;
        ExoMediaSourceHelper exoMediaSourceHelper2 = null;
        ExoMediaSourceHelper exoMediaSourceHelper3 = null;
        int iM221 = C0014.m221("ۢۥۡ");
        while (true) {
            switch (iM221) {
                case 56480:
                case 1754534:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 29;
                        iM221 = C0013.m152("۠ۦۤ");
                    } else {
                        iM221 = (C0015.f6 / C0015.f6) + 1748703;
                    }
                    break;
                case 1747652:
                    exoMediaSourceHelper = exoMediaSourceHelper2;
                    iM221 = C0015.m552("ۡۢۡ");
                    exoMediaSourceHelper3 = exoMediaSourceHelper;
                    break;
                case 1748615:
                    if ((C0013.f2 | (C0015.f6 / (-6976))) >= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۣ۠۟");
                    } else {
                        str2 = "ۢۢۦ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1748704:
                    break;
                case 1749670:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 85;
                        str2 = "ۡ۟ۥ";
                        exoMediaSourceHelper3 = null;
                        iM221 = C0016.m643(str2);
                    } else {
                        exoMediaSourceHelper3 = null;
                        iM221 = (C0013.f2 | C0017.f10) ^ (-1753539);
                    }
                    break;
                case 1749758:
                    if (C0013.m114() <= 0) {
                        iM221 = (C0015.f6 | C0017.f10) + 1748618;
                    } else if (C0013.m114() > 0) {
                        str = "ۨۥ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        exoMediaSourceHelper = exoMediaSourceHelper3;
                        iM221 = C0015.m552("ۡۢۡ");
                        exoMediaSourceHelper3 = exoMediaSourceHelper;
                    }
                    break;
                case 1752614:
                    iM221 = (C0015.f6 | C0017.f10) + 1748618;
                    break;
                case 1753418:
                    iM221 = C0014.m221("ۥۥ");
                    break;
                case 1755404:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۣۤۦ");
                    } else {
                        iM221 = (C0013.f2 / C0016.f9) ^ 1749758;
                    }
                    break;
                case 1755522:
                    exoMediaSourceHelper2 = ExoMediaSourceHelper.getInstance((Context) obj);
                    if ((C0015.f6 ^ (C0013.f2 * (-7542))) >= 0) {
                        C0015.m553();
                        str = "ۢۢۦ";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = C0016.f9 + C0015.f6 + 1747985;
                    }
                    break;
                default:
                    break;
            }
            return exoMediaSourceHelper3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۥۢۧ, reason: not valid java name and contains not printable characters */
    public static ArrayList m52() {
        String str;
        String str2;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        int iM221 = C0014.m221("۟ۥۢ");
        while (true) {
            switch (iM221) {
                case 1746814:
                case 1750780:
                    if ((C0016.f9 ^ (C0015.f6 % 4416)) >= 0) {
                        str2 = "ۡۤۡ";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = C0013.f2 + C0013.f2 + 1749618;
                    }
                    break;
                case 1746876:
                    if (C0017.m696() <= 0) {
                        str = "ۣۤۡ";
                        iM221 = C0014.m221(str);
                    } else {
                        str2 = "ۣۦۣ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1748830:
                    break;
                case 1749792:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        arrayList2 = null;
                        iM221 = C0013.m152("ۣۦۣ");
                    } else {
                        arrayList2 = null;
                        iM221 = C0015.m552("ۦۦۢ");
                    }
                    break;
                case 1750688:
                    str = "ۢۦۤ";
                    iM221 = C0014.m221(str);
                    break;
                case 1750752:
                    ArrayList arrayList3 = O_0008.f1603O_0002;
                    iM221 = (-1247385) ^ (C0015.f6 * C0017.f10);
                    arrayList = arrayList3;
                    break;
                case 1751780:
                    if (C0015.f6 - (C0016.f9 ^ 8569) >= 0) {
                        C0014.f3 = 78;
                        str = "ۧۥۧ";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2183201;
                    }
                    break;
                case 1752554:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 7;
                        arrayList2 = arrayList;
                        iM221 = C0013.m152("ۤۨۨ");
                    } else {
                        arrayList2 = arrayList;
                        iM221 = (C0017.f10 / C0017.f10) + 1748829;
                    }
                    break;
                case 1753634:
                    if ((C0015.f6 | (C0016.f9 + 2543)) >= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۢۦۤ");
                    } else {
                        iM221 = C0015.f6 + C0013.f2 + 1747983;
                    }
                    break;
                case 1753663:
                    str = "ۣۤۡ";
                    iM221 = C0014.m221(str);
                    break;
                default:
                    break;
            }
            return arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۢۥۣۤ, reason: not valid java name and contains not printable characters */
    public static void m53(Object obj) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۦۥ۟");
        while (true) {
            switch (iM657) {
                case 1747648:
                case 1755368:
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 63;
                        iM657 = C0017.m657("ۦ۟۠");
                    } else {
                        iM657 = C0016.m643("۠ۨ۟");
                    }
                    break;
                case 1747927:
                    break;
                case 1750811:
                    if (C0016.f9 / (C0014.f3 % (-7899)) != 0) {
                        C0017.f10 = 45;
                        str2 = "ۣۧ۠";
                        iM657 = C0015.m552(str2);
                    } else {
                        iM657 = (C0016.f9 - C0017.f10) + 1753979;
                    }
                    break;
                case 1753454:
                    p_0047.O_0001.O_0014((Runnable) obj);
                    str = "۠ۨ۟";
                    iM657 = C0016.m643(str);
                    break;
                case 1753600:
                    if (C0015.m553() < 0) {
                        if (C0015.f6 >= 0) {
                            C0013.m114();
                            iM657 = C0017.m657("۠ۨ۟");
                        } else {
                            iM657 = (C0014.f3 - C0016.f9) + 1753333;
                        }
                    } else if (C0014.f3 <= 0) {
                        str = "ۢۤۡ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0014.f3 * C0013.f2) + 1977349;
                    }
                    break;
                case 1753604:
                    if (C0014.f3 <= 0) {
                        str = "ۢۤۡ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0014.f3 * C0013.f2) + 1977349;
                    }
                    break;
                case 1755527:
                    str2 = "ۨ۠۠";
                    iM657 = C0015.m552(str2);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۢۧۥ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m54(Object obj, boolean z) {
        String str;
        OkHttpClient.Builder builder;
        OkHttpClient.Builder builderFollowSslRedirects = null;
        OkHttpClient.Builder builder2 = null;
        int iM657 = C0017.m657("ۨۦۣ");
        while (true) {
            switch (iM657) {
                case 56443:
                    iM657 = (C0014.f3 + C0016.f9) ^ 1755964;
                    break;
                case 1747808:
                case 1748866:
                    iM657 = C0014.m223() <= 0 ? C0015.m552("ۡۡۢ") : C0013.m152("ۣۡۢ");
                    break;
                case 1747905:
                    if (C0013.f2 + (C0014.f3 * (-8468)) >= 0) {
                        C0015.f6 = 4;
                        str = "ۡ۟ۡ";
                        builder2 = null;
                        iM657 = C0017.m657(str);
                    } else {
                        builder2 = null;
                        iM657 = (C0014.f3 ^ C0017.f10) + 1753252;
                    }
                    break;
                case 1748611:
                    iM657 = C0015.m552("ۨۦۣ");
                    break;
                case 1748706:
                    break;
                case 1750563:
                    builderFollowSslRedirects = ((OkHttpClient.Builder) obj).followSslRedirects(z);
                    str = "ۤۤۧ";
                    iM657 = C0017.m657(str);
                    break;
                case 1751655:
                    builder = builderFollowSslRedirects;
                    iM657 = C0016.m643("ۣۡۢ");
                    builder2 = builder;
                    break;
                case 1753514:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 49;
                        builder = builder2;
                        iM657 = C0016.m643("ۣۡۢ");
                        builder2 = builder;
                    } else {
                        iM657 = (C0017.f10 * C0016.f9) + 1385984;
                    }
                    break;
                case 1755345:
                    iM657 = C0013.m152("۠ۧۨ");
                    break;
                case 1755557:
                    if (C0017.m696() >= 0) {
                        if ((C0017.f10 | (C0015.f6 * 7207)) >= 0) {
                            C0013.m114();
                        }
                        iM657 = C0017.m657("ۣ۠۠");
                    } else {
                        iM657 = (C0014.f3 + C0016.f9) ^ 1755964;
                    }
                    break;
                default:
                    break;
            }
            return builder2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟۠۠ۧ, reason: not valid java name and contains not printable characters */
    public static DnsOverHttps m55() {
        DnsOverHttps dnsOverHttps;
        String str;
        DnsOverHttps dnsOverHttps2 = null;
        DnsOverHttps dnsOverHttps3 = null;
        int iM552 = C0015.m552("ۣ۟۟");
        while (true) {
            switch (iM552) {
                case 56482:
                case 1747713:
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 30;
                        iM552 = C0014.m221("ۣۦۦ");
                    } else {
                        iM552 = (C0016.f9 * C0016.f9) + 1559236;
                    }
                    break;
                case 1746971:
                    if (C0015.f6 * (C0016.f9 - 2684) <= 0) {
                        C0014.f3 = 49;
                        str = "۠ۤ";
                    } else {
                        str = "ۣ۟۟";
                    }
                    iM552 = C0016.m643(str);
                    break;
                case 1747803:
                    iM552 = C0014.f3 - (C0015.f6 + 1459) >= 0 ? C0016.m643("ۤۧۥ") : (C0017.f10 % C0016.f9) + 1754185;
                    break;
                case 1748802:
                    dnsOverHttps2 = O_0008.f1602O_0001;
                    iM552 = C0017.f10 * (C0016.f9 * 4218) <= 0 ? C0015.m552("ۥۧ") : (C0015.f6 * C0013.f2) + 1446337;
                    break;
                case 1750531:
                    if (C0013.m114() >= 0) {
                        iM552 = C0017.f10 <= 0 ? C0016.m643("ۣ۟۟") : (C0017.f10 | C0015.f6) ^ (-1748801);
                    } else if (C0014.f3 - (C0015.f6 + 1459) >= 0) {
                    }
                    break;
                case 1751687:
                    if (C0014.f3 * (C0014.f3 ^ (-3404)) >= 0) {
                        C0015.m553();
                        dnsOverHttps3 = dnsOverHttps2;
                        iM552 = C0015.m552("۟ۨۤ");
                    } else {
                        dnsOverHttps = dnsOverHttps2;
                        iM552 = C0016.m643("ۧۦۧ");
                        dnsOverHttps3 = dnsOverHttps;
                    }
                    break;
                case 1753507:
                    if (C0015.f6 / (C0015.f6 + 9163) != 0) {
                        C0015.f6 = 39;
                        dnsOverHttps = dnsOverHttps3;
                        iM552 = C0016.m643("ۧۦۧ");
                        dnsOverHttps3 = dnsOverHttps;
                    } else {
                        iM552 = (C0013.f2 - C0014.f3) + 1748670;
                    }
                    break;
                case 1754378:
                    dnsOverHttps3 = null;
                    iM552 = (C0016.f9 - C0014.f3) + 1753628;
                    break;
                case 1754564:
                    iM552 = C0016.m649() >= 0 ? C0013.m152("۠ۤ۟") : C0014.m221("ۧ۟ۢ");
                    break;
                case 1754600:
                    break;
                default:
                    break;
            }
            return dnsOverHttps3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣ۟ۢ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m56(Object obj, long j, Object obj2) {
        String str;
        String str2;
        String str3;
        int iM152 = C0013.m152("۠ۢۧ");
        OkHttpClient.Builder timeout = null;
        OkHttpClient.Builder builder = null;
        while (true) {
            switch (iM152) {
                case 56444:
                    iM152 = (C0014.f3 - C0014.f3) ^ 1753669;
                    builder = timeout;
                    break;
                case 1746784:
                case 1753508:
                    if (C0013.f2 < 0) {
                        str2 = "ۦۧۦ";
                        iM152 = C0017.m657(str2);
                    } else {
                        C0013.f2 = 22;
                        str3 = "۠ۥۧ";
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1746816:
                    timeout = ((OkHttpClient.Builder) obj).readTimeout(j, (TimeUnit) obj2);
                    if (C0017.f10 - (C0014.f3 ^ 9067) >= 0) {
                        C0017.m696();
                        iM152 = C0017.m657("ۣ۟ۢ");
                    } else {
                        str = "ۤ۠";
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1747687:
                    if (C0017.f10 <= 0) {
                    }
                    iM152 = C0017.m657("ۢۤۨ");
                    builder = null;
                    break;
                case 1747749:
                    iM152 = C0017.m696() > 0 ? (C0017.f10 | C0013.f2) + 1746953 : (C0016.f9 / C0016.f9) ^ 1752614;
                    break;
                case 1747866:
                    break;
                case 1749734:
                    if (C0016.m649() < 0) {
                        str2 = "ۦۢ۠";
                        iM152 = C0017.m657(str2);
                    } else {
                        str = "۠ۦ۠";
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1750537:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str2 = "ۣۦ";
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = (C0016.f9 * C0014.f3) + 1498903;
                    }
                    break;
                case 1752615:
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 53;
                        iM152 = C0017.m657("ۤ۠");
                    } else {
                        str3 = "۠۠ۧ";
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1753669:
                    break;
                default:
                    break;
            }
            return builder;
        }
    }

    /* JADX INFO: renamed from: ۟ۤ۟ۢۧ, reason: not valid java name and contains not printable characters */
    public static short[] m57() {
        String str;
        short[] sArr = null;
        short[] sArr2 = null;
        int iM221 = C0014.m221("ۢ۟۠");
        while (true) {
            switch (iM221) {
                case 56414:
                case 1748803:
                    if (C0013.f2 >= 0) {
                        iM221 = C0015.m552("۠ۤ۠");
                    } else {
                        iM221 = C0015.f6 + C0015.f6 + 1756922;
                        continue;
                    }
                    break;
                case 1748678:
                    if ((C0017.f10 ^ (C0017.f10 | (-1185))) >= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۧۨۥ");
                    } else {
                        iM221 = (C0017.f10 / C0013.f2) + 1749573;
                        continue;
                    }
                    break;
                case 1749571:
                    if (C0013.m114() > 0) {
                        iM221 = C0017.m696() <= 0 ? C0015.m552("ۤۤۡ") : (C0017.f10 | C0016.f9) ^ 1751482;
                    }
                    break;
                case 1751557:
                    short[] sArr3 = f1short;
                    iM221 = 1754566 + (C0014.f3 / C0013.f2);
                    sArr = sArr3;
                    continue;
                case 1751588:
                    if (C0014.f3 - (C0013.f2 + 3) <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۦ۠ۡ");
                    } else {
                        iM221 = C0015.m552("ۣۡ");
                        continue;
                    }
                    break;
                case 1751649:
                    if ((C0014.f3 ^ (C0015.f6 - 8377)) >= 0) {
                        C0013.f2 = 25;
                        sArr2 = null;
                        iM221 = C0016.m643("ۡۥۧ");
                    } else {
                        sArr2 = null;
                        iM221 = (C0015.f6 | C0016.f9) ^ (-1751073);
                        continue;
                    }
                    break;
                case 1751681:
                    if ((C0016.f9 ^ (C0017.f10 / (-8867))) <= 0) {
                        C0013.f2 = 31;
                        str = "ۢ۟۠";
                    } else {
                        str = "ۤۤۡ";
                    }
                    iM221 = C0014.m221(str);
                    continue;
                case 1753447:
                    break;
                case 1754565:
                    sArr2 = sArr;
                    iM221 = (C0017.f10 ^ C0015.f6) + 1755424;
                    continue;
                case 1755372:
                    return sArr2;
                default:
                    continue;
            }
            if (C0014.m223() <= 0) {
                C0015.f6 = 52;
                iM221 = C0014.m221("ۦۨۦ");
            } else {
                iM221 = (C0013.f2 | C0015.f6) ^ (-1751938);
            }
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۤ۠ۢ, reason: not valid java name and contains not printable characters */
    public static void m58(Object obj, Object obj2) {
        String str;
        String str2;
        int iM221 = C0014.m221("ۥۡۡ");
        while (true) {
            switch (iM221) {
                case 56449:
                    return;
                case 1747684:
                    if (C0014.f3 / (C0017.f10 ^ (-7069)) != 0) {
                        iM221 = C0015.m552("ۤۥ");
                    } else {
                        iM221 = (C0017.f10 * C0014.f3) + 1288377;
                        continue;
                    }
                    break;
                case 1748797:
                case 1750600:
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 37;
                        str2 = "ۨۨ۠";
                    } else {
                        str2 = "ۤۥ";
                    }
                    iM221 = C0014.m221(str2);
                    continue;
                case 1750785:
                    ((AddressItem) obj).setLiveUrlName((String) obj2);
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        str = "ۥۡۡ";
                    } else {
                        str = "ۤۥ";
                    }
                    iM221 = C0014.m221(str);
                    continue;
                case 1751685:
                    break;
                case 1752517:
                    if (C0015.m553() < 0) {
                        iM221 = (C0015.f6 % C0013.f2) ^ (-1750654);
                    }
                    break;
                case 1752677:
                    iM221 = (C0017.f10 / C0014.f3) + 1752516;
                    continue;
                default:
                    continue;
            }
            if (C0014.f3 <= 0) {
                C0014.f3 = 56;
                iM221 = C0016.m643("ۦۥۣ");
            } else {
                iM221 = (C0013.f2 + C0015.f6) ^ (-1748597);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۟ۤۧۢ, reason: not valid java name and contains not printable characters */
    public static DnsOverHttps m59(Object obj) {
        String str;
        String str2;
        int iM152 = C0013.m152("ۨۤۢ");
        DnsOverHttps dnsOverHttpsBuild = null;
        DnsOverHttps dnsOverHttps = null;
        while (true) {
            switch (iM152) {
                case 1747650:
                case 1753539:
                    iM152 = (C0014.f3 ^ (C0013.f2 + 7562)) <= 0 ? C0014.m221("ۨۦ") : (C0014.f3 - C0016.f9) + 1751653;
                    break;
                case 1747775:
                    str = "۠۟ۡ";
                    iM152 = C0016.m643(str);
                    break;
                case 1747842:
                    if (C0014.f3 + (C0017.f10 % 5048) <= 0) {
                        iM152 = C0015.m552("۠۟ۡ");
                        dnsOverHttps = dnsOverHttpsBuild;
                    } else {
                        str2 = "ۤۨۢ";
                        dnsOverHttps = dnsOverHttpsBuild;
                        iM152 = C0013.m152(str2);
                    }
                    break;
                case 1747866:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        str = "ۦۣۧ";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = (C0017.f10 * C0017.f10) ^ 1081759;
                    }
                    break;
                case 1751591:
                    if (C0014.f3 > 0) {
                        str = "ۣ۠ۢ";
                        dnsOverHttps = null;
                        iM152 = C0016.m643(str);
                    } else {
                        C0017.f10 = 1;
                        str2 = "۠ۥۧ";
                        dnsOverHttps = null;
                        iM152 = C0013.m152(str2);
                    }
                    break;
                case 1751774:
                    break;
                case 1752488:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                    }
                    iM152 = C0014.m221("ۤۢۥ");
                    break;
                case 1752643:
                    dnsOverHttpsBuild = ((DnsOverHttps.Builder) obj).build();
                    iM152 = C0013.m114() <= 0 ? C0015.m552("ۦۣ۠") : C0015.f6 + C0017.f10 + 1747796;
                    break;
                case 1754656:
                    iM152 = (C0014.f3 | C0013.f2) ^ (-1752097);
                    break;
                case 1755494:
                    if (C0017.m696() <= 0) {
                        iM152 = (C0014.f3 | C0013.f2) ^ (-1752097);
                    } else if (C0013.f2 + (C0014.f3 - 6334) >= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۧۨۡ");
                    } else {
                        iM152 = (C0016.f9 * C0013.f2) ^ (-1578497);
                    }
                    break;
                default:
                    break;
            }
            return dnsOverHttps;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۡ۟ۡ, reason: not valid java name and contains not printable characters */
    public static O_0002 m60() {
        String str;
        String str2;
        int iM221 = C0014.m221("ۡۢۦ");
        O_0002 o_0002 = null;
        O_0002 o_00022 = null;
        while (true) {
            switch (iM221) {
                case 1746757:
                    break;
                case 1746784:
                    str2 = C0017.f10 % (C0014.f3 % 3708) <= 0 ? "ۦۣۤ" : "ۡۢۦ";
                    iM221 = C0014.m221(str2);
                    break;
                case 1746944:
                    iM221 = C0014.m221("ۡۦۥ");
                    break;
                case 1748709:
                    if (C0017.m696() < 0) {
                        iM221 = C0014.m221("ۡۦۥ");
                    } else {
                        str2 = "ۥۨۥ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1748832:
                    iM221 = (C0013.f2 + C0015.f6) ^ (-1751738);
                    break;
                case 1748863:
                    if (C0013.f2 - (C0014.f3 % (-5943)) >= 0) {
                        C0013.m114();
                    } else {
                        iM221 = (C0017.f10 * C0013.f2) + 2077887;
                    }
                    break;
                case 1749821:
                case 1754413:
                    iM221 = (C0016.f9 + C0013.f2) ^ 1746805;
                    break;
                case 1752617:
                    str = "ۡۧۥ";
                    o_00022 = null;
                    iM221 = C0016.m643(str);
                    break;
                case 1752738:
                    o_0002 = p_0064.O_0001.f1615O_0001;
                    iM221 = (C0013.f2 | (C0016.f9 % (-1764))) >= 0 ? C0014.m221("ۢۧۢ") : C0015.m552("ۣۨ۠");
                    break;
                case 1755371:
                    if (C0016.f9 - (C0017.f10 ^ (-8731)) <= 0) {
                        C0015.f6 = 2;
                        str = "ۡۢۦ";
                        o_00022 = o_0002;
                        iM221 = C0016.m643(str);
                    } else {
                        iM221 = C0013.f2 + C0015.f6 + 1747926;
                        o_00022 = o_0002;
                    }
                    break;
                default:
                    break;
            }
            return o_00022;
        }
    }

    /* JADX INFO: renamed from: ۟ۥۣۡۤ, reason: not valid java name and contains not printable characters */
    public static void m61(Object obj) {
        String str;
        int iM221 = C0014.m221("ۡ۟ۧ");
        while (true) {
            switch (iM221) {
                case 1746844:
                    iM221 = (C0015.f6 % C0017.f10) ^ (-1748368);
                    continue;
                case 1747719:
                case 1750625:
                    iM221 = (C0015.f6 * C0013.f2) ^ 1970474;
                    continue;
                case 1747927:
                    break;
                case 1748617:
                    if (C0017.m696() > 0) {
                        iM221 = C0015.f6 >= 0 ? C0015.m552("۠ۨ۟") : C0013.f2 + C0013.f2 + 1753245;
                    }
                    break;
                case 1749819:
                    iM221 = (C0015.f6 % C0017.f10) + 1751400;
                    continue;
                case 1751532:
                    return;
                case 1752457:
                    IjkMediaPlayer.loadLibrariesOnce((IjkLibLoader) obj);
                    if (C0016.f9 * (C0015.f6 + 6137) <= 0) {
                        C0016.f9 = 94;
                        iM221 = C0016.m643("ۢۧ۠");
                    } else {
                        iM221 = (C0014.f3 | C0013.f2) + 1751925;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            if (C0017.m696() <= 0) {
                C0013.f2 = 89;
                str = "ۦۣ۠";
            } else {
                str = "ۢۧ۠";
            }
            iM221 = C0013.m152(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۥۣۢۢ, reason: not valid java name and contains not printable characters */
    public static p_0046.O_0001 m62() {
        p_0046.O_0001 o_0001;
        String str;
        p_0046.O_0001 o_00012 = null;
        p_0046.O_0001 o_00013 = null;
        int iM643 = C0016.m643("ۡۥ۠");
        while (true) {
            switch (iM643) {
                case 56297:
                    if (C0013.f2 >= 0) {
                        C0016.m649();
                        str = "ۥۦۧ";
                    } else {
                        str = "ۡۥ۠";
                    }
                    iM643 = C0013.m152(str);
                    break;
                case 1746785:
                    if (C0017.f10 <= 0) {
                        o_0001 = null;
                        iM643 = C0017.m657("۟ۢۤ");
                        o_00013 = o_0001;
                    } else {
                        o_00013 = null;
                        iM643 = C0013.f2 + C0014.f3 + 1755235;
                    }
                    break;
                case 1747681:
                case 1747808:
                    str = "ۡۨۧ";
                    iM643 = C0013.m152(str);
                    break;
                case 1747900:
                    if (C0015.f6 - (C0017.f10 | TbsReaderView.ReaderCallback.READER_PLUGIN_SO_ERR) >= 0) {
                        C0016.m649();
                    }
                    o_00013 = o_00012;
                    iM643 = C0013.m152("ۡۨۧ");
                    break;
                case 1748796:
                    if (C0013.m114() >= 0) {
                        iM643 = C0017.m696() <= 0 ? C0013.m152("۟ۨ") : C0013.f2 + C0014.f3 + 1755451;
                    } else {
                        iM643 = C0013.f2 >= 0 ? C0015.m552("ۣ۠ۤ") : (C0015.f6 - C0014.f3) + 1750944;
                    }
                    break;
                case 1748896:
                    break;
                case 1749606:
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        iM643 = C0013.m152("ۨۨۤ");
                    } else {
                        o_0001 = o_00013;
                        iM643 = C0017.m657("۟ۢۤ");
                        o_00013 = o_0001;
                    }
                    break;
                case 1750751:
                    if (C0013.f2 >= 0) {
                    }
                    break;
                case 1755404:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        iM643 = C0017.m657("ۣۦۢ");
                    } else {
                        iM643 = (C0014.f3 % C0013.f2) + 1747512;
                    }
                    break;
                case 1755620:
                    p_0046.O_0001 o_00014 = p_0046.O_0001.NONE;
                    if (C0017.f10 <= 0) {
                        iM643 = C0015.m552("ۨۡۥ");
                        o_00012 = o_00014;
                    } else {
                        iM643 = C0014.m221("ۣ۠ۧ");
                        o_00012 = o_00014;
                    }
                    break;
                default:
                    break;
            }
            return o_00013;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۦۥ۟, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m63(Object obj, Object obj2) {
        String str;
        OkHttpClient.Builder builder;
        String str2;
        OkHttpClient.Builder builder2 = null;
        OkHttpClient.Builder builder3 = null;
        int iM643 = C0016.m643("ۡ۟۟");
        while (true) {
            switch (iM643) {
                case 1746913:
                case 1751681:
                    if (C0014.m223() <= 0) {
                        str2 = "ۣۤۦ";
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = (C0014.f3 | C0017.f10) + 1749835;
                    }
                    break;
                case 1748609:
                    if (C0015.m553() <= 0) {
                        if (C0014.f3 * (C0013.f2 / TbsListener.ErrorCode.UNLZMA_FAIURE) >= 0) {
                            str = "ۡۥۥ";
                            builder = builder3;
                            builder3 = builder;
                            iM643 = C0016.m643(str);
                        } else {
                            iM643 = (C0014.f3 | C0017.f10) + 1750674;
                        }
                    } else if (C0015.f6 >= 0) {
                        iM643 = C0017.m657("ۦۤ۟");
                    } else {
                        str2 = "ۡۦۣ";
                        iM643 = C0013.m152(str2);
                    }
                    break;
                case 1748673:
                    if (C0017.f10 - (C0016.f9 | (-6658)) <= 0) {
                        C0013.m114();
                        iM643 = C0015.m552("ۡۡۡ");
                    } else {
                        iM643 = (C0015.f6 % C0014.f3) ^ (-1751635);
                    }
                    break;
                case 1748801:
                    if (C0016.f9 <= 0) {
                        builder3 = null;
                        iM643 = C0015.m552("ۣۨ۟");
                    } else {
                        str = "ۡۡۡ";
                        builder = null;
                        builder3 = builder;
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1748830:
                    if (C0017.f10 + (C0014.f3 * 9417) <= 0) {
                        C0013.m114();
                        iM643 = C0016.m643("ۣۧۧ");
                    } else {
                        str = "ۡۥۥ";
                        builder = builder3;
                        builder3 = builder;
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1748857:
                    if (C0015.f6 >= 0) {
                        iM643 = C0017.m657("ۦۤ۟");
                    } else {
                        str2 = "ۡۦۣ";
                        iM643 = C0013.m152(str2);
                    }
                    break;
                case 1750658:
                    break;
                case 1751497:
                    OkHttpClient.Builder builderCache = ((OkHttpClient.Builder) obj).cache((Cache) obj2);
                    if (C0016.f9 <= 0) {
                        builder2 = builderCache;
                        iM643 = C0014.m221("۟ۦۨ");
                    } else {
                        builder2 = builderCache;
                        iM643 = C0017.m657("ۣۨ۟");
                    }
                    break;
                case 1754507:
                    iM643 = (C0016.f9 % C0013.f2) + 1748561;
                    break;
                case 1755460:
                    builder3 = builder2;
                    iM643 = (C0013.f2 % C0016.f9) ^ (-1750796);
                    break;
                default:
                    break;
            }
            return builder3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۦۥۡ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m64(Object obj, Object obj2) {
        String str;
        String str2;
        OkHttpClient.Builder builderDns;
        String str3;
        String str4;
        String str5;
        int iM643 = C0016.m643("ۡۨۢ");
        OkHttpClient.Builder builder = null;
        OkHttpClient.Builder builder2 = null;
        while (true) {
            switch (iM643) {
                case 56538:
                    if ((C0014.f3 ^ (C0013.f2 / 5413)) <= 0) {
                        C0013.f2 = 23;
                        str5 = "۟ۦۧ";
                    } else {
                        str5 = "ۥۧۦ";
                    }
                    iM643 = C0016.m643(str5);
                    builder2 = null;
                    break;
                case 1746911:
                    break;
                case 1746912:
                    if (C0015.f6 < 0) {
                        str4 = "ۡۡۡ";
                        iM643 = C0017.m657(str4);
                    } else {
                        str3 = "۠ۢۦ";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1748673:
                    if (C0017.f10 + (C0015.f6 ^ 33) <= 0) {
                        iM643 = C0016.m643("۟ۦۦ");
                    } else {
                        str3 = "ۧۡ";
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1748770:
                    builderDns = ((OkHttpClient.Builder) obj).dns((Dns) obj2);
                    if (C0013.m114() > 0) {
                        str = "ۥۢۦ";
                        builder = builderDns;
                        iM643 = C0017.m657(str);
                    } else {
                        C0014.f3 = 19;
                        str2 = "ۧۡ";
                        iM643 = C0017.m657(str2);
                        builder = builderDns;
                    }
                    break;
                case 1748891:
                    if (C0013.m114() >= 0) {
                        if (C0014.f3 <= 0) {
                            C0016.m649();
                            iM643 = C0015.m552("ۡۨۢ");
                        } else {
                            iM643 = (C0013.f2 | C0015.f6) + 1749027;
                        }
                    } else if (C0015.f6 < 0) {
                        str3 = "۠ۢۦ";
                        iM643 = C0017.m657(str3);
                    } else {
                        str4 = "ۡۡۡ";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1750784:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 55;
                        str4 = "۟ۨۦ";
                        iM643 = C0017.m657(str4);
                    } else {
                        iM643 = (C0013.f2 - C0016.f9) + 1749727;
                    }
                    break;
                case 1752553:
                    str2 = "۟ۦۦ";
                    builderDns = builder;
                    builder2 = builder;
                    iM643 = C0017.m657(str2);
                    builder = builderDns;
                    break;
                case 1752708:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 85;
                        iM643 = C0015.m552("ۣۧۤ");
                    } else {
                        str = "ۦۤ۠";
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1753570:
                case 1753631:
                    if (C0013.f2 + (C0015.f6 / 4776) >= 0) {
                        C0014.f3 = 5;
                        str = "ۦ۠ۦ";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0016.f9 ^ C0016.f9) + 1746911;
                    }
                    break;
                default:
                    break;
            }
            return builder2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۟ۧۧۧ۠, reason: not valid java name and contains not printable characters */
    public static void m65(Object obj, Object obj2) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۥۡۨ");
        while (true) {
            switch (iM657) {
                case 56381:
                case 1749700:
                    if (C0016.f9 % (C0017.f10 % (-7603)) <= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۧۧ");
                    } else {
                        iM657 = (C0015.f6 ^ C0017.f10) + 1749662;
                    }
                    break;
                case 1746816:
                    ((ExoMediaSourceHelper) obj).setOkClient((OkHttpClient) obj2);
                    iM657 = (C0015.f6 - C0013.f2) + 1749991;
                    break;
                case 1749610:
                    break;
                case 1750633:
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 41;
                        str2 = "ۢۧۨ";
                        iM657 = C0015.m552(str2);
                    } else {
                        iM657 = C0015.f6 + C0014.f3 + 1754689;
                    }
                    break;
                case 1752524:
                    if (C0013.m114() > 0) {
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 65;
                            str = "ۧۢۨ";
                        } else {
                            str = "ۣ۟ۤ";
                        }
                        iM657 = C0017.m657(str);
                    } else if (C0017.f10 <= 0) {
                        C0014.f3 = 41;
                        str2 = "ۢۧۨ";
                        iM657 = C0015.m552(str2);
                    } else {
                        iM657 = C0015.f6 + C0014.f3 + 1754689;
                    }
                    break;
                case 1752550:
                    iM657 = (C0014.f3 / C0017.f10) + 1752524;
                    break;
                case 1754477:
                    if (C0015.f6 * (C0013.f2 % 7983) <= 0) {
                        C0015.f6 = 56;
                        iM657 = C0013.m152("ۣۢۨ");
                    } else {
                        str2 = "ۢ۟";
                        iM657 = C0015.m552(str2);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣ۠۟ۡ, reason: not valid java name and contains not printable characters */
    public static ConnectionSpec m66() {
        String str;
        ConnectionSpec connectionSpec;
        String str2;
        ConnectionSpec connectionSpec2 = null;
        ConnectionSpec connectionSpec3 = null;
        int iM221 = C0014.m221("ۣۤ");
        while (true) {
            switch (iM221) {
                case 56417:
                    if (C0015.m553() < 0) {
                        str = "۟ۤ۠";
                        iM221 = C0014.m221(str);
                    } else if (C0014.f3 - (C0015.f6 % 2321) <= 0) {
                        iM221 = C0014.m221("ۣۦۤ");
                    } else {
                        str2 = "ۣۣ۠";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1746780:
                    if (C0013.m114() <= 0) {
                        connectionSpec = connectionSpec2;
                        iM221 = C0017.m657("ۥۧ۠");
                        connectionSpec3 = connectionSpec;
                    } else {
                        connectionSpec3 = connectionSpec2;
                        iM221 = (C0016.f9 % C0015.f6) ^ 1754129;
                    }
                    break;
                case 1746843:
                    connectionSpec2 = ConnectionSpec.RESTRICTED_TLS;
                    if (C0014.m223() <= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("۠ۢۨ");
                    } else {
                        iM221 = (C0013.f2 ^ C0013.f2) + 1746780;
                    }
                    break;
                case 1746940:
                case 1747750:
                    if (C0014.f3 % (C0016.f9 + 8348) <= 0) {
                        str2 = "ۨ۠ۧ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0015.f6 ^ C0013.f2) + 1753884;
                    }
                    break;
                case 1748833:
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 75;
                        str = "ۥۢ";
                    } else {
                        str = "ۣۤ";
                    }
                    iM221 = C0014.m221(str);
                    break;
                case 1750566:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 45;
                        iM221 = C0013.m152("۟ۧۤ");
                    } else {
                        iM221 = (C0015.f6 / C0015.f6) + 1752612;
                    }
                    break;
                case 1752613:
                    connectionSpec = null;
                    iM221 = C0017.m657("ۥۧ۠");
                    connectionSpec3 = connectionSpec;
                    break;
                case 1752702:
                    iM221 = (C0015.f6 * C0017.f10) + 2383215;
                    break;
                case 1754539:
                    break;
                case 1755340:
                    if (C0014.f3 - (C0015.f6 % 2321) <= 0) {
                        iM221 = C0014.m221("ۣۦۤ");
                    } else {
                        str2 = "ۣۣ۠";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                default:
                    break;
            }
            return connectionSpec3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۠۠۠ۨ, reason: not valid java name and contains not printable characters */
    public static void m67(Object obj, Object obj2) {
        String str;
        int iM643 = C0016.m643("۠ۨۤ");
        while (true) {
            switch (iM643) {
                case 1747843:
                    iM643 = C0017.m696() <= 0 ? C0013.m152("ۨۢۨ") : (C0017.f10 / C0015.f6) + 1749822;
                    break;
                case 1747932:
                    if (C0014.m223() > 0) {
                        iM643 = C0016.f9 - (C0017.f10 + 8531) >= 0 ? C0015.m552("۠ۥۨ") : (C0016.f9 ^ C0014.f3) + 1749692;
                    } else if (C0017.m696() <= 0) {
                    }
                    break;
                case 1749821:
                    iM643 = (C0016.f9 ^ C0016.f9) ^ 1753542;
                    break;
                case 1750597:
                    ((AddressItem) obj).setLiveUrl((String) obj2);
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 33;
                        iM643 = C0017.m657("۠ۨۤ");
                    } else {
                        str = "ۨۨۡ";
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1752458:
                case 1753542:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 72;
                        str = "ۡ۠ۡ";
                        iM643 = C0016.m643(str);
                    } else {
                        iM643 = (C0015.f6 ^ C0016.f9) + 1756318;
                    }
                    break;
                case 1754538:
                    iM643 = (C0016.f9 + C0017.f10) ^ 1748787;
                    break;
                case 1755617:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x007a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۡۦۥ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient m68(Object obj) {
        String str;
        String str2;
        int iM657 = C0017.m657("ۥۥۢ");
        OkHttpClient okHttpClientBuild = null;
        OkHttpClient okHttpClient = null;
        while (true) {
            switch (iM657) {
                case 56356:
                case 1754662:
                    if ((C0016.f9 ^ (C0017.f10 / 9797)) <= 0) {
                        C0017.f10 = 36;
                        iM657 = C0014.m221("۟ۥۢ");
                    } else {
                        str = "ۥ۟ۡ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747741:
                    if (C0013.f2 + (C0017.f10 % 6768) <= 0) {
                        C0015.f6 = 15;
                        str = "۟ۧۡ";
                    } else {
                        str = "ۥۥۢ";
                    }
                    iM657 = C0017.m657(str);
                    break;
                case 1751530:
                    if ((C0013.f2 | (C0014.f3 * (-7001))) >= 0) {
                        str2 = "۠ۢ۟";
                        okHttpClient = okHttpClientBuild;
                        iM657 = C0017.m657(str2);
                    } else {
                        iM657 = (C0015.f6 / C0016.f9) ^ (-1752456);
                        okHttpClient = okHttpClientBuild;
                    }
                    break;
                case 1751687:
                    iM657 = C0013.m114() <= 0 ? C0014.m221("ۧۤ۠") : (C0013.f2 % C0015.f6) + 1755981;
                    break;
                case 1752455:
                    break;
                case 1752642:
                    if (C0017.m696() >= 0) {
                        iM657 = (C0013.f2 ^ C0013.f2) + 1753696;
                    } else if (C0014.m223() <= 0) {
                        C0015.f6 = 26;
                        iM657 = C0017.m657("ۣۤۨ");
                    } else {
                        iM657 = C0017.m657("ۤۥۨ");
                    }
                    break;
                case 1753601:
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 26;
                        iM657 = C0017.m657("ۣۤۨ");
                    } else {
                        iM657 = C0017.m657("ۤۥۨ");
                    }
                    break;
                case 1753696:
                    okHttpClientBuild = ((OkHttpClient.Builder) obj).build();
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                    }
                    iM657 = C0017.m657("ۤ۠ۦ");
                    break;
                case 1754531:
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۤۥۨ");
                    } else {
                        iM657 = (C0015.f6 * C0013.f2) + 1449312;
                    }
                    break;
                case 1755587:
                    str2 = "ۧۤ۠";
                    okHttpClient = null;
                    iM657 = C0017.m657(str2);
                    break;
                default:
                    break;
            }
            return okHttpClient;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۠ۤ۠ۥ, reason: not valid java name and contains not printable characters */
    public static UnitsManager m69(Object obj) {
        Object obj2;
        UnitsManager unitsManager;
        String str;
        UnitsManager unitsManager2;
        UnitsManager unitsManager3 = null;
        UnitsManager unitsManager4 = null;
        int iM657 = C0017.m657("ۥۧۤ");
        while (true) {
            switch (iM657) {
                case 1747712:
                    break;
                case 1747781:
                    if (C0016.f9 % (C0015.f6 | 9326) <= 0) {
                        C0015.f6 = 42;
                        unitsManager4 = unitsManager3;
                        iM657 = C0017.m657("ۨۡۤ");
                    } else {
                        obj2 = "۠ۡۡ";
                        unitsManager = unitsManager3;
                        unitsManager4 = unitsManager3;
                        unitsManager3 = unitsManager;
                        iM657 = C0015.m552(obj2);
                    }
                    break;
                case 1748616:
                    iM657 = (C0014.f3 - C0014.f3) ^ 1751531;
                    break;
                case 1748702:
                    unitsManager4 = null;
                    iM657 = (C0014.f3 * C0017.f10) + 1286393;
                    break;
                case 1750562:
                    iM657 = (C0015.f6 | C0017.f10) ^ (-1748701);
                    break;
                case 1750722:
                    unitsManager2 = ((AutoSizeConfig) obj).getUnitsManager();
                    if (C0015.f6 % (C0017.f10 ^ (-6575)) >= 0) {
                        iM657 = C0013.m152("ۣۦۧ");
                        unitsManager3 = unitsManager2;
                    } else {
                        obj2 = "ۣ۠ۨ";
                        unitsManager = unitsManager2;
                        unitsManager3 = unitsManager;
                        iM657 = C0015.m552(obj2);
                    }
                    break;
                case 1750756:
                case 1751531:
                    if (C0016.f9 / (C0015.f6 - 4321) != 0) {
                        iM657 = C0017.m657("ۣۡۨ");
                    } else {
                        str = "۠ۡۡ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1750788:
                    iM657 = (C0017.f10 * C0016.f9) ^ 2047904;
                    break;
                case 1752706:
                    if (C0017.m696() <= 0) {
                        iM657 = (C0017.f10 * C0016.f9) ^ 2047904;
                    } else if (C0016.m649() < 0) {
                        str = "ۣۥۤ";
                        iM657 = C0017.m657(str);
                    } else {
                        C0013.f2 = 85;
                        unitsManager2 = unitsManager3;
                        obj2 = "ۣ۠ۨ";
                        unitsManager = unitsManager2;
                        unitsManager3 = unitsManager;
                        iM657 = C0015.m552(obj2);
                    }
                    break;
                case 1755403:
                    if ((C0015.f6 ^ (C0015.f6 / (-8243))) >= 0) {
                        C0015.m553();
                        str = "ۨۨۧ";
                        iM657 = C0017.m657(str);
                    } else {
                        iM657 = (C0014.f3 - C0013.f2) + 1751749;
                    }
                    break;
                default:
                    break;
            }
            return unitsManager4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x002a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۡ۟۟ۡ, reason: not valid java name and contains not printable characters */
    public static void m70(Object obj, Object obj2) {
        String str;
        int iM221 = C0014.m221("۟۟ۧ");
        while (true) {
            switch (iM221) {
                case 56572:
                    break;
                case 1746695:
                    if (C0014.m223() > 0) {
                        iM221 = C0015.m552("۟ۦۦ");
                    } else if (C0014.f3 + (C0016.f9 - 3969) >= 0) {
                        C0016.f9 = 51;
                        iM221 = C0015.m552("۠ۨۧ");
                    } else {
                        iM221 = C0017.m657("ۦۨۦ");
                    }
                    break;
                case 1746911:
                    p_0124.O_0001.O_0001(obj, (String) obj2);
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("۟۟ۧ");
                    } else {
                        iM221 = (C0013.f2 ^ C0017.f10) ^ (-56897);
                    }
                    break;
                case 1748706:
                case 1750749:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 84;
                        iM221 = C0013.m152("ۨۨۢ");
                    } else {
                        str = "ۨۤ";
                        iM221 = C0015.m552(str);
                    }
                    break;
                case 1750569:
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        str = "ۣۡۧ";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = (C0015.f6 | C0015.f6) + 1747470;
                    }
                    break;
                case 1751653:
                    if (C0014.f3 + (C0016.f9 - 3969) >= 0) {
                        C0016.f9 = 51;
                        iM221 = C0015.m552("۠ۨۧ");
                    } else {
                        iM221 = C0017.m657("ۦۨۦ");
                    }
                    break;
                case 1753700:
                    iM221 = (C0015.f6 * C0014.f3) + 2187074;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۢۢۧ, reason: not valid java name and contains not printable characters */
    public static String m71() {
        String str;
        String str2;
        String str3;
        String str4;
        int iM657 = C0017.m657("ۣۤ۠");
        String strUserAgent = null;
        String str5 = null;
        while (true) {
            switch (iM657) {
                case 1746723:
                    iM657 = (C0016.f9 / C0016.f9) + 1749851;
                    break;
                case 1746786:
                case 1746908:
                    if ((C0013.f2 ^ (C0013.f2 % (-7649))) == 0) {
                        str3 = "ۣۨ۟";
                        iM657 = C0015.m552(str3);
                    } else {
                        str2 = "۠۟۟";
                        iM657 = C0016.m643(str2);
                    }
                    break;
                case 1749824:
                    if ((C0017.f10 ^ (C0016.f9 - 155)) <= 0) {
                        iM657 = C0015.m552("ۥ۠ۡ");
                        str5 = null;
                    } else {
                        str = "ۦۣۣ";
                        str5 = null;
                        iM657 = C0014.m221(str);
                    }
                    break;
                case 1749852:
                    iM657 = (C0016.f9 * C0016.f9) + 1554460;
                    break;
                case 1750810:
                    break;
                case 1751527:
                    if (C0014.m223() <= 0) {
                        iM657 = (C0016.f9 / C0016.f9) + 1749851;
                    } else if (C0014.f3 - (C0017.f10 / (-2597)) <= 0) {
                        C0016.m649();
                        iM657 = C0015.m552("ۢۧۥ");
                    } else {
                        str4 = "ۥ۠ۡ";
                        iM657 = C0015.m552(str4);
                    }
                    break;
                case 1751681:
                    str3 = C0017.f10 <= 0 ? "۟ۤۡ" : "ۣۤ۠";
                    iM657 = C0015.m552(str3);
                    break;
                case 1752486:
                    strUserAgent = Version.userAgent();
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 66;
                        str4 = "۟۠ۤ";
                        iM657 = C0015.m552(str4);
                    } else {
                        iM657 = (C0015.f6 | C0013.f2) ^ (-1755275);
                    }
                    break;
                case 1753542:
                    if (C0016.m649() < 0) {
                        str2 = "۟ۦۣ";
                        iM657 = C0016.m643(str2);
                    } else {
                        C0014.f3 = 83;
                        str = "ۦۣۣ";
                        iM657 = C0014.m221(str);
                    }
                    break;
                case 1755530:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 0;
                        iM657 = C0016.m643("ۣۤ۠");
                        str5 = strUserAgent;
                    } else {
                        iM657 = (C0013.f2 - C0013.f2) ^ 1750810;
                        str5 = strUserAgent;
                    }
                    break;
                default:
                    break;
            }
            return str5;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۢۥ, reason: not valid java name and contains not printable characters */
    public static AutoSizeConfig m72() {
        AutoSizeConfig autoSizeConfig;
        AutoSizeConfig autoSizeConfig2 = null;
        AutoSizeConfig autoSizeConfig3 = null;
        int iM152 = C0013.m152("ۢۨۨ");
        while (true) {
            switch (iM152) {
                case 1747648:
                case 1750534:
                    iM152 = C0015.f6 % (C0013.f2 % 7141) >= 0 ? C0017.m657("ۦ۟۠") : (C0017.f10 * C0015.f6) + 2384917;
                    break;
                case 1747780:
                    break;
                case 1748618:
                    if (C0013.f2 - (C0017.f10 * (-4511)) <= 0) {
                        C0014.m223();
                        iM152 = C0016.m643("ۢۨۨ");
                    } else {
                        iM152 = (C0013.f2 ^ C0013.f2) ^ 1747648;
                    }
                    break;
                case 1748642:
                    break;
                case 1749733:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        autoSizeConfig = autoSizeConfig2;
                        autoSizeConfig3 = null;
                        iM152 = C0016.m643("ۦۢۤ");
                        autoSizeConfig2 = autoSizeConfig;
                    } else {
                        autoSizeConfig3 = null;
                        iM152 = C0017.f10 + C0016.f9 + 1747355;
                    }
                    break;
                case 1749858:
                    iM152 = C0013.m114() >= 0 ? C0016.m643("ۨ۟۟") : (C0015.f6 - C0016.f9) + 1754882;
                    break;
                case 1750628:
                    if (C0013.f2 + (C0013.f2 - 2583) >= 0) {
                        C0013.f2 = 7;
                        iM152 = C0017.m657("ۧۦ۟");
                    } else {
                        iM152 = (C0013.f2 / C0015.f6) + 1749858;
                    }
                    break;
                case 1753512:
                    if (C0015.f6 >= 0) {
                        C0017.m696();
                        autoSizeConfig3 = autoSizeConfig2;
                        iM152 = C0014.m221("ۣۣۢ");
                    } else {
                        autoSizeConfig = autoSizeConfig2;
                        autoSizeConfig3 = autoSizeConfig2;
                        iM152 = C0015.m552("ۡ۠ۡ");
                        autoSizeConfig2 = autoSizeConfig;
                    }
                    break;
                case 1753665:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM152 = C0015.m552("ۡ۟ۨ");
                    } else {
                        iM152 = C0015.m552("ۢۤۧ");
                    }
                    break;
                case 1755336:
                    autoSizeConfig = AutoSizeConfig.getInstance();
                    if (C0013.f2 < 0) {
                        iM152 = C0016.m643("ۦۢۤ");
                        autoSizeConfig2 = autoSizeConfig;
                    } else {
                        C0016.m649();
                        iM152 = C0015.m552("ۡ۠ۡ");
                        autoSizeConfig2 = autoSizeConfig;
                    }
                    break;
                default:
                    break;
            }
            return autoSizeConfig3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۡۢ۟, reason: not valid java name and contains not printable characters */
    public static void m73(Object obj) {
        String str;
        int iM657 = C0017.m657("ۤۢ");
        while (true) {
            switch (iM657) {
                case 56446:
                    if (C0015.m553() <= 0) {
                        iM657 = C0014.m223() <= 0 ? C0015.m552("ۡۢۨ") : (C0016.f9 * C0013.f2) ^ (-1601117);
                    } else {
                        str = "ۡۢۨ";
                        iM657 = C0014.m221(str);
                    }
                    break;
                case 1748711:
                    str = "ۤ۠۠";
                    iM657 = C0014.m221(str);
                    break;
                case 1749664:
                    break;
                case 1751524:
                case 1754504:
                    iM657 = C0017.m657("ۢۢ۠");
                    break;
                case 1751554:
                    if (C0014.f3 / (C0014.f3 * (-4961)) != 0) {
                        C0014.m223();
                        str = "ۧۨ";
                        iM657 = C0014.m221(str);
                    } else {
                        iM657 = (C0015.f6 / C0017.f10) + 56446;
                    }
                    break;
                case 1751775:
                    str = "ۡۢۨ";
                    iM657 = C0014.m221(str);
                    break;
                case 1754655:
                    p_0074.O_0001.setUserAgent((String) obj);
                    str = "ۢۢ۠";
                    iM657 = C0014.m221(str);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۡۤۥ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m74(Object obj, long j, Object obj2) {
        OkHttpClient.Builder builderConnectTimeout;
        String str;
        OkHttpClient.Builder builder;
        OkHttpClient.Builder builder2 = null;
        OkHttpClient.Builder builder3 = null;
        int iM152 = C0013.m152("ۦۧۧ");
        while (true) {
            switch (iM152) {
                case 56295:
                case 1750664:
                    if (C0015.f6 / (C0017.f10 | (-4361)) != 0) {
                        C0017.m696();
                        iM152 = C0013.m152("۟ۢۥ");
                    } else {
                        iM152 = (C0014.f3 % C0015.f6) ^ 1754015;
                    }
                    break;
                case 56320:
                    builderConnectTimeout = ((OkHttpClient.Builder) obj).connectTimeout(j, (TimeUnit) obj2);
                    if (C0014.f3 > 0) {
                        builder2 = builderConnectTimeout;
                        iM152 = (C0014.f3 - C0017.f10) + 1753893;
                    } else {
                        builder2 = builderConnectTimeout;
                        iM152 = C0017.m657("۠۠");
                    }
                    break;
                case 1747687:
                    if ((C0017.f10 ^ (C0015.f6 ^ (-9948))) <= 0) {
                        builder3 = null;
                        iM152 = C0017.m657("ۡ۠ۧ");
                    } else {
                        str = "۠ۥۡ";
                        builder = null;
                        builder3 = builder;
                        iM152 = C0017.m657(str);
                    }
                    break;
                case 1747779:
                    iM152 = (C0017.f10 * C0015.f6) + 2383962;
                    break;
                case 1747836:
                    iM152 = (C0017.f10 - C0016.f9) ^ 1751027;
                    break;
                case 1748648:
                    if (C0013.m114() <= 0) {
                        str = "ۡۥۡ";
                        builder = builder3;
                        builder3 = builder;
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0017.f10 - C0014.f3) + 1747521;
                    }
                    break;
                case 1749855:
                    iM152 = C0015.m552("ۦۧۧ");
                    break;
                case 1753516:
                    break;
                case 1753635:
                    builder3 = builder2;
                    iM152 = (C0017.f10 % C0015.f6) + 1753470;
                    break;
                case 1753670:
                    if (C0017.m696() >= 0) {
                        if (C0014.f3 - (C0017.f10 - 7279) <= 0) {
                            C0015.f6 = 47;
                            iM152 = C0013.m152("ۢۨۥ");
                        } else {
                            builderConnectTimeout = builder2;
                            builder2 = builderConnectTimeout;
                            iM152 = C0017.m657("۠۠");
                        }
                    } else if (C0013.m114() <= 0) {
                        str = "ۡۥۡ";
                        builder = builder3;
                        builder3 = builder;
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0017.f10 - C0014.f3) + 1747521;
                    }
                    break;
                default:
                    break;
            }
            return builder3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۡۨۦ, reason: not valid java name and contains not printable characters */
    public static ConnectionSpec m75() {
        String str;
        String str2;
        ConnectionSpec connectionSpec;
        String str3;
        int iM657 = C0017.m657("ۣۢ۟");
        ConnectionSpec connectionSpec2 = null;
        ConnectionSpec connectionSpec3 = null;
        while (true) {
            switch (iM657) {
                case 56320:
                    if (C0017.f10 % (C0016.f9 % 8236) <= 0) {
                        C0015.f6 = 83;
                        str3 = "ۢۤۧ";
                        connectionSpec = connectionSpec2;
                        connectionSpec3 = connectionSpec2;
                        iM657 = C0016.m643(str3);
                        connectionSpec2 = connectionSpec;
                    } else {
                        iM657 = C0016.m643("ۥۣۥ");
                        connectionSpec3 = connectionSpec2;
                    }
                    break;
                case 1747903:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        str = "۠۠";
                    } else {
                        str = "ۦۧۤ";
                    }
                    iM657 = C0015.m552(str);
                    connectionSpec3 = null;
                    break;
                case 1748676:
                case 1749733:
                    if (C0015.f6 * (C0016.f9 - 3010) <= 0) {
                        C0016.f9 = 87;
                        str2 = "ۢ۟ۥ";
                    } else {
                        str2 = "ۥۣۥ";
                    }
                    iM657 = C0013.m152(str2);
                    break;
                case 1749668:
                    iM657 = (C0016.f9 - C0016.f9) ^ 1749694;
                    break;
                case 1749694:
                    if (C0013.m114() >= 0) {
                        if (C0017.f10 - (C0013.f2 - 2033) <= 0) {
                            C0017.m696();
                            iM657 = C0013.m152("ۦ۠ۨ");
                        } else {
                            iM657 = C0015.m552("ۣ۟ۡ");
                        }
                    } else if (C0013.f2 / (C0017.f10 + 8834) != 0) {
                        C0013.m114();
                        iM657 = C0016.m643("ۤۨ۟");
                    } else {
                        iM657 = (C0014.f3 % C0016.f9) + 1753333;
                    }
                    break;
                case 1750533:
                    connectionSpec = ConnectionSpec.CLEARTEXT;
                    str3 = "۠۠";
                    iM657 = C0016.m643(str3);
                    connectionSpec2 = connectionSpec;
                    break;
                case 1751590:
                    if (C0013.f2 / (C0017.f10 + 8834) != 0) {
                        C0013.m114();
                        iM657 = C0016.m643("ۤۨ۟");
                    } else {
                        iM657 = (C0014.f3 % C0016.f9) + 1753333;
                    }
                    break;
                case 1752583:
                    break;
                case 1753454:
                    iM657 = C0015.m552("۠ۧۦ");
                    break;
                case 1753667:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 40;
                        iM657 = C0015.m552("ۣ۟ۡ");
                    } else {
                        iM657 = (C0014.f3 % C0014.f3) + 1748676;
                    }
                    break;
                default:
                    break;
            }
            return connectionSpec3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۡۨۧۦ, reason: not valid java name and contains not printable characters */
    public static DnsOverHttps.Builder m76(Object obj, Object obj2) {
        String str;
        DnsOverHttps.Builder builder;
        int iM657 = C0017.m657("۠ۧ۟");
        DnsOverHttps.Builder builderUrl = null;
        DnsOverHttps.Builder builder2 = null;
        while (true) {
            switch (iM657) {
                case 56475:
                    str = "ۣ۟۟";
                    builder = builderUrl;
                    iM657 = C0015.m552(str);
                    builder2 = builder;
                    break;
                case 56476:
                    if (C0015.f6 / (C0017.f10 % 2977) != 0) {
                        C0017.f10 = 31;
                        iM657 = C0014.m221("ۥۡ");
                    } else {
                        iM657 = (C0014.f3 - C0013.f2) + 1749731;
                    }
                    break;
                case 1746691:
                    break;
                case 1747686:
                case 1750688:
                    iM657 = (C0017.f10 + C0016.f9) ^ 1745900;
                    break;
                case 1747896:
                    if (C0013.m114() >= 0) {
                        iM657 = C0017.m657(C0013.f2 - (C0013.f2 * (-571)) >= 0 ? "ۢ۠ۤ" : "ۨۤۨ");
                    } else {
                        str = "ۢ۠ۤ";
                        builder = builder2;
                        iM657 = C0015.m552(str);
                        builder2 = builder;
                    }
                    break;
                case 1748677:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 52;
                        str = "ۦ۟";
                        builder = builder2;
                    } else {
                        str = "۠ۧ۟";
                        builder = builder2;
                    }
                    iM657 = C0015.m552(str);
                    builder2 = builder;
                    break;
                case 1749606:
                    if (C0017.f10 * C0016.f9 * 7445 >= 0) {
                        C0013.f2 = 57;
                        iM657 = C0017.m657("۠۠ۦ");
                    } else {
                        iM657 = (C0014.f3 / C0016.f9) ^ 1754377;
                    }
                    break;
                case 1750819:
                    str = "ۢ۠ۤ";
                    builder = builder2;
                    iM657 = C0015.m552(str);
                    builder2 = builder;
                    break;
                case 1754376:
                    if (C0013.f2 - (C0013.f2 ^ 9114) <= 0) {
                        C0014.m223();
                        iM657 = C0015.m552("ۥ۠");
                        builder2 = null;
                    } else {
                        iM657 = (C0015.f6 * C0015.f6) - 544149;
                        builder2 = null;
                    }
                    break;
                case 1755500:
                    builderUrl = ((DnsOverHttps.Builder) obj).url((HttpUrl) obj2);
                    if (C0017.f10 / (C0017.f10 + 8476) != 0) {
                        C0014.f3 = 70;
                        iM657 = C0013.m152("ۨۤۨ");
                    } else {
                        iM657 = C0016.m643("ۥ۠");
                    }
                    break;
                default:
                    break;
            }
            return builder2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x008a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۢ۟ۨ, reason: not valid java name and contains not printable characters */
    public static UnitsManager m77(Object obj, boolean z) {
        UnitsManager unitsManager;
        String str;
        UnitsManager supportDP = null;
        UnitsManager unitsManager2 = null;
        int iM657 = C0017.m657("۟ۢۨ");
        while (true) {
            switch (iM657) {
                case 56388:
                    break;
                case 56451:
                    if (C0014.f3 <= 0) {
                        unitsManager = supportDP;
                        iM657 = C0015.m552("ۢۧۤ");
                        unitsManager2 = unitsManager;
                    } else {
                        unitsManager2 = supportDP;
                        iM657 = (C0013.f2 % C0016.f9) + 56782;
                    }
                    break;
                case 1746789:
                    if (C0013.m114() >= 0) {
                        if (C0013.f2 >= 0) {
                            iM657 = C0014.m221("۠ۧۧ");
                        } else {
                            unitsManager = unitsManager2;
                            iM657 = C0015.m552("ۢۧۤ");
                            unitsManager2 = unitsManager;
                        }
                    } else if (C0017.f10 / (C0015.f6 % 9785) >= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۨۧۦ");
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 1755371;
                    }
                    break;
                case 1747745:
                    if (C0017.f10 / (C0015.f6 % 9785) >= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۨۧۦ");
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 1755371;
                    }
                    break;
                case 1747835:
                case 1751563:
                    str = "ۢۦ";
                    iM657 = C0016.m643(str);
                    break;
                case 1747904:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        iM657 = C0017.m657("۟ۢۨ");
                    } else {
                        iM657 = (C0015.f6 * C0015.f6) + 1150938;
                    }
                    break;
                case 1749823:
                    supportDP = ((UnitsManager) obj).setSupportDP(z);
                    if (C0016.f9 + (C0015.f6 - 8677) >= 0) {
                        C0015.f6 = 79;
                    }
                    iM657 = C0017.m657("ۤۧ");
                    break;
                case 1753422:
                    if (C0013.f2 % (C0016.f9 - 6860) >= 0) {
                        C0015.f6 = 25;
                        str = "ۤۤ۟";
                    } else {
                        str = "۟ۢۨ";
                    }
                    iM657 = C0016.m643(str);
                    break;
                case 1754409:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        unitsManager2 = null;
                        iM657 = C0015.m552("ۦ۟ۧ");
                    } else {
                        unitsManager2 = null;
                        iM657 = C0014.f3 + C0014.f3 + 1746778;
                    }
                    break;
                case 1755369:
                    iM657 = (C0014.f3 * C0013.f2) + 1976231;
                    break;
                default:
                    break;
            }
            return unitsManager2;
        }
    }

    /* JADX INFO: renamed from: ۣۣۣۤ, reason: not valid java name and contains not printable characters */
    public static DnsOverHttps.Builder m78(Object obj, Object obj2) {
        DnsOverHttps.Builder builder = null;
        DnsOverHttps.Builder builder2 = null;
        int iM657 = C0017.m657("۟ۨۤ");
        while (true) {
            switch (iM657) {
                case 1746695:
                case 1749697:
                    if (C0015.f6 - (C0016.f9 % (-7906)) >= 0) {
                        iM657 = C0013.m152("ۧۤ۟");
                    } else {
                        iM657 = (C0017.f10 * C0014.f3) + 1288466;
                        continue;
                    }
                    break;
                case 1746971:
                    if (C0017.m696() < 0) {
                        break;
                    } else if (C0016.m649() >= 0) {
                        C0013.f2 = 33;
                        iM657 = C0013.m152("ۣۢۢ");
                    } else {
                        iM657 = C0014.m221("ۨ۟ۢ");
                    }
                    break;
                case 1748893:
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                        iM657 = C0017.m657("ۣۤۢ");
                    } else {
                        iM657 = (C0015.f6 - C0014.f3) + 1755779;
                        continue;
                    }
                    break;
                case 1750689:
                    return builder2;
                case 1751622:
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM657 = C0016.m643("ۧۢۡ");
                    } else {
                        iM657 = (C0014.f3 / C0013.f2) ^ (-1746972);
                        continue;
                    }
                    break;
                case 1752487:
                    break;
                case 1752490:
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 25;
                        iM657 = C0016.m643("ۣۤۥ");
                    } else {
                        iM657 = (C0016.f9 ^ C0014.f3) + 1748792;
                        continue;
                    }
                    break;
                case 1754441:
                    if (C0016.f9 + (C0013.f2 % (-2621)) <= 0) {
                    }
                    builder2 = null;
                    iM657 = C0016.m643("ۥ۠ۥ");
                    continue;
                case 1754563:
                    builder2 = builder;
                    iM657 = C0015.m552(C0014.f3 <= 0 ? "۟۟ۧ" : "ۣۤۢ");
                    continue;
                case 1755339:
                    DnsOverHttps.Builder builderClient = ((DnsOverHttps.Builder) obj).client((OkHttpClient) obj2);
                    if ((C0014.f3 | (C0017.f10 - 8704)) >= 0) {
                        iM657 = C0016.m643("ۨ۟ۢ");
                        builder = builderClient;
                    } else {
                        iM657 = 1754563 + (C0013.f2 / C0017.f10);
                        builder = builderClient;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            if (C0013.m114() <= 0) {
                C0017.m696();
                iM657 = C0015.m552("ۤۤ");
            } else {
                iM657 = (C0015.f6 - C0013.f2) + 1749274;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX INFO: renamed from: ۣۣۤۢ, reason: not valid java name and contains not printable characters */
    public static void m79(Object obj) {
        String str;
        String str2;
        String str3;
        int iM152 = C0013.m152("ۤۢۧ");
        while (true) {
            switch (iM152) {
                case 1746906:
                case 1752493:
                    if (C0015.m553() < 0) {
                        str3 = "ۣۧ۠";
                        iM152 = C0017.m657(str3);
                    } else {
                        C0013.m114();
                        str2 = "ۥۨ۠";
                        iM152 = C0013.m152(str2);
                    }
                    break;
                case 1747904:
                    O_0008.O_0001((OkHttpClient.Builder) obj);
                    iM152 = C0014.f3 * (C0015.f6 | (-2848)) >= 0 ? C0015.m552("۟ۦۡ") : C0014.m221("ۣۧ۠");
                    break;
                case 1749762:
                    str2 = "ۣۤ۠";
                    iM152 = C0013.m152(str2);
                    break;
                case 1749794:
                    if (C0013.f2 * (C0013.f2 / 9631) != 0) {
                        C0014.f3 = 18;
                        str3 = "۟ۥۢ";
                        iM152 = C0017.m657(str3);
                    } else {
                        iM152 = (C0014.f3 / C0015.f6) ^ 1751593;
                    }
                    break;
                case 1750780:
                    break;
                case 1751593:
                    if (C0015.m553() <= 0) {
                        if (C0016.f9 / (C0014.f3 | (-3248)) != 0) {
                            C0015.m553();
                            str = "ۢۦۦ";
                        } else {
                            str = "۠ۧۧ";
                        }
                        iM152 = C0015.m552(str);
                    } else {
                        str2 = "ۣۤ۠";
                        iM152 = C0013.m152(str2);
                    }
                    break;
                case 1751617:
                    if (C0015.f6 - (C0013.f2 + 7443) >= 0) {
                        C0015.m553();
                        iM152 = C0017.m657("ۤۢۧ");
                    } else {
                        iM152 = C0013.f2 + C0014.f3 + 1752324;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤ۠ۧۦ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m80(Object obj, boolean z) {
        String str;
        String str2;
        String str3;
        int iM221 = C0014.m221("ۧۥ");
        OkHttpClient.Builder builderFollowRedirects = null;
        OkHttpClient.Builder builder = null;
        while (true) {
            switch (iM221) {
                case 56319:
                    iM221 = (C0015.f6 % C0017.f10) + 1752461;
                    break;
                case 56542:
                    if (C0014.m223() >= 0) {
                        if (C0016.f9 + (C0014.f3 - 7456) >= 0) {
                            C0014.m223();
                            iM221 = C0014.m221("ۧۥ");
                        } else {
                            str = "ۣ۟ۦ";
                            iM221 = C0017.m657(str);
                        }
                    } else if (C0015.f6 >= 0) {
                        str2 = "ۣ۠ۦ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0016.m643("۠۟");
                    }
                    break;
                case 1746818:
                    builderFollowRedirects = ((OkHttpClient.Builder) obj).followRedirects(z);
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۨۡۢ");
                    } else {
                        str3 = "ۦ۠ۡ";
                        iM221 = C0015.m552(str3);
                    }
                    break;
                case 1747805:
                case 1753484:
                    if ((C0016.f9 ^ (C0017.f10 * (-2450))) >= 0) {
                        C0017.m696();
                        str = "ۢۧۨ";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0017.f10 / C0015.f6) ^ (-1749704);
                    }
                    break;
                case 1749703:
                    break;
                case 1751686:
                    str2 = "ۨۡۢ";
                    builder = null;
                    iM221 = C0013.m152(str2);
                    break;
                case 1752675:
                    iM221 = C0015.m553() >= 0 ? C0016.m643("ۧۤۨ") : (C0013.f2 - C0013.f2) + 56542;
                    break;
                case 1753447:
                    if (C0017.f10 + (C0017.f10 / 5059) <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۨۥۨ");
                        builder = builderFollowRedirects;
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2186028;
                        builder = builderFollowRedirects;
                    }
                    break;
                case 1755401:
                    if (C0013.m114() > 0) {
                        str2 = "۠ۤۡ";
                        iM221 = C0013.m152(str2);
                    } else {
                        C0013.f2 = 80;
                        str3 = "ۣ۟ۦ";
                        iM221 = C0015.m552(str3);
                    }
                    break;
                case 1755531:
                    if (C0015.f6 >= 0) {
                        str2 = "ۣ۠ۦ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0016.m643("۠۟");
                    }
                    break;
                default:
                    break;
            }
            return builder;
        }
    }

    /* JADX INFO: renamed from: ۣۤ۠ۢ, reason: not valid java name and contains not printable characters */
    public static void m81(Object obj, Object obj2) {
        int iM657 = C0017.m657("ۣۢۦ");
        while (true) {
            switch (iM657) {
                case 56540:
                case 1749665:
                    iM657 = C0014.f3 + C0014.f3 + 1754214;
                    continue;
                case 1747873:
                    ((p_0046.O_0002) obj).O_0006((p_0046.O_0001) obj2);
                    iM657 = (C0014.f3 + C0013.f2) ^ 1755237;
                    continue;
                case 1749701:
                    if (C0013.m114() >= 0) {
                        iM657 = (C0016.f9 % C0015.f6) ^ 1747483;
                    }
                    break;
                case 1754413:
                    iM657 = C0017.f10 + C0014.f3 + 1748281;
                    continue;
                case 1755340:
                    return;
                case 1755434:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM657 = C0014.m221("ۤۡۥ");
                    } else {
                        iM657 = (C0017.f10 - C0017.f10) ^ 1749701;
                        continue;
                    }
                    break;
                case 1755615:
                    break;
                default:
                    continue;
            }
            iM657 = C0016.f9 % (C0013.f2 | (-5285)) <= 0 ? C0017.m657("ۤۦۡ") : C0015.m552("ۧ۠ۦ");
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۤۦۡ۠, reason: not valid java name and contains not printable characters */
    public static p_0023.O_0002 m82() {
        String str;
        String str2;
        int iM657 = C0017.m657("ۥۣۡ");
        p_0023.O_0002 O_00022 = null;
        p_0023.O_0002 o_0002 = null;
        while (true) {
            switch (iM657) {
                case 56478:
                    iM657 = (C0014.f3 / C0015.f6) + 1750596;
                    break;
                case 1747929:
                    if (C0014.f3 <= 0) {
                        str2 = "۠ۥۡ";
                        iM657 = C0014.m221(str2);
                    } else {
                        iM657 = C0014.m221("ۥۣۡ");
                    }
                    break;
                case 1747936:
                case 1754408:
                    if (C0017.f10 * (C0015.f6 / (-6294)) == 0) {
                        str2 = "ۣ۟ۡ";
                        iM657 = C0014.m221(str2);
                    } else {
                        C0014.m223();
                        str = "ۤۧۥ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1749574:
                    iM657 = (C0013.f2 / C0014.f3) + 56478;
                    break;
                case 1750533:
                    break;
                case 1750596:
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۧۡۨ");
                        o_0002 = null;
                    } else {
                        str2 = "ۧۡۨ";
                        o_0002 = null;
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1750660:
                    str = "ۣ۟ۡ";
                    o_0002 = O_00022;
                    iM657 = C0017.m657(str);
                    break;
                case 1752454:
                    O_00022 = p_0023.O_0002.O_0002();
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 22;
                        iM657 = C0016.m643("ۥۣۡ");
                    } else {
                        iM657 = C0017.m657("ۣۣۤ");
                    }
                    break;
                case 1752579:
                    if (C0013.m114() < 0) {
                        iM657 = (C0013.f2 / C0014.f3) + 56478;
                    } else if ((C0016.f9 | (C0016.f9 % 2384)) <= 0) {
                        C0016.f9 = 61;
                        iM657 = C0015.m552("۠ۨۡ");
                    } else {
                        iM657 = C0015.m552("ۥ۟۠");
                    }
                    break;
                case 1754446:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 41;
                        iM657 = C0015.m552("ۥ۟۠");
                    } else {
                        iM657 = C0013.f2 + C0013.f2 + 1748724;
                    }
                    break;
                default:
                    break;
            }
            return o_0002;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۥۢۤۥ, reason: contains not printable characters */
    public static Subunits m83() {
        String str;
        int iM221 = C0014.m221("۟ۢ");
        Subunits subunits = null;
        Subunits subunits2 = null;
        while (true) {
            switch (iM221) {
                case 56291:
                    iM221 = C0015.m553() < 0 ? C0015.m552(C0017.m696() <= 0 ? "۟ۢۡ" : "ۤۧ۠") : (C0015.f6 % C0014.f3) ^ (-1755551);
                    break;
                case 56353:
                    iM221 = (C0015.f6 % C0016.f9) + 1754894;
                    subunits2 = subunits;
                    break;
                case 1746782:
                    break;
                case 1746874:
                    if (C0014.f3 / (C0013.f2 % 4668) >= 0) {
                        C0017.f10 = 82;
                        str = "۠ۢۧ";
                    } else {
                        str = "۟ۢ";
                    }
                    iM221 = C0013.m152(str);
                    break;
                case 1748737:
                case 1752733:
                    str = "ۧۥ۟";
                    iM221 = C0013.m152(str);
                    break;
                case 1749796:
                    if (C0014.f3 <= 0) {
                        iM221 = C0015.m552("۟ۥ۠");
                        subunits2 = null;
                    } else {
                        iM221 = (C0016.f9 ^ C0016.f9) + 1753701;
                        subunits2 = null;
                    }
                    break;
                case 1751741:
                    subunits = Subunits.MM;
                    if (C0017.m696() > 0) {
                        str = "ۡۢ";
                        iM221 = C0013.m152(str);
                    } else {
                        C0014.f3 = 84;
                        iM221 = C0016.m643("ۢۦۨ");
                    }
                    break;
                case 1753701:
                    iM221 = (C0014.f3 | (C0016.f9 + (-6389))) >= 0 ? C0015.m552("ۡۢ") : (C0013.f2 * C0017.f10) + 2076207;
                    break;
                case 1754561:
                    break;
                case 1755469:
                    iM221 = C0016.m643("ۢۦۨ");
                    break;
                default:
                    break;
            }
            return subunits2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦ۟۟۠, reason: contains not printable characters */
    public static ArrayList m84() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۣۥۢ");
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        while (true) {
            switch (iM643) {
                case 56505:
                    if ((C0013.f2 | (C0016.f9 - 3840)) >= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۣۨۨ");
                        arrayList2 = arrayList;
                    } else {
                        iM643 = (C0015.f6 % C0016.f9) + 1748269;
                        arrayList2 = arrayList;
                    }
                    break;
                case 1747683:
                    iM643 = C0014.m221("ۢۦۢ");
                    break;
                case 1747835:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        iM643 = C0013.m152("ۢۦۢ");
                        arrayList2 = null;
                    } else {
                        str = "ۧ۠ۤ";
                        arrayList2 = null;
                        iM643 = C0017.m657(str);
                    }
                    break;
                case 1747936:
                    break;
                case 1749790:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        iM643 = C0016.m643("ۣ۠۠");
                    } else {
                        iM643 = C0013.m152("۠ۥ۠");
                    }
                    break;
                case 1750720:
                    if (C0014.m223() <= 0) {
                        iM643 = C0014.m221("ۢۦۢ");
                    } else if (C0013.m114() <= 0) {
                        C0014.f3 = 67;
                        str3 = "ۥۡۥ";
                        iM643 = C0016.m643(str3);
                    } else {
                        iM643 = (C0015.f6 - C0017.f10) + 1757215;
                    }
                    break;
                case 1752521:
                case 1755337:
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        str = "۠ۦ۟";
                        iM643 = C0017.m657(str);
                    } else {
                        iM643 = (C0013.f2 / C0014.f3) + 1747936;
                    }
                    break;
                case 1754411:
                    iM643 = C0015.f6 >= 0 ? C0015.m552("۠ۨۨ") : C0014.m221("ۨ۟۠");
                    break;
                case 1754501:
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 85;
                        str2 = "۠ۡ۠";
                    } else {
                        str2 = "ۣۥۢ";
                    }
                    iM643 = C0014.m221(str2);
                    break;
                case 1755619:
                    arrayList = O_0060.f3306O_0003;
                    if (C0013.m114() > 0) {
                        str3 = "ۦ۟";
                        iM643 = C0016.m643(str3);
                    } else {
                        iM643 = C0013.m152("۠ۥ۠");
                    }
                    break;
                default:
                    break;
            }
            return arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦ۟ۢ۟, reason: contains not printable characters */
    public static p_0023.O_0001 m85() {
        String str;
        String str2;
        int iM643 = C0016.m643("ۥ۠ۨ");
        p_0023.O_0001 o_0001O_0006 = null;
        p_0023.O_0001 o_0001 = null;
        while (true) {
            switch (iM643) {
                case 56543:
                    str = "ۣۢۤ";
                    iM643 = C0015.m552(str);
                    break;
                case 1749699:
                    iM643 = (C0017.f10 * C0015.f6) + 2391709;
                    o_0001 = null;
                    break;
                case 1749727:
                case 1749728:
                    iM643 = C0014.m221((C0013.f2 ^ (C0013.f2 + (-2663))) <= 0 ? "ۣۨۢ" : "ۦۣۡ");
                    break;
                case 1749823:
                    o_0001O_0006 = p_0023.O_0001.O_0006();
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 28;
                        iM643 = C0013.m152("ۤۢ۠");
                    } else {
                        str = "ۤۢ۠";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1750692:
                    if (C0015.f6 + (C0014.f3 ^ 5479) <= 0) {
                        C0015.m553();
                        str = "ۦ۠ۦ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = C0016.f9 + C0013.f2 + 56495;
                    }
                    break;
                case 1751586:
                    iM643 = (C0016.f9 ^ C0013.f2) ^ (-1753592);
                    o_0001 = o_0001O_0006;
                    break;
                case 1751686:
                    iM643 = (C0016.f9 / C0016.f9) + 1752492;
                    break;
                case 1752493:
                    if (C0013.m114() >= 0) {
                        if ((C0016.f9 ^ (C0015.f6 / (-5130))) <= 0) {
                            iM643 = C0017.m657("ۣۢۤ");
                        } else {
                            str = "ۢۧۤ";
                            iM643 = C0015.m552(str);
                        }
                    } else if (C0015.f6 + (C0014.f3 ^ 5479) <= 0) {
                        C0015.m553();
                        str = "ۦ۠ۦ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = C0016.f9 + C0013.f2 + 56495;
                    }
                    break;
                case 1753540:
                    break;
                case 1755434:
                    if (C0016.f9 / (C0014.f3 * 369) != 0) {
                        C0017.f10 = 99;
                        str2 = "ۤۥۧ";
                    } else {
                        str2 = "ۢۤۡ";
                    }
                    iM643 = C0014.m221(str2);
                    break;
                default:
                    break;
            }
            return o_0001;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۡۧۢ, reason: contains not printable characters */
    public static OkHttpClient.Builder m86(Object obj, Object obj2) {
        String str;
        OkHttpClient.Builder builder;
        String str2 = null;
        int iM221 = C0014.m221("ۥۣۡ");
        OkHttpClient.Builder builderConnectionSpecs = null;
        OkHttpClient.Builder builder2 = null;
        while (true) {
            switch (iM221) {
                case 1746758:
                    iM221 = (C0015.f6 - C0015.f6) + 1752579;
                    break;
                case 1747836:
                case 1755588:
                    if (C0017.f10 <= 0) {
                        C0017.f10 = 23;
                        iM221 = C0014.m221("ۡ۠ۥ");
                    } else {
                        iM221 = (C0013.f2 % C0016.f9) ^ (-1751947);
                    }
                    break;
                case 1747872:
                    if (C0013.f2 * (C0015.f6 % (-207)) <= 0) {
                        C0014.m223();
                        str2 = "ۤ۠۠";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) + 1753071;
                    }
                    break;
                case 1751555:
                    break;
                case 1752553:
                    builderConnectionSpecs = ((OkHttpClient.Builder) obj).connectionSpecs((List) obj2);
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 18;
                    }
                    iM221 = C0013.m152("ۧۦۧ");
                    break;
                case 1752579:
                    if (C0017.m696() < 0) {
                        if (C0013.f2 * (C0015.f6 % (-207)) <= 0) {
                            C0014.m223();
                            str2 = "ۤ۠۠";
                        } else {
                            iM221 = (C0017.f10 % C0016.f9) + 1753071;
                        }
                    } else if ((C0016.f9 ^ (C0013.f2 / TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE)) <= 0) {
                        C0015.f6 = 42;
                        str = "ۦ۠ۤ";
                        builder = builder2;
                        iM221 = C0015.m552(str);
                        builder2 = builder;
                    } else {
                        str2 = "ۥۢۦ";
                    }
                    iM221 = C0016.m643(str2);
                    break;
                case 1752738:
                    iM221 = (C0016.f9 % C0015.f6) + 1747394;
                    break;
                case 1753450:
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        iM221 = C0014.m221("ۥۣۡ");
                    } else {
                        iM221 = (C0013.f2 * C0017.f10) + 2078841;
                    }
                    break;
                case 1754600:
                    if (C0013.m114() <= 0) {
                        C0013.f2 = 13;
                        iM221 = C0017.m657("ۥۢۦ");
                        builder2 = builderConnectionSpecs;
                    } else {
                        str = "ۤۡ۠";
                        builder = builderConnectionSpecs;
                        iM221 = C0015.m552(str);
                        builder2 = builder;
                    }
                    break;
                case 1755367:
                    iM221 = C0013.f2 + C0017.f10 + 1752311;
                    builder2 = null;
                    break;
                default:
                    break;
            }
            return builder2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۤۦۢ, reason: contains not printable characters */
    public static OkHttpClient.Builder m87(Object obj, long j, Object obj2) {
        String str;
        OkHttpClient.Builder builder;
        String str2;
        int iM221 = C0014.m221("ۢۦۥ");
        OkHttpClient.Builder builderWriteTimeout = null;
        OkHttpClient.Builder builder2 = null;
        while (true) {
            switch (iM221) {
                case 1746754:
                    builderWriteTimeout = ((OkHttpClient.Builder) obj).writeTimeout(j, (TimeUnit) obj2);
                    str2 = "ۣ۟ۤ";
                    iM221 = C0014.m221(str2);
                    break;
                case 1746970:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 26;
                        str2 = "ۧۧۦ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0017.f10 * C0014.f3) + 1293209;
                    }
                    break;
                case 1749793:
                    iM221 = C0017.m696() > 0 ? (C0014.f3 * C0015.f6) + 2183079 : (C0014.f3 % C0016.f9) + 1746849;
                    break;
                case 1750533:
                case 1754657:
                    iM221 = (C0014.f3 / C0017.f10) + 1754630;
                    break;
                case 1750536:
                    str = "ۧۧۦ";
                    builder = builderWriteTimeout;
                    iM221 = C0017.m657(str);
                    builder2 = builder;
                    break;
                case 1752614:
                    break;
                case 1752709:
                    iM221 = (C0014.f3 % C0017.f10) ^ 1749266;
                    break;
                case 1754630:
                    break;
                case 1755432:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 50;
                        iM221 = C0013.m152("ۧۨۢ");
                        builder2 = null;
                    } else {
                        builder = null;
                        str = "ۨۤۢ";
                        iM221 = C0017.m657(str);
                        builder2 = builder;
                    }
                    break;
                case 1755494:
                    if (C0015.f6 % (C0017.f10 - 3176) >= 0) {
                        builder = builder2;
                        str = "ۨۤۢ";
                        iM221 = C0017.m657(str);
                        builder2 = builder;
                    } else {
                        iM221 = (C0017.f10 * C0015.f6) ^ (-1246072);
                    }
                    break;
                default:
                    break;
            }
            return builder2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x007b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۤۧۢ, reason: contains not printable characters */
    public static ConnectionSpec m88() {
        String str;
        String str2;
        String str3;
        ConnectionSpec connectionSpec = null;
        ConnectionSpec connectionSpec2 = null;
        int iM643 = C0016.m643("ۢ۟ۧ");
        while (true) {
            switch (iM643) {
                case 1746881:
                    if (C0013.f2 >= 0) {
                        connectionSpec2 = connectionSpec;
                        iM643 = C0016.m643("ۥۦۧ");
                    } else {
                        connectionSpec2 = connectionSpec;
                        iM643 = (C0015.f6 % C0016.f9) + 1755954;
                    }
                    break;
                case 1749578:
                    if (C0017.m696() > 0) {
                        iM643 = C0013.m152(C0017.f10 <= 0 ? "ۥۣ۟" : "ۥۦۧ");
                    } else if ((C0014.f3 ^ (C0013.f2 / (-3648))) > 0) {
                        C0013.m114();
                        str = "۟ۢۢ";
                        iM643 = C0015.m552(str);
                    } else {
                        str2 = "ۤۦۨ";
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1751495:
                    if (C0015.f6 % (C0016.f9 % 313) >= 0) {
                        C0013.f2 = 74;
                        connectionSpec2 = null;
                        iM643 = C0017.m657("ۨۨۥ");
                    } else {
                        connectionSpec2 = null;
                        iM643 = (C0017.f10 / C0015.f6) + 1755625;
                    }
                    break;
                case 1751653:
                    if ((C0016.f9 | (C0014.f3 % 1182)) <= 0) {
                        C0014.m223();
                        str2 = "ۣ۟ۢ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0015.f6 + C0017.f10 + 1749532;
                    }
                    break;
                case 1751718:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 20;
                        iM643 = C0013.m152("ۤۦۨ");
                    } else {
                        iM643 = C0013.m152("ۤ۟ۢ");
                    }
                    break;
                case 1752457:
                    if ((C0014.f3 ^ (C0013.f2 / (-3648))) > 0) {
                        str2 = "ۤۦۨ";
                        iM643 = C0017.m657(str2);
                    } else {
                        C0013.m114();
                        str = "۟ۢۢ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1752551:
                case 1755525:
                    if (C0016.f9 / (C0017.f10 * (-2040)) != 0) {
                        C0017.m696();
                        str3 = "ۡ۠ۥ";
                    } else {
                        str3 = "ۨۨۥ";
                    }
                    iM643 = C0013.m152(str3);
                    break;
                case 1752678:
                    ConnectionSpec connectionSpec3 = ConnectionSpec.COMPATIBLE_TLS;
                    iM643 = 2089431 + (C0016.f9 * C0015.f6);
                    connectionSpec = connectionSpec3;
                    break;
                case 1755621:
                    break;
                case 1755624:
                    if ((C0017.f10 | (C0015.f6 + 1244)) <= 0) {
                        C0016.f9 = 53;
                        iM643 = C0013.m152("ۨۥۢ");
                    } else {
                        str = "ۥۢۤ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                default:
                    break;
            }
            return connectionSpec2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۦۨ۟ۢ, reason: contains not printable characters */
    public static HttpUrl m89(Object obj) {
        String str;
        HttpUrl httpUrl = null;
        HttpUrl httpUrl2 = null;
        int iM552 = C0015.m552("ۡ۠ۨ");
        while (true) {
            switch (iM552) {
                case 1747746:
                case 1750632:
                    iM552 = (C0015.f6 | C0015.f6) + 1755344;
                    break;
                case 1748649:
                    iM552 = C0017.m696() > 0 ? (C0013.f2 - C0013.f2) ^ 1752736 : (C0017.f10 * C0013.f2) + 2075962;
                    break;
                case 1752488:
                    iM552 = C0017.m696() <= 0 ? C0016.m643("ۧۥۧ") : (C0016.f9 | C0017.f10) ^ 1753596;
                    break;
                case 1752708:
                    break;
                case 1752736:
                    HttpUrl httpUrl3 = HttpUrl.get((String) obj);
                    if (C0013.f2 * (C0017.f10 | 7204) >= 0) {
                        C0014.f3 = 59;
                        iM552 = C0014.m221("ۥۣۨ");
                        httpUrl = httpUrl3;
                    } else {
                        iM552 = 1976452 + (C0013.f2 * C0014.f3);
                        httpUrl = httpUrl3;
                    }
                    break;
                case 1753667:
                    str = "ۧۢۧ";
                    httpUrl2 = null;
                    iM552 = C0016.m643(str);
                    break;
                case 1754476:
                    str = C0016.f9 <= 0 ? "ۥۣ۠" : "ۣۢۧ";
                    iM552 = C0016.m643(str);
                    break;
                case 1754531:
                    if ((C0016.f9 ^ (C0016.f9 | 7713)) <= 0) {
                        C0013.f2 = 16;
                        iM552 = C0013.m152("ۦۧ");
                    } else {
                        iM552 = (C0015.f6 % C0017.f10) ^ (-1748400);
                    }
                    break;
                case 1754569:
                    break;
                case 1754630:
                    httpUrl2 = httpUrl;
                    iM552 = (C0014.f3 - C0013.f2) ^ 1754740;
                    break;
                default:
                    break;
            }
            return httpUrl2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۡۤۨ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m90(Object obj, boolean z) {
        OkHttpClient.Builder builder;
        String str;
        OkHttpClient.Builder builder2;
        String str2;
        int iM552 = C0015.m552("ۥۦۢ");
        OkHttpClient.Builder builderRetryOnConnectionFailure = null;
        OkHttpClient.Builder builder3 = null;
        while (true) {
            switch (iM552) {
                case 1747835:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 1;
                        builder = builderRetryOnConnectionFailure;
                        str2 = "ۣۢ۟";
                        builder2 = builder;
                    } else {
                        str2 = "ۣۦۧ";
                        builder2 = builderRetryOnConnectionFailure;
                    }
                    iM552 = C0013.m152(str2);
                    builder3 = builder2;
                    break;
                case 1749574:
                    if (C0016.f9 / (C0014.f3 % (-4607)) != 0) {
                        C0016.m649();
                    }
                    iM552 = C0016.m643("ۢ۠ۤ");
                    builder3 = null;
                    break;
                case 1749606:
                    iM552 = C0014.m221("ۨۢۧ");
                    break;
                case 1750689:
                    iM552 = (C0017.f10 | C0013.f2) ^ (-1752810);
                    break;
                case 1750756:
                    break;
                case 1751682:
                    if ((C0015.f6 | (C0015.f6 % 1983)) >= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۧۢۤ");
                    } else {
                        iM552 = (C0014.f3 % C0014.f3) + 1755496;
                    }
                    break;
                case 1752673:
                    if (C0013.m114() > 0) {
                        if ((C0015.f6 | (C0017.f10 / 8055)) >= 0) {
                            C0015.f6 = 19;
                            str = "ۣۦۧ";
                        } else {
                            str = "ۦۨۨ";
                        }
                        iM552 = C0016.m643(str);
                    } else if ((C0015.f6 | (C0015.f6 % 1983)) >= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("ۧۢۤ");
                    } else {
                        iM552 = (C0014.f3 % C0014.f3) + 1755496;
                    }
                    break;
                case 1753696:
                case 1755437:
                    iM552 = (C0016.f9 | C0014.f3) + 1749801;
                    break;
                case 1753702:
                    builderRetryOnConnectionFailure = ((OkHttpClient.Builder) obj).retryOnConnectionFailure(z);
                    iM552 = C0015.f6 + (C0013.f2 + 6551) <= 0 ? C0017.m657("ۥۦۢ") : (C0016.f9 % C0017.f10) + 1747393;
                    break;
                case 1755496:
                    builder = builder3;
                    str2 = "ۣۢ۟";
                    builder2 = builder;
                    iM552 = C0013.m152(str2);
                    builder3 = builder2;
                    break;
                default:
                    break;
            }
            return builder3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX INFO: renamed from: ۧۥۦۨ, reason: not valid java name and contains not printable characters */
    public static AutoSizeConfig m91(Object obj, boolean z) {
        String str = null;
        String str2;
        int iM221 = C0014.m221("ۣۦۥ");
        AutoSizeConfig customFragment = null;
        AutoSizeConfig autoSizeConfig = null;
        while (true) {
            switch (iM221) {
                case 1749796:
                    iM221 = (C0017.f10 % C0014.f3) + 1750306;
                    autoSizeConfig = null;
                    break;
                case 1749851:
                    if (C0016.f9 / (C0014.f3 + 3503) == 0) {
                        str = "ۨۦۨ";
                        iM221 = C0013.m152(str);
                    } else {
                        str2 = "ۥۣۥ";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1750564:
                    iM221 = C0014.m221("ۣۢ۟");
                    break;
                case 1750624:
                case 1751523:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM221 = C0016.m643("ۢ۠۟");
                    } else {
                        iM221 = (C0015.f6 % C0013.f2) + 1755940;
                    }
                    break;
                case 1750754:
                    if (C0013.m114() > 0) {
                        str = "ۤ۠ۧ";
                    } else if (C0016.f9 / (C0014.f3 + 3503) == 0) {
                        str2 = "ۥۣۥ";
                        iM221 = C0013.m152(str2);
                    } else {
                        str = "ۨۦۨ";
                    }
                    iM221 = C0013.m152(str);
                    break;
                case 1751531:
                    customFragment = ((AutoSizeConfig) obj).setCustomFragment(z);
                    if (C0013.f2 % (C0014.f3 * (-2607)) >= 0) {
                        iM221 = C0017.m657("ۧۥۨ");
                    } else {
                        str = "ۤۥۥ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                case 1751684:
                    if (C0017.f10 <= 0) {
                        C0017.f10 = 84;
                        iM221 = C0015.m552("ۤ۠ۧ");
                        autoSizeConfig = customFragment;
                    } else {
                        iM221 = (C0013.f2 / C0014.f3) ^ 1755559;
                        autoSizeConfig = customFragment;
                    }
                    break;
                case 1754570:
                    if ((C0014.f3 ^ (C0017.f10 | 6402)) <= 0) {
                        C0014.m223();
                        str = "ۥۥ۠";
                    } else {
                        str = "ۣۦۥ";
                    }
                    iM221 = C0013.m152(str);
                    break;
                case 1755559:
                    break;
                case 1755562:
                    str2 = "ۢۦۨ";
                    iM221 = C0013.m152(str2);
                    break;
                default:
                    break;
            }
            return autoSizeConfig;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX INFO: renamed from: ۨۥۨۦ, reason: not valid java name and contains not printable characters */
    public static OkHttpClient.Builder m92(Object obj, Object obj2) {
        String str;
        OkHttpClient.Builder builder;
        OkHttpClient.Builder builder2 = null;
        OkHttpClient.Builder builder3 = null;
        int iM152 = C0013.m152("ۦۣۦ");
        while (true) {
            switch (iM152) {
                case 56536:
                case 1748860:
                    iM152 = C0016.f9 <= 0 ? C0016.m643("ۦ۟۟") : (C0016.f9 * C0017.f10) + 1386814;
                    break;
                case 56544:
                    str = "ۢۨۧ";
                    builder = null;
                    builder3 = builder;
                    iM152 = C0016.m643(str);
                    break;
                case 1747711:
                    iM152 = (C0015.f6 / C0014.f3) + 1753546;
                    break;
                case 1747866:
                    iM152 = (C0013.f2 ^ C0017.f10) + 57245;
                    break;
                case 1748892:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        str = "۠۠ۦ";
                        builder = builder3;
                    } else {
                        str = "۠ۦ۠";
                        builder = builder3;
                    }
                    builder3 = builder;
                    iM152 = C0016.m643(str);
                    break;
                case 1749696:
                    break;
                case 1749857:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 90;
                        iM152 = C0013.m152("ۧۧ");
                    } else {
                        iM152 = (C0016.f9 | C0014.f3) + 55581;
                    }
                    break;
                case 1753545:
                    if (C0017.m696() > 0) {
                        iM152 = (C0015.f6 ^ C0017.f10) + 1753754;
                    } else {
                        if (C0014.f3 <= 0) {
                            C0014.m223();
                            str = "۠۠ۦ";
                            builder = builder3;
                        } else {
                            str = "۠ۦ۠";
                            builder = builder3;
                        }
                        builder3 = builder;
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1753702:
                    OkHttpClient.Builder builderAddInterceptor = ((OkHttpClient.Builder) obj).addInterceptor((Interceptor) obj2);
                    if ((C0017.f10 ^ (C0013.f2 % 9555)) >= 0) {
                    }
                    builder2 = builderAddInterceptor;
                    iM152 = C0013.m152("ۣۨۤ");
                    break;
                case 1755465:
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        builder3 = builder2;
                        iM152 = C0013.m152("ۣۡۨ");
                    } else {
                        builder3 = builder2;
                        iM152 = (C0014.f3 - C0017.f10) + 1749954;
                    }
                    break;
                default:
                    break;
            }
            return builder3;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    @Override // android.app.Application
    public final void onCreate() {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۥ۠ۡ");
        p_0071.O_0001 o_0001 = null;
        StringBuilder sb = null;
        while (true) {
            switch (iM552) {
                case 56351:
                    sb = new StringBuilder();
                    if (C0013.f2 / (C0016.f9 | (-1135)) == 0) {
                        str3 = "ۡۧۢ";
                        iM552 = C0013.m152(str3);
                    } else {
                        C0014.m223();
                    }
                    break;
                case 1746687:
                    if (C0014.f3 - (C0014.f3 - 5675) <= 0) {
                        C0013.m114();
                        iM552 = C0015.m552("ۣۨۦ");
                    } else {
                        str = "۟۠۟";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1746718:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 16;
                        iM552 = C0015.m552("ۣ۟ۤ");
                    } else {
                        iM552 = C0015.m552("ۣ۟ۧ");
                    }
                    break;
                case 1746816:
                    try {
                        m48(m47(m77(m69(m91(m72(), true)), true), true), m83());
                        if (C0015.f6 >= 0) {
                            C0015.m553();
                            iM552 = C0014.m221("ۣ۟ۧ");
                        } else {
                            str2 = "۟۠۟";
                            iM552 = C0014.m221(str2);
                        }
                    } catch (IllegalStateException e) {
                        C0016.m597(e);
                        if (C0016.f9 <= 0) {
                            C0013.m114();
                            iM552 = C0017.m657("ۧۢ۟");
                        } else {
                            str3 = "ۨۢۤ";
                            iM552 = C0013.m152(str3);
                        }
                    }
                    break;
                case 1747874:
                    p_0071.O_0001.f890O_0002 = C0014.m231(sb);
                    str = "ۥۢ۠";
                    iM552 = C0015.m552(str);
                    break;
                case 1748860:
                    C0017.m716(sb, C0013.m155(C0013.m100(this)));
                    iM552 = C0017.f10 <= 0 ? C0014.m221("ۦ۟ۥ") : C0017.m657("ۥۨ۟");
                    break;
                case 1749669:
                    if (C0014.f3 <= 0) {
                        C0014.f3 = 75;
                        str3 = "ۢۨۢ";
                        iM552 = C0013.m152(str3);
                    } else {
                        iM552 = (C0013.f2 - C0013.f2) + 1752486;
                    }
                    break;
                case 1749793:
                    p_0071.O_0001 o_00012 = new p_0071.O_0001();
                    if (C0014.f3 <= 0) {
                        iM552 = C0013.m152("ۢۦۥ");
                        o_0001 = o_00012;
                    } else {
                        iM552 = 1755637 + C0015.f6 + C0013.f2;
                        o_0001 = o_00012;
                    }
                    break;
                case 1749858:
                    o_0001.f891O_0001 = C0014.m265(this);
                    if ((C0014.f3 | C0016.f9 | (-1795)) >= 0) {
                        C0016.f9 = 42;
                        iM552 = C0014.m221("ۢۢۥ");
                    } else {
                        str2 = "ۡ۠";
                        iM552 = C0014.m221(str2);
                    }
                    break;
                case 1750539:
                case 1755434:
                    iM552 = (C0014.f3 ^ C0017.f10) + 1749531;
                    break;
                case 1751715:
                    m53(this);
                    str = "ۦ۠۠";
                    iM552 = C0015.m552(str);
                    break;
                case 1752486:
                    super.onCreate();
                    iM552 = (C0014.f3 / C0015.f6) ^ 1753420;
                    break;
                case 1752547:
                    C0016.m630(C0014.m239(m57(), 9, 5, 663), C0016.m627(m57(), 14, 4, 733));
                    if (C0015.f6 >= 0) {
                        iM552 = C0014.m221("ۦ۟ۦ");
                    } else {
                        str = "ۤۦۥ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1752732:
                    C0017.m716(sb, C0017.m697(m57(), 0, 9, 2113));
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 43;
                        iM552 = C0014.m221("ۥۢ۠");
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) ^ (-1747619);
                    }
                    break;
                case 1753420:
                    f2953O_0001 = this;
                    if (C0017.f10 <= 0) {
                        str2 = "ۡ۠";
                        iM552 = C0014.m221(str2);
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) + 1747771;
                    }
                    break;
                case 1753421:
                    if (C0017.f10 > 0) {
                        str3 = "ۣ۟ۤ";
                        iM552 = C0013.m152(str3);
                    } else {
                        str = "ۧۧۦ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1753446:
                    break;
                case 1754468:
                    C0013.m160();
                    iM552 = (C0017.f10 * C0015.f6) + 2391770;
                    break;
                case 1755495:
                    C0013.m151(o_0001);
                    if ((C0014.f3 | (C0016.f9 ^ 5939)) <= 0) {
                        C0014.f3 = 56;
                        iM552 = C0015.m552("ۨۢۤ");
                    } else {
                        iM552 = C0016.f9 + C0016.f9 + 1748974;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:146:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:406:0x054e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0799 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x051c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x0540 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x07a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x08e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x08d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x0a10 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x0aa6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x096b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x0a05 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:235:0x095f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0050. Please report as an issue. */
    @Override // java.lang.Runnable
    public final void run() {
        AddressItem addressItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        HttpUrl httpUrl;
        String strM239;
        OkHttpClient.Builder builderM92;
        TimeUnit timeUnitM566;
        String str6;
        String str7;
        String str8;
        OkHttpClient.Builder builderM64;
        String str9;
        OkHttpClient.Builder builder;
        String strM697;
        p_0046.O_0002 o_0002;
        String str10;
        Object obj;
        String str11;
        DnsOverHttps.Builder builderM78;
        String str12;
        String strM231;
        AddressItem addressItem2;
        String str13;
        StringBuilder sb;
        String str14;
        String strM627;
        int i;
        String str15;
        String str16;
        String str17;
        String str18;
        StringBuilder sb2;
        String strM698;
        String str19;
        ConnectionSpec connectionSpecM75;
        ConnectionSpec connectionSpecM66;
        ConnectionSpec connectionSpecM88;
        ConnectionSpec connectionSpecM46;
        String str20;
        StringBuilder sb3;
        Object obj2;
        HttpUrl httpUrl2;
        TimeZone timeZone = null;
        StringBuilder sb4 = null;
        String str21 = null;
        String str22 = null;
        String str23 = null;
        String str24 = null;
        AddressItem addressItem3 = null;
        ArrayList arrayListM84 = null;
        int i2 = 0;
        String strM246 = null;
        AddressItem addressItem4 = null;
        String str25 = null;
        String str26 = null;
        StringBuilder sb5 = null;
        int i3 = 0;
        int i4 = 0;
        ArrayList arrayList = null;
        OkHttpClient.Builder builder2 = null;
        String str27 = null;
        p_0046.O_0002 o_00022 = null;
        ConnectionSpec connectionSpec = null;
        ConnectionSpec connectionSpec2 = null;
        ConnectionSpec connectionSpec3 = null;
        ConnectionSpec connectionSpec4 = null;
        String str28 = null;
        String strM628 = null;
        DnsOverHttps.Builder builder3 = null;
        HttpUrl httpUrlM89 = null;
        HttpUrl httpUrl3 = null;
        OkHttpClient.Builder builder4 = null;
        TimeUnit timeUnit = null;
        OkHttpClient.Builder builder5 = null;
        p_0046.O_0002 o_00023 = null;
        int iM152 = C0013.m152("۟ۡۤ");
        String str29 = null;
        OkHttpClient.Builder builder6 = null;
        OkHttpClient.Builder builder7 = null;
        OkHttpClient okHttpClient = null;
        p_0046.O_0002 o_00024 = null;
        while (true) {
            switch (iM152) {
                case 56289:
                    if (C0017.f10 > 0) {
                        str7 = "ۥۡۢ";
                        strM628 = strM246;
                        iM152 = C0017.m657(str7);
                    } else {
                        C0015.f6 = 37;
                        str4 = "ۡۥۢ";
                        strM628 = strM246;
                        iM152 = C0014.m221(str4);
                    }
                    break;
                case 56294:
                    strM628 = C0017.m697(m57(), 181, 28, 3071);
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 86;
                        iM152 = C0017.m657("۟ۤۢ");
                    } else {
                        iM152 = C0015.m552("ۧۨ۠");
                    }
                    break;
                case 56326:
                    if ((C0017.f10 ^ (C0017.f10 - 8756)) < 0) {
                        C0017.f10 = 16;
                        str3 = "ۥۡۥ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0017.f10 + C0014.f3) ^ 1750831;
                    }
                    break;
                case 56354:
                    str16 = "ۦۡۡ";
                    iM152 = C0014.m221(str16);
                    break;
                case 56358:
                case 1753639:
                    if (C0013.f2 < 0) {
                        str3 = "ۥۣۥ";
                        iM152 = C0013.m152(str3);
                    } else {
                        C0013.m114();
                        str19 = "ۢۨۦ";
                        connectionSpecM75 = connectionSpec4;
                        connectionSpecM66 = connectionSpec;
                        connectionSpecM88 = connectionSpec3;
                        connectionSpecM46 = connectionSpec2;
                        connectionSpec4 = connectionSpecM75;
                        connectionSpec = connectionSpecM66;
                        connectionSpec3 = connectionSpecM88;
                        connectionSpec2 = connectionSpecM46;
                        iM152 = C0016.m643(str19);
                    }
                    break;
                case 56359:
                case 1753451:
                    if (C0016.f9 - (C0014.f3 | TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION) >= 0) {
                        C0014.m223();
                        str6 = "ۥۧۡ";
                        iM152 = C0013.m152(str6);
                    } else {
                        iM152 = (C0017.f10 / C0013.f2) + 1752493;
                    }
                    break;
                case 56389:
                    m73(m71());
                    OkHttpClient okHttpClientM68 = m68(builder5);
                    O_0002 o_0002M60 = m60();
                    C0013.m182(o_0002M60);
                    m70(okHttpClientM68, C0014.m239(m57(), 270, 20, 1224));
                    o_0002M60.f1617O_0002 = okHttpClientM68;
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 57;
                        iM152 = C0013.m152("ۢ۠ۥ");
                    } else {
                        str5 = "۟ۦ۟";
                        iM152 = C0013.m152(str5);
                    }
                    break;
                case 56448:
                    httpUrlM89 = m89(strM628);
                    iM152 = (C0013.f2 | (C0015.f6 % (-642))) >= 0 ? C0016.m643("ۦ۠ۥ") : (C0015.f6 % C0015.f6) ^ 1749571;
                    break;
                case 56482:
                    iM152 = C0014.m223() <= 0 ? C0017.m657("ۧۥۥ") : (C0013.f2 ^ C0014.f3) ^ (-1753681);
                    break;
                case 56545:
                    if ((C0015.f6 ^ (C0015.f6 / 9465)) < 0) {
                        str4 = "ۢۢ۠";
                        iM152 = C0014.m221(str4);
                    } else {
                        str20 = "ۣۧ۠";
                        iM152 = C0013.m152(str20);
                    }
                    break;
                case 1746692:
                    str14 = "ۤۧ۟";
                    strM627 = str22;
                    i = i4;
                    str22 = strM627;
                    iM152 = C0015.m552(str14);
                    i4 = i;
                    break;
                case 1746754:
                    m85();
                    C0014.m196(C0013.m177());
                    m82();
                    m84();
                    TimeZone timeZoneM707 = C0017.m707();
                    String strM629 = C0016.m627(m57(), 18, 3, 2642);
                    if (C0013.f2 % (C0013.f2 * (-6967)) >= 0) {
                        C0015.f6 = 20;
                        str29 = strM629;
                        timeZone = timeZoneM707;
                        iM152 = C0016.m643("۟ۥ");
                    } else {
                        str29 = strM629;
                        timeZone = timeZoneM707;
                        iM152 = (C0015.f6 * C0013.f2) + 1441408;
                    }
                    break;
                case 1746758:
                    sb2 = new StringBuilder(str29);
                    int iM120 = C0013.m120(timeZone);
                    strM698 = C0017.m697(m57(), 21, 1, 2582);
                    if (iM120 < 0) {
                        if (C0015.m553() >= 0) {
                            C0017.m696();
                            str14 = "ۢۢۢ";
                            sb4 = sb2;
                            strM627 = str22;
                            str21 = strM698;
                            i = i4;
                        } else {
                            str14 = "ۨۥ۠";
                            sb4 = sb2;
                            strM627 = str22;
                            str21 = strM698;
                            i = i4;
                        }
                        str22 = strM627;
                        iM152 = C0015.m552(str14);
                        i4 = i;
                    } else if (C0016.f9 % (C0015.f6 * 5989) <= 0) {
                        C0016.f9 = 26;
                        sb4 = sb2;
                        str23 = strM698;
                        str21 = strM698;
                        iM152 = C0013.m152("ۥۧ");
                    } else {
                        sb3 = sb2;
                        obj2 = "ۢۢۥ";
                        str23 = strM698;
                        httpUrl2 = httpUrl3;
                        str21 = strM698;
                        sb4 = sb3;
                        httpUrl3 = httpUrl2;
                        iM152 = C0015.m552(obj2);
                    }
                    break;
                case 1746781:
                    C0017.m693(arrayList, C0016.m627(m57(), 52, 6, 870));
                    C0017.m693(arrayList, C0013.m171(m57(), 58, 7, 2607));
                    C0017.m693(arrayList, C0014.m239(m57(), 65, 5, 2043));
                    builder = new OkHttpClient.Builder();
                    strM697 = C0017.m697(m57(), 70, 11, 1646);
                    o_0002 = new p_0046.O_0002(strM697);
                    if (C0013.f2 * C0017.f10 * 2547 >= 0) {
                        C0016.m649();
                        str27 = strM697;
                        o_00022 = o_0002;
                        builder2 = builder;
                        iM152 = C0017.m657("۟ۨۧ");
                    } else {
                        str27 = strM697;
                        o_00022 = o_0002;
                        builder2 = builder;
                        iM152 = C0013.m152("ۨۥۦ");
                    }
                    break;
                case 1746845:
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 85;
                        i4 = i3;
                        iM152 = C0016.m643("ۦۦۧ");
                    } else {
                        iM152 = C0015.m552("ۢۨۧ");
                        i4 = i3;
                    }
                    break;
                case 1746879:
                    strM628 = C0016.m627(m57(), 89, 31, PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED);
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("۟۟ۤ");
                    } else {
                        str12 = "ۣۨ۠";
                        iM152 = C0017.m657(str12);
                    }
                    break;
                case 1746904:
                    m80(builder5, false);
                    m54(builder5, false);
                    m68(builder5);
                    OkHttpClient.Builder builder8 = new OkHttpClient.Builder();
                    p_0046.O_0002 o_00025 = new p_0046.O_0002(str27);
                    m81(o_00025, m62());
                    builder6 = builder8;
                    o_00023 = o_00025;
                    iM152 = (C0014.f3 * C0013.f2) ^ (-1679453);
                    break;
                case 1746938:
                    if (C0016.m649() < 0) {
                        builderM78 = builder3;
                        str23 = str22;
                        str17 = "ۥ۠ۦ";
                        builder3 = builderM78;
                        iM152 = C0017.m657(str17);
                    } else {
                        C0015.m553();
                        str23 = str22;
                        iM152 = C0014.m221("ۦۨۢ");
                    }
                    break;
                case 1746968:
                    if ((C0016.f9 ^ (C0016.f9 ^ 5794)) > 0) {
                        str9 = "ۡۢ۟";
                        iM152 = C0013.m152(str9);
                    } else {
                        C0013.f2 = 22;
                        str8 = "ۦۡۦ";
                        builderM64 = builder5;
                        builder5 = builderM64;
                        iM152 = C0013.m152(str8);
                    }
                    break;
                case 1746974:
                    connectionSpecM66 = m66();
                    connectionSpecM46 = m46();
                    connectionSpecM88 = m88();
                    connectionSpecM75 = m75();
                    m86(builder2, m50(new ConnectionSpec[]{connectionSpecM66, connectionSpecM46, connectionSpecM88, connectionSpecM75}));
                    m63(builder2, new Cache(new File(C0014.m257(C0014.m226(C0016.m573())), C0017.m697(m57(), 81, 8, 1887)), 10485760L));
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 10;
                        connectionSpec4 = connectionSpecM75;
                        connectionSpec = connectionSpecM66;
                        connectionSpec3 = connectionSpecM88;
                        connectionSpec2 = connectionSpecM46;
                        iM152 = C0015.m552("ۥۡۤ");
                    } else {
                        str19 = "۠۟۟";
                        connectionSpec4 = connectionSpecM75;
                        connectionSpec = connectionSpecM66;
                        connectionSpec3 = connectionSpecM88;
                        connectionSpec2 = connectionSpecM46;
                        iM152 = C0016.m643(str19);
                    }
                    break;
                case 1747648:
                    OkHttpClient okHttpClientM69 = m68(builder2);
                    if (C0017.f10 <= 0) {
                        okHttpClient = okHttpClientM69;
                        iM152 = C0013.m152("ۣۧۡ");
                    } else {
                        okHttpClient = okHttpClientM69;
                        iM152 = (C0014.f3 ^ C0014.f3) + 1752523;
                    }
                    break;
                case 1747747:
                    str14 = "۠ۤۢ";
                    strM627 = str22;
                    i = i4;
                    str22 = strM627;
                    iM152 = C0015.m552(str14);
                    i4 = i;
                    break;
                case 1747748:
                    iM152 = (C0013.f2 % C0014.f3) + 1747273;
                    break;
                case 1747750:
                    if ((C0013.f2 ^ (C0013.f2 / (-7108))) < 0) {
                        str14 = "ۣۦۢ";
                        strM627 = str22;
                        i = i4;
                        str22 = strM627;
                        iM152 = C0015.m552(str14);
                        i4 = i;
                    } else {
                        C0016.m649();
                        str18 = "ۢۦۥ";
                        iM152 = C0014.m221(str18);
                    }
                    break;
                case 1747806:
                    strM628 = C0013.m171(m57(), TbsListener.ErrorCode.STARTDOWNLOAD_LOCKED_IO_FAILED, 28, 793);
                    iM152 = (C0017.f10 * C0017.f10) ^ 1106911;
                    break;
                case 1747897:
                    StringBuilder sb6 = new StringBuilder();
                    C0017.m716(sb6, str26);
                    C0013.m119(sb6, i4);
                    C0017.m716(sb6, C0017.m697(m57(), 36, 2, 2575));
                    m58(addressItem4, C0014.m231(sb6));
                    sb = new StringBuilder(str29);
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 45;
                        sb5 = sb;
                        iM152 = C0016.m643("ۧۧ۟");
                    } else {
                        str13 = "ۢۦ۟";
                        sb5 = sb;
                        iM152 = C0014.m221(str13);
                    }
                    break;
                case 1747935:
                case 1749664:
                case 1750570:
                case 1750751:
                case 1753578:
                case 1754501:
                case 1754567:
                    if (C0015.f6 % (C0013.f2 * 2097) >= 0) {
                        C0017.m696();
                        str12 = "ۤۢ۠";
                        iM152 = C0017.m657(str12);
                    } else {
                        iM152 = C0015.f6 + C0014.f3 + 1749010;
                    }
                    break;
                case 1748702:
                    try {
                        m79(builder6);
                        if (C0017.m696() > 0) {
                            str12 = "ۨۤۨ";
                            iM152 = C0017.m657(str12);
                        } else {
                            strM697 = str27;
                            o_0002 = o_00022;
                            builder = builder2;
                            str27 = strM697;
                            o_00022 = o_0002;
                            builder2 = builder;
                            iM152 = C0013.m152("ۨۥۦ");
                        }
                        break;
                    } catch (Throwable th) {
                        C0016.m597(th);
                        if (C0015.f6 / (C0015.f6 * 7422) != 0) {
                            C0015.f6 = 8;
                            iM152 = C0017.m657("۠۟۟");
                        } else {
                            iM152 = C0016.m643("ۦۦۧ");
                        }
                    }
                    break;
                case 1748704:
                    iM152 = (C0013.f2 | C0017.f10) + 1746829;
                    break;
                case 1748710:
                    m67(addressItem3, str24);
                    m58(addressItem3, C0014.m239(m57(), 32, 4, 637));
                    arrayListM84 = m84();
                    C0017.m693(arrayListM84, addressItem3);
                    i2 = -12;
                    str3 = "ۣ۠ۡ";
                    iM152 = C0013.m152(str3);
                    break;
                case 1748734:
                case 1753571:
                    if (C0017.f10 * (C0016.f9 | 2991) <= 0) {
                        C0014.m223();
                        str15 = "۠۟ۢ";
                        iM152 = C0013.m152(str15);
                    } else {
                        iM152 = C0017.m657("ۥۡ۠");
                    }
                    break;
                case 1748798:
                    builderM78 = m78(new DnsOverHttps.Builder(), okHttpClient);
                    if (C0016.m572(strM628)) {
                        httpUrl3 = null;
                        if (C0014.f3 <= 0) {
                            C0017.m696();
                            str17 = "ۥ۠ۦ";
                            builder3 = builderM78;
                            iM152 = C0017.m657(str17);
                        } else {
                            builder3 = builderM78;
                            iM152 = (C0015.f6 | C0014.f3) + 1750054;
                        }
                    } else if (C0013.m114() <= 0) {
                        C0017.m696();
                        builder3 = builderM78;
                        iM152 = C0014.m221("ۡۡۢ");
                    } else {
                        builder3 = builderM78;
                        iM152 = C0017.f10 + C0015.f6 + 56402;
                    }
                    break;
                case 1748829:
                    if (C0014.f3 > 0) {
                        C0015.m553();
                        iM152 = C0016.m643("ۢۦۡ");
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) + 56294;
                    }
                    break;
                case 1748830:
                    try {
                        m79(builder5);
                        iM152 = C0017.f10 + C0013.f2 + 1746265;
                    } catch (Throwable th2) {
                        C0016.m597(th2);
                        if (C0017.m696() <= 0) {
                            C0014.m223();
                            iM152 = C0014.m221("ۨۨۢ");
                        } else {
                            iM152 = (C0014.f3 % C0013.f2) + 1752346;
                        }
                    }
                    break;
                case 1748894:
                case 1753696:
                    str6 = "۟ۨۧ";
                    iM152 = C0013.m152(str6);
                    break;
                case 1749571:
                    if ((C0015.f6 | (C0013.f2 / 4776)) < 0) {
                        str17 = "ۧۧ۟";
                        httpUrl3 = httpUrlM89;
                        iM152 = C0017.m657(str17);
                    } else {
                        C0016.f9 = 57;
                        httpUrl = httpUrlM89;
                        sb3 = sb4;
                        obj2 = "ۤ۠ۤ";
                        httpUrl2 = httpUrl;
                        sb4 = sb3;
                        httpUrl3 = httpUrl2;
                        iM152 = C0015.m552(obj2);
                    }
                    break;
                case 1749575:
                    strM628 = C0017.m697(m57(), TbsListener.ErrorCode.DEXOPT_EXCEPTION, 32, 2612);
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 8;
                        iM152 = C0017.m657("ۤۧۡ");
                    } else {
                        str18 = "ۧۨ";
                        iM152 = C0014.m221(str18);
                    }
                    break;
                case 1749607:
                    if (C0016.f9 / (C0015.f6 - 3052) == 0) {
                        C0014.f3 = 88;
                        iM152 = C0016.m643("ۤۥۤ");
                    } else {
                        iM152 = (C0014.f3 - C0015.f6) + 1752238;
                    }
                    break;
                case 1749669:
                    str20 = "ۦ۠ۥ";
                    iM152 = C0013.m152(str20);
                    break;
                case 1749726:
                    builderM64 = m64(m74(m87(m56(builder4, Renderer.DEFAULT_DURATION_TO_PROGRESS_US, timeUnit), Renderer.DEFAULT_DURATION_TO_PROGRESS_US, timeUnit), Renderer.DEFAULT_DURATION_TO_PROGRESS_US, timeUnit), m55());
                    if (C0017.f10 - (C0013.f2 * (-7158)) >= 0) {
                        C0014.m223();
                        builder5 = builderM64;
                        iM152 = C0015.m552("ۦۤۦ");
                    } else {
                        str8 = "ۡۦۣ";
                        builder5 = builderM64;
                        iM152 = C0013.m152(str8);
                    }
                    break;
                case 1749731:
                    iM152 = (C0017.f10 ^ C0013.f2) + 1756201;
                    break;
                case 1749764:
                    if (C0016.f9 % (C0014.f3 % (-6806)) > 0) {
                        C0014.m223();
                        str9 = "ۧۥۨ";
                        iM152 = C0013.m152(str9);
                    } else {
                        iM152 = (C0013.f2 + C0013.f2) ^ (-55539);
                    }
                    break;
                case 1749787:
                    C0017.m716(sb5, str26);
                    C0013.m119(sb5, i4);
                    C0017.m716(sb5, C0013.m171(m57(), 38, 3, 3111));
                    m67(addressItem4, C0014.m231(sb5));
                    C0017.m693(arrayListM84, addressItem4);
                    i3 = i4 + 1;
                    iM152 = (C0016.f9 | C0014.f3) + 1745890;
                    break;
                case 1749793:
                    str2 = "ۢۧۤ";
                    iM152 = C0016.m643(str2);
                    break;
                case 1749821:
                    iM152 = (C0016.f9 % C0017.f10) + 1746312;
                    break;
                case 1749823:
                case 1750718:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 22;
                        str13 = "ۢ۠ۦ";
                        sb = sb5;
                        sb5 = sb;
                        iM152 = C0014.m221(str13);
                    } else {
                        iM152 = (C0016.f9 / C0017.f10) ^ 1754623;
                    }
                    break;
                case 1749853:
                    m49(this, C0016.m627(m57(), 41, 2, 1371));
                    ArrayList arrayListM52 = m52();
                    C0017.m693(arrayListM52, C0016.m627(m57(), 43, 2, 1681));
                    C0017.m693(arrayListM52, C0013.m171(m57(), 45, 2, 532));
                    C0017.m693(arrayListM52, C0013.m171(m57(), 47, 2, 2336));
                    C0017.m693(arrayListM52, C0017.m697(m57(), 49, 3, 1055));
                    if ((C0016.f9 | (C0015.f6 - 8640)) >= 0) {
                    }
                    arrayList = arrayListM52;
                    iM152 = C0014.m221("۟ۢ۠");
                    break;
                case 1749857:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 31;
                        iM152 = C0014.m221("ۢۧۢ");
                    } else {
                        iM152 = C0017.f10 + C0016.f9 + 1747471;
                    }
                    break;
                case 1750564:
                    str14 = "ۥۡ۠";
                    strM627 = str22;
                    i = i2;
                    str22 = strM627;
                    iM152 = C0015.m552(str14);
                    i4 = i;
                    break;
                case 1750661:
                    if (C0014.m223() <= 0) {
                        str5 = "ۣۧۦ";
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0017.f10 / C0013.f2) + 1748832;
                    }
                    break;
                case 1750686:
                    if (C0016.f9 % (C0013.f2 | 2880) <= 0) {
                        str15 = "ۣۢۨ";
                        iM152 = C0013.m152(str15);
                    } else {
                        C0016.f9 = 40;
                        str16 = "۠ۧۡ";
                        iM152 = C0014.m221(str16);
                    }
                    break;
                case 1750817:
                    iM152 = (C0016.f9 - C0017.f10) ^ (-1752925);
                    break;
                case 1751528:
                    m54(builder6, true);
                    if ((C0013.f2 | (C0015.f6 ^ 1967)) >= 0) {
                        C0015.m553();
                        iM152 = C0016.m643("ۣۡ");
                    } else {
                        iM152 = C0016.m643("ۡۢ۟");
                    }
                    break;
                case 1751740:
                case 1752515:
                    if (C0015.f6 * (C0017.f10 ^ (-6799)) <= 0) {
                        C0013.m114();
                        iM152 = C0014.m221("ۨ۟ۥ");
                    } else {
                        iM152 = (C0016.f9 | C0013.f2) + 56391;
                    }
                    break;
                case 1751742:
                    if (C0015.f6 < 0) {
                        C0014.m223();
                        obj = "ۧۨۦ";
                        str11 = str26;
                        str26 = str11;
                        strM246 = strM246;
                        iM152 = C0013.m152(obj);
                    } else {
                        iM152 = (C0016.f9 / C0015.f6) ^ 1755406;
                    }
                    break;
                case 1752491:
                    C0017.m716(sb4, str23);
                    C0017.m716(sb4, C0017.m704(C0017.m697(m57(), 23, 9, 1366), new Object[]{C0016.m621(C0016.m626(C0013.m120(timeZone)) / 3600000), C0016.m621((C0016.m626(C0013.m120(timeZone)) / 60000) % 60)}));
                    strM231 = C0014.m231(sb4);
                    addressItem2 = new AddressItem();
                    if (C0016.f9 / (C0015.f6 * 9212) != 0) {
                        C0016.f9 = 0;
                        str24 = strM231;
                        addressItem3 = addressItem2;
                        iM152 = C0013.m152("۠ۧ۠");
                    } else {
                        str24 = strM231;
                        addressItem3 = addressItem2;
                        iM152 = (C0017.f10 % C0017.f10) ^ 1748710;
                    }
                    break;
                case 1752516:
                    strM246 = C0014.m246();
                    if (i4 <= 12) {
                        addressItem = new AddressItem();
                        if (i4 <= 0) {
                            str26 = strM246;
                            str = strM246;
                            if ((C0016.f9 | (C0017.f10 - 4943)) >= 0) {
                                C0016.m649();
                                addressItem4 = addressItem;
                                strM246 = str;
                                iM152 = C0016.m643("ۤۤ۟");
                            } else {
                                addressItem4 = addressItem;
                                strM246 = str;
                                iM152 = (C0017.f10 % C0013.f2) + 1747864;
                            }
                        } else if (C0014.f3 % (C0017.f10 + 5498) > 0) {
                            addressItem4 = addressItem;
                            obj = "ۨۨۢ";
                            str25 = str21;
                            str11 = strM246;
                            str26 = str11;
                            strM246 = strM246;
                            iM152 = C0013.m152(obj);
                        } else {
                            C0013.f2 = 31;
                            str10 = "ۥۡۢ";
                            str25 = str21;
                            str26 = strM246;
                            addressItem4 = addressItem;
                            strM246 = strM246;
                            iM152 = C0017.m657(str10);
                        }
                    } else if (C0016.f9 % (C0013.f2 | 2880) <= 0) {
                        str15 = "ۣۢۨ";
                        iM152 = C0013.m152(str15);
                    } else {
                        C0016.f9 = 40;
                        str16 = "۠ۧۡ";
                        iM152 = C0014.m221(str16);
                    }
                    break;
                case 1752518:
                    str10 = "۠ۨۧ";
                    addressItem = addressItem4;
                    addressItem4 = addressItem;
                    strM246 = strM246;
                    iM152 = C0017.m657(str10);
                    break;
                case 1752520:
                    builderM78 = builder3;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        builder3 = builderM78;
                        iM152 = C0014.m221("ۡۡۢ");
                    } else {
                        builder3 = builderM78;
                        iM152 = C0017.f10 + C0015.f6 + 56402;
                    }
                    break;
                case 1752523:
                    switch (C0016.m629(C0013.m177())) {
                        case 1:
                            if (C0016.f9 / (C0015.f6 - 3052) == 0) {
                                iM152 = (C0014.f3 - C0015.f6) + 1752238;
                            } else {
                                C0014.f3 = 88;
                                iM152 = C0016.m643("ۤۥۤ");
                            }
                            break;
                        case 2:
                            if ((C0017.f10 ^ (C0017.f10 - 8756)) < 0) {
                                iM152 = (C0017.f10 + C0014.f3) ^ 1750831;
                            } else {
                                C0017.f10 = 16;
                                str3 = "ۥۡۥ";
                                iM152 = C0013.m152(str3);
                            }
                            break;
                        case 3:
                            if (C0014.f3 > 0) {
                                iM152 = (C0016.f9 / C0015.f6) + 56294;
                            } else {
                                C0015.m553();
                                iM152 = C0016.m643("ۢۦۡ");
                            }
                            break;
                        case 4:
                            str14 = "۠ۤۢ";
                            strM627 = str22;
                            i = i4;
                            str22 = strM627;
                            iM152 = C0015.m552(str14);
                            i4 = i;
                            break;
                        case 5:
                            if (C0015.f6 < 0) {
                                iM152 = (C0016.f9 / C0015.f6) ^ 1755406;
                            } else {
                                C0014.m223();
                                obj = "ۧۨۦ";
                                str11 = str26;
                                str26 = str11;
                                strM246 = strM246;
                                iM152 = C0013.m152(obj);
                            }
                            break;
                        case 6:
                            iM152 = (C0013.f2 % C0014.f3) + 1747273;
                            break;
                        default:
                            if (C0016.f9 % (C0014.f3 % (-6806)) > 0) {
                                iM152 = (C0013.f2 + C0013.f2) ^ (-55539);
                            } else {
                                C0014.m223();
                                str9 = "ۧۥۨ";
                                iM152 = C0013.m152(str9);
                            }
                            break;
                    }
                    break;
                case 1752583:
                    m64(builder6, m55());
                    m65(m51(C0016.m573()), m68(builder6));
                    p_0042.O_0001.f1053O_0006 = this;
                    m61(null);
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        iM152 = C0017.m657("ۨ۠۠");
                    } else {
                        str4 = "ۦۢۥ";
                        iM152 = C0014.m221(str4);
                    }
                    break;
                case 1752614:
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM152 = C0017.m657("۟ۥۥ");
                    } else {
                        obj = "ۡۨۥ";
                        str11 = str26;
                        str26 = str11;
                        strM246 = strM246;
                        iM152 = C0013.m152(obj);
                    }
                    break;
                case 1753478:
                    try {
                        m79(builder2);
                        if ((C0016.f9 ^ (C0014.f3 | 3457)) <= 0) {
                            C0015.m553();
                            iM152 = C0014.m221("ۥۡ۠");
                        } else {
                            str3 = "ۥۤۥ";
                            iM152 = C0013.m152(str3);
                        }
                    } catch (Throwable th3) {
                        C0016.m597(th3);
                        if (C0013.f2 * (C0015.f6 / (-7778)) != 0) {
                            C0017.f10 = 13;
                            iM152 = C0015.m552("ۢۢۥ");
                        } else {
                            iM152 = C0014.m221("ۦۨۢ");
                        }
                    }
                    break;
                case 1753513:
                    break;
                case 1753576:
                    strM239 = C0014.m239(m57(), TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 25, 819);
                    if (C0013.f2 + (C0017.f10 / 780) >= 0) {
                        C0015.m553();
                        str28 = strM239;
                        iM152 = C0014.m221("ۦۤۡ");
                    } else {
                        builderM92 = builder4;
                        timeUnitM566 = timeUnit;
                        builder4 = builderM92;
                        timeUnit = timeUnitM566;
                        str28 = strM239;
                        iM152 = C0015.m552("ۧ۟ۡ");
                    }
                    break;
                case 1753633:
                    o_00023.f1630O_0002 = C0016.m611();
                    m92(builder6, o_00023);
                    m86(builder6, m50(new ConnectionSpec[]{m66(), m46(), m88(), m75()}));
                    m90(builder6, true);
                    m80(builder6, true);
                    if (C0014.f3 % (C0017.f10 + 1826) <= 0) {
                        iM152 = C0014.m221("ۣۣۥ");
                    } else {
                        httpUrl = httpUrl3;
                        sb3 = sb4;
                        obj2 = "ۤ۠ۤ";
                        httpUrl2 = httpUrl;
                        sb4 = sb3;
                        httpUrl3 = httpUrl2;
                        iM152 = C0015.m552(obj2);
                    }
                    break;
                case 1753694:
                    sb2 = sb4;
                    strM698 = str21;
                    if (C0015.m553() >= 0) {
                        C0017.m696();
                        str14 = "ۢۢۢ";
                        sb4 = sb2;
                        strM627 = str22;
                        str21 = strM698;
                        i = i4;
                    } else {
                        str14 = "ۨۥ۠";
                        sb4 = sb2;
                        strM627 = str22;
                        str21 = strM698;
                        i = i4;
                    }
                    str22 = strM627;
                    iM152 = C0015.m552(str14);
                    i4 = i;
                    break;
                case 1754377:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str2 = "ۣ۠ۡ";
                        strM628 = str28;
                        iM152 = C0016.m643(str2);
                    } else {
                        strM628 = str28;
                        iM152 = (C0015.f6 * C0014.f3) + 2185123;
                    }
                    break;
                case 1754500:
                    builderM92 = m92(builder7, o_00024);
                    timeUnitM566 = C0016.m566();
                    if (C0015.f6 * (C0015.f6 - 2631) <= 0) {
                        C0013.f2 = 39;
                        strM239 = str28;
                        builder4 = builderM92;
                        timeUnit = timeUnitM566;
                        str28 = strM239;
                        iM152 = C0015.m552("ۧ۟ۡ");
                    } else {
                        builder4 = builderM92;
                        timeUnit = timeUnitM566;
                        iM152 = (C0017.f10 - C0014.f3) ^ 1749980;
                    }
                    break;
                case 1754623:
                    O_0008.f1602O_0001 = m59(m76(builder3, httpUrl3));
                    OkHttpClient.Builder builder9 = new OkHttpClient.Builder();
                    p_0046.O_0002 o_00026 = new p_0046.O_0002(C0013.m171(m57(), 266, 4, 1987));
                    m81(o_00026, m62());
                    o_00026.f1630O_0002 = C0016.m611();
                    m86(builder9, m50(new ConnectionSpec[]{connectionSpec, connectionSpec2, connectionSpec3, connectionSpec4}));
                    if ((C0015.f6 ^ (C0014.f3 / (-9152))) >= 0) {
                        builder7 = builder9;
                        o_00024 = o_00026;
                        iM152 = C0016.m643("ۨۡۧ");
                    } else {
                        builder7 = builder9;
                        o_00024 = o_00026;
                        iM152 = C0013.f2 + C0017.f10 + 1754073;
                    }
                    break;
                case 1754655:
                    if (C0014.f3 * (C0013.f2 + 6070) <= 0) {
                        C0016.f9 = 3;
                        iM152 = C0016.m643("ۢۥۧ");
                    } else {
                        iM152 = (C0014.f3 * C0013.f2) + 1976323;
                    }
                    break;
                case 1755368:
                    addressItem = addressItem4;
                    str = strM246;
                    if ((C0016.f9 | (C0017.f10 - 4943)) >= 0) {
                        C0016.m649();
                        addressItem4 = addressItem;
                        strM246 = str;
                        iM152 = C0016.m643("ۤۤ۟");
                    } else {
                        addressItem4 = addressItem;
                        strM246 = str;
                        iM152 = (C0017.f10 % C0013.f2) + 1747864;
                    }
                    break;
                case 1755371:
                    if ((C0014.f3 | (C0013.f2 - 2870)) >= 0) {
                        C0013.m114();
                        iM152 = C0013.m152("ۢ۟ۤ");
                    } else {
                        iM152 = (C0017.f10 | C0016.f9) + 1753608;
                    }
                    break;
                case 1755406:
                    strM628 = C0016.m627(m57(), 120, 33, AnalyticsListener.EVENT_DRM_KEYS_LOADED);
                    iM152 = (C0013.f2 % C0015.f6) + 56876;
                    break;
                case 1755431:
                    m92(builder2, o_00022);
                    if (C0013.f2 % (C0016.f9 * 8025) >= 0) {
                        C0015.m553();
                        str7 = "ۥۤۥ";
                        iM152 = C0017.m657(str7);
                    } else {
                        iM152 = C0016.f9 + C0013.f2 + 1753430;
                    }
                    break;
                case 1755500:
                    iM152 = C0015.m553() >= 0 ? C0013.m152("۠ۢۦ") : C0015.m552("ۡۧ");
                    break;
                case 1755523:
                    strM627 = C0016.m627(m57(), 22, 1, 2761);
                    str14 = "۟ۧۢ";
                    i = i4;
                    str22 = strM627;
                    iM152 = C0015.m552(str14);
                    i4 = i;
                    break;
                case 1755529:
                    m81(o_00022, m62());
                    o_00022.f1630O_0002 = C0016.m611();
                    iM152 = C0013.f2 + C0014.f3 + 1755262;
                    break;
                case 1755618:
                    strM231 = str24;
                    addressItem2 = addressItem3;
                    str26 = str25;
                    str24 = strM231;
                    addressItem3 = addressItem2;
                    iM152 = C0013.m152("۠ۧ۠");
                    break;
                default:
                    break;
            }
            return;
        }
    }
}
