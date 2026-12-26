package org.eclipse.jetty.servlet;

import p_0065.O_0015;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0009 extends org.eclipse.jetty.util.component.O_0001 {

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0034.O_0006 f4409O_0007;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0005 f4410O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient Class f4411O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final HashMap f4412O_0003 = new HashMap(3);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f4413O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f4414O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final boolean f4415O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public String f4416O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public O_0012 f4417O_0010;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4409O_0007 = p_0034.O_0003.O_0001(O_0009.class.getName());
    }

    public O_0009(O_0005 o_0005) {
        this.f4410O_0001 = o_0005;
        int i = O_0006.f4407O_0001[o_0005.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            this.f4415O_0009 = false;
        } else {
            this.f4415O_0009 = true;
        }
    }

    public final void O_0014(Class cls) {
        this.f4411O_0002 = cls;
        this.f4413O_0006 = cls.getName();
        if (this.f4416O_0008 == null) {
            this.f4416O_0008 = cls.getName() + "-" + Integer.toHexString(hashCode());
        }
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public void doStart() throws O_0015, Exception {
        String str;
        p_0034.O_0006 o_0006 = f4409O_0007;
        if (this.f4411O_0002 == null && ((str = this.f4413O_0006) == null || str.equals(""))) {
            throw new O_0015("No class for Servlet or Filter for " + this.f4416O_0008);
        }
        if (this.f4411O_0002 == null) {
            try {
                this.f4411O_0002 = org.eclipse.jetty.util.O_0007.O_0028(O_0009.class, this.f4413O_0006);
                if (((p_0034.O_0005) o_0006).O_0004()) {
                    ((p_0034.O_0005) o_0006).O_0006("Holding {}", this.f4411O_0002);
                }
            } catch (Exception e) {
                ((p_0034.O_0005) o_0006).O_0016(e);
                throw new O_0015(e.getMessage());
            }
        }
    }

    public final String toString() {
        return this.f4416O_0008;
    }
}
