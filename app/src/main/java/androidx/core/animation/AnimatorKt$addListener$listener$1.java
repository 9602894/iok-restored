package androidx.core.animation;

import p_0048.O_0013;
import android.animation.Animator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    final /* synthetic */ Function1<Animator, O_0013> $onCancel;
    final /* synthetic */ Function1<Animator, O_0013> $onEnd;
    final /* synthetic */ Function1<Animator, O_0013> $onRepeat;
    final /* synthetic */ Function1<Animator, O_0013> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(Function1<? super Animator, O_0013> function1, Function1<? super Animator, O_0013> function2, Function1<? super Animator, O_0013> function3, Function1<? super Animator, O_0013> function4) {
        this.$onRepeat = (Function1) function1;
        this.$onEnd = (Function1) function2;
        this.$onCancel = (Function1) function3;
        this.$onStart = (Function1) function4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.$onStart.invoke(animator);
    }
}
