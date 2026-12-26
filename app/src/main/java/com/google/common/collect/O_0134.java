package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0134 extends O_0067 implements Serializable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0134 f3502O_0001 = new O_0134();
    private static final long serialVersionUID = 0;

    public O_0134() {
        super(true);
    }

    private Object readResolve() {
        return f3502O_0001;
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }

    @Override // com.google.common.collect.O_0067
    public long distance(Long l, Long l2) {
        long jLongValue = l2.longValue() - l.longValue();
        if (l2.longValue() > l.longValue() && jLongValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l2.longValue() >= l.longValue() || jLongValue <= 0) {
            return jLongValue;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.O_0067
    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.collect.O_0067
    public Long minValue() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.O_0067
    @CheckForNull
    public Long next(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue + 1);
    }

    @Override // com.google.common.collect.O_0067
    public Long offset(Long l, long j) {
        O_0039.O_0008(j);
        long jLongValue = l.longValue() + j;
        if (jLongValue < 0) {
            org.eclipse.jetty.util.O_0007.O_0006("overflow", l.longValue() < 0);
        }
        return Long.valueOf(jLongValue);
    }

    @Override // com.google.common.collect.O_0067
    @CheckForNull
    public Long previous(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue - 1);
    }
}
