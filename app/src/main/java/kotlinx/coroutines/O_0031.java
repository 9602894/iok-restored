package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0031 implements Comparable<O_0031>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0031(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0031 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0031 ATOMIC;
    public static final O_0031 DEFAULT;
    public static final O_0031 LAZY;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0031[] f4082O_0001;
    public static final O_0031 UNDISPATCHED;

    static {
        O_0031 o_0031 = new O_0031("DEFAULT", 0);
        DEFAULT = o_0031;
        O_0031 o_00312 = new O_0031("LAZY", 1);
        LAZY = o_00312;
        O_0031 o_00313 = new O_0031("ATOMIC", 2);
        ATOMIC = o_00313;
        O_0031 o_00314 = new O_0031("UNDISPATCHED", 3);
        UNDISPATCHED = o_00314;
        f4082O_0001 = new O_0031[]{o_0031, o_00312, o_00313, o_00314};
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public static O_0031 valueOf(String str) {
        for (O_0031 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0031[] values() {
        return (O_0031[]) f4082O_0001.clone();
    }

    public final <T> void invoke(Function1<? super kotlin.coroutines.O_0008, ? extends Object> function1, kotlin.coroutines.O_0008 completion) {
        int i = O_0025.f4081O_0001[ordinal()];
        p_0048.O_0013 o_0013 = p_0048.O_0013.f1681O_0001;
        if (i == 1) {
            try {
                kotlinx.coroutines.internal.O_0001.O_0002(com.bumptech.glide.O_0006.O_0012(com.bumptech.glide.O_0006.O_0009(function1, completion)), p_0048.O_0010.m1constructorimpl(o_0013), null);
                return;
            } catch (Throwable th) {
                try { completion.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th))); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                throw th;
            }
        }
        if (i == 2) {
            kotlin.jvm.internal.O_0007.O_0005(function1, "<this>");
            kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
            try { com.bumptech.glide.O_0006.O_0012(com.bumptech.glide.O_0006.O_0009(function1, completion)).resumeWith(p_0048.O_0010.m1constructorimpl(o_0013)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                throw new p_0048.O_0006();
            }
            return;
        }
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        try {
            kotlin.coroutines.O_0004 context = completion.getContext();
            Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(context, null);
            try {
                kotlin.jvm.internal.O_0021.O_0001(1, function1);
                Object objInvoke = function1.invoke(completion);
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                if (objInvoke != kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED) {
                    completion.resumeWith(p_0048.O_0010.m1constructorimpl(objInvoke));
                }
            } catch (Throwable th2) {
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                throw th2;
            }
        } catch (Throwable th3) {
            try { completion.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th3))); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R, T> void invoke(Function2<? super R, ? super kotlin.coroutines.O_0008, ? extends Object> function2, R r, kotlin.coroutines.O_0008 completion) {
        int i = O_0025.f4081O_0001[ordinal()];
        if (i == 1) {
            p_0050.O_0003.O_0021(function2, r, completion);
            return;
        }
        if (i == 2) {
            kotlin.jvm.internal.O_0007.O_0005(function2, "<this>");
            kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
            try { com.bumptech.glide.O_0006.O_0012(com.bumptech.glide.O_0006.O_0008(function2, r, completion)).resumeWith(p_0048.O_0010.m1constructorimpl(p_0048.O_0013.f1681O_0001)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                throw new p_0048.O_0006();
            }
            return;
        }
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        try {
            kotlin.coroutines.O_0004 context = completion.getContext();
            Object objO_0002 = kotlinx.coroutines.internal.O_0018.O_0002(context, null);
            try {
                kotlin.jvm.internal.O_0021.O_0001(2, function2);
                Object objInvoke = function2.invoke(r, completion);
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                if (objInvoke != kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED) {
                    completion.resumeWith(p_0048.O_0010.m1constructorimpl(objInvoke));
                }
            } catch (Throwable th) {
                kotlinx.coroutines.internal.O_0018.O_0001(context, objO_0002);
                throw th;
            }
        } catch (Throwable th2) {
            try { completion.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(th2))); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
