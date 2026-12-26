package androidx.activity;

import p_0048.O_0013;
import kotlin.coroutines.O_0008;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class FullyDrawnReporterKt {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1, reason: invalid class name */
    @p_0081.O_0005(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", l = {188}, m = "reportWhenComplete")
    public static final class AnonymousClass1 extends p_0081.O_0003 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(O_0008 o_0008) {
            super(o_0008);
        }

        @Override // p_0081.O_0001
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, Function1<? super O_0008, ? extends Object> function1, O_0008 o_0008) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (o_0008 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o_0008;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(o_0008);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(o_0008);
        }
        Object obj = anonymousClass1.result;
        kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        O_0013 o_0013 = O_0013.f1681O_0001;
        try {
            if (i2 == 0) {
                p_0047.O_0001.O_0029(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return o_0013;
                }
                anonymousClass1.L$0 = fullyDrawnReporter;
                anonymousClass1.label = 1;
                if (function1.invoke(anonymousClass1) == o_0001) {
                    return o_0001;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fullyDrawnReporter = (FullyDrawnReporter) anonymousClass1.L$0;
                p_0047.O_0001.O_0029(obj);
            }
            fullyDrawnReporter.removeReporter();
            return o_0013;
        } catch (Throwable th) {
            fullyDrawnReporter.removeReporter();
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, Function1<? super O_0008, ? extends Object> function1, O_0008 o_0008) {
        fullyDrawnReporter.addReporter();
        boolean zIsFullyDrawnReported = fullyDrawnReporter.isFullyDrawnReported();
        O_0013 o_0013 = O_0013.f1681O_0001;
        if (zIsFullyDrawnReported) {
            return o_0013;
        }
        try {
            function1.invoke(o_0008);
            return o_0013;
        } finally {
            fullyDrawnReporter.removeReporter();
        }
    }
}
