package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0105 extends O_0067 implements Serializable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0105 f3498O_0001 = new O_0105();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final BigInteger f3499O_0002 = BigInteger.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final BigInteger f3500O_0003 = BigInteger.valueOf(Long.MAX_VALUE);
    private static final long serialVersionUID = 0;

    public O_0105() {
        super(true);
    }

    private Object readResolve() {
        return f3498O_0001;
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    @Override // com.google.common.collect.O_0067
    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(f3499O_0002).min(f3500O_0003).longValue();
    }

    @Override // com.google.common.collect.O_0067
    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    @Override // com.google.common.collect.O_0067
    public BigInteger offset(BigInteger bigInteger, long j) {
        O_0039.O_0008(j);
        return bigInteger.add(BigInteger.valueOf(j));
    }

    @Override // com.google.common.collect.O_0067
    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }
}
