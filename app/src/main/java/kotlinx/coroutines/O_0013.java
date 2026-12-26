package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f4074O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Function1 f4075O_0002;

    public O_0013(Object obj, Function1 function1) {
        this.f4074O_0001 = obj;
        this.f4075O_0002 = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O_0013)) {
            return false;
        }
        O_0013 o_0013 = (O_0013) obj;
        return kotlin.jvm.internal.O_0007.O_0001(this.f4074O_0001, o_0013.f4074O_0001) && kotlin.jvm.internal.O_0007.O_0001(this.f4075O_0002, o_0013.f4075O_0002);
    }

    public final int hashCode() {
        Object obj = this.f4074O_0001;
        return this.f4075O_0002.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f4074O_0001 + ", onCancellation=" + this.f4075O_0002 + ')';
    }
}
