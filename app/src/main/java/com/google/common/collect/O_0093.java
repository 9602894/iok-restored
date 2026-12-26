package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class O_0093 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public Object[] f3519O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3520O_0002 = 0;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0139 f3521O_0003;

    public O_0093(int i) {
        this.f3519O_0001 = new Object[i * 2];
    }

    public O_0049 O_0001() {
        O_0139 o_0139 = this.f3521O_0003;
        if (o_0139 != null) {
            throw o_0139.O_0001();
        }
        O_0166 o_0166Create = O_0166.create(this.f3520O_0002, this.f3519O_0001, this);
        O_0139 o_01392 = this.f3521O_0003;
        if (o_01392 == null) {
            return o_0166Create;
        }
        throw o_01392.O_0001();
    }

    public final void O_0002(int i) {
        int i2 = i * 2;
        Object[] objArr = this.f3519O_0001;
        if (i2 > objArr.length) {
            this.f3519O_0001 = Arrays.copyOf(objArr, O_0128.O_0003(objArr.length, i2));
        }
    }

    public O_0093 O_0003(Object obj, Object obj2) {
        O_0002(this.f3520O_0002 + 1);
        O_0039.O_0005(obj, obj2);
        Object[] objArr = this.f3519O_0001;
        int i = this.f3520O_0002;
        objArr[i * 2] = obj;
        objArr[(i * 2) + 1] = obj2;
        this.f3520O_0002 = i + 1;
        return this;
    }

    public void O_0006(Map.Entry entry) {
        O_0003(entry.getKey(), entry.getValue());
    }
}
