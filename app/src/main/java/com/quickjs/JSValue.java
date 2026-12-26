package com.quickjs;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class JSValue {
    static final int TYPE_BOOLEAN = 3;
    static final int TYPE_BYTE = 9;
    static final int TYPE_DOUBLE = 2;
    static final int TYPE_FLOAT_32_ARRAY = 16;
    static final int TYPE_FLOAT_64_ARRAY = 2;
    static final int TYPE_INTEGER = 1;
    static final int TYPE_INT_16_ARRAY = 13;
    static final int TYPE_INT_32_ARRAY = 1;
    static final int TYPE_INT_8_ARRAY = 9;
    static final int TYPE_JS_ARRAY = 5;
    static final int TYPE_JS_ARRAY_BUFFER = 10;
    static final int TYPE_JS_FUNCTION = 7;
    static final int TYPE_JS_OBJECT = 6;
    static final int TYPE_JS_TYPED_ARRAY = 8;
    static final int TYPE_NULL = 0;
    static final int TYPE_STRING = 4;
    static final int TYPE_UNDEFINED = 99;
    static final int TYPE_UNKNOWN = 0;
    static final int TYPE_UNSIGNED_INT_16_ARRAY = 14;
    static final int TYPE_UNSIGNED_INT_32_ARRAY = 15;
    static final int TYPE_UNSIGNED_INT_8_ARRAY = 11;
    static final int TYPE_UNSIGNED_INT_8_CLAMPED_ARRAY = 12;
    protected O_0017 context;
    volatile boolean released;
    long tag;
    double u_float64;
    int u_int32;
    long u_ptr;

    public JSValue(O_0017 o_0017, long j, int i, double d, long j2) {
        this.released = false;
        this.context = o_0017;
        this.tag = j;
        this.u_int32 = i;
        this.u_float64 = d;
        this.u_ptr = j2;
        if (o_0017 == null || getClass() == O_0017.class) {
            return;
        }
        o_0017.f3858O_0006.put(Integer.valueOf(hashCode()), this);
    }

    public static JSValue NULL() {
        return null;
    }

    public static JSObject Undefined(O_0017 o_0017) {
        return (JSObject) o_0017.f3855O_0001.f3869O_0003._Undefined(o_0017.f3856O_0002);
    }

    public static Object checkType(Object obj, O_0021 o_0021) {
        switch (o_0021.value) {
            case 0:
                return obj;
            case 1:
                if (obj instanceof Integer) {
                    return obj;
                }
                return 0;
            case 2:
                if (obj instanceof Double) {
                    return obj;
                }
                return 0;
            case 3:
                return obj instanceof Boolean ? obj : Boolean.FALSE;
            case 4:
                if (obj instanceof String) {
                    return obj;
                }
                return null;
            case 5:
                if (obj instanceof JSArray) {
                    return obj;
                }
                return null;
            case 6:
                if (obj instanceof JSObject) {
                    return obj;
                }
                return null;
            case 7:
                if (obj instanceof JSFunction) {
                    return obj;
                }
                return null;
            default:
                return null;
        }
    }

    public void close() {
        close(false);
    }

    final void closeDirect() {
        close(false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && ((JSValue) obj).tag == this.tag;
    }

    public void finalize() throws Throwable {
        if (!(this instanceof O_0017)) {
            close(true);
        }
        super.finalize();
    }

    public O_0017 getContext() {
        return this.context;
    }

    public long getContextPtr() {
        return this.context.f3856O_0002;
    }

    public O_0040 getNative() {
        return getContext().f3855O_0001.f3869O_0003;
    }

    public QuickJS getQuickJS() {
        return getContext().f3855O_0001;
    }

    public long getTag() {
        return this.tag;
    }

    public O_0021 getType() {
        this.context.O_0014();
        int i_getObjectType = getContext().f3855O_0001.f3869O_0003._getObjectType(getContextPtr(), this);
        if (i_getObjectType == 99) {
            return O_0021.UNDEFINED;
        }
        switch (i_getObjectType) {
            case 0:
                return O_0021.UNKNOWN;
            case 1:
                return O_0021.INTEGER;
            case 2:
                return O_0021.DOUBLE;
            case 3:
                return O_0021.BOOLEAN;
            case 4:
                return O_0021.STRING;
            case 5:
                return O_0021.JS_ARRAY;
            case 6:
                return O_0021.JS_OBJECT;
            case 7:
                return O_0021.JS_FUNCTION;
            default:
                return O_0021.UNKNOWN;
        }
    }

    public boolean isUndefined() {
        return getContext().f3855O_0001.f3869O_0003._isUndefined(getContextPtr(), this);
    }

    public void postEventQueue(Runnable runnable) {
        getQuickJS().f3869O_0003.O_0002(false, runnable);
    }

    private void close(boolean z) {
        if (this.released) {
            return;
        }
        this.released = true;
        O_0017 o_0017 = this.context;
        if (z) {
            o_0017.getClass();
            o_0017.f3859O_0005.add(new Object[]{Long.valueOf(this.tag), Integer.valueOf(this.u_int32), Double.valueOf(this.u_float64), Long.valueOf(this.u_ptr)});
        } else {
            o_0017.f3855O_0001.f3869O_0003._releasePtr(o_0017.f3856O_0002, this.tag, this.u_int32, this.u_float64, this.u_ptr);
        }
        o_0017.getClass();
        o_0017.f3858O_0006.remove(Integer.valueOf(hashCode()));
    }

    public JSValue(O_0017 o_0017, JSValue jSValue) {
        this.released = false;
        jSValue.released = true;
        this.context = o_0017;
        this.tag = jSValue.tag;
        this.u_int32 = jSValue.u_int32;
        this.u_float64 = jSValue.u_float64;
        this.u_ptr = jSValue.u_ptr;
        if (o_0017 != null) {
            jSValue.released = true;
            o_0017.f3858O_0006.remove(Integer.valueOf(jSValue.hashCode()));
            if (getClass() != O_0017.class) {
                o_0017.f3858O_0006.put(Integer.valueOf(hashCode()), this);
            }
        }
        if (o_0017 != null) {
            o_0017.O_0014();
        }
    }
}
