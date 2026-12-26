package p_0023;

import com.google.gson.JsonObject;
import java.util.HashMap;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static JsonObject f1376O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final HashMap f1377O_0002 = new HashMap();

    public static String[] O_0001(String str, HashMap map) {
        try {
            JsonObject jsonObject = (JsonObject) map.get(str);
            if (jsonObject == null) {
                return null;
            }
            String asString = (!jsonObject.has("logo") || jsonObject.get("logo").isJsonNull()) ? "" : jsonObject.get("logo").getAsString();
            if ("".equals(asString)) {
                asString = O_0001.f1331O_0008 + ServiceReference.DELIMITER + str + ".png";
            } else if (!asString.startsWith("http")) {
                asString = O_0001.f1331O_0008 + ServiceReference.DELIMITER + asString + ".png";
            }
            return new String[]{asString, jsonObject.get("epgid").getAsString()};
        } catch (Exception unused) {
            return new String[]{"", ""};
        }
    }

    public static String[] O_0002(String str) {
        String lowerCase = str.toLowerCase();
        try {
            HashMap map = O_0016.f1430O_0003;
            if (map.containsKey(lowerCase)) {
                return O_0001(lowerCase, map);
            }
            HashMap map2 = f1377O_0002;
            if (map2.containsKey(lowerCase)) {
                return O_0001(lowerCase, map2);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
