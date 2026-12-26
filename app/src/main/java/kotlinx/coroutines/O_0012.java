package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f4067O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0084 f4068O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Function1 f4069O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Object f4070O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Throwable f4071O_0005;

    public O_0012(Object obj, O_0084 o_0084, Function1 function1, Object obj2, Throwable th) {
        this.f4067O_0001 = obj;
        this.f4068O_0002 = o_0084;
        this.f4069O_0003 = function1;
        this.f4070O_0006 = obj2;
        this.f4071O_0005 = th;
    }

    public static O_0012 O_0001(O_0012 o_0012, O_0084 o_0084, CancellationException cancellationException, int i) {
        Object obj = o_0012.f4067O_0001;
        if ((i & 2) != 0) {
            o_0084 = o_0012.f4068O_0002;
        }
        O_0084 o0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo01 = o_0084;
        Function1 function1 = o_0012.f4069O_0003;
        Object obj2 = o_0012.f4070O_0006;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = o_0012.f4071O_0005;
        }
        o_0012.getClass();
        return new O_0012(obj, o0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo01, function1, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O_0012)) {
            return false;
        }
        O_0012 o_0012 = (O_0012) obj;
        return kotlin.jvm.internal.O_0007.O_0001(this.f4067O_0001, o_0012.f4067O_0001) && kotlin.jvm.internal.O_0007.O_0001(this.f4068O_0002, o_0012.f4068O_0002) && kotlin.jvm.internal.O_0007.O_0001(this.f4069O_0003, o_0012.f4069O_0003) && kotlin.jvm.internal.O_0007.O_0001(this.f4070O_0006, o_0012.f4070O_0006) && kotlin.jvm.internal.O_0007.O_0001(this.f4071O_0005, o_0012.f4071O_0005);
    }

    public final int hashCode() {
        Object obj = this.f4067O_0001;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        O_0084 o_0084 = this.f4068O_0002;
        int iHashCode2 = (iHashCode + (o_0084 == null ? 0 : o_0084.hashCode())) * 31;
        Function1 function1 = this.f4069O_0003;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.f4070O_0006;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f4071O_0005;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f4067O_0001 + ", cancelHandler=" + this.f4068O_0002 + ", onCancellation=" + this.f4069O_0003 + ", idempotentResume=" + this.f4070O_0006 + ", cancelCause=" + this.f4071O_0005 + ')';
    }

    public /* synthetic */ O_0012(Object obj, O_0084 o_0084, Function1 function1, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : o_0084, (i & 4) != 0 ? null : function1, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
