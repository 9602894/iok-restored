package com.forcetech.android;

import p_0023.O_0011;

/* JADX INFO: loaded from: classes.dex */
public class ForceTV {
    public native int start(int i, int i2);

    public void start(String str, int i) {
        try {
            System.loadLibrary(str);
            start(i, 20971520);
        } catch (UnsatisfiedLinkError unused) {
            O_0011.O_0016(1, str + "相关Libs不存在");
        }
    }

    public native int stop();
}
