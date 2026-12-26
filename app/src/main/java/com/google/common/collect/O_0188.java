package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0188 implements Iterator {
    public static final O_0188 INSTANCE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0188[] f3580O_0001;

    static {
        O_0188 o_0188 = new O_0188("INSTANCE", 0);
        INSTANCE = o_0188;
        f3580O_0001 = new O_0188[]{o_0188};
    }

    public static O_0188 valueOf(String str) {
        return (O_0188) Enum.valueOf(O_0188.class, str);
    }

    public static O_0188[] values() {
        return (O_0188[]) f3580O_0001.clone();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        O_0039.O_0010(false);
    }
}
