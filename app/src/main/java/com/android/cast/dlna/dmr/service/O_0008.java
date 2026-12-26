package com.android.cast.dlna.dmr.service;

import p_0048.O_0013;
import com.android.cast.dlna.dmr.CastAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 extends O_0012 implements Function1<CastAction, O_0013> {
    final /* synthetic */ String $nextURI;
    final /* synthetic */ String $nextURIMetaData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0008(String str, String str2) {
        super(1);
        this.$nextURI = str;
        this.$nextURIMetaData = str2;
    }


    public final O_0013 invoke(CastAction startCastActivity) {
        O_0007.O_0005(startCastActivity, "$this$startCastActivity");
        startCastActivity.f2803O_0003 = this.$nextURI;
        startCastActivity.f2804O_0006 = this.$nextURIMetaData;
        return O_0013.f1681O_0001;
    }
}
