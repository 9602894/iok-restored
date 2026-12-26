package p_0023;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.quickjs.JSArray;
import com.quickjs.JSObject;
import com.quickjs.QuickJS;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 extends com.quickjs.O_0017 {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final HashMap f1386O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final /* synthetic */ O_0014 f1387O_0010;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0012(O_0014 o_0014, QuickJS quickJS) {
        super(quickJS, quickJS.f3869O_0003.f3849O_0002._createContext(quickJS.f3868O_0002));
        this.f1387O_0010 = o_0014;
        this.f1386O_0008 = new HashMap();
        O_0003(new com.quickjs.O_0019() { // from class: com.quickjs.O_0001
            /* JADX WARN: Code duplicated, block: B:9:0x003e  */
            @Override // com.quickjs.O_0019
            public final Object O_0001(JSObject jSObject, JSArray jSArray) {
                String str;
                p_0023.O_0012 o_0012 = O_0012.this;
                o_0012.getClass();
                if (jSObject.isUndefined()) {
                    str = null;
                } else {
                    JSObject jSObject2 = (JSObject) jSObject.O_0001(com.quickjs.O_0021.JS_OBJECT, "module");
                    if (jSObject2.isUndefined()) {
                        str = null;
                    } else {
                        jSObject2.getContext().O_0014();
                        if (jSObject2.getContext().f3855O_0001.f3869O_0003._contains(jSObject2.getContextPtr(), jSObject2, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME)) {
                            str = (String) jSObject2.O_0001(com.quickjs.O_0021.STRING, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME);
                        } else {
                            str = null;
                        }
                    }
                }
                String strO_0004 = jSArray.O_0004(0);
                String strO_0011 = p_0023.O_0012.O_0011(str, strO_0004);
                HashMap map = o_0012.f1386O_0008;
                JSObject jSObject3 = (JSObject) map.get(strO_0004);
                if (jSObject3 == null) {
                    String strO_0015 = o_0012.O_0015(strO_0011);
                    if (strO_0015 == null) {
                        throw new RuntimeException("'moduleName' script is null");
                    }
                    String strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = p_0023.O_0012.O_0011(null, strO_0011);
                    jSObject3 = (JSObject) o_0012.O_0004(com.quickjs.O_0021.UNKNOWN, "(function () {var module = { exports: {}, children: [] }; #CODE ; return module;})();".replace("#CODE", strO_0015), strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1);
                    jSObject3.O_0009(strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1, TtmlNode.ATTR_ID);
                    jSObject3.O_0009(strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME);
                    if (strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1 != null) {
                        map.put(strO00000O00oOOo000000OOOo00OOOo0OooOO00OO1, jSObject3);
                    }
                }
                return jSObject3.O_0001(com.quickjs.O_0021.UNKNOWN, "exports");
            }
        }, "require");
    }

    public static String O_0011(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            str2 = str2.replace("//", ServiceReference.DELIMITER);
            if (str2.startsWith("./")) {
                str2 = str2.substring(2);
            }
            if (str2.charAt(0) == '/') {
                return str2;
            }
            if (str != null && str.length() != 0) {
                String strReplace = str.replace("//", ServiceReference.DELIMITER);
                if (strReplace.startsWith("./")) {
                    strReplace = strReplace.substring(2);
                }
                if (strReplace.equals(ServiceReference.DELIMITER)) {
                    return ServiceReference.DELIMITER.concat(str2);
                }
                if (strReplace.endsWith(ServiceReference.DELIMITER)) {
                    return strReplace.concat(str2);
                }
                String[] strArrSplit = strReplace.split(ServiceReference.DELIMITER);
                String[] strArrSplit2 = str2.split(ServiceReference.DELIMITER);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Collections.addAll(arrayList, strArrSplit);
                Collections.addAll(arrayList2, strArrSplit2);
                while (!arrayList2.isEmpty() && ((String) arrayList2.get(0)).equals("..")) {
                    arrayList2.remove(0);
                    arrayList.remove(arrayList.size() - 1);
                }
                if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
                StringBuilder sb = new StringBuilder();
                if (strReplace.startsWith(ServiceReference.DELIMITER)) {
                    sb.append(ServiceReference.DELIMITER);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append(ServiceReference.DELIMITER);
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    sb.append((String) it2.next());
                    sb.append(ServiceReference.DELIMITER);
                }
                sb.deleteCharAt(sb.length() - 1);
                return sb.toString();
            }
        }
        return str2;
    }

    public final String O_0015(String str) {
        HashMap map = O_0014.f1389O_0003;
        if (map.containsKey(str)) {
            return (String) map.get(str);
        }
        String strO_0004 = p_0047.O_0001.O_0004(this.f1387O_0010.f1391O_0001, "js/" + str + ".js");
        map.put(str, strO_0004);
        return strO_0004;
    }

    @Override // com.quickjs.O_0017, com.quickjs.JSValue, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1386O_0008.clear();
        super.close();
    }
}
