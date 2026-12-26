package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class O_0056 extends AbstractSet implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Object f3481O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient int[] f3482O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient int f3483O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient int f3484O_0006;

    @CheckForNull
    transient Object[] elements;

    public O_0056() {
        init(3);
    }

    public static Object access$100(O_0056 o_0056, int i) {
        return o_0056.O_0002()[i];
    }

    public static <E> O_0056 create() {
        return new O_0056();
    }

    public static <E> O_0056 createWithExpectedSize(int i) {
        return new O_0056(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(p_0008.O_0001.O_0005(i, "Invalid size: "));
        }
        init(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Object> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public final int O_0001() {
        return (1 << (this.f3483O_0003 & 31)) - 1;
    }

    public final Object[] O_0002() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] O_0003() {
        int[] iArr = this.f3482O_0002;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int O_0006(int i, int i2, int i3, int i4) {
        Object objO_0013 = O_0039.O_0013(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            O_0039.O_0050(objO_0013, i3 & i5, i4 + 1);
        }
        Object obj = this.f3481O_0001;
        Objects.requireNonNull(obj);
        int[] iArrO_0003 = O_0003();
        for (int i6 = 0; i6 <= i; i6++) {
            int iO_0053 = O_0039.O_0053(i6, obj);
            while (iO_0053 != 0) {
                int i7 = iO_0053 - 1;
                int i8 = iArrO_0003[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iO0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = O_0039.O_0053(i10, objO_0013);
                O_0039.O_0050(objO_0013, i10, iO_0053);
                iArrO_0003[i7] = O_0039.O_0040(i9, iO0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, i5);
                iO_0053 = i8 & i;
            }
        }
        this.f3481O_0001 = objO_0013;
        this.f3483O_0003 = O_0039.O_0040(this.f3483O_0003, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean add(Object obj) {
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.add(obj);
        }
        int[] iArrO_0003 = O_0003();
        Object[] objArrO_0002 = O_0002();
        int i = this.f3484O_0006;
        int i2 = i + 1;
        int iO_0035 = O_0039.O_0035(obj);
        int iO_0001 = O_0001();
        int i3 = iO_0035 & iO_0001;
        Object obj2 = this.f3481O_0001;
        Objects.requireNonNull(obj2);
        int iO_0053 = O_0039.O_0053(i3, obj2);
        if (iO_0053 != 0) {
            int i4 = ~iO_0001;
            int i5 = iO_0035 & i4;
            int i6 = 0;
            while (true) {
                int i7 = iO_0053 - 1;
                int i8 = iArrO_0003[i7];
                if ((i8 & i4) == i5 && com.bumptech.glide.O_0006.O_0010(obj, objArrO_0002[i7])) {
                    return false;
                }
                int i9 = i8 & iO_0001;
                i6++;
                if (i9 == 0) {
                    if (i6 < 9) {
                        if (i2 <= iO_0001) {
                            iArrO_0003[i7] = O_0039.O_0040(i8, i2, iO_0001);
                            break;
                        }
                        iO_0001 = O_0006(iO_0001, O_0039.O_0028(iO_0001), iO_0035, i);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().add(obj);
                }
                iO_0053 = i9;
            }
        } else if (i2 > iO_0001) {
            iO_0001 = O_0006(iO_0001, O_0039.O_0028(iO_0001), iO_0035, i);
        } else {
            Object obj3 = this.f3481O_0001;
            Objects.requireNonNull(obj3);
            O_0039.O_0050(obj3, i3, i2);
        }
        int length = O_0003().length;
        if (i2 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i, obj, iO_0035, iO_0001);
        this.f3484O_0006 = i2;
        incrementModCount();
        return true;
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    @CanIgnoreReturnValue
    public int allocArrays() {
        org.eclipse.jetty.util.O_0007.O_0013(needsAllocArrays(), "Arrays already allocated");
        int i = this.f3483O_0003;
        int iO_0061 = O_0039.O_0061(i);
        this.f3481O_0001 = O_0039.O_0013(iO_0061);
        this.f3483O_0003 = O_0039.O_0040(this.f3483O_0003, 32 - Integer.numberOfLeadingZeros(iO_0061 - 1), 31);
        this.f3482O_0002 = new int[i];
        this.elements = new Object[i];
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            this.f3483O_0003 = com.bumptech.glide.O_0003.O_0003(size(), 3);
            setDelegateOrNull.clear();
            this.f3481O_0001 = null;
            this.f3484O_0006 = 0;
            return;
        }
        Arrays.fill(O_0002(), 0, this.f3484O_0006, (Object) null);
        Object obj = this.f3481O_0001;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(O_0003(), 0, this.f3484O_0006, 0);
        this.f3484O_0006 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.contains(obj);
        }
        int iO_0035 = O_0039.O_0035(obj);
        int iO_0001 = O_0001();
        Object obj2 = this.f3481O_0001;
        Objects.requireNonNull(obj2);
        int iO_0053 = O_0039.O_0053(iO_0035 & iO_0001, obj2);
        if (iO_0053 == 0) {
            return false;
        }
        int i = ~iO_0001;
        int i2 = iO_0035 & i;
        do {
            int i3 = iO_0053 - 1;
            int i4 = O_0003()[i3];
            if ((i4 & i) == i2 && com.bumptech.glide.O_0006.O_0010(obj, O_0002()[i3])) {
                return true;
            }
            iO_0053 = i4 & iO_0001;
        } while (iO_0053 != 0);
        return false;
    }

    @CanIgnoreReturnValue
    public Set<Object> convertToHashFloodingResistantImplementation() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(O_0001() + 1, 1.0f);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            linkedHashSet.add(O_0002()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f3481O_0001 = linkedHashSet;
        this.f3482O_0002 = null;
        this.elements = null;
        incrementModCount();
        return linkedHashSet;
    }

    @CheckForNull
    public Set<Object> delegateOrNull() {
        Object obj = this.f3481O_0001;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.f3484O_0006) {
            return i2;
        }
        return -1;
    }

    public void incrementModCount() {
        this.f3483O_0003 += 32;
    }

    public void init(int i) {
        org.eclipse.jetty.util.O_0007.O_0006("Expected size must be >= 0", i >= 0);
        this.f3483O_0003 = com.bumptech.glide.O_0003.O_0003(i, 1);
    }

    public void insertEntry(int i, Object obj, int i2, int i3) {
        O_0003()[i] = O_0039.O_0040(i2, 0, i3);
        O_0002()[i] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Object> iterator() {
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.iterator() : new O_0023(this);
    }

    public void moveLastEntry(int i, int i2) {
        Object obj = this.f3481O_0001;
        Objects.requireNonNull(obj);
        int[] iArrO_0003 = O_0003();
        Object[] objArrO_0002 = O_0002();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrO_0002[i] = null;
            iArrO_0003[i] = 0;
            return;
        }
        Object obj2 = objArrO_0002[i3];
        objArrO_0002[i] = obj2;
        objArrO_0002[i3] = null;
        iArrO_0003[i] = iArrO_0003[i3];
        iArrO_0003[i3] = 0;
        int iO_0035 = O_0039.O_0035(obj2) & i2;
        int iO_0053 = O_0039.O_0053(iO_0035, obj);
        if (iO_0053 == size) {
            O_0039.O_0050(obj, iO_0035, i + 1);
            return;
        }
        while (true) {
            int i4 = iO_0053 - 1;
            int i5 = iArrO_0003[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrO_0003[i4] = O_0039.O_0040(i5, i + 1, i2);
                return;
            }
            iO_0053 = i6;
        }
    }

    public boolean needsAllocArrays() {
        return this.f3481O_0001 == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return setDelegateOrNull.remove(obj);
        }
        int iO_0001 = O_0001();
        Object obj2 = this.f3481O_0001;
        Objects.requireNonNull(obj2);
        int iO_0038 = O_0039.O_0038(obj, null, iO_0001, obj2, O_0003(), O_0002(), null);
        if (iO_0038 == -1) {
            return false;
        }
        moveLastEntry(iO_0038, iO_0001);
        this.f3484O_0006--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i) {
        this.f3482O_0002 = Arrays.copyOf(O_0003(), i);
        this.elements = Arrays.copyOf(O_0002(), i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.size() : this.f3484O_0006;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        return setDelegateOrNull != null ? setDelegateOrNull.toArray() : Arrays.copyOf(O_0002(), this.f3484O_0006);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(size(), 1.0f);
            linkedHashSet.addAll(setDelegateOrNull);
            this.f3481O_0001 = linkedHashSet;
            return;
        }
        int i = this.f3484O_0006;
        if (i < O_0003().length) {
            resizeEntries(i);
        }
        int iO_0061 = O_0039.O_0061(i);
        int iO_0001 = O_0001();
        if (iO_0061 < iO_0001) {
            O_0006(iO_0001, iO_0061, 0, 0);
        }
    }

    public static <E> O_0056 create(Collection<? extends E> collection) {
        O_0056 o_0056CreateWithExpectedSize = createWithExpectedSize(collection.size());
        o_0056CreateWithExpectedSize.addAll(collection);
        return o_0056CreateWithExpectedSize;
    }

    public O_0056(int i) {
        init(i);
    }

    @SafeVarargs
    public static <E> O_0056 create(E... eArr) {
        O_0056 o_0056CreateWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(o_0056CreateWithExpectedSize, eArr);
        return o_0056CreateWithExpectedSize;
    }

    // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public Object[] toArray(Object[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<Object> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (Object[]) setDelegateOrNull.toArray(tArr);
        }
        Object[] objArrO_0002 = O_0002();
        int i = this.f3484O_0006;
        org.eclipse.jetty.util.O_0007.O_0012(0, i, objArrO_0002.length);
        if (tArr.length < i) {
            if (tArr.length != 0) {
                tArr = (Object[]) Arrays.copyOf(tArr, 0);
            }
            tArr = (Object[]) Arrays.copyOf(tArr, i);
        } else if (tArr.length > i) {
            tArr[i] = null;
        }
        System.arraycopy(objArrO_0002, 0, tArr, 0, i);
        return tArr;
    }
}
