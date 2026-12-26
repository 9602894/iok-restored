package p_0023;

import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0050 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Pattern f1571O_0001 = Pattern.compile("^(?!.*#genre#).*#EXTM3U.*", 8);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Pattern f1572O_0002 = Pattern.compile(".*,(.+?)$");

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final Pattern f1573O_0003 = Pattern.compile(".*group-title=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final Pattern f1574O_0006 = Pattern.compile(".*tvg-logo=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final Pattern f1575O_0005 = Pattern.compile(".*tvg-name=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final Pattern f1576O_0009 = Pattern.compile(".*category=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Pattern f1577O_0008 = Pattern.compile(".*catchup-source=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final Pattern f1578O_0010 = Pattern.compile(".*catchup=\"(.?|.+?)\".*");

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final HashMap f1579O_0007 = new HashMap();

    public static O_0053 O_0001(String str, String str2) {
        O_0053 o_0053 = new O_0053();
        o_0053.f1568O_0001 = str;
        o_0053.f1569O_0002 = str2;
        o_0053.f1570O_0003 = new LinkedHashMap();
        return o_0053;
    }

    public static String O_0002(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str.trim());
        return matcher.matches() ? matcher.group(1) : "";
    }

    public static String O_0003(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return pattern.pattern().equals(f1573O_0003.pattern()) ? "未分类" : "未命名";
    }

    public static JsonArray O_0006(LinkedHashMap linkedHashMap) {
        Iterator it;
        Iterator it2;
        JsonArray jsonArray = new JsonArray();
        Iterator it3 = linkedHashMap.keySet().iterator();
        while (it3.hasNext()) {
            String str = (String) it3.next();
            JsonArray jsonArray2 = new JsonArray();
            O_0032 o_0032 = (O_0032) linkedHashMap.get(str);
            LinkedHashMap linkedHashMap2 = o_0032.f1562O_0002;
            if (linkedHashMap2 == null || linkedHashMap2.isEmpty()) {
                it = it3;
            } else {
                for (String str2 : linkedHashMap2.keySet()) {
                    JsonArray jsonArray3 = new JsonArray();
                    O_0053 o_0053 = (O_0053) linkedHashMap2.get(str2);
                    LinkedHashMap linkedHashMap3 = o_0053.f1570O_0003;
                    if (linkedHashMap3 != null && !linkedHashMap3.isEmpty()) {
                        Iterator it4 = linkedHashMap3.keySet().iterator();
                        while (it4.hasNext()) {
                            O_0035 o_0035 = (O_0035) linkedHashMap3.get((String) it4.next());
                            ArrayList arrayList = o_0035.f1567O_0005;
                            if (arrayList == null || arrayList.isEmpty()) {
                                it2 = it3;
                            } else {
                                JsonArray jsonArray4 = new JsonArray();
                                Iterator it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    jsonArray4.add((String) it5.next());
                                    it3 = it3;
                                }
                                it2 = it3;
                                JsonObject jsonObject = new JsonObject();
                                try {
                                    jsonObject.addProperty("channelName", o_0035.f1563O_0001);
                                    jsonObject.addProperty("catchup", o_0035.f1565O_0003);
                                    jsonObject.addProperty("catchup_source", o_0035.f1564O_0002);
                                    jsonObject.addProperty("m3uLogoUrl", o_0035.f1566O_0006);
                                    jsonObject.add("channelUrls", jsonArray4);
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                                jsonArray3.add(jsonObject);
                            }
                            it3 = it2;
                        }
                    }
                    Iterator it6 = it3;
                    JsonObject jsonObject2 = new JsonObject();
                    try {
                        jsonObject2.addProperty("groupName", o_0053.f1568O_0001.split(",")[0].trim());
                        jsonObject2.add("groupChannels", jsonArray3);
                        String str3 = o_0053.f1569O_0002;
                        if (str3 != null) {
                            jsonObject2.addProperty("groupConfigs", str3);
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    jsonArray2.add(jsonObject2);
                    it3 = it6;
                }
                it = it3;
                JsonObject jsonObject3 = new JsonObject();
                try {
                    jsonObject3.addProperty("largeGroup", str.split(",")[0]);
                    jsonObject3.addProperty("isLocalData", Boolean.valueOf(o_0032.f1561O_0001));
                    jsonObject3.add("group", jsonArray2);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                jsonArray.add(jsonObject3);
            }
            it3 = it;
        }
        return jsonArray;
    }

    public static void O_0005(LinkedHashMap linkedHashMap, String str, String str2, boolean z) {
        String str3;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList;
        O_0032 o_0032;
        BufferedReader bufferedReader;
        int iIndexOf;
        O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001;
        String strTrim = str.replace("\r\n", "\n").trim();
        String str7 = "未分组";
        if (!f1571O_0001.matcher(strTrim).find()) {
            try {
                bufferedReader = new BufferedReader(new StringReader(strTrim));
                try {
                    O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002 = new O_0032();
                    o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1561O_0001 = z;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int iO_0005 = O_0018.O_0004().O_0005();
                    if (!TextUtils.isEmpty(str2)) {
                        str7 = str2;
                    }
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String strTrim2 = line.trim();
                        if (!strTrim2.isEmpty()) {
                            String[] strArrSplit = strTrim2.split(",");
                            if (strArrSplit.length >= 2) {
                                if (strTrim2.contains("#group#") && iO_0005 > 1) {
                                    String strTrim3 = strArrSplit[0].trim();
                                    if (linkedHashMap.containsKey(strTrim3)) {
                                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001 = (O_0032) linkedHashMap.get(strTrim3);
                                    } else {
                                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001 = new O_0032();
                                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001.f1561O_0001 = z;
                                    }
                                    o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001.getClass();
                                    linkedHashMap.put(strTrim3, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001);
                                    o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002 = o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00001;
                                } else if (strTrim2.contains("#genre#")) {
                                    String strTrim4 = strTrim2.trim();
                                    String[] strArrSplit2 = strTrim2.trim().split(",#genre#,");
                                    String strTrim5 = strArrSplit2.length > 1 ? strArrSplit2[1].trim() : null;
                                    if (iO_0005 > 1) {
                                        if (linkedHashMap.isEmpty()) {
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.getClass();
                                            linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002);
                                        }
                                        boolean zIsEmpty = o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.isEmpty();
                                        LinkedHashMap linkedHashMap4 = o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002;
                                        if (zIsEmpty && !linkedHashMap2.isEmpty()) {
                                            O_0053 o_0053 = new O_0053();
                                            o_0053.f1568O_0001 = "未分类";
                                            o_0053.f1570O_0003 = new LinkedHashMap(linkedHashMap2);
                                            linkedHashMap4.put("未分类", o_0053);
                                            linkedHashMap2 = new LinkedHashMap();
                                        }
                                        O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = (O_0053) linkedHashMap4.get(strTrim4);
                                        if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 != null) {
                                            linkedHashMap3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f1570O_0003;
                                        } else {
                                            O_0053 o_0053O_0001 = O_0001(strTrim4, strTrim5);
                                            linkedHashMap4.put(strTrim4, o_0053O_0001);
                                            linkedHashMap3 = o_0053O_0001.f1570O_0003;
                                        }
                                    } else if (iO_0005 == 1 || !z) {
                                        if (o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.isEmpty() && !linkedHashMap2.isEmpty()) {
                                            O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = new O_0053();
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f1568O_0001 = "未分类";
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f1570O_0003 = new LinkedHashMap(linkedHashMap2);
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.put("未分类", o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2);
                                            linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002);
                                            linkedHashMap2 = new LinkedHashMap();
                                        }
                                        if (linkedHashMap.containsKey(strTrim4)) {
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002 = (O_0032) linkedHashMap.get(strTrim4);
                                            O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = (O_0053) o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.get(strTrim4);
                                            if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 != null) {
                                                linkedHashMap3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f1570O_0003;
                                            } else {
                                                O_0053 o_0053O_00012 = O_0001(strTrim4, strTrim5);
                                                o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.put(strTrim4, o_0053O_00012);
                                                linkedHashMap3 = o_0053O_00012.f1570O_0003;
                                            }
                                        } else {
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002 = new O_0032();
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1561O_0001 = z;
                                            O_0053 o_0053O_00013 = O_0001(strTrim4, strTrim5);
                                            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.put(strTrim4, o_0053O_00013);
                                            linkedHashMap3 = o_0053O_00013.f1570O_0003;
                                            linkedHashMap.put(strTrim4, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002);
                                        }
                                    }
                                } else if (!strTrim2.contains("#group#") && (iIndexOf = strTrim2.indexOf(44)) != -1) {
                                    String strTrim6 = strArrSplit[0].trim();
                                    for (String str8 : strTrim2.substring(iIndexOf + 1).trim().split("(?<!/)#(?!/)")) {
                                        String strTrim7 = str8.trim();
                                        if (!strTrim7.isEmpty()) {
                                            O_0035 o_0035 = (O_0035) linkedHashMap3.get(strTrim6);
                                            if (o_0035 == null) {
                                                o_0035 = new O_0035();
                                                o_0035.f1563O_0001 = strTrim6;
                                                linkedHashMap3.put(strTrim6, o_0035);
                                            }
                                            if (!o_0035.f1567O_0005.contains(strTrim7)) {
                                                o_0035.f1567O_0005.add(strTrim7);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.getClass();
                        linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002);
                    }
                    if (o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.isEmpty()) {
                        O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = new O_0053();
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f1568O_0001 = str7;
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f1570O_0003 = linkedHashMap2;
                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002.f1562O_0002.put(str7, o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4);
                        linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00002);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        O_0011.O_0016(1, "节目解析错误：" + th.getMessage());
                        if (bufferedReader == null) {
                            return;
                        }
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
            try {
                return;
            } catch (IOException unused2) {
                return;
            }
        }
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new StringReader(strTrim));
            O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00003 = new O_0032();
            o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00003.f1561O_0001 = z;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            int iO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = O_0018.O_0004().O_0005();
            str7 = TextUtils.isEmpty(str2) ? "未分组" : str2;
            String str9 = "http://ku9-drm-mpd.mpd?url=#1&manifest_type=#2&license_type=#3&license_key=#4";
            LinkedHashMap linkedHashMap6 = linkedHashMap5;
            String str10 = "append";
            String str11 = null;
            boolean z2 = false;
            String strO_0003 = null;
            String strTrim8 = null;
            String str12 = null;
            String strO_0002 = null;
            O_0032 o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004 = o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00003;
            String strReplace = "http://ku9-drm-mpd.mpd?url=#1&manifest_type=#2&license_type=#3&license_key=#4";
            while (true) {
                String line2 = bufferedReader2.readLine();
                if (line2 == null) {
                    break;
                }
                if (line2.isEmpty()) {
                    str3 = str9;
                    str4 = str11;
                } else {
                    boolean zStartsWith = line2.startsWith("#EXTM3U");
                    str3 = str9;
                    Pattern pattern = f1578O_0010;
                    str4 = str11;
                    Pattern pattern2 = f1577O_0008;
                    if (zStartsWith) {
                        String strO_00022 = O_0002(line2, pattern2);
                        str11 = !TextUtils.isEmpty(strO_00022) ? strO_00022 : str4;
                        String strO_00023 = O_0002(line2, pattern);
                        if (!TextUtils.isEmpty(strO_00023)) {
                            str10 = strO_00023;
                        }
                        str9 = str3;
                    } else if (line2.startsWith("#EXTINF")) {
                        strTrim8 = O_0003(line2, f1572O_0002).trim();
                        String strO_00024 = O_0002(line2, f1576O_0009);
                        strO_0003 = O_0003(line2, f1573O_0003);
                        if (TextUtils.isEmpty(strO_00024)) {
                            strO_00024 = null;
                        }
                        String strO_00025 = O_0002(line2, pattern2);
                        str12 = TextUtils.isEmpty(strO_00025) ? str4 : strO_00025;
                        String strO_00026 = O_0002(line2, pattern);
                        if (!TextUtils.isEmpty(strO_00026)) {
                            str10 = strO_00026;
                        }
                        strO_0002 = O_0002(line2, f1574O_0006);
                        String strO_00027 = O_0002(line2, f1575O_0005);
                        String lowerCase = strO_00027.toLowerCase();
                        JsonObject jsonObject = new JsonObject();
                        String str13 = str10;
                        jsonObject.addProperty("epgid", lowerCase);
                        HashMap map = O_0016.f1430O_0003;
                        if (!map.containsKey(strTrim8.toLowerCase()) && !strO_00027.isEmpty()) {
                            map.put(strTrim8.toLowerCase(), jsonObject);
                        }
                        if (iO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 > 1) {
                            if (strO_00024 != null) {
                                if (linkedHashMap.containsKey(strO_00024)) {
                                    o_0032 = (O_0032) linkedHashMap.get(strO_00024);
                                } else {
                                    o_0032 = new O_0032();
                                    o_0032.f1561O_0001 = z;
                                }
                                o_0032.getClass();
                                linkedHashMap.put(strO_00024, o_0032);
                            } else {
                                if (linkedHashMap.containsKey(str7)) {
                                    o_0032 = (O_0032) linkedHashMap.get(str7);
                                } else {
                                    o_0032 = new O_0032();
                                    o_0032.f1561O_0001 = z;
                                }
                                o_0032.getClass();
                                linkedHashMap.put(str7, o_0032);
                            }
                            O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO5 = (O_0053) o_0032.f1562O_0002.get(strO_0003);
                            if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO5 != null) {
                                linkedHashMap6 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO5.f1570O_0003;
                            } else {
                                O_0053 o_0053O_00014 = O_0001(strO_0003, null);
                                o_0032.f1562O_0002.put(strO_0003, o_0053O_00014);
                                linkedHashMap6 = o_0053O_00014.f1570O_0003;
                            }
                        } else {
                            if (iO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 == 1 || !z) {
                                if (linkedHashMap.containsKey(strO_0003)) {
                                    o_0032 = (O_0032) linkedHashMap.get(strO_0003);
                                    O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO6 = (O_0053) o_0032.f1562O_0002.get(strO_0003);
                                    if (o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO6 != null) {
                                        linkedHashMap6 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO6.f1570O_0003;
                                    } else {
                                        O_0053 o_0053O_00015 = O_0001(strO_0003, null);
                                        o_0032.f1562O_0002.put(strO_0003, o_0053O_00015);
                                        linkedHashMap6 = o_0053O_00015.f1570O_0003;
                                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004 = o_0032;
                                    }
                                } else {
                                    o_0032 = new O_0032();
                                    o_0032.f1561O_0001 = z;
                                    O_0053 o_0053O_00016 = O_0001(strO_0003, null);
                                    o_0032.f1562O_0002.put(strO_0003, o_0053O_00016);
                                    linkedHashMap6 = o_0053O_00016.f1570O_0003;
                                    linkedHashMap.put(strO_0003, o_0032);
                                }
                            }
                            str9 = str3;
                            str11 = str4;
                            str10 = str13;
                        }
                        o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004 = o_0032;
                        str9 = str3;
                        str11 = str4;
                        str10 = str13;
                    } else {
                        if (line2.startsWith("#KODIPROP:inputstream.adaptive.manifest_type")) {
                            strReplace = strReplace.replace("#2", line2.substring(line2.indexOf("=") + 1));
                        } else if (line2.startsWith("#KODIPROP:inputstream.adaptive.license_type")) {
                            strReplace = strReplace.replace("#3", line2.substring(line2.indexOf("=") + 1));
                        } else if (line2.startsWith("#KODIPROP:inputstream.adaptive.license_key")) {
                            strReplace = strReplace.replace("#4", line2.substring(line2.indexOf("=") + 1));
                        } else if (line2.startsWith("#EXTKU9OPT")) {
                            String strTrim9 = line2.replace("#EXTKU9OPT:", "").trim();
                            if (TextUtils.isEmpty(strTrim9)) {
                                strTrim9 = null;
                            }
                            ((O_0053) o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004.f1562O_0002.get(strO_0003)).f1569O_0002 = strTrim9;
                        } else if (!line2.startsWith("#")) {
                            if (z2) {
                                try {
                                    line2 = strReplace.replace("#1", URLEncoder.encode(line2, "UTF-8"));
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                            }
                            if (line2.contains("#2")) {
                                line2 = line2.replace("#2", "dash");
                            }
                            String str14 = strTrim8;
                            if (str14 == null) {
                                str5 = str12;
                                str6 = strO_0002;
                            } else {
                                O_0035 o_00352 = (O_0035) linkedHashMap6.get(str14);
                                if (o_00352 != null) {
                                    arrayList = o_00352.f1567O_0005;
                                    str5 = str12;
                                    str6 = strO_0002;
                                } else {
                                    O_0035 o_00353 = new O_0035();
                                    o_00353.f1563O_0001 = str14;
                                    o_00353.f1565O_0003 = str10;
                                    str5 = str12;
                                    o_00353.f1564O_0002 = str5;
                                    str6 = strO_0002;
                                    o_00353.f1566O_0006 = str6;
                                    ArrayList arrayList2 = new ArrayList();
                                    o_00353.f1567O_0005 = arrayList2;
                                    linkedHashMap6.put(str14, o_00353);
                                    arrayList = arrayList2;
                                }
                                if (arrayList != null && !arrayList.contains(line2)) {
                                    arrayList.add(line2);
                                }
                            }
                            strReplace = str3;
                            strTrim8 = str14;
                            str12 = str5;
                            strO_0002 = str6;
                            str11 = str4;
                            z2 = false;
                            str9 = strReplace;
                        }
                        str9 = str3;
                        str11 = str4;
                        z2 = true;
                    }
                }
                strTrim8 = strTrim8;
                str12 = str12;
                strO_0002 = strO_0002;
                str11 = str4;
                str9 = str3;
                e.printStackTrace();
            }
            bufferedReader2.close();
            if (linkedHashMap.isEmpty()) {
                o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004.getClass();
                linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004);
            }
            if (o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004.f1562O_0002.isEmpty()) {
                O_0053 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO7 = new O_0053();
                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO7.f1568O_0001 = str7;
                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO7.f1570O_0003 = linkedHashMap5;
                o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004.f1562O_0002.put(str7, o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO7);
                linkedHashMap.put(str7, o0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00004);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
