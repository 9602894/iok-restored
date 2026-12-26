package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0060 extends O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3465O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3466O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0044 f3467O_0003;

    public O_0060(O_0044 o_0044, int i) {
        this.f3467O_0003 = o_0044;
        this.f3465O_0001 = O_0044.access$100(o_0044, i);
        this.f3466O_0002 = i;
    }

    public final void O_0001() {
        int i = this.f3466O_0002;
        Object obj = this.f3465O_0001;
        O_0044 o_0044 = this.f3467O_0003;
        if (i == -1 || i >= o_0044.size() || !com.bumptech.glide.O_0006.O_0010(obj, O_0044.access$100(o_0044, this.f3466O_0002))) {
            this.f3466O_0002 = o_0044.O_0002(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3465O_0001;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        O_0044 o_0044 = this.f3467O_0003;
        Map<Object, Object> mapDelegateOrNull = o_0044.delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(this.f3465O_0001);
        }
        O_0001();
        int i = this.f3466O_0002;
        if (i == -1) {
            return null;
        }
        return O_0044.access$600(o_0044, i);
    }

    @Override // com.google.common.collect.O_0040, java.util.Map.Entry
    public final Object setValue(Object obj) {
        O_0044 o_0044 = this.f3467O_0003;
        Map<Object, Object> mapDelegateOrNull = o_0044.delegateOrNull();
        Object obj2 = this.f3465O_0001;
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(obj2, obj);
        }
        O_0001();
        int i = this.f3466O_0002;
        if (i == -1) {
            o_0044.put(obj2, obj);
            return null;
        }
        Object objAccess$600 = O_0044.access$600(o_0044, i);
        O_0044.access$1300(o_0044, this.f3466O_0002, obj);
        return objAccess$600;
    }
}
