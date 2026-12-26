package com.bumptech.glide.load.data;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0016.O_0008 f2912O_0001;

    public O_0013(p_0016.O_0008 o_0008) {
        this.f2912O_0001 = o_0008;
    }

    @Override // com.bumptech.glide.load.data.O_0009
    public final Class O_0001() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.O_0009
    public final O_0008 O_0002(Object obj) {
        return new O_0010((InputStream) obj, this.f2912O_0001);
    }
}
