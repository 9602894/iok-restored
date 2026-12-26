package p_0137;

import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static O_0002 f1686O_0001;

    static {
        O_0002 o_0002;
        try {
            Object objNewInstance = null;
            try { objNewInstance = p_0185.O_0002.class.newInstance(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            O_0007.O_0006(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    o_0002 = (O_0002) objNewInstance;
                } catch (Exception unused) {
                    Object objNewInstance2 = null;
                    try { objNewInstance2 = p_0186.O_0002.class.newInstance(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                    O_0007.O_0006(objNewInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                    try {
                        try {
                            o_0002 = (O_0002) objNewInstance2;
                        } catch (ClassCastException e) {
                            ClassLoader classLoader = objNewInstance2.getClass().getClassLoader();
                            ClassLoader classLoader2 = O_0002.class.getClassLoader();
                            if (O_0007.O_0001(classLoader, classLoader2)) {
                                throw e;
                            }
                            throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
                        }
                    } catch (ClassNotFoundException unused2) {
                        o_0002 = new O_0002();
                    }
                }
                f1686O_0001 = o_0002;
            } catch (ClassCastException e2) {
                ClassLoader classLoader3 = objNewInstance.getClass().getClassLoader();
                ClassLoader classLoader4 = O_0002.class.getClassLoader();
                if (O_0007.O_0001(classLoader3, classLoader4)) {
                    throw e2;
                }
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e2);
            }
        } catch (ClassNotFoundException unused3) {
            Object objNewInstance3 = null;
            try { objNewInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            O_0007.O_0006(objNewInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    o_0002 = (O_0002) objNewInstance3;
                } catch (ClassCastException e3) {
                    ClassLoader classLoader5 = objNewInstance3.getClass().getClassLoader();
                    ClassLoader classLoader6 = O_0002.class.getClassLoader();
                    if (O_0007.O_0001(classLoader5, classLoader6)) {
                        throw e3;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e3);
                }
            } catch (ClassNotFoundException unused4) {
                Object objNewInstance4 = null;
                try { objNewInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance(); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                O_0007.O_0006(objNewInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    o_0002 = (O_0002) objNewInstance4;
                } catch (ClassCastException e4) {
                    ClassLoader classLoader7 = objNewInstance4.getClass().getClassLoader();
                    ClassLoader classLoader8 = O_0002.class.getClassLoader();
                    if (O_0007.O_0001(classLoader7, classLoader8)) {
                        throw e4;
                    }
                    try { throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e4); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
        }
    }
}
