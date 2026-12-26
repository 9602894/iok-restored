package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0096 extends ReentrantLock {
    volatile int count;

    @Weak
    final O_0109 map;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();

    @CheckForNull
    volatile AtomicReferenceArray<O_0052> table;
    int threshold;

    public O_0096(O_0109 o_0109, int i) {
        this.map = o_0109;
        initTable(newEntryArray(i));
    }

    public static <K, V, E extends O_0052> boolean isCollected(E e) {
        return e.getValue() == null;
    }

    public abstract O_0052 castForTesting(O_0052 o_0052);

    public void clear() {
        if (this.count != 0) {
            lock();
            try {
                AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    atomicReferenceArray.set(i, null);
                }
                maybeClearReferenceQueues();
                this.readCount.set(0);
                this.modCount++;
                this.count = 0;
            } finally {
                unlock();
            }
        }
    }

    public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
        while (referenceQueue.poll() != null) {
        }
    }

    @CanIgnoreReturnValue
    public boolean clearValueForTesting(Object obj, int i, O_0122 o_0122) {
        lock();
        try {
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (((O_0195) o_0052O_0001).O_0002() != o_0122) {
                        return false;
                    }
                    atomicReferenceArray.set(length, removeFromChain(o_0052, o_0052O_0001));
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public boolean containsKey(Object obj, int i) {
        try {
            boolean z = false;
            if (this.count == 0) {
                return false;
            }
            O_0052 liveEntry = getLiveEntry(obj, i);
            if (liveEntry != null && liveEntry.getValue() != null) {
                z = true;
            }
            return z;
        } finally {
            postReadCleanup();
        }
    }

    public boolean containsValue(Object obj) {
        try {
            if (this.count != 0) {
                AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i = 0; i < length; i++) {
                    for (O_0052 o_0052O_0001 = atomicReferenceArray.get(i); o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                        Object liveValue = getLiveValue(o_0052O_0001);
                        if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            postReadCleanup();
        }
    }

    @CheckForNull
    public O_0052 copyEntry(O_0052 o_0052, O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        return this.map.entryHelper.O_0002(self(), o_0052, o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001);
    }

    public O_0052 copyForTesting(O_0052 o_0052, @CheckForNull O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        return this.map.entryHelper.O_0002(self(), castForTesting(o_0052), castForTesting(o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001));
    }

    @GuardedBy("this")
    public void drainKeyReferenceQueue(ReferenceQueue<Object> referenceQueue) {
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            this.map.reclaimKey((O_0052) objPoll);
            i++;
        } while (i != 16);
    }

    @GuardedBy("this")
    public void drainValueReferenceQueue(ReferenceQueue<Object> referenceQueue) {
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            this.map.reclaimValue((O_0122) objPoll);
            i++;
        } while (i != 16);
    }

    @GuardedBy("this")
    public void expand() {
        AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i = this.count;
        AtomicReferenceArray<O_0052> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
        this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
        int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
        for (int i2 = 0; i2 < length; i2++) {
            O_0052 o_0052O_0001 = atomicReferenceArray.get(i2);
            if (o_0052O_0001 != null) {
                O_0052 o_0052O_00012 = o_0052O_0001.O_0001();
                int iO_0003 = o_0052O_0001.O_0003() & length2;
                if (o_0052O_00012 == null) {
                    atomicReferenceArrayNewEntryArray.set(iO_0003, o_0052O_0001);
                } else {
                    O_0052 o_0052 = o_0052O_0001;
                    while (o_0052O_00012 != null) {
                        int iO_00032 = o_0052O_00012.O_0003() & length2;
                        if (iO_00032 != iO_0003) {
                            o_0052 = o_0052O_00012;
                            iO_0003 = iO_00032;
                        }
                        o_0052O_00012 = o_0052O_00012.O_0001();
                    }
                    atomicReferenceArrayNewEntryArray.set(iO_0003, o_0052);
                    while (o_0052O_0001 != o_0052) {
                        int iO_00033 = o_0052O_0001.O_0003() & length2;
                        O_0052 o_0052CopyEntry = copyEntry(o_0052O_0001, atomicReferenceArrayNewEntryArray.get(iO_00033));
                        if (o_0052CopyEntry != null) {
                            atomicReferenceArrayNewEntryArray.set(iO_00033, o_0052CopyEntry);
                        } else {
                            i--;
                        }
                        o_0052O_0001 = o_0052O_0001.O_0001();
                    }
                }
            }
        }
        this.table = atomicReferenceArrayNewEntryArray;
        this.count = i;
    }

    @CheckForNull
    public Object get(Object obj, int i) {
        try {
            O_0052 liveEntry = getLiveEntry(obj, i);
            if (liveEntry == null) {
                return null;
            }
            Object value = liveEntry.getValue();
            if (value == null) {
                tryDrainReferenceQueues();
            }
            return value;
        } finally {
            postReadCleanup();
        }
    }

    @CheckForNull
    public O_0052 getEntry(Object obj, int i) {
        if (this.count == 0) {
            return null;
        }
        for (O_0052 first = getFirst(i); first != null; first = first.O_0001()) {
            if (first.O_0003() == i) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    @CheckForNull
    public O_0052 getFirst(int i) {
        AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
    }

    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        throw new AssertionError();
    }

    @CheckForNull
    public O_0052 getLiveEntry(Object obj, int i) {
        return getEntry(obj, i);
    }

    @CheckForNull
    public Object getLiveValue(O_0052 o_0052) {
        if (o_0052.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        Object value = o_0052.getValue();
        if (value != null) {
            return value;
        }
        tryDrainReferenceQueues();
        return null;
    }

    @CheckForNull
    public Object getLiveValueForTesting(O_0052 o_0052) {
        return getLiveValue(castForTesting(o_0052));
    }

    public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
        throw new AssertionError();
    }

    public O_0122 getWeakValueReferenceForTesting(O_0052 o_0052) {
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<O_0052> atomicReferenceArray) {
        this.threshold = (atomicReferenceArray.length() * 3) / 4;
        this.table = atomicReferenceArray;
    }

    public void maybeClearReferenceQueues() {
    }

    @GuardedBy("this")
    public void maybeDrainReferenceQueues() {
    }

    public AtomicReferenceArray<O_0052> newEntryArray(int i) {
        return new AtomicReferenceArray<>(i);
    }

    public O_0052 newEntryForTesting(Object obj, int i, @CheckForNull O_0052 o_0052) {
        return this.map.entryHelper.O_0009(self(), obj, i, castForTesting(o_0052));
    }

    public O_0122 newWeakValueReferenceForTesting(O_0052 o_0052, Object obj) {
        throw new AssertionError();
    }

    public void postReadCleanup() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            runCleanup();
        }
    }

    @GuardedBy("this")
    public void preWriteCleanup() {
        runLockedCleanup();
    }

    @CheckForNull
    public Object put(Object obj, int i, Object obj2, boolean z) {
        lock();
        try {
            preWriteCleanup();
            int i2 = this.count + 1;
            if (i2 > this.threshold) {
                expand();
                i2 = this.count + 1;
            }
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = o_0052O_0001.getValue();
                    if (value == null) {
                        this.modCount++;
                        setValue(o_0052O_0001, obj2);
                        this.count = this.count;
                        return null;
                    }
                    if (z) {
                        return value;
                    }
                    this.modCount++;
                    setValue(o_0052O_0001, obj2);
                    return value;
                }
            }
            this.modCount++;
            O_0052 o_0052O_0009 = this.map.entryHelper.O_0009(self(), obj, i, o_0052);
            setValue(o_0052O_0009, obj2);
            atomicReferenceArray.set(length, o_0052O_0009);
            this.count = i2;
            return null;
        } finally {
            unlock();
        }
    }

    @CanIgnoreReturnValue
    public boolean reclaimKey(O_0052 o_0052, int i) {
        lock();
        try {
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = i & (atomicReferenceArray.length() - 1);
            O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                if (o_0052O_0001 == o_0052) {
                    this.modCount++;
                    O_0052 o_0052RemoveFromChain = removeFromChain(o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001, o_0052O_0001);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, o_0052RemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    @CanIgnoreReturnValue
    public boolean reclaimValue(Object obj, int i, O_0122 o_0122) {
        lock();
        try {
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (((O_0195) o_0052O_0001).O_0002() != o_0122) {
                        return false;
                    }
                    this.modCount++;
                    O_0052 o_0052RemoveFromChain = removeFromChain(o_0052, o_0052O_0001);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, o_0052RemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public Object remove(Object obj, int i) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = o_0052O_0001.getValue();
                    if (value == null && !isCollected(o_0052O_0001)) {
                        return null;
                    }
                    this.modCount++;
                    O_0052 o_0052RemoveFromChain = removeFromChain(o_0052, o_0052O_0001);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, o_0052RemoveFromChain);
                    this.count = i2;
                    return value;
                }
            }
            return null;
        } finally {
            unlock();
        }
    }

    @GuardedBy("this")
    public boolean removeEntryForTesting(O_0052 o_0052) {
        int iO_0003 = o_0052.O_0003();
        AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
        int length = iO_0003 & (atomicReferenceArray.length() - 1);
        O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001 = atomicReferenceArray.get(length);
        for (O_0052 o_0052O_0001 = o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
            if (o_0052O_0001 == o_0052) {
                this.modCount++;
                O_0052 o_0052RemoveFromChain = removeFromChain(o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001, o_0052O_0001);
                int i = this.count - 1;
                atomicReferenceArray.set(length, o_0052RemoveFromChain);
                this.count = i;
                return true;
            }
        }
        return false;
    }

    @CheckForNull
    @GuardedBy("this")
    public O_0052 removeFromChain(O_0052 o_0052, O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        int i = this.count;
        O_0052 o_0052O_0001 = o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001.O_0001();
        while (o_0052 != o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
            O_0052 o_0052CopyEntry = copyEntry(o_0052, o_0052O_0001);
            if (o_0052CopyEntry != null) {
                o_0052O_0001 = o_0052CopyEntry;
            } else {
                i--;
            }
            o_0052 = o_0052.O_0001();
        }
        this.count = i;
        return o_0052O_0001;
    }

    @CheckForNull
    public O_0052 removeFromChainForTesting(O_0052 o_0052, O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        return removeFromChain(castForTesting(o_0052), castForTesting(o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001));
    }

    @CanIgnoreReturnValue
    public boolean removeTableEntryForTesting(O_0052 o_0052) {
        return removeEntryForTesting(castForTesting(o_0052));
    }

    public boolean replace(Object obj, int i, Object obj2, Object obj3) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = o_0052O_0001.getValue();
                    if (value != null) {
                        if (!this.map.valueEquivalence().equivalent(obj2, value)) {
                            return false;
                        }
                        this.modCount++;
                        setValue(o_0052O_0001, obj3);
                        return true;
                    }
                    if (isCollected(o_0052O_0001)) {
                        this.modCount++;
                        O_0052 o_0052RemoveFromChain = removeFromChain(o_0052, o_0052O_0001);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, o_0052RemoveFromChain);
                        this.count = i2;
                    }
                    return false;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public void runCleanup() {
        runLockedCleanup();
    }

    public void runLockedCleanup() {
        if (tryLock()) {
            try {
                maybeDrainReferenceQueues();
                this.readCount.set(0);
            } finally {
                unlock();
            }
        }
    }

    public abstract O_0096 self();

    public void setTableEntryForTesting(int i, O_0052 o_0052) {
        this.table.set(i, castForTesting(o_0052));
    }

    public void setValue(O_0052 o_0052, Object obj) {
        this.map.entryHelper.O_0005(self(), o_0052, obj);
    }

    public void setValueForTesting(O_0052 o_0052, Object obj) {
        this.map.entryHelper.O_0005(self(), castForTesting(o_0052), obj);
    }

    public void setWeakValueReferenceForTesting(O_0052 o_0052, O_0122 o_0122) {
        throw new AssertionError();
    }

    public void tryDrainReferenceQueues() {
        if (tryLock()) {
            try {
                maybeDrainReferenceQueues();
            } finally {
                unlock();
            }
        }
    }

    public boolean remove(Object obj, int i, Object obj2) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            O_0052 o_0052O_0001 = o_0052;
            while (true) {
                boolean z = false;
                if (o_0052O_0001 == null) {
                    return false;
                }
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (this.map.valueEquivalence().equivalent(obj2, o_0052O_0001.getValue())) {
                        z = true;
                    } else if (!isCollected(o_0052O_0001)) {
                        return false;
                    }
                    this.modCount++;
                    O_0052 o_0052RemoveFromChain = removeFromChain(o_0052, o_0052O_0001);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, o_0052RemoveFromChain);
                    this.count = i2;
                    return z;
                }
                o_0052O_0001 = o_0052O_0001.O_0001();
            }
        } finally {
            unlock();
        }
    }

    @CheckForNull
    public Object replace(Object obj, int i, Object obj2) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<O_0052> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            O_0052 o_0052 = atomicReferenceArray.get(length);
            for (O_0052 o_0052O_0001 = o_0052; o_0052O_0001 != null; o_0052O_0001 = o_0052O_0001.O_0001()) {
                Object key = o_0052O_0001.getKey();
                if (o_0052O_0001.O_0003() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = o_0052O_0001.getValue();
                    if (value == null) {
                        if (isCollected(o_0052O_0001)) {
                            this.modCount++;
                            O_0052 o_0052RemoveFromChain = removeFromChain(o_0052, o_0052O_0001);
                            int i2 = this.count - 1;
                            atomicReferenceArray.set(length, o_0052RemoveFromChain);
                            this.count = i2;
                        }
                        return null;
                    }
                    this.modCount++;
                    setValue(o_0052O_0001, obj2);
                    return value;
                }
            }
            return null;
        } finally {
            unlock();
        }
    }
}
