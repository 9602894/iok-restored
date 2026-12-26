package org.eclipse.jetty.client;

import p_0024.O_0025;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002 extends p_0024.O_0006 {

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public static final p_0034.O_0006 f4205O_0013;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0013 f4206O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0014 f4207O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final org.eclipse.jetty.http.O_0015 f4208O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f4209O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile O_0016 f4210O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public O_0016 f4211O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final O_0001 f4212O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final AtomicBoolean f4213O_0014;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4205O_0013 = p_0034.O_0003.O_0001(O_0002.class.getName());
    }

    public O_0002(p_0024.O_0003 o_0003, p_0024.O_0003 o_00032, p_0024.O_0016 o_0016) {
        super(o_0016);
        this.f4212O_0012 = new O_0001(this);
        this.f4213O_0014 = new AtomicBoolean(false);
        this.f4207O_0005 = new org.eclipse.jetty.http.O_0014(o_0003, o_0016);
        this.f4208O_0009 = new org.eclipse.jetty.http.O_0015(o_00032, o_0016, new p_0087.O_0005(this, 1));
    }

    @Override // p_0024.O_0015
    public final boolean O_0002() {
        boolean z;
        synchronized (this) {
            z = this.f4210O_0010 == null;
        }
        return z;
    }

    public final boolean O_0005() {
        synchronized (this) {
            try {
                if (!this.f4213O_0014.compareAndSet(true, false)) {
                    return false;
                }
                O_0014 o_0014 = this.f4206O_0006.f4245O_0005;
                O_0001 o_0001 = this.f4212O_0012;
                o_0014.getClass();
                o_0001.O_0001();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final void O_0009() {
        String string;
        String str;
        O_0016 o_0016 = this.f4210O_0010;
        if (o_0016 != null && !o_0016.isDone()) {
            switch (o_0016.getStatus()) {
                case 6:
                    if (!this.f1726O_0002.O_0012() || !this.f4208O_0009.O_0005(1)) {
                        string = o_0016.toString();
                        if (this.f1726O_0002.isOpen()) {
                            str = "closed: ";
                        } else if (this.f1726O_0002.O_0012()) {
                            str = "half closed: ";
                        } else {
                            str = "local close: ";
                        }
                        if (o_0016.setStatus(9)) {
                            o_0016.getEventListener().O_0009(new p_0024.O_0017(p_0008.O_0001.O_0012(str, string)));
                        }
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    string = o_0016.toString();
                    if (this.f1726O_0002.isOpen()) {
                        str = "closed: ";
                    } else if (this.f1726O_0002.O_0012()) {
                        str = "half closed: ";
                    } else {
                        str = "local close: ";
                    }
                    if (o_0016.setStatus(9)) {
                        o_0016.getEventListener().O_0009(new p_0024.O_0017(p_0008.O_0001.O_0012(str, string)));
                    }
                    break;
            }
        }
        if (this.f1726O_0002.isOpen()) {
            this.f1726O_0002.close();
            this.f4206O_0006.O_0006(this, true);
        }
    }

    public final void O_0008() {
        synchronized (this) {
            try {
                this.f4209O_0008 = 0;
                if (this.f4210O_0010.getStatus() != 2) {
                    throw new IllegalStateException();
                }
                this.f4210O_0010.setStatus(3);
                this.f4207O_0005.O_0004(this.f4210O_0010.getVersion());
                String method = this.f4210O_0010.getMethod();
                String requestURI = this.f4210O_0010.getRequestURI();
                this.f4206O_0006.getClass();
                org.eclipse.jetty.http.O_0014 o_0014 = this.f4207O_0005;
                o_0014.getClass();
                if (method == null || "GET".equals(method)) {
                    o_0014.f4276O_0008 = org.eclipse.jetty.http.O_0011.f4339O_0002;
                } else {
                    o_0014.f4276O_0008 = org.eclipse.jetty.http.O_0011.f4338O_0001.O_0021(method);
                }
                o_0014.f4277O_0010 = requestURI;
                if (o_0014.f4274O_0005 == 9) {
                    o_0014.f4282O_0004 = true;
                }
                this.f4208O_0009.f4361O_0019 = "HEAD".equalsIgnoreCase(method);
                org.eclipse.jetty.http.O_0012 requestFields = this.f4210O_0010.getRequestFields();
                if (this.f4210O_0010.getVersion() >= 11) {
                    p_0024.O_0010 o_0010 = org.eclipse.jetty.http.O_0004.f4333O_0009;
                    if (!requestFields.f4316O_0002.containsKey(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0018(o_0010))) {
                        requestFields.O_0001(o_0010, this.f4206O_0006.f4249O_0007);
                    }
                }
                p_0024.O_0008 requestContent = this.f4210O_0010.getRequestContent();
                if (requestContent != null) {
                    long jO_0020 = ((p_0024.O_0001) requestContent).O_0020();
                    requestFields.getClass();
                    p_0024.O_0010 o_0010O_0021 = org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021("Content-Length");
                    p_0024.O_0004 o_0004 = new p_0024.O_0004(32);
                    p_0024.O_0012.O_0001(o_0004, jO_0020);
                    requestFields.O_0009(o_0010O_0021, o_0004);
                    this.f4207O_0005.O_0015(requestFields, false);
                    this.f4207O_0005.O_0011(new O_0025(requestContent), true);
                    this.f4210O_0010.setStatus(4);
                } else if (this.f4210O_0010.getRequestContentSource() != null) {
                    this.f4207O_0005.O_0015(requestFields, false);
                } else {
                    requestFields.getClass();
                    requestFields.O_0010(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021("Content-Length"));
                    this.f4207O_0005.O_0015(requestFields, true);
                    this.f4210O_0010.setStatus(4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void O_0010(O_0016 o_0016) {
        synchronized (this) {
            if (this.f4210O_0010 == o_0016) {
                try {
                    this.f4206O_0006.O_0006(this, true);
                } catch (IOException e) {
                    ((p_0034.O_0005) f4205O_0013).O_0014(e);
                }
            }
        }
    }

    public boolean O_0007(O_0016 o_0016) {
        ((p_0034.O_0005) f4205O_0013).O_0006("Send {} on {}", o_0016, this);
        synchronized (this) {
            try {
                if (this.f4210O_0010 != null) {
                    if (this.f4211O_0007 == null) {
                        this.f4211O_0007 = o_0016;
                        return true;
                    }
                    throw new IllegalStateException(this + " PIPELINED!!!  _exchange=" + this.f4210O_0010);
                }
                this.f4210O_0010 = o_0016;
                this.f4210O_0010.associate(this);
                if (!this.f1726O_0002.isOpen()) {
                    this.f4210O_0010.disassociate();
                    this.f4210O_0010 = null;
                    return false;
                }
                this.f4210O_0010.setStatus(2);
                long timeout = this.f4210O_0010.getTimeout();
                if (timeout <= 0) {
                    timeout = this.f4206O_0006.f4245O_0005.f4234O_0013;
                }
                long jO_0008 = this.f1726O_0002.O_0008();
                if (timeout > 0 && timeout > jO_0008) {
                    this.f1726O_0002.O_0001(((int) timeout) * 2);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0012() {
        synchronized (this) {
            try {
                if (!this.f4213O_0014.compareAndSet(false, true)) {
                    throw new IllegalStateException();
                }
                O_0014 o_0014 = this.f4206O_0006.f4245O_0005;
                o_0014.f4237O_0015.O_0006(this.f4212O_0012, 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0024.O_0015
    public final void onClose() {
    }

    @Override // p_0024.O_0006
    public final String toString() {
        String string = super.toString();
        O_0013 o_0013 = this.f4206O_0006;
        return String.format("%s %s g=%s p=%s", string, o_0013 == null ? "?.?.?.?:??" : o_0013.f4246O_0009, this.f4207O_0005, this.f4208O_0009);
    }
}
