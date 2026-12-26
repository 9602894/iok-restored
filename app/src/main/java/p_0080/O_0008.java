package p_0080;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends Handler {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0007.O_0009 f2097O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f2098O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0006 f2099O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f2100O_0006;

    public O_0008(O_0006 o_0006, Looper looper) {
        super(looper);
        this.f2099O_0003 = o_0006;
        this.f2098O_0002 = 10;
        this.f2097O_0001 = new p_0007.O_0009(14, false);
    }

    public final void O_0001(O_0015 o_0015, Object obj) {
        O_0007 o_0007O_0001 = O_0007.O_0001(o_0015, obj);
        synchronized (this) {
            try {
                this.f2097O_0001.O_0011(o_0007O_0001);
                if (!this.f2100O_0006) {
                    this.f2100O_0006 = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new O_0009("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                O_0007 o_0007O_0018 = this.f2097O_0001.O_0018();
                if (o_0007O_0018 == null) {
                    synchronized (this) {
                        o_0007O_0018 = this.f2097O_0001.O_0018();
                        if (o_0007O_0018 == null) {
                            this.f2100O_0006 = false;
                            return;
                        }
                    }
                }
                this.f2099O_0003.O_0003(o_0007O_0018);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f2098O_0002);
            if (!sendMessage(obtainMessage())) {
                throw new O_0009("Could not send handler message");
            }
            this.f2100O_0006 = true;
        } catch (Throwable th) {
            this.f2100O_0006 = false;
            throw th;
        }
    }
}
