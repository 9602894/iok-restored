package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f4148O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f4149O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4150O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4151O_0006;
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0008.O_0002 f4147O_0008 = new p_0008.O_0002("REMOVE_FROZEN", 1);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4145O_0005 = AtomicReferenceFieldUpdater.newUpdater(O_0007.class, Object.class, "_next");

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4146O_0009 = AtomicLongFieldUpdater.newUpdater(O_0007.class, "_state");

    public O_0007(int i, boolean z) {
        this.f4148O_0001 = i;
        this.f4149O_0002 = z;
        int i2 = i - 1;
        this.f4150O_0003 = i2;
        this.f4151O_0006 = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int O_0001(Object obj) {
        while (true) {
            long j = this._state;
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f4150O_0003;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (this.f4149O_0002 || this.f4151O_0006.get(i2 & i3) == null) {
                if (f4146O_0009.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    this.f4151O_0006.set(i2 & i3, obj);
                    O_0007 o_0007O_0005 = this;
                    while ((o_0007O_0005._state & 1152921504606846976L) != 0) {
                        o_0007O_0005 = o_0007O_0005.O_0005();
                        AtomicReferenceArray atomicReferenceArray = o_0007O_0005.f4151O_0006;
                        int i4 = o_0007O_0005.f4150O_0003 & i2;
                        Object obj2 = atomicReferenceArray.get(i4);
                        if ((obj2 instanceof O_0010) && ((O_0010) obj2).f4144O_0001 == i2) {
                            atomicReferenceArray.set(i4, obj);
                        } else {
                            o_0007O_0005 = null;
                        }
                        if (o_0007O_0005 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i5 = this.f4148O_0001;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean O_0002() {
        long j;
        do {
            j = this._state;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!f4146O_0009.compareAndSet(this, j, j | 2305843009213693952L));
        return true;
    }

    public final int O_0003() {
        long j = this._state;
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final boolean O_0006() {
        long j = this._state;
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final O_0007 O_0005() {
        long j;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            j = this._state;
            if ((j & 1152921504606846976L) != 0) {
                break;
            }
            long j2 = j | 1152921504606846976L;
            if (f4146O_0009.compareAndSet(this, j, j2)) {
                j = j2;
                break;
            }
        }
        while (true) {
            O_0007 o_0007 = (O_0007) this._next;
            if (o_0007 != null) {
                return o_0007;
            }
            O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = new O_0007(this.f4148O_0001 * 2, this.f4149O_0002);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.f4150O_0003;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object o_0010 = this.f4151O_0006.get(i4);
                if (o_0010 == null) {
                    o_0010 = new O_0010(i);
                }
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f4151O_0006.set(o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f4150O_0003 & i, o_0010);
                i++;
            }
            o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1._state = (-1152921504606846977L) & j;
            do {
                atomicReferenceFieldUpdater = f4145O_0005;
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1)) {
                    break;
                }
            } while (atomicReferenceFieldUpdater.get(this) == null);
        }
    }

    public final Object O_0009() {
        while (true) {
            long j = this._state;
            if ((j & 1152921504606846976L) != 0) {
                return f4147O_0008;
            }
            int i = (int) (j & 1073741823);
            int i2 = this.f4150O_0003;
            int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 == i4) {
                return null;
            }
            Object obj = this.f4151O_0006.get(i4);
            if (obj == null) {
                if (this.f4149O_0002) {
                    return null;
                }
            } else {
                if (obj instanceof O_0010) {
                    return null;
                }
                long j2 = (i + 1) & 1073741823;
                if (f4146O_0009.compareAndSet(this, j, (j & (-1073741824)) | j2)) {
                    this.f4151O_0006.set(this.f4150O_0003 & i, null);
                    return obj;
                }
                if (this.f4149O_0002) {
                    O_0007 o_0007O_0005 = this;
                    while (true) {
                        long j3 = o_0007O_0005._state;
                        int i5 = (int) (j3 & 1073741823);
                        if ((j3 & 1152921504606846976L) != 0) {
                            o_0007O_0005 = o_0007O_0005.O_0005();
                        } else {
                            if (f4146O_0009.compareAndSet(o_0007O_0005, j3, (j3 & (-1073741824)) | j2)) {
                                o_0007O_0005.f4151O_0006.set(o_0007O_0005.f4150O_0003 & i5, null);
                                o_0007O_0005 = null;
                            } else {
                                continue;
                            }
                        }
                        if (o_0007O_0005 == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
