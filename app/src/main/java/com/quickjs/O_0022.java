package com.quickjs;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0022 implements O_0020, O_0019 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Method f3861O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ p_0134.O_0001 f3862O_0002;

    public /* synthetic */ O_0022(Method method, p_0134.O_0001 o_0001) {
        this.f3861O_0001 = method;
        this.f3862O_0002 = o_0001;
    }

    @Override // com.quickjs.O_0019
    public Object O_0001(JSObject jSObject, JSArray jSArray) {
        Method method = this.f3861O_0001;
        try {
            return method.invoke(this.f3862O_0002, JSObject.O_0002(method, jSArray));
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override // com.quickjs.O_0020
    public void O_0002(JSArray jSArray) {
        Method method = this.f3861O_0001;
        try {
            method.invoke(this.f3862O_0002, JSObject.O_0002(method, jSArray));
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
