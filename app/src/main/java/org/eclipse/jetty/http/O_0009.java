package org.eclipse.jetty.http;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 implements Enumeration {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0007 f4299O_0001;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f4299O_0001 != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        O_0007 o_0007 = this.f4299O_0001;
        if (o_0007 == null) {
            throw new NoSuchElementException();
        }
        this.f4299O_0001 = o_0007.f4305O_0003;
        return p_0024.O_0012.O_0003(o_0007.f4304O_0002);
    }
}
