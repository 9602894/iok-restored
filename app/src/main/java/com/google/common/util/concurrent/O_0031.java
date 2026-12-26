package com.google.common.util.concurrent;

import com.google.common.collect.O_0062;
import com.google.common.collect.O_0027;
import com.google.common.collect.O_0078;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0031 extends O_0021 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final O_0043 f3768O_0011 = new O_0043(O_0031.class);

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public O_0027 f3769O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public O_0020 f3770O_0004;

    public O_0031(O_0027 o_0027, O_0040 o_0040, p_0014.O_0001 o_0001) {
        int size = o_0027.size();
        Object obj = null;
        this.f3766O_0010 = null;
        this.f3767O_0007 = size;
        this.f3769O_0013 = o_0027;
        this.f3770O_0004 = new O_0020(this, o_0001, o_0040);
        Objects.requireNonNull(this.f3769O_0013);
        if (this.f3769O_0013.isEmpty()) {
            O_0020 o_0020 = this.f3770O_0004;
            if (o_0020 != null) {
                o_0020.execute();
                return;
            }
            return;
        }
        p_0005.O_0001 o_00012 = new p_0005.O_0001(this, obj, 23);
        O_0078 it = this.f3769O_0013.iterator();
        while (it.hasNext()) {
            O_0032 o_0032 = (O_0032) it.next();
            if (o_0032.isDone()) {
                O_0015(null);
            } else {
                o_0032.addListener(o_00012, O_0040.INSTANCE);
            }
        }
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final void O_0003() {
        O_0027 o_0027 = this.f3769O_0013;
        O_0017.OUTPUT_FUTURE_DONE.getClass();
        this.f3769O_0013 = null;
        this.f3770O_0004 = null;
        boolean z = false;
        if ((this.f3759O_0001 instanceof O_0001) && (o_0027 != null)) {
            Object obj = this.f3759O_0001;
            if ((obj instanceof O_0001) && ((O_0001) obj).f3731O_0001) {
                z = true;
            }
            O_0078 it = o_0027.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(z);
            }
        }
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final void O_0012() {
        O_0020 o_0020 = this.f3770O_0004;
        if (o_0020 != null) {
            o_0020.interruptTask();
        }
    }

    @Override // com.google.common.util.concurrent.O_0016
    public final String O_0014() {
        O_0027 o_0027 = this.f3769O_0013;
        if (o_0027 == null) {
            return super.O_0014();
        }
        return "futures=" + o_0027;
    }

    public final void O_0015(O_0062 o_0062) {
        int iO_0005 = O_0021.f3764O_0012.O_0005(this);
        org.eclipse.jetty.util.O_0007.O_0013(iO_0005 >= 0, "Less than 0 remaining futures");
        if (iO_0005 == 0) {
            if (o_0062 != null) {
                O_0078 it = o_0062.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            com.bumptech.glide.O_0003.O_0012(future);
                        } catch (ExecutionException e) {
                            O_0016(e.getCause());
                        } catch (Throwable th) {
                            O_0016(th);
                        }
                    }
                }
            }
            this.f3766O_0010 = null;
            O_0020 o_0020 = this.f3770O_0004;
            if (o_0020 != null) {
                o_0020.execute();
            }
            O_0017 o_0017 = O_0017.ALL_INPUT_FUTURES_PROCESSED;
            o_0017.getClass();
            this.f3769O_0013 = null;
            if (o_0017 == O_0017.OUTPUT_FUTURE_DONE) {
                this.f3770O_0004 = null;
            }
        }
    }

    public final void O_0016(Throwable th) {
        th.getClass();
        boolean z = th instanceof Error;
        if (z) {
            f3768O_0011.O_0001().log(Level.SEVERE, z ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }
}
