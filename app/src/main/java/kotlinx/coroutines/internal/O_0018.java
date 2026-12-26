package kotlinx.coroutines.internal;

import kotlinx.coroutines.O_0091;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0018 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0008.O_0002 f4156O_0001 = new p_0008.O_0002("NO_THREAD_ELEMENTS", 1);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0016 f4157O_0002 = O_0016.INSTANCE;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0017 f4158O_0003 = O_0017.INSTANCE;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0022 f4159O_0006 = O_0022.INSTANCE;

    public static final void O_0001(kotlin.coroutines.O_0004 o_0004, Object obj) {
        if (obj == f4156O_0001) {
            return;
        }
        if (!(obj instanceof O_0021)) {
            Object objFold = o_0004.fold(null, f4158O_0003);
            if (objFold == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            androidx.media3.common.O_0003.O_0009(objFold);
            throw null;
        }
        O_0021 o_0021 = (O_0021) obj;
        O_0091[] o_0091Arr = o_0021.f4161O_0002;
        int length = o_0091Arr.length - 1;
        if (length < 0) {
            return;
        }
        O_0091 o_0091 = o_0091Arr[length];
        kotlin.jvm.internal.O_0007.O_0002(null);
        Object obj2 = o_0021.f4160O_0001[length];
        throw null;
    }

    public static final Object O_0002(kotlin.coroutines.O_0004 o_0004, Object obj) {
        if (obj == null) {
            obj = o_0004.fold(0, f4157O_0002);
            kotlin.jvm.internal.O_0007.O_0002(obj);
        }
        if (obj == null) {
            return f4156O_0001;
        }
        if (obj instanceof Integer) {
            return o_0004.fold(new O_0021(o_0004, ((Number) obj).intValue()), f4159O_0006);
        }
        androidx.media3.common.O_0003.O_0009(obj);
        throw null;
    }
}
