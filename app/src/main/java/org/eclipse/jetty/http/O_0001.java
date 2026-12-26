package org.eclipse.jetty.http;

import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public static final p_0034.O_0006 f4269O_0018;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0024.O_0003 f4270O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0024.O_0016 f4271O_0002;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public p_0024.O_0004 f4275O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public p_0024.O_0010 f4276O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public String f4277O_0010;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public p_0024.O_0008 f4284O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public p_0024.O_0008 f4285O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public p_0024.O_0008 f4286O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f4287O_0022;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4272O_0003 = 0;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f4273O_0006 = 0;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f4274O_0005 = 11;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public long f4278O_0007 = 0;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public long f4279O_0012 = -3;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public boolean f4280O_0014 = false;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f4281O_0013 = false;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f4282O_0004 = false;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public Boolean f4283O_0011 = null;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4269O_0018 = p_0034.O_0003.O_0001(O_0001.class.getName());
    }

    public O_0001(p_0024.O_0003 o_0003, p_0024.O_0016 o_0016) {
        this.f4270O_0001 = o_0003;
        this.f4271O_0002 = o_0016;
    }

    public final void O_0001(long j) {
        p_0024.O_0016 o_0016 = this.f4271O_0002;
        if (o_0016.O_0005()) {
            try {
                this.O_0016();
                return;
            } catch (Exception e) {
                o_0016.close();
                throw e;
            }
        }
        if (o_0016.O_0011(j)) {
            this.O_0016();
        } else {
            o_0016.close();
            try { throw new p_0024.O_0017("timeout"); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public abstract void O_0002();

    public abstract int O_0016();

    public abstract void O_0015(O_0012 o_0012, boolean z);

    public final void O_0003() {
        if (this.f4282O_0004) {
            p_0024.O_0008 o_0008 = this.f4285O_0016;
            if (o_0008 != null) {
                o_0008.clear();
                return;
            }
            return;
        }
        this.f4278O_0007 += (long) ((p_0024.O_0001) this.f4285O_0016).O_0020();
        if (this.f4281O_0013) {
            this.f4285O_0016.clear();
        }
    }

    public final boolean O_0006() {
        return this.f4272O_0003 != 0;
    }

    public final boolean O_0005() {
        return this.f4272O_0003 == 4;
    }

    public final boolean O_0009() {
        return this.f4272O_0003 == 0 && this.f4276O_0008 == null && this.f4273O_0006 == 0;
    }

    public final boolean O_0008() {
        Boolean bool = this.f4283O_0011;
        if (bool != null) {
            return bool.booleanValue();
        }
        return (this.f4276O_0008 != null) || this.f4274O_0005 > 10;
    }

    public final void O_0010() {
        p_0024.O_0008 o_0008 = this.f4285O_0016;
        p_0024.O_0003 o_0003 = this.f4270O_0001;
        if (o_0008 != null && ((p_0024.O_0001) o_0008).O_0020() == 0) {
            o_0003.O_0007(this.f4285O_0016);
            this.f4285O_0016 = null;
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4284O_0015;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0020() != 0) {
            return;
        }
        o_0003.O_0007(this.f4284O_0015);
        this.f4284O_0015 = null;
    }

    public final void O_0007(int i, String str) {
        this.f4283O_0011 = Boolean.FALSE;
        boolean zO_0006 = O_0006();
        p_0034.O_0006 o_0006 = f4269O_0018;
        if (zO_0006) {
            ((p_0034.O_0005) o_0006).O_0006("sendError on committed: {} {}", Integer.valueOf(i), str);
            return;
        }
        ((p_0034.O_0005) o_0006).O_0006("sendError: {} {}", Integer.valueOf(i), str);
        O_0013(i, str);
        if (i >= 400) {
            O_0014 o_0014 = (O_0014) this;
            o_0014.O_0015(null, false);
            StringBuilder sb = new StringBuilder("Error: ");
            if (str == null) {
                str = p_0008.O_0001.O_0005(i, "");
            }
            sb.append(str);
            o_0014.O_0011(new p_0024.O_0025(new p_0024.O_0004(sb.toString())), true);
        } else {
            this.O_0015(null, true);
        }
        O_0002();
    }

    public final void O_0012(long j) {
        if (j < 0) {
            this.f4279O_0012 = -3L;
        } else {
            this.f4279O_0012 = j;
        }
    }

    public final void O_0014(boolean z) {
        this.f4283O_0011 = Boolean.valueOf(z);
    }

    public final void O_0013(int i, String str) {
        if (this.f4272O_0003 != 0) {
            throw new IllegalStateException("STATE!=START");
        }
        this.f4276O_0008 = null;
        this.f4273O_0006 = i;
        if (str != null) {
            byte[] bArrO_0003 = org.eclipse.jetty.util.O_0022.O_0003(str);
            int length = bArrO_0003.length;
            if (length > 1024) {
                length = 1024;
            }
            this.f4275O_0009 = new p_0024.O_0004(length);
            for (int i2 = 0; i2 < length; i2++) {
                byte b = bArrO_0003[i2];
                if (b == 13 || b == 10) {
                    this.f4275O_0009.O_0028((byte) 32);
                } else {
                    this.f4275O_0009.O_0028(b);
                }
            }
        }
    }

    public final void O_0004(int i) {
        if (this.f4272O_0003 != 0) {
            throw new IllegalStateException("STATE!=START " + this.f4272O_0003);
        }
        this.f4274O_0005 = i;
        if (i != 9 || this.f4276O_0008 == null) {
            return;
        }
        this.f4282O_0004 = true;
    }
}
