package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0091 extends O_0056 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public transient int[] f3487O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient int[] f3488O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public transient int f3489O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public transient int f3490O_0010;

    public O_0091() {
    }

    public static <E> O_0091 create() {
        return new O_0091();
    }

    public static <E> O_0091 createWithExpectedSize(int i) {
        return new O_0091(i);
    }

    public final void O_0005(int i, int i2) {
        if (i == -2) {
            this.f3489O_0008 = i2;
        } else {
            int[] iArr = this.f3488O_0009;
            Objects.requireNonNull(iArr);
            iArr[i] = i2 + 1;
        }
        if (i2 == -2) {
            this.f3490O_0010 = i;
            return;
        }
        int[] iArr2 = this.f3487O_0005;
        Objects.requireNonNull(iArr2);
        iArr2[i2] = i + 1;
    }

    @Override // com.google.common.collect.O_0056
    public int adjustAfterRemove(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.O_0056
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.f3487O_0005 = new int[iAllocArrays];
        this.f3488O_0009 = new int[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.O_0056, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f3489O_0008 = -2;
        this.f3490O_0010 = -2;
        int[] iArr = this.f3487O_0005;
        if (iArr != null && this.f3488O_0009 != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f3488O_0009, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.O_0056
    @CanIgnoreReturnValue
    public Set<Object> convertToHashFloodingResistantImplementation() {
        Set<Object> setConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.f3487O_0005 = null;
        this.f3488O_0009 = null;
        return setConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.O_0056
    public int firstEntryIndex() {
        return this.f3489O_0008;
    }

    @Override // com.google.common.collect.O_0056
    public int getSuccessor(int i) {
        int[] iArr = this.f3488O_0009;
        Objects.requireNonNull(iArr);
        return iArr[i] - 1;
    }

    @Override // com.google.common.collect.O_0056
    public void init(int i) {
        super.init(i);
        this.f3489O_0008 = -2;
        this.f3490O_0010 = -2;
    }

    @Override // com.google.common.collect.O_0056
    public void insertEntry(int i, Object obj, int i2, int i3) {
        super.insertEntry(i, obj, i2, i3);
        O_0005(this.f3490O_0010, i);
        O_0005(i, -2);
    }

    @Override // com.google.common.collect.O_0056
    public void moveLastEntry(int i, int i2) {
        int size = size() - 1;
        super.moveLastEntry(i, i2);
        int[] iArr = this.f3487O_0005;
        Objects.requireNonNull(iArr);
        O_0005(iArr[i] - 1, getSuccessor(i));
        if (i < size) {
            int[] iArr2 = this.f3487O_0005;
            Objects.requireNonNull(iArr2);
            O_0005(iArr2[size] - 1, i);
            O_0005(i, getSuccessor(size));
        }
        int[] iArr3 = this.f3487O_0005;
        Objects.requireNonNull(iArr3);
        iArr3[size] = 0;
        int[] iArr4 = this.f3488O_0009;
        Objects.requireNonNull(iArr4);
        iArr4[size] = 0;
    }

    @Override // com.google.common.collect.O_0056
    public void resizeEntries(int i) {
        super.resizeEntries(i);
        int[] iArr = this.f3487O_0005;
        Objects.requireNonNull(iArr);
        this.f3487O_0005 = Arrays.copyOf(iArr, i);
        int[] iArr2 = this.f3488O_0009;
        Objects.requireNonNull(iArr2);
        this.f3488O_0009 = Arrays.copyOf(iArr2, i);
    }

    @Override // com.google.common.collect.O_0056, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] tArr) {
        int size = size();
        int i = 0;
        if (tArr.length < size) {
            if (tArr.length != 0) {
                tArr = (Object[]) Arrays.copyOf(tArr, 0);
            }
            tArr = (Object[]) Arrays.copyOf(tArr, size);
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            tArr[i] = it.next();
            i++;
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    public O_0091(int i) {
        super(i);
    }

    public static <E> O_0091 create(Collection<? extends E> collection) {
        O_0091 o_0091CreateWithExpectedSize = createWithExpectedSize(collection.size());
        o_0091CreateWithExpectedSize.addAll(collection);
        return o_0091CreateWithExpectedSize;
    }

    @SafeVarargs
    public static <E> O_0091 create(E... eArr) {
        O_0091 o_0091CreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(o_0091CreateWithExpectedSize, eArr);
        return o_0091CreateWithExpectedSize;
    }

    @Override // com.google.common.collect.O_0056, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        Object[] objArr = new Object[size()];
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }
}
