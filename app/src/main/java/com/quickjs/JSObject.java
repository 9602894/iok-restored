package com.quickjs;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JSObject extends JSValue {
    public JSObject(O_0017 o_0017) {
        super(o_0017, o_0017.f3855O_0001.f3869O_0003._initNewJSObject(o_0017.f3856O_0002));
    }

    JSObject(O_0017 o_0017, JSValue jSValue) {
        super(o_0017, jSValue);
    }

    public JSObject(O_0017 o_0017, long j, int i, double d, long j2) {
        super(o_0017, j, i, d, j2);
    }

    public static Object[] O_0002(Method method, JSArray jSArray) {
        int iO_0011 = jSArray.O_0011();
        Object[] objArr = new Object[iO_0011];
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        for (int i = 0; i < iO_0011; i++) {
            Type type = genericParameterTypes[i];
            if (type == Integer.TYPE || type == Integer.class) {
                objArr[i] = Integer.valueOf(jSArray.O_0014(i));
            } else if (type == Double.TYPE || type == Double.class) {
                objArr[i] = Double.valueOf(jSArray.O_0012(i));
            } else if (type == Boolean.TYPE || type == Boolean.class) {
                objArr[i] = Boolean.valueOf(jSArray.O_0007(i));
            } else if (type == String.class) {
                objArr[i] = jSArray.O_0004(i);
            } else if (type == JSArray.class) {
                Object objO_0010 = jSArray.O_0010(O_0021.JS_ARRAY, i);
                objArr[i] = objO_0010 instanceof JSArray ? (JSArray) objO_0010 : null;
            } else {
                if (type != JSObject.class && type != JSFunction.class) {
                    throw new RuntimeException("Type error");
                }
                objArr[i] = jSArray.O_0013(i);
            }
        }
        return objArr;
    }

    public Object O_0001(O_0021 o_0021, String str) {
        this.context.O_0014();
        if (o_0021 == null) {
            o_0021 = O_0021.UNKNOWN;
        }
        return JSValue.checkType(this.context.f3855O_0001.f3869O_0003._get(getContextPtr(), o_0021.value, this, str), o_0021);
    }

    public void O_0003(O_0019 o_0019, String str) {
        this.context.O_0014();
        getNative()._registerJavaMethod(getContextPtr(), this, str, o_0019.hashCode(), false);
        O_0017 o_0017 = this.context;
        o_0017.getClass();
        O_0025 o_0025 = new O_0025();
        o_0025.f3865O_0002 = o_0019;
        o_0017.f3860O_0009.put(Integer.valueOf(o_0019.hashCode()), o_0025);
    }

    public void O_0006(O_0020 o_0020, String str) {
        this.context.O_0014();
        getNative()._registerJavaMethod(getContextPtr(), this, str, o_0020.hashCode(), true);
        O_0017 o_0017 = this.context;
        o_0017.getClass();
        O_0025 o_0025 = new O_0025();
        o_0025.f3864O_0001 = o_0020;
        o_0017.f3860O_0009.put(Integer.valueOf(o_0020.hashCode()), o_0025);
    }

    public final JSObject O_0005(String str, JSObject jSObject) {
        this.context.O_0013(jSObject);
        return O_0009(jSObject, str);
    }

    public JSObject O_0009(Object obj, String str) {
        this.context.O_0014();
        this.context.f3855O_0001.f3869O_0003._set(getContextPtr(), this, str, obj);
        return this;
    }

    public final JSONObject O_0008() {
        JSONObject jSONObject = new JSONObject();
        this.context.O_0014();
        for (String str : getContext().f3855O_0001.f3869O_0003._getKeys(getContextPtr(), this)) {
            Object objO_0001 = O_0001(O_0021.UNKNOWN, str);
            if (!(objO_0001 instanceof O_0018) && !(objO_0001 instanceof JSFunction)) {
                if ((objO_0001 instanceof Number) || (objO_0001 instanceof String) || (objO_0001 instanceof Boolean)) {
                    try {
                        jSONObject.put(str, objO_0001);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (objO_0001 instanceof JSArray) {
                    try {
                        jSONObject.put(str, ((JSArray) objO_0001).O_0016());
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (objO_0001 instanceof JSObject) {
                    try {
                        jSONObject.put(str, ((JSObject) objO_0001).O_0008());
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                }
            }
        }
        return jSONObject;
    }

    public JSObject(O_0017 o_0017, JSONObject jSONObject) {
        super(o_0017, o_0017.f3855O_0001.f3869O_0003._initNewJSObject(o_0017.f3856O_0002));
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof String) {
                O_0009((String) objOpt, next);
            } else if (objOpt instanceof Integer) {
                Integer num = (Integer) objOpt;
                num.getClass();
                O_0009(num, next);
            } else if (objOpt instanceof Boolean) {
                Boolean bool = (Boolean) objOpt;
                bool.getClass();
                O_0009(bool, next);
            } else if (objOpt instanceof Number) {
                O_0009(Double.valueOf(((Number) objOpt).doubleValue()), next);
            } else if (objOpt instanceof JSONObject) {
                O_0005(next, new JSObject(this.context, (JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                O_0005(next, new JSArray(this.context, (JSONArray) objOpt));
            }
        }
    }
}
