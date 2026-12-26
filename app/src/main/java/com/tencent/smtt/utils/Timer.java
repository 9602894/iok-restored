package com.tencent.smtt.utils;

import p_0008.O_0001;

/* JADX INFO: loaded from: classes2.dex */
public class Timer {
    public final int timeOut;

    public Timer(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(O_0001.O_0005(i, "time out can not < 0, current is "));
        }
        this.timeOut = i;
    }

    public void onTimeOut() {
    }
}
