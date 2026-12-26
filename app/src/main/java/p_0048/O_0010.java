package p_0048;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0010 implements Serializable {
    public static final O_0009 Companion = new O_0009();
    private final Object value;

    public /* synthetic */ O_0010(Object obj) {
        this.value = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ O_0010 m0boximpl(Object obj) {
        return new O_0010(obj);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof O_0010) && kotlin.jvm.internal.O_0007.O_0001(obj, ((O_0010) obj2).m9unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3equalsimpl0(Object obj, Object obj2) {
        return kotlin.jvm.internal.O_0007.O_0001(obj, obj2);
    }

    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m4exceptionOrNullimpl(Object obj) {
        if (obj instanceof O_0008) {
            return ((O_0008) obj).exception;
        }
        return null;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m6isFailureimpl(Object obj) {
        return obj instanceof O_0008;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m7isSuccessimpl(Object obj) {
        return !(obj instanceof O_0008);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8toStringimpl(Object obj) {
        if (obj instanceof O_0008) {
            return ((O_0008) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m2equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m5hashCodeimpl(this.value);
    }

    public String toString() {
        return m8toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m9unboximpl() {
        return this.value;
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m1constructorimpl(Object obj) {
        return obj;
    }
}
