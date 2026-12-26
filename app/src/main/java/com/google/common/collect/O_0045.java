package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public enum O_0045 {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    O_0045(boolean z) {
        this.inclusive = z;
    }

    public static O_0045 forBoolean(boolean z) {
        return z ? CLOSED : OPEN;
    }
}
