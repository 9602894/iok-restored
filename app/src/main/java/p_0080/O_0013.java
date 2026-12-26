package p_0080;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Method f2111O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ThreadMode f2112O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Class f2113O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f2114O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final boolean f2115O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public String f2116O_0009;

    public O_0013(Method method, Class cls, ThreadMode threadMode, int i, boolean z) {
        this.f2111O_0001 = method;
        this.f2112O_0002 = threadMode;
        this.f2113O_0003 = cls;
        this.f2114O_0006 = i;
        this.f2115O_0005 = z;
    }

    public final synchronized void O_0001() {
        if (this.f2116O_0009 == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f2111O_0001.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f2111O_0001.getName());
            sb.append('(');
            sb.append(this.f2113O_0003.getName());
            this.f2116O_0009 = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O_0013)) {
            return false;
        }
        O_0001();
        O_0013 o_0013 = (O_0013) obj;
        o_0013.O_0001();
        return this.f2116O_0009.equals(o_0013.f2116O_0009);
    }

    public final int hashCode() {
        return this.f2111O_0001.hashCode();
    }
}
