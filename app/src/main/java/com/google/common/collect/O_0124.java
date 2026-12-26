package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0124 extends O_0067 implements Serializable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0124 f3501O_0001 = new O_0124();
    private static final long serialVersionUID = 0;

    public O_0124() {
        super(true);
    }

    private Object readResolve() {
        return f3501O_0001;
    }

    public String toString() {
        return "DiscreteDomain.integers()";
    }

    // com.google.common.collect.O_0067
    public long distance(Integer num, Integer num2) {
        return ((long) num2.intValue()) - ((long) num.intValue());
    }

    @Override // com.google.common.collect.O_0067
    public Integer maxValue() {
        return Integer.MAX_VALUE;
    }

    @Override // com.google.common.collect.O_0067
    public Integer minValue() {
        return Integer.MIN_VALUE;
    }

    // com.google.common.collect.O_0067
    @CheckForNull
    public Integer next(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue + 1);
    }

    // com.google.common.collect.O_0067
    public Integer offset(Integer num, long j) {
        O_0039.O_0008(j);
        return Integer.valueOf(com.bumptech.glide.O_0003.O_0002(num.longValue() + j));
    }

    // com.google.common.collect.O_0067
    @CheckForNull
    public Integer previous(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue - 1);
    }

    @Override // com.google.common.collect.O_0067
    public long distance(Comparable comparable, Comparable comparable2) {
        return distance((Integer) comparable, (Integer) comparable2);
    }

    @Override // com.google.common.collect.O_0067
    public Comparable next(Comparable comparable) {
        return next((Integer) comparable);
    }

    @Override // com.google.common.collect.O_0067
    public Comparable offset(Comparable comparable, long j) {
        return offset((Integer) comparable, j);
    }

    @Override // com.google.common.collect.O_0067
    public Comparable previous(Comparable comparable) {
        return previous((Integer) comparable);
    }
}
