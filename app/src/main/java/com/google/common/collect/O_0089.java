package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0089 extends O_0044 {

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public transient int f3485O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public transient int f3486O_0007;
    private final boolean accessOrder;

    @CheckForNull
    transient long[] links;

    public O_0089() {
        this(3);
    }

    public static <K, V> O_0089 create() {
        return new O_0089();
    }

    public static <K, V> O_0089 createWithExpectedSize(int i) {
        return new O_0089(i);
    }

    public final long[] O_0010() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void O_0007(int i, int i2) {
        if (i == -2) {
            this.f3485O_0010 = i2;
        } else {
            O_0010()[i] = (O_0010()[i] & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L);
        }
        if (i2 == -2) {
            this.f3486O_0007 = i;
        } else {
            O_0010()[i2] = (4294967295L & O_0010()[i2]) | (((long) (i + 1)) << 32);
        }
    }

    @Override // com.google.common.collect.O_0044
    public void accessEntry(int i) {
        if (this.accessOrder) {
            O_0007(((int) (O_0010()[i] >>> 32)) - 1, getSuccessor(i));
            O_0007(this.f3486O_0007, i);
            O_0007(i, -2);
            incrementModCount();
        }
    }

    @Override // com.google.common.collect.O_0044
    public int adjustAfterRemove(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.O_0044
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.O_0044, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f3485O_0010 = -2;
        this.f3486O_0007 = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.O_0044
    @CanIgnoreReturnValue
    public Map<Object, Object> convertToHashFloodingResistantImplementation() {
        Map<Object, Object> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.O_0044
    public Map<Object, Object> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.O_0044
    public int firstEntryIndex() {
        return this.f3485O_0010;
    }

    @Override // com.google.common.collect.O_0044
    public int getSuccessor(int i) {
        return ((int) O_0010()[i]) - 1;
    }

    @Override // com.google.common.collect.O_0044
    public void init(int i) {
        super.init(i);
        this.f3485O_0010 = -2;
        this.f3486O_0007 = -2;
    }

    @Override // com.google.common.collect.O_0044
    public void insertEntry(int i, Object obj, Object obj2, int i2, int i3) {
        super.insertEntry(i, obj, obj2, i2, i3);
        O_0007(this.f3486O_0007, i);
        O_0007(i, -2);
    }

    @Override // com.google.common.collect.O_0044
    public void moveLastEntry(int i, int i2) {
        int size = size() - 1;
        super.moveLastEntry(i, i2);
        O_0007(((int) (O_0010()[i] >>> 32)) - 1, getSuccessor(i));
        if (i < size) {
            O_0007(((int) (O_0010()[size] >>> 32)) - 1, i);
            O_0007(i, getSuccessor(size));
        }
        O_0010()[size] = 0;
    }

    @Override // com.google.common.collect.O_0044
    public void resizeEntries(int i) {
        super.resizeEntries(i);
        this.links = Arrays.copyOf(O_0010(), i);
    }

    public O_0089(int i) {
        this(i, false);
    }

    public O_0089(int i, boolean z) {
        super(i);
        this.accessOrder = z;
    }
}
