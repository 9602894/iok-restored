package p_0134;

import p_0023.O_0007;
import android.webkit.JavascriptInterface;
import com.quickjs.JSArray;
import com.quickjs.JSObject;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1639O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final HashMap f1640O_0002 = new HashMap();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public ArrayList f1385O_0003;

    @JavascriptInterface
    public void clear() {
        log("This 'console.clear' function is not supported");
    }

    @JavascriptInterface
    public final int count() {
        return this.f1639O_0001;
    }

    @JavascriptInterface
    public final void error(String str) {
        this.f1639O_0001++;
        this.f1385O_0003.add(str);
    }

    @JavascriptInterface
    public void group(String str) {
        log("This 'console.group' function is not supported");
    }

    @JavascriptInterface
    public void groupCollapsed(String str) {
        log("This 'console.groupCollapsed' function is not supported");
    }

    @JavascriptInterface
    public void groupEnd(String str) {
        log("This 'console.groupEnd' function is not supported");
    }

    @JavascriptInterface
    public final void info(String str) {
        this.f1639O_0001++;
        this.f1385O_0003.add(str);
    }

    @JavascriptInterface
    public final void log(String str) {
        this.f1639O_0001++;
        this.f1385O_0003.add(str);
    }

    @JavascriptInterface
    public final void table(JSObject jSObject) {
        if (jSObject instanceof JSArray) {
            log(((JSArray) jSObject).O_0016().toString());
        } else if (jSObject != null) {
            log(jSObject.O_0008().toString());
        }
    }

    @JavascriptInterface
    public final void time(String str) {
        HashMap map = this.f1640O_0002;
        if (!map.containsKey(str)) {
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        warn("Timer '" + str + "' already exists");
    }

    @JavascriptInterface
    public final void timeEnd(String str) {
        HashMap map = this.f1640O_0002;
        Long l = (Long) map.get(str);
        if (l != null) {
            log(str + ": " + (System.currentTimeMillis() - l.longValue()) + " ms");
        }
        map.remove(str);
    }

    @JavascriptInterface
    public void trace() {
        log("This 'console.trace' function is not supported");
    }

    @JavascriptInterface
    public final void warn(String str) {
        this.f1639O_0001++;
        this.f1385O_0003.add(str);
    }
}
