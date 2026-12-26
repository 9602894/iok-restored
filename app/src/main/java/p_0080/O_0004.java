package p_0080;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f2117O_0001 = new ArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final HashMap f2118O_0002 = new HashMap();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final HashMap f2119O_0003 = new HashMap();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final StringBuilder f2120O_0006 = new StringBuilder(128);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Class f2121O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public boolean f2122O_0009;

    public final boolean O_0001(Method method, Class cls) {
        StringBuilder sb = this.f2120O_0006;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        sb.append(cls.getName());
        String string = sb.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap map = this.f2119O_0003;
        Class cls2 = (Class) map.put(string, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        map.put(string, cls2);
        return false;
    }
}
