package com.quickjs;

/* JADX INFO: loaded from: classes2.dex */
public final class JSFunction extends JSObject {
    public JSFunction(O_0017 o_0017, long j, int i, double d, long j2) {
        super(o_0017, j, i, d, j2);
    }

    public JSFunction(O_0017 o_0017, O_0019 o_0019) {
        super(o_0017, o_0017.f3855O_0001.f3869O_0003._initNewJSFunction(o_0017.f3856O_0002, o_0019.hashCode(), false));
        O_0017 o_00172 = this.context;
        o_00172.getClass();
        O_0025 o_0025 = new O_0025();
        o_0025.f3865O_0002 = o_0019;
        o_00172.f3860O_0009.put(Integer.valueOf(o_0019.hashCode()), o_0025);
    }

    public JSFunction(O_0017 o_0017, O_0020 o_0020) {
        super(o_0017, o_0017.f3855O_0001.f3869O_0003._initNewJSFunction(o_0017.f3856O_0002, o_0020.hashCode(), true));
        O_0017 o_00172 = this.context;
        o_00172.getClass();
        O_0025 o_0025 = new O_0025();
        o_0025.f3864O_0001 = o_0020;
        o_00172.f3860O_0009.put(Integer.valueOf(o_0020.hashCode()), o_0025);
    }
}
