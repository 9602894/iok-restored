package org.eclipse.jetty.util;

import java.util.AbstractList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends AbstractList implements BlockingQueue {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f4450O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final AtomicInteger f4451O_0002 = new AtomicInteger();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4452O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile int f4453O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Object[] f4454O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final ReentrantLock f4455O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final Condition f4456O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f4457O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final ReentrantLock f4458O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f4459O_0012;

    public O_0001(int i, int i2) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f4455O_0009 = reentrantLock;
        this.f4456O_0008 = reentrantLock.newCondition();
        this.f4458O_0007 = new ReentrantLock();
        this.f4454O_0005 = new Object[i];
        this.f4453O_0006 = i;
        this.f4452O_0003 = i2;
        this.f4450O_0001 = Integer.MAX_VALUE;
    }

    public final boolean O_0001() {
        int i;
        if (this.f4452O_0003 <= 0) {
            return false;
        }
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            try {
                int i2 = this.f4457O_0010;
                int i3 = this.f4459O_0012;
                int i4 = this.f4453O_0006 + this.f4452O_0003;
                Object[] objArr = new Object[i4];
                if (i2 < i3) {
                    i = i3 - i2;
                    System.arraycopy(this.f4454O_0005, i2, objArr, 0, i);
                } else if (i2 > i3 || this.f4451O_0002.get() > 0) {
                    int i5 = (this.f4453O_0006 + i3) - i2;
                    int i6 = this.f4453O_0006 - i2;
                    System.arraycopy(this.f4454O_0005, i2, objArr, 0, i6);
                    System.arraycopy(this.f4454O_0005, 0, objArr, i6, i3);
                    i = i5;
                } else {
                    i = 0;
                }
                this.f4454O_0005 = objArr;
                this.f4453O_0006 = i4;
                this.f4457O_0010 = 0;
                this.f4459O_0012 = i;
                this.f4455O_0009.unlock();
                this.f4458O_0007.unlock();
                return true;
            } catch (Throwable th) {
                this.f4455O_0009.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.concurrent.BlockingQueue, java.util.Queue
    public final boolean add(Object obj) {
        return offer(obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        ReentrantLock reentrantLock = this.f4458O_0007;
        reentrantLock.lock();
        ReentrantLock reentrantLock2 = this.f4455O_0009;
        try {
            reentrantLock2.lock();
            try {
                this.f4457O_0010 = 0;
                this.f4459O_0012 = 0;
                this.f4451O_0002.set(0);
                reentrantLock2.unlock();
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final Object element() {
        Object objPeek = peek();
        if (objPeek != null) {
            return objPeek;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            if (i >= 0) {
                try {
                    if (i < this.f4451O_0002.get()) {
                        int i2 = this.f4457O_0010 + i;
                        if (i2 >= this.f4453O_0006) {
                            i2 -= this.f4453O_0006;
                        }
                        Object obj = this.f4454O_0005[i2];
                        this.f4455O_0009.unlock();
                        this.f4458O_0007.unlock();
                        return obj;
                    }
                } catch (Throwable th) {
                    this.f4455O_0009.unlock();
                    throw th;
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f4451O_0002 + ")");
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f4451O_0002.get() == 0;
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public final boolean offer(Object obj) {
        obj.getClass();
        this.f4458O_0007.lock();
        try {
            if (this.f4451O_0002.get() < this.f4450O_0001) {
                if (this.f4451O_0002.get() == this.f4453O_0006) {
                    this.f4455O_0009.lock();
                    try {
                        if (O_0001()) {
                            this.f4455O_0009.unlock();
                        } else {
                            this.f4455O_0009.unlock();
                        }
                    } catch (Throwable th) {
                        this.f4455O_0009.unlock();
                        throw th;
                    }
                }
                Object[] objArr = this.f4454O_0005;
                int i = this.f4459O_0012;
                objArr[i] = obj;
                this.f4459O_0012 = (i + 1) % this.f4453O_0006;
                boolean z = this.f4451O_0002.getAndIncrement() == 0;
                this.f4458O_0007.unlock();
                if (z) {
                    this.f4455O_0009.lock();
                    try {
                        this.f4456O_0008.signal();
                    } finally {
                        this.f4455O_0009.unlock();
                    }
                }
                return true;
            }
            this.f4458O_0007.unlock();
            return false;
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object peek() {
        AtomicInteger atomicInteger = this.f4451O_0002;
        if (atomicInteger.get() == 0) {
            return null;
        }
        ReentrantLock reentrantLock = this.f4455O_0009;
        reentrantLock.lock();
        try {
            return atomicInteger.get() > 0 ? this.f4454O_0005[this.f4457O_0010] : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        Object obj = null;
        if (this.f4451O_0002.get() == 0) {
            return null;
        }
        this.f4455O_0009.lock();
        try {
            if (this.f4451O_0002.get() > 0) {
                int i = this.f4457O_0010;
                Object[] objArr = this.f4454O_0005;
                Object obj2 = objArr[i];
                objArr[i] = null;
                this.f4457O_0010 = (i + 1) % this.f4453O_0006;
                if (this.f4451O_0002.decrementAndGet() > 0) {
                    this.f4456O_0008.signal();
                }
                obj = obj2;
            }
            return obj;
        } finally {
            this.f4455O_0009.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final void put(Object obj) {
        if (!offer(obj)) {
            throw new IllegalStateException("full");
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            try {
                int i = this.f4453O_0006 - this.f4451O_0002.get();
                this.f4455O_0009.unlock();
                this.f4458O_0007.unlock();
                return i;
            } catch (Throwable th) {
                this.f4455O_0009.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object remove() {
        Object objPoll = poll();
        if (objPoll != null) {
            return objPoll;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        obj.getClass();
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            if (i >= 0) {
                try {
                    if (i < this.f4451O_0002.get()) {
                        int i2 = this.f4457O_0010 + i;
                        if (i2 >= this.f4453O_0006) {
                            i2 -= this.f4453O_0006;
                        }
                        Object[] objArr = this.f4454O_0005;
                        Object obj2 = objArr[i2];
                        objArr[i2] = obj;
                        this.f4455O_0009.unlock();
                        this.f4458O_0007.unlock();
                        return obj2;
                    }
                } catch (Throwable th) {
                    this.f4455O_0009.unlock();
                    throw th;
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f4451O_0002 + ")");
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4451O_0002.get();
    }

    @Override // java.util.concurrent.BlockingQueue
    public final Object take() throws InterruptedException {
        this.f4455O_0009.lockInterruptibly();
        while (this.f4451O_0002.get() == 0) {
            try {
                try {
                    this.f4456O_0008.await();
                } catch (InterruptedException e) {
                    this.f4456O_0008.signal();
                    throw e;
                }
            } catch (Throwable th) {
                this.f4455O_0009.unlock();
                throw th;
            }
        }
        int i = this.f4457O_0010;
        Object[] objArr = this.f4454O_0005;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f4457O_0010 = (i + 1) % this.f4453O_0006;
        if (this.f4451O_0002.decrementAndGet() > 0) {
            this.f4456O_0008.signal();
        }
        this.f4455O_0009.unlock();
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        obj.getClass();
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            if (i >= 0) {
                try {
                    if (i <= this.f4451O_0002.get()) {
                        if (i == this.f4451O_0002.get()) {
                            offer(obj);
                        } else {
                            if (this.f4459O_0012 == this.f4457O_0010 && !O_0001()) {
                                throw new IllegalStateException("full");
                            }
                            int i2 = this.f4457O_0010 + i;
                            if (i2 >= this.f4453O_0006) {
                                i2 -= this.f4453O_0006;
                            }
                            this.f4451O_0002.incrementAndGet();
                            int i3 = (this.f4459O_0012 + 1) % this.f4453O_0006;
                            this.f4459O_0012 = i3;
                            if (i2 < i3) {
                                Object[] objArr = this.f4454O_0005;
                                System.arraycopy(objArr, i2, objArr, i2 + 1, i3 - i2);
                                this.f4454O_0005[i2] = obj;
                            } else {
                                if (i3 > 0) {
                                    Object[] objArr2 = this.f4454O_0005;
                                    System.arraycopy(objArr2, 0, objArr2, 1, i3);
                                    Object[] objArr3 = this.f4454O_0005;
                                    objArr3[0] = objArr3[this.f4453O_0006 - 1];
                                }
                                Object[] objArr4 = this.f4454O_0005;
                                System.arraycopy(objArr4, i2, objArr4, i2 + 1, (this.f4453O_0006 - i2) - 1);
                                this.f4454O_0005[i2] = obj;
                            }
                        }
                        this.f4455O_0009.unlock();
                        this.f4458O_0007.unlock();
                        return;
                    }
                } catch (Throwable th) {
                    this.f4455O_0009.unlock();
                    throw th;
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f4451O_0002 + ")");
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int drainTo(Collection collection, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        this.f4458O_0007.lock();
        try {
            this.f4455O_0009.lock();
            if (i >= 0) {
                try {
                    if (i < this.f4451O_0002.get()) {
                        int i2 = this.f4457O_0010 + i;
                        if (i2 >= this.f4453O_0006) {
                            i2 -= this.f4453O_0006;
                        }
                        Object[] objArr = this.f4454O_0005;
                        Object obj = objArr[i2];
                        int i3 = this.f4459O_0012;
                        if (i2 < i3) {
                            System.arraycopy(objArr, i2 + 1, objArr, i2, i3 - i2);
                            this.f4459O_0012--;
                            this.f4451O_0002.decrementAndGet();
                        } else {
                            System.arraycopy(objArr, i2 + 1, objArr, i2, (this.f4453O_0006 - i2) - 1);
                            if (this.f4459O_0012 > 0) {
                                Object[] objArr2 = this.f4454O_0005;
                                int i4 = this.f4453O_0006;
                                Object[] objArr3 = this.f4454O_0005;
                                objArr2[i4] = objArr3[0];
                                System.arraycopy(objArr3, 1, objArr3, 0, this.f4459O_0012 - 1);
                                this.f4459O_0012--;
                            } else {
                                this.f4459O_0012 = this.f4453O_0006 - 1;
                            }
                            this.f4451O_0002.decrementAndGet();
                        }
                        this.f4455O_0009.unlock();
                        this.f4458O_0007.unlock();
                        return obj;
                    }
                } catch (Throwable th) {
                    this.f4455O_0009.unlock();
                    throw th;
                }
            }
            throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f4451O_0002 + ")");
        } catch (Throwable th2) {
            this.f4458O_0007.unlock();
            throw th2;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final Object poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        this.f4455O_0009.lockInterruptibly();
        while (this.f4451O_0002.get() == 0) {
            try {
                try {
                    if (nanos <= 0) {
                        this.f4455O_0009.unlock();
                        return null;
                    }
                    nanos = this.f4456O_0008.awaitNanos(nanos);
                } catch (InterruptedException e) {
                    this.f4456O_0008.signal();
                    throw e;
                }
            } catch (Throwable th) {
                this.f4455O_0009.unlock();
                throw th;
            }
        }
        Object[] objArr = this.f4454O_0005;
        int i = this.f4457O_0010;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f4457O_0010 = (i + 1) % this.f4453O_0006;
        if (this.f4451O_0002.decrementAndGet() > 0) {
            this.f4456O_0008.signal();
        }
        this.f4455O_0009.unlock();
        return obj;
    }

    @Override // java.util.concurrent.BlockingQueue
    public final boolean offer(Object obj, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
