package com.google.common.util.concurrent;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0021 extends O_0007 {

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0047.O_0001 f3764O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final O_0043 f3765O_0014 = new O_0043(O_0021.class);

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile Set f3766O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public volatile int f3767O_0007;

    static {
        Throwable th;
        p_0047.O_0001 o_0018;
        try {
            o_0018 = new O_0022(AtomicReferenceFieldUpdater.newUpdater(O_0021.class, Set.class, "O_0010"), AtomicIntegerFieldUpdater.newUpdater(O_0021.class, "O_0007"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            o_0018 = new O_0018();
        }
        f3764O_0012 = o_0018;
        if (th != null) {
            f3765O_0014.O_0001().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
