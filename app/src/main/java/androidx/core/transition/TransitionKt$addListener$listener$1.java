package androidx.core.transition;

import p_0048.O_0013;
import android.transition.Transition;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    final /* synthetic */ Function1<Transition, O_0013> $onCancel;
    final /* synthetic */ Function1<Transition, O_0013> $onEnd;
    final /* synthetic */ Function1<Transition, O_0013> $onPause;
    final /* synthetic */ Function1<Transition, O_0013> $onResume;
    final /* synthetic */ Function1<Transition, O_0013> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(Function1<? super Transition, O_0013> function1, Function1<? super Transition, O_0013> function2, Function1<? super Transition, O_0013> function3, Function1<? super Transition, O_0013> function4, Function1<? super Transition, O_0013> function5) {
        this.$onEnd = (Function1) function1;
        this.$onResume = (Function1) function2;
        this.$onPause = (Function1) function3;
        this.$onCancel = (Function1) function4;
        this.$onStart = (Function1) function5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        this.$onStart.invoke(transition);
    }
}
