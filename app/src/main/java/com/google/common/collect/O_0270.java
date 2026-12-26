package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0270 extends O_0288 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3645O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3646O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ O_0079 f3647O_0003;

    public O_0270(O_0079 o_0079, int i) {
        this.f3647O_0003 = o_0079;
        this.f3645O_0001 = o_0079.f3648O_0001[i];
        this.f3646O_0002 = i;
    }

    @Override // com.google.common.collect.O_0097
    public final int getCount() {
        int i = this.f3646O_0002;
        O_0079 o_0079 = this.f3647O_0003;
        Object obj = this.f3645O_0001;
        if (i == -1 || i >= o_0079.f3650O_0003 || !com.bumptech.glide.O_0006.O_0010(obj, o_0079.f3648O_0001[i])) {
            this.f3646O_0002 = o_0079.O_0009(obj);
        }
        int i2 = this.f3646O_0002;
        if (i2 == -1) {
            return 0;
        }
        return o_0079.f3649O_0002[i2];
    }

    @Override // com.google.common.collect.O_0097
    public final Object getElement() {
        return this.f3645O_0001;
    }
}
