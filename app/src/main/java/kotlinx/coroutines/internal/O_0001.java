package kotlinx.coroutines.internal;

import androidx.media3.common.C;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.O_0026;
import kotlinx.coroutines.O_0061;
import kotlinx.coroutines.O_0051;
import kotlinx.coroutines.O_0042;
import kotlinx.coroutines.O_0094;
import kotlinx.coroutines.O_0064;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0008.O_0002 f4126O_0001 = new p_0008.O_0002("NO_DECISION", 1);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0008.O_0002 f4127O_0002 = new p_0008.O_0002("UNDEFINED", 1);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final p_0008.O_0002 f4128O_0003 = new p_0008.O_0002("REUSABLE_CLAIMED", 1);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final p_0008.O_0002 f4129O_0006 = new p_0008.O_0002("CONDITION_FALSE", 1);

    public static final void O_0001(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0005(i, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final void O_0002(kotlin.coroutines.O_0008 o_0008, Object obj, Function1 function1) {
        Object o_0014;
        if (!(o_0008 instanceof O_0003)) {
            try { o_0008.resumeWith(obj); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            return;
        }
        O_0003 o_0003 = (O_0003) o_0008;
        Throwable thM4exceptionOrNullimpl = p_0048.O_0010.m4exceptionOrNullimpl(obj);
        if (thM4exceptionOrNullimpl == null) {
            o_0014 = function1 != null ? new kotlinx.coroutines.O_0013(obj, function1) : obj;
        } else {
            o_0014 = new kotlinx.coroutines.O_0014(thM4exceptionOrNullimpl, false);
        }
        kotlin.coroutines.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0003.f4133O_0005;
        kotlin.coroutines.O_0004 context = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getContext();
        kotlinx.coroutines.O_0018 o_0018 = o_0003.f4132O_0006;
        if (o_0018.isDispatchNeeded(context)) {
            o_0003.f4134O_0009 = o_0014;
            o_0003.f4095O_0003 = 1;
            o_0018.dispatch(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getContext(), o_0003);
            return;
        }
        O_0061 o_0061O_0001 = O_0094.O_0001();
        if (o_0061O_0001.f4100O_0001 >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            o_0003.f4134O_0009 = o_0014;
            o_0003.f4095O_0003 = 1;
            o_0061O_0001.O_0002(o_0003);
            return;
        }
        o_0061O_0001.O_0006(true);
        try {
            O_0051 o_0051 = (O_0051) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getContext().get(kotlinx.coroutines.O_0021.f4079O_0002);
            if (o_0051 == null || o_0051.isActive()) {
                Object obj2 = o_0003.f4135O_0008;
                kotlin.coroutines.O_0004 context2 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.getContext();
                Object objO_0002 = O_0018.O_0002(context2, obj2);
                O_0064 o_0064O_0014 = objO_0002 != O_0018.f4156O_0001 ? O_0026.O_0014(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, context2, objO_0002) : null;
                try {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.resumeWith(obj);
                    if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                        O_0018.O_0001(context2, objO_0002);
                    }
                } catch (Throwable th) {
                    if (o_0064O_0014 == null || o_0064O_0014.O_0030()) {
                        O_0018.O_0001(context2, objO_0002);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionO_0014 = ((O_0042) o_0051).O_0014();
                o_0003.O_0001(o_0014, cancellationExceptionO_0014);
                o_0003.resumeWith(p_0048.O_0010.m1constructorimpl(p_0047.O_0001.O_0006(cancellationExceptionO_0014)));
            }
            while (o_0061O_0001.O_0005()) {
            }
        } catch (Throwable th2) {
            try {
                o_0003.O_0005(th2, null);
            } finally {
                o_0061O_0001.O_0001();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a A[LOOP:0: B:26:0x005a->B:41:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x002a A[SYNTHETIC] */
    public static final long O_0006(String str, long j, long j2, long j3) {
        String property;
        boolean z;
        long j4;
        long j5;
        String str2 = null;
        Long lValueOf;
        int iDigit;
        long j6;
        long j7;
        int i = O_0015.f4155O_0001;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        if (10 > new p_0123.O_0006(2, 36, 1).f1693O_0002) {
            throw new IllegalArgumentException("radix 10 was not in valid range " + new p_0123.O_0006(2, 36, 1));
        }
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
        } else {
            int i2 = 0;
            char cCharAt = property.charAt(0);
            long j8 = C.TIME_UNSET;
            if (cCharAt >= '0') {
                z = false;
                j4 = 0;
                j5 = -256204778801521550L;
                while (true) {
                    if (i2 >= length) {
                        str2 = property;
                        if (!z) {
                            j4 = -j4;
                        }
                        lValueOf = Long.valueOf(j4);
                    } else {
                        iDigit = Character.digit((int) property.charAt(i2), 10);
                        if (iDigit >= 0) {
                            if (j4 >= j5) {
                                if (j5 == -256204778801521550L) {
                                    str2 = property;
                                    j5 = j8 / ((long) 10);
                                    if (j4 < j5) {
                                    }
                                }
                                lValueOf = null;
                            } else {
                                str2 = property;
                            }
                            j6 = j4 * ((long) 10);
                            j7 = iDigit;
                            if (j6 >= j8 + j7) {
                                lValueOf = null;
                            } else {
                                j4 = j6 - j7;
                                i2++;
                                length = length;
                                property = str2;
                            }
                        }
                    }
                }
            } else if (length != 1) {
                if (cCharAt == '-') {
                    j8 = Long.MIN_VALUE;
                    i2 = 1;
                    z = true;
                    j4 = 0;
                    j5 = -256204778801521550L;
                    while (true) {
                        if (i2 >= length) {
                            str2 = property;
                            if (!z) {
                                j4 = -j4;
                            }
                            lValueOf = Long.valueOf(j4);
                        } else {
                            iDigit = Character.digit((int) property.charAt(i2), 10);
                            if (iDigit >= 0) {
                                if (j4 >= j5) {
                                    if (j5 == -256204778801521550L) {
                                        str2 = property;
                                        j5 = j8 / ((long) 10);
                                        if (j4 < j5) {
                                        }
                                    }
                                    lValueOf = null;
                                } else {
                                    str2 = property;
                                }
                                j6 = j4 * ((long) 10);
                                j7 = iDigit;
                                if (j6 >= j8 + j7) {
                                    lValueOf = null;
                                } else {
                                    j4 = j6 - j7;
                                    i2++;
                                    length = length;
                                    property = str2;
                                }
                            }
                        }
                    }
                } else {
                    if (cCharAt == '+') {
                        i2 = 1;
                        z = false;
                        j4 = 0;
                        j5 = -256204778801521550L;
                        while (true) {
                            if (i2 >= length) {
                                str2 = property;
                                if (!z) {
                                    j4 = -j4;
                                }
                                lValueOf = Long.valueOf(j4);
                            } else {
                                iDigit = Character.digit((int) property.charAt(i2), 10);
                                if (iDigit >= 0) {
                                    if (j4 >= j5) {
                                        str2 = property;
                                    } else if (j5 == -256204778801521550L) {
                                        str2 = property;
                                        j5 = j8 / ((long) 10);
                                        if (j4 < j5) {
                                        }
                                    }
                                    j6 = j4 * ((long) 10);
                                    j7 = iDigit;
                                    if (j6 >= j8 + j7) {
                                        j4 = j6 - j7;
                                        i2++;
                                        length = length;
                                        property = str2;
                                    }
                                }
                            }
                        }
                    }
                    lValueOf = null;
                }
            }
            str2 = property;
            lValueOf = null;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int O_0005(String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return (int) O_0006(str, i, i2, i3);
    }
}
