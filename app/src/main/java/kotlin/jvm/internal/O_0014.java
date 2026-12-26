package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 implements O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Class f4022O_0001;

    public O_0014(Class jClass) {
        O_0007.O_0005(jClass, "jClass");
        this.f4022O_0001 = jClass;
    }

    @Override // kotlin.jvm.internal.O_0003
    public final Class O_0001() {
        return this.f4022O_0001;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O_0014) {
            if (O_0007.O_0001(this.f4022O_0001, ((O_0014) obj).f4022O_0001)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4022O_0001.hashCode();
    }

    public final String toString() {
        return this.f4022O_0001.toString() + " (Kotlin reflection is not available)";
    }
}
