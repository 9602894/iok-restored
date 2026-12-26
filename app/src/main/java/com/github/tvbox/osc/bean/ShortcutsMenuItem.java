package com.github.tvbox.osc.bean;

import p_0033.O_0014;
import androidx.media3.common.util.UnstableApi;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0075;
import com.github.tvbox.osc.ui.dialog.O_0042;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ShortcutsMenuItem {
    public static String ABOUT = "APP信息";
    public static String BACKUP = "数据备份";
    public static String CHANNELLIST = "列表订阅";
    public static String DEVICE_CAST = "无线投屏";
    public static String EPGLIST = "EPG订阅";
    public static String EQUIPMENT = "设备信息";
    public static String GROUPCONFIG = "分组配置";
    public static String HEADERS = "Headers";
    public static String INTERFACESETTING = "界面设置";
    public static String JSON_PARSE = "JSON解析";
    public static String MENU = "自定义";
    public static String MENU_PUSH = "频道推送";
    public static String PLAYMES = "媒体信息";
    public static String SEARCH = "频道搜索";
    public static String SET = "设置";
    public static String TRACK = "轨道切换";
    public static String UALIST = "UserAgent";
    public static final Map<String, Runnable> functionMap;
    public static Map<String, ShortcutsMenuItem> mapItems;
    public static List<ShortcutsMenuItem> menuItems;
    private String function;
    private int iconResId;
    private boolean isSelected;

    static {
        HashMap map = new HashMap();
        functionMap = map;
        mapItems = new HashMap();
        map.put(SET, new O_0014(0));
        map.put(SEARCH, new O_0014(13));
        map.put(CHANNELLIST, new O_0014(14));
        map.put(EPGLIST, new O_0014(15));
        map.put(UALIST, new O_0014(1));
        map.put(HEADERS, new O_0014(2));
        map.put(GROUPCONFIG, new O_0014(3));
        map.put(TRACK, new O_0014(4));
        map.put(PLAYMES, new O_0014(5));
        map.put(EQUIPMENT, new O_0014(6));
        map.put(ABOUT, new O_0014(7));
        map.put(INTERFACESETTING, new O_0014(8));
        map.put(BACKUP, new O_0014(9));
        map.put(MENU_PUSH, new O_0014(10));
        map.put(JSON_PARSE, new O_0014(11));
        map.put(DEVICE_CAST, new O_0014(12));
        Map<String, ShortcutsMenuItem> map2 = mapItems;
        String str = SET;
        map2.put(str, new ShortcutsMenuItem(R.drawable.menu_set_icon, str));
        Map<String, ShortcutsMenuItem> map3 = mapItems;
        String str2 = PLAYMES;
        map3.put(str2, new ShortcutsMenuItem(R.drawable.menu_playemes_icon, str2));
        Map<String, ShortcutsMenuItem> map4 = mapItems;
        String str3 = CHANNELLIST;
        map4.put(str3, new ShortcutsMenuItem(R.drawable.menu_channel_icon, str3));
        Map<String, ShortcutsMenuItem> map5 = mapItems;
        String str4 = EPGLIST;
        map5.put(str4, new ShortcutsMenuItem(R.drawable.menu_epg_icon, str4));
        Map<String, ShortcutsMenuItem> map6 = mapItems;
        String str5 = HEADERS;
        map6.put(str5, new ShortcutsMenuItem(R.drawable.menu_headers_icon, str5));
        Map<String, ShortcutsMenuItem> map7 = mapItems;
        String str6 = UALIST;
        map7.put(str6, new ShortcutsMenuItem(R.drawable.menu_ua_icon, str6));
        Map<String, ShortcutsMenuItem> map8 = mapItems;
        String str7 = SEARCH;
        map8.put(str7, new ShortcutsMenuItem(R.drawable.menu_search_icon, str7));
        Map<String, ShortcutsMenuItem> map9 = mapItems;
        String str8 = TRACK;
        map9.put(str8, new ShortcutsMenuItem(R.drawable.menu_track_icon, str8));
        Map<String, ShortcutsMenuItem> map10 = mapItems;
        String str9 = EQUIPMENT;
        map10.put(str9, new ShortcutsMenuItem(R.drawable.menu_equipment_icon, str9));
        Map<String, ShortcutsMenuItem> map11 = mapItems;
        String str10 = ABOUT;
        map11.put(str10, new ShortcutsMenuItem(R.drawable.menu_about_icon, str10));
        Map<String, ShortcutsMenuItem> map12 = mapItems;
        String str11 = INTERFACESETTING;
        map12.put(str11, new ShortcutsMenuItem(R.drawable.menu_interface_icon, str11));
        Map<String, ShortcutsMenuItem> map13 = mapItems;
        String str12 = BACKUP;
        map13.put(str12, new ShortcutsMenuItem(R.drawable.menu_backup_icon, str12));
        Map<String, ShortcutsMenuItem> map14 = mapItems;
        String str13 = MENU_PUSH;
        map14.put(str13, new ShortcutsMenuItem(R.drawable.menu_push_icon, str13));
        Map<String, ShortcutsMenuItem> map15 = mapItems;
        String str14 = JSON_PARSE;
        map15.put(str14, new ShortcutsMenuItem(R.drawable.menu_json_icon, str14));
        Map<String, ShortcutsMenuItem> map16 = mapItems;
        String str15 = DEVICE_CAST;
        map16.put(str15, new ShortcutsMenuItem(R.drawable.menu_cast_icon, str15));
        List<String> listAsList = Arrays.asList(SET, PLAYMES, CHANNELLIST, EPGLIST, HEADERS, UALIST, SEARCH, TRACK, EQUIPMENT, ABOUT, INTERFACESETTING, BACKUP, MENU_PUSH, JSON_PARSE, DEVICE_CAST);
        menuItems = new ArrayList();
        for (String str16 : listAsList) {
            if (mapItems.containsKey(str16)) {
                menuItems.add(mapItems.get(str16));
            }
        }
    }

    public ShortcutsMenuItem(int i, String str) {
        this.iconResId = i;
        this.function = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0() {
        LivePlayActivity.O_0082.O_0018(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1() {
        LivePlayActivity.O_0082.O_0015();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$10() {
        LivePlayActivity.O_0082.O_0002();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$11() {
        LivePlayActivity.O_0082.O_0014();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$12() {
        LivePlayActivity.O_0082.O_0006();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$13() {
        LivePlayActivity.O_0082.O_0021();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$14() {
        LivePlayActivity.O_0082.O_0013();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$15() {
        LivePlayActivity.O_0082.f3279O_0001.O_0043();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$2() {
        LivePlayActivity.O_0082.O_0003();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$3() {
        LivePlayActivity.O_0082.O_0008();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$4() {
        LivePlayActivity.O_0082.O_0019();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$5() {
        LivePlayActivity.O_0082.O_0012();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$6() {
        LivePlayActivity.O_0082.O_0007();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$7() {
        LivePlayActivity.O_0082.O_0001();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$8() {
        O_0042 o_0042 = LivePlayActivity.O_0082;
        o_0042.getClass();
        new O_0075(o_0042.f3279O_0001).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$9() {
        LivePlayActivity.O_0082.O_0010();
    }

    public String getFunction() {
        return this.function;
    }

    public int getIconResId() {
        return this.iconResId;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
