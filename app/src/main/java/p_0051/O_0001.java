package p_0051;

import p_0033.O_0006;
import p_0033.O_0005;
import p_0033.O_0009;
import p_0023.O_0018;
import android.text.TextUtils;
import com.github.catvod.crawler.JarLoader;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.orhanobut.hawk.Hawk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static O_0001 f879O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f880O_0001 = new ArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public ArrayList f881O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayList f882O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final ArrayList f883O_0006 = new ArrayList();

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final JarLoader f884O_0005 = new JarLoader();

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public JsonArray f885O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public JsonArray f886O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public JsonArray f887O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public JsonArray f888O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public JsonArray f889O_0012;

    public static O_0001 O_0002() {
        if (f879O_0014 == null) {
            synchronized (O_0001.class) {
                try {
                    if (f879O_0014 == null) {
                        f879O_0014 = new O_0001();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f879O_0014;
    }

    public static int O_0003(int i, String str) {
        try {
            return TextUtils.isEmpty(str) ? i : Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String O_0009(String str) {
        if (TextUtils.isEmpty(str) || str.equals("null")) {
            return null;
        }
        return str;
    }

    public static void O_0007(O_0005 o_0005, String[] strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            Matcher matcher = Pattern.compile("([^=]+)=(.*)").matcher(str);
            if (matcher.find()) {
                map.put(matcher.group(1), matcher.group(2));
            }
        }
        int iO_0003 = O_0003(-1, map.containsKey("DE") ? (String) map.get("DE") : null);
        if (iO_0003 < 0 || iO_0003 > 4) {
            iO_0003 = -1;
        }
        o_0005.f918O_0010 = iO_0003;
        int iO_00032 = O_0003(-1, map.containsKey("SC") ? (String) map.get("SC") : null);
        if (iO_00032 < 0 || iO_00032 > 5) {
            iO_00032 = -1;
        }
        o_0005.f919O_0007 = iO_00032;
        o_0005.f922O_0013 = O_0009(map.containsKey("HEADERS") ? (String) map.get("HEADERS") : null);
        o_0005.f920O_0012 = O_0009(map.containsKey("JS") ? (String) map.get("JS") : null);
        o_0005.f921O_0014 = O_0009(map.containsKey("PY") ? (String) map.get("PY") : null);
        o_0005.f923O_0004 = O_0009(map.containsKey("PB") ? (String) map.get("PB") : null);
        o_0005.f924O_0011 = O_0009(map.containsKey("HOST") ? (String) map.get("HOST") : null);
        o_0005.f925O_0015 = O_0003(0, map.containsKey("PBO") ? (String) map.get("PBO") : null);
        o_0005.f926O_0016 = O_0003(-1, map.containsKey("IJKAD") ? (String) map.get("IJKAD") : null);
        o_0005.f927O_0017 = O_0003(-1, map.containsKey("EXOBM") ? (String) map.get("EXOBM") : null);
        o_0005.f928O_0022 = O_0003(-1, map.containsKey("MPVAD") ? (String) map.get("MPVAD") : null);
        o_0005.f929O_0018 = O_0003(0, map.containsKey("TSO") ? (String) map.get("TSO") : null);
    }

    public final void O_0001(ArrayList arrayList) {
        O_0006 o_0006 = new O_0006();
        o_0006.f909O_0001 = "我的收藏";
        O_0005 o_0005 = new O_0005();
        o_0005.f912O_0002 = "我的收藏";
        o_0005.f914O_0006 = arrayList;
        o_0005.f933O_0025 = o_0006;
        this.f881O_0002.add(o_0005);
        o_0006.f910O_0002 = this.f881O_0002;
        if (O_0018.O_0004().O_0020()) {
            return;
        }
        this.f880O_0001.add(0, o_0006);
    }

    public final ArrayList O_0006(int i) {
        if (i != -1) {
            ArrayList arrayList = this.f880O_0001;
            if (arrayList.size() > i) {
                return ((O_0006) arrayList.get(i)).f910O_0002;
            }
        }
        return new ArrayList();
    }

    public final ArrayList O_0005(int i, int i2) {
        if (i == -1 || i2 == -1) {
            return new ArrayList();
        }
        ArrayList arrayListO_0006 = O_0006(i);
        return arrayListO_0006.size() > i2 ? ((O_0005) arrayListO_0006.get(i2)).f914O_0006 : new ArrayList();
    }

    public final void O_0008(JsonArray jsonArray, int i) {
        if (i == 0) {
            JsonArray jsonArray2 = new JsonArray();
            this.f885O_0009 = jsonArray2;
            jsonArray2.addAll(jsonArray);
            return;
        }
        if (i == 1) {
            JsonArray jsonArray3 = new JsonArray();
            this.f886O_0008 = jsonArray3;
            jsonArray3.addAll(jsonArray);
            return;
        }
        if (i == 2) {
            JsonArray jsonArray4 = new JsonArray();
            this.f887O_0010 = jsonArray4;
            jsonArray4.addAll(jsonArray);
        } else if (i == 3) {
            JsonArray jsonArray5 = new JsonArray();
            this.f888O_0007 = jsonArray5;
            jsonArray5.addAll(jsonArray);
        } else {
            if (i != 4) {
                return;
            }
            JsonArray jsonArray6 = new JsonArray();
            this.f889O_0012 = jsonArray6;
            jsonArray6.addAll(jsonArray);
        }
    }

    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    public final void O_0010() {
        JsonArray jsonArray = new JsonArray();
        JsonArray jsonArray2 = this.f885O_0009;
        if (jsonArray2 != null) {
            jsonArray.addAll(jsonArray2);
        }
        JsonArray jsonArray3 = this.f888O_0007;
        if (jsonArray3 != null) {
            jsonArray.addAll(jsonArray3);
        }
        JsonArray jsonArray4 = this.f886O_0008;
        if (jsonArray4 != null) {
            jsonArray.addAll(jsonArray4);
        }
        JsonArray jsonArray5 = this.f889O_0012;
        if (jsonArray5 != null) {
            jsonArray.addAll(jsonArray5);
        }
        JsonArray jsonArray6 = this.f887O_0010;
        if (jsonArray6 != null) {
            jsonArray.addAll(jsonArray6);
        }
        synchronized (this) {
            try {
                this.f880O_0001.clear();
                this.f881O_0002.clear();
                this.f882O_0003.clear();
                this.f883O_0006.clear();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<JsonElement> it = jsonArray.iterator();
                boolean z = false;
                int i = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    O_0006 o_0006 = new O_0006();
                    int size = this.f880O_0001.size();
                    o_0006.f910O_0002 = new ArrayList();
                    String strTrim = ((JsonObject) next).get("largeGroup").getAsString().trim();
                    boolean asBoolean = ((JsonObject) next).get("isLocalData").getAsBoolean();
                    int i2 = 2;
                    o_0006.f909O_0001 = (asBoolean || O_0018.O_0004().O_0005() < 2) ? strTrim.split("_", 2)[z ? 1 : 0] : strTrim;
                    Iterator<JsonElement> it2 = ((JsonObject) next).get("group").getAsJsonArray().iterator();
                    var r4 = z;
                    while (it2.hasNext()) {
                        JsonElement next2 = it2.next();
                        int size2 = o_0006.f910O_0002.size();
                        O_0005 o_0005 = new O_0005();
                        o_0005.f914O_0006 = new ArrayList();
                        o_0005.f911O_0001 = size2;
                        o_0005.f932O_0020 = asBoolean;
                        o_0005.f933O_0025 = o_0006;
                        String[] strArrSplit = ((JsonObject) next2).get("groupName").getAsString().trim().split("_", i2);
                        o_0005.f912O_0002 = strArrSplit[(r4 ? 1 : 0)];
                        if (strArrSplit.length > 1) {
                            o_0005.f913O_0003 = strArrSplit[1];
                        } else {
                            o_0005.f913O_0003 = "";
                        }
                        o_0005.f930O_0021 = r4;
                        JsonElement jsonElement = ((JsonObject) next2).get("has_local_video_path");
                        JsonElement jsonElement2 = ((JsonObject) next2).get("has_tmp_channels");
                        Iterator<JsonElement> it3 = it;
                        Iterator<JsonElement> it4 = ((JsonObject) next2).get("groupChannels").getAsJsonArray().iterator();
                        while (it4.hasNext()) {
                            JsonElement next3 = it4.next();
                            Iterator<JsonElement> it5 = it4;
                            int size3 = o_0005.f914O_0006.size();
                            JsonObject jsonObject = (JsonObject) next3;
                            Iterator<JsonElement> it6 = it2;
                            O_0009 o_0009 = new O_0009();
                            JsonElement jsonElement3 = next2;
                            o_0009.f945O_0008 = 0;
                            o_0009.f946O_0010 = 0;
                            String strTrim2 = jsonObject.get("channelName").getAsString().trim();
                            o_0009.f942O_0006 = strTrim2;
                            o_0009.f940O_0002 = size3;
                            int i3 = i + 1;
                            o_0009.f941O_0003 = i3;
                            JsonElement jsonElement4 = jsonObject.get("m3uLogoUrl");
                            if (jsonElement4 != null && !jsonElement4.isJsonNull()) {
                                o_0009.f955O_0017 = jsonElement4.getAsString().trim();
                            }
                            JsonElement jsonElement5 = jsonObject.get("catchup_source");
                            if (jsonElement5 != null && !jsonElement5.isJsonNull()) {
                                o_0009.f952O_0011 = jsonElement5.getAsString().trim();
                            }
                            JsonElement jsonElement6 = jsonObject.get("catchup");
                            if (jsonElement6 != null && !jsonElement6.isJsonNull()) {
                                o_0009.f953O_0015 = jsonElement6.getAsString().trim();
                            }
                            o_0009.f939O_0001 = size;
                            o_0009.f954O_0016 = o_0005;
                            o_0009.f951O_0004 = (jsonElement == null || jsonElement.isJsonNull()) ? false : true;
                            StringBuilder sb = new StringBuilder();
                            sb.append("FAVOR/");
                            sb.append(asBoolean);
                            sb.append("-");
                            sb.append(strTrim);
                            sb.append("-");
                            int i4 = size;
                            sb.append(strArrSplit[0]);
                            sb.append("-");
                            sb.append(strTrim2);
                            String string = sb.toString();
                            O_0018 o_0018O_0004 = O_0018.O_0004();
                            Boolean bool = Boolean.FALSE;
                            o_0018O_0004.getClass();
                            o_0009.f947O_0007 = ((Boolean) Hawk.get(string, bool)).booleanValue();
                            ArrayList arrayListO_0002 = p_0056.O_0001.O_0002(jsonObject);
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it7 = arrayListO_0002.iterator();
                            int i5 = 1;
                            while (it7.hasNext()) {
                                Iterator it8 = it7;
                                JsonElement jsonElement7 = jsonElement;
                                String[] strArrSplit2 = ((String) it7.next()).split("\\$", 2);
                                arrayList4.add(strArrSplit2[0]);
                                if (strArrSplit2.length > 1) {
                                    arrayList3.add(strArrSplit2[1]);
                                } else {
                                    arrayList3.add("源" + i5);
                                }
                                i5++;
                                it7 = it8;
                                jsonElement = jsonElement7;
                            }
                            JsonElement jsonElement8 = jsonElement;
                            o_0009.f943O_0005 = arrayList3;
                            o_0009.f944O_0009 = arrayList4;
                            o_0009.f946O_0010 = arrayList4.size();
                            o_0005.f914O_0006.add(o_0009);
                            if (o_0009.f947O_0007) {
                                arrayList.add(o_0009);
                            }
                            if (jsonElement2 != null && !jsonElement2.isJsonNull()) {
                                arrayList2.add(o_0009);
                            }
                            it4 = it5;
                            it2 = it6;
                            next2 = jsonElement3;
                            i = i3;
                            size = i4;
                            jsonElement = jsonElement8;
                        }
                        Iterator<JsonElement> it9 = it2;
                        int i6 = size;
                        JsonElement jsonElement9 = next2;
                        String str = "GROUP_ID/" + asBoolean + "-" + strTrim + "-" + strArrSplit[0];
                        o_0005.f931O_0019 = str;
                        O_0018 o_0018O_00042 = O_0018.O_0004();
                        Boolean bool2 = Boolean.FALSE;
                        o_0018O_00042.getClass();
                        boolean zBooleanValue = ((Boolean) Hawk.get(str, bool2)).booleanValue();
                        o_0005.f915O_0005 = zBooleanValue;
                        if (!zBooleanValue && !o_0005.f914O_0006.isEmpty()) {
                            o_0006.f910O_0002.add(o_0005);
                        }
                        String strTrim3 = "";
                        String str2 = "GROUP_CONFIG/" + asBoolean + "-" + strTrim + "-" + strArrSplit[0];
                        O_0018.O_0004().getClass();
                        String str3 = (String) Hawk.get(str2, null);
                        if (str3 == null) {
                            JsonElement jsonElement10 = ((JsonObject) jsonElement9).get("groupConfigs");
                            if (jsonElement10 != null && !jsonElement10.isJsonNull()) {
                                strTrim3 = jsonElement10.getAsString().trim();
                            }
                            o_0005.f917O_0008 = strTrim3;
                            str3 = strTrim3;
                        }
                        o_0005.f916O_0009 = str3;
                        O_0007(o_0005, str3.split("#"));
                        if (!o_0005.f914O_0006.isEmpty()) {
                            this.f882O_0003.add(o_0005);
                        }
                        it = it3;
                        it2 = it9;
                        size = i6;
                        r4 = false;
                        i2 = 2;
                    }
                    Iterator<JsonElement> it10 = it;
                    if (!o_0006.f910O_0002.isEmpty()) {
                        this.f880O_0001.add(o_0006);
                    }
                    it = it10;
                    z = false;
                }
                O_0006 o_00062 = new O_0006();
                o_00062.f909O_0001 = "推送频道";
                O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new O_0005();
                o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f912O_0002 = "精彩视频";
                o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f914O_0006 = arrayList2;
                o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f933O_0025 = o_00062;
                this.f883O_0006.add(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                O_0001(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
