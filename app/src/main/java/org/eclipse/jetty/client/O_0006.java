package org.eclipse.jetty.client;

import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends O_0002 implements p_0106.O_0001 {

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final p_0034.O_0006 f4216O_0016;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f4217O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public p_0024.O_0008 f4218O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final p_0024.O_0005 f4219O_0015;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4216O_0016 = p_0034.O_0003.O_0001(O_0006.class.getName());
    }

    public O_0006(p_0024.O_0003 o_0003, p_0024.O_0003 o_00032, p_0024.O_0005 o_0005) {
        super(o_0003, o_00032, o_0005);
        this.f4219O_0015 = o_0005;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0235 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x02d3 A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x02d7 A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x02db A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02de A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x02e4 A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02e7 A[Catch: all -> 0x025d, TryCatch #7 {all -> 0x025d, blocks: (B:133:0x0237, B:135:0x023f, B:137:0x0247, B:139:0x024d, B:141:0x0255, B:144:0x0260, B:170:0x02cf, B:172:0x02d3, B:174:0x02d7, B:176:0x02db, B:177:0x02dd, B:178:0x02de, B:179:0x02e3, B:180:0x02e4, B:181:0x02e6, B:182:0x02e7, B:183:0x02e9), top: B:250:0x0237, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x02cf A[SYNTHETIC] */
    @Override // p_0024.O_0015
    public final p_0024.O_0015 O_0001() {
        p_0024.O_0008 o_0008;
        boolean z;
        p_0024.O_0015 o_0015OnSwitchProtocol;
        p_0024.O_0015 o_0015OnSwitchProtocol2;
        p_0024.O_0015 o_0015OnSwitchProtocol3;
        p_0024.O_0015 o_0015 = this;
        boolean z2 = true;
        boolean z3 = false;
        while (z2 && o_0015 == this) {
            try {
                p_0034.O_0006 o_0006 = f4216O_0016;
                Boolean boolValueOf = Boolean.valueOf(this.f1726O_0002.isOpen());
                org.eclipse.jetty.http.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f4208O_0009;
                p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f4344O_0006;
                ((p_0034.O_0005) o_0006).O_0006("while open={} more={} progress={}", boolValueOf, Boolean.valueOf((o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0021()) || ((o_0008 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f4345O_0005) != null && ((p_0024.O_0001) o_0008).O_0021())), Boolean.valueOf(z2));
                O_0016 o_0016 = this.f4210O_0010;
                ((p_0034.O_0005) o_0006).O_0006("exchange {} on {}", o_0016, this);
                try {
                    if (this.f4207O_0005.O_0006() || o_0016 == null || o_0016.getStatus() != 2) {
                        z = false;
                    } else {
                        ((p_0034.O_0005) o_0006).O_0006("commit {}", o_0016);
                        try {
                            O_0008();
                            z = true;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            try {
                                p_0034.O_0006 o_00062 = f4216O_0016;
                                ((p_0034.O_0005) o_00062).O_0003("Failure on " + this.f4210O_0010, th);
                                try {
                                    synchronized (this) {
                                        if (o_0016 != null) {
                                            if (!(th instanceof IOException)) {
                                                throw ((IOException) th);
                                            }
                                            if (!(th instanceof Error)) {
                                                throw ((Error) th);
                                            }
                                            if (th instanceof RuntimeException) {
                                                throw ((RuntimeException) th);
                                            }
                                            throw new RuntimeException(th);
                                        }
                                        try {
                                            if (o_0016.getStatus() != 10 && o_0016.getStatus() != 11 && !o_0016.isDone() && o_0016.setStatus(9)) {
                                                o_0016.getEventListener().O_0009(th);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        this.f4208O_0009.O_0007();
                                        this.f4207O_0005.O_0010();
                                        ((p_0034.O_0005) f4216O_0016).O_0006("unhandle {} on {}", this.f4210O_0010, this.f1726O_0002);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z3 = true;
                                    ((p_0034.O_0005) f4216O_0016).O_0006("finally {} on {} progress={} {}", o_0016, this, Boolean.valueOf(z), this.f1726O_0002);
                                    if (z3 || (this.f4207O_0005.O_0005() && this.f4208O_0009.O_0003())) {
                                        boolean z4 = !z3 && this.f4208O_0009.f4352O_0013 && this.f4207O_0005.O_0008();
                                        this.f4207O_0005.O_0014(z4);
                                        this.f4217O_0004 = false;
                                        this.f4208O_0009.O_0010();
                                        this.f4207O_0005.O_0025();
                                        if (z4) {
                                            this.f1726O_0002.O_0001((int) this.f4206O_0006.f4245O_0005.f4233O_0014);
                                        }
                                        synchronized (this) {
                                            try {
                                                O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = this.f4210O_0010;
                                                this.f4210O_0010 = null;
                                                if (o00000OOoOOO00O00o0ooooooooO000ooooO0001 != null) {
                                                    o00000OOoOOO00O00o0ooooooooO000ooooO0001.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                                }
                                                if (this.f4209O_0008 == 101 && (o_0015OnSwitchProtocol = o00000OOoOOO00O00o0ooooooooO000ooooO0001.onSwitchProtocol(this.f1726O_0002)) != null) {
                                                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0002 = this.f4211O_0007;
                                                    if (o00000OOoOOO00O00o0ooooooooO000ooooO0002 != null) {
                                                        this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0002);
                                                    }
                                                    this.f4211O_0007 = null;
                                                    o_0015 = o_0015OnSwitchProtocol;
                                                }
                                                O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0003 = this.f4211O_0007;
                                                if (o00000OOoOOO00O00o0ooooooooO000ooooO0003 != null) {
                                                    if (z4 && o_0015 == this) {
                                                        this.f4210O_0010 = o00000OOoOOO00O00o0ooooooooO000ooooO0003;
                                                    } else {
                                                        this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0003);
                                                    }
                                                    this.f4211O_0007 = null;
                                                }
                                                if (this.f4210O_0010 == null) {
                                                    this.f4206O_0006.O_0006(this, !z4);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                            throw th;
                        }
                    }
                    try {
                        if (this.f4207O_0005.O_0006() && !this.f4207O_0005.O_0005()) {
                            if (this.f4207O_0005.O_0016() > 0) {
                                ((p_0034.O_0005) o_0006).O_0006("flushed", new Object[0]);
                                z = true;
                            }
                            if (this.f4207O_0005.f4272O_0003 == 2) {
                                if (this.f4218O_0011 == null) {
                                    this.f4218O_0011 = o_0016.getRequestContentChunk(null);
                                }
                                if (this.f4218O_0011 != null) {
                                    if (this.f4207O_0005.O_0018()) {
                                        ((p_0034.O_0005) o_0006).O_0006("addChunk", new Object[0]);
                                        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4218O_0011;
                                        p_0024.O_0008 requestContentChunk = o_0016.getRequestContentChunk(null);
                                        this.f4218O_0011 = requestContentChunk;
                                        this.f4207O_0005.O_0011(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002, requestContentChunk == null);
                                        if (this.f4218O_0011 == null) {
                                            o_0016.setStatus(4);
                                        }
                                    }
                                    this.f4208O_0009.O_0007();
                                    this.f4207O_0005.O_0010();
                                    ((p_0034.O_0005) f4216O_0016).O_0006("unhandle {} on {}", this.f4210O_0010, this.f1726O_0002);
                                    throw th;
                                }
                                ((p_0034.O_0005) o_0006).O_0006("complete {}", o_0016);
                                this.f4207O_0005.O_0002();
                                if (o_0016.getStatus() < 4) {
                                    o_0016.setStatus(4);
                                }
                                z = true;
                            }
                        }
                        if (this.f4207O_0005.O_0005() && !this.f4217O_0004) {
                            ((p_0034.O_0005) o_0006).O_0006("requestComplete {}", o_0016);
                            this.f4217O_0004 = true;
                            o_0016.getEventListener().O_0012();
                            z = true;
                        }
                        if (!this.f4208O_0009.O_0003() && this.f4208O_0009.O_0009()) {
                            ((p_0034.O_0005) o_0006).O_0006("parsed {}", o_0016);
                            z = true;
                        }
                        this.f1726O_0002.flush();
                        if (this.f4219O_0015.O_0004()) {
                            ((p_0034.O_0005) o_0006).O_0006("hasProgressed {}", o_0016);
                            z = true;
                        }
                        ((p_0034.O_0005) o_0006).O_0006("finally {} on {} progress={} {}", o_0016, this, Boolean.valueOf(z), this.f1726O_0002);
                        if (z3 || (this.f4207O_0005.O_0005() && this.f4208O_0009.O_0003())) {
                            boolean z5 = !z3 && this.f4208O_0009.f4352O_0013 && this.f4207O_0005.O_0008();
                            this.f4207O_0005.O_0014(z5);
                            this.f4217O_0004 = false;
                            this.f4208O_0009.O_0010();
                            this.f4207O_0005.O_0025();
                            if (z5) {
                                this.f1726O_0002.O_0001((int) this.f4206O_0006.f4245O_0005.f4233O_0014);
                            }
                            synchronized (this) {
                                try {
                                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0004 = this.f4210O_0010;
                                    this.f4210O_0010 = null;
                                    if (o00000OOoOOO00O00o0ooooooooO000ooooO0004 != null) {
                                        o00000OOoOOO00O00o0ooooooooO000ooooO0004.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                    }
                                    if (this.f4209O_0008 == 101 && (o_0015OnSwitchProtocol3 = o00000OOoOOO00O00o0ooooooooO000ooooO0004.onSwitchProtocol(this.f1726O_0002)) != null) {
                                        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0005 = this.f4211O_0007;
                                        if (o00000OOoOOO00O00o0ooooooooO000ooooO0005 != null) {
                                            this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0005);
                                        }
                                        this.f4211O_0007 = null;
                                        o_0015 = o_0015OnSwitchProtocol3;
                                    }
                                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0006 = this.f4211O_0007;
                                    if (o00000OOoOOO00O00o0ooooooooO000ooooO0006 != null) {
                                        if (z5 && o_0015 == this) {
                                            this.f4210O_0010 = o00000OOoOOO00O00o0ooooooooO000ooooO0006;
                                        } else {
                                            this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0006);
                                        }
                                        this.f4211O_0007 = null;
                                    }
                                    if (this.f4210O_0010 == null) {
                                        this.f4206O_0006.O_0006(this, !z5);
                                    }
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                        z2 = z;
                    } catch (Throwable th7) {
                        th = th7;
                        p_0034.O_0006 o_00063 = f4216O_0016;
                        ((p_0034.O_0005) o_00063).O_0003("Failure on " + this.f4210O_0010, th);
                        synchronized (this) {
                            if (o_0016 != null) {
                                if (!(th instanceof IOException)) {
                                    throw ((IOException) th);
                                }
                                if (!(th instanceof Error)) {
                                    throw ((Error) th);
                                }
                                if (th instanceof RuntimeException) {
                                    throw ((RuntimeException) th);
                                }
                                throw new RuntimeException(th);
                            }
                            if (o_0016.getStatus() != 10) {
                                o_0016.getEventListener().O_0009(th);
                            }
                            ((p_0034.O_0005) o_00063).O_0006("finally {} on {} progress={} {}", o_0016, this, Boolean.valueOf(z), this.f1726O_0002);
                            this.f4207O_0005.O_0014(false);
                            this.f4217O_0004 = false;
                            this.f4208O_0009.O_0010();
                            this.f4207O_0005.O_0025();
                            synchronized (this) {
                                try {
                                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0007 = this.f4210O_0010;
                                    this.f4210O_0010 = null;
                                    if (o00000OOoOOO00O00o0ooooooooO000ooooO0007 != null) {
                                        o00000OOoOOO00O00o0ooooooooO000ooooO0007.cancelTimeout(this.f4206O_0006.f4245O_0005);
                                    }
                                    if (this.f4209O_0008 == 101 && (o_0015OnSwitchProtocol2 = o00000OOoOOO00O00o0ooooooooO000ooooO0007.onSwitchProtocol(this.f1726O_0002)) != null) {
                                        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0008 = this.f4211O_0007;
                                        if (o00000OOoOOO00O00o0ooooooooO000ooooO0008 != null) {
                                            this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0008);
                                        }
                                        this.f4211O_0007 = null;
                                        o_0015 = o_0015OnSwitchProtocol2;
                                    }
                                    O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0009 = this.f4211O_0007;
                                    if (o00000OOoOOO00O00o0ooooooooO000ooooO0009 != null) {
                                        this.f4206O_0006.O_0008(o00000OOoOOO00O00o0ooooooooO000ooooO0009);
                                        this.f4211O_0007 = null;
                                    }
                                    if (this.f4210O_0010 == null) {
                                        this.f4206O_0006.O_0006(this, true);
                                    }
                                } catch (Throwable th8) {
                                    throw th8;
                                }
                            }
                            this.f4208O_0009.O_0007();
                            this.f4207O_0005.O_0010();
                            ((p_0034.O_0005) f4216O_0016).O_0006("unhandle {} on {}", this.f4210O_0010, this.f1726O_0002);
                            throw th;
                        }
                        z2 = z;
                        z3 = true;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                }
            } catch (Throwable th10) {
                this.f4208O_0009.O_0007();
                this.f4207O_0005.O_0010();
                ((p_0034.O_0005) f4216O_0016).O_0006("unhandle {} on {}", this.f4210O_0010, this.f1726O_0002);
                throw th10;
            }
        }
        this.f4208O_0009.O_0007();
        this.f4207O_0005.O_0010();
        ((p_0034.O_0005) f4216O_0016).O_0006("unhandle {} on {}", this.f4210O_0010, this.f1726O_0002);
        return o_0015;
    }

    @Override // p_0106.O_0001
    public final void O_0003() {
        if (this.f4207O_0005.O_0009()) {
            this.f1726O_0002.O_0013();
        }
    }

    @Override // org.eclipse.jetty.client.O_0002
    public final boolean O_0007(O_0016 o_0016) {
        boolean zO_0007 = super.O_0007(o_0016);
        if (zO_0007) {
            this.f4219O_0015.O_0018();
        }
        return zO_0007;
    }
}
