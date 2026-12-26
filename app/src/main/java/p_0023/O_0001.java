package p_0023;

import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.bean.AddressItem;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static String f1326O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static String f1327O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static String f1328O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static String f1329O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static String f1330O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static String f1331O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static String f1332O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static String f1333O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static String f1334O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static String f1335O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static String f1336O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public static JSONObject f1337O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static String[] f1338O_0011;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static String f1341O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public static String f1342O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public static O_0001 f1343O_0018;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public static String f1345O_0019;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String f1346O_0001;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public static final ArrayList f1339O_0015 = new ArrayList();

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final ArrayList f1340O_0016 = new ArrayList();

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public static String f1344O_0021 = "";

    public static void O_0001(JsonArray jsonArray, String str, JsonArray jsonArray2, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("groupName", str);
        jsonObject.add("groupChannels", jsonArray2);
        jsonObject.addProperty("groupConfigs", "");
        jsonObject.addProperty(str2, "yes");
        jsonArray.add(jsonObject);
    }

    public static JsonObject O_0002(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf > 0) {
            name = name.substring(0, iLastIndexOf);
        }
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("file://" + file.getPath());
        jsonObject.addProperty("channelName", name);
        jsonObject.add("channelUrls", jsonArray);
        return jsonObject;
    }

    public static String[] O_0003() {
        try {
            return (String[]) StorageManager.class.getMethod("getVolumePaths", null).invoke((StorageManager) App.f2953O_0001.getSystemService("storage"), null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static O_0001 O_0006() {
        String str;
        if (f1343O_0018 == null) {
            App app = App.f2953O_0001;
            O_0001 o_0001 = new O_0001();
            f1343O_0018 = o_0001;
            String[] strArrO_0003 = O_0003();
            if (strArrO_0003 == null) {
                str = null;
                return null;
            }
            int length = strArrO_0003.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = strArrO_0003[i];
                if (str.contains("/storage") || str.contains("/mnt") || str.contains("fat")) {
                    break;
                }
                i++;
            }
            f1327O_0003 = str;
            f1342O_0022 = app.getFilesDir().getPath();
            f1336O_0013 = p_0056.O_0001.O_0001(App.f2953O_0001);
            o_0001.O_0009();
            O_0005();
            f1344O_0021 = p_0047.O_0001.O_0004(app, "webview_jscode.js");
            f1343O_0018 = o_0001;
        }
        return f1343O_0018;
    }

    public static void O_0005() {
        if (!new File(p_0008.O_0001.O_0015(new StringBuilder(), f1333O_0007, "/Configuration.json")).exists()) {
            p_0047.O_0001.O_0003(App.f2953O_0001, "Configuration.json", f1333O_0007 + "/Configuration.json");
            String strO_0025 = p_0047.O_0001.O_0025("Configuration.json");
            if (!strO_0025.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject(strO_0025);
                    if (jSONObject.has("Configuration")) {
                        f1337O_0004 = jSONObject.getJSONObject("Configuration");
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        if (f1337O_0004 != null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(p_0075.O_0001.O_0002(f1333O_0007 + "/Configuration.json"));
            if (jSONObject2.has("Configuration")) {
                f1337O_0004 = jSONObject2.getJSONObject("Configuration");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static boolean O_0008(String str) {
        return str.endsWith(".nomedia") || str.endsWith(".jpg") || str.endsWith(".jpeg") || str.endsWith(".png") || str.endsWith(".gif") || str.endsWith(".bmp") || str.endsWith(".webp") || str.endsWith(".tiff");
    }

    public static void O_0010(String[] strArr, int i) {
        File[] fileArrListFiles;
        String strGroup;
        TreeMap treeMap = new TreeMap(new p_0042.O_0006(1));
        for (String str : strArr) {
            File file = new File(p_0008.O_0001.O_0015(p_0008.O_0001.O_0025(str, ServiceReference.DELIMITER), f1336O_0013, "/localData"));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    p_0033.O_0010 o_0010 = new p_0033.O_0010();
                    o_0010.f961O_0002 = file2.toString();
                    if (name.endsWith(".m3u") || name.endsWith(".txt")) {
                        Matcher matcher = Pattern.compile("^\\d+#").matcher(name);
                        if (matcher.find()) {
                            strGroup = matcher.group();
                            int iIndexOf = name.indexOf("#") + 1;
                            int iLastIndexOf = name.lastIndexOf(".");
                            if (iLastIndexOf > 0) {
                                strGroup = name.substring(0, iLastIndexOf);
                            }
                            if (iIndexOf > 0 && iLastIndexOf > 0) {
                                name = name.substring(iIndexOf, iLastIndexOf);
                            }
                        } else {
                            int iLastIndexOf2 = name.lastIndexOf(".");
                            if (iLastIndexOf2 > 0) {
                                name = name.substring(0, iLastIndexOf2);
                            }
                            strGroup = name;
                        }
                        o_0010.f960O_0001 = strGroup;
                        f1339O_0015.add(o_0010);
                        String strO_0002 = p_0075.O_0001.O_0002(file2.toString());
                        if (!TextUtils.isEmpty(strO_0002)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            O_0050.O_0005(linkedHashMap, strO_0002, name, true);
                            treeMap.put(strGroup, O_0050.O_0006(linkedHashMap));
                        }
                    }
                }
            }
        }
        JsonArray jsonArray = new JsonArray();
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            jsonArray.addAll((JsonArray) it.next());
        }
        p_0051.O_0001.O_0002().O_0008(jsonArray, i);
    }

    public static void O_0007() {
        String strO_0001;
        O_0018.O_0004().getClass();
        ArrayList<AddressItem> arrayList = (ArrayList) Hawk.get("live_url_list", new ArrayList());
        JsonArray jsonArray = new JsonArray();
        for (AddressItem addressItem : arrayList) {
            if (addressItem.isSelected()) {
                File file = new File(f1328O_0006, p_0008.O_0001.O_0012(addressItem.getItemId(), ".txt"));
                if (file.exists() && !file.isDirectory()) {
                    try {
                        strO_0001 = p_0075.O_0001.O_0001(new FileInputStream(file));
                    } catch (Exception unused) {
                        strO_0001 = "";
                    }
                    if (!TextUtils.isEmpty(strO_0001)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        O_0050.O_0005(linkedHashMap, strO_0001, addressItem.getLiveUrlName(), false);
                        jsonArray.addAll(O_0050.O_0006(linkedHashMap));
                    }
                }
            }
        }
        p_0051.O_0001.O_0002().O_0008(jsonArray, 0);
    }

    public static void O_0012() {
        O_0010(new String[]{f1327O_0003}, 1);
        String[] strArr = null;
        try {
            String[] strArrO_0003 = O_0003();
            if (strArrO_0003 != null && strArrO_0003.length > 0) {
                int i = 0;
                for (String str : strArrO_0003) {
                    if (str != null && !str.equals(f1327O_0003)) {
                        i++;
                    }
                }
                String[] strArr2 = new String[i];
                int i2 = 0;
                for (String str2 : strArrO_0003) {
                    if (str2 != null && !str2.equals(f1327O_0003)) {
                        int i3 = i2 + 1;
                        strArr2[i2] = str2;
                        i2 = i3;
                    }
                }
                strArr = strArr2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        f1338O_0011 = strArr;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        O_0010(strArr, 2);
    }

    public static void O_0014() {
        File[] fileArrListFiles;
        JsonArray jsonArray = new JsonArray();
        if (!((Boolean) Hawk.get("开启本地视频", Boolean.valueOf(O_0018.O_0004().f1486O_0033))).booleanValue()) {
            p_0051.O_0001.O_0002().O_0008(jsonArray, 3);
            return;
        }
        File file = new File(f1335O_0014);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("largeGroup", "本地视频");
            jsonObject.addProperty("isLocalData", Boolean.TRUE);
            JsonArray jsonArray2 = new JsonArray();
            JsonArray jsonArray3 = new JsonArray();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    JsonArray jsonArray4 = new JsonArray();
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file3 : fileArrListFiles2) {
                            if (file3.isFile() && !O_0008(file3.getPath())) {
                                jsonArray4.add(O_0002(file3));
                            }
                        }
                    }
                    O_0001(jsonArray2, file2.getName(), jsonArray4, "has_local_video_path");
                } else if (file2.isFile() && !O_0008(file2.getPath())) {
                    jsonArray3.add(O_0002(file2));
                }
            }
            if (jsonArray3.size() > 0) {
                O_0001(jsonArray2, "精彩视频", jsonArray3, "has_local_video_path");
            }
            jsonObject.add("group", jsonArray2);
            jsonArray.add(jsonObject);
        }
        p_0051.O_0001.O_0002().O_0008(jsonArray, 3);
    }

    public static void O_0013() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AddressItem addressItem : (Iterable<AddressItem>) (Iterable) (f1340O_0016)) {
            String liveUrlName = addressItem.getLiveUrlName();
            if (!linkedHashMap.containsKey(liveUrlName)) {
                linkedHashMap.put(liveUrlName, new JsonArray());
            }
            ((JsonArray) linkedHashMap.get(liveUrlName)).add(addressItem.getLiveUrl());
        }
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("largeGroup", "推送频道");
        jsonObject.addProperty("isLocalData", Boolean.TRUE);
        JsonArray jsonArray2 = new JsonArray();
        JsonArray jsonArray3 = new JsonArray();
        for (String str : (Iterable<String>) (Iterable) (linkedHashMap.keySet())) {
            JsonArray jsonArray4 = (JsonArray) linkedHashMap.get(str);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("channelName", str);
            jsonObject2.add("channelUrls", jsonArray4);
            jsonArray3.add(jsonObject2);
        }
        if (jsonArray3.size() > 0) {
            O_0001(jsonArray2, "精彩视频", jsonArray3, "has_tmp_channels");
        }
        jsonObject.add("group", jsonArray2);
        jsonArray.add(jsonObject);
        p_0051.O_0001.O_0002().O_0008(jsonArray, 4);
    }

    public final void O_0009() {
        this.f1346O_0001 = f1327O_0003 + ServiceReference.DELIMITER + f1336O_0013;
        f1328O_0006 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/download");
        f1326O_0002 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/localData");
        f1329O_0005 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/js");
        f1330O_0009 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/py");
        f1331O_0008 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/logo");
        f1332O_0010 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/epgCache");
        f1333O_0007 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/configuration");
        f1334O_0012 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/backup");
        f1341O_0017 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/x5.tbs.apk");
        f1345O_0019 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/webviewJscode");
        f1335O_0014 = p_0008.O_0001.O_0015(new StringBuilder(), this.f1346O_0001, "/videoFile");
    }
}
