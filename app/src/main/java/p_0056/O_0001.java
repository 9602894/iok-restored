package p_0056;

import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int f1595O_0001 = 0;

    static {
        Pattern.compile("http((?!http).){20,}?\\.(m3u8|mp4|flv|avi|mkv|rm|wmv|mpg)\\?.*|http((?!http).){20,}\\.(m3u8|mp4|flv|avi|mkv|rm|wmv|mpg)|http((?!http).)*?video/tos*|http((?!http).){20,}?/m3u8\\?pt=m3u8.*|http((?!http).)*?default\\.ixigua\\.com/.*|http((?!http).)*?dycdn-tos\\.pstatp[^\\?]*|http.*?/player/m3u8play\\.php\\?url=.*|http.*?/player/.*?[pP]lay\\.php\\?url=.*|http.*?/playlist/m3u8/\\?vid=.*|http.*?\\.php\\?type=m3u8&.*|http.*?/download.aspx\\?.*|http.*?/api/up_api.php\\?.*|https.*?\\.66yk\\.cn.*|http((?!http).)*?netease\\.com/file/.*");
    }

    public static String O_0001(ContextWrapper contextWrapper) {
        try {
            return contextWrapper.getResources().getString(contextWrapper.getPackageManager().getPackageInfo(contextWrapper.getPackageName(), 0).applicationInfo.labelRes);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList O_0002(JsonObject jsonObject) {
        ArrayList arrayList = new ArrayList();
        try {
            if (jsonObject.has("channelUrls")) {
                if (jsonObject.get("channelUrls").isJsonObject()) {
                    arrayList.add(jsonObject.get("channelUrls").getAsString());
                } else {
                    Iterator<JsonElement> it = jsonObject.getAsJsonArray("channelUrls").iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getAsString());
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}
