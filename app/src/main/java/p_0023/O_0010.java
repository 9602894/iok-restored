package p_0023;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.google.gson.JsonArray;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final HashMap f1383O_0001 = new HashMap();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static ArrayList f1384O_0002 = new ArrayList();

    public static void O_0001(AddressItem addressItem, boolean z, LivePlayActivity livePlayActivity, JsonArray jsonArray) {
        String strO_0005 = O_0005(addressItem);
        if (TextUtils.isEmpty(strO_0005) || strO_0005.trim().startsWith("<?xml")) {
            O_0011.O_0016(1, addressItem.getLiveUrlName() + " 获取数据为空");
            File file = new File(O_0001.f1328O_0006, addressItem.getItemId() + ".txt");
            if (file.exists() && !file.isDirectory()) {
                try {
                    strO_0005 = p_0075.O_0001.O_0001(new FileInputStream(file));
                } catch (Exception unused) {
                    strO_0005 = "";
                }
            }
        }
        if (TextUtils.isEmpty(strO_0005)) {
            return;
        }
        livePlayActivity.getClass();
        String itemId = addressItem.getItemId();
        String str = O_0001.f1328O_0006;
        String strO_0012 = p_0008.O_0001.O_0012(itemId, ".txt");
        StringBuilder sbO_0020 = p_0008.O_0001.O_0020(str);
        sbO_0020.append(File.separator);
        sbO_0020.append(strO_0012);
        p_0047.O_0001.O_0009(strO_0005, sbO_0020.toString());
        if (z) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        O_0050.O_0005(linkedHashMap, strO_0005, addressItem.getLiveUrlName(), false);
        jsonArray.addAll(O_0050.O_0006(linkedHashMap));
    }

    public static void O_0002(JSONArray jSONArray, ArrayList arrayList) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("url", null);
                String strOptString2 = jSONObject.optString("name", null);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    AddressItem addressItem = new AddressItem();
                    addressItem.setLiveUrl(strOptString);
                    addressItem.setLiveUrlName(strOptString2);
                    addressItem.setSelected(false);
                    addressItem.setItemId(O_0011.O_0006(strOptString2 + "_" + strOptString, "MD5"));
                    arrayList.add(addressItem);
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    public static void O_0003(JSONArray jSONArray, ArrayList arrayList) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String strOptString = jSONArray.getJSONObject(i).optString("sourceUrl", null);
                if (!TextUtils.isEmpty(strOptString)) {
                    String strO_0016 = p_0047.O_0001.O_0016(strOptString, null);
                    if (!(TextUtils.isEmpty(strO_0016) || strO_0016.trim().startsWith("<?xml"))) {
                        try {
                            JSONObject jSONObject = new JSONObject(strO_0016);
                            if (jSONObject.has("urls")) {
                                O_0006(jSONObject.getJSONArray("urls"), arrayList);
                            } else if (jSONObject.has("lives")) {
                                O_0002(jSONObject.getJSONArray("lives"), arrayList);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (JSONException unused2) {
                return;
            }
        }
    }

    public static void O_0006(JSONArray jSONArray, ArrayList arrayList) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String strOptString = jSONArray.getJSONObject(i).optString("url", null);
                if (!TextUtils.isEmpty(strOptString)) {
                    String strO_0016 = p_0047.O_0001.O_0016(strOptString, null);
                    if (!(TextUtils.isEmpty(strO_0016) || strO_0016.trim().startsWith("<?xml"))) {
                        try {
                            JSONObject jSONObject = new JSONObject(strO_0016);
                            if (jSONObject.has("lives")) {
                                O_0002(jSONObject.getJSONArray("lives"), arrayList);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (JSONException unused2) {
                return;
            }
        }
    }

    public static String O_0005(AddressItem addressItem) {
        try {
            String str = new String(Base64.decode(Uri.parse("http://127.0.0.1:" + p_0042.O_0005.f1062O_0017 + "/proxy?do=live&type=txt&ext=" + Base64.encodeToString(addressItem.getRequestUrl().getBytes(Charset.forName("UTF-8")), 10)).getQueryParameter("ext"), 10), Charset.forName("UTF-8"));
            if (str.isEmpty()) {
                return null;
            }
            String strO_0001 = p_0047.O_0001.O_0001(addressItem, str);
            if (strO_0001 == null || TextUtils.isEmpty(strO_0001) || strO_0001.contains("<!DOCTYPE html>") || strO_0001.trim().startsWith("<html>")) {
                strO_0001 = p_0047.O_0001.O_0019(addressItem.getRequestUrl(), addressItem.getHeaders(), addressItem.isB64decode(), addressItem.getFormat());
            }
            if (TextUtils.isEmpty(strO_0001) || strO_0001.contains("<!DOCTYPE html>") || strO_0001.trim().startsWith("<html>")) {
                return null;
            }
            return strO_0001;
        } catch (Exception e) {
            p_0008.O_0001.O_0026(e, new StringBuilder("网络数据请求出错"), 1);
            return null;
        }
    }

    public static void O_0009(AddressItem addressItem) {
        if (TextUtils.isEmpty(O_0005(addressItem))) {
            O_0011.O_0016(1, addressItem.getLiveUrlName() + " XML数据获取为空");
        }
    }
}
