package p_0023;

import android.content.Context;
import com.chaquo.python.PyObject;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;
import com.chaquo.python.internal.Common;

/* JADX INFO: loaded from: classes.dex */
public final class O_0017 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static O_0017 f1431O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Context f1432O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public p_0050.O_0001 f1433O_0002;

    public static void O_0002(Context context) {
        if (f1431O_0003 == null) {
            synchronized (O_0014.class) {
                try {
                    if (f1431O_0003 == null) {
                        O_0017 o_0017 = new O_0017();
                        o_0017.f1432O_0001 = context;
                        f1431O_0003 = o_0017;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final String O_0001(String str, String str2) {
        if (this.f1433O_0002 == null) {
            if (!Python.isStarted()) {
                Python.start(new AndroidPlatform(this.f1432O_0001));
            }
            this.f1433O_0002 = new p_0050.O_0001(Python.getInstance().getModule(Common.ASSET_APP).callAttr("App", O_0001.f1330O_0009), 10);
        }
        return ((PyObject) this.f1433O_0002.f841O_0002).callAttr("parse", str, str2).toString();
    }
}
