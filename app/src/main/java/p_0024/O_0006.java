package p_0024;

import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0006 implements O_0015 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0034.O_0006 f1724O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final long f1725O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0016 f1726O_0002;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f1724O_0003 = p_0034.O_0003.O_0001(O_0006.class.getName());
    }

    public O_0006(O_0016 o_0016) {
        this.f1726O_0002 = o_0016;
        this.f1725O_0001 = System.currentTimeMillis();
    }

    @Override // p_0024.O_0015
    public void O_0006(long j) {
        p_0034.O_0006 o_0006 = f1724O_0003;
        O_0016 o_0016 = this.f1726O_0002;
        try {
            ((p_0034.O_0005) o_0006).O_0006("onIdleExpired {}ms {} {}", Long.valueOf(j), this, o_0016);
            if (o_0016.O_0012() || o_0016.O_0007()) {
                o_0016.close();
            } else {
                o_0016.O_0013();
            }
        } catch (IOException e) {
            ((p_0034.O_0005) o_0006).O_0014(e);
            try {
                o_0016.close();
            } catch (IOException e2) {
                ((p_0034.O_0005) o_0006).O_0014(e2);
            }
        }
    }

    public String toString() {
        return String.format("%s@%x", getClass().getSimpleName(), Integer.valueOf(hashCode()));
    }

    public O_0006(O_0016 o_0016, long j) {
        this.f1726O_0002 = o_0016;
        this.f1725O_0001 = j;
    }
}
