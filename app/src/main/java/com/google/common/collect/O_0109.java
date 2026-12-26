package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0109 extends AbstractMap implements ConcurrentMap, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final O_0122 UNSET_WEAK_VALUE_REFERENCE = new O_0279();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient O_0204 entryHelper;

    @CheckForNull
    @LazyInit
    transient Set<Map.Entry<Object, Object>> entrySet;
    final com.google.common.base.O_0013 keyEquivalence;

    @CheckForNull
    @LazyInit
    transient Set<Object> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient O_0096[] segments;

    @CheckForNull
    @LazyInit
    transient Collection<Object> values;

    public O_0109(O_0114 o_0114, O_0204 o_0204) {
        int i = o_0114.f3591O_0003;
        this.concurrencyLevel = Math.min(i == -1 ? 4 : i, 65536);
        this.keyEquivalence = (com.google.common.base.O_0013) com.bumptech.glide.O_0003.O_0006(o_0114.f3594O_0009, o_0114.O_0001().defaultEquivalence());
        this.entryHelper = o_0204;
        int i2 = o_0114.f3590O_0002;
        int iMin = Math.min(i2 == -1 ? 16 : i2, 1073741824);
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.concurrencyLevel) {
            i6++;
            i5 <<= 1;
        }
        this.segmentShift = 32 - i6;
        this.segmentMask = i5 - 1;
        this.segments = newSegmentArray(i5);
        int i7 = iMin / i5;
        while (i3 < (i5 * i7 < iMin ? i7 + 1 : i7)) {
            i3 <<= 1;
        }
        while (true) {
            O_0096[] o_0096Arr = this.segments;
            if (i4 >= o_0096Arr.length) {
                return;
            }
            o_0096Arr[i4] = createSegment(i3);
            i4++;
        }
    }

    public static <K, V> O_0109 create(O_0114 o_0114) {
        O_0090 o_0090O_0001 = o_0114.O_0001();
        O_0090 o_0090 = O_0090.STRONG;
        if (o_0090O_0001 == o_0090 && o_0114.O_0002() == o_0090) {
            return new O_0109(o_0114, O_0146.f3611O_0003);
        }
        if (o_0114.O_0001() == o_0090 && o_0114.O_0002() == O_0090.WEAK) {
            return new O_0109(o_0114, O_0146.f3612O_0006);
        }
        O_0090 o_0090O_00012 = o_0114.O_0001();
        O_0090 o_00902 = O_0090.WEAK;
        if (o_0090O_00012 == o_00902 && o_0114.O_0002() == o_0090) {
            return new O_0109(o_0114, O_0146.f3614O_0009);
        }
        if (o_0114.O_0001() == o_00902 && o_0114.O_0002() == o_00902) {
            return new O_0109(o_0114, O_0146.f3615O_0008);
        }
        throw new AssertionError();
    }

    public static <K> O_0109 createWithDummyValues(O_0114 o_0114) {
        O_0090 o_0090O_0001 = o_0114.O_0001();
        O_0090 o_0090 = O_0090.STRONG;
        if (o_0090O_0001 == o_0090 && o_0114.O_0002() == o_0090) {
            return new O_0109(o_0114, O_0146.f3610O_0002);
        }
        O_0090 o_0090O_00012 = o_0114.O_0001();
        O_0090 o_00902 = O_0090.WEAK;
        if (o_0090O_00012 == o_00902 && o_0114.O_0002() == o_0090) {
            return new O_0109(o_0114, O_0146.f3613O_0005);
        }
        if (o_0114.O_0002() == o_00902) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    public static <K, V, E extends O_0052> O_0122 unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (O_0096 o_0096 : this.segments) {
            o_0096.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        O_0096[] o_0096Arr = this.segments;
        long j = -1;
        int i = 0;
        while (i < 3) {
            long j2 = 0;
            for (O_0096 o_0096 : o_0096Arr) {
                int i2 = o_0096.count;
                AtomicReferenceArray<O_0052> atomicReferenceArray = o_0096.table;
                for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                    for (O_0052 o_0052O_0001 = atomicReferenceArray.get(i3); o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                        Object liveValue = o_0096.getLiveValue(o_0052O_0001);
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j2 += (long) o_0096.modCount;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
        }
        return false;
    }

    public O_0052 copyEntry(O_0052 o_0052, O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        return segmentFor(o_0052.O_0003()).copyEntry(o_0052, o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001);
    }

    public O_0096 createSegment(int i) {
        return this.entryHelper.O_0001(this, i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<Object, Object>> entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        O_0203 o_0203 = new O_0203(this, 0);
        this.entrySet = o_0203;
        return o_0203;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    @CheckForNull
    public O_0052 getEntry(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).getEntry(obj, iHash);
    }

    @CheckForNull
    public Object getLiveValue(O_0052 o_0052) {
        if (o_0052.getKey() == null) {
            return null;
        }
        return o_0052.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        O_0096[] o_0096Arr = this.segments;
        long j = 0;
        for (int i = 0; i < o_0096Arr.length; i++) {
            if (o_0096Arr[i].count != 0) {
                return false;
            }
            j += (long) o_0096Arr[i].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < o_0096Arr.length; i2++) {
            if (o_0096Arr[i2].count != 0) {
                return false;
            }
            j -= (long) o_0096Arr[i2].modCount;
        }
        return j == 0;
    }

    public boolean isLiveForTesting(O_0052 o_0052) {
        return segmentFor(o_0052.O_0003()).getLiveValueForTesting(o_0052) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        O_0203 o_0203 = new O_0203(this, 1);
        this.keySet = o_0203;
        return o_0203;
    }

    public O_0090 keyStrength() {
        return this.entryHelper.O_0003();
    }

    public final O_0096[] newSegmentArray(int i) {
        return new O_0096[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, false);
    }

    // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry<Object, Object> entry : (Iterable<Map.Entry<Object, Object>>) map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    @CheckForNull
    public Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, true);
    }

    public void reclaimKey(O_0052 o_0052) {
        int iO_0003 = o_0052.O_0003();
        segmentFor(iO_0003).reclaimKey(o_0052, iO_0003);
    }

    public void reclaimValue(O_0122 o_0122) {
        O_0052 o_0052O_0002 = o_0122.O_0002();
        int iO_0003 = o_0052O_0002.O_0003();
        segmentFor(iO_0003).reclaimValue(o_0052O_0002.getKey(), iO_0003, o_0122);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public Object remove(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    @CheckForNull
    public Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2);
    }

    public O_0096 segmentFor(int i) {
        return this.segments[(i >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (O_0096 o_0096 : this.segments) {
            j += (long) o_0096.count;
        }
        return com.bumptech.glide.O_0003.O_0016(j);
    }

    public com.google.common.base.O_0013 valueEquivalence() {
        return this.entryHelper.O_0006().defaultEquivalence();
    }

    public O_0090 valueStrength() {
        return this.entryHelper.O_0006();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        O_0037 o_0037 = new O_0037(this, 1);
        this.values = o_0037;
        return o_0037;
    }

    public Object writeReplace() {
        return new O_0330(this.entryHelper.O_0003(), this.entryHelper.O_0006(), this.keyEquivalence, this.entryHelper.O_0006().defaultEquivalence(), this.concurrencyLevel, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean replace(Object obj, @CheckForNull Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2, obj3);
    }
}
