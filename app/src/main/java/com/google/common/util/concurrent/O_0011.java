package com.google.common.util.concurrent;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0011 extends p_0050.O_0003 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Unsafe f3746O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final long f3747O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final long f3748O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final long f3749O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final long f3750O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final long f3751O_0008;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new O_0004());
            }
            try {
                f3748O_0006 = unsafe.objectFieldOffset(O_0016.class.getDeclaredField("O_0003"));
                f3747O_0003 = unsafe.objectFieldOffset(O_0016.class.getDeclaredField("O_0002"));
                f3749O_0005 = unsafe.objectFieldOffset(O_0016.class.getDeclaredField("O_0001"));
                f3750O_0009 = unsafe.objectFieldOffset(O_0015.class.getDeclaredField("O_0001"));
                f3751O_0008 = unsafe.objectFieldOffset(O_0015.class.getDeclaredField("O_0002"));
                f3746O_0002 = unsafe;
            } catch (NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        } catch (PrivilegedActionException e2) {
            throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
        }
    }

    @Override // p_0050.O_0003
    public final boolean O_0002(O_0016 o_0016, O_0006 o_0006, O_0006 o_00062) {
        return O_0014.O_0001(f3746O_0002, o_0016, f3747O_0003, o_0006, o_00062);
    }

    @Override // p_0050.O_0003
    public final boolean O_0003(O_0016 o_0016, Object obj, Object obj2) {
        return O_0013.O_0001(f3746O_0002, o_0016, f3749O_0005, obj, obj2);
    }

    @Override // p_0050.O_0003
    public final boolean O_0006(O_0016 o_0016, O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        return O_0012.O_0001(f3746O_0002, o_0016, f3748O_0006, o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
    }

    @Override // p_0050.O_0003
    public final O_0006 O_0012(O_0016 o_0016) {
        O_0006 o_0006;
        O_0006 o_00062 = O_0006.f3735O_0006;
        do {
            o_0006 = o_0016.f3760O_0002;
            if (o_00062 == o_0006) {
                return o_0006;
            }
        } while (!O_0002(o_0016, o_0006, o_00062));
        return o_0006;
    }

    @Override // p_0050.O_0003
    public final O_0015 O_0014(O_0016 o_0016) {
        O_0015 o_0015;
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = O_0015.f3752O_0003;
        do {
            o_0015 = o_0016.f3761O_0003;
            if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 == o_0015) {
                return o_0015;
            }
        } while (!O_0006(o_0016, o_0015, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01));
        return o_0015;
    }

    @Override // p_0050.O_0003
    public final void O_0017(O_0015 o_0015, O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01) {
        f3746O_0002.putObject(o_0015, f3751O_0008, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
    }

    @Override // p_0050.O_0003
    public final void O_0022(O_0015 o_0015, Thread thread) {
        f3746O_0002.putObject(o_0015, f3750O_0009, thread);
    }
}
