package org.eclipse.jetty.servlet;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 implements p_0065.O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0010 f4418O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0010 f4419O_0002;

    public O_0008(O_0010 o_0010) {
        this.f4419O_0002 = o_0010;
        this.f4418O_0001 = o_0010;
    }

    public final p_0065.O_0009 O_0001(Class cls) throws p_0065.O_0007 {
        O_0010 o_0010 = this.f4419O_0002;
        try {
            p_0065.O_0009 o_0009 = (p_0065.O_0009) cls.newInstance();
            int size = o_0010.O_0040.size() - 1;
            if (size < 0) {
                return o_0009;
            }
            if (o_0010.O_0040.get(size) == null) {
                throw null;
            }
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new p_0065.O_0007(e);
        } catch (InstantiationException e2) {
            throw new p_0065.O_0007(e2);
        }
    }

    public final synchronized Enumeration O_0002() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            com.bumptech.glide.O_0009 o_0009 = this.f4418O_0001.f1967O_0014;
            if (o_0009 != null) {
                Enumeration enumeration = Collections.enumeration(o_0009.f2853O_0002.keySet());
                while (enumeration.hasMoreElements()) {
                    hashSet.add(enumeration.nextElement());
                }
            }
            Enumeration enumeration2 = Collections.enumeration(this.f4418O_0001.f1966O_0012.f2853O_0002.keySet());
            while (enumeration2.hasMoreElements()) {
                hashSet.add(enumeration2.nextElement());
            }
        } catch (Throwable th) {
            throw th;
        }
        return Collections.enumeration(hashSet);
    }

    public final String toString() {
        return "ServletContext@" + this.f4418O_0001.toString();
    }
}
