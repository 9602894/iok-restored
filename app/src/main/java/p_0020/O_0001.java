package p_0020;

import p_0015.O_0035;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements p_0004.O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f574O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f575O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f576O_0003;

    public /* synthetic */ O_0001(Object obj, Object obj2, int i) {
        this.f574O_0001 = i;
        this.f575O_0002 = obj;
        this.f576O_0003 = obj2;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, p_0004.O_0013 o_0013) {
        switch (this.f574O_0001) {
            case 0:
                try { return ((p_0004.O_0011) this.f575O_0002).O_0001(obj, o_0013); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                ((O_0022) this.f575O_0002).getClass();
                return true;
        }
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        O_0026 o_0026;
        boolean z;
        p_0032.O_0009 o_0009;
        switch (this.f574O_0001) {
            case 0:
                O_0035 o_0035O_0002 = ((p_0004.O_0011) this.f575O_0002).O_0002(obj, i, i2, o_0013);
                if (o_0035O_0002 == null) {
                    return null;
                }
                return new O_0006((Resources) this.f576O_0003, o_0035O_0002);
            case 1:
                O_0035 o_0035O_0003 = ((p_0031.O_0003) this.f575O_0002).O_0003((Uri) obj, o_0013);
                if (o_0035O_0003 == null) {
                    return null;
                }
                return O_0021.O_0001((p_0016.O_0002) this.f576O_0003, (Drawable) ((p_0031.O_0002) o_0035O_0003).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof O_0026) {
                    o_0026 = (O_0026) inputStream;
                    z = false;
                } else {
                    o_0026 = new O_0026(inputStream, (p_0016.O_0008) this.f576O_0003);
                    z = true;
                }
                ArrayDeque arrayDeque = p_0032.O_0009.f813O_0003;
                synchronized (arrayDeque) {
                    o_0009 = (p_0032.O_0009) arrayDeque.poll();
                    break;
                }
                if (o_0009 == null) {
                    o_0009 = new p_0032.O_0009();
                }
                o_0009.f814O_0001 = o_0026;
                p_0032.O_0004 o_0004 = new p_0032.O_0004(o_0009);
                p_0007.O_0009 o_00092 = new p_0007.O_0009(o_0026, o_0009, 6);
                try {
                    O_0022 o_0022 = (O_0022) this.f575O_0002;
                    return o_0022.O_0001(new p_0015.O_0008(o_0004, o_0022.f614O_0006, o_0022.f613O_0003), i, i2, o_0013, o_00092);
                } finally {
                    o_0009.O_0001();
                    if (z) {
                        o_0026.O_0002();
                    }
                }
        }
        return null;
    }

    public O_0001(Resources resources, p_0004.O_0011 o_0011) {
        this.f574O_0001 = 0;
        this.f576O_0003 = resources;
        this.f575O_0002 = o_0011;
    }
}
