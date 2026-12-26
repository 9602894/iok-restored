package com.orhanobut.hawk;

import p_0008.O_0001;

/* JADX INFO: loaded from: classes2.dex */
final class HawkUtils {
    private HawkUtils() {
    }

    public static void checkNull(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(O_0001.O_0012(str, " should not be null"));
        }
    }

    public static void checkNullOrEmpty(String str, String str2) {
        if (isEmpty(str2)) {
            throw new NullPointerException(O_0001.O_0012(str, " should not be null or empty"));
        }
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }
}
