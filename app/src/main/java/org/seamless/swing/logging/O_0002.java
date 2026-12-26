package org.seamless.swing.logging;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f4515O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final List f4516O_0002;

    public O_0002(String str, O_0001[] o_0001Arr) {
        this.f4516O_0002 = new ArrayList();
        this.f4515O_0001 = str;
        this.f4516O_0002 = Arrays.asList(o_0001Arr);
    }

    public final List O_0001() {
        return this.f4516O_0002;
    }

    public final String O_0002() {
        return this.f4515O_0001;
    }
}
