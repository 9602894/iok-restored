package p_0023;

import android.content.Context;
import android.net.Uri;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0075;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final HashMap f1424O_0006 = new HashMap();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1425O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f1426O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1427O_0003 = false;

    public O_0015(LivePlayActivity livePlayActivity) {
        this.f1425O_0001 = livePlayActivity;
        Context applicationContext = livePlayActivity.getApplicationContext();
        if (O_0014.f1388O_0002 == null) {
            synchronized (O_0014.class) {
                try {
                    if (O_0014.f1388O_0002 == null) {
                        O_0014 o_0014 = new O_0014();
                        o_0014.f1391O_0001 = applicationContext;
                        if (O_0014.f1390O_0006 == null) {
                            p_0047.O_0001.O_0014(new p_0033.O_0014(17));
                        }
                        O_0014.f1388O_0002 = o_0014;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        O_0017.O_0002(applicationContext);
    }

    public static String O_0001(String str, String str2) {
        Uri uri = Uri.parse(str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add("'url' : '" + str2 + "'");
        for (String str3 : uri.getQueryParameterNames()) {
            arrayList.add("'" + str3 + "' : '" + uri.getQueryParameter(str3) + "'");
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) ",");
            }
        }
        return str + "\nmain({" + sb.toString() + "});";
    }

    public static String O_0002(String str, String str2) {
        try {
            O_0018.O_0004().getClass();
            if (!((Boolean) Hawk.get("远程调试", Boolean.FALSE)).booleanValue()) {
                return "远程调试未开启";
            }
            if (str2 != null) {
                try { return O_0014.f1388O_0002.O_0001(O_0001(str2, str), "main", true); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            String str3 = str.split("/ku9/js/|ku9/py/")[1];
            int iIndexOf = str3.indexOf(".");
            String strSubstring = iIndexOf != -1 ? str3.substring(0, iIndexOf) : null;
            if (str.contains("/ku9/js/")) {
                File file = new File(O_0001.f1329O_0005 + ServiceReference.DELIMITER + strSubstring + ".js");
                if (!file.exists() || !file.isFile()) {
                    return "未找到该js文件";
                }
            }
            try { return O_0014.f1388O_0002.O_0001(O_0001(p_0047.O_0001.O_0016("file:///" + O_0001.f1329O_0005 + ServiceReference.DELIMITER + strSubstring + ".js", null), str), strSubstring, true); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } catch (Exception e) {
            return String.format("脚本文件运行出错:\n" + e.getMessage(), new Object[0]);
        }
    }

    public final String O_0003(String str) {
        String strO_0016;
        try {
            if (((Boolean) Hawk.get("脚本缓存", Boolean.valueOf(O_0018.O_0004().f1477O_0083))).booleanValue()) {
                HashMap map = f1424O_0006;
                if (map.containsKey(this.f1426O_0002)) {
                    strO_0016 = (String) map.get(this.f1426O_0002);
                } else {
                    String strO00000OOoOOO00O00o0ooooooooO000ooooO0001 = p_0047.O_0001.O_0016(this.f1426O_0002, null);
                    map.put(this.f1426O_0002, strO00000OOoOOO00O00o0ooooooooO000ooooO0001);
                    strO_0016 = strO00000OOoOOO00O00o0ooooooooO000ooooO0001;
                }
            } else {
                strO_0016 = p_0047.O_0001.O_0016(this.f1426O_0002, null);
            }
            try { return O_0014.f1388O_0002.O_0001(O_0001(strO_0016, str), O_0075.O_0009("JsName"), false); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        } catch (Exception e) {
            p_0008.O_0001.O_0026(e, new StringBuilder("JS脚本文件运行出错: "), 1);
            return null;
        }
    }
}
