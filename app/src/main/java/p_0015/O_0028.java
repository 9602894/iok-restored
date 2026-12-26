package p_0015;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class O_0028 implements p_0035.O_0005 {

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public static final p_0004.O_0007 f328O_0025 = new p_0004.O_0007(2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0026 f329O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0010 f330O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0025 f331O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0035.O_0006 f332O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0004.O_0007 f333O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0025 f334O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final p_0022.O_0005 f335O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0022.O_0005 f336O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0022.O_0005 f337O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final AtomicInteger f338O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0029 f339O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f340O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f341O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public O_0035 f342O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public p_0004.O_0001 f343O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public boolean f344O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public O_0041 f345O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f346O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public O_0030 f347O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public O_0015 f348O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public volatile boolean f349O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public boolean f350O_0020;

    public O_0028(p_0022.O_0005 o_0005, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2, p_0022.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, O_0025 o_0025, O_0025 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001, p_0035.O_0006 o_0006) {
        p_0004.O_0007 o_0007 = f328O_0025;
        this.f329O_0001 = new O_0026(new ArrayList(2), 0);
        this.f330O_0002 = new p_0035.O_0010();
        this.f338O_0012 = new AtomicInteger();
        this.f335O_0008 = o_0005;
        this.f336O_0010 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        this.f337O_0007 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3;
        this.f334O_0009 = o_0025;
        this.f331O_0003 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
        this.f332O_0006 = o_0006;
        this.f333O_0005 = o_0007;
    }

    public final synchronized void O_0001(p_0038.O_0010 o_0010, p_0032.O_0008 o_0008) {
        try {
            this.f330O_0002.O_0001();
            O_0026 o_0026 = this.f329O_0001;
            o_0026.getClass();
            ((ArrayList) o_0026.f327O_0002).add(new O_0040(o_0010, o_0008));
            if (this.f344O_0016) {
                O_0005(1);
                O_0031 o_0031 = new O_0031(this, o_0010, 1);
                o_0008.getClass();
                p_0032.O_0016.O_0012(o_0031);
            } else if (this.f346O_0022) {
                O_0005(1);
                O_0031 o_00312 = new O_0031(this, o_0010, 0);
                o_0008.getClass();
                p_0032.O_0016.O_0012(o_00312);
            } else {
                p_0032.O_0010.O_0001("Cannot add callbacks to a cancelled EngineJob", !this.f349O_0019);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p_0035.O_0005
    public final p_0035.O_0010 O_0002() {
        return this.f330O_0002;
    }

    public final void O_0003() {
        if (O_0009()) {
            return;
        }
        this.f349O_0019 = true;
        O_0015 o_0015 = this.f348O_0021;
        o_0015.f288O_0038 = true;
        O_0007 o_0007 = o_0015.O_0029;
        if (o_0007 != null) {
            o_0007.cancel();
        }
        O_0025 o_0025 = this.f334O_0009;
        O_0029 o_0029 = this.f339O_0014;
        synchronized (o_0025) {
            p_0080.O_0010 o_0010 = o_0025.f314O_0001;
            o_0010.getClass();
            HashMap map = (HashMap) o_0010.f2103O_0002;
            if (equals(map.get(o_0029))) {
                map.remove(o_0029);
            }
        }
    }

    public final void O_0006() {
        O_0030 o_0030;
        synchronized (this) {
            try {
                this.f330O_0002.O_0001();
                p_0032.O_0010.O_0001("Not yet complete!", O_0009());
                int iDecrementAndGet = this.f338O_0012.decrementAndGet();
                p_0032.O_0010.O_0001("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    o_0030 = this.f347O_0018;
                    O_0007();
                } else {
                    o_0030 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (o_0030 != null) {
            o_0030.O_0003();
        }
    }

    public final synchronized void O_0005(int i) {
        O_0030 o_0030;
        p_0032.O_0010.O_0001("Not yet complete!", O_0009());
        if (this.f338O_0012.getAndAdd(i) == 0 && (o_0030 = this.f347O_0018) != null) {
            o_0030.O_0002();
        }
    }

    public final boolean O_0009() {
        return this.f346O_0022 || this.f344O_0016 || this.f349O_0019;
    }

    public final void O_0008() {
        synchronized (this) {
            try {
                this.f330O_0002.O_0001();
                if (this.f349O_0019) {
                    O_0007();
                    return;
                }
                if (((ArrayList) this.f329O_0001.f327O_0002).isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f346O_0022) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f346O_0022 = true;
                O_0029 o_0029 = this.f339O_0014;
                O_0026 o_0026 = this.f329O_0001;
                o_0026.getClass();
                ArrayList<O_0040> arrayList = new ArrayList((ArrayList) o_0026.f327O_0002);
                O_0005(arrayList.size() + 1);
                this.f334O_0009.O_0005(this, o_0029, null);
                for (O_0040 o_0040 : arrayList) {
                    o_0040.f325O_0002.execute(new O_0031(this, o_0040.f324O_0001, 0));
                }
                O_0006();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0010() {
        synchronized (this) {
            try {
                this.f330O_0002.O_0001();
                if (this.f349O_0019) {
                    this.f342O_0011.recycle();
                    O_0007();
                    return;
                }
                if (((ArrayList) this.f329O_0001.f327O_0002).isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f344O_0016) {
                    throw new IllegalStateException("Already have resource");
                }
                p_0004.O_0007 o_0007 = this.f333O_0005;
                O_0035 o_0035 = this.f342O_0011;
                boolean z = this.f340O_0013;
                O_0029 o_0029 = this.f339O_0014;
                O_0025 o_0025 = this.f331O_0003;
                o_0007.getClass();
                this.f347O_0018 = new O_0030(o_0035, z, true, o_0029, o_0025);
                this.f344O_0016 = true;
                O_0026 o_0026 = this.f329O_0001;
                o_0026.getClass();
                ArrayList<O_0040> arrayList = new ArrayList((ArrayList) o_0026.f327O_0002);
                O_0005(arrayList.size() + 1);
                this.f334O_0009.O_0005(this, this.f339O_0014, this.f347O_0018);
                for (O_0040 o_0040 : arrayList) {
                    o_0040.f325O_0002.execute(new O_0031(this, o_0040.f324O_0001, 1));
                }
                O_0006();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void O_0007() {
        if (this.f339O_0014 == null) {
            throw new IllegalArgumentException();
        }
        ((ArrayList) this.f329O_0001.f327O_0002).clear();
        this.f339O_0014 = null;
        this.f347O_0018 = null;
        this.f342O_0011 = null;
        this.f346O_0022 = false;
        this.f349O_0019 = false;
        this.f344O_0016 = false;
        this.f350O_0020 = false;
        this.f348O_0021.O_0004();
        this.f348O_0021 = null;
        this.f345O_0017 = null;
        this.f343O_0015 = null;
        this.f332O_0006.release(this);
    }

    public final synchronized void O_0012(p_0038.O_0010 o_0010) {
        try {
            this.f330O_0002.O_0001();
            O_0026 o_0026 = this.f329O_0001;
            ((ArrayList) o_0026.f327O_0002).remove(new O_0040(o_0010, p_0032.O_0010.f818O_0002));
            if (((ArrayList) this.f329O_0001.f327O_0002).isEmpty()) {
                O_0003();
                if (this.f344O_0016 || this.f346O_0022) {
                    if (this.f338O_0012.get() == 0) {
                        O_0007();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void O_0014(O_0015 o_0015) {
        p_0022.O_0005 o_0005;
        this.f348O_0021 = o_0015;
        O_0011 o_0011O_0010 = o_0015.O_0010(O_0011.INITIALIZE);
        if (o_0011O_0010 == O_0011.RESOURCE_CACHE || o_0011O_0010 == O_0011.DATA_CACHE) {
            o_0005 = this.f335O_0008;
        } else {
            o_0005 = this.f341O_0004 ? this.f337O_0007 : this.f336O_0010;
        }
        o_0005.execute(o_0015);
    }
}
