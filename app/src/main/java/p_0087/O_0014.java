package p_0087;

import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends O_0009 {
    public O_0014(p_0027.O_0002 arg0, p_0027.O_0001 arg1, O_0021 arg2) { super(arg0, arg1, arg2); }


    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public static final p_0034.O_0006 f1904O_0030;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1904O_0030 = p_0034.O_0003.O_0001(O_0014.class.getName());
    }

    @Override // p_0024.O_0015
    public final p_0024.O_0015 O_0001() {
        p_0024.O_0015 o_0015;
        p_0024.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
        ThreadLocal threadLocal = O_0009.O_0029;
        p_0034.O_0006 o_0006 = f1904O_0030;
        O_0022 o_0022 = this.f1877O_0011;
        O_0017 o_0017 = this.f1873O_0012;
        org.eclipse.jetty.http.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = this.f1871O_0010;
        org.eclipse.jetty.http.O_0014 o_0014 = this.f1875O_0013;
        p_0024.O_0016 o_0016 = this.f1726O_0002;
        try {
            threadLocal.set(this);
            p_0024.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = this;
            while (o_0016.isOpen() && o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 == this) {
                try {
                    try {
                        if (!o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0003() && !o_0016.O_0012()) {
                            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0009();
                        }
                        if (o_0014.O_0006() && !o_0014.O_0005() && !o_0016.O_0007()) {
                            o_0014.O_0016();
                        }
                        o_0016.flush();
                        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0003() && o_0014.O_0005()) {
                            O_0010();
                            if (o_0022.f1933O_0002 == 101 && (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = (p_0024.O_0015) o_0017.O_0003("org.eclipse.jetty.io.Connection")) != null) {
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01;
                            }
                            if (!o_0014.O_0008() && !o_0016.O_0007()) {
                                ((p_0034.O_0005) o_0006).O_0015("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                                o_0016.O_0013();
                            }
                        }
                        if (o_0016.O_0012() && o_0014.O_0009() && !o_0017.f1907O_0001.O_0004()) {
                            o_0016.close();
                        }
                    } catch (org.eclipse.jetty.http.O_0005 e) {
                        if (((p_0034.O_0005) o_0006).O_0004()) {
                            ((p_0034.O_0005) o_0006).O_0006("uri=" + this.f1870O_0008, new Object[0]);
                            ((p_0034.O_0005) o_0006).O_0006("fields=" + this.f1872O_0007, new Object[0]);
                            ((p_0034.O_0005) o_0006).O_0005(e);
                        }
                        o_0014.O_0007(e.getStatus(), e.getReason());
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0010();
                        o_0016.O_0013();
                        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0003() && o_0014.O_0005()) {
                            O_0010();
                            if (o_0022.f1933O_0002 == 101 && (o_0015 = (p_0024.O_0015) o_0017.O_0003("org.eclipse.jetty.io.Connection")) != null) {
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = o_0015;
                            }
                            if (!o_0014.O_0008() && !o_0016.O_0007()) {
                                ((p_0034.O_0005) o_0006).O_0015("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                                o_0016.O_0013();
                            }
                        }
                        if (!o_0016.O_0012() || !o_0014.O_0009() || o_0017.f1907O_0001.O_0004()) {
                        }
                    }
                } catch (Throwable th) {
                    if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0003() && o_0014.O_0005()) {
                        O_0010();
                        if (o_0022.f1933O_0002 == 101) {
                        }
                        if (!o_0014.O_0008() && !o_0016.O_0007()) {
                            ((p_0034.O_0005) o_0006).O_0015("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                            o_0016.O_0013();
                        }
                    }
                    if (o_0016.O_0012() && o_0014.O_0009() && !o_0017.f1907O_0001.O_0004()) {
                        o_0016.close();
                    }
                    throw th;
                }
            }
            threadLocal.set(null);
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0007();
            o_0014.O_0010();
            return o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03;
        } catch (Throwable th2) {
            threadLocal.set(null);
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.O_0007();
            o_0014.O_0010();
            try { throw th2; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
