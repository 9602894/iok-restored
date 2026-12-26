package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class O_0044 extends AbstractMap implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Object f3470O_0008 = new Object();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Object f3471O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient int f3472O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient int f3473O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public transient Set f3474O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public transient Set f3475O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient Collection f3476O_0009;

    @CheckForNull
    transient int[] entries;

    @CheckForNull
    transient Object[] keys;

    @CheckForNull
    transient Object[] values;

    public O_0044() {
        init(3);
    }

    public static Object access$100(O_0044 o_0044, int i) {
        return o_0044.O_0005()[i];
    }

    public static /* synthetic */ int access$1210(O_0044 o_0044) {
        int i = o_0044.f3473O_0003;
        o_0044.f3473O_0003 = i - 1;
        return i;
    }

    public static void access$1300(O_0044 o_0044, int i, Object obj) {
        o_0044.O_0009()[i] = obj;
    }

    public static Object access$600(O_0044 o_0044, int i) {
        return o_0044.O_0009()[i];
    }

    public static Object access$800(O_0044 o_0044) {
        Object obj = o_0044.f3471O_0001;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static <K, V> O_0044 create() {
        return new O_0044();
    }

    public static <K, V> O_0044 createWithExpectedSize(int i) {
        return new O_0044(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(p_0008.O_0001.O_0005(i, "Invalid size: "));
        }
        init(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<Object, Object>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<Object, Object> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final int O_0001() {
        return (1 << (this.f3472O_0002 & 31)) - 1;
    }

    public final int O_0002(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iO_0035 = O_0039.O_0035(obj);
        int iO_0001 = O_0001();
        Object obj2 = this.f3471O_0001;
        Objects.requireNonNull(obj2);
        int iO_0053 = O_0039.O_0053(iO_0035 & iO_0001, obj2);
        if (iO_0053 == 0) {
            return -1;
        }
        int i = ~iO_0001;
        int i2 = iO_0035 & i;
        do {
            int i3 = iO_0053 - 1;
            int i4 = O_0006()[i3];
            if ((i4 & i) == i2 && com.bumptech.glide.O_0006.O_0010(obj, O_0005()[i3])) {
                return i3;
            }
            iO_0053 = i4 & iO_0001;
        } while (iO_0053 != 0);
        return -1;
    }

    public final Object O_0003(Object obj) {
        boolean zNeedsAllocArrays = needsAllocArrays();
        Object obj2 = f3470O_0008;
        if (zNeedsAllocArrays) {
            return obj2;
        }
        int iO_0001 = O_0001();
        Object obj3 = this.f3471O_0001;
        Objects.requireNonNull(obj3);
        int iO_0038 = O_0039.O_0038(obj, null, iO_0001, obj3, O_0006(), O_0005(), null);
        if (iO_0038 == -1) {
            return obj2;
        }
        Object obj4 = O_0009()[iO_0038];
        moveLastEntry(iO_0038, iO_0001);
        this.f3473O_0003--;
        incrementModCount();
        return obj4;
    }

    public final int[] O_0006() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] O_0005() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] O_0009() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int O_0008(int i, int i2, int i3, int i4) {
        Object objO_0013 = O_0039.O_0013(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            O_0039.O_0050(objO_0013, i3 & i5, i4 + 1);
        }
        Object obj = this.f3471O_0001;
        Objects.requireNonNull(obj);
        int[] iArrO_0006 = O_0006();
        for (int i6 = 0; i6 <= i; i6++) {
            int iO_0053 = O_0039.O_0053(i6, obj);
            while (iO_0053 != 0) {
                int i7 = iO_0053 - 1;
                int i8 = iArrO_0006[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iO0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = O_0039.O_0053(i10, objO_0013);
                O_0039.O_0050(objO_0013, i10, iO_0053);
                iArrO_0006[i7] = O_0039.O_0040(i9, iO0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, i5);
                iO_0053 = i8 & i;
            }
        }
        this.f3471O_0001 = objO_0013;
        this.f3472O_0002 = O_0039.O_0040(this.f3472O_0002, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    public void accessEntry(int i) {
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    @CanIgnoreReturnValue
    public int allocArrays() {
        org.eclipse.jetty.util.O_0007.O_0013(needsAllocArrays(), "Arrays already allocated");
        int i = this.f3472O_0002;
        int iO_0061 = O_0039.O_0061(i);
        this.f3471O_0001 = O_0039.O_0013(iO_0061);
        this.f3472O_0002 = O_0039.O_0040(this.f3472O_0002, 32 - Integer.numberOfLeadingZeros(iO_0061 - 1), 31);
        this.entries = new int[i];
        this.keys = new Object[i];
        this.values = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.f3472O_0002 = com.bumptech.glide.O_0003.O_0003(size(), 3);
            mapDelegateOrNull.clear();
            this.f3471O_0001 = null;
            this.f3473O_0003 = 0;
            return;
        }
        Arrays.fill(O_0005(), 0, this.f3473O_0003, (Object) null);
        Arrays.fill(O_0009(), 0, this.f3473O_0003, (Object) null);
        Object obj = this.f3471O_0001;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(O_0006(), 0, this.f3473O_0003, 0);
        this.f3473O_0003 = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return O_0002(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i = 0; i < this.f3473O_0003; i++) {
            if (com.bumptech.glide.O_0006.O_0010(obj, O_0009()[i])) {
                return true;
            }
        }
        return false;
    }

    @CanIgnoreReturnValue
    public Map<Object, Object> convertToHashFloodingResistantImplementation() {
        Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(O_0001() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(O_0005()[iFirstEntryIndex], O_0009()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.f3471O_0001 = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<Object, Object>> createEntrySet() {
        return new O_0047(this, 0);
    }

    public Map<Object, Object> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    public Set<Object> createKeySet() {
        return new O_0047(this, 1);
    }

    public Collection<Object> createValues() {
        return new O_0037(this, 0);
    }

    @CheckForNull
    public Map<Object, Object> delegateOrNull() {
        Object obj = this.f3471O_0001;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        Set<Map.Entry<Object, Object>> set = this.f3475O_0005;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<Object, Object>> setCreateEntrySet = createEntrySet();
        this.f3475O_0005 = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<Object, Object>> entrySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new O_0042(this, 1);
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iO_0002 = O_0002(obj);
        if (iO_0002 == -1) {
            return null;
        }
        accessEntry(iO_0002);
        return O_0009()[iO_0002];
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.f3473O_0003) {
            return i2;
        }
        return -1;
    }

    public void incrementModCount() {
        this.f3472O_0002 += 32;
    }

    public void init(int i) {
        org.eclipse.jetty.util.O_0007.O_0006("Expected size must be >= 0", i >= 0);
        this.f3472O_0002 = com.bumptech.glide.O_0003.O_0003(i, 1);
    }

    public void insertEntry(int i, Object obj, Object obj2, int i2, int i3) {
        O_0006()[i] = O_0039.O_0040(i2, 0, i3);
        O_0005()[i] = obj;
        O_0009()[i] = obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.f3474O_0006;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.f3474O_0006 = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<Object> keySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new O_0042(this, 0);
    }

    public void moveLastEntry(int i, int i2) {
        Object obj = this.f3471O_0001;
        Objects.requireNonNull(obj);
        int[] iArrO_0006 = O_0006();
        Object[] objArrO_0005 = O_0005();
        Object[] objArrO_0009 = O_0009();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrO_0005[i] = null;
            objArrO_0009[i] = null;
            iArrO_0006[i] = 0;
            return;
        }
        Object obj2 = objArrO_0005[i3];
        objArrO_0005[i] = obj2;
        objArrO_0009[i] = objArrO_0009[i3];
        objArrO_0005[i3] = null;
        objArrO_0009[i3] = null;
        iArrO_0006[i] = iArrO_0006[i3];
        iArrO_0006[i3] = 0;
        int iO_0035 = O_0039.O_0035(obj2) & i2;
        int iO_0053 = O_0039.O_0053(iO_0035, obj);
        if (iO_0053 == size) {
            O_0039.O_0050(obj, iO_0035, i + 1);
            return;
        }
        while (true) {
            int i4 = iO_0053 - 1;
            int i5 = iArrO_0006[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrO_0006[i4] = O_0039.O_0040(i5, i + 1, i2);
                return;
            }
            iO_0053 = i6;
        }
    }

    public boolean needsAllocArrays() {
        return this.f3471O_0001 == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public Object put(Object obj, Object obj2) {
        int iO_0008;
        int iMin;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(obj, obj2);
        }
        int[] iArrO_0006 = O_0006();
        Object[] objArrO_0005 = O_0005();
        Object[] objArrO_0009 = O_0009();
        int i = this.f3473O_0003;
        int i2 = i + 1;
        int iO_0035 = O_0039.O_0035(obj);
        int iO_0001 = O_0001();
        int i3 = iO_0035 & iO_0001;
        Object obj3 = this.f3471O_0001;
        Objects.requireNonNull(obj3);
        int iO_0053 = O_0039.O_0053(i3, obj3);
        int i4 = 1;
        if (iO_0053 != 0) {
            int i5 = ~iO_0001;
            int i6 = iO_0035 & i5;
            int i7 = 0;
            while (true) {
                int i8 = iO_0053 - i4;
                int i9 = iArrO_0006[i8];
                if ((i9 & i5) == i6 && com.bumptech.glide.O_0006.O_0010(obj, objArrO_0005[i8])) {
                    Object obj4 = objArrO_0009[i8];
                    objArrO_0009[i8] = obj2;
                    accessEntry(i8);
                    return obj4;
                }
                int i10 = i9 & iO_0001;
                i7++;
                if (i10 == 0) {
                    if (i7 < 9) {
                        if (i2 <= iO_0001) {
                            iArrO_0006[i8] = O_0039.O_0040(i9, i2, iO_0001);
                            break;
                        }
                        iO_0008 = O_0008(iO_0001, O_0039.O_0028(iO_0001), iO_0035, i);
                        iO_0001 = iO_0008;
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(obj, obj2);
                }
                iO_0053 = i10;
                i4 = 1;
            }
        } else {
            if (i2 > iO_0001) {
                iO_0008 = O_0008(iO_0001, O_0039.O_0028(iO_0001), iO_0035, i);
                iO_0001 = iO_0008;
                return null;
            }
            Object obj5 = this.f3471O_0001;
            Objects.requireNonNull(obj5);
            O_0039.O_0050(obj5, i3, i2);
        }
        int length = O_0006().length;
        if (i2 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(iMin);
        }
        insertEntry(i, obj, obj2, iO_0035, iO_0001);
        this.f3473O_0003 = i2;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public Object remove(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        Object objO_0003 = O_0003(obj);
        if (objO_0003 == f3470O_0008) {
            return null;
        }
        return objO_0003;
    }

    public void resizeEntries(int i) {
        this.entries = Arrays.copyOf(O_0006(), i);
        this.keys = Arrays.copyOf(O_0005(), i);
        this.values = Arrays.copyOf(O_0009(), i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.f3473O_0003;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<? extends Object, ? extends Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.f3471O_0001 = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i = this.f3473O_0003;
        if (i < O_0006().length) {
            resizeEntries(i);
        }
        int iO_0061 = O_0039.O_0061(i);
        int iO_0001 = O_0001();
        if (iO_0061 < iO_0001) {
            O_0008(iO_0001, iO_0061, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.f3476O_0009;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.f3476O_0009 = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new O_0042(this, 2);
    }

    public O_0044(int i) {
        init(i);
    }
}
