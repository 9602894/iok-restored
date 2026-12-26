package com.quickjs;

import android.webkit.JavascriptInterface;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0017 extends JSObject implements Closeable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final QuickJS f3855O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final long f3856O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Set f3857O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Map f3858O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final List f3859O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final Map f3860O_0009;

    public O_0017(QuickJS quickJS, long j) {
        super((O_0017) null, quickJS.f3869O_0003._getGlobalObject(j));
        this.f3857O_0003 = Collections.synchronizedSet(new HashSet());
        this.f3858O_0006 = Collections.synchronizedMap(new WeakHashMap());
        this.f3859O_0005 = Collections.synchronizedList(new LinkedList());
        this.f3860O_0009 = Collections.synchronizedMap(new HashMap());
        this.f3855O_0001 = quickJS;
        this.f3856O_0002 = j;
        this.context = this;
        QuickJS.f3866O_0006.put(Long.valueOf(j), this);
    }

    public static void O_0010(O_0017 o_0017) {
        if (o_0017.released) {
            return;
        }
        Iterator it = o_0017.f3857O_0003.iterator();
        while (it.hasNext()) {
            ((p_0134.O_0001) it.next()).getClass();
        }
        o_0017.f3857O_0003.clear();
        o_0017.f3860O_0009.clear();
        for (JSValue jSValue : (JSValue[]) o_0017.f3858O_0006.values().toArray(new JSValue[0])) {
            if (jSValue != null) {
                jSValue.close();
            }
        }
        o_0017.O_0012();
        o_0017.closeDirect();
        o_0017.f3855O_0001.f3869O_0003._releaseContext(o_0017.f3856O_0002);
        QuickJS.f3866O_0006.remove(Long.valueOf(o_0017.f3856O_0002));
    }

    public final void O_0007(p_0023.O_0007 o_0007) {
        O_0014();
        Set set = this.f3857O_0003;
        if (set.contains(o_0007)) {
            return;
        }
        O_0017 o_0017 = this.context;
        o_0017.context.O_0014();
        JSObject jSObject = new JSObject(o_0017.context);
        for (Method method : o_0007.getClass().getMethods()) {
            if (method.getAnnotation(JavascriptInterface.class) != null) {
                String name = method.getName();
                if (method.getReturnType().equals(Void.TYPE)) {
                    jSObject.O_0006(new O_0022(method, o_0007), name);
                } else {
                    jSObject.O_0003(new O_0022(method, o_0007), name);
                }
            }
        }
        o_0017.O_0005("console", jSObject);
        jSObject.O_0006(new p_0023.O_0019(o_0007, 1), "assert");
        set.add(o_0007);
    }

    public final void O_0012() {
        while (true) {
            List list = this.f3859O_0005;
            if (list.isEmpty()) {
                return;
            }
            Object[] objArr = (Object[]) list.get(0);
            this.f3855O_0001.f3869O_0003._releasePtr(this.f3856O_0002, ((Long) objArr[0]).longValue(), ((Integer) objArr[1]).intValue(), ((Double) objArr[2]).doubleValue(), ((Long) objArr[3]).longValue());
            list.remove(0);
        }
    }

    public final void O_0014() {
        O_0012();
        if (this.f3855O_0001.f3867O_0001 ? true : this.released) {
            throw new Error("Context disposed error");
        }
    }

    public final void O_0013(JSObject jSObject) {
        if (jSObject == null || jSObject.isUndefined()) {
            return;
        }
        O_0017 o_0017 = jSObject.context;
        if (o_0017 == null) {
            throw new Error("Invalid target runtime");
        }
        QuickJS quickJS = o_0017.f3855O_0001;
        if (quickJS == null || quickJS.f3867O_0001 || quickJS != this.f3855O_0001) {
            throw new Error("Invalid target runtime");
        }
    }

    public final Object O_0004(O_0021 o_0021, String str, String str2) {
        O_0015 o_0015 = this.f3855O_0001.f3869O_0003;
        int i = o_0021.value;
        Map map = QuickJS.f3866O_0006;
        Object obj_executeScript = o_0015._executeScript(this.f3856O_0002, i, str, str2, 0);
        O_0017 o_0017 = this.context;
        String[] strArr_getException = o_0017.f3855O_0001.f3869O_0003._getException(o_0017.f3856O_0002);
        if (strArr_getException == null) {
            return obj_executeScript;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strArr_getException[1]);
        sb.append('\n');
        for (int i2 = 2; i2 < strArr_getException.length; i2++) {
            sb.append(strArr_getException[i2]);
        }
        throw new O_0031(strArr_getException[0], sb.toString());
    }

    @Override // com.quickjs.JSValue, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        postEventQueue(new O_0016(this, 0));
    }

    @Override // com.quickjs.JSValue
    public final long getContextPtr() {
        return this.f3856O_0002;
    }

    @Override // com.quickjs.JSValue
    public final O_0040 getNative() {
        return this.f3855O_0001.f3869O_0003;
    }

    @Override // com.quickjs.JSValue
    public final QuickJS getQuickJS() {
        return this.f3855O_0001;
    }
}
