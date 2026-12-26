package com.github.tvbox.osc.ui.dialog;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class O_0057 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f3205O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String[] f3206O_0002 = {"{\"url\":\"http://xxx\",\"headers\":{\"User-Agent\":\"Player\"},\"format\":\"normal\",\"b64decode\":\"false\"}", "{\"url\":\"http://xxx\",\"user\":\"test\",\"pass\":\"123\",\"headers\":{\"User-Agent\":\"Player\"},\"format\":\"xtream\",\"b64decode\":\"false\"}", "{\"url\":\"http://xxx\",\"user\":\"test\",\"pass\":\"123\",\"headers\":{\"User-Agent\":\"Player\"},\"format\":\"scheme\",\"b64decode\":\"false\"}"};

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String[] f3207O_0003 = {"正常格式", "xtream格式", "scheme格式"};

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0070 f3208O_0006;

    public O_0057(O_0070 o_0070) {
        this.f3208O_0006 = o_0070;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3205O_0001;
        String[] strArr = this.f3206O_0002;
        int length = i % strArr.length;
        this.f3208O_0006.f3210O_0002.setText(strArr[length]);
        p_0023.O_0011.O_0016(0, "切换到" + this.f3207O_0003[length]);
        this.f3205O_0001 = this.f3205O_0001 + 1;
    }
}
