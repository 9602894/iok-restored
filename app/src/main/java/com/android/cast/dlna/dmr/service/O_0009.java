package com.android.cast.dlna.dmr.service;

import p_0048.O_0013;
import com.android.cast.dlna.dmr.CastAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 extends O_0012 implements Function1<CastAction, O_0013> {
    final /* synthetic */ String $currentURI;
    final /* synthetic */ String $currentURIMetaData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0009(String str, String str2) {
        super(1);
        this.$currentURI = str;
        this.$currentURIMetaData = str2;
    }


    public final O_0013 invoke(CastAction startCastActivity) {
        O_0007.O_0005(startCastActivity, "$this$startCastActivity");
        startCastActivity.f2801O_0001 = this.$currentURI;
        startCastActivity.f2802O_0002 = this.$currentURIMetaData;
        return O_0013.f1681O_0001;
    }
}
