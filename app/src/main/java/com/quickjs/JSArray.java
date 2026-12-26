package com.quickjs;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class JSArray extends JSObject {
    public JSArray(O_0017 arg0, long arg1, int arg2, double arg3, long arg4) { super(arg0, arg1, arg2, arg3, arg4); }

    public JSArray(O_0017 o_0017, JSONArray jSONArray) {
        super(o_0017, o_0017.f3855O_0001.f3869O_0003._initNewJSArray(o_0017.f3856O_0002));
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof String) {
                O_0015((String) objOpt);
            } else if (objOpt instanceof Integer) {
                Object obj = (Integer) objOpt;
                obj.getClass();
                O_0015(obj);
            } else if (objOpt instanceof Boolean) {
                Object obj2 = (Boolean) objOpt;
                obj2.getClass();
                O_0015(obj2);
            } else if (objOpt instanceof Number) {
                O_0015(Double.valueOf(((Number) objOpt).doubleValue()));
            } else if (objOpt instanceof JSONObject) {
                JSObject jSObject = new JSObject(this.context, (JSONObject) objOpt);
                this.context.O_0013(jSObject);
                O_0015(jSObject);
            } else if (objOpt instanceof JSONArray) {
                JSArray jSArray = new JSArray(this.context, (JSONArray) objOpt);
                this.context.O_0013(jSArray);
                O_0015(jSArray);
            }
        }
    }

    public final Object O_0010(O_0021 o_0021, int i) {
        this.context.O_0014();
        if (o_0021 == null) {
            o_0021 = O_0021.UNKNOWN;
        }
        return JSValue.checkType(getNative()._arrayGet(getContextPtr(), o_0021.value, this, i), o_0021);
    }

    public final boolean O_0007(int i) {
        Object objO_0010 = O_0010(O_0021.BOOLEAN, i);
        if (objO_0010 instanceof Boolean) {
            return ((Boolean) objO_0010).booleanValue();
        }
        return false;
    }

    public final double O_0012(int i) {
        Object objO_0010 = O_0010(O_0021.DOUBLE, i);
        if (objO_0010 instanceof Double) {
            return ((Double) objO_0010).doubleValue();
        }
        return 0.0d;
    }

    public final int O_0014(int i) {
        Object objO_0010 = O_0010(O_0021.INTEGER, i);
        if (objO_0010 instanceof Integer) {
            return ((Integer) objO_0010).intValue();
        }
        return 0;
    }

    public final JSObject O_0013(int i) {
        Object objO_0010 = O_0010(O_0021.JS_OBJECT, i);
        if (objO_0010 instanceof JSObject) {
            return (JSObject) objO_0010;
        }
        return null;
    }

    public final String O_0004(int i) {
        Object objO_0010 = O_0010(O_0021.STRING, i);
        if (objO_0010 instanceof String) {
            return (String) objO_0010;
        }
        return null;
    }

    public final int O_0011() {
        return ((Integer) O_0001(O_0021.INTEGER, SessionDescription.ATTR_LENGTH)).intValue();
    }

    public final void O_0015(Object obj) {
        this.context.O_0014();
        getNative()._arrayAdd(getContextPtr(), this, obj);
    }

    public final JSONArray O_0016() {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < O_0011(); i++) {
            Object objO_0010 = O_0010(O_0021.UNKNOWN, i);
            if (!(objO_0010 instanceof O_0018) && !(objO_0010 instanceof JSFunction)) {
                if ((objO_0010 instanceof Number) || (objO_0010 instanceof String) || (objO_0010 instanceof Boolean)) {
                    jSONArray.put(objO_0010);
                } else if (objO_0010 instanceof JSArray) {
                    jSONArray.put(((JSArray) objO_0010).O_0016());
                } else if (objO_0010 instanceof JSObject) {
                    jSONArray.put(((JSObject) objO_0010).O_0008());
                }
            }
        }
        return jSONArray;
    }
}
