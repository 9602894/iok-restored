package com.google.common.base;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f3369O_0001;

    public O_0015(String str) {
        str.getClass();
        this.f3369O_0001 = str;
    }

    public final void O_0001(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f3369O_0001);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String O_0002(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        O_0001(sb, it);
        return sb.toString();
    }
}
