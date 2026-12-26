package com.google.common.primitives;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;
import org.eclipse.jetty.util.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements Serializable {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0006 f3726O_0002 = new O_0006(new int[0], 0, 0);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final transient int f3727O_0001;
    private final int[] array;
    private final int end;

    public static O_0003 builder(int i) {
        O_0007.O_0002(i, "Invalid initialCapacity: %s", i >= 0);
        return new O_0003(i);
    }

    public static O_0006 copyOf(int[] iArr) {
        return iArr.length == 0 ? f3726O_0002 : new O_0006(Arrays.copyOf(iArr, iArr.length));
    }

    public static O_0006 of() {
        return f3726O_0002;
    }

    public List<Integer> asList() {
        return new O_0002(this, null);
    }

    public boolean contains(int i) {
        return indexOf(i) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O_0006)) {
            return false;
        }
        O_0006 o_0006 = (O_0006) obj;
        if (length() != o_0006.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (get(i) != o_0006.get(i)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i) {
        O_0007.O_0008(i, length());
        return this.array[this.f3727O_0001 + i];
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.f3727O_0001; i2 < this.end; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    public int indexOf(int i) {
        int i2 = this.f3727O_0001;
        for (int i3 = i2; i3 < this.end; i3++) {
            if (this.array[i3] == i) {
                return i3 - i2;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f3727O_0001;
    }

    public int lastIndexOf(int i) {
        int i2;
        int i3 = this.end;
        do {
            i3--;
            i2 = this.f3727O_0001;
            if (i3 < i2) {
                return -1;
            }
        } while (this.array[i3] != i);
        return i3 - i2;
    }

    public int length() {
        return this.end - this.f3727O_0001;
    }

    public Object readResolve() {
        return isEmpty() ? f3726O_0002 : this;
    }

    public O_0006 subArray(int i, int i2) {
        O_0007.O_0012(i, i2, length());
        if (i == i2) {
            return f3726O_0002;
        }
        int[] iArr = this.array;
        int i3 = this.f3727O_0001;
        return new O_0006(iArr, i + i3, i3 + i2);
    }

    public int[] toArray() {
        return Arrays.copyOfRange(this.array, this.f3727O_0001, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append('[');
        int[] iArr = this.array;
        int i = this.f3727O_0001;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.end) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.array[i]);
        }
    }

    public O_0006 trimmed() {
        return (this.f3727O_0001 > 0 || this.end < this.array.length) ? new O_0006(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    public O_0006(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static O_0006 copyOf(Collection<Integer> collection) {
        return collection.isEmpty() ? f3726O_0002 : new O_0006(com.bumptech.glide.O_0003.O_0017(collection));
    }

    public static O_0006 of(int i) {
        return new O_0006(new int[]{i}, 0, 1);
    }

    public O_0006(int[] iArr, int i, int i2) {
        this.array = iArr;
        this.f3727O_0001 = i;
        this.end = i2;
    }

    public static O_0003 builder() {
        return new O_0003(10);
    }

    public static O_0006 copyOf(Iterable<Integer> iterable) {
        boolean z = iterable instanceof Collection;
        if (z) {
            return copyOf((Collection<Integer>) iterable);
        }
        O_0003 o_0003Builder = builder();
        o_0003Builder.getClass();
        if (z) {
            Collection<Integer> collection = (Collection) iterable;
            o_0003Builder.O_0001(collection.size());
            for (Integer num : collection) {
                int[] iArr = o_0003Builder.f3724O_0001;
                int i = o_0003Builder.f3725O_0002;
                o_0003Builder.f3725O_0002 = i + 1;
                iArr[i] = num.intValue();
            }
        } else {
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                o_0003Builder.O_0001(1);
                int[] iArr2 = o_0003Builder.f3724O_0001;
                int i2 = o_0003Builder.f3725O_0002;
                iArr2[i2] = iIntValue;
                o_0003Builder.f3725O_0002 = i2 + 1;
            }
        }
        int i3 = o_0003Builder.f3725O_0002;
        return i3 == null ? f3726O_0002 : new O_0006(o_0003Builder.f3724O_0001, 0, i3);
    }

    public static O_0006 of(int i, int i2) {
        return new O_0006(new int[]{i, i2}, 0, 2);
    }

    public static O_0006 of(int i, int i2, int i3) {
        return new O_0006(new int[]{i, i2, i3}, 0, 3);
    }

    public static O_0006 of(int i, int i2, int i3, int i4) {
        return new O_0006(new int[]{i, i2, i3, i4}, 0, 4);
    }

    public static O_0006 of(int i, int i2, int i3, int i4, int i5) {
        return new O_0006(new int[]{i, i2, i3, i4, i5}, 0, 5);
    }

    public static O_0006 of(int i, int i2, int i3, int i4, int i5, int i6) {
        return new O_0006(new int[]{i, i2, i3, i4, i5, i6}, 0, 6);
    }

    public static O_0006 of(int i, int... iArr) {
        O_0007.O_0006("the total number of elements must fit in an int", iArr.length <= 2147483646);
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        iArr2[0] = i;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new O_0006(iArr2, 0, length);
    }
}
