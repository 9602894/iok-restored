package org.eclipse.jetty.servlet;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String[] f4448O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f4449O_0002;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String[] strArr = this.f4448O_0001;
        sb.append(strArr == null ? "[]" : Arrays.asList(strArr).toString());
        sb.append("=>");
        sb.append(this.f4449O_0002);
        return sb.toString();
    }
}
