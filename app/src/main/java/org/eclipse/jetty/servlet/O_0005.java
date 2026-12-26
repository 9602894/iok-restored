package org.eclipse.jetty.servlet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 {
    public static final O_0005 ANNOTATION;
    public static final O_0005 DESCRIPTOR;
    public static final O_0005 EMBEDDED;
    public static final O_0005 JAVAX_API;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0005[] f4408O_0001;

    static {
        O_0005 o_0005 = new O_0005("EMBEDDED", 0);
        EMBEDDED = o_0005;
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new O_0005("JAVAX_API", 1);
        JAVAX_API = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = new O_0005("DESCRIPTOR", 2);
        DESCRIPTOR = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = new O_0005("ANNOTATION", 3);
        ANNOTATION = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3;
        f4408O_0001 = new O_0005[]{o_0005, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3};
    }

    public static O_0005 valueOf(String str) {
        return (O_0005) Enum.valueOf(O_0005.class, str);
    }

    public static O_0005[] values() {
        return (O_0005[]) f4408O_0001.clone();
    }
}
