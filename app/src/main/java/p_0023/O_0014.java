package p_0023;

import android.content.Context;
import com.quickjs.JSFunction;
import com.quickjs.JSObject;
import com.quickjs.QuickJS;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static O_0014 f1388O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final HashMap f1389O_0003 = new HashMap();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static JSONObject f1390O_0006;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Context f1391O_0001;

    public static void O_0002(O_0012 o_0012) {
        o_0012.O_0005("ku9", new JSObject(o_0012).O_0005(p_0074.O_0008.REQUEST, new JSFunction(o_0012, O_0011.f1413O_0021)).O_0005("get", new JSFunction(o_0012, O_0011.f1394O_0001)).O_0005("post", new JSFunction(o_0012, O_0011.f1395O_0002)).O_0005("md5", new JSFunction(o_0012, O_0011.f1396O_0003)).O_0005("setCache", new JSFunction(o_0012, O_0011.f1397O_0006)).O_0005("getCache", new JSFunction(o_0012, O_0011.f1398O_0005)).O_0005("getQuery", new JSFunction(o_0012, O_0011.f1399O_0009)).O_0005("encodeBase64", new JSFunction(o_0012, O_0011.f1400O_0008)).O_0005("decodeBase64", new JSFunction(o_0012, O_0011.f1401O_0010)).O_0005("isBase64", new JSFunction(o_0012, O_0011.f1402O_0007)).O_0005("sha1", new JSFunction(o_0012, O_0011.f1403O_0012)).O_0005("opensslEncrypt", new JSFunction(o_0012, O_0011.f1406O_0004)).O_0005("opensslDecrypt", new JSFunction(o_0012, O_0011.f1407O_0011)).O_0005("isJsonObject", new JSFunction(o_0012, O_0011.f1410O_0017)).O_0005("isJsonArray", new JSFunction(o_0012, O_0011.f1411O_0022)).O_0005("getHeaders", new JSFunction(o_0012, O_0011.f1412O_0018)).O_0005("uri", new JSFunction(o_0012, O_0011.f1415O_0020)).O_0005("toTimestamp", new JSFunction(o_0012, O_0011.f1416O_0025)).O_0005("toDate", new JSFunction(o_0012, O_0011.f1417O_0031)).O_0005("formatDateTime", new JSFunction(o_0012, O_0011.O_0040)).O_0005("sniff", new JSFunction(o_0012, O_0011.f1414O_0019)).O_0005("sha256", new JSFunction(o_0012, O_0011.f1404O_0014)).O_0005("sha512", new JSFunction(o_0012, O_0011.f1405O_0013)).O_0005("rc4Decrypt", new JSFunction(o_0012, O_0011.f1408O_0015)).O_0005("rc4Encrypt", new JSFunction(o_0012, O_0011.f1409O_0016)).O_0005("websocket", new JSFunction(o_0012, O_0011.f1420O_0030)).O_0005("encrypt3DES", new JSFunction(o_0012, O_0011.f1421O_0038)).O_0005("decrypt3DES", new JSFunction(o_0012, O_0011.f1422O_0041)));
    }

    public final String O_0001(String str, String str2, boolean z) throws Throwable {
        QuickJS quickJSO_0001;
        ArrayList arrayList = new ArrayList();
        O_0012 o_0012 = null;
        try {
            quickJSO_0001 = QuickJS.O_0001();
            try {
                O_0012 o_00122 = new O_0012(this, quickJSO_0001);
                try {
                    O_0002(o_00122);
                    o_00122.O_0007(new O_0007(arrayList));
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    String str3 = O_0001.f1326O_0002;
                    sb.append(".js");
                    Object objO_0004 = o_00122.O_0004(com.quickjs.O_0021.UNKNOWN, str, sb.toString());
                    String string = objO_0004.getClass() == JSObject.class ? ((JSObject) objO_0004).O_0008().toString() : (String) objO_0004;
                    o_00122.close();
                    quickJSO_0001.close();
                    if (!z) {
                        return string;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb3.append((CharSequence) it.next());
                            if (!it.hasNext()) {
                                break;
                            }
                            sb3.append((CharSequence) "\n");
                        }
                    }
                    sb2.append(sb3.toString());
                    sb2.append("\n");
                    sb2.append(string);
                    return sb2.toString();
                } catch (Throwable th) {
                    th = th;
                    o_0012 = o_00122;
                    if (o_0012 != null) {
                        o_0012.close();
                    }
                    if (quickJSO_0001 != null) {
                        quickJSO_0001.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            quickJSO_0001 = null;
        }
    }
}
