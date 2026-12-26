package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0067 {
    final boolean supportsFastOffset;

    public O_0067() {
        this(false);
    }

    public static O_0067 bigIntegers() {
        return O_0105.f3498O_0001;
    }

    public static O_0067 integers() {
        return O_0124.f3501O_0001;
    }

    public static O_0067 longs() {
        return O_0134.f3502O_0001;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    @CanIgnoreReturnValue
    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    @CanIgnoreReturnValue
    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j);

    public abstract Comparable previous(Comparable comparable);

    public O_0067(boolean z) {
        this.supportsFastOffset = z;
    }
}
