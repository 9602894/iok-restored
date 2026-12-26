package p_0023;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0016 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final HashMap f1428O_0001 = new HashMap();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final HashMap f1429O_0002 = new HashMap();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final HashMap f1430O_0003 = new HashMap();

    public static void O_0001(File file) {
        HashMap map = f1429O_0002;
        map.clear();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            int iLastIndexOf = name.lastIndexOf(".");
            if (iLastIndexOf > 0) {
                name = name.substring(0, iLastIndexOf);
            }
            if (!map.containsKey(name.toLowerCase())) {
                map.put(name.toLowerCase(), file2.getAbsolutePath());
            }
        }
    }

    public static void O_0002(File file, String str) {
        try {
            String str2 = str + "/epg_data.json";
            File file2 = new File(str2);
            if (file2.exists() || file2.isDirectory()) {
                String strO_0002 = p_0075.O_0001.O_0002(str2);
                if (strO_0002.isEmpty()) {
                    return;
                }
                HashMap map = f1428O_0001;
                map.clear();
                for (JsonElement jsonElement : ((JsonObject) new Gson().fromJson(strO_0002, (Type) JsonObject.class)).get("epgs").getAsJsonArray()) {
                    if (!jsonElement.isJsonObject()) {
                        O_0011.O_0016(1, "本地epg_date.json格式错误");
                        return;
                    }
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    String str3 = "";
                    String asString = (!asJsonObject.has("logo") || asJsonObject.get("logo").isJsonNull()) ? "" : asJsonObject.get("logo").getAsString();
                    if (!"".equals(asString)) {
                        str3 = asString.trim().startsWith("http") ? asString : file + ServiceReference.DELIMITER + asString.trim() + ".png";
                    }
                    for (String str4 : asJsonObject.get("name").getAsString().trim().split(",")) {
                        map.put(str4.toLowerCase(), str3);
                        f1430O_0003.put(str4.toLowerCase(), asJsonObject);
                    }
                }
            }
        } catch (JsonSyntaxException e) {
            O_0011.O_0016(1, "本地epg_date.json格式错误" + e.getMessage());
        }
    }
}
