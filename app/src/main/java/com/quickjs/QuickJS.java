package com.quickjs;

import androidx.annotation.Keep;
import java.io.Closeable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QuickJS implements Closeable {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final Map f3866O_0006 = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f3867O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final long f3868O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0015 f3869O_0003 = new O_0015(this);

    static {
        System.loadLibrary("quickjs");
        System.loadLibrary("quickjs-android");
    }

    public QuickJS(long j) {
        this.f3868O_0002 = j;
    }

    public static QuickJS O_0001() {
        return new QuickJS(QuickJSNativeImpl._createRuntime());
    }

    @Keep
    public static Object callJavaCallback(long j, int i, JSValue jSValue, JSArray jSArray, boolean z) {
        O_0017 o_0017 = (O_0017) f3866O_0006.get(Long.valueOf(j));
        if (o_0017 == null) {
            return null;
        }
        O_0025 o_0025 = (O_0025) o_0017.f3860O_0009.get(Integer.valueOf(i));
        if (o_0025 == null) {
            return null;
        }
        JSObject jSObject = jSValue instanceof JSObject ? (JSObject) jSValue : null;
        if (!z) {
            return o_0025.f3865O_0002.O_0001(jSObject, jSArray);
        }
        o_0025.f3864O_0001.O_0002(jSArray);
        return null;
    }

    @Keep
    public static String convertModuleName(long j, String str, String str2) {
        O_0017 o_0017 = (O_0017) f3866O_0006.get(Long.valueOf(j));
        if (o_0017 == null || !(o_0017 instanceof p_0023.O_0012)) {
            return null;
        }
        return p_0023.O_0012.O_0011(str, str2);
    }

    @Keep
    public static JSValue createJSValue(long j, int i, long j2, int i2, double d, long j3) {
        O_0017 o_0017 = (O_0017) f3866O_0006.get(Long.valueOf(j));
        if (i == 5) {
            return new JSArray(o_0017, j2, i2, d, j3);
        }
        if (i == 6) {
            return new JSObject(o_0017, j2, i2, d, j3);
        }
        if (i == 7) {
            return new JSFunction(o_0017, j2, i2, d, j3);
        }
        if (i != 99) {
            return new JSValue(o_0017, j2, i2, d, j3);
        }
        O_0018 o_0018 = new O_0018(o_0017, j2, i2, d, j3);
        o_0018.released = true;
        return o_0018;
    }

    @Keep
    public static String getModuleScript(long j, String str) {
        O_0017 o_0017 = (O_0017) f3866O_0006.get(Long.valueOf(j));
        if (o_0017 != null && (o_0017 instanceof p_0023.O_0012)) {
            return ((p_0023.O_0012) o_0017).O_0015(str);
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3869O_0003.O_0002(false, new O_0016(this, 1));
    }
}
