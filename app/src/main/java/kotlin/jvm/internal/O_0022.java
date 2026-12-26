package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0022 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final O_0018 f4023O_0001;

    static {
        O_0018 o_0018 = null;
        try {
            o_0018 = (O_0018) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (o_0018 == null) {
            o_0018 = new O_0018();
        }
        f4023O_0001 = o_0018;
    }
}
