package org.eclipse.jetty.servlet;

import p_0065.O_0015;
import p_0087.O_0017;
import p_0087.O_0031;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0004 extends O_0009 implements O_0031, Comparable {

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final p_0034.O_0006 f4440O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static final Map f4441O_0017;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public com.bumptech.glide.manager.O_0001 f4442O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public transient p_0065.O_0009 f4443O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public transient p_0007.O_0009 f4444O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public transient long f4445O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final transient boolean f4446O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public transient O_0015 f4447O_0015;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4440O_0016 = p_0034.O_0003.O_0001(O_0004.class.getName());
        f4441O_0017 = Collections.emptyMap();
    }

    public O_0004(p_0065.O_0009 o_0009) {
        super(O_0005.EMBEDDED);
        this.f4446O_0011 = true;
        synchronized (this) {
            try {
                if (o_0009 == null) {
                    throw new IllegalArgumentException();
                }
                this.f4414O_0005 = true;
                this.f4443O_0014 = o_0009;
                O_0014(o_0009.getClass());
                if (this.f4416O_0008 == null) {
                    this.f4416O_0008 = o_0009.getClass().getName() + "-" + super.hashCode();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0013(Object obj) {
        if (obj == null) {
            return;
        }
        p_0065.O_0009 o_0009 = (p_0065.O_0009) obj;
        O_0010 o_0010 = this.f4417O_0010.f4424O_0007;
        if (o_0010 != null) {
            Iterator it = o_0010.O_0040.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        o_0009.destroy();
    }

    public final synchronized p_0065.O_0009 O_0004() {
        try {
            long j = this.f4445O_0004;
            if (j != 0) {
                if (j < 0 || (j > 0 && System.currentTimeMillis() < this.f4445O_0004)) {
                    throw this.f4447O_0015;
                }
                this.f4445O_0004 = 0L;
                this.f4447O_0015 = null;
            }
            if (this.f4443O_0014 == null) {
                O_0016();
            }
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return this.f4443O_0014;
    }

    public final void O_0011(O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) throws O_0015 {
        p_0065.O_0009 o_0009O_0004;
        if (this.f4411O_0002 == null) {
            throw new O_0015("Servlet Not Initialized");
        }
        synchronized (this) {
            if (!isStarted()) {
                throw new O_0015("Servlet not initialized", -1);
            }
            o_0009O_0004 = O_0004();
            if (o_0009O_0004 == null) {
                throw new O_0015("Could not instantiate " + this.f4411O_0002);
            }
        }
        boolean z = o_0017.f1908O_0002;
        try {
            try {
                if (!this.f4415O_0009) {
                    o_0017.f1908O_0002 = false;
                }
                if (this.f4442O_0012 == null) {
                    this.f4442O_0012 = new com.bumptech.glide.manager.O_0001();
                }
                this.f4442O_0012.getClass();
                o_0009O_0004.service(o_0002, o_0003);
                o_0017.f1908O_0002 = z;
            } catch (Exception e) {
                O_0022((O_0015) e);
                throw this.f4447O_0015;
            }
        } catch (Throwable th) {
            o_0017.f1908O_0002 = z;
            ((O_0017) o_0002).O_0014(this.f4416O_0008, "javax.servlet.error.servlet_name");
            throw th;
        }
    }

    public final void O_0015() {
        O_0010 o_0010 = this.f4417O_0010.f4425O_0012.f4418O_0001;
        o_0010.getClass();
        o_0010.O_0018(null, "org.apache.catalina.jsp_classpath");
        o_0010.f1966O_0012.O_0001(null, "org.apache.catalina.jsp_classpath");
        throw null;
    }

    public final void O_0016() throws p_0065.O_0007 {
        try {
            if (this.f4443O_0014 == null) {
                this.f4443O_0014 = O_0021();
            }
            if (this.f4444O_0013 == null) {
                this.f4444O_0013 = new p_0007.O_0009(this);
            }
            if (O_0017()) {
                O_0015();
                throw null;
            }
            if (this.f4442O_0012 == null) {
                this.f4442O_0012 = new com.bumptech.glide.manager.O_0001();
            }
            this.f4442O_0012.getClass();
            this.f4443O_0014.init(this.f4444O_0013);
        } catch (O_0015 e) {
            O_0022(e);
            this.f4443O_0014 = null;
            this.f4444O_0013 = null;
            throw e;
        } catch (p_0065.O_0007 e2) {
            O_0018(e2.getCause() == null ? e2 : e2.getCause());
            this.f4443O_0014 = null;
            this.f4444O_0013 = null;
            throw e2;
        } catch (Exception e3) {
            O_0018(e3);
            this.f4443O_0014 = null;
            this.f4444O_0013 = null;
            throw new p_0065.O_0007(this.f4416O_0008, e3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean O_0017() {
        p_0065.O_0009 o_0009 = this.f4443O_0014;
        boolean zEquals = false;
        if (o_0009 == null) {
            return false;
        }
        for (Class<?> superclass = o_0009.getClass(); superclass != null && !zEquals; superclass = superclass.getSuperclass()) {
            zEquals = "org.apache.jasper.servlet.JspServlet".equals(superclass.getName());
        }
        return zEquals;
    }

    public final void O_0022(O_0015 o_0015) {
        if (this.f4447O_0015 != o_0015 || this.f4445O_0004 == 0) {
            ((p_0034.O_0005) this.f4417O_0010.f4425O_0012.f4418O_0001.f1972O_0016).O_0011("unavailable", o_0015);
            this.f4447O_0015 = o_0015;
            this.f4445O_0004 = -1L;
            if (o_0015.isPermanent()) {
                this.f4445O_0004 = -1L;
            } else if (this.f4447O_0015.getUnavailableSeconds() > 0) {
                this.f4445O_0004 = System.currentTimeMillis() + ((long) (this.f4447O_0015.getUnavailableSeconds() * 1000));
            } else {
                this.f4445O_0004 = System.currentTimeMillis() + 5000;
            }
        }
    }

    public final void O_0018(Throwable th) {
        if (th instanceof O_0015) {
            O_0022((O_0015) th);
            return;
        }
        O_0008 o_0008 = this.f4417O_0010.f4425O_0012;
        if (o_0008 == null) {
            p_0034.O_0005 o_0005 = (p_0034.O_0005) f4440O_0016;
            if (o_0005.f1994O_0001 <= 2) {
                StringBuilder sb = new StringBuilder(64);
                o_0005.O_0008(sb, ":INFO:", "unavailable", new Object[0]);
                p_0034.O_0005.O_0007(sb, th);
                System.err.println(sb);
            }
        } else {
            ((p_0034.O_0005) o_0008.f4418O_0001.f1972O_0016).O_0011("unavailable", th);
        }
        this.f4447O_0015 = new O_0014(this, String.valueOf(th), -1, th);
        this.f4445O_0004 = -1L;
    }

    public final p_0065.O_0009 O_0021() throws IllegalAccessException, InstantiationException, p_0065.O_0007 {
        try {
            O_0008 o_0008 = this.f4417O_0010.f4425O_0012;
            return o_0008 == null ? (p_0065.O_0009) this.f4411O_0002.newInstance() : o_0008.O_0001(this.f4411O_0002);
        } catch (p_0065.O_0007 e) {
            Throwable rootCause = e.getRootCause();
            if (rootCause instanceof InstantiationException) {
                throw ((InstantiationException) rootCause);
            }
            if (rootCause instanceof IllegalAccessException) {
                throw ((IllegalAccessException) rootCause);
            }
            throw e;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        String str;
        if (!(obj instanceof O_0004)) {
            return 1;
        }
        O_0004 o_0004 = (O_0004) obj;
        int iCompareTo = 0;
        if (o_0004 == this) {
            return 0;
        }
        o_0004.getClass();
        String str2 = this.f4413O_0006;
        if (str2 != null && (str = o_0004.f4413O_0006) != null) {
            iCompareTo = str2.compareTo(str);
        }
        return iCompareTo == 0 ? this.f4416O_0008.compareTo(o_0004.f4416O_0008) : iCompareTo;
    }

    @Override // org.eclipse.jetty.servlet.O_0009, org.eclipse.jetty.util.component.O_0001
    public final void doStart() throws Exception {
        this.f4445O_0004 = 0L;
        if (this.f4446O_0011) {
            try {
                super.doStart();
                try {
                    Class cls = this.f4411O_0002;
                    if (cls == null || !p_0065.O_0009.class.isAssignableFrom(cls)) {
                        throw new O_0015("Servlet " + this.f4411O_0002 + " is not a javax.servlet.Servlet");
                    }
                    this.f4417O_0010.getClass();
                    this.f4444O_0013 = new p_0007.O_0009(this);
                    Class cls2 = this.f4411O_0002;
                    if (cls2 != null && p_0065.O_0011.class.isAssignableFrom(cls2)) {
                        this.f4443O_0014 = new O_0013(this);
                    }
                    if (this.f4414O_0005) {
                        try {
                            O_0016();
                        } catch (Exception e) {
                            this.f4417O_0010.getClass();
                            throw e;
                        }
                    }
                } catch (O_0015 e2) {
                    O_0022(e2);
                    this.f4417O_0010.getClass();
                    throw e2;
                }
            } catch (O_0015 e3) {
                O_0022(e3);
                this.f4417O_0010.getClass();
                throw e3;
            }
        }
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        p_0065.O_0009 o_0009 = this.f4443O_0014;
        if (o_0009 != null) {
            try {
                O_0013(o_0009);
            } catch (Exception e) {
                ((p_0034.O_0005) f4440O_0016).O_0016(e);
            }
        }
        if (!this.f4414O_0005) {
            this.f4443O_0014 = null;
        }
        this.f4444O_0013 = null;
    }

    public final boolean equals(Object obj) {
        return compareTo(obj) == 0;
    }

    public final int hashCode() {
        String str = this.f4416O_0008;
        return str == null ? System.identityHashCode(this) : str.hashCode();
    }
}
