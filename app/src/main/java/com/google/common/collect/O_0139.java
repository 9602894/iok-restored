package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0139 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3516O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f3517O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f3518O_0003;

    public O_0139(Object obj, Object obj2, Object obj3) {
        this.f3516O_0001 = obj;
        this.f3517O_0002 = obj2;
        this.f3518O_0003 = obj3;
    }

    public final IllegalArgumentException O_0001() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f3516O_0001;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f3517O_0002);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f3518O_0003);
        return new IllegalArgumentException(sb.toString());
    }
}
