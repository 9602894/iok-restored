package p_0023;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static O_0009 f1378O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final HashMap f1379O_0002 = new HashMap();

    public static void O_0001(ArrayList arrayList, Date date) throws Throwable {
        if (arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new p_0042.O_0006(2));
        p_0033.O_0003 o_0003 = (p_0033.O_0003) arrayList.get(0);
        p_0033.O_0003 o_00032 = (p_0033.O_0003) arrayList.get(arrayList.size() - 1);
        if (!o_0003.f898O_0006.equals("00:00")) {
            arrayList.add(0, new p_0033.O_0003(date, "精彩节目", "00:00", o_0003.f898O_0006, "暂无描述信息"));
        }
        if (o_00032.f899O_0005.equals("00:00")) {
            o_00032.O_0001(date, o_00032.f898O_0006, "23:59");
        }
        if (o_00032.f902O_0010 > o_00032.f903O_0007) {
            o_00032.O_0001(date, o_00032.f898O_0006, "23:59");
        }
        if (o_00032.f899O_0005.equals("23:59")) {
            return;
        }
        arrayList.add(new p_0033.O_0003(date, "精彩节目", o_00032.f899O_0005, "23:59", "暂无描述信息"));
    }

    public static O_0009 O_0002() {
        if (f1378O_0001 == null) {
            synchronized (O_0009.class) {
                try {
                    if (f1378O_0001 == null) {
                        f1378O_0001 = new O_0009();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1378O_0001;
    }

    public static String O_0003(ArrayList arrayList, String str, Date date, String str2) {
        String string;
        if (!str.contains("epg_data")) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str.trim());
            if (jSONObject.has("icon")) {
                string = jSONObject.getString("icon");
                try {
                    O_0050.f1579O_0007.put(str2.toLowerCase(), string);
                } catch (Exception unused) {
                    return string;
                }
            } else {
                string = null;
            }
            if (!jSONObject.has("epg_data")) {
                return "";
            }
            JSONArray jSONArray = jSONObject.getJSONArray("epg_data");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String strOptString = jSONObject2.optString("title", null);
                String strOptString2 = jSONObject2.optString(TtmlNode.START, null);
                String strOptString3 = jSONObject2.optString(TtmlNode.END, null);
                String strOptString4 = jSONObject2.optString("desc", null);
                if (TextUtils.isEmpty(strOptString4)) {
                    strOptString4 = "暂无描述信息";
                }
                String str3 = strOptString4;
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    arrayList.add(new p_0033.O_0003(date, strOptString, strOptString2, strOptString3, str3));
                }
            }
            try { O_0001(arrayList, date); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            return string;
        } catch (JSONException unused2) {
            return null;
        }
    }
}
