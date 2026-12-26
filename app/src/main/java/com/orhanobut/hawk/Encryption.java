package com.orhanobut.hawk;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
interface Encryption {
    String decrypt(String str, String str2) throws IOException;

    String encrypt(String str, String str2) throws IOException;

    boolean init();
}
